package defpackage;

import android.app.Application;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.widget.ImageView;
import androidx.compose.runtime.b;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.runtime.snapshots.SnapshotStateSet;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.homepage.c;
import com.bumptech.glide.a;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.io.File;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonDecodingException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class keh {
    public static final gh5 a;
    public static final gh5 b;
    public static final gh5 c;
    public static final gh5 d;
    public static final int[] e;
    public static final Object f;
    public static final v540 g;

    static {
        new gh5(false, 269254275, new if4((byte) 4));
        a = new gh5(false, 1260131259, new if4((byte) 5));
        b = new gh5(false, 806609917, new qh5((byte) 19));
        c = new gh5(false, -1565255488, new gi5((byte) 0));
        d = new gh5(false, -1022188105, new li5((byte) 6));
        e = new int[]{4, 6, 6, 8, 8, 8, 8, 8, 8, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12};
        f = new Object();
        g = new v540((byte) 27);
    }

    public static final z8i B(xs5 xs5Var, Application application, Context context) {
        xs5Var.getClass();
        bp2 bp2Var = ((zs5) xs5Var).j;
        xp30 xp30Var = bp2Var.a;
        mys mysVar = bp2Var.b;
        Boolean boolB = xp30Var.B(mysVar != null ? mysVar.x : null);
        return boolB != null ? boolB.booleanValue() : bp2Var.c.isActivityProcessLifecycleTrackerEnabled() ? new mj(application, context) : new cb1(var.j);
    }

    public static Object C(Collection collection, ex7 ex7Var, psg psgVar) {
        if (collection == null) {
            a(4);
            throw null;
        }
        xi50 xi50Var = new xi50((byte) 14);
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            D(it.next(), ex7Var, xi50Var, psgVar);
        }
        return psgVar.b0();
    }

    public static void D(Object obj, ex7 ex7Var, xi50 xi50Var, psg psgVar) {
        if (obj == null) {
            a(22);
            throw null;
        }
        if (((HashSet) xi50Var.c).add(obj) && psgVar.s(obj)) {
            Iterator it = ex7Var.v(obj).iterator();
            while (it.hasNext()) {
                D(it.next(), ex7Var, xi50Var, psgVar);
            }
            psgVar.r(obj);
        }
    }

    public static void E(cc3 cc3Var, int i, int i2) {
        for (int i3 = 0; i3 < i2; i3 += 2) {
            int i4 = i - i3;
            int i5 = i4;
            while (true) {
                int i6 = i + i3;
                if (i5 <= i6) {
                    cc3Var.b(i5, i4);
                    cc3Var.b(i5, i6);
                    cc3Var.b(i4, i5);
                    cc3Var.b(i6, i5);
                    i5++;
                }
            }
        }
        int i7 = i - i2;
        cc3Var.b(i7, i7);
        int i8 = i7 + 1;
        cc3Var.b(i8, i7);
        cc3Var.b(i7, i8);
        int i9 = i + i2;
        cc3Var.b(i9, i7);
        cc3Var.b(i9, i8);
        cc3Var.b(i9, i9 - 1);
    }

    public static final void F(yr9 yr9Var, v71 v71Var, yl3 yl3Var, tdx tdxVar, float f2, float f3) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (yr9Var.e() & 4294967295L));
        rt60 rt60VarB0 = yr9Var.B0();
        long jO = rt60VarB0.o();
        rt60VarB0.k().q();
        try {
            ((s0f) rt60VarB0.b).m(f2, 0.0f, f3, fIntBitsToFloat, 1);
            yr9.I(yr9Var, v71Var, yl3Var, 0.0f, tdxVar, 52);
        } finally {
            u.D(rt60VarB0, jO);
        }
    }

    public static void H(Object obj, ArrayList arrayList, z5 z5Var) {
        arrayList.add(obj);
        Iterable iterable = (Iterable) z5Var.invoke(obj);
        if (iterable != null) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                H(it.next(), arrayList, z5Var);
            }
        }
    }

    public static ac3 J(ac3 ac3Var, int i, int i2) {
        hie hieVar;
        int i3 = ac3Var.c / i2;
        if (i2 == 4) {
            hieVar = hie.j;
        } else if (i2 == 6) {
            hieVar = hie.i;
        } else if (i2 == 8) {
            hieVar = hie.l;
        } else if (i2 == 10) {
            hieVar = hie.h;
        } else {
            if (i2 != 12) {
                k530.l("Unsupported word size ".concat(String.valueOf(i2)));
                return null;
            }
            hieVar = hie.g;
        }
        phm phmVar = new phm(hieVar);
        int i4 = i / i2;
        int[] iArr = new int[i4];
        int i5 = ac3Var.c / i2;
        for (int i6 = 0; i6 < i5; i6++) {
            int i7 = 0;
            for (int i8 = 0; i8 < i2; i8++) {
                i7 |= ac3Var.d((i6 * i2) + i8) ? 1 << ((i2 - i8) - 1) : 0;
            }
            iArr[i6] = i7;
        }
        phmVar.B(i4 - i3, iArr);
        ac3 ac3Var2 = new ac3();
        ac3Var2.b(0, i % i2);
        for (int i9 = 0; i9 < i4; i9++) {
            ac3Var2.b(iArr[i9], i2);
        }
        return ac3Var2;
    }

    public static int N(Context context, String str) {
        PackageInfo packageInfoC;
        ApplicationInfo applicationInfo;
        Bundle bundle;
        try {
            packageInfoC = va30.a(context).c(128, str);
        } catch (PackageManager.NameNotFoundException unused) {
            packageInfoC = null;
        }
        if (packageInfoC == null || (applicationInfo = packageInfoC.applicationInfo) == null || (bundle = applicationInfo.metaData) == null) {
            return -1;
        }
        return bundle.getInt("com.google.android.gms.version", -1);
    }

    public static final List S(ieh iehVar) {
        iehVar.getClass();
        xjh xjhVarC0 = iehVar.c0();
        Class cls = iehVar.c;
        if (xjhVarC0 != null) {
            bwm.s(iehVar, "Should be called only for Java classes: ");
            return null;
        }
        if (cls.isAnnotation()) {
            return y9a.b;
        }
        Method[] declaredMethods = cls.getDeclaredMethods();
        declaredMethods.getClass();
        ArrayList arrayList = new ArrayList();
        for (Method method : declaredMethods) {
            f6h f6hVar = (Modifier.isStatic(method.getModifiers()) || method.isSynthetic()) ? null : new f6h(iehVar, method, hw3.NO_RECEIVER, beh.k);
            if (f6hVar != null) {
                arrayList.add(f6hVar);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0045  */
    public static final Collection U(ieh iehVar, kuk kukVar, otk otkVar) {
        t49 t49Var;
        jeh jehVar = new jeh(iehVar, (byte) 0);
        Collection<eh8> collectionL = rzi.L(kukVar, null, 3);
        ArrayList arrayList = new ArrayList();
        for (eh8 eh8Var : collectionL) {
            if (eh8Var instanceof fw3) {
                fw3 fw3Var = (fw3) eh8Var;
                if (Intrinsics.f(fw3Var.getVisibility(), a79.h) || !otkVar.accept(fw3Var)) {
                    t49Var = null;
                } else {
                    t49Var = (t49) eh8Var.Q(jehVar, Unit.a);
                }
            } else {
                t49Var = null;
            }
            if (t49Var != null) {
                arrayList.add(t49Var);
            }
        }
        return CollectionsKt.M0(arrayList);
    }

    public static /* synthetic */ void a(int i) {
        Object[] objArr = new Object[3];
        switch (i) {
            case 1:
            case 5:
            case 8:
            case 11:
            case 15:
            case 18:
            case 21:
            case 23:
                objArr[0] = "neighbors";
                break;
            case 2:
            case 12:
            case 16:
            case 19:
            case 24:
                objArr[0] = "visited";
                break;
            case 3:
            case 6:
            case 13:
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                objArr[0] = "handler";
                break;
            case 4:
            case 7:
            case 17:
            case 20:
            default:
                objArr[0] = "nodes";
                break;
            case 9:
                objArr[0] = "predicate";
                break;
            case 10:
            case 14:
                objArr[0] = "node";
                break;
            case 22:
                objArr[0] = "current";
                break;
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/utils/DFS";
        switch (i) {
            case 7:
            case 8:
            case 9:
                objArr[2] = "ifAny";
                break;
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
                objArr[2] = "dfsFromNode";
                break;
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
                objArr[2] = "topologicalOrder";
                break;
            case 22:
            case 23:
            case 24:
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                objArr[2] = "doDfs";
                break;
            default:
                objArr[2] = "dfs";
                break;
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    public static final s6x a0(SnapshotStateSet snapshotStateSet) {
        return (s6x) cqw.s(snapshotStateSet.b, snapshotStateSet);
    }

    public static /* synthetic */ void b(int i) {
        String str = i != 4 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i != 4 ? 3 : 2];
        switch (i) {
            case 1:
            case 6:
                objArr[0] = "originalSubstitution";
                break;
            case 2:
            case 7:
                objArr[0] = "newContainingDeclaration";
                break;
            case 3:
            case 8:
                objArr[0] = "result";
                break;
            case 4:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/DescriptorSubstitutor";
                break;
            case 5:
            default:
                objArr[0] = "typeParameters";
                break;
        }
        if (i != 4) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/DescriptorSubstitutor";
        } else {
            objArr[1] = "substituteTypeParameters";
        }
        if (i != 4) {
            objArr[2] = "substituteTypeParameters";
        }
        String str2 = String.format(str, objArr);
        if (i == 4) {
            throw new IllegalStateException(str2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003f  */
    /* JADX WARN: Code duplicated, block: B:26:0x0045  */
    /* JADX WARN: Code duplicated, block: B:28:0x0049  */
    /* JADX WARN: Code duplicated, block: B:30:0x0051  */
    /* JADX WARN: Code duplicated, block: B:31:0x0054  */
    /* JADX WARN: Code duplicated, block: B:35:0x005f  */
    /* JADX WARN: Code duplicated, block: B:36:0x0061  */
    /* JADX WARN: Code duplicated, block: B:39:0x006a  */
    /* JADX WARN: Code duplicated, block: B:41:0x006d  */
    /* JADX WARN: Code duplicated, block: B:44:0x0072  */
    /* JADX WARN: Code duplicated, block: B:46:0x0078  */
    /* JADX WARN: Code duplicated, block: B:48:0x008a  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:54:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:57:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:60:0x010e  */
    /* JADX WARN: Code duplicated, block: B:62:0x0125  */
    /* JADX WARN: Code duplicated, block: B:63:0x0128  */
    /* JADX WARN: Code duplicated, block: B:66:0x0145 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:67:0x0147  */
    /* JADX WARN: Code duplicated, block: B:72:0x016f  */
    /* JADX WARN: Code duplicated, block: B:75:0x019b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:76:0x019d  */
    /* JADX WARN: Code duplicated, block: B:79:0x01be A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:80:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:83:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:85:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:86:0x0209  */
    /* JADX WARN: Code duplicated, block: B:89:0x0215  */
    /* JADX WARN: Code duplicated, block: B:91:0x0228  */
    /* JADX WARN: Code duplicated, block: B:93:0x022d  */
    /* JADX WARN: Code duplicated, block: B:96:0x0239  */
    /* JADX WARN: Code duplicated, block: B:98:? A[RETURN, SYNTHETIC] */
    public static final void c(h44 h44Var, Boolean bool, Function1 function1, rk5 rk5Var, int i, int i2) {
        int i3;
        Boolean bool2;
        int i4;
        Function1 function2;
        int i5;
        int i6;
        boolean z;
        h44 h44Var2;
        Boolean bool3;
        wce wceVar;
        f6s f6sVarE;
        pk5 pk5Var;
        Boolean bool4;
        l8i l8iVar;
        Context context;
        Object objO0;
        Object obj;
        h4r h4rVar;
        Object objO1;
        Object obj2;
        uhl uhlVar;
        Object objO2;
        Object obj3;
        uhl uhlVar2;
        ArrayList arrayList;
        Boolean bool5;
        ArrayList arrayList2;
        Iterator it;
        dgn dgnVar;
        boolean z2;
        boolean zJ;
        Object o34Var;
        pk5 pk5Var2;
        Object objO3;
        Object obj4;
        uhl uhlVar3;
        boolean zJ2;
        Object obj5;
        boolean zJ3;
        Object obj6;
        boolean zBooleanValue;
        z1o z1oVar;
        Object objO4;
        boolean z3;
        Object obj7;
        Object objO5;
        Object obj8;
        vlf vlfVar = vlf.t;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(692492127);
        if ((i & 6) == 0) {
            i3 = (wceVar2.j(h44Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i7 = i2 & 2;
        if (i7 == 0) {
            if ((i & 48) == 0) {
                bool2 = bool;
                i3 |= wceVar2.h(bool2) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    function2 = function1;
                    if (wceVar2.j(function2)) {
                        i5 = 256;
                    } else {
                        i5 = 128;
                    }
                    i3 |= i5;
                }
                i6 = i3;
                if ((i6 & 147) != 146) {
                    z = true;
                } else {
                    z = false;
                }
                if (wceVar2.t0(i6 & 1, z)) {
                    if (i7 != 0) {
                        bool2 = null;
                    }
                    pk5Var = qk5.a;
                    if (i4 != 0) {
                        objO5 = wceVar2.o0();
                        obj8 = objO5;
                        if (objO5 == pk5Var) {
                            gq3 gq3Var = new gq3((byte) 15);
                            wceVar2.R0(gq3Var);
                            obj8 = gq3Var;
                        }
                        Boolean bool6 = bool2;
                        function2 = (Function1) obj8;
                        bool4 = bool6;
                    } else {
                        bool4 = bool2;
                        function2 = function2;
                    }
                    l8iVar = (l8i) wceVar2.n(s5j.a);
                    context = (Context) wceVar2.n(AndroidCompositionLocals_androidKt.b);
                    objO0 = wceVar2.o0();
                    obj = objO0;
                    if (objO0 == pk5Var) {
                        k4r k4rVar = new k4r(ebo.i(new c04((byte) 1).c));
                        dcg.H(k4rVar);
                        h4r h4rVar2 = new h4r(k4rVar);
                        h4rVar2.r = h4r.y;
                        wceVar2.R0(h4rVar2);
                        obj = h4rVar2;
                    }
                    h4rVar = (h4r) obj;
                    h4rVar.getClass();
                    objO1 = wceVar2.o0();
                    obj2 = objO1;
                    if (objO1 == pk5Var) {
                        kqw kqwVarD = b.d(null, vlfVar);
                        wceVar2.R0(kqwVarD);
                        obj2 = kqwVarD;
                    }
                    uhlVar = (uhl) obj2;
                    objO2 = wceVar2.o0();
                    obj3 = objO2;
                    if (objO2 == pk5Var) {
                        kqw kqwVarD2 = b.d(null, vlfVar);
                        wceVar2.R0(kqwVarD2);
                        obj3 = kqwVarD2;
                    }
                    uhlVar2 = (uhl) obj3;
                    qq10 qq10Var = new qq10();
                    arrayList = qq10Var.a;
                    arrayList.add(h4rVar);
                    arrayList.add(h44Var.a);
                    bool5 = bool4;
                    oo3.w("UseCase must not be empty.", !arrayList.isEmpty());
                    arrayList2 = qq10Var.b;
                    it = arrayList2.iterator();
                    if (!it.hasNext()) {
                        throw u.e(it);
                    }
                    dgnVar = new dgn((Object) arrayList, (Object) arrayList2, (byte) 28);
                    boolean zJ4 = wceVar2.j(context);
                    if ((i6 & 896) == 256) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    zJ = zJ4 | z2 | wceVar2.j(l8iVar) | wceVar2.j(dgnVar) | wceVar2.j(h4rVar) | wceVar2.j(h44Var);
                    Object objO6 = wceVar2.o0();
                    if (!zJ || objO6 == pk5Var) {
                        pk5Var2 = pk5Var;
                        o34Var = new o34(context, function2, l8iVar, dgnVar, h4rVar, h44Var, uhlVar, uhlVar2, null);
                        h44Var2 = h44Var;
                        wceVar2.R0(o34Var);
                    } else {
                        pk5Var2 = pk5Var;
                        h44Var2 = h44Var;
                        o34Var = objO6;
                    }
                    isg.k(wceVar2, 1, (Function2) o34Var);
                    objO3 = wceVar2.o0();
                    obj4 = objO3;
                    if (objO3 == pk5Var2) {
                        kqw kqwVarD3 = b.d(new Pair(Boolean.FALSE, new z1o(9205357640488583168L)), vlfVar);
                        wceVar2.R0(kqwVarD3);
                        obj4 = kqwVarD3;
                    }
                    uhlVar3 = (uhl) obj4;
                    nie.d(h44Var2.b, bool5, wceVar2, i6 & SyslogConstants.LOG_ALERT);
                    zJ2 = wceVar2.j(h44Var2);
                    Object objO7 = wceVar2.o0();
                    obj5 = objO7;
                    if (zJ2 || objO7 == pk5Var2) {
                        w1 w1Var = new w1(h44Var2, (byte) 29);
                        wceVar2.R0(w1Var);
                        obj5 = w1Var;
                    }
                    Function1 function3 = (Function1) obj5;
                    o7l o7lVarD = phw.d(l7l.b, 1.0f);
                    Unit unit = Unit.a;
                    zJ3 = wceVar2.j(h44Var2);
                    Object objO8 = wceVar2.o0();
                    obj6 = objO8;
                    if (zJ3 || objO8 == pk5Var2) {
                        p34 p34Var = new p34(h44Var2, uhlVar3, uhlVar2, (byte) 0);
                        wceVar2.R0(p34Var);
                        obj6 = p34Var;
                    }
                    szr.b(function3, owx.a(o7lVarD, unit, (PointerInputEventHandler) obj6), null, wceVar2, 0, 4);
                    zBooleanValue = ((Boolean) ((Pair) uhlVar3.getValue()).b).booleanValue();
                    z1oVar = (z1o) ((Pair) uhlVar3.getValue()).c;
                    long j = z1oVar.a;
                    if (zBooleanValue) {
                        wceVar2.F0(1307697407);
                        objO4 = wceVar2.o0();
                        if (objO4 == pk5Var2) {
                            z3 = false;
                            q34 q34Var = new q34(uhlVar3, null, false ? 1 : 0);
                            wceVar2.R0(q34Var);
                            obj7 = q34Var;
                        } else {
                            z3 = false;
                            obj7 = objO4;
                        }
                        isg.k(wceVar2, z1oVar, (Function2) obj7);
                        wceVar2.w(z3);
                    } else {
                        wceVar2.F0(1307916515);
                        wceVar2.w(false);
                    }
                    d0f.e(zBooleanValue, j, 0.0f, wceVar2, 0);
                    wceVar = wceVar2;
                    bool3 = bool5;
                } else {
                    h44Var2 = h44Var;
                    wce wceVar3 = wceVar2;
                    wceVar3.w0();
                    bool3 = bool2;
                    wceVar = wceVar3;
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new ga1((byte) 1, i, i2, (Object) h44Var2, (Object) bool3, (Object) function2);
                }
            }
            i3 |= 384;
            function2 = function1;
            i6 = i3;
            if ((i6 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar2.t0(i6 & 1, z)) {
                if (i7 != 0) {
                    bool2 = null;
                }
                pk5Var = qk5.a;
                if (i4 != 0) {
                    objO5 = wceVar2.o0();
                    obj8 = objO5;
                    if (objO5 == pk5Var) {
                        gq3 gq3Var2 = new gq3((byte) 15);
                        wceVar2.R0(gq3Var2);
                        obj8 = gq3Var2;
                    }
                    Boolean bool7 = bool2;
                    function2 = (Function1) obj8;
                    bool4 = bool7;
                } else {
                    bool4 = bool2;
                    function2 = function2;
                }
                l8iVar = (l8i) wceVar2.n(s5j.a);
                context = (Context) wceVar2.n(AndroidCompositionLocals_androidKt.b);
                objO0 = wceVar2.o0();
                obj = objO0;
                if (objO0 == pk5Var) {
                    k4r k4rVar2 = new k4r(ebo.i(new c04((byte) 1).c));
                    dcg.H(k4rVar2);
                    h4r h4rVar3 = new h4r(k4rVar2);
                    h4rVar3.r = h4r.y;
                    wceVar2.R0(h4rVar3);
                    obj = h4rVar3;
                }
                h4rVar = (h4r) obj;
                h4rVar.getClass();
                objO1 = wceVar2.o0();
                obj2 = objO1;
                if (objO1 == pk5Var) {
                    kqw kqwVarD4 = b.d(null, vlfVar);
                    wceVar2.R0(kqwVarD4);
                    obj2 = kqwVarD4;
                }
                uhlVar = (uhl) obj2;
                objO2 = wceVar2.o0();
                obj3 = objO2;
                if (objO2 == pk5Var) {
                    kqw kqwVarD5 = b.d(null, vlfVar);
                    wceVar2.R0(kqwVarD5);
                    obj3 = kqwVarD5;
                }
                uhlVar2 = (uhl) obj3;
                qq10 qq10Var2 = new qq10();
                arrayList = qq10Var2.a;
                arrayList.add(h4rVar);
                arrayList.add(h44Var.a);
                bool5 = bool4;
                oo3.w("UseCase must not be empty.", !arrayList.isEmpty());
                arrayList2 = qq10Var2.b;
                it = arrayList2.iterator();
                if (!it.hasNext()) {
                    throw u.e(it);
                }
                dgnVar = new dgn((Object) arrayList, (Object) arrayList2, (byte) 28);
                boolean zJ5 = wceVar2.j(context);
                if ((i6 & 896) == 256) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                zJ = zJ5 | z2 | wceVar2.j(l8iVar) | wceVar2.j(dgnVar) | wceVar2.j(h4rVar) | wceVar2.j(h44Var);
                Object objO9 = wceVar2.o0();
                if (zJ) {
                    pk5Var2 = pk5Var;
                    o34Var = new o34(context, function2, l8iVar, dgnVar, h4rVar, h44Var, uhlVar, uhlVar2, null);
                    h44Var2 = h44Var;
                    wceVar2.R0(o34Var);
                } else {
                    pk5Var2 = pk5Var;
                    o34Var = new o34(context, function2, l8iVar, dgnVar, h4rVar, h44Var, uhlVar, uhlVar2, null);
                    h44Var2 = h44Var;
                    wceVar2.R0(o34Var);
                }
                isg.k(wceVar2, 1, (Function2) o34Var);
                objO3 = wceVar2.o0();
                obj4 = objO3;
                if (objO3 == pk5Var2) {
                    kqw kqwVarD6 = b.d(new Pair(Boolean.FALSE, new z1o(9205357640488583168L)), vlfVar);
                    wceVar2.R0(kqwVarD6);
                    obj4 = kqwVarD6;
                }
                uhlVar3 = (uhl) obj4;
                nie.d(h44Var2.b, bool5, wceVar2, i6 & SyslogConstants.LOG_ALERT);
                zJ2 = wceVar2.j(h44Var2);
                Object objO10 = wceVar2.o0();
                obj5 = objO10;
                if (zJ2) {
                    w1 w1Var2 = new w1(h44Var2, (byte) 29);
                    wceVar2.R0(w1Var2);
                    obj5 = w1Var2;
                } else {
                    w1 w1Var3 = new w1(h44Var2, (byte) 29);
                    wceVar2.R0(w1Var3);
                    obj5 = w1Var3;
                }
                Function1 function4 = (Function1) obj5;
                o7l o7lVarD2 = phw.d(l7l.b, 1.0f);
                Unit unit2 = Unit.a;
                zJ3 = wceVar2.j(h44Var2);
                Object objO11 = wceVar2.o0();
                obj6 = objO11;
                if (zJ3) {
                    p34 p34Var2 = new p34(h44Var2, uhlVar3, uhlVar2, (byte) 0);
                    wceVar2.R0(p34Var2);
                    obj6 = p34Var2;
                } else {
                    p34 p34Var3 = new p34(h44Var2, uhlVar3, uhlVar2, (byte) 0);
                    wceVar2.R0(p34Var3);
                    obj6 = p34Var3;
                }
                szr.b(function4, owx.a(o7lVarD2, unit2, (PointerInputEventHandler) obj6), null, wceVar2, 0, 4);
                zBooleanValue = ((Boolean) ((Pair) uhlVar3.getValue()).b).booleanValue();
                z1oVar = (z1o) ((Pair) uhlVar3.getValue()).c;
                long j2 = z1oVar.a;
                if (zBooleanValue) {
                    wceVar2.F0(1307697407);
                    objO4 = wceVar2.o0();
                    if (objO4 == pk5Var2) {
                        z3 = false;
                        q34 q34Var2 = new q34(uhlVar3, null, false ? 1 : 0);
                        wceVar2.R0(q34Var2);
                        obj7 = q34Var2;
                    } else {
                        z3 = false;
                        obj7 = objO4;
                    }
                    isg.k(wceVar2, z1oVar, (Function2) obj7);
                    wceVar2.w(z3);
                } else {
                    wceVar2.F0(1307916515);
                    wceVar2.w(false);
                }
                d0f.e(zBooleanValue, j2, 0.0f, wceVar2, 0);
                wceVar = wceVar2;
                bool3 = bool5;
            } else {
                h44Var2 = h44Var;
                wce wceVar4 = wceVar2;
                wceVar4.w0();
                bool3 = bool2;
                wceVar = wceVar4;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new ga1((byte) 1, i, i2, (Object) h44Var2, (Object) bool3, (Object) function2);
            }
        }
        i3 |= 48;
        bool2 = bool;
        i4 = i2 & 4;
        if (i4 != 0) {
            if ((i & 384) == 0) {
                function2 = function1;
                if (wceVar2.j(function2)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            i6 = i3;
            if ((i6 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar2.t0(i6 & 1, z)) {
                if (i7 != 0) {
                    bool2 = null;
                }
                pk5Var = qk5.a;
                if (i4 != 0) {
                    objO5 = wceVar2.o0();
                    obj8 = objO5;
                    if (objO5 == pk5Var) {
                        gq3 gq3Var3 = new gq3((byte) 15);
                        wceVar2.R0(gq3Var3);
                        obj8 = gq3Var3;
                    }
                    Boolean bool8 = bool2;
                    function2 = (Function1) obj8;
                    bool4 = bool8;
                } else {
                    bool4 = bool2;
                    function2 = function2;
                }
                l8iVar = (l8i) wceVar2.n(s5j.a);
                context = (Context) wceVar2.n(AndroidCompositionLocals_androidKt.b);
                objO0 = wceVar2.o0();
                obj = objO0;
                if (objO0 == pk5Var) {
                    k4r k4rVar3 = new k4r(ebo.i(new c04((byte) 1).c));
                    dcg.H(k4rVar3);
                    h4r h4rVar4 = new h4r(k4rVar3);
                    h4rVar4.r = h4r.y;
                    wceVar2.R0(h4rVar4);
                    obj = h4rVar4;
                }
                h4rVar = (h4r) obj;
                h4rVar.getClass();
                objO1 = wceVar2.o0();
                obj2 = objO1;
                if (objO1 == pk5Var) {
                    kqw kqwVarD7 = b.d(null, vlfVar);
                    wceVar2.R0(kqwVarD7);
                    obj2 = kqwVarD7;
                }
                uhlVar = (uhl) obj2;
                objO2 = wceVar2.o0();
                obj3 = objO2;
                if (objO2 == pk5Var) {
                    kqw kqwVarD8 = b.d(null, vlfVar);
                    wceVar2.R0(kqwVarD8);
                    obj3 = kqwVarD8;
                }
                uhlVar2 = (uhl) obj3;
                qq10 qq10Var3 = new qq10();
                arrayList = qq10Var3.a;
                arrayList.add(h4rVar);
                arrayList.add(h44Var.a);
                bool5 = bool4;
                oo3.w("UseCase must not be empty.", !arrayList.isEmpty());
                arrayList2 = qq10Var3.b;
                it = arrayList2.iterator();
                if (!it.hasNext()) {
                    throw u.e(it);
                }
                dgnVar = new dgn((Object) arrayList, (Object) arrayList2, (byte) 28);
                boolean zJ6 = wceVar2.j(context);
                if ((i6 & 896) == 256) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                zJ = zJ6 | z2 | wceVar2.j(l8iVar) | wceVar2.j(dgnVar) | wceVar2.j(h4rVar) | wceVar2.j(h44Var);
                Object objO12 = wceVar2.o0();
                if (zJ) {
                    pk5Var2 = pk5Var;
                    o34Var = new o34(context, function2, l8iVar, dgnVar, h4rVar, h44Var, uhlVar, uhlVar2, null);
                    h44Var2 = h44Var;
                    wceVar2.R0(o34Var);
                } else {
                    pk5Var2 = pk5Var;
                    o34Var = new o34(context, function2, l8iVar, dgnVar, h4rVar, h44Var, uhlVar, uhlVar2, null);
                    h44Var2 = h44Var;
                    wceVar2.R0(o34Var);
                }
                isg.k(wceVar2, 1, (Function2) o34Var);
                objO3 = wceVar2.o0();
                obj4 = objO3;
                if (objO3 == pk5Var2) {
                    kqw kqwVarD9 = b.d(new Pair(Boolean.FALSE, new z1o(9205357640488583168L)), vlfVar);
                    wceVar2.R0(kqwVarD9);
                    obj4 = kqwVarD9;
                }
                uhlVar3 = (uhl) obj4;
                nie.d(h44Var2.b, bool5, wceVar2, i6 & SyslogConstants.LOG_ALERT);
                zJ2 = wceVar2.j(h44Var2);
                Object objO13 = wceVar2.o0();
                obj5 = objO13;
                if (zJ2) {
                    w1 w1Var4 = new w1(h44Var2, (byte) 29);
                    wceVar2.R0(w1Var4);
                    obj5 = w1Var4;
                } else {
                    w1 w1Var5 = new w1(h44Var2, (byte) 29);
                    wceVar2.R0(w1Var5);
                    obj5 = w1Var5;
                }
                Function1 function5 = (Function1) obj5;
                o7l o7lVarD3 = phw.d(l7l.b, 1.0f);
                Unit unit3 = Unit.a;
                zJ3 = wceVar2.j(h44Var2);
                Object objO14 = wceVar2.o0();
                obj6 = objO14;
                if (zJ3) {
                    p34 p34Var4 = new p34(h44Var2, uhlVar3, uhlVar2, (byte) 0);
                    wceVar2.R0(p34Var4);
                    obj6 = p34Var4;
                } else {
                    p34 p34Var5 = new p34(h44Var2, uhlVar3, uhlVar2, (byte) 0);
                    wceVar2.R0(p34Var5);
                    obj6 = p34Var5;
                }
                szr.b(function5, owx.a(o7lVarD3, unit3, (PointerInputEventHandler) obj6), null, wceVar2, 0, 4);
                zBooleanValue = ((Boolean) ((Pair) uhlVar3.getValue()).b).booleanValue();
                z1oVar = (z1o) ((Pair) uhlVar3.getValue()).c;
                long j3 = z1oVar.a;
                if (zBooleanValue) {
                    wceVar2.F0(1307697407);
                    objO4 = wceVar2.o0();
                    if (objO4 == pk5Var2) {
                        z3 = false;
                        q34 q34Var3 = new q34(uhlVar3, null, false ? 1 : 0);
                        wceVar2.R0(q34Var3);
                        obj7 = q34Var3;
                    } else {
                        z3 = false;
                        obj7 = objO4;
                    }
                    isg.k(wceVar2, z1oVar, (Function2) obj7);
                    wceVar2.w(z3);
                } else {
                    wceVar2.F0(1307916515);
                    wceVar2.w(false);
                }
                d0f.e(zBooleanValue, j3, 0.0f, wceVar2, 0);
                wceVar = wceVar2;
                bool3 = bool5;
            } else {
                h44Var2 = h44Var;
                wce wceVar5 = wceVar2;
                wceVar5.w0();
                bool3 = bool2;
                wceVar = wceVar5;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new ga1((byte) 1, i, i2, (Object) h44Var2, (Object) bool3, (Object) function2);
            }
        }
        i3 |= 384;
        function2 = function1;
        i6 = i3;
        if ((i6 & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar2.t0(i6 & 1, z)) {
            if (i7 != 0) {
                bool2 = null;
            }
            pk5Var = qk5.a;
            if (i4 != 0) {
                objO5 = wceVar2.o0();
                obj8 = objO5;
                if (objO5 == pk5Var) {
                    gq3 gq3Var4 = new gq3((byte) 15);
                    wceVar2.R0(gq3Var4);
                    obj8 = gq3Var4;
                }
                Boolean bool9 = bool2;
                function2 = (Function1) obj8;
                bool4 = bool9;
            } else {
                bool4 = bool2;
                function2 = function2;
            }
            l8iVar = (l8i) wceVar2.n(s5j.a);
            context = (Context) wceVar2.n(AndroidCompositionLocals_androidKt.b);
            objO0 = wceVar2.o0();
            obj = objO0;
            if (objO0 == pk5Var) {
                k4r k4rVar4 = new k4r(ebo.i(new c04((byte) 1).c));
                dcg.H(k4rVar4);
                h4r h4rVar5 = new h4r(k4rVar4);
                h4rVar5.r = h4r.y;
                wceVar2.R0(h4rVar5);
                obj = h4rVar5;
            }
            h4rVar = (h4r) obj;
            h4rVar.getClass();
            objO1 = wceVar2.o0();
            obj2 = objO1;
            if (objO1 == pk5Var) {
                kqw kqwVarD10 = b.d(null, vlfVar);
                wceVar2.R0(kqwVarD10);
                obj2 = kqwVarD10;
            }
            uhlVar = (uhl) obj2;
            objO2 = wceVar2.o0();
            obj3 = objO2;
            if (objO2 == pk5Var) {
                kqw kqwVarD11 = b.d(null, vlfVar);
                wceVar2.R0(kqwVarD11);
                obj3 = kqwVarD11;
            }
            uhlVar2 = (uhl) obj3;
            qq10 qq10Var4 = new qq10();
            arrayList = qq10Var4.a;
            arrayList.add(h4rVar);
            arrayList.add(h44Var.a);
            bool5 = bool4;
            oo3.w("UseCase must not be empty.", !arrayList.isEmpty());
            arrayList2 = qq10Var4.b;
            it = arrayList2.iterator();
            if (!it.hasNext()) {
                throw u.e(it);
            }
            dgnVar = new dgn((Object) arrayList, (Object) arrayList2, (byte) 28);
            boolean zJ7 = wceVar2.j(context);
            if ((i6 & 896) == 256) {
                z2 = true;
            } else {
                z2 = false;
            }
            zJ = zJ7 | z2 | wceVar2.j(l8iVar) | wceVar2.j(dgnVar) | wceVar2.j(h4rVar) | wceVar2.j(h44Var);
            Object objO15 = wceVar2.o0();
            if (zJ) {
                pk5Var2 = pk5Var;
                o34Var = new o34(context, function2, l8iVar, dgnVar, h4rVar, h44Var, uhlVar, uhlVar2, null);
                h44Var2 = h44Var;
                wceVar2.R0(o34Var);
            } else {
                pk5Var2 = pk5Var;
                o34Var = new o34(context, function2, l8iVar, dgnVar, h4rVar, h44Var, uhlVar, uhlVar2, null);
                h44Var2 = h44Var;
                wceVar2.R0(o34Var);
            }
            isg.k(wceVar2, 1, (Function2) o34Var);
            objO3 = wceVar2.o0();
            obj4 = objO3;
            if (objO3 == pk5Var2) {
                kqw kqwVarD12 = b.d(new Pair(Boolean.FALSE, new z1o(9205357640488583168L)), vlfVar);
                wceVar2.R0(kqwVarD12);
                obj4 = kqwVarD12;
            }
            uhlVar3 = (uhl) obj4;
            nie.d(h44Var2.b, bool5, wceVar2, i6 & SyslogConstants.LOG_ALERT);
            zJ2 = wceVar2.j(h44Var2);
            Object objO16 = wceVar2.o0();
            obj5 = objO16;
            if (zJ2) {
                w1 w1Var6 = new w1(h44Var2, (byte) 29);
                wceVar2.R0(w1Var6);
                obj5 = w1Var6;
            } else {
                w1 w1Var7 = new w1(h44Var2, (byte) 29);
                wceVar2.R0(w1Var7);
                obj5 = w1Var7;
            }
            Function1 function6 = (Function1) obj5;
            o7l o7lVarD4 = phw.d(l7l.b, 1.0f);
            Unit unit4 = Unit.a;
            zJ3 = wceVar2.j(h44Var2);
            Object objO17 = wceVar2.o0();
            obj6 = objO17;
            if (zJ3) {
                p34 p34Var6 = new p34(h44Var2, uhlVar3, uhlVar2, (byte) 0);
                wceVar2.R0(p34Var6);
                obj6 = p34Var6;
            } else {
                p34 p34Var7 = new p34(h44Var2, uhlVar3, uhlVar2, (byte) 0);
                wceVar2.R0(p34Var7);
                obj6 = p34Var7;
            }
            szr.b(function6, owx.a(o7lVarD4, unit4, (PointerInputEventHandler) obj6), null, wceVar2, 0, 4);
            zBooleanValue = ((Boolean) ((Pair) uhlVar3.getValue()).b).booleanValue();
            z1oVar = (z1o) ((Pair) uhlVar3.getValue()).c;
            long j4 = z1oVar.a;
            if (zBooleanValue) {
                wceVar2.F0(1307697407);
                objO4 = wceVar2.o0();
                if (objO4 == pk5Var2) {
                    z3 = false;
                    q34 q34Var4 = new q34(uhlVar3, null, false ? 1 : 0);
                    wceVar2.R0(q34Var4);
                    obj7 = q34Var4;
                } else {
                    z3 = false;
                    obj7 = objO4;
                }
                isg.k(wceVar2, z1oVar, (Function2) obj7);
                wceVar2.w(z3);
            } else {
                wceVar2.F0(1307916515);
                wceVar2.w(false);
            }
            d0f.e(zBooleanValue, j4, 0.0f, wceVar2, 0);
            wceVar = wceVar2;
            bool3 = bool5;
        } else {
            h44Var2 = h44Var;
            wce wceVar6 = wceVar2;
            wceVar6.w0();
            bool3 = bool2;
            wceVar = wceVar6;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ga1((byte) 1, i, i2, (Object) h44Var2, (Object) bool3, (Object) function2);
        }
    }

    public static final void d(pp5 pp5Var, Function0 function0, Function1 function1, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        function0.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(469636684);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(pp5Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.j(function1) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.h(o7lVar) ? 2048 : 1024;
        }
        if (!wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            wceVar.w0();
        } else if (pp5Var.e != null) {
            wceVar.F0(-2056772417);
            int i3 = i2;
            rvp rvpVar = pp5Var.e;
            int i4 = i3 & 14;
            rvp rvpVar2 = rvp.d;
            int i5 = i3 << 3;
            g(pp5Var, rvpVar, function0, function1, o7lVar, wceVar, (i5 & 57344) | i4 | (i5 & 896) | (i5 & 7168));
            wceVar.w(false);
        } else {
            int i6 = i2;
            wceVar.F0(-2056524355);
            q(pp5Var, function0, o7lVar, wceVar, (i6 & 126) | ((i6 >> 3) & 896));
            wceVar.w(false);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ee((Object) pp5Var, (Object) function0, (Object) function1, (Object) o7lVar, i, (byte) 8);
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [boolean[], java.io.Serializable] */
    public static Boolean d0(Collection collection, ex7 ex7Var, Function1 function1) {
        if (collection != null) {
            return (Boolean) C(collection, ex7Var, new dx7(function1, new boolean[1], (byte) 0));
        }
        a(7);
        throw null;
    }

    public static final void e(pp00 pp00Var, o7l o7lVar, u2d u2dVar, Function1 function1, gh5 gh5Var, rk5 rk5Var, int i) {
        u2d u2dVar2;
        Function1 function2;
        pp00 pp00Var2 = pp00Var;
        df1 df1Var = pp00Var2.a;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1877370462);
        int i2 = (i & 6) == 0 ? (wceVar.h(pp00Var2) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= wceVar.h(o7lVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            u2dVar2 = u2dVar;
            i2 |= wceVar.j(u2dVar2) ? 256 : 128;
        } else {
            u2dVar2 = u2dVar;
        }
        int i3 = i2 | 3072;
        if ((i & 24576) == 0) {
            i3 |= wceVar.j(gh5Var) ? 16384 : 8192;
        }
        if (wceVar.t0(i3 & 1, (i3 & 9363) != 9362)) {
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = qa0.H;
                wceVar.R0(objO0);
            }
            Function1 function3 = (Function1) objO0;
            Object objO1 = wceVar.o0();
            Object obj = objO1;
            if (objO1 == pk5Var) {
                SnapshotStateList snapshotStateList = new SnapshotStateList();
                snapshotStateList.add(df1Var.j0());
                wceVar.R0(snapshotStateList);
                obj = snapshotStateList;
            }
            SnapshotStateList snapshotStateList2 = (SnapshotStateList) obj;
            Object objO2 = wceVar.o0();
            if (objO2 == pk5Var) {
                long[] jArr = juu.a;
                objO2 = new nhl();
                wceVar.R0(objO2);
            }
            nhl nhlVar = (nhl) objO2;
            nqw nqwVar = (nqw) pp00Var2.d;
            if (Intrinsics.f(df1Var.j0(), nqwVar.getValue())) {
                wceVar.F0(321145192);
                if (snapshotStateList2.size() == 1 && Intrinsics.f(snapshotStateList2.get(0), nqwVar.getValue())) {
                    wceVar.F0(321469824);
                    wceVar.w(false);
                } else {
                    wceVar.F0(321279546);
                    boolean z = (i3 & 14) == 4;
                    Object objO3 = wceVar.o0();
                    if (z || objO3 == pk5Var) {
                        objO3 = new gp(pp00Var2, (byte) 15);
                        wceVar.R0(objO3);
                    }
                    oz4.A(snapshotStateList2, (Function1) objO3);
                    nhlVar.a();
                    wceVar.w(false);
                }
                wceVar.w(false);
            } else {
                wceVar.F0(321475776);
                wceVar.w(false);
            }
            if (nhlVar.b(nqwVar.getValue())) {
                wceVar.F0(322279296);
                wceVar.w(false);
            } else {
                wceVar.F0(321536443);
                ListIterator listIterator = snapshotStateList2.listIterator();
                int i4 = 0;
                while (true) {
                    uei ueiVar = (uei) listIterator;
                    if (!ueiVar.hasNext()) {
                        i4 = -1;
                        break;
                    } else if (Intrinsics.f(function3.invoke(ueiVar.next()), function3.invoke(nqwVar.getValue()))) {
                        break;
                    } else {
                        i4++;
                    }
                }
                if (i4 == -1) {
                    snapshotStateList2.add(nqwVar.getValue());
                } else {
                    snapshotStateList2.set(i4, nqwVar.getValue());
                }
                nhlVar.a();
                int size = snapshotStateList2.size();
                int i5 = 0;
                while (i5 < size) {
                    Object obj2 = snapshotStateList2.get(i5);
                    nhlVar.l(obj2, szr.K(-934471669, wceVar, new g81((Object) pp00Var2, (Object) u2dVar2, obj2, (Object) gh5Var, (byte) 1)));
                    i5++;
                    pp00Var2 = pp00Var;
                    u2dVar2 = u2dVar;
                }
                wceVar.w(false);
            }
            mok mokVarC = rj3.c(jy9.c, false);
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
            h7z.f(wceVar, mokVarC, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            wceVar.F0(-1312707512);
            int size2 = snapshotStateList2.size();
            for (int i6 = 0; i6 < size2; i6++) {
                Object obj3 = snapshotStateList2.get(i6);
                wceVar.A0(1171574969, function3.invoke(obj3));
                Function2 function4 = (Function2) nhlVar.g(obj3);
                if (function4 == null) {
                    wceVar.F0(1959122128);
                } else {
                    wceVar.F0(1171576145);
                    function4.invoke(wceVar, 0);
                }
                wceVar.w(false);
                wceVar.w(false);
            }
            wceVar.w(false);
            wceVar.w(true);
            function2 = function3;
        } else {
            wceVar.w0();
            function2 = function1;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new jz6(pp00Var, o7lVar, u2dVar, function2, gh5Var, i, (byte) 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0072  */
    /* JADX WARN: Code duplicated, block: B:48:0x007a  */
    /* JADX WARN: Code duplicated, block: B:49:0x007d  */
    /* JADX WARN: Code duplicated, block: B:51:0x0081  */
    /* JADX WARN: Code duplicated, block: B:54:0x008a  */
    /* JADX WARN: Code duplicated, block: B:55:0x008c  */
    /* JADX WARN: Code duplicated, block: B:58:0x0095 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x0097  */
    /* JADX WARN: Code duplicated, block: B:61:0x009b  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:72:? A[RETURN, SYNTHETIC] */
    public static final void f(Object obj, o7l o7lVar, u2d u2dVar, String str, gh5 gh5Var, rk5 rk5Var, int i, int i2) {
        int i3;
        String str2;
        gh5 gh5Var2;
        boolean z;
        o7l o7lVar2;
        u2d u2dVar2;
        String str3;
        f6s f6sVarE;
        int i4;
        u2d u2dVarO0;
        String str4;
        int i5;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-513216493);
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? wceVar.h(obj) : wceVar.j(obj) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i6 = i2 & 2;
        if (i6 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= wceVar.h(o7lVar) ? 32 : 16;
        }
        int i7 = i2 & 4;
        if (i7 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= wceVar.j(u2dVar) ? 256 : 128;
        }
        int i8 = i2 & 8;
        if (i8 == 0) {
            if ((i & 3072) == 0) {
                str2 = str;
                i3 |= wceVar.h(str2) ? 2048 : 1024;
            }
            if ((i & 24576) == 0) {
                gh5Var2 = gh5Var;
                if (wceVar.j(gh5Var2)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
                i3 |= i5;
            } else {
                gh5Var2 = gh5Var;
            }
            if ((i3 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i3 & 1, z)) {
                if (i6 != 0) {
                    o7lVar = l7l.b;
                }
                if (i7 != 0) {
                    u2dVarO0 = uq50.o0(0, 0, null, 7);
                    i4 = i8;
                } else {
                    i4 = i8;
                    u2dVarO0 = u2dVar;
                }
                if (i4 != 0) {
                    str4 = "Crossfade";
                } else {
                    str4 = str2;
                }
                o7l o7lVar3 = o7lVar;
                e(hzg.f0(obj, str4, wceVar, (i3 & 14) | ((i3 >> 6) & SyslogConstants.LOG_ALERT), 0), o7lVar3, u2dVarO0, null, gh5Var2, wceVar, i3 & 58352);
                u2dVar2 = u2dVarO0;
                str3 = str4;
                o7lVar2 = o7lVar3;
            } else {
                wceVar.w0();
                o7lVar2 = o7lVar;
                u2dVar2 = u2dVar;
                str3 = str2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new f61((byte) 2, i, i2, gh5Var, o7lVar2, obj, u2dVar2, str3);
            }
        }
        i3 |= 3072;
        str2 = str;
        if ((i & 24576) == 0) {
            gh5Var2 = gh5Var;
            if (wceVar.j(gh5Var2)) {
                i5 = 16384;
            } else {
                i5 = 8192;
            }
            i3 |= i5;
        } else {
            gh5Var2 = gh5Var;
        }
        if ((i3 & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar.t0(i3 & 1, z)) {
            if (i6 != 0) {
                o7lVar = l7l.b;
            }
            if (i7 != 0) {
                u2dVarO0 = uq50.o0(0, 0, null, 7);
                i4 = i8;
            } else {
                i4 = i8;
                u2dVarO0 = u2dVar;
            }
            if (i4 != 0) {
                str4 = "Crossfade";
            } else {
                str4 = str2;
            }
            o7l o7lVar4 = o7lVar;
            e(hzg.f0(obj, str4, wceVar, (i3 & 14) | ((i3 >> 6) & SyslogConstants.LOG_ALERT), 0), o7lVar4, u2dVarO0, null, gh5Var2, wceVar, i3 & 58352);
            u2dVar2 = u2dVarO0;
            str3 = str4;
            o7lVar2 = o7lVar4;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
            u2dVar2 = u2dVar;
            str3 = str2;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new f61((byte) 2, i, i2, gh5Var, o7lVar2, obj, u2dVar2, str3);
        }
    }

    public static final void g(pp5 pp5Var, rvp rvpVar, Function0 function0, Function1 function1, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        Function0 function2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1673971902);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(pp5Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? wceVar.h(rvpVar) : wceVar.j(rvpVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            function2 = function0;
            i2 |= wceVar.j(function2) ? 256 : 128;
        } else {
            function2 = function0;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.j(function1) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar.h(o7lVar) ? 16384 : 8192;
        }
        int i3 = i2;
        byte b2 = 0;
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
            int i4 = i3 & 7168;
            boolean z = i4 == 2048;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z || objO0 == pk5Var) {
                objO0 = new lp5(function1, b2);
                wceVar.R0(objO0);
            }
            Function1 function3 = (Function1) objO0;
            boolean z2 = i4 == 2048;
            Object objO1 = wceVar.o0();
            if (z2 || objO1 == pk5Var) {
                objO1 = new q0(function1, (byte) 29);
                wceVar.R0(objO1);
            }
            Function0 function4 = (Function0) objO1;
            boolean z3 = i4 == 2048;
            Object objO2 = wceVar.o0();
            if (z3 || objO2 == pk5Var) {
                objO2 = new kp5(function1, b2);
                wceVar.R0(objO2);
            }
            rvp rvpVar2 = rvp.d;
            q2j.e(rvpVar, function2, function3, function4, (Function0) objO2, null, wceVar, (i3 >> 3) & 126);
            e78.d(wceVar, phw.g(l7l.b, y29.C));
            doj.d(pp5Var, null, wceVar, i3 & 14);
            vlf vlfVar = vlf.u;
            vlfVar.J(pp5Var.c, null, null, null, viy.Size200, 0, 0, null, null, null, wceVar, 24576, 1006);
            cpy cpyVar = pp5Var.d;
            uiy uiyVar = uiy.Size200;
            mx8 mx8Var = zfx.a;
            vlfVar.I(cpyVar, null, null, o29.d, uiyVar, 0, 0, null, null, null, wceVar, 24576, 0, 998);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ob((Object) pp5Var, (Object) rvpVar, (Object) function0, (Object) function1, (Object) o7lVar, i, (byte) 8);
        }
    }

    public static final void h(int i, rk5 rk5Var, o7l o7lVar, String str, String str2) {
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1692376941);
        int i2 = i | (wceVar.h(str) ? 4 : 2) | (wceVar.h(str2) ? 32 : 16) | 384;
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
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
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            vlf vlfVar = vlf.u;
            apy apyVarF = dpy.f(str);
            uiy uiyVar = uiy.Size200;
            mx8 mx8Var = zfx.a;
            vlfVar.I(apyVarF, null, null, o29.d, uiyVar, 0, 0, null, null, null, wceVar, 24576, 0, 998);
            zfx.b.getClass();
            e78.d(wceVar, phw.g(l7lVar, y29.A));
            vlfVar.I(dpy.f(str2), null, null, l29.d, uiyVar, 0, 0, null, null, null, wceVar, 24576, 0, 998);
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new rsd(str, str2, o7lVar2, i, (byte) 2);
        }
    }

    public static final void i(s6w s6wVar, ztb ztbVar, q3c q3cVar, hvb hvbVar, c cVar, ylb ylbVar, qtb qtbVar, rk5 rk5Var, int i) {
        int i2;
        wce wceVar;
        int i3;
        int i4;
        pk5 pk5Var;
        int i5;
        wce wceVar2;
        Function0 function0;
        int i6;
        wce wceVar3 = (wce) rk5Var;
        wceVar3.H0(-2132951554);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? wceVar3.h(s6wVar) : wceVar3.j(s6wVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar3.h(ztbVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar3.h(q3cVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= (i & 4096) == 0 ? wceVar3.h(hvbVar) : wceVar3.j(hvbVar) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= (i & 32768) == 0 ? wceVar3.h(cVar) : wceVar3.j(cVar) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= wceVar3.j(ylbVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((1572864 & i) == 0) {
            i2 |= wceVar3.h(qtbVar) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if (wceVar3.t0(i2 & 1, (599187 & i2) != 599186)) {
            uhl uhlVarT = hvo.t(q3cVar.C2, null, null, null, null, wceVar3, 48, 14);
            g1s g1sVar = q3cVar.R1;
            nw3 nw3Var = q3cVar.W1;
            k1d k1dVar = ylbVar.d;
            Resources resources = ylbVar.e;
            g1s g1sVar2 = q3cVar.d.d;
            g1s g1sVar3 = q3cVar.G2;
            g1sVar.getClass();
            nw3Var.getClass();
            k1dVar.getClass();
            g1sVar3.getClass();
            resources.getClass();
            gsj gsjVar = new gsj((byte) 5);
            ebu ebuVar = j740.f;
            p310.e(2, gsjVar);
            uhl uhlVarT2 = hvo.t(j740.v(new s4j(ut3.f0(g1sVar, nw3Var, j740.w(g1sVar2, ebuVar, gsjVar), j740.v(g1sVar3), new rzj(k1dVar, null)), resources, (byte) 2)), bfo.e, null, null, null, wceVar3, 0, 14);
            int i7 = i2 & 896;
            boolean z = i7 == 256;
            Object objO0 = wceVar3.o0();
            pk5 pk5Var2 = qk5.a;
            if (z || objO0 == pk5Var2) {
                i3 = i2;
                i4 = i7;
                pk5Var = pk5Var2;
                i5 = ByteChannelKt.CHANNEL_MAX_SIZE;
                wceVar2 = wceVar3;
                ijb ijbVar = new ijb(0, q3cVar, q3c.class, "onErrorNullStateClicked", "onErrorNullStateClicked()V", 0, (byte) 11);
                wceVar2.R0(ijbVar);
                objO0 = ijbVar;
            } else {
                i3 = i2;
                i4 = i7;
                pk5Var = pk5Var2;
                wceVar2 = wceVar3;
                i5 = ByteChannelKt.CHANNEL_MAX_SIZE;
            }
            Function0 function1 = (Function0) ((dfh) objO0);
            bfo bfoVar = (bfo) uhlVarT2.getValue();
            boolean z2 = (3670016 & i3) == i5;
            Object objO1 = wceVar2.o0();
            pk5 pk5Var3 = pk5Var;
            if (z2 || objO1 == pk5Var3) {
                objO1 = new c1(qtbVar, (byte) 11);
                wceVar2.R0(objO1);
            }
            Function1 function2 = (Function1) objO1;
            Function0 function3 = qtbVar.b;
            boolean z3 = i4 == 256;
            Object objO2 = wceVar2.o0();
            if (z3 || objO2 == pk5Var3) {
                function0 = function3;
                i6 = 256;
                ijb ijbVar2 = new ijb(0, q3cVar, q3c.class, "onZoomOutClick", "onZoomOutClick()V", 0, (byte) 12);
                wceVar2.R0(ijbVar2);
                objO2 = ijbVar2;
            } else {
                function0 = function3;
                i6 = 256;
            }
            Function0 function4 = (Function0) ((dfh) objO2);
            boolean z4 = (57344 & i3) == 16384 || ((i3 & 32768) != 0 && wceVar2.j(cVar));
            Object objO3 = wceVar2.o0();
            if (z4 || objO3 == pk5Var3) {
                objO3 = new ijb(0, cVar, c.class, "navigateToInput", "navigateToInput()V", 0, HttpConstants.CR);
                wceVar2.R0(objO3);
            }
            Function0 function5 = (Function0) ((dfh) objO3);
            boolean z5 = i4 == i6;
            Object objO4 = wceVar2.o0();
            if (z5 || objO4 == pk5Var3) {
                objO4 = new adb(1, q3cVar, q3c.class, "onExploreListParkCardClick", "onExploreListParkCardClick(J)V", 0, (byte) 11);
                wceVar2.R0(objO4);
            }
            Function1 function6 = (Function1) ((dfh) objO4);
            boolean z6 = (i3 & 7168) == 2048 || ((i3 & 4096) != 0 && wceVar2.j(hvbVar));
            Object objO5 = wceVar2.o0();
            if (z6 || objO5 == pk5Var3) {
                objO5 = new stb(hvbVar, (byte) 0);
                wceVar2.R0(objO5);
            }
            t2j.u(ztbVar, s6wVar, function1, uhlVarT, bfoVar, function2, function0, function4, function5, function6, (Function1) objO5, qtbVar.c, null, wceVar2, ((i3 >> 3) & 14) | ((i3 << 3) & SyslogConstants.LOG_ALERT));
            wceVar = wceVar2;
        } else {
            wceVar = wceVar3;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new iq3((Object) s6wVar, (Object) ztbVar, (Object) q3cVar, (Object) hvbVar, (Object) cVar, (Object) ylbVar, (Object) qtbVar, i, (byte) 5);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x017e  */
    /* JADX WARN: Code duplicated, block: B:132:0x0237  */
    /* JADX WARN: Code duplicated, block: B:133:0x023a  */
    /* JADX WARN: Code duplicated, block: B:136:0x0242  */
    /* JADX WARN: Code duplicated, block: B:138:0x0246  */
    /* JADX WARN: Code duplicated, block: B:139:0x0249  */
    /* JADX WARN: Code duplicated, block: B:140:0x024c  */
    /* JADX WARN: Code duplicated, block: B:144:0x026f  */
    /* JADX WARN: Code duplicated, block: B:145:0x0272  */
    /* JADX WARN: Code duplicated, block: B:148:0x027a  */
    /* JADX WARN: Code duplicated, block: B:151:0x0280  */
    /* JADX WARN: Code duplicated, block: B:152:0x0287  */
    /* JADX WARN: Code duplicated, block: B:156:0x02af  */
    /* JADX WARN: Code duplicated, block: B:157:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:160:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:163:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:164:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:168:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:169:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:172:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:175:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:179:0x030f  */
    /* JADX WARN: Code duplicated, block: B:185:0x031d  */
    /* JADX WARN: Code duplicated, block: B:188:0x0324  */
    /* JADX WARN: Code duplicated, block: B:194:0x0332  */
    /* JADX WARN: Code duplicated, block: B:197:0x033b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:198:0x033d  */
    /* JADX WARN: Code duplicated, block: B:201:0x034d  */
    /* JADX WARN: Code duplicated, block: B:202:0x0350  */
    /* JADX WARN: Code duplicated, block: B:205:0x0358 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:206:0x035a  */
    /* JADX WARN: Code duplicated, block: B:209:0x0367  */
    /* JADX WARN: Code duplicated, block: B:212:0x036f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:213:0x0371  */
    public static final void j(s6w s6wVar, r3c r3cVar, e1i e1iVar, ccb ccbVar, q3c q3cVar, hvb hvbVar, ylb ylbVar, qtb qtbVar, rk5 rk5Var, int i) {
        ccb ccbVar2;
        wce wceVar;
        boolean z;
        Object bebVar;
        Object adbVar;
        boolean z2;
        int i2;
        pk5 pk5Var;
        int i3;
        pk5 pk5Var2;
        pk5 pk5Var3;
        boolean z3;
        Object objO0;
        pk5 pk5Var4;
        pk5 pk5Var5;
        Function1 function1;
        Function0 function0;
        boolean z4;
        Object objO1;
        pk5 pk5Var6;
        pk5 pk5Var7;
        Function1 function2;
        Function0 function3;
        Function1 function4;
        boolean z5;
        Object objO2;
        pk5 pk5Var8;
        pk5 pk5Var9;
        Function1 function5;
        q3c q3cVar2;
        boolean z6;
        Object objO3;
        byte b2;
        pk5 pk5Var10;
        boolean z7;
        boolean z8;
        boolean z9;
        Object objO4;
        boolean z10;
        Object objO5;
        boolean z11;
        Object objO6;
        pk5 pk5Var11;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(323837999);
        int i4 = (i & 6) == 0 ? ((i & 8) == 0 ? wceVar2.h(s6wVar) : wceVar2.j(s6wVar) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i4 |= (i & 64) == 0 ? wceVar2.h(r3cVar) : wceVar2.j(r3cVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i4 |= wceVar2.h(e1iVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            ccbVar2 = ccbVar;
            i4 |= wceVar2.j(ccbVar2) ? 2048 : 1024;
        } else {
            ccbVar2 = ccbVar;
        }
        if ((i & 24576) == 0) {
            i4 |= wceVar2.h(q3cVar) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i4 |= (i & 262144) == 0 ? wceVar2.h(hvbVar) : wceVar2.j(hvbVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((1572864 & i) == 0) {
            i4 |= wceVar2.j(ylbVar) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((12582912 & i) == 0) {
            i4 |= wceVar2.h(qtbVar) ? 8388608 : 4194304;
        }
        int i5 = i4;
        if (wceVar2.t0(i5 & 1, (i5 & 4793491) != 4793490)) {
            uhl uhlVarT = hvo.t((ycd) ccbVar2.invoke(), y9a.b, null, k7i.RESUMED, null, wceVar2, 3120, 10);
            List list = (List) uhlVarT.getValue();
            q4s q4sVar = r3cVar.w;
            ft00 ft00Var = r3cVar.x;
            boolean zH = wceVar2.h(q4sVar) | wceVar2.h(list) | wceVar2.h(ft00Var);
            Object objO7 = wceVar2.o0();
            pk5 pk5Var12 = qk5.a;
            if (zH || objO7 == pk5Var12) {
                List list2 = (List) uhlVarT.getValue();
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    Iterator it = list2.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (((olb) it.next()) instanceof jlb) {
                                z = true;
                                break;
                            }
                        } else {
                            z = false;
                            break;
                        }
                    }
                } else {
                    z = false;
                    break;
                }
                m8b m8bVar = new m8b(z, r3cVar.w, ft00Var);
                if (z) {
                    objO7 = null;
                } else {
                    Iterator it2 = n8b.a.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            switch (((aeb) it2.next()).a) {
                                case 0:
                                    q4s q4sVar2 = m8bVar.b;
                                    if (q4sVar2 == null) {
                                        bebVar = null;
                                    } else {
                                        bebVar = new beb(q4sVar2);
                                    }
                                    break;
                                default:
                                    ft00 ft00Var2 = m8bVar.c;
                                    if (ft00Var2 == null) {
                                        bebVar = null;
                                    } else {
                                        bebVar = new ceb(ft00Var2);
                                    }
                                    break;
                            }
                            if (bebVar != null) {
                                objO7 = bebVar;
                            }
                        } else {
                            objO7 = null;
                        }
                    }
                }
                wceVar2.R0(objO7);
            }
            deb debVar = (deb) objO7;
            tfg tfgVarC0 = isg.c0((List) uhlVarT.getValue());
            ygz ygzVar = ylbVar.a;
            osy osyVar = (osy) ylbVar.b.invoke();
            lse lseVar = ylbVar.c;
            Function0 function6 = qtbVar.d;
            boolean z12 = r3cVar.g.a;
            int i6 = i5 & 57344;
            boolean z13 = i6 == 16384;
            Object objO8 = wceVar2.o0();
            if (z13 || objO8 == pk5Var12) {
                z2 = z12;
                i2 = i6;
                pk5Var = pk5Var12;
                i3 = 16384;
                adbVar = new adb(1, q3cVar, q3c.class, "onExploreListParkCardClick", "onExploreListParkCardClick(J)V", 0, (byte) 12);
                wceVar2.R0(adbVar);
            } else {
                z2 = z12;
                pk5Var = pk5Var12;
                i3 = 16384;
                adbVar = objO8;
                i2 = i6;
            }
            dfh dfhVar = (dfh) adbVar;
            boolean z14 = i2 == i3;
            Object objO9 = wceVar2.o0();
            if (z14) {
                pk5Var2 = pk5Var;
            } else {
                pk5 pk5Var13 = pk5Var;
                if (objO9 == pk5Var13) {
                    pk5Var2 = pk5Var13;
                } else {
                    pk5Var3 = pk5Var13;
                }
                dfh dfhVar2 = (dfh) objO9;
                if (i2 == i3) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                objO0 = wceVar2.o0();
                if (z3) {
                    pk5Var4 = pk5Var3;
                } else {
                    pk5Var11 = pk5Var3;
                    if (objO0 == pk5Var11) {
                        pk5Var4 = pk5Var11;
                    } else {
                        pk5Var5 = pk5Var11;
                    }
                    dfh dfhVar3 = (dfh) objO0;
                    function1 = qtbVar.e;
                    function0 = qtbVar.f;
                    if (i2 == i3) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    objO1 = wceVar2.o0();
                    if (z4) {
                        pk5Var6 = pk5Var5;
                    } else {
                        pk5Var6 = pk5Var5;
                        if (objO1 == pk5Var6) {
                            function2 = function1;
                            function3 = function0;
                            pk5Var7 = pk5Var6;
                        }
                        dfh dfhVar4 = (dfh) objO1;
                        function4 = qtbVar.h;
                        if (i2 == i3) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        objO2 = wceVar2.o0();
                        if (z5) {
                            pk5Var8 = pk5Var7;
                        } else {
                            pk5Var8 = pk5Var7;
                            if (objO2 == pk5Var8) {
                                function5 = function4;
                                pk5Var9 = pk5Var8;
                                q3cVar2 = q3cVar;
                            }
                            dfh dfhVar5 = (dfh) objO2;
                            if (i2 == i3) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            objO3 = wceVar2.o0();
                            b2 = 3;
                            if (z6) {
                                pk5Var10 = pk5Var9;
                            } else {
                                pk5Var10 = pk5Var9;
                                if (objO3 == pk5Var10) {
                                }
                                Function0 function7 = (Function0) objO3;
                                if ((i5 & 458752) != 131072 || ((i5 & 262144) != 0 && wceVar2.j(hvbVar))) {
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                                if ((i5 & 14) != 4 || ((i5 & 8) != 0 && wceVar2.j(s6wVar))) {
                                    z8 = true;
                                } else {
                                    z8 = false;
                                }
                                z9 = z7 | z8;
                                objO4 = wceVar2.o0();
                                if (z9 || objO4 == pk5Var10) {
                                    objO4 = new p2a(hvbVar, s6wVar, (byte) 12);
                                    wceVar2.R0(objO4);
                                }
                                Function0 function8 = (Function0) objO4;
                                Function1 function9 = (Function1) dfhVar;
                                if (i2 == i3) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                objO5 = wceVar2.o0();
                                if (z10 || objO5 == pk5Var10) {
                                    objO5 = new kkb(q3cVar2, (byte) 2);
                                    wceVar2.R0(objO5);
                                }
                                Function2 function10 = (Function2) objO5;
                                z11 = i2 == i3;
                                objO6 = wceVar2.o0();
                                if (z11 || objO6 == pk5Var10) {
                                    objO6 = new kkb(q3cVar2, b2);
                                    wceVar2.R0(objO6);
                                }
                                int i7 = i5 >> 3;
                                wceVar = wceVar2;
                                s2j.u(r3cVar, e1iVar, tfgVarC0, debVar, ygzVar, osyVar, lseVar, function6, z2, function7, function8, function9, function10, (Function2) objO6, (Function1) dfhVar2, (Function0) dfhVar3, function2, function3, null, (Function1) dfhVar4, function5, (Function1) dfhVar5, wceVar, (i7 & 14) | 8 | (i7 & SyslogConstants.LOG_ALERT));
                            }
                            objO3 = new hhb(q3cVar2, b2);
                            wceVar2.R0(objO3);
                            Function0 function11 = (Function0) objO3;
                            if ((i5 & 458752) != 131072) {
                                z7 = true;
                            } else {
                                z7 = true;
                            }
                            if ((i5 & 14) != 4) {
                                z8 = true;
                            } else {
                                z8 = true;
                            }
                            z9 = z7 | z8;
                            objO4 = wceVar2.o0();
                            if (z9) {
                                objO4 = new p2a(hvbVar, s6wVar, (byte) 12);
                                wceVar2.R0(objO4);
                            } else {
                                objO4 = new p2a(hvbVar, s6wVar, (byte) 12);
                                wceVar2.R0(objO4);
                            }
                            Function0 function12 = (Function0) objO4;
                            Function1 function13 = (Function1) dfhVar;
                            if (i2 == i3) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            objO5 = wceVar2.o0();
                            if (z10) {
                                objO5 = new kkb(q3cVar2, (byte) 2);
                                wceVar2.R0(objO5);
                            } else {
                                objO5 = new kkb(q3cVar2, (byte) 2);
                                wceVar2.R0(objO5);
                            }
                            Function2 function14 = (Function2) objO5;
                            if (i2 == i3) {
                            }
                            objO6 = wceVar2.o0();
                            if (z11) {
                                objO6 = new kkb(q3cVar2, b2);
                                wceVar2.R0(objO6);
                            } else {
                                objO6 = new kkb(q3cVar2, b2);
                                wceVar2.R0(objO6);
                            }
                            int i8 = i5 >> 3;
                            wceVar = wceVar2;
                            s2j.u(r3cVar, e1iVar, tfgVarC0, debVar, ygzVar, osyVar, lseVar, function6, z2, function11, function12, function13, function14, (Function2) objO6, (Function1) dfhVar2, (Function0) dfhVar3, function2, function3, null, (Function1) dfhVar4, function5, (Function1) dfhVar5, wceVar, (i8 & 14) | 8 | (i8 & SyslogConstants.LOG_ALERT));
                        }
                        pk5Var9 = pk5Var8;
                        function5 = function4;
                        adb adbVar2 = new adb(1, q3cVar, q3c.class, "onTripAssistantBannerViewed", "onTripAssistantBannerViewed(Lcom/alltrails/shared/trip/assistant/analytics/TripAssistantAnalyticsContext;)V", 0, (byte) 15);
                        q3cVar2 = q3cVar;
                        wceVar2.R0(adbVar2);
                        objO2 = adbVar2;
                        dfh dfhVar6 = (dfh) objO2;
                        if (i2 == i3) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        objO3 = wceVar2.o0();
                        b2 = 3;
                        if (z6) {
                            pk5Var10 = pk5Var9;
                            if (objO3 == pk5Var10) {
                            }
                            Function0 function15 = (Function0) objO3;
                            if ((i5 & 458752) != 131072) {
                                z7 = true;
                            } else {
                                z7 = true;
                            }
                            if ((i5 & 14) != 4) {
                                z8 = true;
                            } else {
                                z8 = true;
                            }
                            z9 = z7 | z8;
                            objO4 = wceVar2.o0();
                            if (z9) {
                                objO4 = new p2a(hvbVar, s6wVar, (byte) 12);
                                wceVar2.R0(objO4);
                            } else {
                                objO4 = new p2a(hvbVar, s6wVar, (byte) 12);
                                wceVar2.R0(objO4);
                            }
                            Function0 function16 = (Function0) objO4;
                            Function1 function17 = (Function1) dfhVar;
                            if (i2 == i3) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            objO5 = wceVar2.o0();
                            if (z10) {
                                objO5 = new kkb(q3cVar2, (byte) 2);
                                wceVar2.R0(objO5);
                            } else {
                                objO5 = new kkb(q3cVar2, (byte) 2);
                                wceVar2.R0(objO5);
                            }
                            Function2 function18 = (Function2) objO5;
                            if (i2 == i3) {
                            }
                            objO6 = wceVar2.o0();
                            if (z11) {
                                objO6 = new kkb(q3cVar2, b2);
                                wceVar2.R0(objO6);
                            } else {
                                objO6 = new kkb(q3cVar2, b2);
                                wceVar2.R0(objO6);
                            }
                            int i9 = i5 >> 3;
                            wceVar = wceVar2;
                            s2j.u(r3cVar, e1iVar, tfgVarC0, debVar, ygzVar, osyVar, lseVar, function6, z2, function15, function16, function17, function18, (Function2) objO6, (Function1) dfhVar2, (Function0) dfhVar3, function2, function3, null, (Function1) dfhVar4, function5, (Function1) dfhVar6, wceVar, (i9 & 14) | 8 | (i9 & SyslogConstants.LOG_ALERT));
                        } else {
                            pk5Var10 = pk5Var9;
                        }
                        objO3 = new hhb(q3cVar2, b2);
                        wceVar2.R0(objO3);
                        Function0 function19 = (Function0) objO3;
                        if ((i5 & 458752) != 131072) {
                            z7 = true;
                        } else {
                            z7 = true;
                        }
                        if ((i5 & 14) != 4) {
                            z8 = true;
                        } else {
                            z8 = true;
                        }
                        z9 = z7 | z8;
                        objO4 = wceVar2.o0();
                        if (z9) {
                            objO4 = new p2a(hvbVar, s6wVar, (byte) 12);
                            wceVar2.R0(objO4);
                        } else {
                            objO4 = new p2a(hvbVar, s6wVar, (byte) 12);
                            wceVar2.R0(objO4);
                        }
                        Function0 function110 = (Function0) objO4;
                        Function1 function111 = (Function1) dfhVar;
                        if (i2 == i3) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        objO5 = wceVar2.o0();
                        if (z10) {
                            objO5 = new kkb(q3cVar2, (byte) 2);
                            wceVar2.R0(objO5);
                        } else {
                            objO5 = new kkb(q3cVar2, (byte) 2);
                            wceVar2.R0(objO5);
                        }
                        Function2 function112 = (Function2) objO5;
                        if (i2 == i3) {
                        }
                        objO6 = wceVar2.o0();
                        if (z11) {
                            objO6 = new kkb(q3cVar2, b2);
                            wceVar2.R0(objO6);
                        } else {
                            objO6 = new kkb(q3cVar2, b2);
                            wceVar2.R0(objO6);
                        }
                        int i10 = i5 >> 3;
                        wceVar = wceVar2;
                        s2j.u(r3cVar, e1iVar, tfgVarC0, debVar, ygzVar, osyVar, lseVar, function6, z2, function19, function110, function111, function112, (Function2) objO6, (Function1) dfhVar2, (Function0) dfhVar3, function2, function3, null, (Function1) dfhVar4, function5, (Function1) dfhVar6, wceVar, (i10 & 14) | 8 | (i10 & SyslogConstants.LOG_ALERT));
                    }
                    function3 = function0;
                    function2 = function1;
                    pk5Var7 = pk5Var6;
                    adb adbVar3 = new adb(1, q3cVar, q3c.class, "onRecentlyViewedCardVisible", "onRecentlyViewedCardVisible(J)V", 0, (byte) 14);
                    wceVar2.R0(adbVar3);
                    objO1 = adbVar3;
                    dfh dfhVar7 = (dfh) objO1;
                    function4 = qtbVar.h;
                    if (i2 == i3) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    objO2 = wceVar2.o0();
                    if (z5) {
                        pk5Var8 = pk5Var7;
                        if (objO2 == pk5Var8) {
                            function5 = function4;
                            pk5Var9 = pk5Var8;
                            q3cVar2 = q3cVar;
                        }
                        dfh dfhVar8 = (dfh) objO2;
                        if (i2 == i3) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        objO3 = wceVar2.o0();
                        b2 = 3;
                        if (z6) {
                            pk5Var10 = pk5Var9;
                            if (objO3 == pk5Var10) {
                            }
                            Function0 function113 = (Function0) objO3;
                            if ((i5 & 458752) != 131072) {
                                z7 = true;
                            } else {
                                z7 = true;
                            }
                            if ((i5 & 14) != 4) {
                                z8 = true;
                            } else {
                                z8 = true;
                            }
                            z9 = z7 | z8;
                            objO4 = wceVar2.o0();
                            if (z9) {
                                objO4 = new p2a(hvbVar, s6wVar, (byte) 12);
                                wceVar2.R0(objO4);
                            } else {
                                objO4 = new p2a(hvbVar, s6wVar, (byte) 12);
                                wceVar2.R0(objO4);
                            }
                            Function0 function114 = (Function0) objO4;
                            Function1 function115 = (Function1) dfhVar;
                            if (i2 == i3) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            objO5 = wceVar2.o0();
                            if (z10) {
                                objO5 = new kkb(q3cVar2, (byte) 2);
                                wceVar2.R0(objO5);
                            } else {
                                objO5 = new kkb(q3cVar2, (byte) 2);
                                wceVar2.R0(objO5);
                            }
                            Function2 function116 = (Function2) objO5;
                            if (i2 == i3) {
                            }
                            objO6 = wceVar2.o0();
                            if (z11) {
                                objO6 = new kkb(q3cVar2, b2);
                                wceVar2.R0(objO6);
                            } else {
                                objO6 = new kkb(q3cVar2, b2);
                                wceVar2.R0(objO6);
                            }
                            int i11 = i5 >> 3;
                            wceVar = wceVar2;
                            s2j.u(r3cVar, e1iVar, tfgVarC0, debVar, ygzVar, osyVar, lseVar, function6, z2, function113, function114, function115, function116, (Function2) objO6, (Function1) dfhVar2, (Function0) dfhVar3, function2, function3, null, (Function1) dfhVar7, function5, (Function1) dfhVar8, wceVar, (i11 & 14) | 8 | (i11 & SyslogConstants.LOG_ALERT));
                        } else {
                            pk5Var10 = pk5Var9;
                        }
                        objO3 = new hhb(q3cVar2, b2);
                        wceVar2.R0(objO3);
                        Function0 function117 = (Function0) objO3;
                        if ((i5 & 458752) != 131072) {
                            z7 = true;
                        } else {
                            z7 = true;
                        }
                        if ((i5 & 14) != 4) {
                            z8 = true;
                        } else {
                            z8 = true;
                        }
                        z9 = z7 | z8;
                        objO4 = wceVar2.o0();
                        if (z9) {
                            objO4 = new p2a(hvbVar, s6wVar, (byte) 12);
                            wceVar2.R0(objO4);
                        } else {
                            objO4 = new p2a(hvbVar, s6wVar, (byte) 12);
                            wceVar2.R0(objO4);
                        }
                        Function0 function118 = (Function0) objO4;
                        Function1 function119 = (Function1) dfhVar;
                        if (i2 == i3) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        objO5 = wceVar2.o0();
                        if (z10) {
                            objO5 = new kkb(q3cVar2, (byte) 2);
                            wceVar2.R0(objO5);
                        } else {
                            objO5 = new kkb(q3cVar2, (byte) 2);
                            wceVar2.R0(objO5);
                        }
                        Function2 function1110 = (Function2) objO5;
                        if (i2 == i3) {
                        }
                        objO6 = wceVar2.o0();
                        if (z11) {
                            objO6 = new kkb(q3cVar2, b2);
                            wceVar2.R0(objO6);
                        } else {
                            objO6 = new kkb(q3cVar2, b2);
                            wceVar2.R0(objO6);
                        }
                        int i12 = i5 >> 3;
                        wceVar = wceVar2;
                        s2j.u(r3cVar, e1iVar, tfgVarC0, debVar, ygzVar, osyVar, lseVar, function6, z2, function117, function118, function119, function1110, (Function2) objO6, (Function1) dfhVar2, (Function0) dfhVar3, function2, function3, null, (Function1) dfhVar7, function5, (Function1) dfhVar8, wceVar, (i12 & 14) | 8 | (i12 & SyslogConstants.LOG_ALERT));
                    } else {
                        pk5Var8 = pk5Var7;
                    }
                    pk5Var9 = pk5Var8;
                    function5 = function4;
                    adb adbVar4 = new adb(1, q3cVar, q3c.class, "onTripAssistantBannerViewed", "onTripAssistantBannerViewed(Lcom/alltrails/shared/trip/assistant/analytics/TripAssistantAnalyticsContext;)V", 0, (byte) 15);
                    q3cVar2 = q3cVar;
                    wceVar2.R0(adbVar4);
                    objO2 = adbVar4;
                    dfh dfhVar9 = (dfh) objO2;
                    if (i2 == i3) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    objO3 = wceVar2.o0();
                    b2 = 3;
                    if (z6) {
                        pk5Var10 = pk5Var9;
                        if (objO3 == pk5Var10) {
                        }
                        Function0 function1111 = (Function0) objO3;
                        if ((i5 & 458752) != 131072) {
                            z7 = true;
                        } else {
                            z7 = true;
                        }
                        if ((i5 & 14) != 4) {
                            z8 = true;
                        } else {
                            z8 = true;
                        }
                        z9 = z7 | z8;
                        objO4 = wceVar2.o0();
                        if (z9) {
                            objO4 = new p2a(hvbVar, s6wVar, (byte) 12);
                            wceVar2.R0(objO4);
                        } else {
                            objO4 = new p2a(hvbVar, s6wVar, (byte) 12);
                            wceVar2.R0(objO4);
                        }
                        Function0 function1112 = (Function0) objO4;
                        Function1 function1113 = (Function1) dfhVar;
                        if (i2 == i3) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        objO5 = wceVar2.o0();
                        if (z10) {
                            objO5 = new kkb(q3cVar2, (byte) 2);
                            wceVar2.R0(objO5);
                        } else {
                            objO5 = new kkb(q3cVar2, (byte) 2);
                            wceVar2.R0(objO5);
                        }
                        Function2 function1114 = (Function2) objO5;
                        if (i2 == i3) {
                        }
                        objO6 = wceVar2.o0();
                        if (z11) {
                            objO6 = new kkb(q3cVar2, b2);
                            wceVar2.R0(objO6);
                        } else {
                            objO6 = new kkb(q3cVar2, b2);
                            wceVar2.R0(objO6);
                        }
                        int i13 = i5 >> 3;
                        wceVar = wceVar2;
                        s2j.u(r3cVar, e1iVar, tfgVarC0, debVar, ygzVar, osyVar, lseVar, function6, z2, function1111, function1112, function1113, function1114, (Function2) objO6, (Function1) dfhVar2, (Function0) dfhVar3, function2, function3, null, (Function1) dfhVar7, function5, (Function1) dfhVar9, wceVar, (i13 & 14) | 8 | (i13 & SyslogConstants.LOG_ALERT));
                    } else {
                        pk5Var10 = pk5Var9;
                    }
                    objO3 = new hhb(q3cVar2, b2);
                    wceVar2.R0(objO3);
                    Function0 function1115 = (Function0) objO3;
                    if ((i5 & 458752) != 131072) {
                        z7 = true;
                    } else {
                        z7 = true;
                    }
                    if ((i5 & 14) != 4) {
                        z8 = true;
                    } else {
                        z8 = true;
                    }
                    z9 = z7 | z8;
                    objO4 = wceVar2.o0();
                    if (z9) {
                        objO4 = new p2a(hvbVar, s6wVar, (byte) 12);
                        wceVar2.R0(objO4);
                    } else {
                        objO4 = new p2a(hvbVar, s6wVar, (byte) 12);
                        wceVar2.R0(objO4);
                    }
                    Function0 function1116 = (Function0) objO4;
                    Function1 function1117 = (Function1) dfhVar;
                    if (i2 == i3) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    objO5 = wceVar2.o0();
                    if (z10) {
                        objO5 = new kkb(q3cVar2, (byte) 2);
                        wceVar2.R0(objO5);
                    } else {
                        objO5 = new kkb(q3cVar2, (byte) 2);
                        wceVar2.R0(objO5);
                    }
                    Function2 function1118 = (Function2) objO5;
                    if (i2 == i3) {
                    }
                    objO6 = wceVar2.o0();
                    if (z11) {
                        objO6 = new kkb(q3cVar2, b2);
                        wceVar2.R0(objO6);
                    } else {
                        objO6 = new kkb(q3cVar2, b2);
                        wceVar2.R0(objO6);
                    }
                    int i14 = i5 >> 3;
                    wceVar = wceVar2;
                    s2j.u(r3cVar, e1iVar, tfgVarC0, debVar, ygzVar, osyVar, lseVar, function6, z2, function1115, function1116, function1117, function1118, (Function2) objO6, (Function1) dfhVar2, (Function0) dfhVar3, function2, function3, null, (Function1) dfhVar7, function5, (Function1) dfhVar9, wceVar, (i14 & 14) | 8 | (i14 & SyslogConstants.LOG_ALERT));
                }
                pk5Var5 = pk5Var4;
                ijb ijbVar = new ijb(0, q3cVar, q3c.class, "onResultsListScrollPositionReset", "onResultsListScrollPositionReset()V", 0, (byte) 14);
                wceVar2.R0(ijbVar);
                objO0 = ijbVar;
                dfh dfhVar10 = (dfh) objO0;
                function1 = qtbVar.e;
                function0 = qtbVar.f;
                if (i2 == i3) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                objO1 = wceVar2.o0();
                if (z4) {
                    pk5Var6 = pk5Var5;
                    if (objO1 == pk5Var6) {
                        function2 = function1;
                        function3 = function0;
                        pk5Var7 = pk5Var6;
                    }
                    dfh dfhVar11 = (dfh) objO1;
                    function4 = qtbVar.h;
                    if (i2 == i3) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    objO2 = wceVar2.o0();
                    if (z5) {
                        pk5Var8 = pk5Var7;
                        if (objO2 == pk5Var8) {
                            function5 = function4;
                            pk5Var9 = pk5Var8;
                            q3cVar2 = q3cVar;
                        }
                        dfh dfhVar12 = (dfh) objO2;
                        if (i2 == i3) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        objO3 = wceVar2.o0();
                        b2 = 3;
                        if (z6) {
                            pk5Var10 = pk5Var9;
                            if (objO3 == pk5Var10) {
                            }
                            Function0 function1119 = (Function0) objO3;
                            if ((i5 & 458752) != 131072) {
                                z7 = true;
                            } else {
                                z7 = true;
                            }
                            if ((i5 & 14) != 4) {
                                z8 = true;
                            } else {
                                z8 = true;
                            }
                            z9 = z7 | z8;
                            objO4 = wceVar2.o0();
                            if (z9) {
                                objO4 = new p2a(hvbVar, s6wVar, (byte) 12);
                                wceVar2.R0(objO4);
                            } else {
                                objO4 = new p2a(hvbVar, s6wVar, (byte) 12);
                                wceVar2.R0(objO4);
                            }
                            Function0 function11110 = (Function0) objO4;
                            Function1 function11111 = (Function1) dfhVar;
                            if (i2 == i3) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            objO5 = wceVar2.o0();
                            if (z10) {
                                objO5 = new kkb(q3cVar2, (byte) 2);
                                wceVar2.R0(objO5);
                            } else {
                                objO5 = new kkb(q3cVar2, (byte) 2);
                                wceVar2.R0(objO5);
                            }
                            Function2 function11112 = (Function2) objO5;
                            if (i2 == i3) {
                            }
                            objO6 = wceVar2.o0();
                            if (z11) {
                                objO6 = new kkb(q3cVar2, b2);
                                wceVar2.R0(objO6);
                            } else {
                                objO6 = new kkb(q3cVar2, b2);
                                wceVar2.R0(objO6);
                            }
                            int i15 = i5 >> 3;
                            wceVar = wceVar2;
                            s2j.u(r3cVar, e1iVar, tfgVarC0, debVar, ygzVar, osyVar, lseVar, function6, z2, function1119, function11110, function11111, function11112, (Function2) objO6, (Function1) dfhVar2, (Function0) dfhVar10, function2, function3, null, (Function1) dfhVar11, function5, (Function1) dfhVar12, wceVar, (i15 & 14) | 8 | (i15 & SyslogConstants.LOG_ALERT));
                        } else {
                            pk5Var10 = pk5Var9;
                        }
                        objO3 = new hhb(q3cVar2, b2);
                        wceVar2.R0(objO3);
                        Function0 function11113 = (Function0) objO3;
                        if ((i5 & 458752) != 131072) {
                            z7 = true;
                        } else {
                            z7 = true;
                        }
                        if ((i5 & 14) != 4) {
                            z8 = true;
                        } else {
                            z8 = true;
                        }
                        z9 = z7 | z8;
                        objO4 = wceVar2.o0();
                        if (z9) {
                            objO4 = new p2a(hvbVar, s6wVar, (byte) 12);
                            wceVar2.R0(objO4);
                        } else {
                            objO4 = new p2a(hvbVar, s6wVar, (byte) 12);
                            wceVar2.R0(objO4);
                        }
                        Function0 function11114 = (Function0) objO4;
                        Function1 function11115 = (Function1) dfhVar;
                        if (i2 == i3) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        objO5 = wceVar2.o0();
                        if (z10) {
                            objO5 = new kkb(q3cVar2, (byte) 2);
                            wceVar2.R0(objO5);
                        } else {
                            objO5 = new kkb(q3cVar2, (byte) 2);
                            wceVar2.R0(objO5);
                        }
                        Function2 function11116 = (Function2) objO5;
                        if (i2 == i3) {
                        }
                        objO6 = wceVar2.o0();
                        if (z11) {
                            objO6 = new kkb(q3cVar2, b2);
                            wceVar2.R0(objO6);
                        } else {
                            objO6 = new kkb(q3cVar2, b2);
                            wceVar2.R0(objO6);
                        }
                        int i16 = i5 >> 3;
                        wceVar = wceVar2;
                        s2j.u(r3cVar, e1iVar, tfgVarC0, debVar, ygzVar, osyVar, lseVar, function6, z2, function11113, function11114, function11115, function11116, (Function2) objO6, (Function1) dfhVar2, (Function0) dfhVar10, function2, function3, null, (Function1) dfhVar11, function5, (Function1) dfhVar12, wceVar, (i16 & 14) | 8 | (i16 & SyslogConstants.LOG_ALERT));
                    } else {
                        pk5Var8 = pk5Var7;
                    }
                    pk5Var9 = pk5Var8;
                    function5 = function4;
                    adb adbVar5 = new adb(1, q3cVar, q3c.class, "onTripAssistantBannerViewed", "onTripAssistantBannerViewed(Lcom/alltrails/shared/trip/assistant/analytics/TripAssistantAnalyticsContext;)V", 0, (byte) 15);
                    q3cVar2 = q3cVar;
                    wceVar2.R0(adbVar5);
                    objO2 = adbVar5;
                    dfh dfhVar13 = (dfh) objO2;
                    if (i2 == i3) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    objO3 = wceVar2.o0();
                    b2 = 3;
                    if (z6) {
                        pk5Var10 = pk5Var9;
                        if (objO3 == pk5Var10) {
                        }
                        Function0 function11117 = (Function0) objO3;
                        if ((i5 & 458752) != 131072) {
                            z7 = true;
                        } else {
                            z7 = true;
                        }
                        if ((i5 & 14) != 4) {
                            z8 = true;
                        } else {
                            z8 = true;
                        }
                        z9 = z7 | z8;
                        objO4 = wceVar2.o0();
                        if (z9) {
                            objO4 = new p2a(hvbVar, s6wVar, (byte) 12);
                            wceVar2.R0(objO4);
                        } else {
                            objO4 = new p2a(hvbVar, s6wVar, (byte) 12);
                            wceVar2.R0(objO4);
                        }
                        Function0 function11118 = (Function0) objO4;
                        Function1 function11119 = (Function1) dfhVar;
                        if (i2 == i3) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        objO5 = wceVar2.o0();
                        if (z10) {
                            objO5 = new kkb(q3cVar2, (byte) 2);
                            wceVar2.R0(objO5);
                        } else {
                            objO5 = new kkb(q3cVar2, (byte) 2);
                            wceVar2.R0(objO5);
                        }
                        Function2 function111110 = (Function2) objO5;
                        if (i2 == i3) {
                        }
                        objO6 = wceVar2.o0();
                        if (z11) {
                            objO6 = new kkb(q3cVar2, b2);
                            wceVar2.R0(objO6);
                        } else {
                            objO6 = new kkb(q3cVar2, b2);
                            wceVar2.R0(objO6);
                        }
                        int i17 = i5 >> 3;
                        wceVar = wceVar2;
                        s2j.u(r3cVar, e1iVar, tfgVarC0, debVar, ygzVar, osyVar, lseVar, function6, z2, function11117, function11118, function11119, function111110, (Function2) objO6, (Function1) dfhVar2, (Function0) dfhVar10, function2, function3, null, (Function1) dfhVar11, function5, (Function1) dfhVar13, wceVar, (i17 & 14) | 8 | (i17 & SyslogConstants.LOG_ALERT));
                    } else {
                        pk5Var10 = pk5Var9;
                    }
                    objO3 = new hhb(q3cVar2, b2);
                    wceVar2.R0(objO3);
                    Function0 function111111 = (Function0) objO3;
                    if ((i5 & 458752) != 131072) {
                        z7 = true;
                    } else {
                        z7 = true;
                    }
                    if ((i5 & 14) != 4) {
                        z8 = true;
                    } else {
                        z8 = true;
                    }
                    z9 = z7 | z8;
                    objO4 = wceVar2.o0();
                    if (z9) {
                        objO4 = new p2a(hvbVar, s6wVar, (byte) 12);
                        wceVar2.R0(objO4);
                    } else {
                        objO4 = new p2a(hvbVar, s6wVar, (byte) 12);
                        wceVar2.R0(objO4);
                    }
                    Function0 function111112 = (Function0) objO4;
                    Function1 function111113 = (Function1) dfhVar;
                    if (i2 == i3) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    objO5 = wceVar2.o0();
                    if (z10) {
                        objO5 = new kkb(q3cVar2, (byte) 2);
                        wceVar2.R0(objO5);
                    } else {
                        objO5 = new kkb(q3cVar2, (byte) 2);
                        wceVar2.R0(objO5);
                    }
                    Function2 function111114 = (Function2) objO5;
                    if (i2 == i3) {
                    }
                    objO6 = wceVar2.o0();
                    if (z11) {
                        objO6 = new kkb(q3cVar2, b2);
                        wceVar2.R0(objO6);
                    } else {
                        objO6 = new kkb(q3cVar2, b2);
                        wceVar2.R0(objO6);
                    }
                    int i18 = i5 >> 3;
                    wceVar = wceVar2;
                    s2j.u(r3cVar, e1iVar, tfgVarC0, debVar, ygzVar, osyVar, lseVar, function6, z2, function111111, function111112, function111113, function111114, (Function2) objO6, (Function1) dfhVar2, (Function0) dfhVar10, function2, function3, null, (Function1) dfhVar11, function5, (Function1) dfhVar13, wceVar, (i18 & 14) | 8 | (i18 & SyslogConstants.LOG_ALERT));
                } else {
                    pk5Var6 = pk5Var5;
                }
                function3 = function0;
                function2 = function1;
                pk5Var7 = pk5Var6;
                adb adbVar6 = new adb(1, q3cVar, q3c.class, "onRecentlyViewedCardVisible", "onRecentlyViewedCardVisible(J)V", 0, (byte) 14);
                wceVar2.R0(adbVar6);
                objO1 = adbVar6;
                dfh dfhVar14 = (dfh) objO1;
                function4 = qtbVar.h;
                if (i2 == i3) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                objO2 = wceVar2.o0();
                if (z5) {
                    pk5Var8 = pk5Var7;
                    if (objO2 == pk5Var8) {
                        function5 = function4;
                        pk5Var9 = pk5Var8;
                        q3cVar2 = q3cVar;
                    }
                    dfh dfhVar15 = (dfh) objO2;
                    if (i2 == i3) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    objO3 = wceVar2.o0();
                    b2 = 3;
                    if (z6) {
                        pk5Var10 = pk5Var9;
                        if (objO3 == pk5Var10) {
                        }
                        Function0 function111115 = (Function0) objO3;
                        if ((i5 & 458752) != 131072) {
                            z7 = true;
                        } else {
                            z7 = true;
                        }
                        if ((i5 & 14) != 4) {
                            z8 = true;
                        } else {
                            z8 = true;
                        }
                        z9 = z7 | z8;
                        objO4 = wceVar2.o0();
                        if (z9) {
                            objO4 = new p2a(hvbVar, s6wVar, (byte) 12);
                            wceVar2.R0(objO4);
                        } else {
                            objO4 = new p2a(hvbVar, s6wVar, (byte) 12);
                            wceVar2.R0(objO4);
                        }
                        Function0 function111116 = (Function0) objO4;
                        Function1 function111117 = (Function1) dfhVar;
                        if (i2 == i3) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        objO5 = wceVar2.o0();
                        if (z10) {
                            objO5 = new kkb(q3cVar2, (byte) 2);
                            wceVar2.R0(objO5);
                        } else {
                            objO5 = new kkb(q3cVar2, (byte) 2);
                            wceVar2.R0(objO5);
                        }
                        Function2 function111118 = (Function2) objO5;
                        if (i2 == i3) {
                        }
                        objO6 = wceVar2.o0();
                        if (z11) {
                            objO6 = new kkb(q3cVar2, b2);
                            wceVar2.R0(objO6);
                        } else {
                            objO6 = new kkb(q3cVar2, b2);
                            wceVar2.R0(objO6);
                        }
                        int i19 = i5 >> 3;
                        wceVar = wceVar2;
                        s2j.u(r3cVar, e1iVar, tfgVarC0, debVar, ygzVar, osyVar, lseVar, function6, z2, function111115, function111116, function111117, function111118, (Function2) objO6, (Function1) dfhVar2, (Function0) dfhVar10, function2, function3, null, (Function1) dfhVar14, function5, (Function1) dfhVar15, wceVar, (i19 & 14) | 8 | (i19 & SyslogConstants.LOG_ALERT));
                    } else {
                        pk5Var10 = pk5Var9;
                    }
                    objO3 = new hhb(q3cVar2, b2);
                    wceVar2.R0(objO3);
                    Function0 function111119 = (Function0) objO3;
                    if ((i5 & 458752) != 131072) {
                        z7 = true;
                    } else {
                        z7 = true;
                    }
                    if ((i5 & 14) != 4) {
                        z8 = true;
                    } else {
                        z8 = true;
                    }
                    z9 = z7 | z8;
                    objO4 = wceVar2.o0();
                    if (z9) {
                        objO4 = new p2a(hvbVar, s6wVar, (byte) 12);
                        wceVar2.R0(objO4);
                    } else {
                        objO4 = new p2a(hvbVar, s6wVar, (byte) 12);
                        wceVar2.R0(objO4);
                    }
                    Function0 function1111110 = (Function0) objO4;
                    Function1 function1111111 = (Function1) dfhVar;
                    if (i2 == i3) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    objO5 = wceVar2.o0();
                    if (z10) {
                        objO5 = new kkb(q3cVar2, (byte) 2);
                        wceVar2.R0(objO5);
                    } else {
                        objO5 = new kkb(q3cVar2, (byte) 2);
                        wceVar2.R0(objO5);
                    }
                    Function2 function1111112 = (Function2) objO5;
                    if (i2 == i3) {
                    }
                    objO6 = wceVar2.o0();
                    if (z11) {
                        objO6 = new kkb(q3cVar2, b2);
                        wceVar2.R0(objO6);
                    } else {
                        objO6 = new kkb(q3cVar2, b2);
                        wceVar2.R0(objO6);
                    }
                    int i110 = i5 >> 3;
                    wceVar = wceVar2;
                    s2j.u(r3cVar, e1iVar, tfgVarC0, debVar, ygzVar, osyVar, lseVar, function6, z2, function111119, function1111110, function1111111, function1111112, (Function2) objO6, (Function1) dfhVar2, (Function0) dfhVar10, function2, function3, null, (Function1) dfhVar14, function5, (Function1) dfhVar15, wceVar, (i110 & 14) | 8 | (i110 & SyslogConstants.LOG_ALERT));
                } else {
                    pk5Var8 = pk5Var7;
                }
                pk5Var9 = pk5Var8;
                function5 = function4;
                adb adbVar7 = new adb(1, q3cVar, q3c.class, "onTripAssistantBannerViewed", "onTripAssistantBannerViewed(Lcom/alltrails/shared/trip/assistant/analytics/TripAssistantAnalyticsContext;)V", 0, (byte) 15);
                q3cVar2 = q3cVar;
                wceVar2.R0(adbVar7);
                objO2 = adbVar7;
                dfh dfhVar16 = (dfh) objO2;
                if (i2 == i3) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                objO3 = wceVar2.o0();
                b2 = 3;
                if (z6) {
                    pk5Var10 = pk5Var9;
                    if (objO3 == pk5Var10) {
                    }
                    Function0 function1111113 = (Function0) objO3;
                    if ((i5 & 458752) != 131072) {
                        z7 = true;
                    } else {
                        z7 = true;
                    }
                    if ((i5 & 14) != 4) {
                        z8 = true;
                    } else {
                        z8 = true;
                    }
                    z9 = z7 | z8;
                    objO4 = wceVar2.o0();
                    if (z9) {
                        objO4 = new p2a(hvbVar, s6wVar, (byte) 12);
                        wceVar2.R0(objO4);
                    } else {
                        objO4 = new p2a(hvbVar, s6wVar, (byte) 12);
                        wceVar2.R0(objO4);
                    }
                    Function0 function1111114 = (Function0) objO4;
                    Function1 function1111115 = (Function1) dfhVar;
                    if (i2 == i3) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    objO5 = wceVar2.o0();
                    if (z10) {
                        objO5 = new kkb(q3cVar2, (byte) 2);
                        wceVar2.R0(objO5);
                    } else {
                        objO5 = new kkb(q3cVar2, (byte) 2);
                        wceVar2.R0(objO5);
                    }
                    Function2 function1111116 = (Function2) objO5;
                    if (i2 == i3) {
                    }
                    objO6 = wceVar2.o0();
                    if (z11) {
                        objO6 = new kkb(q3cVar2, b2);
                        wceVar2.R0(objO6);
                    } else {
                        objO6 = new kkb(q3cVar2, b2);
                        wceVar2.R0(objO6);
                    }
                    int i111 = i5 >> 3;
                    wceVar = wceVar2;
                    s2j.u(r3cVar, e1iVar, tfgVarC0, debVar, ygzVar, osyVar, lseVar, function6, z2, function1111113, function1111114, function1111115, function1111116, (Function2) objO6, (Function1) dfhVar2, (Function0) dfhVar10, function2, function3, null, (Function1) dfhVar14, function5, (Function1) dfhVar16, wceVar, (i111 & 14) | 8 | (i111 & SyslogConstants.LOG_ALERT));
                } else {
                    pk5Var10 = pk5Var9;
                }
                objO3 = new hhb(q3cVar2, b2);
                wceVar2.R0(objO3);
                Function0 function1111117 = (Function0) objO3;
                if ((i5 & 458752) != 131072) {
                    z7 = true;
                } else {
                    z7 = true;
                }
                if ((i5 & 14) != 4) {
                    z8 = true;
                } else {
                    z8 = true;
                }
                z9 = z7 | z8;
                objO4 = wceVar2.o0();
                if (z9) {
                    objO4 = new p2a(hvbVar, s6wVar, (byte) 12);
                    wceVar2.R0(objO4);
                } else {
                    objO4 = new p2a(hvbVar, s6wVar, (byte) 12);
                    wceVar2.R0(objO4);
                }
                Function0 function1111118 = (Function0) objO4;
                Function1 function1111119 = (Function1) dfhVar;
                if (i2 == i3) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objO5 = wceVar2.o0();
                if (z10) {
                    objO5 = new kkb(q3cVar2, (byte) 2);
                    wceVar2.R0(objO5);
                } else {
                    objO5 = new kkb(q3cVar2, (byte) 2);
                    wceVar2.R0(objO5);
                }
                Function2 function11111110 = (Function2) objO5;
                if (i2 == i3) {
                }
                objO6 = wceVar2.o0();
                if (z11) {
                    objO6 = new kkb(q3cVar2, b2);
                    wceVar2.R0(objO6);
                } else {
                    objO6 = new kkb(q3cVar2, b2);
                    wceVar2.R0(objO6);
                }
                int i112 = i5 >> 3;
                wceVar = wceVar2;
                s2j.u(r3cVar, e1iVar, tfgVarC0, debVar, ygzVar, osyVar, lseVar, function6, z2, function1111117, function1111118, function1111119, function11111110, (Function2) objO6, (Function1) dfhVar2, (Function0) dfhVar10, function2, function3, null, (Function1) dfhVar14, function5, (Function1) dfhVar16, wceVar, (i112 & 14) | 8 | (i112 & SyslogConstants.LOG_ALERT));
            }
            pk5Var3 = pk5Var2;
            adb adbVar8 = new adb(1, q3cVar, q3c.class, "onCardCompletelyVisibleViewed", "onCardCompletelyVisibleViewed(Lcom/alltrails/alltrails/ui/homepage/hybrid/compose/models/ExploreResultUiModel;)V", 0, HttpConstants.CR);
            wceVar2.R0(adbVar8);
            objO9 = adbVar8;
            dfh dfhVar17 = (dfh) objO9;
            if (i2 == i3) {
                z3 = true;
            } else {
                z3 = false;
            }
            objO0 = wceVar2.o0();
            if (z3) {
                pk5Var11 = pk5Var3;
                if (objO0 == pk5Var11) {
                    pk5Var4 = pk5Var11;
                } else {
                    pk5Var5 = pk5Var11;
                }
                dfh dfhVar18 = (dfh) objO0;
                function1 = qtbVar.e;
                function0 = qtbVar.f;
                if (i2 == i3) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                objO1 = wceVar2.o0();
                if (z4) {
                    pk5Var6 = pk5Var5;
                    if (objO1 == pk5Var6) {
                        function2 = function1;
                        function3 = function0;
                        pk5Var7 = pk5Var6;
                    }
                    dfh dfhVar19 = (dfh) objO1;
                    function4 = qtbVar.h;
                    if (i2 == i3) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    objO2 = wceVar2.o0();
                    if (z5) {
                        pk5Var8 = pk5Var7;
                        if (objO2 == pk5Var8) {
                            function5 = function4;
                            pk5Var9 = pk5Var8;
                            q3cVar2 = q3cVar;
                        }
                        dfh dfhVar110 = (dfh) objO2;
                        if (i2 == i3) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        objO3 = wceVar2.o0();
                        b2 = 3;
                        if (z6) {
                            pk5Var10 = pk5Var9;
                            if (objO3 == pk5Var10) {
                            }
                            Function0 function11111111 = (Function0) objO3;
                            if ((i5 & 458752) != 131072) {
                                z7 = true;
                            } else {
                                z7 = true;
                            }
                            if ((i5 & 14) != 4) {
                                z8 = true;
                            } else {
                                z8 = true;
                            }
                            z9 = z7 | z8;
                            objO4 = wceVar2.o0();
                            if (z9) {
                                objO4 = new p2a(hvbVar, s6wVar, (byte) 12);
                                wceVar2.R0(objO4);
                            } else {
                                objO4 = new p2a(hvbVar, s6wVar, (byte) 12);
                                wceVar2.R0(objO4);
                            }
                            Function0 function11111112 = (Function0) objO4;
                            Function1 function11111113 = (Function1) dfhVar;
                            if (i2 == i3) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            objO5 = wceVar2.o0();
                            if (z10) {
                                objO5 = new kkb(q3cVar2, (byte) 2);
                                wceVar2.R0(objO5);
                            } else {
                                objO5 = new kkb(q3cVar2, (byte) 2);
                                wceVar2.R0(objO5);
                            }
                            Function2 function11111114 = (Function2) objO5;
                            if (i2 == i3) {
                            }
                            objO6 = wceVar2.o0();
                            if (z11) {
                                objO6 = new kkb(q3cVar2, b2);
                                wceVar2.R0(objO6);
                            } else {
                                objO6 = new kkb(q3cVar2, b2);
                                wceVar2.R0(objO6);
                            }
                            int i113 = i5 >> 3;
                            wceVar = wceVar2;
                            s2j.u(r3cVar, e1iVar, tfgVarC0, debVar, ygzVar, osyVar, lseVar, function6, z2, function11111111, function11111112, function11111113, function11111114, (Function2) objO6, (Function1) dfhVar17, (Function0) dfhVar18, function2, function3, null, (Function1) dfhVar19, function5, (Function1) dfhVar110, wceVar, (i113 & 14) | 8 | (i113 & SyslogConstants.LOG_ALERT));
                        } else {
                            pk5Var10 = pk5Var9;
                        }
                        objO3 = new hhb(q3cVar2, b2);
                        wceVar2.R0(objO3);
                        Function0 function11111115 = (Function0) objO3;
                        if ((i5 & 458752) != 131072) {
                            z7 = true;
                        } else {
                            z7 = true;
                        }
                        if ((i5 & 14) != 4) {
                            z8 = true;
                        } else {
                            z8 = true;
                        }
                        z9 = z7 | z8;
                        objO4 = wceVar2.o0();
                        if (z9) {
                            objO4 = new p2a(hvbVar, s6wVar, (byte) 12);
                            wceVar2.R0(objO4);
                        } else {
                            objO4 = new p2a(hvbVar, s6wVar, (byte) 12);
                            wceVar2.R0(objO4);
                        }
                        Function0 function11111116 = (Function0) objO4;
                        Function1 function11111117 = (Function1) dfhVar;
                        if (i2 == i3) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        objO5 = wceVar2.o0();
                        if (z10) {
                            objO5 = new kkb(q3cVar2, (byte) 2);
                            wceVar2.R0(objO5);
                        } else {
                            objO5 = new kkb(q3cVar2, (byte) 2);
                            wceVar2.R0(objO5);
                        }
                        Function2 function11111118 = (Function2) objO5;
                        if (i2 == i3) {
                        }
                        objO6 = wceVar2.o0();
                        if (z11) {
                            objO6 = new kkb(q3cVar2, b2);
                            wceVar2.R0(objO6);
                        } else {
                            objO6 = new kkb(q3cVar2, b2);
                            wceVar2.R0(objO6);
                        }
                        int i114 = i5 >> 3;
                        wceVar = wceVar2;
                        s2j.u(r3cVar, e1iVar, tfgVarC0, debVar, ygzVar, osyVar, lseVar, function6, z2, function11111115, function11111116, function11111117, function11111118, (Function2) objO6, (Function1) dfhVar17, (Function0) dfhVar18, function2, function3, null, (Function1) dfhVar19, function5, (Function1) dfhVar110, wceVar, (i114 & 14) | 8 | (i114 & SyslogConstants.LOG_ALERT));
                    } else {
                        pk5Var8 = pk5Var7;
                    }
                    pk5Var9 = pk5Var8;
                    function5 = function4;
                    adb adbVar9 = new adb(1, q3cVar, q3c.class, "onTripAssistantBannerViewed", "onTripAssistantBannerViewed(Lcom/alltrails/shared/trip/assistant/analytics/TripAssistantAnalyticsContext;)V", 0, (byte) 15);
                    q3cVar2 = q3cVar;
                    wceVar2.R0(adbVar9);
                    objO2 = adbVar9;
                    dfh dfhVar111 = (dfh) objO2;
                    if (i2 == i3) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    objO3 = wceVar2.o0();
                    b2 = 3;
                    if (z6) {
                        pk5Var10 = pk5Var9;
                        if (objO3 == pk5Var10) {
                        }
                        Function0 function11111119 = (Function0) objO3;
                        if ((i5 & 458752) != 131072) {
                            z7 = true;
                        } else {
                            z7 = true;
                        }
                        if ((i5 & 14) != 4) {
                            z8 = true;
                        } else {
                            z8 = true;
                        }
                        z9 = z7 | z8;
                        objO4 = wceVar2.o0();
                        if (z9) {
                            objO4 = new p2a(hvbVar, s6wVar, (byte) 12);
                            wceVar2.R0(objO4);
                        } else {
                            objO4 = new p2a(hvbVar, s6wVar, (byte) 12);
                            wceVar2.R0(objO4);
                        }
                        Function0 function111111110 = (Function0) objO4;
                        Function1 function111111111 = (Function1) dfhVar;
                        if (i2 == i3) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        objO5 = wceVar2.o0();
                        if (z10) {
                            objO5 = new kkb(q3cVar2, (byte) 2);
                            wceVar2.R0(objO5);
                        } else {
                            objO5 = new kkb(q3cVar2, (byte) 2);
                            wceVar2.R0(objO5);
                        }
                        Function2 function111111112 = (Function2) objO5;
                        if (i2 == i3) {
                        }
                        objO6 = wceVar2.o0();
                        if (z11) {
                            objO6 = new kkb(q3cVar2, b2);
                            wceVar2.R0(objO6);
                        } else {
                            objO6 = new kkb(q3cVar2, b2);
                            wceVar2.R0(objO6);
                        }
                        int i115 = i5 >> 3;
                        wceVar = wceVar2;
                        s2j.u(r3cVar, e1iVar, tfgVarC0, debVar, ygzVar, osyVar, lseVar, function6, z2, function11111119, function111111110, function111111111, function111111112, (Function2) objO6, (Function1) dfhVar17, (Function0) dfhVar18, function2, function3, null, (Function1) dfhVar19, function5, (Function1) dfhVar111, wceVar, (i115 & 14) | 8 | (i115 & SyslogConstants.LOG_ALERT));
                    } else {
                        pk5Var10 = pk5Var9;
                    }
                    objO3 = new hhb(q3cVar2, b2);
                    wceVar2.R0(objO3);
                    Function0 function111111113 = (Function0) objO3;
                    if ((i5 & 458752) != 131072) {
                        z7 = true;
                    } else {
                        z7 = true;
                    }
                    if ((i5 & 14) != 4) {
                        z8 = true;
                    } else {
                        z8 = true;
                    }
                    z9 = z7 | z8;
                    objO4 = wceVar2.o0();
                    if (z9) {
                        objO4 = new p2a(hvbVar, s6wVar, (byte) 12);
                        wceVar2.R0(objO4);
                    } else {
                        objO4 = new p2a(hvbVar, s6wVar, (byte) 12);
                        wceVar2.R0(objO4);
                    }
                    Function0 function111111114 = (Function0) objO4;
                    Function1 function111111115 = (Function1) dfhVar;
                    if (i2 == i3) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    objO5 = wceVar2.o0();
                    if (z10) {
                        objO5 = new kkb(q3cVar2, (byte) 2);
                        wceVar2.R0(objO5);
                    } else {
                        objO5 = new kkb(q3cVar2, (byte) 2);
                        wceVar2.R0(objO5);
                    }
                    Function2 function111111116 = (Function2) objO5;
                    if (i2 == i3) {
                    }
                    objO6 = wceVar2.o0();
                    if (z11) {
                        objO6 = new kkb(q3cVar2, b2);
                        wceVar2.R0(objO6);
                    } else {
                        objO6 = new kkb(q3cVar2, b2);
                        wceVar2.R0(objO6);
                    }
                    int i116 = i5 >> 3;
                    wceVar = wceVar2;
                    s2j.u(r3cVar, e1iVar, tfgVarC0, debVar, ygzVar, osyVar, lseVar, function6, z2, function111111113, function111111114, function111111115, function111111116, (Function2) objO6, (Function1) dfhVar17, (Function0) dfhVar18, function2, function3, null, (Function1) dfhVar19, function5, (Function1) dfhVar111, wceVar, (i116 & 14) | 8 | (i116 & SyslogConstants.LOG_ALERT));
                } else {
                    pk5Var6 = pk5Var5;
                }
                function3 = function0;
                function2 = function1;
                pk5Var7 = pk5Var6;
                adb adbVar10 = new adb(1, q3cVar, q3c.class, "onRecentlyViewedCardVisible", "onRecentlyViewedCardVisible(J)V", 0, (byte) 14);
                wceVar2.R0(adbVar10);
                objO1 = adbVar10;
                dfh dfhVar112 = (dfh) objO1;
                function4 = qtbVar.h;
                if (i2 == i3) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                objO2 = wceVar2.o0();
                if (z5) {
                    pk5Var8 = pk5Var7;
                    if (objO2 == pk5Var8) {
                        function5 = function4;
                        pk5Var9 = pk5Var8;
                        q3cVar2 = q3cVar;
                    }
                    dfh dfhVar113 = (dfh) objO2;
                    if (i2 == i3) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    objO3 = wceVar2.o0();
                    b2 = 3;
                    if (z6) {
                        pk5Var10 = pk5Var9;
                        if (objO3 == pk5Var10) {
                        }
                        Function0 function111111117 = (Function0) objO3;
                        if ((i5 & 458752) != 131072) {
                            z7 = true;
                        } else {
                            z7 = true;
                        }
                        if ((i5 & 14) != 4) {
                            z8 = true;
                        } else {
                            z8 = true;
                        }
                        z9 = z7 | z8;
                        objO4 = wceVar2.o0();
                        if (z9) {
                            objO4 = new p2a(hvbVar, s6wVar, (byte) 12);
                            wceVar2.R0(objO4);
                        } else {
                            objO4 = new p2a(hvbVar, s6wVar, (byte) 12);
                            wceVar2.R0(objO4);
                        }
                        Function0 function111111118 = (Function0) objO4;
                        Function1 function111111119 = (Function1) dfhVar;
                        if (i2 == i3) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        objO5 = wceVar2.o0();
                        if (z10) {
                            objO5 = new kkb(q3cVar2, (byte) 2);
                            wceVar2.R0(objO5);
                        } else {
                            objO5 = new kkb(q3cVar2, (byte) 2);
                            wceVar2.R0(objO5);
                        }
                        Function2 function1111111110 = (Function2) objO5;
                        if (i2 == i3) {
                        }
                        objO6 = wceVar2.o0();
                        if (z11) {
                            objO6 = new kkb(q3cVar2, b2);
                            wceVar2.R0(objO6);
                        } else {
                            objO6 = new kkb(q3cVar2, b2);
                            wceVar2.R0(objO6);
                        }
                        int i117 = i5 >> 3;
                        wceVar = wceVar2;
                        s2j.u(r3cVar, e1iVar, tfgVarC0, debVar, ygzVar, osyVar, lseVar, function6, z2, function111111117, function111111118, function111111119, function1111111110, (Function2) objO6, (Function1) dfhVar17, (Function0) dfhVar18, function2, function3, null, (Function1) dfhVar112, function5, (Function1) dfhVar113, wceVar, (i117 & 14) | 8 | (i117 & SyslogConstants.LOG_ALERT));
                    } else {
                        pk5Var10 = pk5Var9;
                    }
                    objO3 = new hhb(q3cVar2, b2);
                    wceVar2.R0(objO3);
                    Function0 function1111111111 = (Function0) objO3;
                    if ((i5 & 458752) != 131072) {
                        z7 = true;
                    } else {
                        z7 = true;
                    }
                    if ((i5 & 14) != 4) {
                        z8 = true;
                    } else {
                        z8 = true;
                    }
                    z9 = z7 | z8;
                    objO4 = wceVar2.o0();
                    if (z9) {
                        objO4 = new p2a(hvbVar, s6wVar, (byte) 12);
                        wceVar2.R0(objO4);
                    } else {
                        objO4 = new p2a(hvbVar, s6wVar, (byte) 12);
                        wceVar2.R0(objO4);
                    }
                    Function0 function1111111112 = (Function0) objO4;
                    Function1 function1111111113 = (Function1) dfhVar;
                    if (i2 == i3) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    objO5 = wceVar2.o0();
                    if (z10) {
                        objO5 = new kkb(q3cVar2, (byte) 2);
                        wceVar2.R0(objO5);
                    } else {
                        objO5 = new kkb(q3cVar2, (byte) 2);
                        wceVar2.R0(objO5);
                    }
                    Function2 function1111111114 = (Function2) objO5;
                    if (i2 == i3) {
                    }
                    objO6 = wceVar2.o0();
                    if (z11) {
                        objO6 = new kkb(q3cVar2, b2);
                        wceVar2.R0(objO6);
                    } else {
                        objO6 = new kkb(q3cVar2, b2);
                        wceVar2.R0(objO6);
                    }
                    int i118 = i5 >> 3;
                    wceVar = wceVar2;
                    s2j.u(r3cVar, e1iVar, tfgVarC0, debVar, ygzVar, osyVar, lseVar, function6, z2, function1111111111, function1111111112, function1111111113, function1111111114, (Function2) objO6, (Function1) dfhVar17, (Function0) dfhVar18, function2, function3, null, (Function1) dfhVar112, function5, (Function1) dfhVar113, wceVar, (i118 & 14) | 8 | (i118 & SyslogConstants.LOG_ALERT));
                } else {
                    pk5Var8 = pk5Var7;
                }
                pk5Var9 = pk5Var8;
                function5 = function4;
                adb adbVar11 = new adb(1, q3cVar, q3c.class, "onTripAssistantBannerViewed", "onTripAssistantBannerViewed(Lcom/alltrails/shared/trip/assistant/analytics/TripAssistantAnalyticsContext;)V", 0, (byte) 15);
                q3cVar2 = q3cVar;
                wceVar2.R0(adbVar11);
                objO2 = adbVar11;
                dfh dfhVar114 = (dfh) objO2;
                if (i2 == i3) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                objO3 = wceVar2.o0();
                b2 = 3;
                if (z6) {
                    pk5Var10 = pk5Var9;
                    if (objO3 == pk5Var10) {
                    }
                    Function0 function1111111115 = (Function0) objO3;
                    if ((i5 & 458752) != 131072) {
                        z7 = true;
                    } else {
                        z7 = true;
                    }
                    if ((i5 & 14) != 4) {
                        z8 = true;
                    } else {
                        z8 = true;
                    }
                    z9 = z7 | z8;
                    objO4 = wceVar2.o0();
                    if (z9) {
                        objO4 = new p2a(hvbVar, s6wVar, (byte) 12);
                        wceVar2.R0(objO4);
                    } else {
                        objO4 = new p2a(hvbVar, s6wVar, (byte) 12);
                        wceVar2.R0(objO4);
                    }
                    Function0 function1111111116 = (Function0) objO4;
                    Function1 function1111111117 = (Function1) dfhVar;
                    if (i2 == i3) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    objO5 = wceVar2.o0();
                    if (z10) {
                        objO5 = new kkb(q3cVar2, (byte) 2);
                        wceVar2.R0(objO5);
                    } else {
                        objO5 = new kkb(q3cVar2, (byte) 2);
                        wceVar2.R0(objO5);
                    }
                    Function2 function1111111118 = (Function2) objO5;
                    if (i2 == i3) {
                    }
                    objO6 = wceVar2.o0();
                    if (z11) {
                        objO6 = new kkb(q3cVar2, b2);
                        wceVar2.R0(objO6);
                    } else {
                        objO6 = new kkb(q3cVar2, b2);
                        wceVar2.R0(objO6);
                    }
                    int i119 = i5 >> 3;
                    wceVar = wceVar2;
                    s2j.u(r3cVar, e1iVar, tfgVarC0, debVar, ygzVar, osyVar, lseVar, function6, z2, function1111111115, function1111111116, function1111111117, function1111111118, (Function2) objO6, (Function1) dfhVar17, (Function0) dfhVar18, function2, function3, null, (Function1) dfhVar112, function5, (Function1) dfhVar114, wceVar, (i119 & 14) | 8 | (i119 & SyslogConstants.LOG_ALERT));
                } else {
                    pk5Var10 = pk5Var9;
                }
                objO3 = new hhb(q3cVar2, b2);
                wceVar2.R0(objO3);
                Function0 function1111111119 = (Function0) objO3;
                if ((i5 & 458752) != 131072) {
                    z7 = true;
                } else {
                    z7 = true;
                }
                if ((i5 & 14) != 4) {
                    z8 = true;
                } else {
                    z8 = true;
                }
                z9 = z7 | z8;
                objO4 = wceVar2.o0();
                if (z9) {
                    objO4 = new p2a(hvbVar, s6wVar, (byte) 12);
                    wceVar2.R0(objO4);
                } else {
                    objO4 = new p2a(hvbVar, s6wVar, (byte) 12);
                    wceVar2.R0(objO4);
                }
                Function0 function11111111110 = (Function0) objO4;
                Function1 function11111111111 = (Function1) dfhVar;
                if (i2 == i3) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objO5 = wceVar2.o0();
                if (z10) {
                    objO5 = new kkb(q3cVar2, (byte) 2);
                    wceVar2.R0(objO5);
                } else {
                    objO5 = new kkb(q3cVar2, (byte) 2);
                    wceVar2.R0(objO5);
                }
                Function2 function11111111112 = (Function2) objO5;
                if (i2 == i3) {
                }
                objO6 = wceVar2.o0();
                if (z11) {
                    objO6 = new kkb(q3cVar2, b2);
                    wceVar2.R0(objO6);
                } else {
                    objO6 = new kkb(q3cVar2, b2);
                    wceVar2.R0(objO6);
                }
                int i1110 = i5 >> 3;
                wceVar = wceVar2;
                s2j.u(r3cVar, e1iVar, tfgVarC0, debVar, ygzVar, osyVar, lseVar, function6, z2, function1111111119, function11111111110, function11111111111, function11111111112, (Function2) objO6, (Function1) dfhVar17, (Function0) dfhVar18, function2, function3, null, (Function1) dfhVar112, function5, (Function1) dfhVar114, wceVar, (i1110 & 14) | 8 | (i1110 & SyslogConstants.LOG_ALERT));
            } else {
                pk5Var4 = pk5Var3;
            }
            pk5Var5 = pk5Var4;
            ijb ijbVar2 = new ijb(0, q3cVar, q3c.class, "onResultsListScrollPositionReset", "onResultsListScrollPositionReset()V", 0, (byte) 14);
            wceVar2.R0(ijbVar2);
            objO0 = ijbVar2;
            dfh dfhVar115 = (dfh) objO0;
            function1 = qtbVar.e;
            function0 = qtbVar.f;
            if (i2 == i3) {
                z4 = true;
            } else {
                z4 = false;
            }
            objO1 = wceVar2.o0();
            if (z4) {
                pk5Var6 = pk5Var5;
                if (objO1 == pk5Var6) {
                    function2 = function1;
                    function3 = function0;
                    pk5Var7 = pk5Var6;
                }
                dfh dfhVar116 = (dfh) objO1;
                function4 = qtbVar.h;
                if (i2 == i3) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                objO2 = wceVar2.o0();
                if (z5) {
                    pk5Var8 = pk5Var7;
                    if (objO2 == pk5Var8) {
                        function5 = function4;
                        pk5Var9 = pk5Var8;
                        q3cVar2 = q3cVar;
                    }
                    dfh dfhVar117 = (dfh) objO2;
                    if (i2 == i3) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    objO3 = wceVar2.o0();
                    b2 = 3;
                    if (z6) {
                        pk5Var10 = pk5Var9;
                        if (objO3 == pk5Var10) {
                        }
                        Function0 function11111111113 = (Function0) objO3;
                        if ((i5 & 458752) != 131072) {
                            z7 = true;
                        } else {
                            z7 = true;
                        }
                        if ((i5 & 14) != 4) {
                            z8 = true;
                        } else {
                            z8 = true;
                        }
                        z9 = z7 | z8;
                        objO4 = wceVar2.o0();
                        if (z9) {
                            objO4 = new p2a(hvbVar, s6wVar, (byte) 12);
                            wceVar2.R0(objO4);
                        } else {
                            objO4 = new p2a(hvbVar, s6wVar, (byte) 12);
                            wceVar2.R0(objO4);
                        }
                        Function0 function11111111114 = (Function0) objO4;
                        Function1 function11111111115 = (Function1) dfhVar;
                        if (i2 == i3) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        objO5 = wceVar2.o0();
                        if (z10) {
                            objO5 = new kkb(q3cVar2, (byte) 2);
                            wceVar2.R0(objO5);
                        } else {
                            objO5 = new kkb(q3cVar2, (byte) 2);
                            wceVar2.R0(objO5);
                        }
                        Function2 function11111111116 = (Function2) objO5;
                        if (i2 == i3) {
                        }
                        objO6 = wceVar2.o0();
                        if (z11) {
                            objO6 = new kkb(q3cVar2, b2);
                            wceVar2.R0(objO6);
                        } else {
                            objO6 = new kkb(q3cVar2, b2);
                            wceVar2.R0(objO6);
                        }
                        int i1111 = i5 >> 3;
                        wceVar = wceVar2;
                        s2j.u(r3cVar, e1iVar, tfgVarC0, debVar, ygzVar, osyVar, lseVar, function6, z2, function11111111113, function11111111114, function11111111115, function11111111116, (Function2) objO6, (Function1) dfhVar17, (Function0) dfhVar115, function2, function3, null, (Function1) dfhVar116, function5, (Function1) dfhVar117, wceVar, (i1111 & 14) | 8 | (i1111 & SyslogConstants.LOG_ALERT));
                    } else {
                        pk5Var10 = pk5Var9;
                    }
                    objO3 = new hhb(q3cVar2, b2);
                    wceVar2.R0(objO3);
                    Function0 function11111111117 = (Function0) objO3;
                    if ((i5 & 458752) != 131072) {
                        z7 = true;
                    } else {
                        z7 = true;
                    }
                    if ((i5 & 14) != 4) {
                        z8 = true;
                    } else {
                        z8 = true;
                    }
                    z9 = z7 | z8;
                    objO4 = wceVar2.o0();
                    if (z9) {
                        objO4 = new p2a(hvbVar, s6wVar, (byte) 12);
                        wceVar2.R0(objO4);
                    } else {
                        objO4 = new p2a(hvbVar, s6wVar, (byte) 12);
                        wceVar2.R0(objO4);
                    }
                    Function0 function11111111118 = (Function0) objO4;
                    Function1 function11111111119 = (Function1) dfhVar;
                    if (i2 == i3) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    objO5 = wceVar2.o0();
                    if (z10) {
                        objO5 = new kkb(q3cVar2, (byte) 2);
                        wceVar2.R0(objO5);
                    } else {
                        objO5 = new kkb(q3cVar2, (byte) 2);
                        wceVar2.R0(objO5);
                    }
                    Function2 function111111111110 = (Function2) objO5;
                    if (i2 == i3) {
                    }
                    objO6 = wceVar2.o0();
                    if (z11) {
                        objO6 = new kkb(q3cVar2, b2);
                        wceVar2.R0(objO6);
                    } else {
                        objO6 = new kkb(q3cVar2, b2);
                        wceVar2.R0(objO6);
                    }
                    int i1112 = i5 >> 3;
                    wceVar = wceVar2;
                    s2j.u(r3cVar, e1iVar, tfgVarC0, debVar, ygzVar, osyVar, lseVar, function6, z2, function11111111117, function11111111118, function11111111119, function111111111110, (Function2) objO6, (Function1) dfhVar17, (Function0) dfhVar115, function2, function3, null, (Function1) dfhVar116, function5, (Function1) dfhVar117, wceVar, (i1112 & 14) | 8 | (i1112 & SyslogConstants.LOG_ALERT));
                } else {
                    pk5Var8 = pk5Var7;
                }
                pk5Var9 = pk5Var8;
                function5 = function4;
                adb adbVar12 = new adb(1, q3cVar, q3c.class, "onTripAssistantBannerViewed", "onTripAssistantBannerViewed(Lcom/alltrails/shared/trip/assistant/analytics/TripAssistantAnalyticsContext;)V", 0, (byte) 15);
                q3cVar2 = q3cVar;
                wceVar2.R0(adbVar12);
                objO2 = adbVar12;
                dfh dfhVar118 = (dfh) objO2;
                if (i2 == i3) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                objO3 = wceVar2.o0();
                b2 = 3;
                if (z6) {
                    pk5Var10 = pk5Var9;
                    if (objO3 == pk5Var10) {
                    }
                    Function0 function111111111111 = (Function0) objO3;
                    if ((i5 & 458752) != 131072) {
                        z7 = true;
                    } else {
                        z7 = true;
                    }
                    if ((i5 & 14) != 4) {
                        z8 = true;
                    } else {
                        z8 = true;
                    }
                    z9 = z7 | z8;
                    objO4 = wceVar2.o0();
                    if (z9) {
                        objO4 = new p2a(hvbVar, s6wVar, (byte) 12);
                        wceVar2.R0(objO4);
                    } else {
                        objO4 = new p2a(hvbVar, s6wVar, (byte) 12);
                        wceVar2.R0(objO4);
                    }
                    Function0 function111111111112 = (Function0) objO4;
                    Function1 function111111111113 = (Function1) dfhVar;
                    if (i2 == i3) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    objO5 = wceVar2.o0();
                    if (z10) {
                        objO5 = new kkb(q3cVar2, (byte) 2);
                        wceVar2.R0(objO5);
                    } else {
                        objO5 = new kkb(q3cVar2, (byte) 2);
                        wceVar2.R0(objO5);
                    }
                    Function2 function111111111114 = (Function2) objO5;
                    if (i2 == i3) {
                    }
                    objO6 = wceVar2.o0();
                    if (z11) {
                        objO6 = new kkb(q3cVar2, b2);
                        wceVar2.R0(objO6);
                    } else {
                        objO6 = new kkb(q3cVar2, b2);
                        wceVar2.R0(objO6);
                    }
                    int i1113 = i5 >> 3;
                    wceVar = wceVar2;
                    s2j.u(r3cVar, e1iVar, tfgVarC0, debVar, ygzVar, osyVar, lseVar, function6, z2, function111111111111, function111111111112, function111111111113, function111111111114, (Function2) objO6, (Function1) dfhVar17, (Function0) dfhVar115, function2, function3, null, (Function1) dfhVar116, function5, (Function1) dfhVar118, wceVar, (i1113 & 14) | 8 | (i1113 & SyslogConstants.LOG_ALERT));
                } else {
                    pk5Var10 = pk5Var9;
                }
                objO3 = new hhb(q3cVar2, b2);
                wceVar2.R0(objO3);
                Function0 function111111111115 = (Function0) objO3;
                if ((i5 & 458752) != 131072) {
                    z7 = true;
                } else {
                    z7 = true;
                }
                if ((i5 & 14) != 4) {
                    z8 = true;
                } else {
                    z8 = true;
                }
                z9 = z7 | z8;
                objO4 = wceVar2.o0();
                if (z9) {
                    objO4 = new p2a(hvbVar, s6wVar, (byte) 12);
                    wceVar2.R0(objO4);
                } else {
                    objO4 = new p2a(hvbVar, s6wVar, (byte) 12);
                    wceVar2.R0(objO4);
                }
                Function0 function111111111116 = (Function0) objO4;
                Function1 function111111111117 = (Function1) dfhVar;
                if (i2 == i3) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objO5 = wceVar2.o0();
                if (z10) {
                    objO5 = new kkb(q3cVar2, (byte) 2);
                    wceVar2.R0(objO5);
                } else {
                    objO5 = new kkb(q3cVar2, (byte) 2);
                    wceVar2.R0(objO5);
                }
                Function2 function111111111118 = (Function2) objO5;
                if (i2 == i3) {
                }
                objO6 = wceVar2.o0();
                if (z11) {
                    objO6 = new kkb(q3cVar2, b2);
                    wceVar2.R0(objO6);
                } else {
                    objO6 = new kkb(q3cVar2, b2);
                    wceVar2.R0(objO6);
                }
                int i1114 = i5 >> 3;
                wceVar = wceVar2;
                s2j.u(r3cVar, e1iVar, tfgVarC0, debVar, ygzVar, osyVar, lseVar, function6, z2, function111111111115, function111111111116, function111111111117, function111111111118, (Function2) objO6, (Function1) dfhVar17, (Function0) dfhVar115, function2, function3, null, (Function1) dfhVar116, function5, (Function1) dfhVar118, wceVar, (i1114 & 14) | 8 | (i1114 & SyslogConstants.LOG_ALERT));
            } else {
                pk5Var6 = pk5Var5;
            }
            function3 = function0;
            function2 = function1;
            pk5Var7 = pk5Var6;
            adb adbVar13 = new adb(1, q3cVar, q3c.class, "onRecentlyViewedCardVisible", "onRecentlyViewedCardVisible(J)V", 0, (byte) 14);
            wceVar2.R0(adbVar13);
            objO1 = adbVar13;
            dfh dfhVar119 = (dfh) objO1;
            function4 = qtbVar.h;
            if (i2 == i3) {
                z5 = true;
            } else {
                z5 = false;
            }
            objO2 = wceVar2.o0();
            if (z5) {
                pk5Var8 = pk5Var7;
                if (objO2 == pk5Var8) {
                    function5 = function4;
                    pk5Var9 = pk5Var8;
                    q3cVar2 = q3cVar;
                }
                dfh dfhVar1110 = (dfh) objO2;
                if (i2 == i3) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                objO3 = wceVar2.o0();
                b2 = 3;
                if (z6) {
                    pk5Var10 = pk5Var9;
                    if (objO3 == pk5Var10) {
                    }
                    Function0 function111111111119 = (Function0) objO3;
                    if ((i5 & 458752) != 131072) {
                        z7 = true;
                    } else {
                        z7 = true;
                    }
                    if ((i5 & 14) != 4) {
                        z8 = true;
                    } else {
                        z8 = true;
                    }
                    z9 = z7 | z8;
                    objO4 = wceVar2.o0();
                    if (z9) {
                        objO4 = new p2a(hvbVar, s6wVar, (byte) 12);
                        wceVar2.R0(objO4);
                    } else {
                        objO4 = new p2a(hvbVar, s6wVar, (byte) 12);
                        wceVar2.R0(objO4);
                    }
                    Function0 function1111111111110 = (Function0) objO4;
                    Function1 function1111111111111 = (Function1) dfhVar;
                    if (i2 == i3) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    objO5 = wceVar2.o0();
                    if (z10) {
                        objO5 = new kkb(q3cVar2, (byte) 2);
                        wceVar2.R0(objO5);
                    } else {
                        objO5 = new kkb(q3cVar2, (byte) 2);
                        wceVar2.R0(objO5);
                    }
                    Function2 function1111111111112 = (Function2) objO5;
                    if (i2 == i3) {
                    }
                    objO6 = wceVar2.o0();
                    if (z11) {
                        objO6 = new kkb(q3cVar2, b2);
                        wceVar2.R0(objO6);
                    } else {
                        objO6 = new kkb(q3cVar2, b2);
                        wceVar2.R0(objO6);
                    }
                    int i1115 = i5 >> 3;
                    wceVar = wceVar2;
                    s2j.u(r3cVar, e1iVar, tfgVarC0, debVar, ygzVar, osyVar, lseVar, function6, z2, function111111111119, function1111111111110, function1111111111111, function1111111111112, (Function2) objO6, (Function1) dfhVar17, (Function0) dfhVar115, function2, function3, null, (Function1) dfhVar119, function5, (Function1) dfhVar1110, wceVar, (i1115 & 14) | 8 | (i1115 & SyslogConstants.LOG_ALERT));
                } else {
                    pk5Var10 = pk5Var9;
                }
                objO3 = new hhb(q3cVar2, b2);
                wceVar2.R0(objO3);
                Function0 function1111111111113 = (Function0) objO3;
                if ((i5 & 458752) != 131072) {
                    z7 = true;
                } else {
                    z7 = true;
                }
                if ((i5 & 14) != 4) {
                    z8 = true;
                } else {
                    z8 = true;
                }
                z9 = z7 | z8;
                objO4 = wceVar2.o0();
                if (z9) {
                    objO4 = new p2a(hvbVar, s6wVar, (byte) 12);
                    wceVar2.R0(objO4);
                } else {
                    objO4 = new p2a(hvbVar, s6wVar, (byte) 12);
                    wceVar2.R0(objO4);
                }
                Function0 function1111111111114 = (Function0) objO4;
                Function1 function1111111111115 = (Function1) dfhVar;
                if (i2 == i3) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objO5 = wceVar2.o0();
                if (z10) {
                    objO5 = new kkb(q3cVar2, (byte) 2);
                    wceVar2.R0(objO5);
                } else {
                    objO5 = new kkb(q3cVar2, (byte) 2);
                    wceVar2.R0(objO5);
                }
                Function2 function1111111111116 = (Function2) objO5;
                if (i2 == i3) {
                }
                objO6 = wceVar2.o0();
                if (z11) {
                    objO6 = new kkb(q3cVar2, b2);
                    wceVar2.R0(objO6);
                } else {
                    objO6 = new kkb(q3cVar2, b2);
                    wceVar2.R0(objO6);
                }
                int i1116 = i5 >> 3;
                wceVar = wceVar2;
                s2j.u(r3cVar, e1iVar, tfgVarC0, debVar, ygzVar, osyVar, lseVar, function6, z2, function1111111111113, function1111111111114, function1111111111115, function1111111111116, (Function2) objO6, (Function1) dfhVar17, (Function0) dfhVar115, function2, function3, null, (Function1) dfhVar119, function5, (Function1) dfhVar1110, wceVar, (i1116 & 14) | 8 | (i1116 & SyslogConstants.LOG_ALERT));
            } else {
                pk5Var8 = pk5Var7;
            }
            pk5Var9 = pk5Var8;
            function5 = function4;
            adb adbVar14 = new adb(1, q3cVar, q3c.class, "onTripAssistantBannerViewed", "onTripAssistantBannerViewed(Lcom/alltrails/shared/trip/assistant/analytics/TripAssistantAnalyticsContext;)V", 0, (byte) 15);
            q3cVar2 = q3cVar;
            wceVar2.R0(adbVar14);
            objO2 = adbVar14;
            dfh dfhVar1111 = (dfh) objO2;
            if (i2 == i3) {
                z6 = true;
            } else {
                z6 = false;
            }
            objO3 = wceVar2.o0();
            b2 = 3;
            if (z6) {
                pk5Var10 = pk5Var9;
                if (objO3 == pk5Var10) {
                }
                Function0 function1111111111117 = (Function0) objO3;
                if ((i5 & 458752) != 131072) {
                    z7 = true;
                } else {
                    z7 = true;
                }
                if ((i5 & 14) != 4) {
                    z8 = true;
                } else {
                    z8 = true;
                }
                z9 = z7 | z8;
                objO4 = wceVar2.o0();
                if (z9) {
                    objO4 = new p2a(hvbVar, s6wVar, (byte) 12);
                    wceVar2.R0(objO4);
                } else {
                    objO4 = new p2a(hvbVar, s6wVar, (byte) 12);
                    wceVar2.R0(objO4);
                }
                Function0 function1111111111118 = (Function0) objO4;
                Function1 function1111111111119 = (Function1) dfhVar;
                if (i2 == i3) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objO5 = wceVar2.o0();
                if (z10) {
                    objO5 = new kkb(q3cVar2, (byte) 2);
                    wceVar2.R0(objO5);
                } else {
                    objO5 = new kkb(q3cVar2, (byte) 2);
                    wceVar2.R0(objO5);
                }
                Function2 function11111111111110 = (Function2) objO5;
                if (i2 == i3) {
                }
                objO6 = wceVar2.o0();
                if (z11) {
                    objO6 = new kkb(q3cVar2, b2);
                    wceVar2.R0(objO6);
                } else {
                    objO6 = new kkb(q3cVar2, b2);
                    wceVar2.R0(objO6);
                }
                int i1117 = i5 >> 3;
                wceVar = wceVar2;
                s2j.u(r3cVar, e1iVar, tfgVarC0, debVar, ygzVar, osyVar, lseVar, function6, z2, function1111111111117, function1111111111118, function1111111111119, function11111111111110, (Function2) objO6, (Function1) dfhVar17, (Function0) dfhVar115, function2, function3, null, (Function1) dfhVar119, function5, (Function1) dfhVar1111, wceVar, (i1117 & 14) | 8 | (i1117 & SyslogConstants.LOG_ALERT));
            } else {
                pk5Var10 = pk5Var9;
            }
            objO3 = new hhb(q3cVar2, b2);
            wceVar2.R0(objO3);
            Function0 function11111111111111 = (Function0) objO3;
            if ((i5 & 458752) != 131072) {
                z7 = true;
            } else {
                z7 = true;
            }
            if ((i5 & 14) != 4) {
                z8 = true;
            } else {
                z8 = true;
            }
            z9 = z7 | z8;
            objO4 = wceVar2.o0();
            if (z9) {
                objO4 = new p2a(hvbVar, s6wVar, (byte) 12);
                wceVar2.R0(objO4);
            } else {
                objO4 = new p2a(hvbVar, s6wVar, (byte) 12);
                wceVar2.R0(objO4);
            }
            Function0 function11111111111112 = (Function0) objO4;
            Function1 function11111111111113 = (Function1) dfhVar;
            if (i2 == i3) {
                z10 = true;
            } else {
                z10 = false;
            }
            objO5 = wceVar2.o0();
            if (z10) {
                objO5 = new kkb(q3cVar2, (byte) 2);
                wceVar2.R0(objO5);
            } else {
                objO5 = new kkb(q3cVar2, (byte) 2);
                wceVar2.R0(objO5);
            }
            Function2 function11111111111114 = (Function2) objO5;
            if (i2 == i3) {
            }
            objO6 = wceVar2.o0();
            if (z11) {
                objO6 = new kkb(q3cVar2, b2);
                wceVar2.R0(objO6);
            } else {
                objO6 = new kkb(q3cVar2, b2);
                wceVar2.R0(objO6);
            }
            int i1118 = i5 >> 3;
            wceVar = wceVar2;
            s2j.u(r3cVar, e1iVar, tfgVarC0, debVar, ygzVar, osyVar, lseVar, function6, z2, function11111111111111, function11111111111112, function11111111111113, function11111111111114, (Function2) objO6, (Function1) dfhVar17, (Function0) dfhVar115, function2, function3, null, (Function1) dfhVar119, function5, (Function1) dfhVar1111, wceVar, (i1118 & 14) | 8 | (i1118 & SyslogConstants.LOG_ALERT));
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new p94(s6wVar, r3cVar, e1iVar, ccbVar, q3cVar, hvbVar, ylbVar, qtbVar, i, (byte) 4);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void k(final s6w s6wVar, final r3c r3cVar, final eub eubVar, final e1i e1iVar, final float f2, final eeb eebVar, final ccb ccbVar, final q3c q3cVar, final hvb hvbVar, final c cVar, final q5z q5zVar, final ylb ylbVar, final qtb qtbVar, rk5 rk5Var, final int i) {
        int i2;
        e1i e1iVar2;
        boolean z;
        r3cVar.getClass();
        eubVar.getClass();
        eebVar.getClass();
        q3cVar.getClass();
        hvbVar.getClass();
        cVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-359039505);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? wceVar.h(s6wVar) : wceVar.j(s6wVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? wceVar.h(r3cVar) : wceVar.j(r3cVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.h(eubVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            e1iVar2 = e1iVar;
            i2 |= wceVar.h(e1iVar2) ? 2048 : 1024;
        } else {
            e1iVar2 = e1iVar;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar.e(f2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= (262144 & i) == 0 ? wceVar.h(eebVar) : wceVar.j(eebVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((1572864 & i) == 0) {
            i2 |= wceVar.j(ccbVar) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((i & 12582912) == 0) {
            i2 |= wceVar.h(q3cVar) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i2 |= (i & 134217728) == 0 ? wceVar.h(hvbVar) : wceVar.j(hvbVar) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i2 |= (i & Pow2.MAX_POW2) == 0 ? wceVar.h(cVar) : wceVar.j(cVar) ? 536870912 : 268435456;
        }
        int i3 = 72 | (wceVar.j(q5zVar) ? 4 : 2) | (wceVar.j(ylbVar) ? 32 : 16) | (wceVar.h(qtbVar) ? 256 : 128);
        if (!wceVar.t0(i2 & 1, ((i2 & 306783379) == 306783378 && (i3 & 147) == 146) ? false : true)) {
            wceVar.w0();
        } else if (eubVar instanceof dub) {
            wceVar.F0(-1439558044);
            tsi.y(((dub) eubVar).a, q3cVar, null, wceVar, (i2 >> 18) & SyslogConstants.LOG_ALERT);
            wceVar.w(false);
        } else {
            boolean z2 = eubVar instanceof cub;
            pk5 pk5Var = qk5.a;
            if (z2) {
                wceVar.F0(-1439552414);
                wr20 wr20Var = ((cub) eubVar).a;
                boolean z3 = ((i3 & 896) == 256) | ((i2 & 57344) == 16384);
                Object objO0 = wceVar.o0();
                if (z3 || objO0 == pk5Var) {
                    z = false;
                    final Object[] objArr = 0 == true ? 1 : 0;
                    objO0 = new Function1() { // from class: rtb
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            byte b2 = objArr;
                            float f3 = f2;
                            qtb qtbVar2 = qtbVar;
                            fp9 fp9Var = (fp9) obj;
                            switch (b2) {
                                case 0:
                                    Function1 function1 = qtbVar2.g;
                                    float f4 = fp9Var.b + f3;
                                    zfx.b.getClass();
                                    function1.invoke(new fp9(f4 + y29.G));
                                    break;
                                default:
                                    Function1 function2 = qtbVar2.g;
                                    float f5 = fp9Var.b + f3;
                                    zfx.b.getClass();
                                    function2.invoke(new fp9(f5 + y29.G));
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                    wceVar.R0(objO0);
                } else {
                    z = false;
                }
                qri.E(wr20Var, q3cVar, (Function1) objO0, wceVar, (i2 >> 18) & SyslogConstants.LOG_ALERT);
                wceVar.w(z);
            } else if (eubVar instanceof bub) {
                wceVar.F0(-1439538665);
                pu20 pu20Var = ((bub) eubVar).a;
                boolean z4 = ((i3 & 896) == 256) | ((i2 & 57344) == 16384);
                Object objO1 = wceVar.o0();
                if (z4 || objO1 == pk5Var) {
                    final byte b2 = 1;
                    objO1 = new Function1() { // from class: rtb
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            byte b3 = b2;
                            float f3 = f2;
                            qtb qtbVar2 = qtbVar;
                            fp9 fp9Var = (fp9) obj;
                            switch (b3) {
                                case 0:
                                    Function1 function1 = qtbVar2.g;
                                    float f4 = fp9Var.b + f3;
                                    zfx.b.getClass();
                                    function1.invoke(new fp9(f4 + y29.G));
                                    break;
                                default:
                                    Function1 function2 = qtbVar2.g;
                                    float f5 = fp9Var.b + f3;
                                    zfx.b.getClass();
                                    function2.invoke(new fp9(f5 + y29.G));
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                    wceVar.R0(objO1);
                }
                mu20.e(pu20Var, q3cVar, (Function1) objO1, wceVar, (i2 >> 18) & SyslogConstants.LOG_ALERT);
                wceVar.w(false);
            } else {
                if (!(eubVar instanceof aub)) {
                    throw yjx.p(wceVar, -1439558625, false);
                }
                wceVar.F0(-1439525430);
                int i4 = i2 >> 3;
                int i5 = (i2 & 14) | 64 | (i2 & SyslogConstants.LOG_ALERT) | (i2 & 896) | (i2 & 7168) | (i4 & 57344) | (458752 & i4) | (3670016 & i4) | 16777216 | (29360128 & i4) | 134217728 | (i4 & 234881024);
                int i6 = q5z.q;
                l(s6wVar, r3cVar, (aub) eubVar, e1iVar2, eebVar, ccbVar, q3cVar, hvbVar, cVar, q5zVar, ylbVar, qtbVar, null, wceVar, i5 | Pow2.MAX_POW2 | ((i3 << 27) & 1879048192), (i3 >> 3) & 126);
                wceVar.w(false);
            }
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: ttb
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iI0 = p45.i0(i | 1);
                    keh.k(s6wVar, r3cVar, eubVar, e1iVar, f2, eebVar, ccbVar, q3cVar, hvbVar, cVar, q5zVar, ylbVar, qtbVar, (rk5) obj, iI0);
                    return Unit.a;
                }
            };
        }
    }

    public static boolean k0() {
        return b81.e;
    }

    public static final void l(s6w s6wVar, r3c r3cVar, aub aubVar, e1i e1iVar, eeb eebVar, ccb ccbVar, q3c q3cVar, hvb hvbVar, c cVar, q5z q5zVar, ylb ylbVar, qtb qtbVar, o7l o7lVar, rk5 rk5Var, int i, int i2) {
        int i3;
        ccb ccbVar2;
        int i4;
        o7l o7lVar2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-399228960);
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? wceVar.h(s6wVar) : wceVar.j(s6wVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= (i & 64) == 0 ? wceVar.h(r3cVar) : wceVar.j(r3cVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= wceVar.h(aubVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= wceVar.h(e1iVar) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= (i & 32768) == 0 ? wceVar.h(eebVar) : wceVar.j(eebVar) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            ccbVar2 = ccbVar;
            i3 |= wceVar.j(ccbVar2) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        } else {
            ccbVar2 = ccbVar;
        }
        if ((i & 1572864) == 0) {
            i3 |= wceVar.h(q3cVar) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if ((i & 12582912) == 0) {
            i3 |= (i & 16777216) == 0 ? wceVar.h(hvbVar) : wceVar.j(hvbVar) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i3 |= (i & 134217728) == 0 ? wceVar.h(cVar) : wceVar.j(cVar) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i3 |= (i & Pow2.MAX_POW2) == 0 ? wceVar.h(q5zVar) : wceVar.j(q5zVar) ? 536870912 : 268435456;
        }
        if ((i2 & 6) == 0) {
            i4 = i2 | (wceVar.j(ylbVar) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= wceVar.h(qtbVar) ? 32 : 16;
        }
        int i5 = i4 | 384;
        if (wceVar.t0(i3 & 1, ((i3 & 306783379) == 306783378 && (i5 & 147) == 146) ? false : true)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarD = phw.d(l7lVar, 1.0f);
            o7lVar2 = l7lVar;
            int i6 = i3;
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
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
            isg.b(c4z.a.a(q5zVar), szr.K(-1046515990, wceVar, new lk7(cVar, eebVar, (byte) 26)), wceVar, 48);
            o7l o7lVarD2 = phw.d(new uvh(1.0f, true), 1.0f);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarD2);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC, wa1Var);
            h7z.f(wceVar, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var4);
            if (aubVar != null) {
                if ((aubVar instanceof wtb) || (aubVar instanceof vtb)) {
                    wceVar.F0(1910576947);
                    int i7 = i6 >> 6;
                    int i8 = i5 << 18;
                    j(s6wVar, r3cVar, e1iVar, ccbVar2, q3cVar, hvbVar, ylbVar, qtbVar, wceVar, (i6 & 14) | 64 | (i6 & SyslogConstants.LOG_ALERT) | ((i6 >> 3) & 896) | (i7 & 7168) | (57344 & i7) | 262144 | (458752 & i7) | (3670016 & i8) | (29360128 & i8));
                    wceVar = wceVar;
                    wceVar.w(false);
                    Unit unit = Unit.a;
                } else if (aubVar instanceof ztb) {
                    wceVar.F0(1910596326);
                    int i9 = i6 >> 12;
                    int i10 = i5 << 15;
                    i(s6wVar, (ztb) aubVar, q3cVar, hvbVar, cVar, ylbVar, qtbVar, wceVar, (458752 & i10) | (57344 & i9) | (i6 & 14) | ((i6 >> 3) & SyslogConstants.LOG_ALERT) | (i9 & 896) | 4096 | (i9 & 7168) | 32768 | (3670016 & i10));
                    wceVar.w(false);
                    Unit unit2 = Unit.a;
                }
                wceVar.w(true);
                wceVar.w(true);
            }
            throw yjx.p(wceVar, 1910572656, false);
        }
        wceVar.w0();
        o7lVar2 = o7lVar;
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new utb(s6wVar, r3cVar, aubVar, e1iVar, eebVar, ccbVar, q3cVar, hvbVar, cVar, q5zVar, ylbVar, qtbVar, o7lVar2, i, i2, (byte) 0);
        }
    }

    public static final void l0(int i) {
        throw new JsonDecodingException(ut3.p0(-1, "Json input is too nested and may be impossible to parse without stack overflow.", null, d6e.h(i, "Current nesting limit is ", ". To adjust it, use 'maxNestingDepth' in 'Json {}' builder."), null), "Json input is too nested and may be impossible to parse without stack overflow.");
    }

    public static final void m(ist istVar, float f2, h0x h0xVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1729281415);
        int i2 = i | (wceVar.h(istVar) ? 4 : 2) | (wceVar.e(f2) ? 32 : 16) | (wceVar.j(h0xVar) ? 256 : 128);
        byte b2 = 0;
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            uhl uhlVarD0 = ut3.d0(istVar.j, wceVar, 0);
            mx8 mx8Var = zfx.a;
            j0d.b((n0d) uhlVarD0.getValue(), f2, istVar, h0xVar, phw.e(yg8.n(l7l.b, py8.d.d(wceVar), bb20.k), 1.0f), null, wceVar, ((i2 << 3) & 7168) | (i2 & SyslogConstants.LOG_ALERT) | ((i2 << 6) & 896));
            Unit unit = Unit.a;
            boolean z = (i2 & 14) == 4;
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new q1d(istVar, null, b2);
                wceVar.R0(objO0);
            }
            isg.k(wceVar, unit, (Function2) objO0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new jq3((Object) istVar, f2, (Object) h0xVar, i, (byte) 4);
        }
    }

    public static Object[] m0(int i, Object[] objArr) {
        if (objArr.length < i) {
            return (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i);
        }
        if (objArr.length > i) {
            objArr[i] = null;
        }
        return objArr;
    }

    public static final void n(pce pceVar, j8z j8zVar, Boolean bool, Function1 function1, Function1 function2, Function1 function3, Function1 function4, Function1 function5, o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        boolean z;
        Object objJ0;
        boolean z2;
        Object objJ1;
        l7l l7lVar;
        pk5 pk5Var;
        vlf vlfVar = vlf.t;
        pceVar.getClass();
        boolean z3 = pceVar.j;
        function1.getClass();
        function2.getClass();
        function3.getClass();
        function4.getClass();
        function5.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(173970893);
        int i2 = i | (wceVar.h(pceVar) ? 4 : 2) | (wceVar.h(j8zVar) ? 32 : 16) | (wceVar.h(bool) ? 256 : 128) | (wceVar.j(function1) ? 2048 : 1024) | (wceVar.j(function2) ? 16384 : 8192) | (wceVar.j(function3) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar.j(function4) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288) | (wceVar.j(function5) ? 8388608 : 4194304) | 100663296;
        if (wceVar.t0(i2 & 1, (i2 & 38347923) != 38347922)) {
            Object objO0 = wceVar.o0();
            pk5 pk5Var2 = qk5.a;
            if (objO0 == pk5Var2) {
                objO0 = b.d(Boolean.FALSE, vlfVar);
                wceVar.R0(objO0);
            }
            uhl uhlVar = (uhl) objO0;
            boolean z4 = z3 && j8zVar.a() && ((Boolean) uhlVar.getValue()).booleanValue();
            j7i j7iVar = j7i.ON_PAUSE;
            int i3 = i2 & 57344;
            boolean z5 = i3 == 16384;
            Object objO1 = wceVar.o0();
            if (z5 || objO1 == pk5Var2) {
                objO1 = new kp5(function2, (byte) 22);
                wceVar.R0(objO1);
            }
            Continuation continuation = null;
            d0f.h(j7iVar, null, (Function0) objO1, wceVar, 6);
            Boolean boolValueOf = Boolean.valueOf(z3);
            boolean z6 = ((i2 & 14) == 4) | (i3 == 16384);
            Object objO2 = wceVar.o0();
            if (z6 || objO2 == pk5Var2) {
                objO2 = new hkd(pceVar, function2, continuation, (byte) 8);
                wceVar.R0(objO2);
            }
            isg.k(wceVar, boolValueOf, (Function2) objO2);
            Object objO3 = wceVar.o0();
            if (objO3 == pk5Var2) {
                objO3 = b.d(el6.Basic, vlfVar);
                wceVar.R0(objO3);
            }
            uhl uhlVar2 = (uhl) objO3;
            pp00 pp00VarF0 = hzg.f0((el6) uhlVar2.getValue(), "controlsTransition", wceVar, 48, 0);
            df1 df1Var = pp00VarF0.a;
            o210 o210Var = szr.g;
            if (pp00VarF0.i()) {
                i2 = i2;
                z = false;
                wceVar.F0(1666827533);
                wceVar.w(false);
                objJ0 = df1Var.j0();
            } else {
                wceVar.F0(1666573488);
                boolean zH = wceVar.h(pp00VarF0);
                objJ0 = wceVar.o0();
                if (zH || objJ0 == pk5Var2) {
                    wpw wpwVarV = eo1.v();
                    Function1 function1E = wpwVarV != null ? wpwVarV.e() : null;
                    wpw wpwVarC = eo1.C(wpwVarV);
                    try {
                        Object objJ2 = df1Var.j0();
                        eo1.H(wpwVarV, wpwVarC, function1E);
                        wceVar.R0(objJ2);
                        objJ0 = objJ2;
                    } catch (Throwable th) {
                        eo1.H(wpwVarV, wpwVarC, function1E);
                        throw th;
                    }
                }
                z = false;
                wceVar.w(false);
            }
            wceVar.F0(297711370);
            float fM402getMarginD9Ej5fM = ((el6) objJ0).m402getMarginD9Ej5fM();
            wceVar.w(z);
            fp9 fp9Var = new fp9(fM402getMarginD9Ej5fM);
            boolean zH2 = wceVar.h(pp00VarF0);
            Object objO4 = wceVar.o0();
            if (zH2 || objO4 == pk5Var2) {
                objO4 = pqw.b(new iz6(pp00VarF0, (byte) 2));
                wceVar.R0(objO4);
            }
            el6 el6Var = (el6) ((w5x) objO4).getValue();
            wceVar.F0(297711370);
            float fM402getMarginD9Ej5fM2 = el6Var.m402getMarginD9Ej5fM();
            wceVar.w(false);
            fp9 fp9Var2 = new fp9(fM402getMarginD9Ej5fM2);
            boolean zH3 = wceVar.h(pp00VarF0);
            Object objO5 = wceVar.o0();
            byte b2 = 3;
            if (zH3 || objO5 == pk5Var2) {
                objO5 = pqw.b(new iz6(pp00VarF0, b2));
                wceVar.R0(objO5);
            }
            wceVar.F0(-1953972046);
            Map map = hp20.a;
            qzw qzwVarB0 = uq50.b0(0.0f, 3, new fp9(0.4f));
            wceVar.w(false);
            int i4 = i2;
            ip00 ip00VarR = hzg.r(pp00VarF0, fp9Var, fp9Var2, qzwVarB0, o210Var, wceVar, 196608);
            if (pp00VarF0.i()) {
                z2 = false;
                wceVar.F0(1666827533);
                wceVar.w(false);
                objJ1 = df1Var.j0();
            } else {
                wceVar.F0(1666573488);
                boolean zH4 = wceVar.h(pp00VarF0);
                Object objO6 = wceVar.o0();
                if (zH4 || objO6 == pk5Var2) {
                    wpw wpwVarV2 = eo1.v();
                    Function1 function1E2 = wpwVarV2 != null ? wpwVarV2.e() : null;
                    wpw wpwVarC2 = eo1.C(wpwVarV2);
                    try {
                        Object objJ3 = df1Var.j0();
                        eo1.H(wpwVarV2, wpwVarC2, function1E2);
                        wceVar.R0(objJ3);
                        objO6 = objJ3;
                    } catch (Throwable th2) {
                        eo1.H(wpwVarV2, wpwVarC2, function1E2);
                        throw th2;
                    }
                }
                wceVar.w(false);
                objJ1 = objO6;
                z2 = false;
            }
            wceVar.F0(-6459579);
            float fM403getPaddingD9Ej5fM = ((el6) objJ1).m403getPaddingD9Ej5fM();
            wceVar.w(z2);
            fp9 fp9Var3 = new fp9(fM403getPaddingD9Ej5fM);
            boolean zH5 = wceVar.h(pp00VarF0);
            Object objO7 = wceVar.o0();
            if (zH5 || objO7 == pk5Var2) {
                objO7 = pqw.b(new iz6(pp00VarF0, (byte) 4));
                wceVar.R0(objO7);
            }
            el6 el6Var2 = (el6) ((w5x) objO7).getValue();
            wceVar.F0(-6459579);
            float fM403getPaddingD9Ej5fM2 = el6Var2.m403getPaddingD9Ej5fM();
            wceVar.w(false);
            fp9 fp9Var4 = new fp9(fM403getPaddingD9Ej5fM2);
            boolean zH6 = wceVar.h(pp00VarF0);
            Object objO8 = wceVar.o0();
            if (zH6 || objO8 == pk5Var2) {
                objO8 = pqw.b(new iz6(pp00VarF0, (byte) 5));
                wceVar.R0(objO8);
            }
            wceVar.F0(-1953972046);
            qzw qzwVarB1 = uq50.b0(0.0f, 3, new fp9(0.4f));
            wceVar.w(false);
            ip00 ip00VarR2 = hzg.r(pp00VarF0, fp9Var3, fp9Var4, qzwVarB1, o210Var, wceVar, 196608);
            uhlVar2.setValue(z4 ? el6.WithTour : el6.Basic);
            float f2 = ((fp9) ip00VarR.getValue()).b;
            l7l l7lVar2 = l7l.b;
            o7l o7lVarX = isg.X(phw.e(ut3.J0(ut3.H0(l7lVar2, f2, 0.0f, 2), 0.0f, 0.0f, 0.0f, ((fp9) ip00VarR.getValue()).b, 7), 1.0f), 8.0f, pwt.b(24.0f), false, 28);
            mx8 mx8Var = zfx.a;
            o7l o7lVarN = yg8.n(o7lVarX, py8.d.d(wceVar), pwt.b(24.0f));
            Unit unit = Unit.a;
            Object objO9 = wceVar.o0();
            if (objO9 == pk5Var2) {
                objO9 = es6.e;
                wceVar.R0(objO9);
            }
            o7l o7lVarF0 = ut3.F0(owx.a(o7lVarN, unit, (PointerInputEventHandler) objO9), ((fp9) ip00VarR2.getValue()).b);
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
            char c2 = 2;
            boolean z7 = z4;
            j740.b(y05.a, z7, null, null, null, null, szr.K(1846776603, wceVar, new dl4((Object) j8zVar, (Object) pp00VarF0, (Object) bool, (Object) function2, (Object) function4, (Object) function5, (byte) 7)), wceVar, 1572870, 30);
            wceVar = wceVar;
            if (pceVar.l) {
                wceVar.F0(1853973693);
                owt owtVar = qdv.a;
                elv elvVar = elv.q;
                tfg tfgVar = pceVar.g;
                int i5 = pceVar.c;
                boolean z8 = !z7;
                o7l o7lVarE = phw.e(l7lVar2, 1.0f);
                boolean z9 = ((i4 & 458752) == 131072) | ((i4 & 7168) == 2048);
                Object objO10 = wceVar.o0();
                if (z9) {
                    pk5Var = pk5Var2;
                } else {
                    pk5Var = pk5Var2;
                    if (objO10 == pk5Var) {
                    }
                    l7lVar = l7lVar2;
                    elvVar.N(tfgVar, i5, (Function1) objO10, o7lVarE, false, z8, true, null, wceVar, 1575936, SyslogConstants.LOG_LOCAL2);
                    wceVar = wceVar;
                    wceVar.w(false);
                }
                objO10 = new gd8((Object) function1, (Object) function3, (Object) uhlVar, (byte) 16);
                wceVar.R0(objO10);
                l7lVar = l7lVar2;
                elvVar.N(tfgVar, i5, (Function1) objO10, o7lVarE, false, z8, true, null, wceVar, 1575936, SyslogConstants.LOG_LOCAL2);
                wceVar = wceVar;
                wceVar.w(false);
            } else {
                l7lVar = l7lVar2;
                pk5Var = pk5Var2;
                wceVar.F0(1854477567);
                wceVar.w(false);
            }
            wceVar.w(true);
            Object objO11 = wceVar.o0();
            if (objO11 == pk5Var) {
                objO11 = new q34(uhlVar, null, c2);
                wceVar.R0(objO11);
            }
            isg.k(wceVar, unit, (Function2) objO11);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new rq(pceVar, j8zVar, bool, function1, function2, function3, function4, function5, o7lVar2, i);
        }
    }

    public static final void n0(String str) {
        try {
            yta ytaVar = new yta(str);
            if ((ytaVar.b == null || ytaVar.c == null) ? false : true) {
                pjf.X(ytaVar.a, ytaVar.toString());
            }
        } catch (Exception unused) {
        }
    }

    public static final void o(final p5f p5fVar, final q5f q5fVar, rk5 rk5Var, int i) {
        p5fVar.getClass();
        q5fVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1210884512);
        final byte b2 = 2;
        int i2 = (wceVar.h(p5fVar) ? 4 : 2) | i | (wceVar.h(q5fVar) ? 32 : 16);
        final byte b3 = 0;
        final byte b4 = 1;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            ith ithVar = p5fVar.b;
            int i3 = i2 & SyslogConstants.LOG_ALERT;
            int i4 = i2 & 14;
            boolean z = (i3 == 32) | (i4 == 4);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z || objO0 == pk5Var) {
                objO0 = new Function0() { // from class: r5f
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        byte b5 = b3;
                        p5f p5fVar2 = p5fVar;
                        q5f q5fVar2 = q5fVar;
                        switch (b5) {
                            case 0:
                                q5fVar2.a(p5fVar2);
                                break;
                            case 1:
                                q5fVar2.getClass();
                                p5fVar2.getClass();
                                r2k r2kVar = p5fVar2.a;
                                boolean z2 = r2kVar instanceof a7c;
                                a2k a2kVar = q5fVar2.a;
                                if (z2) {
                                    a2kVar.getClass();
                                } else {
                                    ((g4k) a2kVar).M6(new cba(r2kVar));
                                }
                                break;
                            default:
                                q5fVar2.getClass();
                                Continuation continuation = null;
                                boolean z3 = (p5fVar2 != null ? p5fVar2.a : null) instanceof a7c;
                                a2k a2kVar2 = q5fVar2.a;
                                if (z3) {
                                    a2kVar2.getClass();
                                } else {
                                    g4k g4kVar = (g4k) a2kVar2;
                                    g4kVar.getClass();
                                    ln1.f0(a930.G(g4kVar), null, null, new s3k(g4kVar, continuation, (byte) 3), 3);
                                }
                                break;
                        }
                        return Unit.a;
                    }
                };
                wceVar.R0(objO0);
            }
            Function0 function0 = (Function0) objO0;
            boolean z2 = (i3 == 32) | (i4 == 4);
            Object objO1 = wceVar.o0();
            if (z2 || objO1 == pk5Var) {
                objO1 = new Function0() { // from class: r5f
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        byte b5 = b4;
                        p5f p5fVar2 = p5fVar;
                        q5f q5fVar2 = q5fVar;
                        switch (b5) {
                            case 0:
                                q5fVar2.a(p5fVar2);
                                break;
                            case 1:
                                q5fVar2.getClass();
                                p5fVar2.getClass();
                                r2k r2kVar = p5fVar2.a;
                                boolean z3 = r2kVar instanceof a7c;
                                a2k a2kVar = q5fVar2.a;
                                if (z3) {
                                    a2kVar.getClass();
                                } else {
                                    ((g4k) a2kVar).M6(new cba(r2kVar));
                                }
                                break;
                            default:
                                q5fVar2.getClass();
                                Continuation continuation = null;
                                boolean z4 = (p5fVar2 != null ? p5fVar2.a : null) instanceof a7c;
                                a2k a2kVar2 = q5fVar2.a;
                                if (z4) {
                                    a2kVar2.getClass();
                                } else {
                                    g4k g4kVar = (g4k) a2kVar2;
                                    g4kVar.getClass();
                                    ln1.f0(a930.G(g4kVar), null, null, new s3k(g4kVar, continuation, (byte) 3), 3);
                                }
                                break;
                        }
                        return Unit.a;
                    }
                };
                wceVar.R0(objO1);
            }
            Function0 function1 = (Function0) objO1;
            int i5 = (i3 == 32 ? (byte) 1 : (byte) 0) | (i4 == 4 ? (byte) 1 : (byte) 0);
            Object objO2 = wceVar.o0();
            if (i5 != 0 || objO2 == pk5Var) {
                objO2 = new Function0() { // from class: r5f
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        byte b5 = b2;
                        p5f p5fVar2 = p5fVar;
                        q5f q5fVar2 = q5fVar;
                        switch (b5) {
                            case 0:
                                q5fVar2.a(p5fVar2);
                                break;
                            case 1:
                                q5fVar2.getClass();
                                p5fVar2.getClass();
                                r2k r2kVar = p5fVar2.a;
                                boolean z3 = r2kVar instanceof a7c;
                                a2k a2kVar = q5fVar2.a;
                                if (z3) {
                                    a2kVar.getClass();
                                } else {
                                    ((g4k) a2kVar).M6(new cba(r2kVar));
                                }
                                break;
                            default:
                                q5fVar2.getClass();
                                Continuation continuation = null;
                                boolean z4 = (p5fVar2 != null ? p5fVar2.a : null) instanceof a7c;
                                a2k a2kVar2 = q5fVar2.a;
                                if (z4) {
                                    a2kVar2.getClass();
                                } else {
                                    g4k g4kVar = (g4k) a2kVar2;
                                    g4kVar.getClass();
                                    ln1.f0(a930.G(g4kVar), null, null, new s3k(g4kVar, continuation, (byte) 3), 3);
                                }
                                break;
                        }
                        return Unit.a;
                    }
                };
                wceVar.R0(objO2);
            }
            hj30.y(ithVar, null, function0, function1, (Function0) objO2, wceVar, 0, 2);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ydc(p5fVar, q5fVar, i, (byte) 12);
        }
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00a5 A[PHI: r0
  0x00a5: PHI (r0v11 int) = (r0v5 int), (r0v6 int), (r0v7 int), (r0v8 int) binds: [B:54:0x00a3, B:57:0x00a8, B:60:0x00ac, B:63:0x00b0] A[DONT_GENERATE, DONT_INLINE]] */
    public static final Object o0(gnd gndVar, int i, Function1 function1) {
        int i2;
        int i3;
        Object objInvoke;
        n7l n7lVarT0;
        ea3 ea3VarG1;
        xs2 xs2Var;
        if (!gndVar.b.o) {
            gmg.b("visitAncestors called on an unattached node");
        }
        n7l n7lVar = gndVar.b.f;
        bvh bvhVarY0 = ln1.y0(gndVar);
        loop0: while (true) {
            i2 = 0;
            i3 = 1;
            objInvoke = null;
            if (bvhVarY0 == null) {
                n7lVarT0 = null;
                break;
            }
            if ((((n7l) bvhVarY0.G.g).e & 1024) != 0) {
                while (n7lVar != null) {
                    if ((n7lVar.d & 1024) != 0) {
                        n7lVarT0 = n7lVar;
                        cil cilVar = null;
                        while (n7lVarT0 != null) {
                            if (n7lVarT0 instanceof gnd) {
                                break loop0;
                            }
                            if ((n7lVarT0.d & 1024) != 0 && (n7lVarT0 instanceof du8)) {
                                int i4 = 0;
                                for (n7l n7lVar2 = ((du8) n7lVarT0).q; n7lVar2 != null; n7lVar2 = n7lVar2.g) {
                                    if ((n7lVar2.d & 1024) != 0) {
                                        i4++;
                                        if (i4 == 1) {
                                            n7lVarT0 = n7lVar2;
                                        } else {
                                            if (cilVar == null) {
                                                cilVar = new cil(new n7l[16]);
                                            }
                                            if (n7lVarT0 != null) {
                                                cilVar.c(n7lVarT0);
                                                n7lVarT0 = null;
                                            }
                                            cilVar.c(n7lVar2);
                                        }
                                    }
                                }
                                if (i4 == 1) {
                                }
                            }
                            n7lVarT0 = ln1.t0(cilVar);
                        }
                    }
                    n7lVar = n7lVar.f;
                }
            }
            bvhVarY0 = bvhVarY0.w();
            n7lVar = (bvhVarY0 == null || (xs2Var = bvhVarY0.G) == null) ? null : (h9y) xs2Var.f;
        }
        gnd gndVar2 = (gnd) n7lVarT0;
        if ((gndVar2 == null || !Intrinsics.f(gndVar2.g1(), gndVar.g1())) && (ea3VarG1 = gndVar.g1()) != null) {
            int i5 = 5;
            if (i == 5) {
                i3 = i5;
            } else {
                i5 = 6;
                if (i == 6) {
                    i3 = i5;
                } else {
                    i5 = 3;
                    if (i == 3) {
                        i3 = i5;
                    } else {
                        i5 = 4;
                        if (i == 4) {
                            i3 = i5;
                        } else if (i == 1) {
                            i3 = 2;
                        } else if (i != 2) {
                            k530.f("Unsupported direction for beyond bounds layout");
                        }
                    }
                }
            }
            uyh uyhVar = (uyh) ea3VarG1;
            if (uyhVar.p.a() <= 0 || !uyhVar.p.c() || !uyhVar.o) {
                return function1.invoke(uyh.s);
            }
            boolean zD1 = uyhVar.d1(i3);
            vyh vyhVar = uyhVar.p;
            int iE = zD1 ? vyhVar.e() : vyhVar.d();
            els elsVar = new els();
            il3 il3Var = uyhVar.q;
            il3Var.getClass();
            pyh pyhVar = new pyh(iE, iE);
            il3Var.a.c(pyhVar);
            elsVar.b = pyhVar;
            int iB = uyhVar.p.b() * 2;
            int iA = uyhVar.p.a();
            if (iB > iA) {
                iB = iA;
            }
            while (objInvoke == null && uyhVar.c1((pyh) elsVar.b, i3) && i2 < iB) {
                pyh pyhVar2 = (pyh) elsVar.b;
                int i6 = pyhVar2.a;
                int i7 = pyhVar2.b;
                if (uyhVar.d1(i3)) {
                    i7++;
                } else {
                    i6--;
                }
                il3 il3Var2 = uyhVar.q;
                il3Var2.getClass();
                pyh pyhVar3 = new pyh(i6, i7);
                il3Var2.a.c(pyhVar3);
                uyhVar.q.a.l((pyh) elsVar.b);
                elsVar.b = pyhVar3;
                i2++;
                ln1.y0(uyhVar).l();
                objInvoke = function1.invoke(new tyh(uyhVar, elsVar, i3));
            }
            uyhVar.q.a.l((pyh) elsVar.b);
            ln1.y0(uyhVar).l();
            return objInvoke;
        }
        return null;
    }

    public static final void p(doh dohVar, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar;
        o7l o7lVar2;
        dohVar.getClass();
        String str = dohVar.c;
        function0.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1920067155);
        int i2 = i | (wceVar2.h(dohVar) ? 4 : 2) | (wceVar2.j(function0) ? 32 : 16) | 384;
        if (wceVar2.t0(i2 & 1, (i2 & 147) != 146)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            zfx.b.getClass();
            float f2 = y29.G;
            o7l o7lVarH0 = ut3.H0(o7lVarE, f2, 0.0f, 2);
            float f3 = y29.E;
            o7l o7lVarJ0 = ut3.J0(o7lVarH0, 0.0f, f2, 0.0f, f3, 5);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar2, 0);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVarJ0);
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
            o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
            idu iduVarA = hdu.a(al6.h, jy9.m, wceVar2, 54);
            int iHashCode2 = Long.hashCode(wceVar2.T);
            q2q q2qVarP2 = wceVar2.p();
            o7l o7lVarF2 = e78.F(wceVar2, o7lVarE2);
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, iduVarA, wa1Var);
            h7z.f(wceVar2, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar2, wa1Var3, wceVar2, qa0Var);
            h7z.f(wceVar2, o7lVarF2, wa1Var4);
            vlf.u.y(new apy(dohVar.a), new uvh(1.0f, true), null, null, riy.Size300, null, null, 0, 0, null, wceVar2, 24576, 0, 1004);
            vlf vlfVar = vlf.j;
            mx8 mx8Var = mx8.a;
            bx8 bx8Var = bx8.D;
            a8g a8gVar = a8g.SMALL;
            String strH = cy3.h(R.string.accessibility_land_boundaries_close, 0, wceVar2);
            String strH2 = cy3.h(R.string.accessibility_land_boundaries_close, 0, wceVar2);
            boolean z = (i2 & SyslogConstants.LOG_ALERT) == 32;
            Object objO0 = wceVar2.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new hua(function0, (byte) 16);
                wceVar2.R0(objO0);
            }
            vlfVar.r(bx8Var, strH, strH2, null, false, a8gVar, null, null, (Function0) objO0, wceVar2, 196608, 216);
            wceVar = wceVar2;
            wceVar.w(true);
            e78.d(wceVar, phw.g(l7lVar, f3));
            h(0, wceVar, null, cy3.h(R.string.land_boundaries_manager_label, 0, wceVar), dohVar.b);
            if (str.length() > 0) {
                wceVar.F0(-708128456);
                e78.d(wceVar, phw.g(l7lVar, f3));
                h(0, wceVar, null, cy3.h(R.string.land_boundaries_designation_label, 0, wceVar), str);
                wceVar.w(false);
            } else {
                wceVar.F0(-707881479);
                wceVar.w(false);
            }
            String str2 = dohVar.d;
            if (str2.length() <= 0) {
                str2 = null;
            }
            if (str2 == null) {
                wceVar.F0(-707816721);
                wceVar.w(false);
            } else {
                wceVar.F0(-707816720);
                e78.d(wceVar, phw.g(l7lVar, f3));
                h(0, wceVar, null, cy3.h(R.string.land_boundaries_access_label, 0, wceVar), str2);
                Unit unit = Unit.a;
                wceVar.w(false);
            }
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new boh(dohVar, function0, o7lVar2, i, (byte) 0);
        }
    }

    public static boolean p0(d7c d7cVar, boolean z) {
        int i;
        lop lopVar = new lop(16);
        boolean z2 = true;
        while (true) {
            lopVar.J(8);
            if (!d7cVar.g(lopVar.a, 0, 8, true)) {
                break;
            }
            long jB = lopVar.B();
            int iM = lopVar.m();
            if (jB != 1) {
                i = 8;
            } else {
                if (!d7cVar.g(lopVar.a, 8, 8, true)) {
                    break;
                }
                lopVar.L(16);
                jB = lopVar.F();
                i = 16;
            }
            long j = i;
            if (jB < j) {
                break;
            }
            int i2 = (int) (jB - j);
            if (z2) {
                if (iM != 1718909296 || i2 < 8) {
                    break;
                }
                lopVar.J(4);
                d7cVar.J(lopVar.a, 0, 4);
                if (lopVar.m() != 1751476579) {
                    break;
                }
                if (!z) {
                    return true;
                }
                d7cVar.r(i2 - 4);
                z2 = false;
            } else {
                if (iM == 1836086884) {
                    return true;
                }
                if (i2 != 0) {
                    d7cVar.r(i2);
                }
            }
        }
        return false;
    }

    public static final void q(pp5 pp5Var, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1349529548);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(pp5Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.h(o7lVar) ? 256 : 128;
        }
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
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
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            int i3 = i2;
            idu iduVarA = hdu.a(al6.h, jy9.m, wceVar, 54);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarE);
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
            doj.d(pp5Var, null, wceVar, i3 & 14);
            vlf vlfVar = vlf.j;
            mx8 mx8Var = mx8.a;
            vlfVar.r(bx8.D, "Close", "Close conditions header", null, false, a8g.SMALL, null, null, function0, wceVar, ((i3 << 21) & 234881024) | 197040, 216);
            wceVar.w(true);
            e78.d(wceVar, phw.g(l7lVar, y29.C));
            vlf vlfVar2 = vlf.u;
            vlfVar2.J(pp5Var.c, null, null, null, viy.Size200, 0, 0, null, null, null, wceVar, 24576, 1006);
            cpy cpyVar = pp5Var.d;
            uiy uiyVar = uiy.Size200;
            mx8 mx8Var2 = zfx.a;
            vlfVar2.I(cpyVar, null, null, o29.d, uiyVar, 0, 0, null, null, null, wceVar, 24576, 0, 998);
            wceVar = wceVar;
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new fe((Object) pp5Var, (Object) function0, (Object) o7lVar, i, (byte) 17);
        }
    }

    public static ac3 q0(ac3 ac3Var, int i) {
        ac3 ac3Var2 = new ac3();
        int i2 = ac3Var.c;
        int i3 = (1 << i) - 2;
        int i4 = 0;
        while (i4 < i2) {
            int i5 = 0;
            for (int i6 = 0; i6 < i; i6++) {
                int i7 = i4 + i6;
                if (i7 >= i2 || ac3Var.d(i7)) {
                    i5 |= 1 << ((i - 1) - i6);
                }
            }
            int i8 = i5 & i3;
            if (i8 == i3) {
                ac3Var2.b(i8, i);
            } else {
                if (i8 == 0) {
                    ac3Var2.b(i5 | 1, i);
                } else {
                    ac3Var2.b(i5, i);
                }
                i4 += i;
            }
            i4--;
            i4 += i;
        }
        return ac3Var2;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x012f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:101:0x0131  */
    /* JADX WARN: Code duplicated, block: B:102:0x0133  */
    /* JADX WARN: Code duplicated, block: B:104:0x0137  */
    /* JADX WARN: Code duplicated, block: B:106:0x013a  */
    /* JADX WARN: Code duplicated, block: B:108:0x0142  */
    /* JADX WARN: Code duplicated, block: B:111:0x014a  */
    /* JADX WARN: Code duplicated, block: B:112:0x014c  */
    /* JADX WARN: Code duplicated, block: B:115:0x015d  */
    /* JADX WARN: Code duplicated, block: B:117:0x016c  */
    /* JADX WARN: Code duplicated, block: B:120:0x0198 A[LOOP:0: B:118:0x0192->B:120:0x0198, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:126:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:129:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:134:0x01de  */
    /* JADX WARN: Code duplicated, block: B:137:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:140:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:143:0x020e  */
    /* JADX WARN: Code duplicated, block: B:144:0x021e  */
    /* JADX WARN: Code duplicated, block: B:147:0x022c  */
    /* JADX WARN: Code duplicated, block: B:148:0x022e  */
    /* JADX WARN: Code duplicated, block: B:154:0x023f  */
    /* JADX WARN: Code duplicated, block: B:157:0x024f  */
    /* JADX WARN: Code duplicated, block: B:158:0x0251  */
    /* JADX WARN: Code duplicated, block: B:164:0x0260  */
    /* JADX WARN: Code duplicated, block: B:167:0x0293  */
    /* JADX WARN: Code duplicated, block: B:168:0x0295  */
    /* JADX WARN: Code duplicated, block: B:172:0x029e  */
    /* JADX WARN: Code duplicated, block: B:175:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:176:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:180:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:183:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:184:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:188:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:191:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:192:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:196:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:199:0x0311  */
    /* JADX WARN: Code duplicated, block: B:202:0x032b  */
    /* JADX WARN: Code duplicated, block: B:203:0x032d  */
    /* JADX WARN: Code duplicated, block: B:207:0x0336  */
    /* JADX WARN: Code duplicated, block: B:210:0x0359  */
    /* JADX WARN: Code duplicated, block: B:211:0x035c  */
    /* JADX WARN: Code duplicated, block: B:214:0x037f  */
    /* JADX WARN: Code duplicated, block: B:215:0x0381  */
    /* JADX WARN: Code duplicated, block: B:219:0x0391  */
    /* JADX WARN: Code duplicated, block: B:222:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:223:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:227:0x03bc  */
    /* JADX WARN: Code duplicated, block: B:230:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:231:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:234:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:235:0x03e5  */
    /* JADX WARN: Code duplicated, block: B:238:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:239:0x03f1  */
    /* JADX WARN: Code duplicated, block: B:242:0x03fb  */
    /* JADX WARN: Code duplicated, block: B:243:0x03fd  */
    /* JADX WARN: Code duplicated, block: B:246:0x0405  */
    /* JADX WARN: Code duplicated, block: B:247:0x0407  */
    /* JADX WARN: Code duplicated, block: B:250:0x041c  */
    /* JADX WARN: Code duplicated, block: B:251:0x041e  */
    /* JADX WARN: Code duplicated, block: B:255:0x042f  */
    /* JADX WARN: Code duplicated, block: B:260:0x0488  */
    /* JADX WARN: Code duplicated, block: B:261:0x048c  */
    /* JADX WARN: Code duplicated, block: B:264:0x04ae  */
    /* JADX WARN: Code duplicated, block: B:265:0x04bc  */
    /* JADX WARN: Code duplicated, block: B:268:0x04d2  */
    /* JADX WARN: Code duplicated, block: B:270:0x051a  */
    /* JADX WARN: Code duplicated, block: B:271:0x051e  */
    /* JADX WARN: Code duplicated, block: B:277:0x0572  */
    /* JADX WARN: Code duplicated, block: B:279:0x0583  */
    /* JADX WARN: Code duplicated, block: B:280:0x0585  */
    /* JADX WARN: Code duplicated, block: B:284:0x05ab  */
    /* JADX WARN: Code duplicated, block: B:288:0x05d0  */
    /* JADX WARN: Code duplicated, block: B:290:0x05de  */
    /* JADX WARN: Code duplicated, block: B:291:0x05e9  */
    /* JADX WARN: Code duplicated, block: B:297:0x061b  */
    /* JADX WARN: Code duplicated, block: B:299:0x0637  */
    /* JADX WARN: Code duplicated, block: B:300:0x0644  */
    /* JADX WARN: Code duplicated, block: B:305:0x06ab  */
    /* JADX WARN: Code duplicated, block: B:307:0x06bb  */
    /* JADX WARN: Code duplicated, block: B:309:0x06c1  */
    /* JADX WARN: Code duplicated, block: B:30:0x005c  */
    /* JADX WARN: Code duplicated, block: B:312:0x06d3  */
    /* JADX WARN: Code duplicated, block: B:323:0x01b9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:324:0x01d1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:325:? A[LOOP:5: B:127:0x01bf->B:325:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:326:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x0062  */
    /* JADX WARN: Code duplicated, block: B:33:0x0065  */
    /* JADX WARN: Code duplicated, block: B:37:0x006d  */
    /* JADX WARN: Code duplicated, block: B:39:0x0075  */
    /* JADX WARN: Code duplicated, block: B:40:0x0078  */
    /* JADX WARN: Code duplicated, block: B:42:0x007d  */
    /* JADX WARN: Code duplicated, block: B:45:0x0085  */
    /* JADX WARN: Code duplicated, block: B:47:0x008b  */
    /* JADX WARN: Code duplicated, block: B:48:0x008e  */
    /* JADX WARN: Code duplicated, block: B:52:0x009a  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:69:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:76:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:81:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:91:0x010b  */
    /* JADX WARN: Code duplicated, block: B:94:0x0114  */
    public static final void r(final ks ksVar, final d7w d7wVar, o7l o7lVar, d7w d7wVar2, final y3e y3eVar, final t6w t6wVar, final ufx ufxVar, final Function1 function1, final Function0 function0, boolean z, c4e c4eVar, rk5 rk5Var, final int i, final int i2, final int i3) {
        int i4;
        boolean z2;
        int i5;
        int i6;
        int i7;
        int i8;
        boolean z3;
        wce wceVar;
        final o7l o7lVar2;
        final d7w d7wVar3;
        final c4e c4eVar2;
        final boolean z4;
        f6s f6sVarE;
        int i9;
        l7l l7lVar;
        d7w d7wVar4;
        c4e c4eVar3;
        boolean z5;
        d7w d7wVar5;
        o7l o7lVar3;
        d7w d7wVar6;
        ArrayList arrayListV;
        Map map;
        ArrayList arrayListK;
        d7w d7wVar7;
        List listB0;
        ArrayList arrayList;
        boolean z6;
        Iterator it;
        Iterator it2;
        boolean z7;
        Object objO0;
        pk5 pk5Var;
        to6 to6Var;
        Object objO1;
        lgl lglVar;
        Object objO2;
        uhl uhlVar;
        Object objO3;
        int i10;
        boolean z8;
        boolean zH;
        Object objO4;
        byte b2;
        boolean z9;
        Object objO5;
        boolean z10;
        Object objO6;
        uhl uhlVarN0;
        boolean z11;
        boolean zH2;
        Object objO7;
        byte b3;
        boolean z12;
        Object objO8;
        boolean z13;
        Object objO9;
        Object objO10;
        Map map2;
        boolean z14;
        Object objO11;
        boolean z15;
        boolean z16;
        boolean zE;
        Object objO12;
        int i11;
        boolean z17;
        Object objO13;
        boolean z18;
        boolean z19;
        boolean z20;
        int i12;
        boolean z21;
        boolean z22;
        boolean z23;
        boolean z24;
        ArrayList arrayList2;
        boolean zH3;
        Object objO14;
        o7l o7lVar4;
        d7w d7wVar8;
        d7w d7wVar9;
        wce wceVar2;
        ArrayList arrayList3;
        boolean z25;
        vuh vuhVar;
        Iterator it3;
        vuh vuhVar2;
        Iterator it4;
        d7w d7wVar10;
        boolean z26;
        byte b4;
        Object objO15;
        pk5 pk5Var2;
        byte b5;
        o7l o7lVarB;
        f8v f8vVar;
        Object obj;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        ejs ejsVar = bb20.k;
        wce wceVar3 = (wce) rk5Var;
        wceVar3.H0(591401620);
        int i18 = (i & 6) == 0 ? (wceVar3.h(ksVar) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i18 |= wceVar3.h(d7wVar) ? 32 : 16;
        }
        int i19 = i18 | 384;
        int i20 = i3 & 8;
        if (i20 == 0) {
            if ((i & 3072) == 0) {
                i19 |= wceVar3.h(d7wVar2) ? 2048 : 1024;
            }
            if ((i & 24576) == 0) {
                if (wceVar3.j(y3eVar)) {
                    i17 = 16384;
                } else {
                    i17 = 8192;
                }
                i19 |= i17;
            }
            if ((196608 & i) != 0) {
                if (wceVar3.h(t6wVar)) {
                    i16 = 131072;
                } else {
                    i16 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
                }
                i19 |= i16;
            }
            if ((i & 1572864) == 0) {
                if (wceVar3.h(ufxVar)) {
                    i15 = ByteChannelKt.CHANNEL_MAX_SIZE;
                } else {
                    i15 = 524288;
                }
                i19 |= i15;
            }
            if ((i & 12582912) == 0) {
                if (wceVar3.j(function1)) {
                    i14 = 8388608;
                } else {
                    i14 = 4194304;
                }
                i19 |= i14;
            }
            if ((i & 100663296) == 0) {
                if (wceVar3.j(function0)) {
                    i13 = 67108864;
                } else {
                    i13 = 33554432;
                }
                i19 |= i13;
            }
            i4 = i3 & 512;
            if (i4 != 0) {
                i19 |= 805306368;
                z2 = z;
            } else {
                z2 = z;
                if ((i & 805306368) == 0) {
                    if (wceVar3.i(z2)) {
                        i5 = 536870912;
                    } else {
                        i5 = 268435456;
                    }
                    i19 |= i5;
                }
            }
            i6 = i3 & 1024;
            if (i6 != 0) {
                i7 = 6;
            } else if ((i2 & 6) == 0) {
                if (wceVar3.j(c4eVar)) {
                    i8 = 4;
                } else {
                    i8 = 2;
                }
                i7 = i2 | i8;
            } else {
                i7 = i2;
            }
            if ((i19 & 306783379) == 306783378 || (i7 & 3) != 2) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (wceVar3.t0(i19 & 1, z3)) {
                wceVar3.y0();
                i9 = i & 1;
                l7lVar = l7l.b;
                if (i9 != 0 || wceVar3.R()) {
                    if (i20 != 0) {
                        d7wVar4 = null;
                    } else {
                        d7wVar4 = d7wVar2;
                    }
                    if (i4 != 0) {
                        z2 = false;
                    }
                    if (i6 != 0) {
                        c4eVar3 = d0f.e;
                    } else {
                        c4eVar3 = c4eVar;
                    }
                    z5 = z2;
                    d7wVar5 = d7wVar4;
                    o7lVar3 = l7lVar;
                } else {
                    wceVar3.w0();
                    o7lVar3 = o7lVar;
                    c4eVar3 = c4eVar;
                    z5 = z2;
                    d7wVar5 = d7wVar2;
                }
                wceVar3.x();
                if (d7wVar5 == null) {
                    d7wVar6 = d7wVar;
                } else {
                    d7wVar6 = d7wVar5;
                }
                arrayListV = w52.v(new d7w[]{d7wVar, d7wVar5});
                map = d7wVar6.b;
                if (!map.isEmpty()) {
                    k530.l("An AdaptiveSheet must declare at least one section, e.g. collapsed { ... }.");
                    return;
                }
                arrayListK = psg.K(map);
                if (arrayListK.size() <= 1) {
                    wg3.l(d6e.h(arrayListK.size(), "At most one AdaptiveSheet section may fill the remaining height; give the others a maxHeight. Found ", "."));
                    return;
                }
                d7wVar7 = d7wVar5;
                listB0 = CollectionsKt.B0(map.values(), new gp6((byte) 8));
                z6 = z5;
                arrayList = new ArrayList(jz4.q(10, listB0));
                it = listB0.iterator();
                while (it.hasNext()) {
                    arrayList.add(((c8v) it.next()).a.getSheetState());
                }
                if (!(listB0 instanceof Collection) && listB0.isEmpty()) {
                    z7 = false;
                    break;
                }
                it2 = listB0.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (((c8v) it2.next()).b instanceof n9v) {
                            z7 = true;
                            break;
                        }
                    } else {
                        z7 = false;
                        break;
                    }
                }
                cn8 cn8VarH = uhj.H(wceVar3);
                objO0 = wceVar3.o0();
                pk5Var = qk5.a;
                if (objO0 == pk5Var) {
                    objO0 = isg.y(h.b, wceVar3);
                    wceVar3.R0(objO0);
                }
                to6Var = (to6) objO0;
                objO1 = wceVar3.o0();
                if (objO1 == pk5Var) {
                    objO1 = u.d(wceVar3);
                }
                lglVar = (lgl) objO1;
                objO2 = wceVar3.o0();
                if (objO2 == pk5Var) {
                    objO2 = b.d(Boolean.FALSE, vlf.t);
                    wceVar3.R0(objO2);
                }
                uhlVar = (uhl) objO2;
                objO3 = wceVar3.o0();
                if (objO3 == pk5Var) {
                    objO3 = new ym7((Object) lglVar, (Object) uhlVar, (Continuation) null, (byte) 22);
                    wceVar3.R0(objO3);
                }
                isg.k(wceVar3, lglVar, (Function2) objO3);
                i10 = i19 & 14;
                if (i10 == 4) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                zH = z8 | wceVar3.h(uhlVar);
                objO4 = wceVar3.o0();
                if (!zH || objO4 == pk5Var) {
                    b2 = 4;
                    objO4 = new pb(ksVar, uhlVar, b2);
                    wceVar3.R0(objO4);
                } else {
                    b2 = 4;
                }
                wceVar3.l0((Function0) objO4);
                if (i10 == b2) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                objO5 = wceVar3.o0();
                if (z9 || objO5 == pk5Var) {
                    objO5 = new hr9(new c7w(ksVar.a, new lgl(), to6Var, ksVar.b), new uq(ksVar, (byte) 3), new gr(ksVar, (byte) 1), new gr(ksVar, (byte) 2));
                    wceVar3.R0(objO5);
                }
                hr9 hr9Var = (hr9) objO5;
                Object obj2 = d7wVar6.a;
                if (i10 == 4) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objO6 = wceVar3.o0();
                if (z10 || objO6 == pk5Var) {
                    objO6 = new or(ksVar, null, (byte) 0);
                    wceVar3.R0(objO6);
                }
                isg.m(ksVar, obj2, (Function2) objO6, wceVar3);
                uhlVarN0 = al6.N0(function0, wceVar3);
                if (i10 == 4) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                zH2 = z11 | wceVar3.h(uhlVarN0);
                objO7 = wceVar3.o0();
                if (zH2 || objO7 == pk5Var) {
                    objO7 = new qr(ksVar, uhlVarN0, null, (byte) 0);
                    wceVar3.R0(objO7);
                }
                isg.k(wceVar3, ksVar, (Function2) objO7);
                b3 = 4;
                if (i10 == 4) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                objO8 = wceVar3.o0();
                if (z12 || objO8 == pk5Var) {
                    objO8 = new wq(ksVar, null, b3);
                    wceVar3.R0(objO8);
                }
                isg.k(wceVar3, ksVar, (Function2) objO8);
                if (i10 == 4) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                objO9 = wceVar3.o0();
                if (z13 || objO9 == pk5Var) {
                    objO9 = new wq(ksVar, null, (byte) 3);
                    wceVar3.R0(objO9);
                }
                isg.k(wceVar3, ksVar, (Function2) objO9);
                objO10 = wceVar3.o0();
                if (objO10 == pk5Var) {
                    objO10 = new LinkedHashMap();
                    wceVar3.R0(objO10);
                }
                map2 = (Map) objO10;
                Map map3 = q6w.a;
                o7l o7lVarJ = hzg.j(phw.e(o7lVar3, 1.0f));
                if (i10 == 4) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                objO11 = wceVar3.o0();
                if (z14 || objO11 == pk5Var) {
                    objO11 = new jq(ksVar, (byte) 5);
                    wceVar3.R0(objO11);
                }
                o7l o7lVarX = p45.X(vbh.S(o7lVarJ, (y3e) objO11), hr9Var, null);
                e21 e21Var = ksVar.a;
                lbo lboVar = lbo.Vertical;
                if (ksVar.h().size() > 1) {
                    z15 = true;
                } else {
                    z15 = false;
                }
                o7l o7lVarA = hzu.a(j62.v(o7lVarX, e21Var, lboVar, z15, lglVar, ksVar.b, 16), ksVar.o, lboVar, false, true, cn8VarH, null, 200);
                if (i10 == 4) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                zE = z16 | wceVar3.e(24.0f);
                objO12 = wceVar3.o0();
                if (zE || objO12 == pk5Var) {
                    objO12 = new uq(ksVar, (byte) 4);
                    wceVar3.R0(objO12);
                }
                i11 = (i19 >> 18) & 14;
                o7l o7lVarN = yg8.n(ln1.Z(o7lVarA, (Function1) objO12), ufxVar.a(wceVar3, i11).a, ejsVar);
                if (i10 == 4) {
                    z17 = true;
                } else {
                    z17 = false;
                }
                objO13 = wceVar3.o0();
                if (z17 || objO13 == pk5Var) {
                    objO13 = new uq(ksVar, (byte) 2);
                    wceVar3.R0(objO13);
                }
                o7l o7lVarF = eo1.F(o7lVarN, (Function1) objO13);
                boolean zJ = wceVar3.j(arrayList);
                if ((i19 & 29360128) == 8388608) {
                    z18 = true;
                } else {
                    z18 = false;
                }
                boolean z27 = zJ | z18;
                if ((i19 & 458752) == 131072) {
                    z19 = true;
                } else {
                    z19 = false;
                }
                boolean zH4 = z27 | z19 | wceVar3.h(d7wVar6);
                if (i10 == 4) {
                    z20 = true;
                } else {
                    z20 = false;
                }
                boolean z28 = z20 | zH4;
                i12 = i19;
                if ((i12 & 7168) == 2048) {
                    z21 = true;
                } else {
                    z21 = false;
                }
                boolean z29 = z28 | z21;
                if ((i12 & SyslogConstants.LOG_ALERT) == 32) {
                    z22 = true;
                } else {
                    z22 = false;
                }
                boolean zJ2 = z29 | z22 | wceVar3.j(map2);
                z23 = z7;
                boolean zI = zJ2 | wceVar3.i(z23);
                if ((i12 & 1879048192) == 536870912) {
                    z24 = true;
                } else {
                    z24 = false;
                }
                boolean z30 = zI | z24;
                arrayList2 = arrayListV;
                zH3 = z30 | wceVar3.h(arrayList2);
                objO14 = wceVar3.o0();
                if (!zH3 || objO14 == pk5Var) {
                    o7lVar4 = o7lVar3;
                    d7wVar8 = d7wVar6;
                    d7wVar9 = d7wVar7;
                    wceVar2 = wceVar3;
                    nr nrVar = new nr(arrayList, d7wVar8, d7wVar9, z23, ksVar, z6, function1, t6wVar, d7wVar, map2, arrayList2);
                    arrayList3 = arrayList;
                    z25 = z6;
                    arrayList2 = arrayList2;
                    wceVar2.R0(nrVar);
                    objO14 = nrVar;
                } else {
                    z25 = z6;
                    o7lVar4 = o7lVar3;
                    d7wVar8 = d7wVar6;
                    d7wVar9 = d7wVar7;
                    wceVar2 = wceVar3;
                    arrayList3 = arrayList;
                }
                mok mokVar = (mok) objO14;
                int iHashCode = Long.hashCode(wceVar2.T);
                q2q q2qVarP = wceVar2.p();
                o7l o7lVarF2 = e78.F(wceVar2, o7lVarF);
                jk5.j0.getClass();
                vuhVar = ik5.b;
                wceVar2.J0();
                if (wceVar2.S) {
                    wceVar2.o(vuhVar);
                } else {
                    wceVar2.U0();
                }
                h7z.f(wceVar2, mokVar, ik5.g);
                h7z.f(wceVar2, q2qVarP, ik5.f);
                h7z.b(wceVar2, Integer.valueOf(iHashCode), ik5.j);
                h7z.e(wceVar2, ik5.k);
                h7z.f(wceVar2, o7lVarF2, ik5.d);
                if (y3eVar == null) {
                    wceVar2.F0(-517759167);
                    wceVar2.w(false);
                } else {
                    wceVar2.F0(-517759166);
                    wceVar2.F0(676036133);
                    it3 = arrayList3.iterator();
                    while (it3.hasNext()) {
                        f7w f7wVar = (f7w) it3.next();
                        wceVar2.A0(-1059369474, f7wVar);
                        int i21 = i11;
                        ejs ejsVar2 = ejsVar;
                        o7l o7lVarN2 = yg8.n(hzg.H(r24, new v5w(f7wVar)), ufxVar.a(wceVar2, i21).a, ejsVar2);
                        mok mokVarC = rj3.c(jy9.c, false);
                        int iHashCode2 = Long.hashCode(wceVar2.T);
                        q2q q2qVarP2 = wceVar2.p();
                        o7l o7lVarF3 = e78.F(wceVar2, o7lVarN2);
                        jk5.j0.getClass();
                        vuhVar2 = ik5.b;
                        wceVar2.J0();
                        Iterator it5 = it3;
                        if (wceVar2.S) {
                            wceVar2.o(vuhVar2);
                        } else {
                            wceVar2.U0();
                        }
                        h7z.f(wceVar2, mokVarC, ik5.g);
                        h7z.f(wceVar2, q2qVarP2, ik5.f);
                        h7z.b(wceVar2, Integer.valueOf(iHashCode2), ik5.j);
                        h7z.e(wceVar2, ik5.k);
                        h7z.f(wceVar2, o7lVarF3, ik5.d);
                        y3eVar.invoke(f7wVar, wceVar2, 0);
                        wceVar2.w(true);
                        wceVar2.w(false);
                        it3 = it5;
                        i11 = i21;
                        ejsVar = ejsVar2;
                    }
                    wceVar2.w(false);
                    Unit unit = Unit.a;
                    wceVar2.w(false);
                }
                wceVar2.F0(676050412);
                it4 = arrayList2.iterator();
                while (it4.hasNext()) {
                    d7wVar10 = (d7w) it4.next();
                    wceVar2.A0(1908743763, d7wVar10.a);
                    if (d7wVar10 == d7wVar8) {
                        z26 = true;
                    } else {
                        z26 = false;
                    }
                    wceVar2.F0(1908748240);
                    b4 = 10;
                    for (c8v c8vVar : CollectionsKt.B0(d7wVar10.b.values(), new gp6(b4))) {
                        wceVar2.A0(-1399073870, c8vVar.a);
                        if (c8vVar.a.getSheetState().ordinal() > ksVar.k().ordinal() && z26) {
                            pk5Var2 = pk5Var;
                            b5 = 16;
                            wceVar2.F0(-421315533);
                            wceVar2.w(false);
                            o7lVarB = l7lVar;
                        } else {
                            wceVar2.F0(-421416934);
                            objO15 = wceVar2.o0();
                            pk5Var2 = pk5Var;
                            if (objO15 == pk5Var2) {
                                b5 = 16;
                                objO15 = new z9(b5);
                                wceVar2.R0(objO15);
                            } else {
                                b5 = 16;
                            }
                            o7lVarB = yhv.b(r24, (Function1) objO15);
                            wceVar2.w(false);
                        }
                        wceVar2.F0(-1399059605);
                        for (u5w u5wVar : x(c8vVar, d7wVar10.a)) {
                            wceVar2.A0(1284629420, u5wVar.b);
                            Object obj3 = d7wVar10.a;
                            o7l o7lVarD = hzg.H(r24, u5wVar).d(o7lVarB);
                            f8vVar = u5wVar.b;
                            if (f8vVar != null) {
                                obj = ((r90) sjk.c(f8vVar, c8vVar.e)).a;
                            } else {
                                obj = c8vVar.d;
                            }
                            wce wceVar4 = wceVar2;
                            c4eVar3.invoke(obj3, o7lVarD, obj, wceVar4, Integer.valueOf((i7 << 9) & 7168));
                            wceVar4.w(false);
                            o7lVarB = o7lVarB;
                            b4 = 10;
                            pk5Var2 = pk5Var2;
                            c8vVar = c8vVar;
                            wceVar2 = wceVar4;
                            b5 = 16;
                            it4 = it4;
                        }
                        pk5Var = pk5Var2;
                        wce wceVar5 = wceVar2;
                        wceVar5.w(false);
                        wceVar5.w(false);
                    }
                    wce wceVar6 = wceVar2;
                    wceVar6.w(false);
                    wceVar6.w(false);
                }
                wceVar = wceVar2;
                wceVar.w(false);
                wceVar.w(true);
                z4 = z25;
                c4eVar2 = c4eVar3;
                d7wVar3 = d7wVar9;
                o7lVar2 = o7lVar4;
            } else {
                wceVar = wceVar3;
                wceVar.w0();
                o7lVar2 = o7lVar;
                d7wVar3 = d7wVar2;
                c4eVar2 = c4eVar;
                z4 = z2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new Function2() { // from class: kr
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj4, Object obj5) {
                        ((Integer) obj5).getClass();
                        int iI0 = p45.i0(i | 1);
                        int iI1 = p45.i0(i2);
                        keh.r(ksVar, d7wVar, o7lVar2, d7wVar3, y3eVar, t6wVar, ufxVar, function1, function0, z4, c4eVar2, (rk5) obj4, iI0, iI1, i3);
                        return Unit.a;
                    }
                };
            }
        }
        i19 = i18 | 3456;
        if ((i & 24576) == 0) {
            if (wceVar3.j(y3eVar)) {
                i17 = 16384;
            } else {
                i17 = 8192;
            }
            i19 |= i17;
        }
        if ((196608 & i) != 0) {
            if (wceVar3.h(t6wVar)) {
                i16 = 131072;
            } else {
                i16 = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
            }
            i19 |= i16;
        }
        if ((i & 1572864) == 0) {
            if (wceVar3.h(ufxVar)) {
                i15 = ByteChannelKt.CHANNEL_MAX_SIZE;
            } else {
                i15 = 524288;
            }
            i19 |= i15;
        }
        if ((i & 12582912) == 0) {
            if (wceVar3.j(function1)) {
                i14 = 8388608;
            } else {
                i14 = 4194304;
            }
            i19 |= i14;
        }
        if ((i & 100663296) == 0) {
            if (wceVar3.j(function0)) {
                i13 = 67108864;
            } else {
                i13 = 33554432;
            }
            i19 |= i13;
        }
        i4 = i3 & 512;
        if (i4 != 0) {
            i19 |= 805306368;
            z2 = z;
        } else {
            z2 = z;
            if ((i & 805306368) == 0) {
                if (wceVar3.i(z2)) {
                    i5 = 536870912;
                } else {
                    i5 = 268435456;
                }
                i19 |= i5;
            }
        }
        i6 = i3 & 1024;
        if (i6 != 0) {
            i7 = 6;
        } else if ((i2 & 6) == 0) {
            if (wceVar3.j(c4eVar)) {
                i8 = 4;
            } else {
                i8 = 2;
            }
            i7 = i2 | i8;
        } else {
            i7 = i2;
        }
        if ((i19 & 306783379) == 306783378) {
            z3 = true;
        } else {
            z3 = true;
        }
        if (wceVar3.t0(i19 & 1, z3)) {
            wceVar3.y0();
            i9 = i & 1;
            l7lVar = l7l.b;
            if (i9 != 0) {
                if (i20 != 0) {
                    d7wVar4 = null;
                } else {
                    d7wVar4 = d7wVar2;
                }
                if (i4 != 0) {
                    z2 = false;
                }
                if (i6 != 0) {
                    c4eVar3 = d0f.e;
                } else {
                    c4eVar3 = c4eVar;
                }
                z5 = z2;
                d7wVar5 = d7wVar4;
                o7lVar3 = l7lVar;
            } else {
                if (i20 != 0) {
                    d7wVar4 = null;
                } else {
                    d7wVar4 = d7wVar2;
                }
                if (i4 != 0) {
                    z2 = false;
                }
                if (i6 != 0) {
                    c4eVar3 = d0f.e;
                } else {
                    c4eVar3 = c4eVar;
                }
                z5 = z2;
                d7wVar5 = d7wVar4;
                o7lVar3 = l7lVar;
            }
            wceVar3.x();
            if (d7wVar5 == null) {
                d7wVar6 = d7wVar;
            } else {
                d7wVar6 = d7wVar5;
            }
            arrayListV = w52.v(new d7w[]{d7wVar, d7wVar5});
            map = d7wVar6.b;
            if (!map.isEmpty()) {
                k530.l("An AdaptiveSheet must declare at least one section, e.g. collapsed { ... }.");
                return;
            }
            arrayListK = psg.K(map);
            if (arrayListK.size() <= 1) {
                wg3.l(d6e.h(arrayListK.size(), "At most one AdaptiveSheet section may fill the remaining height; give the others a maxHeight. Found ", "."));
                return;
            }
            d7wVar7 = d7wVar5;
            listB0 = CollectionsKt.B0(map.values(), new gp6((byte) 8));
            z6 = z5;
            arrayList = new ArrayList(jz4.q(10, listB0));
            it = listB0.iterator();
            while (it.hasNext()) {
                arrayList.add(((c8v) it.next()).a.getSheetState());
            }
            if (!(listB0 instanceof Collection)) {
                it2 = listB0.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (((c8v) it2.next()).b instanceof n9v) {
                            z7 = true;
                            break;
                        }
                    } else {
                        z7 = false;
                        break;
                    }
                }
            } else {
                it2 = listB0.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (((c8v) it2.next()).b instanceof n9v) {
                            z7 = true;
                            break;
                        }
                    } else {
                        z7 = false;
                        break;
                    }
                }
            }
            cn8 cn8VarH2 = uhj.H(wceVar3);
            objO0 = wceVar3.o0();
            pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = isg.y(h.b, wceVar3);
                wceVar3.R0(objO0);
            }
            to6Var = (to6) objO0;
            objO1 = wceVar3.o0();
            if (objO1 == pk5Var) {
                objO1 = u.d(wceVar3);
            }
            lglVar = (lgl) objO1;
            objO2 = wceVar3.o0();
            if (objO2 == pk5Var) {
                objO2 = b.d(Boolean.FALSE, vlf.t);
                wceVar3.R0(objO2);
            }
            uhlVar = (uhl) objO2;
            objO3 = wceVar3.o0();
            if (objO3 == pk5Var) {
                objO3 = new ym7((Object) lglVar, (Object) uhlVar, (Continuation) null, (byte) 22);
                wceVar3.R0(objO3);
            }
            isg.k(wceVar3, lglVar, (Function2) objO3);
            i10 = i19 & 14;
            if (i10 == 4) {
                z8 = true;
            } else {
                z8 = false;
            }
            zH = z8 | wceVar3.h(uhlVar);
            objO4 = wceVar3.o0();
            if (zH) {
                b2 = 4;
                objO4 = new pb(ksVar, uhlVar, b2);
                wceVar3.R0(objO4);
            } else {
                b2 = 4;
                objO4 = new pb(ksVar, uhlVar, b2);
                wceVar3.R0(objO4);
            }
            wceVar3.l0((Function0) objO4);
            if (i10 == b2) {
                z9 = true;
            } else {
                z9 = false;
            }
            objO5 = wceVar3.o0();
            if (z9) {
                objO5 = new hr9(new c7w(ksVar.a, new lgl(), to6Var, ksVar.b), new uq(ksVar, (byte) 3), new gr(ksVar, (byte) 1), new gr(ksVar, (byte) 2));
                wceVar3.R0(objO5);
            } else {
                objO5 = new hr9(new c7w(ksVar.a, new lgl(), to6Var, ksVar.b), new uq(ksVar, (byte) 3), new gr(ksVar, (byte) 1), new gr(ksVar, (byte) 2));
                wceVar3.R0(objO5);
            }
            hr9 hr9Var2 = (hr9) objO5;
            Object obj4 = d7wVar6.a;
            if (i10 == 4) {
                z10 = true;
            } else {
                z10 = false;
            }
            objO6 = wceVar3.o0();
            if (z10) {
                objO6 = new or(ksVar, null, (byte) 0);
                wceVar3.R0(objO6);
            } else {
                objO6 = new or(ksVar, null, (byte) 0);
                wceVar3.R0(objO6);
            }
            isg.m(ksVar, obj4, (Function2) objO6, wceVar3);
            uhlVarN0 = al6.N0(function0, wceVar3);
            if (i10 == 4) {
                z11 = true;
            } else {
                z11 = false;
            }
            zH2 = z11 | wceVar3.h(uhlVarN0);
            objO7 = wceVar3.o0();
            if (zH2) {
                objO7 = new qr(ksVar, uhlVarN0, null, (byte) 0);
                wceVar3.R0(objO7);
            } else {
                objO7 = new qr(ksVar, uhlVarN0, null, (byte) 0);
                wceVar3.R0(objO7);
            }
            isg.k(wceVar3, ksVar, (Function2) objO7);
            b3 = 4;
            if (i10 == 4) {
                z12 = true;
            } else {
                z12 = false;
            }
            objO8 = wceVar3.o0();
            if (z12) {
                objO8 = new wq(ksVar, null, b3);
                wceVar3.R0(objO8);
            } else {
                objO8 = new wq(ksVar, null, b3);
                wceVar3.R0(objO8);
            }
            isg.k(wceVar3, ksVar, (Function2) objO8);
            if (i10 == 4) {
                z13 = true;
            } else {
                z13 = false;
            }
            objO9 = wceVar3.o0();
            if (z13) {
                objO9 = new wq(ksVar, null, (byte) 3);
                wceVar3.R0(objO9);
            } else {
                objO9 = new wq(ksVar, null, (byte) 3);
                wceVar3.R0(objO9);
            }
            isg.k(wceVar3, ksVar, (Function2) objO9);
            objO10 = wceVar3.o0();
            if (objO10 == pk5Var) {
                objO10 = new LinkedHashMap();
                wceVar3.R0(objO10);
            }
            map2 = (Map) objO10;
            Map map4 = q6w.a;
            o7l o7lVarJ2 = hzg.j(phw.e(o7lVar3, 1.0f));
            if (i10 == 4) {
                z14 = true;
            } else {
                z14 = false;
            }
            objO11 = wceVar3.o0();
            if (z14) {
                objO11 = new jq(ksVar, (byte) 5);
                wceVar3.R0(objO11);
            } else {
                objO11 = new jq(ksVar, (byte) 5);
                wceVar3.R0(objO11);
            }
            o7l o7lVarX2 = p45.X(vbh.S(o7lVarJ2, (y3e) objO11), hr9Var2, null);
            e21 e21Var2 = ksVar.a;
            lbo lboVar2 = lbo.Vertical;
            if (ksVar.h().size() > 1) {
                z15 = true;
            } else {
                z15 = false;
            }
            o7l o7lVarA2 = hzu.a(j62.v(o7lVarX2, e21Var2, lboVar2, z15, lglVar, ksVar.b, 16), ksVar.o, lboVar2, false, true, cn8VarH2, null, 200);
            if (i10 == 4) {
                z16 = true;
            } else {
                z16 = false;
            }
            zE = z16 | wceVar3.e(24.0f);
            objO12 = wceVar3.o0();
            if (zE) {
                objO12 = new uq(ksVar, (byte) 4);
                wceVar3.R0(objO12);
            } else {
                objO12 = new uq(ksVar, (byte) 4);
                wceVar3.R0(objO12);
            }
            i11 = (i19 >> 18) & 14;
            o7l o7lVarN3 = yg8.n(ln1.Z(o7lVarA2, (Function1) objO12), ufxVar.a(wceVar3, i11).a, ejsVar);
            if (i10 == 4) {
                z17 = true;
            } else {
                z17 = false;
            }
            objO13 = wceVar3.o0();
            if (z17) {
                objO13 = new uq(ksVar, (byte) 2);
                wceVar3.R0(objO13);
            } else {
                objO13 = new uq(ksVar, (byte) 2);
                wceVar3.R0(objO13);
            }
            o7l o7lVarF4 = eo1.F(o7lVarN3, (Function1) objO13);
            boolean zJ3 = wceVar3.j(arrayList);
            if ((i19 & 29360128) == 8388608) {
                z18 = true;
            } else {
                z18 = false;
            }
            boolean z210 = zJ3 | z18;
            if ((i19 & 458752) == 131072) {
                z19 = true;
            } else {
                z19 = false;
            }
            boolean zH5 = z210 | z19 | wceVar3.h(d7wVar6);
            if (i10 == 4) {
                z20 = true;
            } else {
                z20 = false;
            }
            boolean z211 = z20 | zH5;
            i12 = i19;
            if ((i12 & 7168) == 2048) {
                z21 = true;
            } else {
                z21 = false;
            }
            boolean z212 = z211 | z21;
            if ((i12 & SyslogConstants.LOG_ALERT) == 32) {
                z22 = true;
            } else {
                z22 = false;
            }
            boolean zJ4 = z212 | z22 | wceVar3.j(map2);
            z23 = z7;
            boolean zI2 = zJ4 | wceVar3.i(z23);
            if ((i12 & 1879048192) == 536870912) {
                z24 = true;
            } else {
                z24 = false;
            }
            boolean z31 = zI2 | z24;
            arrayList2 = arrayListV;
            zH3 = z31 | wceVar3.h(arrayList2);
            objO14 = wceVar3.o0();
            if (zH3) {
                o7lVar4 = o7lVar3;
                d7wVar8 = d7wVar6;
                d7wVar9 = d7wVar7;
                wceVar2 = wceVar3;
                nr nrVar2 = new nr(arrayList, d7wVar8, d7wVar9, z23, ksVar, z6, function1, t6wVar, d7wVar, map2, arrayList2);
                arrayList3 = arrayList;
                z25 = z6;
                arrayList2 = arrayList2;
                wceVar2.R0(nrVar2);
                objO14 = nrVar2;
            } else {
                o7lVar4 = o7lVar3;
                d7wVar8 = d7wVar6;
                d7wVar9 = d7wVar7;
                wceVar2 = wceVar3;
                nr nrVar3 = new nr(arrayList, d7wVar8, d7wVar9, z23, ksVar, z6, function1, t6wVar, d7wVar, map2, arrayList2);
                arrayList3 = arrayList;
                z25 = z6;
                arrayList2 = arrayList2;
                wceVar2.R0(nrVar3);
                objO14 = nrVar3;
            }
            mok mokVar2 = (mok) objO14;
            int iHashCode3 = Long.hashCode(wceVar2.T);
            q2q q2qVarP3 = wceVar2.p();
            o7l o7lVarF5 = e78.F(wceVar2, o7lVarF4);
            jk5.j0.getClass();
            vuhVar = ik5.b;
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, mokVar2, ik5.g);
            h7z.f(wceVar2, q2qVarP3, ik5.f);
            h7z.b(wceVar2, Integer.valueOf(iHashCode3), ik5.j);
            h7z.e(wceVar2, ik5.k);
            h7z.f(wceVar2, o7lVarF5, ik5.d);
            if (y3eVar == null) {
                wceVar2.F0(-517759167);
                wceVar2.w(false);
            } else {
                wceVar2.F0(-517759166);
                wceVar2.F0(676036133);
                it3 = arrayList3.iterator();
                while (it3.hasNext()) {
                    f7w f7wVar2 = (f7w) it3.next();
                    wceVar2.A0(-1059369474, f7wVar2);
                    int i22 = i11;
                    ejs ejsVar3 = ejsVar;
                    o7l o7lVarN4 = yg8.n(hzg.H(r24, new v5w(f7wVar2)), ufxVar.a(wceVar2, i22).a, ejsVar3);
                    mok mokVarC2 = rj3.c(jy9.c, false);
                    int iHashCode4 = Long.hashCode(wceVar2.T);
                    q2q q2qVarP4 = wceVar2.p();
                    o7l o7lVarF6 = e78.F(wceVar2, o7lVarN4);
                    jk5.j0.getClass();
                    vuhVar2 = ik5.b;
                    wceVar2.J0();
                    Iterator it6 = it3;
                    if (wceVar2.S) {
                        wceVar2.o(vuhVar2);
                    } else {
                        wceVar2.U0();
                    }
                    h7z.f(wceVar2, mokVarC2, ik5.g);
                    h7z.f(wceVar2, q2qVarP4, ik5.f);
                    h7z.b(wceVar2, Integer.valueOf(iHashCode4), ik5.j);
                    h7z.e(wceVar2, ik5.k);
                    h7z.f(wceVar2, o7lVarF6, ik5.d);
                    y3eVar.invoke(f7wVar2, wceVar2, 0);
                    wceVar2.w(true);
                    wceVar2.w(false);
                    it3 = it6;
                    i11 = i22;
                    ejsVar = ejsVar3;
                }
                wceVar2.w(false);
                Unit unit2 = Unit.a;
                wceVar2.w(false);
            }
            wceVar2.F0(676050412);
            it4 = arrayList2.iterator();
            while (it4.hasNext()) {
                d7wVar10 = (d7w) it4.next();
                wceVar2.A0(1908743763, d7wVar10.a);
                if (d7wVar10 == d7wVar8) {
                    z26 = true;
                } else {
                    z26 = false;
                }
                wceVar2.F0(1908748240);
                b4 = 10;
                while (r17.hasNext()) {
                    wceVar2.A0(-1399073870, c8vVar.a);
                    if (c8vVar.a.getSheetState().ordinal() > ksVar.k().ordinal()) {
                        wceVar2.F0(-421416934);
                        objO15 = wceVar2.o0();
                        pk5Var2 = pk5Var;
                        if (objO15 == pk5Var2) {
                            b5 = 16;
                            objO15 = new z9(b5);
                            wceVar2.R0(objO15);
                        } else {
                            b5 = 16;
                        }
                        o7lVarB = yhv.b(r24, (Function1) objO15);
                        wceVar2.w(false);
                    } else {
                        pk5Var2 = pk5Var;
                        b5 = 16;
                        wceVar2.F0(-421315533);
                        wceVar2.w(false);
                        o7lVarB = l7lVar;
                    }
                    wceVar2.F0(-1399059605);
                    while (r18.hasNext()) {
                        wceVar2.A0(1284629420, u5wVar.b);
                        Object obj5 = d7wVar10.a;
                        o7l o7lVarD2 = hzg.H(r24, u5wVar).d(o7lVarB);
                        f8vVar = u5wVar.b;
                        if (f8vVar != null) {
                            obj = ((r90) sjk.c(f8vVar, c8vVar.e)).a;
                        } else {
                            obj = c8vVar.d;
                        }
                        wce wceVar7 = wceVar2;
                        c4eVar3.invoke(obj5, o7lVarD2, obj, wceVar7, Integer.valueOf((i7 << 9) & 7168));
                        wceVar7.w(false);
                        o7lVarB = o7lVarB;
                        b4 = 10;
                        pk5Var2 = pk5Var2;
                        c8vVar = c8vVar;
                        wceVar2 = wceVar7;
                        b5 = 16;
                        it4 = it4;
                    }
                    pk5Var = pk5Var2;
                    wce wceVar8 = wceVar2;
                    wceVar8.w(false);
                    wceVar8.w(false);
                }
                wce wceVar9 = wceVar2;
                wceVar9.w(false);
                wceVar9.w(false);
            }
            wceVar = wceVar2;
            wceVar.w(false);
            wceVar.w(true);
            z4 = z25;
            c4eVar2 = c4eVar3;
            d7wVar3 = d7wVar9;
            o7lVar2 = o7lVar4;
        } else {
            wceVar = wceVar3;
            wceVar.w0();
            o7lVar2 = o7lVar;
            d7wVar3 = d7wVar2;
            c4eVar2 = c4eVar;
            z4 = z2;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: kr
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj6, Object obj7) {
                    ((Integer) obj7).getClass();
                    int iI0 = p45.i0(i | 1);
                    int iI1 = p45.i0(i2);
                    keh.r(ksVar, d7wVar, o7lVar2, d7wVar3, y3eVar, t6wVar, ufxVar, function1, function0, z4, c4eVar2, (rk5) obj6, iI0, iI1, i3);
                    return Unit.a;
                }
            };
        }
    }

    public static m410 r0(List list, i410 i410Var, eh8 eh8Var, ArrayList arrayList) {
        if (i410Var == null) {
            b(1);
            throw null;
        }
        if (eh8Var == null) {
            b(2);
            throw null;
        }
        if (arrayList == null) {
            b(3);
            throw null;
        }
        m410 m410VarS0 = s0(list, i410Var, eh8Var, arrayList, null);
        if (m410VarS0 != null) {
            return m410VarS0;
        }
        k530.h("Substitution failed");
        return null;
    }

    public static final void s(ks ksVar, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-207066717);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(ksVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        byte b2 = 0;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            boolean z = (i2 & 14) == 4;
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = new wq(ksVar, null, (byte) 5);
                wceVar.R0(objO0);
            }
            isg.k(wceVar, ksVar, (Function2) objO0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new jr(ksVar, i, b2);
        }
    }

    public static m410 s0(List list, i410 i410Var, eh8 eh8Var, List list2, boolean[] zArr) {
        if (i410Var == null) {
            b(6);
            throw null;
        }
        if (eh8Var == null) {
            b(7);
            throw null;
        }
        if (list2 == null) {
            b(8);
            throw null;
        }
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            t310 t310Var = (t310) it.next();
            int i2 = i + 1;
            u310 u310VarT0 = u310.t0(i, t310Var.getAnnotations(), eh8Var, t310Var.B(), t310Var.getName(), t310Var.s(), t310Var.p());
            map.put(t310Var.f(), new d410(u310VarT0.H()));
            map2.put(t310Var, u310VarT0);
            list2.add(u310VarT0);
            i = i2;
        }
        s2x s2xVar = new s2x(map, (byte) 1);
        m410 m410VarE = m410.e(i410Var, s2xVar);
        m410 m410VarE2 = m410.e(new a94(i410Var, (byte) 1), s2xVar);
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            t310 t310Var2 = (t310) it2.next();
            u310 u310Var = (u310) map2.get(t310Var2);
            for (vmh vmhVar : t310Var2.getUpperBounds()) {
                do4 do4VarC = vmhVar.c0().C();
                vmh vmhVarH = (((do4VarC instanceof t310) && z7j.N((t310) do4VarC, null, null)) ? m410VarE : m410VarE2).h(vmhVar, sc20.OUT_VARIANCE);
                if (vmhVarH == null) {
                    return null;
                }
                if (vmhVarH != vmhVar && zArr != null) {
                    zArr[0] = true;
                }
                if (u310Var.n) {
                    k530.f("Type parameter descriptor is already initialized: ".concat(u310Var.v0()));
                    return null;
                }
                if (!hzg.D(vmhVarH)) {
                    u310Var.m.add(vmhVarH);
                }
            }
            if (u310Var.n) {
                k530.f("Type parameter descriptor is already initialized: ".concat(u310Var.v0()));
                return null;
            }
            u310Var.n = true;
        }
        return m410VarE;
    }

    public static final boolean t(s6x s6xVar, int i, c3q c3qVar) {
        boolean z;
        synchronized (f) {
            int i2 = s6xVar.d;
            if (i2 == i) {
                s6xVar.c = c3qVar;
                z = true;
                s6xVar.d = i2 + 1;
            } else {
                z = false;
            }
        }
        return z;
    }

    public static void u(ImageView imageView, b6j b6jVar, mv3 mv3Var) {
        imageView.getClass();
        if (b6jVar == null) {
            return;
        }
        if (b6jVar instanceof y5j) {
            File file = ((y5j) b6jVar).a;
            Context context = imageView.getContext();
            context.getClass();
            if (oy2.K(context)) {
                ((w6t) ((w6t) ((w6t) a.c(imageView.getContext()).b(Drawable.class).B(file).q(new cm4(), true)).i(R.drawable.profile_placeholder_icon)).o(true)).y(imageView);
                return;
            }
            return;
        }
        if (b6jVar instanceof a6j) {
            oy2.S(imageView, ((a6j) b6jVar).a, mv3Var);
        } else {
            if (b6jVar instanceof z5j) {
                return;
            }
            k530.a();
        }
    }

    public static final void v(ImageView imageView, String str) {
        imageView.getClass();
        if (str == null || str.length() == 0) {
            return;
        }
        oy2.R(imageView, new String[]{str}, null, null, null, null, null, null, null, null, null, 4094);
    }

    public static b81 w() {
        if (b81.e) {
            return new b81();
        }
        return null;
    }

    public static final ArrayList x(c8v c8vVar, Object obj) {
        List listC = kotlin.collections.a.c(new u5w(c8vVar.a, null, obj));
        Set setKeySet = c8vVar.e.keySet();
        setKeySet.getClass();
        Set set = setKeySet;
        ArrayList arrayList = new ArrayList(jz4.q(10, set));
        Iterator it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(new u5w(c8vVar.a, (f8v) it.next(), obj));
        }
        return CollectionsKt.s0(listC, arrayList);
    }

    public static final AbstractList y(ieh iehVar) {
        iehVar.getClass();
        xvh xvhVar = iehVar.d;
        if (!e4y.b || e4y.a || iehVar.e0()) {
            vei veiVarB = kotlin.collections.a.b();
            veiVarB.addAll(((geh) xvhVar.getValue()).a());
            kuk kukVarW = iehVar.b0().H().w();
            otk otkVar = otk.INHERITED;
            veiVarB.addAll(U(iehVar, kukVarW, otkVar));
            kuk kukVarD0 = iehVar.b0().d0();
            kukVarD0.getClass();
            veiVarB.addAll(U(iehVar, kukVarD0, otkVar));
            return kotlin.collections.a.a(veiVarB);
        }
        mos mosVar = ((geh) xvhVar.getValue()).s;
        dgh dghVar = geh.u[12];
        Object objInvoke = mosVar.invoke();
        objInvoke.getClass();
        Map map = (Map) objInvoke;
        Class clsE = vbh.E(iehVar);
        dd5 dd5Var = r9c.a;
        boolean z = clsE.getAnnotation(Metadata.class) != null;
        int size = map.size();
        HashMap map2 = new HashMap(size >= 3 ? (size / 3) + size + 1 : 3);
        for (Map.Entry entry : map.entrySet()) {
            dos dosVar = (dos) entry.getValue();
            if (!z || !r9c.f(dosVar) || !((eos) dosVar).b.c()) {
                if (!dosVar.p() || Intrinsics.f(r9c.d(dosVar).s().getPackage(), vbh.E(iehVar).getPackage())) {
                    map2.put(entry.getKey(), entry.getValue());
                }
            }
        }
        Collection collectionValues = map2.values();
        collectionValues.getClass();
        Collection collectionA = ((geh) xvhVar.getValue()).a();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionA) {
            if (r9c.e(iehVar, (dos) obj)) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.s0(collectionValues, arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:134:0x02b4  */
    public static final vei z(ieh iehVar) {
        Object next;
        Object next2;
        boolean z;
        Object obj;
        iehVar.getClass();
        vei veiVarB = kotlin.collections.a.b();
        if (e4y.a) {
            kuk kukVarW = iehVar.b0().H().w();
            otk otkVar = otk.DECLARED;
            veiVarB.addAll(U(iehVar, kukVarW, otkVar));
            kuk kukVarD0 = iehVar.b0().d0();
            kukVarD0.getClass();
            veiVarB.addAll(U(iehVar, kukVarD0, otkVar));
        } else {
            boolean zE0 = iehVar.e0();
            Class cls = iehVar.c;
            if (zE0 || iehVar.c0() != null) {
                kuk kukVarW2 = iehVar.b0().H().w();
                otk otkVar2 = otk.DECLARED;
                veiVarB.addAll(U(iehVar, kukVarW2, otkVar2));
                kuk kukVarD1 = iehVar.b0().d0();
                kukVarD1.getClass();
                veiVarB.addAll(U(iehVar, kukVarD1, otkVar2));
            } else {
                for (Object obj2 : S(iehVar)) {
                    f6h f6hVar = (f6h) obj2;
                    f6hVar.getClass();
                    List listU = vzd.u(ckl.e(f6hVar.getName()));
                    if (!(listU instanceof Collection) || !listU.isEmpty()) {
                        Iterator it = listU.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                String strB = ((ckl) it.next()).b();
                                strB.getClass();
                                List listC = iehVar.c();
                                ArrayList<bgh> arrayList = new ArrayList();
                                Iterator it2 = listC.iterator();
                                while (it2.hasNext()) {
                                    peh pehVarO = ((fgh) it2.next()).o();
                                    ceh cehVar = pehVarO instanceof ceh ? (ceh) pehVarO : null;
                                    if (cehVar != null) {
                                        Collection collectionR = cehVar.r();
                                        ArrayList arrayList2 = new ArrayList();
                                        for (Object obj3 : collectionR) {
                                            aeh aehVar = (aeh) obj3;
                                            if ((aehVar instanceof bgh) && (aehVar instanceof ios)) {
                                                dos dosVar = (dos) aehVar;
                                                if (!r9c.f(dosVar)) {
                                                    List listA = dosVar.a();
                                                    if (!(listA instanceof Collection) || !listA.isEmpty()) {
                                                        Iterator it3 = listA.iterator();
                                                        do {
                                                            if (it3.hasNext()) {
                                                            }
                                                        } while (((vfh) it3.next()).b() != ufh.EXTENSION_RECEIVER);
                                                    }
                                                    arrayList2.add(obj3);
                                                    break;
                                                }
                                            }
                                        }
                                        ArrayList arrayList3 = new ArrayList();
                                        for (Object obj4 : arrayList2) {
                                            if (Intrinsics.f(((bgh) obj4).getName(), strB)) {
                                                arrayList3.add(obj4);
                                            }
                                        }
                                        obj = arrayList3;
                                    } else {
                                        obj = null;
                                    }
                                    if (obj == null) {
                                        obj = y9a.b;
                                    }
                                    oz4.w(arrayList, (Iterable) obj);
                                }
                                if (!arrayList.isEmpty()) {
                                    for (bgh bghVar : arrayList) {
                                        z5 z5Var = new z5(f6hVar, iehVar, (byte) 15);
                                        if (!(bghVar instanceof l6h)) {
                                            Iterator it4 = ((Iterable) z5Var.invoke(abh.a(bghVar.getName()))).iterator();
                                            while (true) {
                                                if (!it4.hasNext()) {
                                                    next = null;
                                                    break;
                                                }
                                                next = it4.next();
                                                gos gosVar = (gos) next;
                                                if (mwr.J(gosVar).isEmpty() && cb60.E(gosVar.getReturnType(), bghVar.getReturnType())) {
                                                    break;
                                                }
                                            }
                                            gos gosVar2 = (gos) next;
                                            Iterator it5 = ((Iterable) z5Var.invoke(abh.b(bghVar.getName()))).iterator();
                                            while (true) {
                                                if (!it5.hasNext()) {
                                                    next2 = null;
                                                    break;
                                                }
                                                next2 = it5.next();
                                                gos gosVar3 = (gos) next2;
                                                ArrayList arrayListJ = mwr.J(gosVar3);
                                                if (arrayListJ.size() == 1 && Intrinsics.f(gosVar3.getReturnType(), h2x.e) && e250.F(((vfh) CollectionsKt.x0(arrayListJ)).getType(), bghVar.getReturnType())) {
                                                    break;
                                                }
                                            }
                                            gos gosVar4 = (gos) next2;
                                            if (gosVar2 != null && (!((z = bghVar instanceof ofh)) || (gosVar4 != null && gosVar4.k() == gosVar2.k()))) {
                                                if (z) {
                                                    break;
                                                }
                                                String name = f6hVar.getName();
                                                name.getClass();
                                                if (!kotlin.text.c.t(name, "set", false)) {
                                                    break;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    veiVarB.add(obj2);
                }
                for (Object obj5 : U(iehVar, iehVar.b0().H().w(), otk.DECLARED)) {
                    if (((t49) obj5) instanceof dgh) {
                        veiVarB.add(obj5);
                    }
                }
                Method[] declaredMethods = cls.getDeclaredMethods();
                declaredMethods.getClass();
                for (Method method : declaredMethods) {
                    if (Modifier.isStatic(method.getModifiers()) && !method.isSynthetic()) {
                        veiVarB.add(new f6h(iehVar, method, hw3.NO_RECEIVER, beh.k));
                    }
                }
                Field[] declaredFields = cls.getDeclaredFields();
                declaredFields.getClass();
                for (Field field : declaredFields) {
                    if (!field.isEnumConstant() && Modifier.isStatic(field.getModifiers()) && !field.isSynthetic()) {
                        if (Modifier.isFinal(field.getModifiers())) {
                            veiVarB.add(new l6h(iehVar, field, hw3.NO_RECEIVER, beh.k));
                        } else {
                            veiVarB.add(new c6h(iehVar, field, hw3.NO_RECEIVER, beh.k));
                        }
                    }
                }
                if (cls.isEnum()) {
                    veiVarB.add(new r5h(iehVar));
                }
            }
        }
        return kotlin.collections.a.a(veiVarB);
    }

    public z5 A(zmh zmhVar, List list, f310 f310Var, boolean z) {
        boolean z2;
        boolean z3;
        ArrayList arrayList;
        uen uenVar;
        boolean z4;
        agl aglVar;
        c7h c7hVar;
        c7h c7hVar2;
        zmh zmhVar2;
        uen uenVarZ;
        agl aglVarY;
        i5h i5hVar;
        zmhVar.getClass();
        list.getClass();
        ArrayList arrayListT0 = t0(zmhVar);
        ArrayList arrayList2 = new ArrayList(jz4.q(10, list));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList2.add(t0((zmh) it.next()));
        }
        byte b2 = 0;
        boolean z5 = true;
        if (!f0() || ((list instanceof Collection) && list.isEmpty())) {
            z2 = false;
            break;
        }
        Iterator it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                z2 = false;
                break;
            }
            if (!g0(zmhVar, (zmh) it2.next())) {
                z2 = true;
                break;
            }
        }
        int size = arrayListT0.size();
        c7h[] c7hVarArr = new c7h[size];
        int i = 0;
        while (i < size) {
            xvh xvhVarA = myh.a(f2i.NONE, new y5(this, arrayListT0, i, b2));
            if (i <= 0 || !z2) {
                c7h c7hVarG = G((a6) arrayListT0.get(i), (i5h) xvhVarA.getValue());
                uen uenVar2 = c7hVarG.a;
                boolean z6 = c7hVarG.d;
                ArrayList<c7h> arrayList3 = new ArrayList();
                Iterator it3 = arrayList2.iterator();
                while (it3.hasNext()) {
                    a6 a6Var = (a6) CollectionsKt.W(i, (List) it3.next());
                    if (a6Var == null || (zmhVar2 = a6Var.a) == null) {
                        arrayListT0 = arrayListT0;
                        c7hVar2 = null;
                    } else {
                        uen uenVarZ2 = Z(zmhVar2);
                        if (uenVarZ2 == null) {
                            zmh zmhVarW = W(zmhVar2);
                            uenVarZ = zmhVarW != null ? Z(zmhVarW) : null;
                        } else {
                            uenVarZ = uenVarZ2;
                        }
                        agl aglVarY2 = Y(zmhVar2);
                        agl aglVarY3 = Y(zmhVar2);
                        if (aglVarY3 == null) {
                            zmh zmhVarW2 = W(zmhVar2);
                            aglVarY = zmhVarW2 != null ? Y(zmhVarW2) : null;
                        } else {
                            aglVarY = aglVarY3;
                        }
                        c7hVar2 = new c7h(uenVarZ, aglVarY, c0().x(zmhVar2) || j0(zmhVar2), uenVarZ != uenVarZ2, aglVarY != aglVarY2);
                    }
                    if (c7hVar2 != null) {
                        arrayList3.add(c7hVar2);
                    }
                    z2 = z2;
                    arrayListT0 = arrayListT0;
                }
                z3 = z2;
                arrayList = arrayListT0;
                boolean z7 = i == 0 && f0();
                boolean z8 = i == 0 && R();
                ArrayList arrayList4 = new ArrayList();
                for (c7h c7hVar3 : arrayList3) {
                    uen uenVar3 = c7hVar3.d ? null : c7hVar3.a;
                    if (uenVar3 != null) {
                        arrayList4.add(uenVar3);
                    }
                }
                Set setQ0 = CollectionsKt.Q0(arrayList4);
                uen uenVar4 = z6 ? null : uenVar2;
                agl aglVar2 = c7hVarG.b;
                uen uenVar5 = uen.FORCE_FLEXIBILITY;
                if (uenVar4 != uenVar5) {
                    uenVar5 = (uen) a3j.H(setQ0, uen.NOT_NULL, uen.NULLABLE, uenVar4, z7);
                }
                if (uenVar5 == null) {
                    ArrayList arrayList5 = new ArrayList();
                    Iterator it4 = arrayList3.iterator();
                    while (it4.hasNext()) {
                        uen uenVar6 = ((c7h) it4.next()).a;
                        if (uenVar6 != null) {
                            arrayList5.add(uenVar6);
                        }
                    }
                    Set setQ1 = CollectionsKt.Q0(arrayList5);
                    uenVar = uen.FORCE_FLEXIBILITY;
                    if (uenVar2 != uenVar) {
                        uenVar = (uen) a3j.H(setQ1, uen.NOT_NULL, uen.NULLABLE, uenVar2, z7);
                    }
                } else {
                    uenVar = uenVar5;
                }
                if (uenVar == null || z || (z8 && uenVar == uen.NULLABLE)) {
                    uenVar = null;
                }
                boolean z9 = uenVar != null && uenVar5 == null;
                if (uenVar != uen.NOT_NULL) {
                    z4 = false;
                } else {
                    if (z6 != z9 || !c7hVarG.c) {
                        if (!arrayList3.isEmpty()) {
                            Iterator it5 = arrayList3.iterator();
                            while (true) {
                                if (it5.hasNext()) {
                                    c7h c7hVar4 = (c7h) it5.next();
                                    if (c7hVar4.d != z9 || !c7hVar4.c) {
                                    }
                                }
                            }
                        }
                        z4 = false;
                    }
                    z4 = true;
                }
                ArrayList arrayList6 = new ArrayList();
                for (c7h c7hVar5 : arrayList3) {
                    agl aglVar3 = c7hVar5.e ? null : c7hVar5.b;
                    if (aglVar3 != null) {
                        arrayList6.add(aglVar3);
                    }
                }
                agl aglVar4 = (agl) a3j.H(CollectionsKt.Q0(arrayList6), agl.MUTABLE, agl.READ_ONLY, c7hVarG.e ? null : aglVar2, z7);
                if (aglVar4 == null) {
                    ArrayList arrayList7 = new ArrayList();
                    Iterator it6 = arrayList3.iterator();
                    while (it6.hasNext()) {
                        agl aglVar5 = ((c7h) it6.next()).b;
                        if (aglVar5 != null) {
                            arrayList7.add(aglVar5);
                        }
                    }
                    aglVar = (agl) a3j.H(CollectionsKt.Q0(arrayList7), agl.MUTABLE, agl.READ_ONLY, aglVar2, z7);
                } else {
                    aglVar = aglVar4;
                }
                c7hVar = new c7h(uenVar, aglVar, z4, z9, aglVar != null && aglVar4 == null);
            } else {
                c7hVar = (i0() && (i5hVar = (i5h) xvhVarA.getValue()) != null && i5hVar.e == z5) ? G((a6) arrayListT0.get(i), (i5h) xvhVarA.getValue()) : c7h.f;
                z3 = z2;
                arrayList = arrayListT0;
            }
            c7hVarArr[i] = c7hVar;
            i++;
            z2 = z3;
            arrayListT0 = arrayList;
            b2 = 0;
            z5 = true;
        }
        return new z5(f310Var, c7hVarArr, (byte) 0);
    }

    /* JADX WARN: Code duplicated, block: B:159:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:86:0x0140  */
    public c7h G(a6 a6Var, i5h i5hVar) {
        Iterable iterableQ0;
        l730 l730VarM;
        boolean z;
        l730 l730VarJ;
        z210 z210VarU0;
        zmh zmhVar = a6Var.a;
        zmh zmhVar2 = a6Var.a;
        v310 v310Var = a6Var.c;
        if (zmhVar == null) {
            if ((v310Var != null ? c0().q(v310Var) : null) == v410.IN) {
                return c7h.f;
            }
        }
        boolean z2 = v310Var == null;
        if (zmhVar == null || (iterableQ0 = L(zmhVar)) == null) {
            iterableQ0 = y9a.b;
        }
        n410 n410VarC0 = c0();
        v310 v310VarB = (zmhVar == null || (z210VarU0 = n410VarC0.u0(zmhVar)) == null) ? null : n410VarC0.B(z210VarU0);
        boolean z3 = P() == rg1.TYPE_PARAMETER_BOUNDS;
        if (z2) {
            if (z3 || !V() || zmhVar == null || !e0(zmhVar)) {
                iterableQ0 = CollectionsKt.q0(O(), iterableQ0);
            } else {
                Iterable iterableO = O();
                ArrayList arrayList = new ArrayList();
                for (Object obj : iterableO) {
                    if (!K().i(obj)) {
                        arrayList.add(obj);
                    }
                }
                iterableQ0 = CollectionsKt.s0(arrayList, iterableQ0);
            }
        }
        a1 a1VarK = K();
        a1VarK.getClass();
        iterableQ0.getClass();
        z0 z0Var = new z0(1, a1VarK, a1.class, "extractMutability", "extractMutability(Ljava/lang/Object;)Lkotlin/reflect/jvm/internal/impl/load/java/typeEnhancement/WithMigrationStatus;", 0, (byte) 0);
        Iterator it = iterableQ0.iterator();
        l730 l730Var = null;
        while (it.hasNext()) {
            l730 l730Var2 = (l730) z0Var.invoke(it.next());
            if (l730Var != null) {
                if (l730Var2 != null && !l730Var2.equals(l730Var) && (!l730Var2.b() || l730Var.b())) {
                    if (l730Var2.b() || !l730Var.b()) {
                        l730Var = null;
                        break;
                    }
                }
            }
            l730Var = l730Var2;
        }
        a1 a1VarK2 = K();
        a1VarK2.getClass();
        l730 l730Var3 = null;
        for (Object obj2 : iterableQ0) {
            obj2.getClass();
            l730 l730VarJ2 = a1VarK2.j(obj2, I(obj2, zmhVar2));
            if (l730VarJ2 == null) {
                Object objL = a1VarK2.l(obj2);
                if (objL != null) {
                    z5t z5tVarK = a1VarK2.k(obj2);
                    if (z5tVarK == null) {
                        z5tVarK = ((zah) a1VarK2.a.d).a;
                    }
                    if (z5tVarK.isIgnore() || (l730VarJ = a1VarK2.j(objL, I(objL, zmhVar2))) == null) {
                        l730VarJ2 = null;
                    } else {
                        l730VarJ2 = l730.a(l730VarJ, null, z5tVarK.isWarning(), 1);
                    }
                } else {
                    l730VarJ2 = null;
                }
            }
            if (l730Var3 != null) {
                boolean z4 = l730Var3.b;
                if (l730VarJ2 != null && !l730VarJ2.equals(l730Var3) && (!(z = l730VarJ2.b) || z4)) {
                    if (z || !z4) {
                        l730Var3 = null;
                        break;
                    }
                }
            }
            l730Var3 = l730VarJ2;
        }
        if (l730Var3 != null) {
            Object obj3 = l730Var3.a;
            return new c7h((uen) obj3, l730Var != null ? (agl) l730Var.a : null, obj3 == uen.NOT_NULL && v310VarB != null, l730Var3.b, l730Var != null && l730Var.b);
        }
        l730 l730VarM2 = v310VarB != null ? M(v310VarB) : null;
        l730 l730VarT = T(i5hVar, l730VarM2);
        boolean z5 = (l730VarM2 != null ? (uen) l730VarM2.a : null) == uen.NOT_NULL || !(v310VarB == null || i5hVar == null || !i5hVar.c);
        if (v310Var == null || (l730VarM = M(v310Var)) == null) {
            l730VarM = null;
        } else if (l730VarM.a == uen.NULLABLE) {
            l730VarM = l730.a(l730VarM, uen.FORCE_FLEXIBILITY, false, 2);
        }
        if (l730VarM != null) {
            Object obj4 = l730VarM.a;
            if (l730VarT == null) {
                l730VarT = l730VarM;
            } else {
                Object obj5 = l730VarT.a;
                boolean z6 = l730VarT.b;
                boolean z7 = l730VarM.b;
                if (!z7 || z6) {
                    if (z7 || !z6) {
                        uen uenVar = (uen) obj4;
                        Enum r2 = (Enum) obj5;
                        if (uenVar.compareTo(r2) >= 0 && uenVar.compareTo(r2) > 0) {
                            l730VarT = l730VarM;
                        }
                    } else {
                        l730VarT = l730VarM;
                    }
                }
            }
        }
        return new c7h(l730VarT != null ? (uen) l730VarT.a : null, l730Var != null ? (agl) l730Var.a : null, z5, l730VarT != null && l730VarT.b, l730Var != null && l730Var.b);
    }

    public boolean I(Object obj, zmh zmhVar) {
        return false;
    }

    public a1 K() {
        return yms.d;
    }

    public Iterable L(zmh zmhVar) {
        zmhVar.getClass();
        return ((p3) zmhVar).getAnnotations();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public l730 M(v310 v310Var) {
        List list;
        uen uenVar;
        n410 n410VarC0 = c0();
        if (!h0(v310Var)) {
            return null;
        }
        List listI = n410VarC0.i(v310Var);
        List list2 = listI;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return null;
        }
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            if (!n410VarC0.V((zmh) it.next())) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list2) {
                    if (Z((zmh) obj) != null) {
                        arrayList.add(obj);
                    }
                }
                xvh xvhVarA = myh.a(f2i.NONE, new x5(listI, this, 0 == true ? 1 : 0));
                if (!arrayList.isEmpty()) {
                    if (!arrayList.isEmpty()) {
                        Iterator it2 = arrayList.iterator();
                        if (it2.hasNext()) {
                            ((zmh) it2.next()).getClass();
                            list = listI;
                        }
                    }
                    return new l730(uen.FORCE_FLEXIBILITY, false);
                }
                if (((List) xvhVarA.getValue()).isEmpty()) {
                    return null;
                }
                List list3 = (List) xvhVarA.getValue();
                if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                    Iterator it3 = list3.iterator();
                    if (it3.hasNext()) {
                        ((zmh) it3.next()).getClass();
                        list = (List) xvhVarA.getValue();
                    }
                }
                return new l730(uen.FORCE_FLEXIBILITY, true);
                List list4 = list;
                if (!(list4 instanceof Collection) || !list4.isEmpty()) {
                    Iterator it4 = list4.iterator();
                    while (true) {
                        if (!it4.hasNext()) {
                            uenVar = uen.NULLABLE;
                            break;
                        }
                        if (!n410VarC0.T((zmh) it4.next())) {
                            uenVar = uen.NOT_NULL;
                            break;
                        }
                    }
                } else {
                    uenVar = uen.NULLABLE;
                    break;
                }
                return new l730(uenVar, list != listI);
            }
        }
        return null;
    }

    public Iterable O() {
        return y9a.b;
    }

    public abstract rg1 P();

    public d7h Q() {
        return null;
    }

    public abstract boolean R();

    public l730 T(i5h i5hVar, l730 l730Var) {
        l730 l730Var2 = null;
        l730 l730Var3 = i5hVar != null ? i5hVar.a : null;
        if (l730Var3 != null) {
            l730 l730Var4 = i5hVar.d ? l730Var3 : null;
            if (l730Var4 != null) {
                return l730Var4;
            }
        }
        if (l730Var != null) {
            if (l730Var.a != uen.NOT_NULL) {
                l730Var = null;
            }
            l730Var2 = l730Var;
        }
        return l730Var2 == null ? l730Var3 : l730Var2;
    }

    public boolean V() {
        return true;
    }

    public zmh W(zmh zmhVar) {
        zmhVar.getClass();
        return null;
    }

    public abstract fvd X(cut cutVar);

    public agl Y(zmh zmhVar) {
        n410 n410VarC0 = c0();
        String str = v6h.a;
        if (v6h.k.containsKey(X(n410VarC0.d0(zmhVar)))) {
            return agl.READ_ONLY;
        }
        if (v6h.j.containsKey(X(n410VarC0.E(zmhVar)))) {
            return agl.MUTABLE;
        }
        return null;
    }

    public uen Z(zmh zmhVar) {
        n410 n410VarC0 = c0();
        if (n410VarC0.C0(n410VarC0.d0(zmhVar))) {
            return uen.NULLABLE;
        }
        if (n410VarC0.C0(n410VarC0.E(zmhVar))) {
            return null;
        }
        return uen.NOT_NULL;
    }

    public boolean b0() {
        return false;
    }

    public n410 c0() {
        return gjk.o;
    }

    public boolean e0(zmh zmhVar) {
        zmhVar.getClass();
        vmh vmhVar = (vmh) zmhVar;
        if (vmhVar != null) {
            return zkh.z(vmhVar) || zkh.G(vmhVar);
        }
        zkh.a(90);
        throw null;
    }

    public abstract boolean f0();

    public boolean g0(zmh zmhVar, zmh zmhVar2) {
        zmhVar.getClass();
        zmhVar2.getClass();
        return e250.F((fgh) zmhVar, (fgh) zmhVar2);
    }

    public boolean h0(v310 v310Var) {
        v310Var.getClass();
        return v310Var instanceof fyh;
    }

    public boolean i0() {
        return true;
    }

    public boolean j0(zmh zmhVar) {
        zmhVar.getClass();
        return false;
    }

    public ArrayList t0(zmh zmhVar) {
        n410 n410VarC0 = c0();
        a6 a6Var = new a6(zmhVar, a1.b(K(), Q(), L(zmhVar)), null);
        z5 z5Var = new z5(this, n410VarC0, (byte) 1);
        ArrayList arrayList = new ArrayList(1);
        H(a6Var, arrayList, z5Var);
        return arrayList;
    }
}
