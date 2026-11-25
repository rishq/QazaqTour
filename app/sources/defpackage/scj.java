package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewParent;
import androidx.compose.foundation.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.user.stats.v2.UserStatsV2Fragment;
import com.mapbox.bindgen.Value;
import com.mapbox.geojson.Feature;
import com.mapbox.geojson.Point;
import io.ktor.http.LinkHeader;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class scj implements h4e {
    public static xgj b = null;
    public static final /* synthetic */ int c = 0;
    public static final float d = 184.0f;

    public static final float A(ks ksVar) {
        ksVar.getClass();
        int iG = ksVar.g.g();
        float f = iG;
        float f2 = 0.1f * f;
        if (ksVar.j() < iG || f2 <= 0.0f) {
            return 1.0f;
        }
        return ixr.c((f - ksVar.l()) / f2, 0.0f, 1.0f);
    }

    public static boolean B(String str) {
        if (str != null && !str.isEmpty()) {
            int length = str.length();
            for (int i = 0; i < length; i++) {
                if (!Character.isWhitespace(str.charAt(i))) {
                    return true;
                }
            }
        }
        return false;
    }

    public static String[] C(Context context, String str, Bundle bundle) {
        if (!bundle.containsKey(str)) {
            return new String[0];
        }
        int i = bundle.getInt(str, -1);
        if (i == -1) {
            chj.c0("QuirkSettingsLoader", "Resource ID not found for key: ".concat(str));
            return new String[0];
        }
        try {
            return context.getResources().getStringArray(i);
        } catch (Resources.NotFoundException e) {
            chj.d0("QuirkSettingsLoader", "Quirk class names resource not found: " + i, e);
            return new String[0];
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [y9a] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.util.List] */
    public static final xtw D(sqy sqyVar, cr4 cr4Var, cxr cxrVar) {
        ?? arrayList;
        sqyVar.getClass();
        cr4Var.getClass();
        cxrVar.getClass();
        ArrayList arrayListE = E(sqyVar);
        List list = sqyVar.d;
        if (list != null) {
            List list2 = list;
            arrayList = new ArrayList(jz4.q(10, list2));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(F((wqy) it.next()));
            }
        } else {
            arrayList = y9a.b;
        }
        ?? r8 = arrayList;
        String strY = y(16, cxrVar);
        String strY2 = y(8, cxrVar);
        long j = sqyVar.a;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        long nanos = timeUnit.toNanos(j);
        Long l = sqyVar.c;
        return new xtw(strY, strY2, "0000000000000000", "emb-thread-blockage", Long.valueOf(nanos), Long.valueOf(timeUnit.toNanos(l != null ? l.longValue() : cr4Var.d())), utw.UNSET, r8, arrayListE, null);
    }

    public static final ArrayList E(sqy sqyVar) {
        sqyVar.getClass();
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ka2("emb.type", "perf.thread_blockage"));
        Integer num = sqyVar.e;
        if (num != null) {
            arrayList.add(new ka2("interval_code", String.valueOf(num.intValue())));
        }
        Long l = sqyVar.b;
        if (l != null) {
            arrayList.add(new ka2("last_known_time_unix_nano", String.valueOf(TimeUnit.MILLISECONDS.toNanos(l.longValue()))));
        }
        return arrayList;
    }

    public static final juw F(wqy wqyVar) {
        wqyVar.getClass();
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ka2("emb.type", "perf.thread_blockage_sample"));
        long jLongValue = wqyVar.c.longValue();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        arrayList.add(new ka2("sample_overhead", String.valueOf(timeUnit.toNanos(jLongValue))));
        arrayList.add(new ka2("sample_code", String.valueOf(wqyVar.d.intValue())));
        rry rryVar = wqyVar.b;
        if (rryVar != null) {
            arrayList.add(new ka2("jvm.thread.state", String.valueOf(rryVar.b)));
            arrayList.add(new ka2("thread_priority", String.valueOf(rryVar.d)));
            arrayList.add(new ka2("frame_count", String.valueOf(rryVar.f)));
            arrayList.add(new ka2("exception.stacktrace", CollectionsKt.b0(rryVar.e, "\n", null, null, null, 62)));
        }
        return new juw("perf.thread_blockage_sample", Long.valueOf(timeUnit.toNanos(wqyVar.a)), arrayList);
    }

    public static UserStatsV2Fragment G(long j, mb20 mb20Var, String str) {
        UserStatsV2Fragment userStatsV2Fragment = new UserStatsV2Fragment();
        Bundle bundle = new Bundle();
        bundle.putLong("USER_REMOTE_ID", j);
        bundle.putString("USER_UUID", mb20Var != null ? mb20Var.toString() : null);
        bundle.putString("DEEP_LINK_ACHIEVEMENT", str);
        userStatsV2Fragment.setArguments(bundle);
        return userStatsV2Fragment;
    }

    public static final ArrayList H(kex kexVar) {
        ArrayList arrayList = kexVar.e;
        ArrayList<t3b> arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (!((t3b) obj).b()) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(jz4.q(10, arrayList2));
        for (t3b t3bVar : arrayList2) {
            arrayList3.add(u.k(t3bVar.a, " — expected ", t3bVar.b, " at ", t3bVar.d));
        }
        return arrayList3;
    }

    public static boolean I(ViewParent viewParent, View view, float f, float f2, boolean z) {
        try {
            return viewParent.onNestedFling(view, f, f2, z);
        } catch (AbstractMethodError e) {
            Log.e("ViewParentCompat", "ViewParent " + viewParent + " does not implement interface method onNestedFling", e);
            return false;
        }
    }

    public static boolean J(ViewParent viewParent, View view, float f, float f2) {
        try {
            return viewParent.onNestedPreFling(view, f, f2);
        } catch (AbstractMethodError e) {
            Log.e("ViewParentCompat", "ViewParent " + viewParent + " does not implement interface method onNestedPreFling", e);
            return false;
        }
    }

    public static void K(ViewParent viewParent, View view, int i, int i2, int[] iArr, int i3) {
        if (viewParent instanceof zvm) {
            ((zvm) viewParent).d(view, i, i2, iArr, i3);
            return;
        }
        if (i3 == 0) {
            try {
                viewParent.onNestedPreScroll(view, i, i2, iArr);
            } catch (AbstractMethodError e) {
                Log.e("ViewParentCompat", "ViewParent " + viewParent + " does not implement interface method onNestedPreScroll", e);
            }
        }
    }

    public static void L(ViewParent viewParent, View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        if (viewParent instanceof awm) {
            ((awm) viewParent).g(view, i, i2, i3, i4, i5, iArr);
            return;
        }
        iArr[0] = iArr[0] + i3;
        iArr[1] = iArr[1] + i4;
        if (viewParent instanceof zvm) {
            ((zvm) viewParent).h(view, i, i2, i3, i4, i5);
            return;
        }
        if (i5 == 0) {
            try {
                viewParent.onNestedScroll(view, i, i2, i3, i4);
            } catch (AbstractMethodError e) {
                Log.e("ViewParentCompat", "ViewParent " + viewParent + " does not implement interface method onNestedScroll", e);
            }
        }
    }

    public static void M(ViewParent viewParent, View view, View view2, int i, int i2) {
        if (viewParent instanceof zvm) {
            ((zvm) viewParent).b(view, view2, i, i2);
            return;
        }
        if (i2 == 0) {
            try {
                viewParent.onNestedScrollAccepted(view, view2, i);
            } catch (AbstractMethodError e) {
                Log.e("ViewParentCompat", "ViewParent " + viewParent + " does not implement interface method onNestedScrollAccepted", e);
            }
        }
    }

    public static boolean N(ViewParent viewParent, View view, View view2, int i, int i2) {
        if (viewParent instanceof zvm) {
            return ((zvm) viewParent).i(view, view2, i, i2);
        }
        if (i2 != 0) {
            return false;
        }
        try {
            return viewParent.onStartNestedScroll(view, view2, i);
        } catch (AbstractMethodError e) {
            Log.e("ViewParentCompat", "ViewParent " + viewParent + " does not implement interface method onStartNestedScroll", e);
            return false;
        }
    }

    public static void O(ViewParent viewParent, View view, int i) {
        if (viewParent instanceof zvm) {
            ((zvm) viewParent).c(view, i);
            return;
        }
        if (i == 0) {
            try {
                viewParent.onStopNestedScroll(view);
            } catch (AbstractMethodError e) {
                Log.e("ViewParentCompat", "ViewParent " + viewParent + " does not implement interface method onStopNestedScroll", e);
            }
        }
    }

    public static r5y P(ofu ofuVar, String str) {
        Map mapB;
        ptv ptvVar;
        ofuVar.getClass();
        ufu ufuVarI1 = ofuVar.i1("PRAGMA table_info(`" + str + "`)");
        try {
            long j = 0;
            if (ufuVarI1.g1()) {
                int iE = rzi.E(ufuVarI1, "name");
                int iE2 = rzi.E(ufuVarI1, LinkHeader.Parameters.Type);
                int iE3 = rzi.E(ufuVarI1, "notnull");
                int iE4 = rzi.E(ufuVarI1, "pk");
                int iE5 = rzi.E(ufuVarI1, "dflt_value");
                bqj bqjVar = new bqj();
                do {
                    String strQ0 = ufuVarI1.Q0(iE);
                    bqjVar.put(strQ0, new o5y((int) ufuVarI1.getLong(iE4), 2, strQ0, ufuVarI1.Q0(iE2), ufuVarI1.isNull(iE5) ? null : ufuVarI1.Q0(iE5), ufuVarI1.getLong(iE3) != 0));
                } while (ufuVarI1.g1());
                mapB = bqjVar.b();
                sm30.p(ufuVarI1, null);
            } else {
                mapB = aaa.b;
                mapB.getClass();
                sm30.p(ufuVarI1, null);
            }
            ufu ufuVarI2 = ofuVar.i1("PRAGMA foreign_key_list(`" + str + "`)");
            try {
                int iE6 = rzi.E(ufuVarI2, "id");
                int iE7 = rzi.E(ufuVarI2, RtspHeaders.Values.SEQ);
                int iE8 = rzi.E(ufuVarI2, "table");
                int iE9 = rzi.E(ufuVarI2, "on_delete");
                int iE10 = rzi.E(ufuVarI2, "on_update");
                List listP = wgj.P(ufuVarI2);
                ufuVarI2.reset();
                ptv ptvVar2 = new ptv();
                while (ufuVarI2.g1()) {
                    if (ufuVarI2.getLong(iE7) == j) {
                        int i = (int) ufuVarI2.getLong(iE6);
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        int i2 = iE6;
                        ArrayList<fud> arrayList3 = new ArrayList();
                        for (Object obj : listP) {
                            int i3 = iE7;
                            List list = listP;
                            if (((fud) obj).b == i) {
                                arrayList3.add(obj);
                            }
                            iE7 = i3;
                            listP = list;
                        }
                        int i4 = iE7;
                        List list2 = listP;
                        for (fud fudVar : arrayList3) {
                            arrayList.add(fudVar.d);
                            arrayList2.add(fudVar.e);
                        }
                        ptvVar2.add(new p5y(ufuVarI2.Q0(iE8), ufuVarI2.Q0(iE9), ufuVarI2.Q0(iE10), arrayList, arrayList2));
                        iE6 = i2;
                        iE7 = i4;
                        listP = list2;
                        j = 0;
                    }
                }
                ptv ptvVarA = luv.a(ptvVar2);
                sm30.p(ufuVarI2, null);
                ufu ufuVarI3 = ofuVar.i1("PRAGMA index_list(`" + str + "`)");
                try {
                    int iE11 = rzi.E(ufuVarI3, "name");
                    int iE12 = rzi.E(ufuVarI3, "origin");
                    int iE13 = rzi.E(ufuVarI3, "unique");
                    if (iE11 == -1 || iE12 == -1 || iE13 == -1) {
                        sm30.p(ufuVarI3, null);
                        ptvVar = null;
                    } else {
                        ptv ptvVar3 = new ptv();
                        while (ufuVarI3.g1()) {
                            if ("c".equals(ufuVarI3.Q0(iE12))) {
                                q5y q5yVarQ = wgj.Q(ofuVar, ufuVarI3.Q0(iE11), ufuVarI3.getLong(iE13) == 1);
                                if (q5yVarQ == null) {
                                    sm30.p(ufuVarI3, null);
                                    ptvVar = null;
                                } else {
                                    ptvVar3.add(q5yVarQ);
                                }
                            }
                        }
                        ptv ptvVarA2 = luv.a(ptvVar3);
                        sm30.p(ufuVarI3, null);
                        ptvVar = ptvVarA2;
                    }
                    return new r5y(str, mapB, ptvVarA, ptvVar);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        sm30.p(ufuVarI3, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    sm30.p(ufuVarI2, th3);
                    throw th4;
                }
            }
        } catch (Throwable th5) {
            try {
                throw th5;
            } catch (Throwable th6) {
                sm30.p(ufuVarI1, th5);
                throw th6;
            }
        }
    }

    public static HashSet Q(String[] strArr) {
        Class<?> cls;
        HashSet hashSet = new HashSet();
        for (String str : strArr) {
            try {
                cls = Class.forName(str);
                if (!tur.class.isAssignableFrom(cls)) {
                    chj.c0("QuirkSettingsLoader", str + " does not implement the Quirk interface.");
                    cls = null;
                }
            } catch (ClassNotFoundException e) {
                chj.d0("QuirkSettingsLoader", "Class not found: " + str, e);
            }
            if (cls != null) {
                hashSet.add(cls);
            }
        }
        return hashSet;
    }

    public static final b1u R(e1u e1uVar) {
        e1uVar.getClass();
        double d2 = e1uVar.b;
        double d3 = e1uVar.c;
        Double d4 = e1uVar.d;
        vie vieVar = new vie(d2, d3, d4 != null ? new n3l(d4.doubleValue()) : null);
        int i = g1u.a[e1uVar.a.ordinal()];
        if (i == 1) {
            return new w0u(vieVar);
        }
        if (i == 2) {
            return new x0u(vieVar);
        }
        if (i == 3) {
            return new a1u(vieVar);
        }
        if (i == 4) {
            return new y0u(vieVar);
        }
        if (i == 5) {
            return new z0u(vieVar);
        }
        k530.a();
        return null;
    }

    public static final LinkedHashMap S(List list) {
        list.getClass();
        List<ka2> list2 = list;
        int iA = rjk.a(jz4.q(10, list2));
        if (iA < 16) {
            iA = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
        for (ka2 ka2Var : list2) {
            String str = ka2Var.a;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            String str3 = ka2Var.b;
            if (str3 != null) {
                str2 = str3;
            }
            linkedHashMap.put(str, str2);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (!StringsKt.T((String) entry.getKey())) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap2;
    }

    public static final sfe T(qlo qloVar) {
        qloVar.getClass();
        int i = slo.a[qloVar.ordinal()];
        if (i == 2) {
            return vee.b;
        }
        if (i == 3) {
            return zfe.b;
        }
        if (i == 4) {
            return kfe.b;
        }
        if (i == 5) {
            return qfe.b;
        }
        if (i != 6) {
            return null;
        }
        return yee.b;
    }

    public static final gf00 U(kb00 kb00Var) {
        ff00 ff00Var;
        ff00 ff00Var2;
        kb00Var.getClass();
        if (kb00Var instanceof jb00) {
            jb00 jb00Var = (jb00) kb00Var;
            long j = jb00Var.d;
            vie vieVar = jb00Var.c;
            boolean z = kb00Var.a;
            gh00 gh00Var = jb00Var.g;
            if (jb00Var.f) {
                ff00Var2 = ff00.Closed;
            } else if (gh00Var.b) {
                ff00Var2 = ff00.Saved;
            } else {
                ff00Var2 = gh00Var.a ? ff00.Completed : ff00.Default;
            }
            return new ef00(j, vieVar, jb00Var.j, z, ff00Var2, jb00Var.i, gh00Var.a, jb00Var.h);
        }
        if (!(kb00Var instanceof ib00)) {
            k530.a();
            return null;
        }
        ib00 ib00Var = (ib00) kb00Var;
        long j2 = ib00Var.c;
        vie vieVar2 = ib00Var.d;
        List list = ib00Var.e;
        y9a y9aVar = y9a.b;
        boolean z2 = kb00Var.a;
        int i = lb00.a[ib00Var.g.ordinal()];
        if (i == 1) {
            ff00Var = ff00.Closed;
        } else if (i == 2) {
            ff00Var = ff00.Completed;
        } else if (i == 3) {
            ff00Var = ff00.Saved;
        } else {
            if (i != 4) {
                k530.a();
                return null;
            }
            ff00Var = ff00.Default;
        }
        return new df00(j2, vieVar2, ib00Var.i, z2, ff00Var, ib00Var.h, y9aVar, list);
    }

    public static double V(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[4];
        byteBuffer.get(bArr);
        return ((double) (((((bArr[0] << 24) & (-16777216)) | ((bArr[1] << 16) & 16711680)) | (65280 & (bArr[2] << 8))) | (bArr[3] & 255))) / 1.073741824E9d;
    }

    public static double W(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[4];
        byteBuffer.get(bArr);
        return ((double) (((((bArr[0] << 24) & (-16777216)) | ((bArr[1] << 16) & 16711680)) | (65280 & (bArr[2] << 8))) | (bArr[3] & 255))) / 65536.0d;
    }

    public static long X(ByteBuffer byteBuffer) {
        long j = byteBuffer.getInt();
        return j < 0 ? j + 4294967296L : j;
    }

    public static long Y(ByteBuffer byteBuffer) {
        long jX = X(byteBuffer) << 32;
        if (jX >= 0) {
            return X(byteBuffer) + jX;
        }
        k530.m("I don't know how to deal with UInt64! long is not sufficient and I don't want to use BigInt");
        return 0L;
    }

    /* JADX WARN: Multi-variable type inference failed */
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
    public static final void a(uws uwsVar, boolean z, Function0 function0, Function0 function1, rk5 rk5Var, int i) {
        int i2;
        wce wceVar;
        wce wceVar2;
        boolean z2;
        wce wceVar3;
        int i3;
        ja3 ja3Var;
        ofj ofjVar;
        ja3 ja3Var2 = jy9.l;
        ofj ofjVar2 = ofj.p;
        wce wceVar4 = (wce) rk5Var;
        wceVar4.H0(-1440721304);
        if ((i & 6) == 0) {
            i2 = (wceVar4.h(uwsVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar4.i(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar4.j(function0) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar4.j(function1) ? 2048 : 1024;
        }
        if (wceVar4.t0(i2 & 1, (i2 & 1171) != 1170)) {
            Context context = (Context) wceVar4.n(AndroidCompositionLocals_androidKt.b);
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            ja3 ja3Var3 = jy9.m;
            idu iduVarA = hdu.a(new j42(y29.C, true, new b31((byte) 25)), ja3Var3, wceVar4, 48);
            int i4 = i2;
            int iHashCode = Long.hashCode(wceVar4.T);
            q2q q2qVarP = wceVar4.p();
            o7l o7lVarF = e78.F(wceVar4, o7lVarE);
            jk5.j0.getClass();
            Function0 function2 = ik5.b;
            wceVar4.J0();
            if (wceVar4.S) {
                wceVar4.o(function2);
            } else {
                wceVar4.U0();
            }
            wa1 wa1Var = ik5.g;
            h7z.f(wceVar4, iduVarA, wa1Var);
            wa1 wa1Var2 = ik5.f;
            h7z.f(wceVar4, q2qVarP, wa1Var2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var3 = ik5.j;
            h7z.b(wceVar4, numValueOf, wa1Var3);
            qa0 qa0Var = ik5.k;
            h7z.e(wceVar4, qa0Var);
            wa1 wa1Var4 = ik5.d;
            h7z.f(wceVar4, o7lVarF, wa1Var4);
            uwsVar.getClass();
            cpy cpyVar = uwsVar.c;
            ri1.a.getClass();
            String str = new oeg(ri1.a(context), d6e.j(uwsVar.b, "v3/profile_photos/", "/image"), feg.c, null, null, false, null, true, false, null, null, null, null, null, null, 65400).p;
            str.getClass();
            sw2 sw2Var = new sw2(str);
            String strC = cpyVar.c(wceVar4, 0);
            qw2 qw2Var = qw2.Large;
            qw2 qw2Var2 = qw2.Medium;
            qw2Var2.getClass();
            o7l o7lVarN = phw.n(l7lVar, qw2Var2.m634getImageSizeD9Ej5fM());
            owt owtVar = pwt.a;
            o7l o7lVarI = hzg.i(o7lVarN, owtVar);
            mx8 mx8Var = zfx.a;
            cm60.b(sw2Var, strC, qw2Var, uq50.m(yg8.n(o7lVarI, ry8.d.d(wceVar4), bb20.k), qw2Var2.m633getBorderStrokeD9Ej5fM(), py8.d.d(wceVar4), owtVar), null, false, wceVar4, 384, 48);
            if (1.0f <= 0.0d) {
                emg.a("invalid weight; must be greater than zero");
            }
            uvh uvhVar = new uvh(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true);
            j42 j42Var = new j42(4.0f, true, new b31((byte) 25));
            ia3 ia3Var = jy9.o;
            x05 x05VarA = v05.a(j42Var, ia3Var, wceVar4, 6);
            int iHashCode2 = Long.hashCode(wceVar4.T);
            q2q q2qVarP2 = wceVar4.p();
            o7l o7lVarF2 = e78.F(wceVar4, uvhVar);
            wceVar4.J0();
            if (wceVar4.S) {
                wceVar4.o(function2);
            } else {
                wceVar4.U0();
            }
            h7z.f(wceVar4, x05VarA, wa1Var);
            h7z.f(wceVar4, q2qVarP2, wa1Var2);
            u.A(iHashCode2, wceVar4, wa1Var3, wceVar4, qa0Var);
            h7z.f(wceVar4, o7lVarF2, wa1Var4);
            vlf vlfVar = vlf.u;
            vlfVar.J(cpyVar, null, null, null, viy.Size100, 0, 0, null, null, null, wceVar4, 24576, 1006);
            wce wceVar5 = wceVar4;
            idu iduVarA2 = hdu.a(new j42(8.0f, true, new b31((byte) 25)), ja3Var3, wceVar5, 54);
            int iHashCode3 = Long.hashCode(wceVar5.T);
            q2q q2qVarP3 = wceVar5.p();
            o7l o7lVarF3 = e78.F(wceVar5, l7lVar);
            wceVar5.J0();
            if (wceVar5.S) {
                wceVar5.o(function2);
            } else {
                wceVar5.U0();
            }
            h7z.f(wceVar5, iduVarA2, wa1Var);
            h7z.f(wceVar5, q2qVarP3, wa1Var2);
            u.A(iHashCode3, wceVar5, wa1Var3, wceVar5, qa0Var);
            h7z.f(wceVar5, o7lVarF3, wa1Var4);
            Float f = uwsVar.d;
            if (f == null) {
                wceVar5.F0(-1207413511);
                wceVar5.w(false);
                wceVar2 = wceVar5;
            } else {
                wceVar5.F0(-1207413510);
                a0t.o.L(f.floatValue(), null, wceVar5, 0, 6);
                wce wceVar6 = wceVar5;
                Unit unit = Unit.a;
                wceVar6.w(false);
                wceVar2 = wceVar6;
            }
            wce wceVar7 = wceVar2;
            vlfVar.I(new apy(String.valueOf(mri.Q(context, uwsVar.e))), null, null, o29.d, uiy.Size100, 0, 0, null, null, null, wceVar7, 24576, 0, 998);
            wce wceVar8 = wceVar7;
            wceVar8.w(true);
            wceVar8.w(true);
            if (!z || uwsVar.i) {
                z2 = true;
                wceVar8.F0(-71153322);
                wceVar8.w(false);
                wceVar3 = wceVar8;
            } else {
                wceVar8.F0(-72255589);
                sws swsVar = uwsVar.j;
                if (swsVar == null) {
                    wceVar8.F0(-72242477);
                    wceVar8.w(false);
                    i3 = 0;
                    ja3Var = ja3Var2;
                    ofjVar = ofjVar2;
                } else {
                    wceVar8.F0(-72242476);
                    x8g x8gVar = swsVar.c;
                    String strD0 = uq50.d0(wceVar8, swsVar.d);
                    o7l tf20Var = new tf20(ja3Var2);
                    if (!swsVar.b) {
                        tf20Var = b.c(tf20Var, false, null, null, function0, 15);
                    }
                    i3 = 0;
                    ja3Var = ja3Var2;
                    ofj ofjVar3 = ofjVar2;
                    ofjVar3.o(x8gVar, strD0, a930.k(tf20Var, swsVar.e), null, null, wceVar8, 0, 24);
                    Unit unit2 = Unit.a;
                    wceVar8.w(false);
                    ofjVar = ofjVar3;
                }
                Object objO0 = wceVar8.o0();
                Object obj = qk5.a;
                if (objO0 == obj) {
                    objO0 = androidx.compose.runtime.b.d(Boolean.FALSE, vlf.t);
                    wceVar8.R0(objO0);
                }
                uhl uhlVar = (uhl) objO0;
                tf20 tf20Var2 = new tf20(ja3Var);
                x05 x05VarA2 = v05.a(al6.d, ia3Var, wceVar8, i3);
                int iHashCode4 = Long.hashCode(wceVar8.T);
                q2q q2qVarP4 = wceVar8.p();
                o7l o7lVarF4 = e78.F(wceVar8, tf20Var2);
                wceVar8.J0();
                if (wceVar8.S) {
                    wceVar8.o(function2);
                } else {
                    wceVar8.U0();
                }
                h7z.f(wceVar8, x05VarA2, wa1Var);
                h7z.f(wceVar8, q2qVarP4, wa1Var2);
                u.A(iHashCode4, wceVar8, wa1Var3, wceVar8, qa0Var);
                h7z.f(wceVar8, o7lVarF4, wa1Var4);
                Object objO1 = wceVar8.o0();
                if (objO1 == obj) {
                    objO1 = new vyp(uhlVar, (byte) 23);
                    wceVar8.R0(objO1);
                }
                boolean z3 = i3;
                o7l o7lVarC = b.c(l7lVar, false, null, null, (Function0) objO1, 15);
                mx8 mx8Var2 = mx8.a;
                ofjVar.o(fx8.F, null, o7lVarC, null, null, wceVar8, 48, 24);
                boolean zBooleanValue = ((Boolean) uhlVar.getValue()).booleanValue();
                Object objO2 = wceVar8.o0();
                if (objO2 == obj) {
                    objO2 = new vyp(uhlVar, (byte) 24);
                    wceVar8.R0(objO2);
                }
                qej.s(zBooleanValue, (Function0) objO2, function1, null, wceVar8, ((i4 >> 3) & 896) | 48);
                wce wceVar9 = wceVar8;
                z2 = true;
                wceVar9.w(true);
                wceVar9.w(z3);
                wceVar3 = wceVar9;
            }
            wceVar3.w(z2);
            wceVar = wceVar3;
        } else {
            wceVar4.w0();
            wceVar = wceVar4;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ae1((Object) uwsVar, z, (Object) function0, (Object) function1, i, (byte) 22);
        }
    }

    public static final void b(int i, rk5 rk5Var, o7l o7lVar, Function0 function0) {
        o7l o7lVar2;
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1669458954);
        byte b2 = 2;
        int i2 = (wceVar.j(function0) ? 4 : 2) | i | 48;
        byte b3 = 1;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            mx8 mx8Var = zfx.a;
            long jD = py8.d.d(wceVar);
            l7l l7lVar = l7l.b;
            o7l o7lVarG = phw.g(phw.e(l7lVar, 1.0f), 320.0f);
            int i3 = i2 & 14;
            boolean z = i3 == 4;
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (z || objO0 == pk5Var) {
                objO0 = new zik(function0, b3);
                wceVar.R0(objO0);
            }
            o7l o7lVarJ = hzg.j(ln1.Z(o7lVarG, (Function1) objO0));
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarJ);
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
            b2p b2pVarO0 = cn3.o0(2131232481, wceVar, 0);
            yh6 yh6Var = ofj.g;
            o7l o7lVarD = phw.d(l7lVar, 1.0f);
            boolean z2 = i3 == 4;
            Object objO1 = wceVar.o0();
            if (z2 || objO1 == pk5Var) {
                objO1 = new zik(function0, b2);
                wceVar.R0(objO1);
            }
            o7lVar2 = l7lVar;
            oo3.h(b2pVarO0, null, ln1.Z(o7lVarD, (Function1) objO1), null, yh6Var, 0.0f, null, wceVar, 24632, SyslogConstants.LOG_AUDIT);
            rj3.a(yg8.n(phw.d(o7lVar2, 1.0f), x19.d.d(wceVar), bb20.k), wceVar, 0);
            rj3.a(yg8.y(phw.d(o7lVar2, 1.0f), new jc8(jD, (byte) 24)), wceVar, 0);
            wceVar.w(true);
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ut(function0, o7lVar2, i, (byte) 12);
        }
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00d9  */
    public static final void c(tfg tfgVar, rk5 rk5Var, int i) {
        Feature feature;
        double[][] dArr;
        double[] dArr2;
        tfgVar.getClass();
        List<y2u> list = tfgVar.b;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1568471320);
        int i2 = (wceVar.h(tfgVar) ? 4 : 2) | i;
        boolean z = true;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            Resources resources = (Resources) wceVar.n(AndroidCompositionLocals_androidKt.c);
            if (list.isEmpty()) {
                z = false;
                break;
            }
            Iterator it = list.iterator();
            do {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
            } while (!((y2u) it.next()).d);
            ArrayList arrayList = new ArrayList();
            for (y2u y2uVar : list) {
                cuq cuqVar = (cuq) CollectionsKt.firstOrNull(y2uVar.b);
                if (cuqVar == null || (dArr = cuqVar.a) == null || (dArr2 = (double[]) w52.x(dArr)) == null) {
                    feature = null;
                } else {
                    int length = dArr2.length;
                    fg9 fg9Var = fg9.LONGITUDE;
                    if (length <= fg9Var.ordinal()) {
                        dArr2 = null;
                    }
                    Point pointFromLngLat = dArr2 != null ? Point.fromLngLat(dArr2[fg9Var.ordinal()], dArr2[fg9.LATITUDE.ordinal()]) : null;
                    if (pointFromLngLat != null) {
                        ouq ouqVar = y2uVar.c;
                        Feature featureFromGeometry = Feature.fromGeometry(pointFromLngLat);
                        featureFromGeometry.addStringProperty("segment_start_dot_fill", z7j.v(ouqVar, resources, ouqVar.getTopColor()));
                        featureFromGeometry.addStringProperty("segment_start_dot_stroke", z7j.v(ouqVar, resources, ouqVar.getBaseColor()));
                        featureFromGeometry.addNumberProperty("segment_start_dot_opacity", Double.valueOf((!z || y2uVar.d) ? 1.0d : 0.4d));
                        feature = featureFromGeometry;
                    } else {
                        feature = null;
                    }
                }
                if (feature != null) {
                    arrayList.add(feature);
                }
            }
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = jg3.f(d6e.t("COMPOSE_SOURCE_ID_geojson", '_'), wceVar);
            }
            String str = (String) objO0;
            boolean zH = wceVar.h(null);
            Object objO1 = wceVar.o0();
            if (zH || objO1 == pk5Var) {
                objO1 = new xje(str);
                wceVar.R0(objO1);
            }
            xje xjeVar = (xje) objO1;
            xjeVar.j(new lje(new hfj(arrayList)));
            wceVar.G0(305520276);
            wceVar.G0(-492369756);
            Object objO2 = wceVar.o0();
            if (objO2 == pk5Var) {
                objO2 = new mm4();
                wceVar.R0(objO2);
            }
            wceVar.w(false);
            mm4 mm4Var = (mm4) objO2;
            ((nqw) mm4Var.f).setValue(new s05((Value) e78.y("segment_start_dot_fill")));
            ((nqw) mm4Var.q).setValue(new s05((Value) e78.y("segment_start_dot_stroke")));
            ((nqw) mm4Var.k).setValue(new rl9((Value) e78.y("segment_start_dot_opacity")));
            ((nqw) mm4Var.t).setValue(new rl9((Value) e78.y("segment_start_dot_opacity")));
            ((nqw) mm4Var.o).setValue(new rl9(5.0d));
            ((nqw) mm4Var.v).setValue(new rl9(2.0d));
            Unit unit = Unit.a;
            nie.e(xjeVar, "navigator-segment-start-dots", mm4Var, wceVar, 56);
            wceVar.w(false);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new wu1(tfgVar, i, (byte) 10);
        }
    }

    public static final void d(u9w u9wVar, o7l o7lVar, Function0 function0, Function0 function1, Function0 function2, rk5 rk5Var, int i) {
        wce wceVar;
        u9wVar.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-762908307);
        int i2 = i | (wceVar2.j(u9wVar) ? 4 : 2) | (wceVar2.h(o7lVar) ? 32 : 16) | (wceVar2.j(function0) ? 256 : 128) | (wceVar2.j(function1) ? 2048 : 1024) | (wceVar2.j(function2) ? 16384 : 8192);
        if (wceVar2.t0(i2 & 1, (i2 & 9363) != 9362)) {
            Unit unit = Unit.a;
            boolean z = (i2 & 896) == 256;
            Object objO0 = wceVar2.o0();
            byte b2 = 12;
            pk5 pk5Var = qk5.a;
            if (z || objO0 == pk5Var) {
                objO0 = new mc5(function0, null, b2);
                wceVar2.R0(objO0);
            }
            isg.k(wceVar2, unit, (Function2) objO0);
            qqn qqnVar = u9wVar.d;
            w2l w2lVar = w2l.n;
            o7l o7lVarI = phw.i(o7lVar, 208.0f, 0.0f, 2);
            h62 arrowPosition = qqnVar.getArrowPosition();
            int title = qqnVar.getTitle();
            int details = qqnVar.getDetails();
            int i3 = u9wVar.a;
            int i4 = u9wVar.c;
            xx8 xx8Var = new xx8(i3, i4);
            int i5 = i3 == i4 + (-1) ? R.string.button_done : R.string.next_button_label;
            Integer numValueOf = Integer.valueOf(title);
            Integer numValueOf2 = Integer.valueOf(details);
            Integer numValueOf3 = Integer.valueOf(i5);
            boolean z2 = (57344 & i2) == 16384;
            Object objO1 = wceVar2.o0();
            if (z2 || objO1 == pk5Var) {
                objO1 = new k6k(function2, (byte) 12);
                wceVar2.R0(objO1);
            }
            Function0 function3 = (Function0) objO1;
            boolean z3 = (i2 & 7168) == 2048;
            Object objO2 = wceVar2.o0();
            if (z3 || objO2 == pk5Var) {
                objO2 = new k6k(function1, HttpConstants.CR);
                wceVar2.R0(objO2);
            }
            wceVar = wceVar2;
            w2lVar.H0(o7lVarI, arrowPosition, null, numValueOf, numValueOf2, numValueOf3, xx8Var, function3, (Function0) objO2, wceVar, 3136, 116);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new bli(u9wVar, o7lVar, function0, function1, function2, i, (byte) 8);
        }
    }

    public static final void e(Function0 function0, rk5 rk5Var, int i) {
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2028255251);
        byte b2 = 2;
        int i2 = (wceVar.j(function0) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            ss4.i.e(new bpy(R.string.network_connection_required_title), null, new bpy(R.string.multi_day_segments_offline), null, szr.K(-1645705963, wceVar, new fgp(function0, b2)), null, null, function0, null, null, wceVar, ((i2 << 21) & 29360128) | 24576, 0, 874);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new fgp(function0, i, (byte) 3);
        }
    }

    public static final void f(final h0p h0pVar, final ArrayList arrayList, final long j, final Function1 function1, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        wce wceVar;
        h0pVar.getClass();
        function1.getClass();
        o7lVar.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-219904997);
        if ((i & 6) == 0) {
            i2 = (wceVar2.h(h0pVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? wceVar2.h(arrayList) : wceVar2.j(arrayList) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar2.g(j) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar2.j(function1) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar2.h(o7lVar) ? 16384 : 8192;
        }
        int i3 = i2;
        if (wceVar2.t0(i3 & 1, (i3 & 9363) != 9362)) {
            wceVar = wceVar2;
            ln1.c(h0pVar, o7lVar, null, null, 0, 0.0f, null, null, false, null, null, null, null, szr.K(-361623942, wceVar2, new a4e() { // from class: xjq
                @Override // defpackage.a4e
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                    int iIntValue = ((Integer) obj2).intValue();
                    rk5 rk5Var2 = (rk5) obj3;
                    int iIntValue2 = ((Integer) obj4).intValue();
                    ((wzo) obj).getClass();
                    if ((iIntValue2 & 48) == 0) {
                        iIntValue2 |= ((wce) rk5Var2).f(iIntValue) ? 32 : 16;
                    }
                    wce wceVar3 = (wce) rk5Var2;
                    if (wceVar3.t0(iIntValue2 & 1, (iIntValue2 & 145) != 144)) {
                        l7l l7lVar = l7l.b;
                        o7l o7lVarV = szr.V(phw.d(l7lVar, 1.0f), szr.L(wceVar3), 14);
                        x05 x05VarA = v05.a(al6.d, jy9.o, wceVar3, 0);
                        int iHashCode = Long.hashCode(wceVar3.T);
                        q2q q2qVarP = wceVar3.p();
                        o7l o7lVarF = e78.F(wceVar3, o7lVarV);
                        jk5.j0.getClass();
                        vuh vuhVar = ik5.b;
                        wceVar3.J0();
                        if (wceVar3.S) {
                            wceVar3.o(vuhVar);
                        } else {
                            wceVar3.U0();
                        }
                        h7z.f(wceVar3, x05VarA, ik5.g);
                        h7z.f(wceVar3, q2qVarP, ik5.f);
                        h7z.b(wceVar3, Integer.valueOf(iHashCode), ik5.j);
                        h7z.e(wceVar3, ik5.k);
                        h7z.f(wceVar3, o7lVarF, ik5.d);
                        o7l o7lVarN = jq6.n(1.0f, phw.e(l7lVar, 1.0f), false);
                        ejs ejsVar = bb20.k;
                        long j2 = j;
                        o7l o7lVarN2 = yg8.n(o7lVarN, j2, ejsVar);
                        ArrayList arrayList2 = arrayList;
                        pgj.h(o7lVarN2, ((wjq) arrayList2.get(iIntValue)).getVideoAnchorPosition(), szr.K(-1794625918, wceVar3, new dgp(iIntValue, h0pVar, j2, arrayList2, function1)), wceVar3, 384);
                        mx8 mx8Var = zfx.a;
                        mcj.j(ut3.G0(phw.d(yg8.n(l7lVar, py8.d.d(wceVar3), ejsVar), 1.0f), 24.0f, 32.0f), (wjq) arrayList2.get(iIntValue), wceVar3, 0);
                        jwo.t(l7lVar, 24.0f, wceVar3, true);
                    } else {
                        wceVar3.w0();
                    }
                    return Unit.a;
                }
            }), wceVar, (i3 & 14) | ((i3 >> 9) & SyslogConstants.LOG_ALERT), 24576, 16380);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new j3j(h0pVar, arrayList, j, function1, o7lVar, i);
        }
    }

    public static final void g(o7l o7lVar, yp8 yp8Var, int i, rk5 rk5Var, int i2) {
        o7lVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-394141223);
        int i3 = i2 | (wceVar.h(o7lVar) ? 4 : 2) | (wceVar.h(yp8Var) ? 32 : 16) | (wceVar.f(i) ? 256 : 128);
        if (wceVar.t0(i3 & 1, (i3 & 147) != 146)) {
            mx8 mx8Var = zfx.a;
            long jD = my8.d.d(wceVar);
            long jC = vz4.c(jD, 0.2f);
            long jD2 = py8.d.d(wceVar);
            owt owtVarB = pwt.b(16.0f);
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
            uhj.c(yp8Var, i, ut3.G0(yg8.n(fk3.a.a(l7l.b, jy9.g), jD2, owtVarB), 16.0f, 8.0f), null, jD, jC, 0.0f, 0.0f, 0.0f, null, wceVar, (i3 >> 3) & 126);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new nko(o7lVar, yp8Var, i, i2, (byte) 10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:63:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:69:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:72:0x0107  */
    /* JADX WARN: Code duplicated, block: B:73:0x010b  */
    /* JADX WARN: Code duplicated, block: B:76:0x0147  */
    /* JADX WARN: Code duplicated, block: B:77:0x0156  */
    /* JADX WARN: Code duplicated, block: B:80:0x0163  */
    /* JADX WARN: Code duplicated, block: B:81:0x019a  */
    /* JADX WARN: Code duplicated, block: B:84:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:85:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:87:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:88:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:93:0x01de  */
    /* JADX WARN: Code duplicated, block: B:96:0x0203  */
    /* JADX WARN: Code duplicated, block: B:99:0x020f  */
    public static final void h(final uws uwsVar, final boolean z, final Function1 function1, final Function0 function0, final Function0 function2, final o7l o7lVar, int i, rk5 rk5Var, final int i2, final int i3) {
        int i4;
        boolean z2;
        Function0 function3;
        Function0 function4;
        int i5;
        boolean z3;
        wce wceVar;
        int i6;
        f6s f6sVarE;
        vuh vuhVar;
        boolean z4;
        int i7;
        boolean z5;
        tws twsVar;
        boolean z6;
        boolean zH;
        Object objO0;
        uwsVar.getClass();
        tfg tfgVar = uwsVar.h;
        function1.getClass();
        function0.getClass();
        function2.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1272015452);
        if ((i2 & 6) == 0) {
            i4 = (wceVar2.h(uwsVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            z2 = z;
            i4 |= wceVar2.i(z2) ? 32 : 16;
        } else {
            z2 = z;
        }
        if ((i2 & 384) == 0) {
            i4 |= wceVar2.j(function1) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            function3 = function0;
            i4 |= wceVar2.j(function3) ? 2048 : 1024;
        } else {
            function3 = function0;
        }
        if ((i2 & 24576) == 0) {
            function4 = function2;
            i4 |= wceVar2.j(function4) ? 16384 : 8192;
        } else {
            function4 = function2;
        }
        if ((196608 & i2) == 0) {
            i4 |= wceVar2.h(o7lVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        int i8 = i3 & 64;
        if (i8 == 0) {
            if ((1572864 & i2) == 0) {
                i4 |= wceVar2.f(i) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
            }
            i5 = i4;
            if ((599187 & i5) != 599186) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (wceVar2.t0(i5 & 1, z3)) {
                if (i8 != 0) {
                    i6 = 3;
                } else {
                    i6 = i;
                }
                j42 j42Var = new j42(y29.E, true, new b31((byte) 25));
                o7l o7lVarV = phw.v(phw.e(o7lVar, 1.0f), 3);
                x05 x05VarA = v05.a(j42Var, jy9.o, wceVar2, 0);
                int iHashCode = Long.hashCode(wceVar2.T);
                q2q q2qVarP = wceVar2.p();
                o7l o7lVarF = e78.F(wceVar2, o7lVarV);
                jk5.j0.getClass();
                vuhVar = ik5.b;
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
                int i9 = i5 >> 3;
                a(uwsVar, z2, function3, function4, wceVar2, (i5 & 126) | (i9 & 896) | (i9 & 7168));
                if (tfgVar.b.isEmpty()) {
                    wceVar2.F0(-1683952400);
                    wceVar2.w(false);
                } else {
                    wceVar2.F0(-1684005255);
                    rzi.m(tfgVar, null, wceVar2, 0, 2);
                    wceVar2.w(false);
                }
                if (uwsVar.f != null) {
                    wceVar2.F0(-1683907729);
                    i7 = 256;
                    z5 = true;
                    z4 = false;
                    vlf.u.C(uwsVar.f, tiy.Size200, null, null, null, null, 2, i6, null, wceVar2, ((i5 << 3) & 29360128) | 1572912, 0, 828);
                    wceVar = wceVar2;
                    wceVar.w(false);
                } else {
                    wceVar = wceVar2;
                    z4 = false;
                    i7 = 256;
                    z5 = true;
                    wceVar.F0(-1683660752);
                    wceVar.w(false);
                }
                twsVar = uwsVar.g;
                if (twsVar == null) {
                    wceVar.F0(-1683628575);
                    wceVar.w(z4);
                } else {
                    wceVar.F0(-1683628574);
                    egc egcVar = egc.p;
                    apy apyVarF = dpy.f(twsVar.b);
                    if ((i5 & 896) == i7) {
                        z6 = z5;
                    } else {
                        z6 = z4;
                    }
                    zH = wceVar.h(twsVar) | z6;
                    objO0 = wceVar.o0();
                    if (zH || objO0 == qk5.a) {
                        objO0 = new ngr(function1, twsVar, (byte) 7);
                        wceVar.R0(objO0);
                    }
                    egcVar.t(apyVarF, null, null, null, (Function0) objO0, 0, 0, wceVar, 0, 110);
                    wceVar.w(z4);
                }
                wceVar.w(z5);
            } else {
                wceVar = wceVar2;
                wceVar.w0();
                i6 = i;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                final int i10 = i6;
                f6sVarE.d = new Function2() { // from class: iws
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        scj.h(uwsVar, z, function1, function0, function2, o7lVar, i10, (rk5) obj, p45.i0(i2 | 1), i3);
                        return Unit.a;
                    }
                };
            }
        }
        i4 |= 1572864;
        i5 = i4;
        if ((599187 & i5) != 599186) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (wceVar2.t0(i5 & 1, z3)) {
            if (i8 != 0) {
                i6 = 3;
            } else {
                i6 = i;
            }
            j42 j42Var2 = new j42(y29.E, true, new b31((byte) 25));
            o7l o7lVarV2 = phw.v(phw.e(o7lVar, 1.0f), 3);
            x05 x05VarA2 = v05.a(j42Var2, jy9.o, wceVar2, 0);
            int iHashCode2 = Long.hashCode(wceVar2.T);
            q2q q2qVarP2 = wceVar2.p();
            o7l o7lVarF2 = e78.F(wceVar2, o7lVarV2);
            jk5.j0.getClass();
            vuhVar = ik5.b;
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, x05VarA2, ik5.g);
            h7z.f(wceVar2, q2qVarP2, ik5.f);
            h7z.b(wceVar2, Integer.valueOf(iHashCode2), ik5.j);
            h7z.e(wceVar2, ik5.k);
            h7z.f(wceVar2, o7lVarF2, ik5.d);
            int i11 = i5 >> 3;
            a(uwsVar, z2, function3, function4, wceVar2, (i5 & 126) | (i11 & 896) | (i11 & 7168));
            if (tfgVar.b.isEmpty()) {
                wceVar2.F0(-1684005255);
                rzi.m(tfgVar, null, wceVar2, 0, 2);
                wceVar2.w(false);
            } else {
                wceVar2.F0(-1683952400);
                wceVar2.w(false);
            }
            if (uwsVar.f != null) {
                wceVar2.F0(-1683907729);
                i7 = 256;
                z5 = true;
                z4 = false;
                vlf.u.C(uwsVar.f, tiy.Size200, null, null, null, null, 2, i6, null, wceVar2, ((i5 << 3) & 29360128) | 1572912, 0, 828);
                wceVar = wceVar2;
                wceVar.w(false);
            } else {
                wceVar = wceVar2;
                z4 = false;
                i7 = 256;
                z5 = true;
                wceVar.F0(-1683660752);
                wceVar.w(false);
            }
            twsVar = uwsVar.g;
            if (twsVar == null) {
                wceVar.F0(-1683628575);
                wceVar.w(z4);
            } else {
                wceVar.F0(-1683628574);
                egc egcVar2 = egc.p;
                apy apyVarF2 = dpy.f(twsVar.b);
                if ((i5 & 896) == i7) {
                    z6 = z5;
                } else {
                    z6 = z4;
                }
                zH = wceVar.h(twsVar) | z6;
                objO0 = wceVar.o0();
                if (zH) {
                    objO0 = new ngr(function1, twsVar, (byte) 7);
                    wceVar.R0(objO0);
                } else {
                    objO0 = new ngr(function1, twsVar, (byte) 7);
                    wceVar.R0(objO0);
                }
                egcVar2.t(apyVarF2, null, null, null, (Function0) objO0, 0, 0, wceVar, 0, 110);
                wceVar.w(z4);
            }
            wceVar.w(z5);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            i6 = i;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            final int i12 = i6;
            f6sVarE.d = new Function2() { // from class: iws
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    scj.h(uwsVar, z, function1, function0, function2, o7lVar, i12, (rk5) obj, p45.i0(i2 | 1), i3);
                    return Unit.a;
                }
            };
        }
    }

    public static final void i(tjt tjtVar, Function1 function1, o7l o7lVar, boolean z, rk5 rk5Var, int i) {
        int i2;
        Object obj;
        l7l l7lVar;
        boolean z2;
        boolean z3;
        boolean z4;
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(947156206);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(tjtVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = i2 | 384;
        if ((i & 3072) == 0) {
            i3 |= wceVar.i(z) ? 2048 : 1024;
        }
        if (wceVar.t0(i3 & 1, (i3 & 1155) != 1154)) {
            owt owtVar = ujt.a;
            l7l l7lVar2 = l7l.b;
            o7l o7lVarN = yg8.n(isg.X(l7lVar2, 8.0f, owtVar, false, 28), ujt.a(wceVar), owtVar);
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
            zfx.b.getClass();
            o7l o7lVarJ0 = ut3.J0(l7lVar2, 0.0f, 40.0f, 0.0f, y29.I, 5);
            float f = y29.G;
            o7l o7lVarH0 = ut3.H0(o7lVarJ0, f, 0.0f, 2);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarH0);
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
            rjt rjtVar = tjtVar.b;
            if (rjtVar.b.b.isEmpty()) {
                rjtVar = null;
            }
            if (rjtVar != null || z) {
                wceVar.F0(-274335909);
                l7lVar = l7lVar2;
                o7l o7lVarE = phw.e(l7lVar, 1.0f);
                idu iduVarA = hdu.a(al6.b, jy9.l, wceVar, 0);
                int iHashCode3 = Long.hashCode(wceVar.T);
                q2q q2qVarP3 = wceVar.p();
                o7l o7lVarF3 = e78.F(wceVar, o7lVarE);
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, iduVarA, wa1Var);
                h7z.f(wceVar, q2qVarP3, wa1Var2);
                u.A(iHashCode3, wceVar, wa1Var3, wceVar, qa0Var);
                h7z.f(wceVar, o7lVarF3, wa1Var4);
                if (rjtVar == null) {
                    wceVar.F0(-1882404353);
                    z2 = false;
                } else {
                    z2 = false;
                    wceVar.F0(-1882404352);
                    mbj.A(rjtVar, null, 0.0f, wceVar, 0);
                    Unit unit = Unit.a;
                }
                wceVar.w(z2);
                e78.d(wceVar, new uvh(1.0f, true));
                if (z) {
                    wceVar.F0(-1882235991);
                    int i4 = j6y.a;
                    elv.s.J(new p6y(uq50.d0(wceVar, R.string.review_gpt_premium_insight_tag)), o6y.Small, yg8.n(l7lVar, py8.d.d(wceVar), pwt.b(y29.k)), wceVar, 48, 0);
                    z3 = false;
                    wceVar.w(false);
                } else {
                    z3 = false;
                    wceVar.F0(-1881618068);
                    wceVar.w(false);
                }
                z4 = true;
                wceVar.w(true);
                e78.d(wceVar, phw.g(l7lVar, 32.0f));
                wceVar.w(z3);
            } else {
                wceVar.F0(-273396051);
                wceVar.w(false);
                f = f;
                l7lVar = l7lVar2;
                z4 = true;
            }
            vlf vlfVar = vlf.u;
            l7l l7lVar3 = l7lVar;
            vlfVar.y(new bpy(R.string.review_gpt_summary_title), null, null, null, riy.Size300, null, null, 0, 0, null, wceVar, 24576, 0, 1006);
            e78.d(wceVar, phw.g(l7lVar3, y29.E));
            apy apyVar = tjtVar.a;
            tiy tiyVar = tiy.Size200;
            o29 o29Var = o29.d;
            vlfVar.C(apyVar, tiyVar, null, null, null, o29Var, 0, 0, null, wceVar, 48, 0, 988);
            vlfVar.I(jwo.g(l7lVar3, f, wceVar, R.string.review_gpt_ai_generated_disclaimer), null, null, o29Var, uiy.Size100, 0, 0, null, null, null, wceVar, 24576, 0, 998);
            wceVar = wceVar;
            wceVar.w(z4);
            wceVar.w(z4);
            obj = l7lVar3;
        } else {
            wceVar.w0();
            obj = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ae1((Object) tjtVar, (Object) function1, obj, z, i, (byte) 23);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void j(oru oruVar, Function1 function1, o7l o7lVar, rk5 rk5Var, int i) {
        Object obj;
        oruVar.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1195458771);
        int i2 = i | (wceVar.h(oruVar) ? 4 : 2) | (wceVar.j(function1) ? 32 : 16) | 384;
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarD = phw.d(l7lVar, 1.0f);
            zfx.b.getClass();
            float f = y29.G;
            o7l o7lVarH0 = ut3.H0(o7lVarD, f, 0.0f, 2);
            x05 x05VarA = v05.a(al6.d, jy9.p, wceVar, 48);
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
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            l7l l7lVar2 = l7lVar;
            oo3.h(cn3.o0(oruVar.a, wceVar, 0), null, phw.r(ut3.J0(l7lVar, 0.0f, y29.J, 0.0f, 0.0f, 13), 160.0f), null, null, 0.0f, null, wceVar, 56, SyslogConstants.LOG_CLOCK);
            i1r i1rVar = oruVar.d;
            if (i1rVar == null) {
                wceVar.F0(317632359);
                wceVar.w(false);
            } else {
                jwo.q(wceVar, 317632360, l7lVar2, f, wceVar);
                i1r.Companion.getClass();
                h1r.a(i1rVar).e(k1r.Medium, wceVar, 6);
                wceVar.w(false);
            }
            vlf vlfVar = vlf.u;
            o7l o7lVarJ0 = ut3.J0(l7lVar2, 0.0f, y29.E, 0.0f, 0.0f, 13);
            bpy bpyVar = oruVar.b;
            riy riyVar = riy.Size300;
            uhy uhyVar = new uhy(3);
            Boolean bool = Boolean.TRUE;
            vlfVar.y(bpyVar, o7lVarJ0, uhyVar, null, riyVar, null, null, 0, 0, bool, wceVar, 805330944, 0, 488);
            vlfVar.I(oruVar.c, ut3.J0(l7lVar2, 0.0f, y29.A, 0.0f, 0.0f, 13), new uhy(3), o29.d, uiy.Size200, 0, 0, null, bool, null, wceVar, 100687872, 0, 736);
            wceVar = wceVar;
            nru nruVar = oruVar.e;
            if (nruVar == null) {
                wceVar.F0(318488765);
                wceVar.w(false);
            } else {
                wceVar.F0(318488766);
                jy9 jy9Var = jy9.r;
                o7l o7lVarJ1 = ut3.J0(l7lVar2, 0.0f, f, 0.0f, 0.0f, 13);
                bpy bpyVar2 = nruVar.a;
                boolean z = nruVar.c;
                boolean zJ = ((i2 & SyslogConstants.LOG_ALERT) == 32) | wceVar.j(nruVar);
                Object objO0 = wceVar.o0();
                if (zJ || objO0 == qk5.a) {
                    objO0 = new ngr(function1, nruVar, (byte) 24);
                    wceVar.R0(objO0);
                }
                jy9Var.E(bpyVar2, null, (Function0) objO0, o7lVarJ1, null, z, false, null, null, 0, 0, wceVar, 48, 4048);
                wceVar = wceVar;
                wceVar.w(false);
            }
            jwo.t(l7lVar2, f, wceVar, true);
            obj = l7lVar2;
        } else {
            wceVar.w0();
            obj = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zmu((byte) 2, i, (Object) oruVar, obj, function1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void k(ufx ufxVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-910657831);
        int i2 = (wceVar.h(ufxVar) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            ka3 ka3Var = jy9.g;
            float f = ddv.a;
            l7l l7lVar = l7l.b;
            o7l o7lVarN = phw.n(l7lVar, f);
            mok mokVarC = rj3.c(ka3Var, false);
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
            rj3.a(yg8.n(hzg.i(phw.n(l7lVar, ddv.b), pwt.a), ((tfx) ufxVar).a(wceVar, i2 & 14).a, bb20.k), wceVar, 0);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new sau(ufxVar, i, (byte) 10);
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
    public static final void l(edv edvVar, cpy cpyVar, Function0 function0, Function1 function1, o7l o7lVar, rk5 rk5Var, int i) {
        o7l o7lVar2;
        function0.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1805666695);
        int i2 = i | (wceVar.h(edvVar) ? 4 : 2) | (wceVar.h(cpyVar) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128) | (wceVar.j(function1) ? 2048 : 1024) | 221184;
        if (wceVar.t0(i2 & 1, (74899 & i2) != 74898)) {
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = androidx.compose.runtime.b.d(Boolean.FALSE, vlf.t);
                wceVar.R0(objO0);
            }
            uhl uhlVar = (uhl) objO0;
            Object objO1 = wceVar.o0();
            byte b2 = 10;
            if (objO1 == pk5Var) {
                objO1 = new kmt(uhlVar, b2);
                wceVar.R0(objO1);
            }
            Function0 function2 = (Function0) objO1;
            int i3 = ok6.a;
            nk6 nk6Var = nk6.a;
            apy apyVar = edvVar.a;
            boolean z = (i2 & 896) == 256;
            Object objO2 = wceVar.o0();
            if (z || objO2 == pk5Var) {
                objO2 = new z87(function2, function0, HttpConstants.CR);
                wceVar.R0(objO2);
            }
            zfx.a.getClass();
            mx8 mx8Var = mx8.a;
            dk6 dk6Var = new dk6(new ak6[]{new bk6(apyVar, null, null, null, gx8.C, null, null, null, (Function0) objO2, 494)});
            wceVar.F0(78933991);
            tfg tfgVar = edvVar.b;
            ArrayList arrayList = new ArrayList(jz4.q(10, tfgVar));
            for (idv idvVar : tfgVar.b) {
                cpy cpyVar2 = idvVar.b;
                gh5 gh5VarK = szr.K(1079782330, wceVar, new sau(idvVar, (byte) 9));
                boolean zH = ((i2 & 7168) == 2048) | wceVar.h(idvVar);
                Object objO3 = wceVar.o0();
                if (zH || objO3 == pk5Var) {
                    objO3 = new wrr(function2, function1, idvVar, (byte) 15);
                    wceVar.R0(objO3);
                }
                arrayList.add(new bk6(cpyVar2, null, null, null, null, gh5VarK, null, null, (Function0) objO3, 478));
            }
            wceVar.w(false);
            tfg tfgVarH = isg.H(dk6Var, new dk6(0, isg.c0(arrayList)));
            gh5 gh5VarK2 = szr.K(-994861481, wceVar, new y3s(cpyVar, uhlVar, (byte) 23));
            l7l l7lVar = l7l.b;
            nk6Var.a(tfgVarH, l7lVar, null, null, uhlVar, function2, gh5VarK2, wceVar, 1794480, 8);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new bli(edvVar, cpyVar, function0, function1, o7lVar2, i, (byte) 24);
        }
    }

    public static final void m(ks ksVar, Set set, rk5 rk5Var, int i) {
        int i2;
        u6w u6wVar;
        ksVar.getClass();
        set.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1258701279);
        int i3 = 2;
        if ((i & 6) == 0) {
            i2 = (wceVar.h(ksVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? wceVar.h(set) : wceVar.j(set) ? 32 : 16;
        }
        int i4 = i & 384;
        l7l l7lVar = l7l.b;
        if (i4 == 0) {
            i2 |= wceVar.h(l7lVar) ? 256 : 128;
        }
        int i5 = 1;
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            o7l o7lVarJ0 = ut3.J0(phw.e(l7lVar, 1.0f), 0.0f, v6w.a, 0.0f, v6w.b, 5);
            int i6 = i2 & 14;
            boolean z = i6 == 4;
            Object objO0 = wceVar.o0();
            byte b2 = 9;
            pk5 pk5Var = qk5.a;
            if (z || objO0 == pk5Var) {
                objO0 = new uq(ksVar, b2);
                wceVar.R0(objO0);
            }
            o7l o7lVarZ = ln1.Z(o7lVarJ0, (Function1) objO0);
            int i7 = ((i2 >> 3) & 14) | ((i2 << 3) & SyslogConstants.LOG_ALERT);
            wceVar.F0(129178256);
            ArrayList arrayList = new ArrayList();
            Iterator it = set.iterator();
            while (it.hasNext()) {
                f7w f7wVar = (f7w) it.next();
                int i8 = x6w.a[f7wVar.ordinal()];
                if (i8 == i5) {
                    u6wVar = u6w.Dismiss;
                } else if (i8 == i3) {
                    u6wVar = u6w.Collapse;
                } else if (i8 == 3) {
                    u6wVar = u6w.HalfExpand;
                } else {
                    if (i8 != 4) {
                        k530.a();
                        return;
                    }
                    u6wVar = u6w.Expand;
                }
                String strResolve = u6wVar.getAccessibilityString().resolve(wceVar, 0);
                boolean zF = ((((i7 & SyslogConstants.LOG_ALERT) ^ 48) > 32 && wceVar.h(ksVar)) || (i7 & 48) == 32) | wceVar.f(f7wVar.ordinal());
                Object objO1 = wceVar.o0();
                if (zF || objO1 == pk5Var) {
                    objO1 = new ycv((Object) ksVar, (Object) f7wVar, (byte) 10);
                    wceVar.R0(objO1);
                }
                arrayList.add(new r47(strResolve, (Function0) objO1));
                i3 = 2;
                i5 = 1;
            }
            wceVar.w(false);
            boolean z2 = (i6 == 4) | ((i2 & SyslogConstants.LOG_ALERT) == 32 || ((i2 & 64) != 0 && wceVar.j(set)));
            Object objO2 = wceVar.o0();
            if (z2 || objO2 == pk5Var) {
                objO2 = new ycv((Object) ksVar, (Object) set, (byte) 9);
                wceVar.R0(objO2);
            }
            mcj.z(arrayList, (Function0) objO2, o7lVarZ, wceVar, 0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new nko(ksVar, set, i);
        }
    }

    public static final void n(int i, rk5 rk5Var, o7l o7lVar, String str, String str2, Function0 function0, boolean z) {
        o7l o7lVar2;
        str.getClass();
        str2.getClass();
        function0.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-267910034);
        int i2 = i | (wceVar.h(str) ? 4 : 2) | (wceVar.h(str2) ? 32 : 16) | (wceVar.j(function0) ? 2048 : 1024) | 24576;
        if (wceVar.t0(i2 & 1, (i2 & 9363) != 9362)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            zfx.b.getClass();
            float f = y29.m;
            o7l o7lVarF0 = ut3.F0(b.c(uq50.m(hzg.i(o7lVarE, pwt.b(f)), 1.0f, hz8.d.d(wceVar), pwt.b(f)), false, null, null, function0, 15), y29.E);
            x05 x05VarA = v05.a(new j42(y29.C, true, new b31((byte) 25)), jy9.o, wceVar, 0);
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
            if (z) {
                wceVar.F0(1075078638);
                z7j.n(null, null, wceVar, 0, 3);
                wceVar.w(false);
            } else {
                wceVar.F0(1075124766);
                wceVar.w(false);
            }
            vlf vlfVar = vlf.u;
            vlfVar.J(new apy(str), null, null, null, viy.Size200, 0, 0, null, null, null, wceVar, 24576, 1006);
            vlfVar.I(new apy(str2), null, null, o29.d, uiy.Size100, 0, 0, null, null, null, wceVar, 24576, 0, 998);
            wceVar.w(true);
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new wk((Object) str, (Object) str2, z, (b4e) function0, (Object) o7lVar2, i, (byte) 17);
        }
    }

    public static final void o(dw00 dw00Var, boolean z, Function0 function0, Function0 function1, Function0 function2, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        boolean z2;
        wce wceVar;
        o7l o7lVar2;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1961732480);
        if ((i & 6) == 0) {
            i2 = (wceVar2.f(dw00Var.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            z2 = z;
            i2 |= wceVar2.i(z2) ? 32 : 16;
        } else {
            z2 = z;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar2.j(function0) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar2.j(function1) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar2.j(function2) ? 16384 : 8192;
        }
        int i3 = i2 | 196608;
        if (wceVar2.t0(i3 & 1, (74899 & i3) != 74898)) {
            l7l l7lVar = l7l.b;
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            zfx.b.getClass();
            float f = y29.E;
            o7l o7lVarG0 = ut3.G0(o7lVarE, f, f);
            idu iduVarA = hdu.a(new j42(y29.D, true, new b31((byte) 25)), jy9.l, wceVar2, 0);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVarG0);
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
            jy9 jy9Var = jy9.r;
            bpy bpyVar = new bpy(R.string.trip_assistant_button_clear_click_label);
            if (1.0f <= 0.0d) {
                emg.a("invalid weight; must be greater than zero");
            }
            jy9Var.y(new bpy(R.string.trip_assistant_button_clear), bpyVar, function0, new uvh(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), null, false, false, null, null, 0, 0, wceVar2, i3 & 896, 4080);
            boolean z3 = dw00Var == dw00.Review;
            bpy bpyVar2 = new bpy(z3 ? R.string.trip_assistant_button_create_click_label : R.string.trip_assistant_button_next_click_label);
            if (1.0f <= 0.0d) {
                emg.a("invalid weight; must be greater than zero");
            }
            jy9Var.E(new bpy(z3 ? R.string.trip_assistant_button_create : R.string.trip_assistant_button_next), bpyVar2, z3 ? function2 : function1, new uvh(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), null, z2, false, null, null, 0, 0, wceVar2, (i3 << 12) & 458752, 4048);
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
            f6sVarE.d = new vq((Enum) dw00Var, z, function0, function1, function2, o7lVar2, i, (byte) 18);
        }
    }

    public static final void p(wt00 wt00Var, dw00 dw00Var, boolean z, Function0 function0, Function0 function1, Function0 function2, o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(877450745);
        int i2 = i | (wceVar.h(wt00Var) ? 4 : 2) | (wceVar.f(dw00Var.ordinal()) ? 32 : 16) | (wceVar.i(z) ? 256 : 128) | (wceVar.j(function0) ? 2048 : 1024) | (wceVar.j(function1) ? 16384 : 8192) | (wceVar.j(function2) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar.h(o7lVar) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288);
        if (wceVar.t0(i2 & 1, (599187 & i2) != 599186)) {
            WeakHashMap weakHashMap = p530.x;
            float fA = uq50.j(wsy.a(wceVar).g, wceVar).a();
            o7l o7lVarX = isg.X(phw.e(o7lVar, 1.0f), 20.0f, null, false, 30);
            mx8 mx8Var = zfx.a;
            o7l o7lVarJ0 = ut3.J0(yg8.n(o7lVarX, py8.d.d(wceVar), bb20.k), 0.0f, 0.0f, 0.0f, fA, 7);
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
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
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            if (wt00Var == null) {
                wceVar.F0(1786811486);
                wceVar.w(false);
            } else {
                wceVar.F0(1786811487);
                j9v j9vVar = j9v.a;
                cpy cpyVar = wt00Var.a;
                long jD = iy8.d.d(wceVar);
                zfx.a.getClass();
                mx8 mx8Var2 = mx8.a;
                bx8 bx8Var = bx8.r;
                zfx.b.getClass();
                float f = y29.E;
                o7l o7lVarJ1 = ut3.J0(ut3.H0(l7l.b, f, 0.0f, 2), 0.0f, f, 0.0f, 0.0f, 13);
                Object objO0 = wceVar.o0();
                if (objO0 == qk5.a) {
                    objO0 = new gl00((byte) 8);
                    wceVar.R0(objO0);
                }
                j9vVar.a(cpyVar, jD, yhv.c(o7lVarJ1, false, (Function1) objO0), bx8Var, wceVar, 0, 48);
                wceVar.w(false);
            }
            o(dw00Var, z, function0, function1, function2, null, wceVar, (i2 >> 3) & 65534);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new hg2((Object) wt00Var, (Object) dw00Var, z, function0, (Object) function1, (Object) function2, (Object) o7lVar, i, (byte) 11);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:103:0x0203  */
    /* JADX WARN: Code duplicated, block: B:106:0x0215  */
    /* JADX WARN: Code duplicated, block: B:112:0x0222  */
    /* JADX WARN: Code duplicated, block: B:115:0x0229 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:116:0x022b  */
    /* JADX WARN: Code duplicated, block: B:119:0x0246  */
    /* JADX WARN: Code duplicated, block: B:125:0x0253  */
    /* JADX WARN: Code duplicated, block: B:128:0x025a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:129:0x025c  */
    /* JADX WARN: Code duplicated, block: B:132:0x0277  */
    /* JADX WARN: Code duplicated, block: B:136:0x0281  */
    /* JADX WARN: Code duplicated, block: B:139:0x0288 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:140:0x028a  */
    /* JADX WARN: Code duplicated, block: B:143:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:80:0x0180 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:83:0x0187  */
    /* JADX WARN: Code duplicated, block: B:86:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:88:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:94:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:97:0x01dd A[ADDED_TO_REGION] */
    public static final void q(pu00 pu00Var, iu00 iu00Var, o7l o7lVar, rk5 rk5Var, int i, int i2) {
        o7l o7lVar2;
        int i3;
        pu00 pu00Var2;
        wce wceVar;
        o7l o7lVar3;
        iu00 iu00Var2;
        boolean z;
        boolean zI;
        Object objO0;
        boolean z2;
        iu00 iu00Var3;
        boolean z3;
        boolean z4;
        Object objO1;
        boolean z5;
        Object objO2;
        Object objO3;
        Object objO4;
        boolean z6;
        Object objO5;
        pu00Var.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1379858298);
        int i4 = i | (wceVar2.h(pu00Var) ? 4 : 2);
        if ((i & 48) == 0) {
            i4 |= (i & 64) == 0 ? wceVar2.h(iu00Var) : wceVar2.j(iu00Var) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 = i4 | 384;
            o7lVar2 = o7lVar;
        } else {
            o7lVar2 = o7lVar;
            i3 = i4 | (wceVar2.h(o7lVar2) ? 256 : 128);
        }
        int i6 = i3;
        if (wceVar2.t0(i6 & 1, (i6 & 147) != 146)) {
            l7l l7lVar = l7l.b;
            if (i5 != 0) {
                o7lVar2 = l7lVar;
            }
            Object objO6 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (objO6 == pk5Var) {
                objO6 = androidx.compose.runtime.b.b(0);
                wceVar2.R0(objO6);
            }
            hqw hqwVar = (hqw) objO6;
            float fP0 = ((j39) wceVar2.n(lm5.h)).p0(hqwVar.g());
            Object objO7 = wceVar2.o0();
            if (objO7 == pk5Var) {
                objO7 = new vmd();
                wceVar2.R0(objO7);
            }
            vmd vmdVar = (vmd) objO7;
            String str = pu00Var.a;
            yt00 yt00Var = pu00Var.h;
            Continuation continuation = null;
            if (str == null || StringsKt.T(str)) {
                str = null;
            }
            wt00 wt00Var = yt00Var instanceof wt00 ? (wt00) yt00Var : null;
            boolean z7 = (pu00Var.f == dw00.Destination && str == null) ? false : true;
            Unit unit = Unit.a;
            Object objO8 = wceVar2.o0();
            if (objO8 == pk5Var) {
                objO8 = new j32(vmdVar, continuation, (byte) 5);
                wceVar2.R0(objO8);
            }
            isg.k(wceVar2, unit, (Function2) objO8);
            o7l o7lVarD = phw.d(o7lVar2, 1.0f);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            o7l o7lVarF = e78.F(wceVar2, o7lVarD);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar2.J0();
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
            o7l o7lVarD2 = phw.d(l7lVar, 1.0f);
            zfx.b.getClass();
            float f = y29.E;
            cso csoVarN = ut3.N(f, 0.0f, f, fP0 + f, 2);
            j42 j42Var = new j42(f, true, new b31((byte) 25));
            boolean zH = ((i6 & 14) == 4) | wceVar2.h(str);
            int i7 = i6 & SyslogConstants.LOG_ALERT;
            if (i7 != 32) {
                if ((i6 & 64) != 0) {
                    iu00Var2 = iu00Var;
                    if (wceVar2.j(iu00Var2)) {
                    }
                    zI = zH | z | wceVar2.i(z7);
                    objO0 = wceVar2.o0();
                    if (!zI || objO0 == pk5Var) {
                        boolean z8 = z7;
                        objO0 = new m0c(vmdVar, iu00Var2, pu00Var, str, z8);
                        z2 = z8;
                        wceVar2.R0(objO0);
                    } else {
                        z2 = z7;
                    }
                    o7l o7lVar4 = o7lVar2;
                    wceVar = wceVar2;
                    p45.d(o7lVarD2, null, csoVarN, j42Var, null, null, false, null, (Function1) objO0, wceVar, 6, 490);
                    if (yt00Var instanceof xt00) {
                        wceVar.F0(1418337553);
                        if (i7 != 32 || ((i6 & 64) != 0 && wceVar.j(iu00Var))) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        objO5 = wceVar.o0();
                        if (!z6 || objO5 == pk5Var) {
                            iu00Var3 = iu00Var;
                            ou00 ou00Var = new ou00(0, iu00Var3, iu00.class, "onRateLimitDialogDismiss", "onRateLimitDialogDismiss()V", 0, (byte) 0);
                            wceVar.R0(ou00Var);
                            objO5 = ou00Var;
                        } else {
                            iu00Var3 = iu00Var;
                        }
                        z3 = false;
                        zfj.y((Function0) ((dfh) objO5), wceVar, 0);
                        wceVar.w(false);
                    } else {
                        iu00Var3 = iu00Var;
                        z3 = false;
                        wceVar.F0(1418434614);
                        wceVar.w(false);
                    }
                    pu00Var2 = pu00Var;
                    dw00 dw00Var = pu00Var2.f;
                    if (i7 != 32 || ((i6 & 64) != 0 && wceVar.j(iu00Var3))) {
                        z4 = true;
                    } else {
                        z4 = z3;
                    }
                    objO1 = wceVar.o0();
                    if (z4 || objO1 == pk5Var) {
                        ou00 ou00Var2 = new ou00(0, iu00Var3, iu00.class, "onClearClick", "onClearClick()V", 0, (byte) 1);
                        wceVar.R0(ou00Var2);
                        objO1 = ou00Var2;
                    }
                    Function0 function0 = (Function0) ((dfh) objO1);
                    if (i7 != 32 || ((i6 & 64) != 0 && wceVar.j(iu00Var3))) {
                        z5 = true;
                    } else {
                        z5 = z3;
                    }
                    objO2 = wceVar.o0();
                    if (z5 || objO2 == pk5Var) {
                        ou00 ou00Var3 = new ou00(0, iu00Var3, iu00.class, "onNextClick", "onNextClick()V", 0, (byte) 2);
                        wceVar.R0(ou00Var3);
                        objO2 = ou00Var3;
                    }
                    Function0 function1 = (Function0) ((dfh) objO2);
                    if (i7 != 32 || ((i6 & 64) != 0 && wceVar.j(iu00Var3))) {
                        z3 = true;
                    }
                    objO3 = wceVar.o0();
                    if (z3 || objO3 == pk5Var) {
                        objO3 = new ou00(0, iu00Var3, iu00.class, "onCreateClick", "onCreateClick()V", 0, (byte) 3);
                        wceVar.R0(objO3);
                    }
                    Function0 function2 = (Function0) ((dfh) objO3);
                    o7l o7lVarA = fk3.a.a(l7lVar, jy9.j);
                    objO4 = wceVar.o0();
                    if (objO4 == pk5Var) {
                        objO4 = new kht(hqwVar, (byte) 10);
                        wceVar.R0(objO4);
                    }
                    p(wt00Var, dw00Var, z2, function0, function1, function2, cn3.n0(o7lVarA, (Function1) objO4), wceVar, 0);
                    wceVar.w(true);
                    o7lVar3 = o7lVar4;
                } else {
                    iu00Var2 = iu00Var;
                }
                z = false;
                zI = zH | z | wceVar2.i(z7);
                objO0 = wceVar2.o0();
                if (zI) {
                    boolean z9 = z7;
                    objO0 = new m0c(vmdVar, iu00Var2, pu00Var, str, z9);
                    z2 = z9;
                    wceVar2.R0(objO0);
                } else {
                    boolean z10 = z7;
                    objO0 = new m0c(vmdVar, iu00Var2, pu00Var, str, z10);
                    z2 = z10;
                    wceVar2.R0(objO0);
                }
                o7l o7lVar5 = o7lVar2;
                wceVar = wceVar2;
                p45.d(o7lVarD2, null, csoVarN, j42Var, null, null, false, null, (Function1) objO0, wceVar, 6, 490);
                if (yt00Var instanceof xt00) {
                    wceVar.F0(1418337553);
                    if (i7 != 32) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    objO5 = wceVar.o0();
                    if (z6) {
                        iu00Var3 = iu00Var;
                        ou00 ou00Var4 = new ou00(0, iu00Var3, iu00.class, "onRateLimitDialogDismiss", "onRateLimitDialogDismiss()V", 0, (byte) 0);
                        wceVar.R0(ou00Var4);
                        objO5 = ou00Var4;
                    } else {
                        iu00Var3 = iu00Var;
                        ou00 ou00Var5 = new ou00(0, iu00Var3, iu00.class, "onRateLimitDialogDismiss", "onRateLimitDialogDismiss()V", 0, (byte) 0);
                        wceVar.R0(ou00Var5);
                        objO5 = ou00Var5;
                    }
                    z3 = false;
                    zfj.y((Function0) ((dfh) objO5), wceVar, 0);
                    wceVar.w(false);
                } else {
                    iu00Var3 = iu00Var;
                    z3 = false;
                    wceVar.F0(1418434614);
                    wceVar.w(false);
                }
                pu00Var2 = pu00Var;
                dw00 dw00Var2 = pu00Var2.f;
                if (i7 != 32) {
                    z4 = true;
                } else {
                    z4 = true;
                }
                objO1 = wceVar.o0();
                if (z4) {
                    ou00 ou00Var6 = new ou00(0, iu00Var3, iu00.class, "onClearClick", "onClearClick()V", 0, (byte) 1);
                    wceVar.R0(ou00Var6);
                    objO1 = ou00Var6;
                } else {
                    ou00 ou00Var7 = new ou00(0, iu00Var3, iu00.class, "onClearClick", "onClearClick()V", 0, (byte) 1);
                    wceVar.R0(ou00Var7);
                    objO1 = ou00Var7;
                }
                Function0 function3 = (Function0) ((dfh) objO1);
                if (i7 != 32) {
                    z5 = true;
                } else {
                    z5 = true;
                }
                objO2 = wceVar.o0();
                if (z5) {
                    ou00 ou00Var8 = new ou00(0, iu00Var3, iu00.class, "onNextClick", "onNextClick()V", 0, (byte) 2);
                    wceVar.R0(ou00Var8);
                    objO2 = ou00Var8;
                } else {
                    ou00 ou00Var9 = new ou00(0, iu00Var3, iu00.class, "onNextClick", "onNextClick()V", 0, (byte) 2);
                    wceVar.R0(ou00Var9);
                    objO2 = ou00Var9;
                }
                Function0 function4 = (Function0) ((dfh) objO2);
                if (i7 != 32) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                objO3 = wceVar.o0();
                if (z3) {
                    objO3 = new ou00(0, iu00Var3, iu00.class, "onCreateClick", "onCreateClick()V", 0, (byte) 3);
                    wceVar.R0(objO3);
                } else {
                    objO3 = new ou00(0, iu00Var3, iu00.class, "onCreateClick", "onCreateClick()V", 0, (byte) 3);
                    wceVar.R0(objO3);
                }
                Function0 function5 = (Function0) ((dfh) objO3);
                o7l o7lVarA2 = fk3.a.a(l7lVar, jy9.j);
                objO4 = wceVar.o0();
                if (objO4 == pk5Var) {
                    objO4 = new kht(hqwVar, (byte) 10);
                    wceVar.R0(objO4);
                }
                p(wt00Var, dw00Var2, z2, function3, function4, function5, cn3.n0(o7lVarA2, (Function1) objO4), wceVar, 0);
                wceVar.w(true);
                o7lVar3 = o7lVar5;
            } else {
                iu00Var2 = iu00Var;
            }
            z = true;
            zI = zH | z | wceVar2.i(z7);
            objO0 = wceVar2.o0();
            if (zI) {
                boolean z11 = z7;
                objO0 = new m0c(vmdVar, iu00Var2, pu00Var, str, z11);
                z2 = z11;
                wceVar2.R0(objO0);
            } else {
                boolean z12 = z7;
                objO0 = new m0c(vmdVar, iu00Var2, pu00Var, str, z12);
                z2 = z12;
                wceVar2.R0(objO0);
            }
            o7l o7lVar6 = o7lVar2;
            wceVar = wceVar2;
            p45.d(o7lVarD2, null, csoVarN, j42Var, null, null, false, null, (Function1) objO0, wceVar, 6, 490);
            if (yt00Var instanceof xt00) {
                wceVar.F0(1418337553);
                if (i7 != 32) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                objO5 = wceVar.o0();
                if (z6) {
                    iu00Var3 = iu00Var;
                    ou00 ou00Var10 = new ou00(0, iu00Var3, iu00.class, "onRateLimitDialogDismiss", "onRateLimitDialogDismiss()V", 0, (byte) 0);
                    wceVar.R0(ou00Var10);
                    objO5 = ou00Var10;
                } else {
                    iu00Var3 = iu00Var;
                    ou00 ou00Var11 = new ou00(0, iu00Var3, iu00.class, "onRateLimitDialogDismiss", "onRateLimitDialogDismiss()V", 0, (byte) 0);
                    wceVar.R0(ou00Var11);
                    objO5 = ou00Var11;
                }
                z3 = false;
                zfj.y((Function0) ((dfh) objO5), wceVar, 0);
                wceVar.w(false);
            } else {
                iu00Var3 = iu00Var;
                z3 = false;
                wceVar.F0(1418434614);
                wceVar.w(false);
            }
            pu00Var2 = pu00Var;
            dw00 dw00Var3 = pu00Var2.f;
            if (i7 != 32) {
                z4 = true;
            } else {
                z4 = true;
            }
            objO1 = wceVar.o0();
            if (z4) {
                ou00 ou00Var12 = new ou00(0, iu00Var3, iu00.class, "onClearClick", "onClearClick()V", 0, (byte) 1);
                wceVar.R0(ou00Var12);
                objO1 = ou00Var12;
            } else {
                ou00 ou00Var13 = new ou00(0, iu00Var3, iu00.class, "onClearClick", "onClearClick()V", 0, (byte) 1);
                wceVar.R0(ou00Var13);
                objO1 = ou00Var13;
            }
            Function0 function6 = (Function0) ((dfh) objO1);
            if (i7 != 32) {
                z5 = true;
            } else {
                z5 = true;
            }
            objO2 = wceVar.o0();
            if (z5) {
                ou00 ou00Var14 = new ou00(0, iu00Var3, iu00.class, "onNextClick", "onNextClick()V", 0, (byte) 2);
                wceVar.R0(ou00Var14);
                objO2 = ou00Var14;
            } else {
                ou00 ou00Var15 = new ou00(0, iu00Var3, iu00.class, "onNextClick", "onNextClick()V", 0, (byte) 2);
                wceVar.R0(ou00Var15);
                objO2 = ou00Var15;
            }
            Function0 function7 = (Function0) ((dfh) objO2);
            if (i7 != 32) {
                z3 = true;
            } else {
                z3 = true;
            }
            objO3 = wceVar.o0();
            if (z3) {
                objO3 = new ou00(0, iu00Var3, iu00.class, "onCreateClick", "onCreateClick()V", 0, (byte) 3);
                wceVar.R0(objO3);
            } else {
                objO3 = new ou00(0, iu00Var3, iu00.class, "onCreateClick", "onCreateClick()V", 0, (byte) 3);
                wceVar.R0(objO3);
            }
            Function0 function8 = (Function0) ((dfh) objO3);
            o7l o7lVarA3 = fk3.a.a(l7lVar, jy9.j);
            objO4 = wceVar.o0();
            if (objO4 == pk5Var) {
                objO4 = new kht(hqwVar, (byte) 10);
                wceVar.R0(objO4);
            }
            p(wt00Var, dw00Var3, z2, function6, function7, function8, cn3.n0(o7lVarA3, (Function1) objO4), wceVar, 0);
            wceVar.w(true);
            o7lVar3 = o7lVar6;
        } else {
            pu00Var2 = pu00Var;
            wceVar = wceVar2;
            wceVar.w0();
            o7lVar3 = o7lVar2;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new xyc((byte) 1, i, i2, o7lVar3, (Object) pu00Var2, (Object) iu00Var);
        }
    }

    public static final void r(iy5 iy5Var, boolean z, Function0 function0, Function0 function1, rk5 rk5Var, int i) {
        ma10 ma10Var;
        iy5Var.getClass();
        function0.getClass();
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(439691661);
        int i2 = i | (wceVar.f(iy5Var.ordinal()) ? 4 : 2) | (wceVar.i(z) ? 32 : 16) | (wceVar.j(function0) ? 256 : 128) | (wceVar.j(function1) ? 2048 : 1024);
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            boolean z2 = iy5Var == iy5.Garmin && z;
            int i3 = na10.a[iy5Var.ordinal()];
            if (i3 == 1) {
                ma10Var = z2 ? new ma10(R.string.garmin_settings_deprecated_title, R.string.garmin_settings_deprecated_description, R.string.garmin_settings_update_cta, R.drawable.garmin_alltrails) : new ma10(R.string.garmin_settings_disconnected_title, R.string.garmin_settings_disconnected_description, R.string.garmin_settings_connect_cta, R.drawable.garmin_alltrails);
            } else {
                if (i3 != 2) {
                    k530.a();
                    return;
                }
                ma10Var = new ma10(R.string.coros_settings_disconnected_title, R.string.coros_settings_disconnected_description, R.string.coros_settings_connect_cta, R.drawable.coros_alltrails);
            }
            Function0 function2 = z ? function1 : function0;
            l7l l7lVar = l7l.b;
            o7l o7lVarD = phw.d(l7lVar, 1.0f);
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
            o7l o7lVarD2 = phw.d(l7lVar, 1.0f);
            ia3 ia3Var = jy9.p;
            g42 g42Var = al6.d;
            x05 x05VarA = v05.a(g42Var, ia3Var, wceVar, 48);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarD2);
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
            o7l o7lVarE = phw.e(l7lVar, 1.0f);
            y05 y05Var = y05.a;
            o7l o7lVarB = y05Var.b(1.0f, o7lVarE, true);
            float f = y29.G;
            o7l o7lVarH0 = ut3.H0(o7lVarB, f, 0.0f, 2);
            x05 x05VarA2 = v05.a(g42Var, ia3Var, wceVar, 48);
            int iHashCode3 = Long.hashCode(wceVar.T);
            q2q q2qVarP3 = wceVar.p();
            o7l o7lVarF3 = e78.F(wceVar, o7lVarH0);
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
            e78.d(wceVar, y05Var.b(1.0f, l7lVar, true));
            oo3.h(cn3.o0(ma10Var.d, wceVar, 0), null, phw.o(l7lVar, 300.0f, 120.0f), null, null, 0.0f, null, wceVar, 440, SyslogConstants.LOG_CLOCK);
            e78.d(wceVar, phw.g(l7lVar, y29.C));
            vlf vlfVar = vlf.u;
            vlfVar.y(new bpy(ma10Var.a), phw.e(l7lVar, 1.0f), new uhy(3), null, riy.Size400, null, null, 0, 0, null, wceVar, 24624, 0, 1000);
            e78.d(wceVar, phw.g(l7lVar, y29.E));
            bpy bpyVar = new bpy(ma10Var.b);
            uiy uiyVar = uiy.Size200;
            mx8 mx8Var = zfx.a;
            vlfVar.I(bpyVar, phw.e(l7lVar, 1.0f), new uhy(3), o29.d, uiyVar, 0, 0, null, null, null, wceVar, 24624, 0, 992);
            e78.d(wceVar, y05Var.b(1.0f, l7lVar, true));
            wceVar.w(true);
            jy9 jy9Var = jy9.r;
            int i4 = ma10Var.c;
            jy9Var.E(new bpy(i4), new bpy(i4), function2, ut3.J0(ut3.H0(phw.e(l7lVar, 1.0f), f, 0.0f, 2), 0.0f, 0.0f, 0.0f, f, 7), null, false, false, null, null, 0, 0, wceVar, 0, 4080);
            wceVar = wceVar;
            wceVar.w(true);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new zbv((Object) iy5Var, z, (Object) function0, (Object) function1, i, (byte) 11);
        }
    }

    public static final void s(final tfg tfgVar, final float f, final long j, final g13 g13Var, final o7l o7lVar, final float f2, rk5 rk5Var, final int i) {
        int i2;
        float fIntBitsToFloat;
        tfgVar.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(2138199642);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(tfgVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.e(f) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.g(j) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.h(g13Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar.h(o7lVar) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= wceVar.e(f2) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if (wceVar.t0(i2 & 1, (74899 & i2) != 74898)) {
            j39 j39Var = (j39) wceVar.n(lm5.h);
            long j2 = g13Var.c.a(wceVar, 0).a;
            float fX0 = j39Var.x0(g13Var.d);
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
            wceVar.F0(1969797507);
            Iterator it = tfgVar.b.iterator();
            while (it.hasNext()) {
                h13 h13Var = (h13) it.next();
                if (f == 0.0f) {
                    h13Var.getClass();
                    fIntBitsToFloat = 0.0f;
                } else {
                    fIntBitsToFloat = Float.intBitsToFloat((int) (j & 4294967295L)) * (1.0f - (h13Var.a / f));
                }
                float fQ0 = j39Var.q0(fIntBitsToFloat);
                ia3 ia3Var = jy9.q;
                l7l l7lVar = l7l.b;
                o7l o7lVarE = phw.e(ln1.q0(l7lVar, 0.0f, fQ0, 1), 1.0f);
                x05 x05VarA = v05.a(al6.d, ia3Var, wceVar, 48);
                int iHashCode2 = Long.hashCode(wceVar.T);
                q2q q2qVarP2 = wceVar.p();
                o7l o7lVarF2 = e78.F(wceVar, o7lVarE);
                jk5.j0.getClass();
                Iterator it2 = it;
                vuh vuhVar2 = ik5.b;
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar2);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, x05VarA, ik5.g);
                h7z.f(wceVar, q2qVarP2, ik5.f);
                h7z.b(wceVar, Integer.valueOf(iHashCode2), ik5.j);
                h7z.e(wceVar, ik5.k);
                h7z.f(wceVar, o7lVarF2, ik5.d);
                o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
                boolean zG = wceVar.g(j2) | wceVar.e(fX0);
                Object objO0 = wceVar.o0();
                if (zG || objO0 == qk5.a) {
                    objO0 = new q7l(j2, fX0, (byte) 5);
                    wceVar.R0(objO0);
                }
                rj3.a(yg8.y(o7lVarE2, (Function1) objO0), wceVar, 0);
                psg.o(h13Var, g13Var.b, a930.k(ut3.G0(l7lVar, 24.0f, 8.0f), f2), wceVar, 0);
                wceVar.w(true);
                fX0 = fX0;
                it = it2;
            }
            wceVar.w(false);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: ub30
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    scj.s(tfgVar, f, j, g13Var, o7lVar, f2, (rk5) obj, p45.i0(i | 1));
                    return Unit.a;
                }
            };
        }
    }

    public static uur t(Context context, Bundle bundle) {
        boolean z = bundle.getBoolean("androidx.camera.core.quirks.DEFAULT_QUIRK_ENABLED", true);
        String[] strArrC = C(context, "androidx.camera.core.quirks.FORCE_ENABLED", bundle);
        String[] strArrC2 = C(context, "androidx.camera.core.quirks.FORCE_DISABLED", bundle);
        chj.D("QuirkSettingsLoader", "Loaded quirk settings from metadata:");
        chj.D("QuirkSettingsLoader", "  KEY_DEFAULT_QUIRK_ENABLED = " + z);
        chj.D("QuirkSettingsLoader", "  KEY_QUIRK_FORCE_ENABLED = " + Arrays.toString(strArrC));
        chj.D("QuirkSettingsLoader", "  KEY_QUIRK_FORCE_DISABLED = " + Arrays.toString(strArrC2));
        return new uur(z, new HashSet(Q(strArrC)), new HashSet(Q(strArrC2)));
    }

    public static void u(Object obj, String str) {
        if (obj != null) {
            return;
        }
        if (!B(str)) {
            str = "Received an invalid parameter";
        }
        throw new IllegalArgumentException(str);
    }

    public static ad2 v(int i) {
        ad2 ad2Var = new ad2((byte) 6);
        ad2Var.c = i;
        return ad2Var;
    }

    public static ad2 w() {
        ad2 ad2Var = new ad2((byte) 6);
        ad2Var.c = -1;
        return ad2Var;
    }

    public static final ArrayList x(kex kexVar) {
        ArrayList arrayList = kexVar.d;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : arrayList) {
            String str = (String) djk.a(((lfx) obj).b).b;
            Object arrayList2 = linkedHashMap.get(str);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(str, arrayList2);
            }
            ((List) arrayList2).add(obj);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (((List) entry.getValue()).size() > 1) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        ArrayList arrayList3 = new ArrayList(linkedHashMap2.size());
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            String str2 = (String) entry2.getKey();
            List list = (List) entry2.getValue();
            List list2 = list;
            Iterator it = list2.iterator();
            long j = 0;
            while (it.hasNext()) {
                j += ((lfx) it.next()).g;
            }
            String strD = jdk.d(j);
            String strB0 = CollectionsKt.b0(list2, null, null, null, new o0x((byte) 20), 31);
            arrayList3.add(str2 + " — " + list.size() + " packs (" + strB0 + "), " + strD + " total");
        }
        return arrayList3;
    }

    public static final String y(int i, cxr cxrVar) {
        cxrVar.getClass();
        byte[] bArr = new byte[i];
        while (true) {
            cxrVar.b(bArr);
            for (int i2 = 0; i2 < i; i2++) {
                if (bArr[i2] != 0) {
                    return w52.F(bArr, "", new fmy((byte) 6), 30);
                }
            }
        }
    }

    public static final LinkedHashMap z(ArrayList arrayList, Function1 function1) {
        ArrayList<Pair> arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            vie vieVar = ((ysb) function1.invoke(obj)).f;
            Pair pair = vieVar != null ? new Pair(vieVar, obj) : null;
            if (pair != null) {
                arrayList2.add(pair);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Pair pair2 : arrayList2) {
            vie vieVar2 = (vie) pair2.b;
            Object arrayList3 = linkedHashMap.get(vieVar2);
            if (arrayList3 == null) {
                arrayList3 = new ArrayList();
                linkedHashMap.put(vieVar2, arrayList3);
            }
            ((List) arrayList3).add(pair2.c);
        }
        return linkedHashMap;
    }
}
