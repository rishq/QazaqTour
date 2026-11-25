package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import android.util.Range;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class lcx {
    public static final er2 a;
    public static final bqj b;
    public static final bqj c;

    static {
        Class cls = Long.TYPE;
        cls.getClass();
        a = new er2("camera2.streamSpec.streamUseCase", cls, null);
        bqj bqjVar = new bqj();
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            oq10 oq10Var = oq10.PREVIEW;
            oq10 oq10Var2 = oq10.METERING_REPEATING;
            oq10 oq10Var3 = oq10.IMAGE_ANALYSIS;
            bqjVar.put(4L, w52.a0(new oq10[]{oq10Var, oq10Var2, oq10Var3}));
            bqjVar.put(1L, w52.a0(new oq10[]{oq10Var, oq10Var2, oq10Var3}));
            bqjVar.put(2L, luv.b(oq10.IMAGE_CAPTURE));
            bqjVar.put(3L, luv.b(oq10.VIDEO_CAPTURE));
        }
        b = bqjVar.b();
        bqj bqjVar2 = new bqj();
        if (i >= 33) {
            oq10 oq10Var4 = oq10.PREVIEW;
            oq10 oq10Var5 = oq10.IMAGE_CAPTURE;
            oq10 oq10Var6 = oq10.VIDEO_CAPTURE;
            bqjVar2.put(4L, w52.a0(new oq10[]{oq10Var4, oq10Var5, oq10Var6}));
            bqjVar2.put(3L, w52.a0(new oq10[]{oq10Var4, oq10Var6}));
        }
        c = bqjVar2.b();
    }

    public static final boolean a(g24 g24Var, List list) {
        long[] jArr;
        g24Var.getClass();
        if (Build.VERSION.SDK_INT >= 33 && (jArr = (long[]) g24Var.a(CameraCharacteristics.SCALER_AVAILABLE_STREAM_USE_CASES)) != null && jArr.length != 0) {
            HashSet hashSet = new HashSet();
            for (long j : jArr) {
                hashSet.add(Long.valueOf(j));
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (!hashSet.contains(Long.valueOf(((itx) it.next()).c.getValue()))) {
                }
            }
            return true;
        }
        return false;
    }

    public static d04 b(lq5 lq5Var, Long l) {
        er2 er2Var = a;
        if (lq5Var.e(er2Var) && Intrinsics.f(lq5Var.g(er2Var), l)) {
            return null;
        }
        zgl zglVarK = zgl.k(lq5Var);
        zglVarK.n(er2Var, l);
        return new d04(zglVarK, (byte) 11);
    }

    public static boolean c(oq10 oq10Var, long j, List list) {
        if (Build.VERSION.SDK_INT < 33) {
            return false;
        }
        if (oq10Var != oq10.STREAM_SHARING) {
            Long lValueOf = Long.valueOf(j);
            bqj bqjVar = b;
            if (!bqjVar.containsKey(lValueOf)) {
                return false;
            }
            Object obj = bqjVar.get(Long.valueOf(j));
            obj.getClass();
            return ((Set) obj).contains(oq10Var);
        }
        Long lValueOf2 = Long.valueOf(j);
        bqj bqjVar2 = c;
        if (!bqjVar2.containsKey(lValueOf2)) {
            return false;
        }
        Object obj2 = bqjVar2.get(Long.valueOf(j));
        obj2.getClass();
        Set set = (Set) obj2;
        if (list.size() != set.size()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (!set.contains((oq10) it.next())) {
                return false;
            }
        }
        return true;
    }

    public static final boolean d(g24 g24Var) {
        long[] jArr;
        g24Var.getClass();
        return (Build.VERSION.SDK_INT < 33 || (jArr = (long[]) g24Var.a(CameraCharacteristics.SCALER_AVAILABLE_STREAM_USE_CASES)) == null || jArr.length == 0) ? false : true;
    }

    public static boolean e(lq5 lq5Var, oq10 oq10Var) {
        Object objB = lq5Var.b(mq10.e1, Boolean.FALSE);
        objB.getClass();
        if (((Boolean) objB).booleanValue()) {
            return false;
        }
        er2 er2Var = ebg.c;
        if (!lq5Var.e(er2Var)) {
            return false;
        }
        Object objG = lq5Var.g(er2Var);
        objG.getClass();
        return iyi.w(oq10Var, ((Number) objG).intValue()) == 5;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0097  */
    public static final boolean f(g24 g24Var, ArrayList arrayList, HashMap map, HashMap map2) {
        boolean z;
        boolean z2;
        g24Var.getClass();
        if (Build.VERSION.SDK_INT >= 33) {
            ArrayList<mq10> arrayList2 = new ArrayList(map.keySet());
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((uq2) it.next()).f.getClass();
            }
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                Object obj = map.get((mq10) it2.next());
                obj.getClass();
                ((ev2) obj).f.getClass();
            }
            long[] jArr = (long[]) g24Var.a(CameraCharacteristics.SCALER_AVAILABLE_STREAM_USE_CASES);
            if (jArr != null && jArr.length != 0) {
                HashSet hashSet = new HashSet();
                for (long j : jArr) {
                    hashSet.add(Long.valueOf(j));
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                Iterator it3 = arrayList.iterator();
                if (it3.hasNext()) {
                    uq2 uq2Var = (uq2) it3.next();
                    lq5 lq5Var = uq2Var.f;
                    lq5Var.getClass();
                    er2 er2Var = d04.f;
                    if (lq5Var.e(er2Var)) {
                        lq5 lq5Var2 = uq2Var.f;
                        lq5Var2.getClass();
                        Object objG = lq5Var2.g(er2Var);
                        objG.getClass();
                        if (((Number) objG).longValue() == 0) {
                            z = false;
                            z2 = true;
                        } else {
                            z2 = false;
                            z = true;
                        }
                    } else {
                        z = false;
                        z2 = true;
                    }
                } else {
                    z = false;
                    z2 = false;
                }
                for (mq10 mq10Var : arrayList2) {
                    er2 er2Var2 = d04.f;
                    if (mq10Var.e(er2Var2)) {
                        Object objG2 = mq10Var.g(er2Var2);
                        objG2.getClass();
                        long jLongValue = ((Number) objG2).longValue();
                        if (jLongValue != 0) {
                            if (z2) {
                                k530.l("Either all use cases must have non-default stream use case assigned or none should have it");
                                return false;
                            }
                            linkedHashSet.add(Long.valueOf(jLongValue));
                            z = true;
                        } else if (z) {
                            k530.l("Either all use cases must have non-default stream use case assigned or none should have it");
                            return false;
                        }
                    } else if (z) {
                        k530.l("Either all use cases must have non-default stream use case assigned or none should have it");
                        return false;
                    }
                    z2 = true;
                }
                if (!z2) {
                    Iterator it4 = linkedHashSet.iterator();
                    while (it4.hasNext()) {
                        if (!hashSet.contains(Long.valueOf(((Number) it4.next()).longValue()))) {
                        }
                    }
                    Iterator it5 = arrayList.iterator();
                    while (it5.hasNext()) {
                        uq2 uq2Var2 = (uq2) it5.next();
                        lq5 lq5Var3 = uq2Var2.f;
                        lq5Var3.getClass();
                        d04 d04VarB = b(lq5Var3, (Long) lq5Var3.g(d04.f));
                        if (d04VarB != null) {
                            ov9 ov9VarA = ev2.a(uq2Var2.c);
                            ov9VarA.f = Integer.valueOf(uq2Var2.g);
                            Range range = uq2Var2.h;
                            if (range == null) {
                                k530.j("Null expectedFrameRateRange");
                                return false;
                            }
                            ov9VarA.g = range;
                            cx9 cx9Var = uq2Var2.d;
                            if (cx9Var == null) {
                                k530.j("Null dynamicRange");
                                return false;
                            }
                            ov9VarA.d = cx9Var;
                            ov9VarA.h = d04VarB;
                            map2.put(uq2Var2, ov9VarA.c());
                        }
                    }
                    for (mq10 mq10Var2 : arrayList2) {
                        ev2 ev2Var = (ev2) map.get(mq10Var2);
                        ev2Var.getClass();
                        lq5 lq5Var4 = ev2Var.f;
                        lq5Var4.getClass();
                        d04 d04VarB2 = b(lq5Var4, (Long) lq5Var4.g(d04.f));
                        if (d04VarB2 != null) {
                            ov9 ov9VarB = ev2Var.b();
                            ov9VarB.h = d04VarB2;
                            map.put(mq10Var2, ov9VarB.c());
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }
}
