package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.telephony.CellInfo;
import android.telephony.CellInfoGsm;
import android.telephony.CellInfoLte;
import android.telephony.TelephonyManager;
import ch.qos.logback.classic.Level;
import com.qazaqtour.qazaqtour.sync.workmanager.liveshare.LiveShareSendMissedDataWorker;
import com.google.gson.Gson;
import java.time.Duration;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.SimpleTimeZone;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class kxi {
    public final Context a;
    public final zt9 b;
    public final sfk c;
    public final gvi d;
    public final pui e;
    public final yti f;
    public final pcz g;
    public final ivi h;
    public final to6 i;
    public final io6 j;
    public final tfj k;
    public jri l;
    public final fxi m = new fxi();
    public final xm n;

    public kxi(Context context, lri lriVar, zt9 zt9Var, sfk sfkVar, gvi gviVar, pui puiVar, yti ytiVar, pcz pczVar, ivi iviVar, to6 to6Var, io6 io6Var, tfj tfjVar) {
        this.a = context;
        this.b = zt9Var;
        this.c = sfkVar;
        this.d = gviVar;
        this.e = puiVar;
        this.f = ytiVar;
        this.g = pczVar;
        this.h = iviVar;
        this.i = to6Var;
        this.j = io6Var;
        this.k = tfjVar;
        xm xmVar = new xm();
        j4d j4dVar = lriVar.a;
        xmVar.a = (int) j4dVar.a("lifeline_monitor_min_point_count_android");
        xmVar.b = (int) j4dVar.a("lifeline_monitor_min_seconds_android");
        this.n = xmVar;
        Continuation continuation = null;
        byte b = 1;
        uq50.O(new ced(new nfd(new ucb(gviVar.g(), this, (byte) 28), zt9Var.u(), new mre(3, continuation, b)), new ixi(this, continuation, (byte) 0), (byte) 2), to6Var);
        uq50.O(new ced(oo3.r(pczVar.G), new ixi(this, continuation, b), (byte) 2), to6Var);
        ln1.f0(to6Var, null, null, new q1d(this, continuation, (byte) 16), 3);
        tfj.b(tfjVar, "LiveShareUpdater", "initialized - configuration - " + xmVar, null, 12);
    }

    public static int a(abz abzVar) {
        List<lci> lineTimedSegments = abzVar.getLineTimedSegments();
        lineTimedSegments.getClass();
        Iterator<T> it = lineTimedSegments.iterator();
        int size = 0;
        while (it.hasNext()) {
            size += ((lci) it.next()).getTrackPointLocationList().size();
        }
        return size;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0057, code lost:
    
        if (r6.g(r7, r0, r10) == r1) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(long r7, defpackage.yk6 r9, java.lang.String r10) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof defpackage.exi
            if (r0 == 0) goto L13
            r0 = r9
            exi r0 = (defpackage.exi) r0
            int r1 = r0.l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.l = r1
            goto L18
        L13:
            exi r0 = new exi
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r0.j
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.l
            r3 = 0
            pui r6 = r6.e
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L3b
            if (r2 == r5) goto L33
            if (r2 != r4) goto L2d
            defpackage.hzg.W(r9)
            goto L5a
        L2d:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r6)
            return r3
        L33:
            long r7 = r0.h
            java.lang.String r10 = r0.i
            defpackage.hzg.W(r9)
            goto L4b
        L3b:
            defpackage.hzg.W(r9)
            r0.i = r10
            r0.h = r7
            r0.l = r5
            java.lang.Object r9 = r6.c(r10, r0)
            if (r9 != r1) goto L4b
            goto L59
        L4b:
            if (r9 != 0) goto L5d
            r0.i = r3
            r0.h = r7
            r0.l = r4
            java.lang.Object r6 = r6.g(r7, r0, r10)
            if (r6 != r1) goto L5a
        L59:
            return r1
        L5a:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        L5d:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kxi.b(long, yk6, java.lang.String):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:17:0x005c  */
    public final void c(abz abzVar, boolean z) {
        s93 s93Var;
        String encodedPolyline;
        jri jriVar = this.l;
        String str = "updateLiveShareSession - " + (jriVar != null ? jriVar.g() : null);
        tfj tfjVar = this.k;
        tfj.b(tfjVar, "LiveShareUpdater", str, null, 12);
        jri jriVar2 = this.l;
        if (jriVar2 == null) {
            return;
        }
        if (abzVar == null) {
            tfj.h(tfjVar, "LiveShareUpdater", "No track provided", null, null, null, 28);
            return;
        }
        long time = new Date().getTime() / 1000;
        fxi fxiVar = this.m;
        long j = time - fxiVar.a;
        boolean z2 = fxiVar.c;
        xm xmVar = this.n;
        if (!z2) {
            if (a(abzVar) - fxiVar.b > xmVar.a) {
                tfj.c(tfjVar, "LiveShareUpdater", "updateLiveShareSession skipping update", null, 12);
                return;
            } else {
                tfj.c(tfjVar, "LiveShareUpdater", "updateLiveShareSession skipping update", null, 12);
                return;
            }
        }
        xmVar.getClass();
        if (j > 60) {
            tfj.b(tfjVar, "LiveShareUpdater", "shouldUpdateLiveShare - attempting to catch up missedUpdate", null, 12);
        } else if ((a(abzVar) - fxiVar.b > xmVar.a || j <= xmVar.b) && !z) {
            tfj.c(tfjVar, "LiveShareUpdater", "updateLiveShareSession skipping update", null, 12);
            return;
        }
        Intent intentRegisterReceiver = this.a.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"), 4);
        int i = 0;
        if (intentRegisterReceiver != null) {
            int intExtra = intentRegisterReceiver.getIntExtra("status", -1);
            s93Var = new s93((((double) intentRegisterReceiver.getIntExtra("level", -1)) / ((double) intentRegisterReceiver.getIntExtra("scale", -1))) * 100.0d, intExtra == 2 || intExtra == 5);
        } else {
            s93Var = null;
        }
        double d = s93Var != null ? s93Var.a : 0.0d;
        long time2 = new Date().getTime() / 1000;
        int iA = a(abzVar);
        List<lci> lineTimedSegments = abzVar.getLineTimedSegments();
        lineTimedSegments.getClass();
        List<lci> list = lineTimedSegments;
        ArrayList arrayList = new ArrayList(jz4.q(10, list));
        for (lci lciVar : list) {
            vtq polyline = lciVar.getPolyline();
            if (polyline == null || (encodedPolyline = polyline.getNdimensionalData()) == null) {
                List<lbz> trackPointLocationList = lciVar.getTrackPointLocationList();
                trackPointLocationList.getClass();
                encodedPolyline = nbz.toEncodedPolyline(trackPointLocationList);
            }
            arrayList.add(encodedPolyline);
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (!StringsKt.T((String) obj)) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(jz4.q(10, arrayList2));
        for (Object obj2 : arrayList2) {
            int i2 = i + 1;
            if (i < 0) {
                iz4.p();
                throw null;
            }
            arrayList3.add(new aui((String) obj2, i));
            i = i2;
        }
        fxiVar.d = iA;
        fxiVar.e = time2;
        ln1.f0(this.i, null, null, new wo1(this, jriVar2, arrayList3, d, null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x008a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object d(jri jriVar, ArrayList arrayList, double d, yk6 yk6Var) {
        jxi jxiVar;
        bxi bxiVar;
        lvi lviVar;
        Object objL;
        Double dH;
        int level;
        Long lG;
        jri jriVar2 = jriVar;
        if (yk6Var instanceof jxi) {
            jxiVar = (jxi) yk6Var;
            int i = jxiVar.l;
            if ((i & Level.ALL_INT) != 0) {
                jxiVar.l = i - Level.ALL_INT;
            } else {
                jxiVar = new jxi(this, yk6Var);
            }
        } else {
            jxiVar = new jxi(this, yk6Var);
        }
        Object obj = jxiVar.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = jxiVar.l;
        Object[] objArr = 0;
        if (i2 == 0) {
            hzg.W(obj);
            lc4 lc4Var = lc4.UNKNOWN;
            Context context = this.a;
            if (szr.n(context, "android.permission.ACCESS_FINE_LOCATION") == 0) {
                Object systemService = context.getSystemService("phone");
                systemService.getClass();
                List<CellInfo> allCellInfo = ((TelephonyManager) systemService).getAllCellInfo();
                allCellInfo.getClass();
                CellInfo cellInfo = (CellInfo) CollectionsKt.firstOrNull(allCellInfo);
                if (cellInfo == null) {
                    level = 0;
                } else if (cellInfo instanceof CellInfoGsm) {
                    level = ((CellInfoGsm) cellInfo).getCellSignalStrength().getLevel();
                } else if (cellInfo instanceof CellInfoLte) {
                    level = ((CellInfoLte) cellInfo).getCellSignalStrength().getLevel();
                } else {
                    level = 0;
                }
                kc4 kc4Var = lc4.Companion;
                Integer num = new Integer(level);
                kc4Var.getClass();
                if (num.intValue() == 1) {
                    lc4Var = lc4.POOR;
                } else if (num.intValue() == 2) {
                    lc4Var = lc4.MODERATE;
                } else if (num.intValue() == 3) {
                    lc4Var = lc4.GOOD;
                } else if (num.intValue() == 4) {
                    lc4Var = lc4.GREAT;
                }
            }
            Long lF = jriVar2.f();
            pcz pczVar = this.g;
            String strValueOf = (lF == null || (dH = pczVar.h()) == null) ? null : String.valueOf(dH.doubleValue());
            eez eezVar = pczVar.W;
            eezVar.getClass();
            int i3 = e9i.a[eezVar.ordinal()];
            if (i3 == 1) {
                bxiVar = bxi.OFF;
            } else if (i3 == 2) {
                bxiVar = bxi.RECORDING;
            } else {
                if (i3 != 3) {
                    k530.a();
                    return null;
                }
                bxiVar = bxi.PAUSED;
            }
            lviVar = new lvi(arrayList, d, strValueOf, bxiVar.getApiValue(), lc4Var.getValue());
            jxiVar.h = jriVar2;
            jxiVar.i = lviVar;
            jxiVar.l = 1;
            objL = this.d.l(jriVar2, lviVar, jxiVar);
            if (objL == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            lvi lviVar2 = jxiVar.i;
            jri jriVar3 = jxiVar.h;
            hzg.W(obj);
            objL = ((gct) obj).b;
            lviVar = lviVar2;
            jriVar2 = jriVar3;
        }
        ect ectVar = gct.c;
        boolean z = objL instanceof fct;
        tfj tfjVar = this.k;
        ivi iviVar = this.h;
        fxi fxiVar = this.m;
        if (z) {
            tfj.h(tfjVar, "LiveShareUpdater", "Error uploading liveshare progress, scheduling retry - " + this.l, gct.b(objL), null, null, 24);
            fxiVar.c = true;
            jriVar2.getClass();
            lviVar.getClass();
            ofy ofyVar = iviVar.b;
            tfj.i(ofyVar.a(), "LiveShareSendMissedData", d6e.i(jriVar2.e(), "enqueue called liveShareLocalId="), null, 12);
            String json = new Gson().toJson(new iti(jriVar2, lviVar));
            oh9 oh9Var = new oh9(LiveShareSendMissedDataWorker.class);
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            l0n l0nVar = l0n.CONNECTED;
            l0nVar.getClass();
            ((t930) oh9Var.b).j = new a96(l0nVar, false, false, false, false, -1L, -1L, CollectionsKt.Q0(linkedHashSet));
            Pair[] pairArr = {new Pair("WORKER_CLASS_KEY", "LiveShareSendMissedDataWorker"), new Pair("LiveShareDataKey", json)};
            an1 an1Var = new an1((byte) 1);
            for (int i4 = 0; i4 < 2; i4++) {
                Pair pair = pairArr[i4];
                an1Var.e(pair.c, (String) pair.b);
            }
            ((t930) oh9Var.b).e = an1Var.b();
            yy2 yy2Var = yy2.EXPONENTIAL;
            Duration durationOfDays = Duration.ofDays(1L);
            durationOfDays.getClass();
            yy2Var.getClass();
            oh9Var.a = true;
            t930 t930Var = (t930) oh9Var.b;
            t930Var.l = yy2Var;
            t930Var.d(xu9.a(durationOfDays));
            o8o o8oVarB = oh9Var.b();
            tfj.i(ofyVar.a(), "LiveShareSendMissedData", "enqueue submitting OneTimeWorkRequest", null, 12);
            ((y830) iviVar.a.get()).c("LiveShareSendMissedDataWorker", v1b.REPLACE, o8oVarB);
            return objL;
        }
        int i5 = fxiVar.d;
        long j = fxiVar.e;
        tfj.b(tfjVar, "LiveShareUpdater", "Live share data uploaded", null, 12);
        iviVar.a();
        boolean z2 = fxiVar.b == 0;
        long j2 = fxiVar.a;
        long jLongValue = 0;
        long j3 = j2 > 0 ? j - j2 : 0L;
        fxiVar.b = i5;
        fxiVar.c = false;
        fxiVar.a = j;
        if (z2) {
            jri jriVar4 = this.l;
            if (jriVar4 == null) {
                return objL;
            }
            String strI = jriVar4.i();
            SimpleTimeZone simpleTimeZone = hyg.c;
            ZonedDateTime zonedDateTimeAtZone = Instant.parse(strI).atZone(ZoneId.systemDefault());
            ZonedDateTime zonedDateTimeNow = ZonedDateTime.now();
            if (Duration.between(zonedDateTimeNow, zonedDateTimeAtZone).getSeconds() > 60) {
                String string = zonedDateTimeNow.toInstant().toString();
                string.getClass();
                jri jriVarA = jri.a(jriVar4, 0L, null, string, null, null, 495);
                tfj.b(tfjVar, "LiveShareUpdater", "Updating local live share start time to " + zonedDateTimeNow, null, 12);
                ln1.f0(this.i, null, null, new z1c(this, jriVarA, objArr == true ? 1 : 0, (byte) 28), 3);
            }
        }
        try {
            String strZ = s39.z("Lifeline_Location_Sent");
            jri jriVar5 = this.l;
            if (jriVar5 != null && (lG = jriVar5.g()) != null) {
                jLongValue = lG.longValue();
            }
            HashMap map = new HashMap();
            map.put(s39.z("lifeline_id"), String.valueOf(jLongValue));
            String strZ2 = s39.z(strZ);
            HashMap map2 = !map.isEmpty() ? new HashMap(map) : null;
            long j4 = j3 / 60;
            if (map2 == null) {
                map2 = new HashMap();
            }
            map2.put(s39.z("elapsed_minutes"), String.valueOf(j4));
            r01.d(s39.z(strZ2), map2.isEmpty() ? null : new HashMap(map2));
            return objL;
        } catch (Exception e) {
            tfj.k(tfjVar, "LiveShareUpdater", "Error logging analytics", e, null, null, 24);
            return objL;
        }
    }
}
