package defpackage;

import android.content.res.Resources;
import android.graphics.Color;
import android.media.MediaCodec;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import androidx.fragment.app.q;
import ch.qos.logback.classic.Level;
import com.alltrails.alltrails.ui.dialog.ErrorDialog;
import com.alltrails.alltrails.ui.parks.ParkActivity;
import com.alltrails.alltrails.ui.trail.TrailDetailsFragment;
import com.bumptech.glide.manager.RequestManagerFragment;
import com.google.android.gms.common.api.Status;
import com.mapbox.bindgen.Expected;
import com.mapbox.bindgen.Value;
import com.mapbox.maps.StylePackMetadataCallback;
import io.embrace.android.embracesdk.spans.ErrorCode;
import io.netty.handler.codec.http.HttpConstants;
import java.io.IOException;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.MissingFormatArgumentException;
import java.util.ServiceLoader;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlin.text.c;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class hpk implements jw3, cm9, yzg, o7t, x3e, StylePackMetadataCallback, jpk, yaz, hu5, a7v, l7o, b5o, n4o, o33 {
    public static hpk d;
    public final /* synthetic */ byte b;
    public Object c;

    public hpk(byte b) {
        this.b = b;
        switch (b) {
            case 23:
                break;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                this.c = new CountDownLatch(1);
                break;
            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                this.c = new AtomicBoolean(false);
                break;
            default:
                this.c = al6.L(u8h.d, new exq((byte) 23));
                break;
        }
    }

    public static boolean C(Bundle bundle) {
        return "1".equals(bundle.getString("gcm.n.e")) || "1".equals(bundle.getString("gcm.n.e".replace("gcm.n.", "gcm.notification.")));
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:44:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:71:0x0156  */
    public static bpr M(gfx gfxVar) {
        Object next;
        Map map;
        w8h w8hVar;
        String strK;
        String strK2;
        Pair pair;
        Object fctVar;
        Map.Entry entry = (Map.Entry) CollectionsKt.V(gfxVar.a.entrySet());
        if (entry != null) {
            String str = (String) entry.getKey();
            String str2 = (String) CollectionsKt.firstOrNull(((ftw) entry.getValue()).a);
            if (str2 != null) {
                Iterator it = gfxVar.b.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!Intrinsics.f(((ysh) next).a, "fill"));
                ysh yshVar = (ysh) next;
                if (yshVar != null) {
                    Map mapO = o(gfxVar, "Manager");
                    a2p a2pVar = yshVar.c;
                    if (a2pVar == null || (w8hVar = a2pVar.a) == null) {
                        aaa aaaVar = aaa.b;
                        aaaVar.getClass();
                        map = aaaVar;
                    } else {
                        ArrayList<List> arrayListN = CollectionsKt.N(2, CollectionsKt.R(1, CollectionsKt.Q(2, w8hVar)));
                        ArrayList arrayList = new ArrayList();
                        for (List list : arrayListN) {
                            Object objW = CollectionsKt.W(0, list);
                            hah hahVar = objW instanceof hah ? (hah) objW : null;
                            if (hahVar != null) {
                                cmg cmgVar = l9h.a;
                                if (hahVar instanceof y9h) {
                                    strK = null;
                                } else {
                                    strK = hahVar.k();
                                }
                            } else {
                                strK = null;
                            }
                            Object objW2 = CollectionsKt.W(1, list);
                            hah hahVar2 = objW2 instanceof hah ? (hah) objW2 : null;
                            if (hahVar2 != null) {
                                cmg cmgVar2 = l9h.a;
                                if (hahVar2 instanceof y9h) {
                                    strK2 = null;
                                } else {
                                    strK2 = hahVar2.k();
                                }
                            } else {
                                strK2 = null;
                            }
                            if (strK == null || strK2 == null) {
                                pair = null;
                            } else {
                                try {
                                    ect ectVar = gct.c;
                                    String strY = StringsKt.Y("#", strK2);
                                    if (strY.length() == 3) {
                                        ArrayList arrayList2 = new ArrayList(strY.length());
                                        for (int i = 0; i < strY.length(); i++) {
                                            char cCharAt = strY.charAt(i);
                                            StringBuilder sb = new StringBuilder();
                                            sb.append(cCharAt);
                                            sb.append(cCharAt);
                                            arrayList2.add(sb.toString());
                                        }
                                        strY = CollectionsKt.b0(arrayList2, "", null, null, null, 62);
                                    }
                                    int length = strY.length();
                                    fctVar = length != 6 ? length != 8 ? null : Integer.valueOf((int) Long.parseLong(strY, CharsKt.checkRadix(16))) : Integer.valueOf(Integer.parseInt(strY, CharsKt.checkRadix(16)) | (-16777216));
                                } catch (Throwable th) {
                                    ect ectVar2 = gct.c;
                                    fctVar = new fct(th);
                                }
                                ect ectVar3 = gct.c;
                                if (fctVar instanceof fct) {
                                    fctVar = null;
                                }
                                Integer num = (Integer) fctVar;
                                if (num != null) {
                                    pair = new Pair(strK, Integer.valueOf(num.intValue()));
                                } else {
                                    pair = null;
                                }
                            }
                            if (pair != null) {
                                arrayList.add(pair);
                            }
                        }
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        sjk.k(linkedHashMap, arrayList);
                        map = linkedHashMap;
                    }
                    ArrayList arrayList3 = new ArrayList();
                    for (Map.Entry entry2 : map.entrySet()) {
                        String str3 = (String) entry2.getKey();
                        int iIntValue = ((Number) entry2.getValue()).intValue();
                        String str4 = (String) mapO.get(str3);
                        apr aprVar = str4 == null ? null : new apr(str3, str4, iIntValue);
                        if (aprVar != null) {
                            arrayList3.add(aprVar);
                        }
                    }
                    return new bpr(str2, yshVar.b, str, arrayList3, o(gfxVar, "Designation"), o(gfxVar, "Access"));
                }
            }
        }
        return null;
    }

    public static String N(String str) {
        return str.startsWith("gcm.n.") ? str.substring(6) : str;
    }

    public static List k(AbstractList abstractList) {
        List listS0 = y9a.b;
        Iterator it = abstractList.iterator();
        while (it.hasNext()) {
            List list = (List) it.next();
            List list2 = listS0;
            listS0 = (list2.isEmpty() || !Intrinsics.f(CollectionsKt.d0(listS0), CollectionsKt.firstOrNull(list))) ? CollectionsKt.s0(list2, list) : CollectionsKt.s0(listS0, CollectionsKt.Q(1, list));
        }
        return listS0;
    }

    public static hpk m(ClassLoader classLoader) {
        return new hpk(classLoader, (byte) 12);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0077  */
    /* JADX WARN: Code duplicated, block: B:46:0x0092  */
    public static Map o(gfx gfxVar, String str) {
        k9h k9hVar;
        List listQ;
        List listR;
        String strK;
        String strK2;
        nic nicVar;
        List list;
        ehv ehvVar;
        Map map = gfxVar.c;
        Map map2 = (map == null || (nicVar = (nic) map.get("public-lands")) == null || (list = nicVar.a) == null || (ehvVar = (ehv) CollectionsKt.firstOrNull(list)) == null) ? null : ehvVar.a;
        if (map2 == null || (k9hVar = (k9h) map2.get(str)) == null) {
            aaa aaaVar = aaa.b;
            aaaVar.getClass();
            return aaaVar;
        }
        w8h w8hVar = k9hVar instanceof w8h ? (w8h) k9hVar : null;
        if (w8hVar != null && (listQ = CollectionsKt.Q(2, w8hVar)) != null && (listR = CollectionsKt.R(1, listQ)) != null) {
            ArrayList<List> arrayListR0 = CollectionsKt.R0(listR, 2, 2, true);
            ArrayList arrayList = new ArrayList();
            for (List list2 : arrayListR0) {
                Object objW = CollectionsKt.W(0, list2);
                hah hahVar = objW instanceof hah ? (hah) objW : null;
                if (hahVar != null) {
                    cmg cmgVar = l9h.a;
                    if (hahVar instanceof y9h) {
                        strK = null;
                    } else {
                        strK = hahVar.k();
                    }
                } else {
                    strK = null;
                }
                Object objW2 = CollectionsKt.W(1, list2);
                hah hahVar2 = objW2 instanceof hah ? (hah) objW2 : null;
                if (hahVar2 != null) {
                    cmg cmgVar2 = l9h.a;
                    if (hahVar2 instanceof y9h) {
                        strK2 = null;
                    } else {
                        strK2 = hahVar2.k();
                    }
                } else {
                    strK2 = null;
                }
                Pair pair = (strK == null || strK2 == null) ? null : new Pair(strK, strK2);
                if (pair != null) {
                    arrayList.add(pair);
                }
            }
            Map mapL = sjk.l(arrayList);
            if (mapL != null) {
                return mapL;
            }
        }
        aaa aaaVar2 = aaa.b;
        aaaVar2.getClass();
        return aaaVar2;
    }

    public long[] A() {
        JSONArray jSONArrayR = r("gcm.n.vibrate_timings");
        if (jSONArrayR == null) {
            return null;
        }
        try {
            if (jSONArrayR.length() <= 1) {
                throw new JSONException("vibrateTimings have invalid length");
            }
            int length = jSONArrayR.length();
            long[] jArr = new long[length];
            for (int i = 0; i < length; i++) {
                jArr[i] = jSONArrayR.optLong(i);
            }
            return jArr;
        } catch (NumberFormatException | JSONException unused) {
            Log.w("NotificationParams", "User defined vibrateTimings is invalid: " + jSONArrayR + ". Skipping setting vibrateTimings.");
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x007d  */
    /* JADX WARN: Code duplicated, block: B:44:0x0080  */
    /* JADX WARN: Code duplicated, block: B:47:0x0085  */
    /* JADX WARN: Code duplicated, block: B:48:0x0088  */
    /* JADX WARN: Code duplicated, block: B:50:0x008b  */
    /* JADX WARN: Code duplicated, block: B:51:0x008e  */
    /* JADX WARN: Code duplicated, block: B:54:0x0093  */
    /* JADX WARN: Code duplicated, block: B:56:0x0098  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object B(qx4 qx4Var, long j, yk6 yk6Var) {
        je10 je10Var;
        hw4 hw4VarA;
        Object fctVar;
        l56 l56Var;
        k56 k56Var;
        mr10 mr10Var;
        lr10 lr10Var;
        if (yk6Var instanceof je10) {
            je10Var = (je10) yk6Var;
            int i = je10Var.l;
            if ((i & Level.ALL_INT) != 0) {
                je10Var.l = i - Level.ALL_INT;
            } else {
                je10Var = new je10(this, yk6Var);
            }
        } else {
            je10Var = new je10(this, yk6Var);
        }
        Object obj = je10Var.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = je10Var.l;
        if (i2 == 0) {
            hzg.W(obj);
            hw4 hw4VarE = qx4Var.e(j);
            if (hw4VarE != null) {
                qx4Var.a(hw4VarE, true);
                try {
                    ect ectVar = gct.c;
                    lr10 lr10Var2 = hw4VarE.d;
                    hr10 hr10VarW = lr10Var2 != null ? a3j.w(lr10Var2) : null;
                    if (hr10VarW != null) {
                        try {
                            zk60 zk60Var = (zk60) this.c;
                            je10Var.h = qx4Var;
                            je10Var.i = hw4VarE;
                            je10Var.l = 1;
                            Object objG = zk60Var.g(j, hr10VarW, je10Var);
                            if (objG == vo6Var) {
                                return vo6Var;
                            }
                            obj = objG;
                            hw4VarA = hw4VarE;
                        } catch (Throwable th) {
                            th = th;
                            hw4VarA = hw4VarE;
                            ect ectVar2 = gct.c;
                            fctVar = new fct(th);
                        }
                    } else {
                        hw4VarA = hw4VarE;
                        fctVar = null;
                    }
                    ect ectVar3 = gct.c;
                } catch (Throwable th2) {
                    th = th2;
                }
                if (gct.b(fctVar) == null) {
                    l56Var = (l56) fctVar;
                } else {
                    l56Var = null;
                }
                if (l56Var instanceof k56) {
                    k56Var = (k56) l56Var;
                } else {
                    k56Var = null;
                }
                if (k56Var != null) {
                    mr10Var = k56Var.a;
                } else {
                    mr10Var = null;
                }
                lr10Var = mr10Var instanceof lr10 ? (lr10) mr10Var : null;
                if (lr10Var != null) {
                    hw4VarA = hw4.a(hw4VarA, lr10Var);
                }
                qx4Var.a(hw4VarA, false);
            }
            return Unit.a;
        }
        if (i2 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hw4VarA = je10Var.i;
        qx4Var = je10Var.h;
        try {
            hzg.W(obj);
        } catch (Throwable th3) {
            th = th3;
            ect ectVar4 = gct.c;
            fctVar = new fct(th);
        }
        fctVar = (l56) obj;
        ect ectVar5 = gct.c;
        if (gct.b(fctVar) == null) {
            l56Var = (l56) fctVar;
        } else {
            l56Var = null;
        }
        if (l56Var instanceof k56) {
            k56Var = (k56) l56Var;
        } else {
            k56Var = null;
        }
        if (k56Var != null) {
            mr10Var = k56Var.a;
        } else {
            mr10Var = null;
        }
        if (mr10Var instanceof lr10) {
        }
        if (lr10Var != null) {
            hw4VarA = hw4.a(hw4VarA, lr10Var);
        }
        qx4Var.a(hw4VarA, false);
        return Unit.a;
    }

    public d620 D() {
        String str;
        String str2;
        Long lP0;
        Long lP1;
        Long lP2;
        Long lP3;
        Integer intOrNull;
        Long lP4;
        Map mapF = ((t4w) ((aih) this.c)).f("embrace.user_session");
        if (mapF != null && (str = (String) mapF.get("emb.user_session_id")) != null && (str2 = (String) mapF.get("emb.user_session_start_ts")) != null && (lP0 = StringsKt.p0(10, str2)) != null) {
            long jLongValue = lP0.longValue();
            String str3 = (String) mapF.get("emb.user_session_number");
            if (str3 != null && (lP1 = StringsKt.p0(10, str3)) != null) {
                long jLongValue2 = lP1.longValue();
                String str4 = (String) mapF.get("emb.user_session_max_duration_seconds");
                if (str4 != null && (lP2 = StringsKt.p0(10, str4)) != null) {
                    long jLongValue3 = lP2.longValue();
                    String str5 = (String) mapF.get("emb.user_session_inactivity_timeout_seconds");
                    if (str5 != null && (lP3 = StringsKt.p0(10, str5)) != null) {
                        long jLongValue4 = lP3.longValue();
                        String str6 = (String) mapF.get("emb.user_session_part_index");
                        if (str6 != null && (intOrNull = StringsKt.toIntOrNull(str6)) != null) {
                            int iIntValue = intOrNull.intValue();
                            String str7 = (String) mapF.get("emb.user_session_last_activity_ts");
                            if (str7 != null && (lP4 = StringsKt.p0(10, str7)) != null) {
                                return new d620(jLongValue, str, jLongValue2, jLongValue3, jLongValue4, iIntValue, lP4.longValue(), Intrinsics.f(mapF.get("emb.is_background_only_part"), "1"));
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    public ServiceLoader E() {
        return ServiceLoader.load(oj6.class, (ClassLoader) this.c);
    }

    public void F(Exception exc) {
        sm30.u("MediaCodecAudioRenderer", "Audio sink error", exc);
        vd2 vd2Var = ((ipk) this.c).g2;
        Handler handler = vd2Var.a;
        if (handler != null) {
            handler.post(new sd2(vd2Var, exc, (byte) 1));
        }
    }

    public Bundle G() {
        Bundle bundle = (Bundle) this.c;
        Bundle bundle2 = new Bundle(bundle);
        for (String str : bundle.keySet()) {
            if (!str.startsWith("google.c.a.") && !str.equals("from")) {
                bundle2.remove(str);
            }
        }
        return bundle2;
    }

    public bpr H(String str, String str2) {
        Object fctVar;
        str.getClass();
        try {
            ect ectVar = gct.c;
            fctVar = M((gfx) ((t9h) this.c).b(gfx.Companion.serializer(), c.q(str, "{baseOverlaysURL}", str2, false)));
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            fctVar = new fct(th);
        }
        if (fctVar instanceof fct) {
            fctVar = null;
        }
        return (bpr) fctVar;
    }

    public boolean I(String str, long j, long j2, ErrorCode errorCode, v7a v7aVar, Map map, List list) {
        str.getClass();
        map.getClass();
        list.getClass();
        l44 l44Var = (l44) this.c;
        List<w7a> list2 = list;
        ArrayList arrayList = new ArrayList(jz4.q(10, list2));
        for (w7a w7aVar : list2) {
            w7aVar.getClass();
            arrayList.add(new nuw(w7aVar.a, w7aVar.c, w7aVar.b));
        }
        return l44Var.f(str, j, j2, v7aVar, d4a.c, false, false, map, arrayList, errorCode != null ? d8j.T(errorCode) : null);
    }

    public Object J(String str, v7a v7aVar, Map map, List list, nq2 nq2Var, Function0 function0) {
        str.getClass();
        map.getClass();
        list.getClass();
        nq2Var.getClass();
        function0.getClass();
        l44 l44Var = (l44) this.c;
        List<w7a> list2 = list;
        ArrayList<nuw> arrayList = new ArrayList(jz4.q(10, list2));
        for (w7a w7aVar : list2) {
            w7aVar.getClass();
            arrayList.add(new nuw(w7aVar.a, w7aVar.c, w7aVar.b));
        }
        s9j s9jVarI0 = x9j.i0(nq2Var);
        d4a d4aVar = d4a.c;
        d4aVar.getClass();
        s7a s7aVarB = l44Var.b(str, v7aVar, d4aVar, false, false, s9jVarI0);
        try {
            if (s7aVarB.k(null)) {
                for (Map.Entry entry : map.entrySet()) {
                    s7aVarB.q((String) entry.getKey(), (String) entry.getValue());
                }
                for (nuw nuwVar : arrayList) {
                    s7aVarB.o(nuwVar.a, Long.valueOf(nuwVar.b / 1000000), nuwVar.c);
                }
            }
            Object objInvoke = function0.invoke();
            j740.V(s7aVarB, null, null, 3);
            return objInvoke;
        } catch (Throwable th) {
            s7aVarB.m(gta.c, null);
            throw th;
        }
    }

    public void K(f8v f8vVar, Function2 function2, oav oavVar) {
        f8vVar.getClass();
        oavVar.getClass();
        ((c8v) this.c).e.put(f8vVar, new r90(function2, oavVar));
    }

    @Override // defpackage.cm9
    public void L(String str, String str2) {
        str.getClass();
        str2.getClass();
        ParkActivity parkActivity = (ParkActivity) this.c;
        int i = ParkActivity.L;
        q06.a((q06) parkActivity.G.getValue(), "ParkActivity", str, str2);
    }

    public void O() throws InterruptedException {
        ((CountDownLatch) this.c).await();
    }

    public boolean P(long j, TimeUnit timeUnit) {
        return ((CountDownLatch) this.c).await(j, timeUnit);
    }

    @Override // defpackage.hu5
    public void Q() {
        q activity = ((TrailDetailsFragment) this.c).getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    @Override // defpackage.jpk
    public void a(int i, nz6 nz6Var, long j, int i2) {
        ((MediaCodec) this.c).queueSecureInputBuffer(i, 0, nz6Var.i, j, i2);
    }

    @Override // defpackage.x3e
    public Object apply(Object obj) {
        Object objApply = ((x3e) ((ljn) this.c).d).apply(new Object[]{obj});
        cn1.d0(objApply, "The zipper returned a null value");
        return objApply;
    }

    @Override // defpackage.jpk
    public void c(int i, long j, int i2, int i3) {
        ((MediaCodec) this.c).queueInputBuffer(i, 0, i2, j, i3);
    }

    @Override // defpackage.a7v
    public void d(String str) {
        acr acrVar = (acr) this.c;
        if (str == null) {
            str = "";
        }
        acrVar.mo44trySendJP2dKIU(str);
    }

    @Override // defpackage.n4o
    public void e() {
        ((CountDownLatch) this.c).countDown();
    }

    @Override // defpackage.hu5
    public void e0() {
        q activity = ((TrailDetailsFragment) this.c).getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    @Override // defpackage.jpk
    public void f(Bundle bundle) {
        ((MediaCodec) this.c).setParameters(bundle);
    }

    @Override // defpackage.a7v
    public boolean g(String str) {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public Object h(ArrayList arrayList, ArrayList arrayList2, pau pauVar, kbu kbuVar, yk6 yk6Var) {
        x9x x9xVar;
        if (yk6Var instanceof x9x) {
            x9xVar = (x9x) yk6Var;
            int i = x9xVar.l;
            if ((i & Level.ALL_INT) != 0) {
                x9xVar.l = i - Level.ALL_INT;
            } else {
                x9xVar = new x9x(this, yk6Var);
            }
        } else {
            x9xVar = new x9x(this, yk6Var);
        }
        x9x x9xVar2 = x9xVar;
        Object objB = x9xVar2.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = x9xVar2.l;
        if (i2 == 0) {
            hzg.W(objB);
            doe doeVar = (doe) this.c;
            ArrayList arrayList3 = new ArrayList(jz4.q(10, arrayList2));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList3.add(((w9x) it.next()).b);
            }
            x9xVar2.h = arrayList;
            x9xVar2.i = arrayList2;
            x9xVar2.l = 1;
            objB = doe.b(doeVar, arrayList3, pauVar, false, kbuVar, x9xVar2);
            if (objB == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            arrayList2 = x9xVar2.i;
            arrayList = x9xVar2.h;
            hzg.W(objB);
        }
        uue uueVar = (uue) objB;
        if (uueVar != null) {
            if (uueVar instanceof tue) {
                ArrayList arrayList4 = new ArrayList(jz4.q(10, arrayList2));
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    arrayList4.add(new Integer(((w9x) it2.next()).a));
                }
                ArrayList arrayList5 = ((tyt) ((tue) uueVar).a).a;
                ArrayList arrayList6 = new ArrayList(jz4.q(10, arrayList5));
                Iterator it3 = arrayList5.iterator();
                while (it3.hasNext()) {
                    arrayList6.add(x2j.j0((cci) it3.next()));
                }
                Map mapL = sjk.l(CollectionsKt.U0(arrayList4, arrayList6));
                vei veiVarB = a.b();
                int i3 = 0;
                for (Object obj : arrayList) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        iz4.p();
                        throw null;
                    }
                    List list = (List) obj;
                    List list2 = (List) mapL.get(new Integer(i3));
                    if (list2 != null) {
                        veiVarB.add(list2);
                    }
                    veiVarB.add(list);
                    i3 = i4;
                }
                return new u9x(k(a.a(veiVarB)));
            }
            if (uueVar instanceof sue) {
                return new t9x(((sue) uueVar).a);
            }
        }
        k530.a();
        return null;
    }

    @Override // defpackage.cm9
    public void i(String str) {
        try {
            ErrorDialog errorDialog = new ErrorDialog();
            Bundle bundle = new Bundle();
            bundle.putString("ERROR_MESSAGE", str);
            errorDialog.setArguments(bundle);
            errorDialog.b0(((ParkActivity) this.c).getSupportFragmentManager(), "ErrorDialog");
        } catch (IllegalStateException e) {
            y.i("MapLayerMenuSheetFragment", "Unable to display error: " + str, e);
        }
    }

    @Override // defpackage.o33
    public /* synthetic */ void j(ict ictVar) {
        e78.R((Status) ictVar, null, (hey) this.c);
    }

    public v7a l(String str, v7a v7aVar, nq2 nq2Var) {
        str.getClass();
        nq2Var.getClass();
        return ((l44) this.c).b(str, v7aVar, d4a.c, false, false, x9j.i0(nq2Var));
    }

    public boolean n(String str) {
        String strZ = z(str);
        return "1".equals(strZ) || Boolean.parseBoolean(strZ);
    }

    @Override // defpackage.jw3
    public void onFailure(xv3 xv3Var, IOException iOException) {
        ((ouv) this.c).j(iOException);
    }

    @Override // defpackage.jw3
    public void onResponse(xv3 xv3Var, kbt kbtVar) {
        ((ouv) this.c).m(kbtVar);
    }

    @Override // defpackage.l7o
    public void onSuccess(Object obj) {
        ((CountDownLatch) this.c).countDown();
    }

    @Override // defpackage.b5o
    public void p(Exception exc) {
        ((CountDownLatch) this.c).countDown();
    }

    @Override // defpackage.hu5
    public void p0() {
        q activity = ((TrailDetailsFragment) this.c).getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    public Integer q(String str) {
        String strZ = z(str);
        if (TextUtils.isEmpty(strZ)) {
            return null;
        }
        try {
            return Integer.valueOf(Integer.parseInt(strZ));
        } catch (NumberFormatException unused) {
            Log.w("NotificationParams", "Couldn't parse value of " + N(str) + "(" + strZ + ") into an int");
            return null;
        }
    }

    public JSONArray r(String str) {
        String strZ = z(str);
        if (TextUtils.isEmpty(strZ)) {
            return null;
        }
        try {
            return new JSONArray(strZ);
        } catch (JSONException unused) {
            Log.w("NotificationParams", "Malformed JSON for key " + N(str) + ": " + strZ + ", falling back to default");
            return null;
        }
    }

    @Override // com.mapbox.maps.StylePackMetadataCallback
    public void run(Expected expected) {
        expected.getClass();
        d74 d74Var = (d74) this.c;
        if (d74Var.p() instanceof q6n) {
            Value value = (Value) expected.getValue();
            Object contents = value != null ? value.getContents() : null;
            String str = contents instanceof String ? (String) contents : null;
            ect ectVar = gct.c;
            d74Var.resumeWith(str);
        }
    }

    @Override // defpackage.yzg
    public void s() {
        mgl mglVar;
        rhs rhsVar = (rhs) this.c;
        String strR = x9j.R(rhsVar.s);
        kgt kgtVar = rhsVar.u;
        if (kgtVar == null || (mglVar = kgtVar.g) == null) {
            return;
        }
        mglVar.k(strR);
    }

    @Override // defpackage.yaz
    public v7a startSpan(String str, v7a v7aVar, Long l, nq2 nq2Var) {
        str.getClass();
        nq2Var.getClass();
        return r9j.P((l44) this.c, str, v7aVar, l, null, false, x9j.i0(nq2Var), 40);
    }

    public int[] t() {
        JSONArray jSONArrayR = r("gcm.n.light_settings");
        if (jSONArrayR == null) {
            return null;
        }
        int[] iArr = new int[3];
        try {
            if (jSONArrayR.length() != 3) {
                throw new JSONException("lightSettings don't have all three fields");
            }
            int color = Color.parseColor(jSONArrayR.optString(0));
            if (color == -16777216) {
                throw new IllegalArgumentException("Transparent color is invalid");
            }
            iArr[0] = color;
            iArr[1] = jSONArrayR.optInt(1);
            iArr[2] = jSONArrayR.optInt(2);
            return iArr;
        } catch (IllegalArgumentException e) {
            Log.w("NotificationParams", "LightSettings is invalid: " + jSONArrayR + ". " + e.getMessage() + ". Skipping setting LightSettings");
            return null;
        } catch (JSONException unused) {
            Log.w("NotificationParams", "LightSettings is invalid: " + jSONArrayR + ". Skipping setting LightSettings");
            return null;
        }
    }

    public String toString() {
        switch (this.b) {
            case 10:
                return super.toString() + "{fragment=" + ((RequestManagerFragment) this.c) + "}";
            case 11:
            default:
                return super.toString();
            case 12:
                return "ServiceLoaderComponentLoader{classLoader=" + ((ClassLoader) this.c) + "}";
        }
    }

    public Object[] u(String str) {
        JSONArray jSONArrayR = r(str.concat("_loc_args"));
        if (jSONArrayR == null) {
            return null;
        }
        int length = jSONArrayR.length();
        String[] strArr = new String[length];
        for (int i = 0; i < length; i++) {
            strArr[i] = jSONArrayR.optString(i);
        }
        return strArr;
    }

    public String v(String str) {
        return z(str.concat("_loc_key"));
    }

    public Long w() {
        String strZ = z("gcm.n.event_time");
        if (TextUtils.isEmpty(strZ)) {
            return null;
        }
        try {
            return Long.valueOf(Long.parseLong(strZ));
        } catch (NumberFormatException unused) {
            Log.w("NotificationParams", "Couldn't parse value of " + N("gcm.n.event_time") + "(" + strZ + ") into a long");
            return null;
        }
    }

    public String x(Resources resources, String str, String str2) {
        String strZ = z(str2);
        if (!TextUtils.isEmpty(strZ)) {
            return strZ;
        }
        String strV = v(str2);
        if (TextUtils.isEmpty(strV)) {
            return null;
        }
        int identifier = resources.getIdentifier(strV, "string", str);
        if (identifier == 0) {
            Log.w("NotificationParams", N(str2.concat("_loc_key")) + " resource not found: " + str2 + " Default value will be used.");
            return null;
        }
        Object[] objArrU = u(str2);
        if (objArrU == null) {
            return resources.getString(identifier);
        }
        try {
            return resources.getString(identifier, objArrU);
        } catch (MissingFormatArgumentException e) {
            Log.w("NotificationParams", "Missing format argument for " + N(str2) + ": " + Arrays.toString(objArrU) + " Default value will be used.", e);
            return null;
        }
    }

    public v7a y(String str) {
        str.getClass();
        return (s7a) ((ConcurrentHashMap) ((euw) ((l44) this.c).b).c).get(str);
    }

    public String z(String str) {
        Bundle bundle = (Bundle) this.c;
        if (!bundle.containsKey(str) && str.startsWith("gcm.n.")) {
            String strReplace = !str.startsWith("gcm.n.") ? str : str.replace("gcm.n.", "gcm.notification.");
            if (bundle.containsKey(strReplace)) {
                str = strReplace;
            }
        }
        return bundle.getString(str);
    }

    @Override // defpackage.jpk
    public void b() {
    }

    @Override // defpackage.jpk
    public void flush() {
    }

    @Override // defpackage.jpk
    public void shutdown() {
    }

    @Override // defpackage.jpk
    public void start() {
    }

    public hpk(ozq ozqVar) {
        this.b = HttpConstants.CR;
        ozqVar.getClass();
        this.c = ozqVar;
    }

    public hpk(aih aihVar) {
        this.b = (byte) 21;
        aihVar.getClass();
        this.c = aihVar;
    }

    public /* synthetic */ hpk(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    public hpk(doe doeVar) {
        this.b = (byte) 15;
        doeVar.getClass();
        this.c = doeVar;
    }

    public hpk(c2g c2gVar) {
        this.b = (byte) 6;
        this.c = new g0a(0, (byte) 1);
    }

    public hpk(Bundle bundle) {
        this.b = (byte) 3;
        if (bundle != null) {
            this.c = new Bundle(bundle);
        } else {
            k530.j("data");
            throw null;
        }
    }
}
