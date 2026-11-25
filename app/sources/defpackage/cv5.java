package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.alltrails.alltrails.ui.content.ListId;
import com.alltrails.alltrails.ui.list.createactivity.CreateListActivity;
import com.alltrails.alltrails.ui.recordingdetail.RecordingDetailFragment;
import com.alltrails.cmty.collab.lists.ui.ListLeaveArguments;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class cv5 implements p61, saa, ga3, two, g3j, sp00, quf {
    public /* synthetic */ cv5(Object obj) {
    }

    public static y7c a() {
        f8c f8cVar = f8c.b;
        ArrayList arrayListL = iz4.l(f8cVar);
        arrayListL.add(f8cVar);
        return new y7c(arrayListL);
    }

    public static String b(StringBuilder sb) {
        int length = sb.length();
        if (length == 0) {
            k530.f("StringBuilder must not be empty");
            return null;
        }
        int iCharAt = (sb.charAt(0) << 18) + ((length >= 2 ? sb.charAt(1) : (char) 0) << '\f') + ((length >= 3 ? sb.charAt(2) : (char) 0) << 6) + (length >= 4 ? sb.charAt(3) : (char) 0);
        char c = (char) ((iCharAt >> 16) & 255);
        char c2 = (char) ((iCharAt >> 8) & 255);
        char c3 = (char) (iCharAt & 255);
        StringBuilder sb2 = new StringBuilder(3);
        sb2.append(c);
        if (length >= 2) {
            sb2.append(c2);
        }
        if (length >= 3) {
            sb2.append(c3);
        }
        return sb2.toString();
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0098  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:43:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b9  */
    public static pbk c(b40 b40Var, Integer num) {
        boolean z;
        long j;
        long jLongValue;
        Double speedAverage;
        double dDoubleValue;
        Double calories;
        double dDoubleValue2;
        xwt xwtVar;
        if (b40Var != null) {
            x9i lineGeoStats = (num == null || (xwtVar = (xwt) CollectionsKt.W(num.intValue(), b40Var.getRoutes())) == null) ? null : xwtVar.getLineGeoStats();
            if (lineGeoStats != null) {
                double distanceTotal = lineGeoStats.getDistanceTotal();
                double elevationGain = lineGeoStats.getElevationGain();
                lineGeoStats.getElevationGainLegacy();
                return new pbk(distanceTotal, elevationGain, lineGeoStats.getElevationLoss());
            }
            cck mapSummaryStats = b40Var.getMapSummaryStats();
            if (mapSummaryStats != null) {
                Double distanceTotal2 = mapSummaryStats.getDistanceTotal();
                double dDoubleValue3 = distanceTotal2 != null ? distanceTotal2.doubleValue() : 0.0d;
                Double elevationGain2 = mapSummaryStats.getElevationGain();
                double dDoubleValue4 = elevationGain2 != null ? elevationGain2.doubleValue() : 0.0d;
                mapSummaryStats.getElevationGainLegacy();
                Double elevationLoss = mapSummaryStats.getElevationLoss();
                double dDoubleValue5 = elevationLoss != null ? elevationLoss.doubleValue() : 0.0d;
                Long timeMoving = mapSummaryStats.getTimeMoving();
                if (timeMoving == null) {
                    Long duration = mapSummaryStats.getDuration();
                    Long lValueOf = duration != null ? Long.valueOf(duration.longValue() * 60) : null;
                    if (lValueOf != null) {
                        jLongValue = lValueOf.longValue();
                    } else {
                        j = 0;
                    }
                    Long timeTotal = mapSummaryStats.getTimeTotal();
                    long jLongValue2 = timeTotal != null ? timeTotal.longValue() : 0L;
                    speedAverage = mapSummaryStats.getSpeedAverage();
                    if (speedAverage != null) {
                        dDoubleValue = speedAverage.doubleValue();
                    } else {
                        dDoubleValue = 0.0d;
                    }
                    calories = mapSummaryStats.getCalories();
                    if (calories != null) {
                        dDoubleValue2 = calories.doubleValue();
                    } else {
                        dDoubleValue2 = 0.0d;
                    }
                    return new pbk(dDoubleValue3, dDoubleValue4, dDoubleValue5, dDoubleValue, dDoubleValue2, j, jLongValue2);
                }
                jLongValue = timeMoving.longValue();
                j = jLongValue;
                Long timeTotal2 = mapSummaryStats.getTimeTotal();
                long jLongValue3 = timeTotal2 != null ? timeTotal2.longValue() : 0L;
                speedAverage = mapSummaryStats.getSpeedAverage();
                if (speedAverage != null) {
                    dDoubleValue = speedAverage.doubleValue();
                } else {
                    dDoubleValue = 0.0d;
                }
                calories = mapSummaryStats.getCalories();
                if (calories != null) {
                    dDoubleValue2 = calories.doubleValue();
                } else {
                    dDoubleValue2 = 0.0d;
                }
                return new pbk(dDoubleValue3, dDoubleValue4, dDoubleValue5, dDoubleValue, dDoubleValue2, j, jLongValue3);
            }
            if (b40Var.hasRoutesOrTracks()) {
                Iterator<abz> it = b40Var.getTracks().iterator();
                long timeMoving2 = 0;
                long timeTotal3 = 0;
                double distanceTotal3 = 0.0d;
                double elevationGain3 = 0.0d;
                boolean z2 = false;
                double calories2 = 0.0d;
                while (it.hasNext()) {
                    kci lineTimedGeoStats = it.next().getLineTimedGeoStats();
                    if (lineTimedGeoStats != null) {
                        distanceTotal3 = lineTimedGeoStats.getDistanceTotal() + distanceTotal3;
                        elevationGain3 += lineTimedGeoStats.getElevationGain();
                        lineTimedGeoStats.getElevationGainLegacy();
                        lineTimedGeoStats.getElevationLoss();
                        timeMoving2 += lineTimedGeoStats.getTimeMoving();
                        timeTotal3 = lineTimedGeoStats.getTimeTotal() + timeTotal3;
                        lineTimedGeoStats.getSpeedMax();
                        calories2 += lineTimedGeoStats.getCalories();
                        z2 = true;
                    }
                }
                double elevationLoss2 = 0.0d;
                double d = timeMoving2 > 0 ? distanceTotal3 / timeMoving2 : 0.0d;
                if (distanceTotal3 == 0.0d) {
                    Iterator<xwt> it2 = b40Var.getRoutes().iterator();
                    z = false;
                    while (it2.hasNext()) {
                        x9i lineGeoStats2 = it2.next().getLineGeoStats();
                        if (lineGeoStats2 != null) {
                            distanceTotal3 = lineGeoStats2.getDistanceTotal() + distanceTotal3;
                            elevationGain3 += lineGeoStats2.getElevationGain();
                            lineGeoStats2.getElevationGainLegacy();
                            elevationLoss2 += lineGeoStats2.getElevationLoss();
                            calories2 = calories2;
                            z = true;
                        }
                    }
                } else {
                    z = false;
                }
                double d2 = calories2;
                double d3 = distanceTotal3;
                double d4 = elevationGain3;
                double d5 = elevationLoss2;
                if (z2) {
                    return new pbk(d3, d4, d5, d, d2, timeMoving2, timeTotal3);
                }
                return z ? new pbk(d3, d4, d5) : new pbk(d3, d4, d5, d, d2, timeMoving2, timeTotal3);
            }
        }
        return null;
    }

    public static RecordingDetailFragment e(String str, String str2) {
        RecordingDetailFragment recordingDetailFragment = new RecordingDetailFragment();
        Bundle bundle = new Bundle();
        bundle.putString("tagalong_invitation_hash", str);
        bundle.putString("map_slug", str2);
        recordingDetailFragment.setArguments(bundle);
        return recordingDetailFragment;
    }

    public static Intent f(Context context, ListId listId, tt6 tt6Var, fu6 fu6Var, ck0 ck0Var, ListLeaveArguments listLeaveArguments) {
        context.getClass();
        fu6Var.getClass();
        ck0Var.getClass();
        Intent intent = new Intent(context, (Class<?>) CreateListActivity.class);
        intent.putExtra("existing list remote id key", listId != null ? Long.valueOf(listId.b) : null);
        intent.putExtra("existing list local id key", listId != null ? Long.valueOf(listId.c) : null);
        intent.putExtra("create list mode", tt6Var);
        intent.putExtra("creation screen", ck0Var);
        intent.putExtra("CreateListActivity.Keys.StartFocus", fu6Var.ordinal());
        intent.putExtra("CreateListActivity.Keys.ListLeaveArguments", listLeaveArguments);
        return intent;
    }

    public static d1t h(d1t d1tVar, boolean z) {
        d1tVar.getClass();
        return d1t.c(d1tVar, z ? y0t.Error : y0t.None, false, false, 2);
    }

    public static prt i(prt prtVar, Integer num) {
        prtVar.getClass();
        oit oitVar = prtVar.b;
        return prt.c(prtVar, oit.a(oitVar, num, Intrinsics.f(oitVar.c, num) ? oitVar.d : jaa.b, null, null, null, null, null, null, null, null, null, null, 262119), null, null, null, null, null, null, null, null, null, false, 32766);
    }

    public static prt j(prt prtVar, boolean z) {
        prtVar.getClass();
        return prt.c(prtVar, null, null, null, null, null, null, null, null, null, null, z, 16383);
    }

    @Override // defpackage.sp00
    public np00 L(c98 c98Var) {
        return j4n.b;
    }

    @Override // defpackage.ga3
    public /* synthetic */ Object apply(Object obj, Object obj2) {
        return cid.b.invoke(obj, obj2);
    }

    @Override // defpackage.p61
    public void t(Object obj) {
    }

    @Override // defpackage.saa
    public void x(waa waaVar) {
        boolean z;
        String str = waaVar.a;
        StringBuilder sb = waaVar.c;
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            z = true;
            if (!waaVar.b()) {
                break;
            }
            char cA = waaVar.a();
            if (cA >= ' ' && cA <= '?') {
                sb2.append(cA);
            } else {
                if (cA < '@' || cA > '^') {
                    u8o.F(cA);
                    throw null;
                }
                sb2.append((char) (cA - '@'));
            }
            waaVar.d++;
            if (sb2.length() >= 4) {
                sb.append(b(sb2));
                sb2.delete(0, 4);
                if (u8o.K(waaVar.d, 4, str) != 4) {
                    waaVar.e = 0;
                    break;
                }
            }
        }
        sb2.append((char) 31);
        try {
            int length = sb2.length();
            if (length == 0) {
                waaVar.e = 0;
                return;
            }
            if (length == 1) {
                waaVar.c(sb.length());
                int length2 = waaVar.f.b - sb.length();
                int length3 = (str.length() - waaVar.g) - waaVar.d;
                if (length3 > length2) {
                    waaVar.c(sb.length() + 1);
                    length2 = waaVar.f.b - sb.length();
                }
                if (length3 <= length2 && length2 <= 2) {
                    waaVar.e = 0;
                    return;
                }
            }
            if (length > 4) {
                throw new IllegalStateException("Count must not exceed 4");
            }
            int i = length - 1;
            String strB = b(sb2);
            if (waaVar.b() || i > 2) {
                z = false;
            }
            if (i <= 2) {
                waaVar.c(sb.length() + i);
                if (waaVar.f.b - sb.length() >= 3) {
                    waaVar.c(sb.length() + strB.length());
                    z = false;
                }
            }
            if (z) {
                waaVar.f = null;
                waaVar.d -= i;
            } else {
                sb.append(strB);
            }
            waaVar.e = 0;
        } catch (Throwable th) {
            waaVar.e = 0;
            throw th;
        }
    }

    public cv5() {
    }

    @Override // defpackage.quf
    public void d(bo20 bo20Var) {
    }
}
