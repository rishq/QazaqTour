package defpackage;

import android.app.Activity;
import android.content.Intent;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import ch.qos.logback.classic.Level;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class pb implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ pb(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x008f  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ae  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r3v13 */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        List listS0;
        zjw zjwVarV;
        byte b = this.b;
        Float fValueOf = 0;
        lgn lgnVar = null;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((Function1) obj2).invoke((za) obj);
                return Unit.a;
            case 1:
                String str = (String) obj2;
                uhl uhlVar = (uhl) obj;
                if (!((List) uhlVar.getValue()).contains(str)) {
                    uhlVar.setValue(CollectionsKt.t0((List) uhlVar.getValue(), str));
                }
                return Unit.a;
            case 2:
                ((Activity) obj2).startActivityForResult((Intent) obj, Level.TRACE_INT);
                return Unit.a;
            case 3:
                ln1.f0((to6) obj2, null, null, new wq((ks) obj, fValueOf, (byte) 1), 3);
                return Unit.a;
            case 4:
                Boolean bool = (Boolean) ((w5x) obj).getValue();
                bool.getClass();
                ((nqw) ((ks) obj2).d).setValue(bool);
                return Unit.a;
            case 5:
                ((uhl) obj2).setValue(Integer.valueOf(((f600) obj).a));
                return Unit.a;
            case 6:
                ((Function1) obj2).invoke(new ulq(((j90) obj).c));
                return Unit.a;
            case 7:
                Function1 function1 = (Function1) obj2;
                function1.invoke(new j3m((Set) obj));
                function1.invoke(aa0.b);
                return Unit.a;
            case 8:
                d21 d21Var = (d21) obj2;
                y11 y11Var = d21Var.m;
                float fC = d21Var.d().c(obj);
                if (!Float.isNaN(fC)) {
                    d21 d21Var2 = y11Var.a;
                    d21Var2.i.h(fC);
                    d21Var2.j.h(0.0f);
                    ((nqw) d21Var.k).setValue(null);
                }
                d21Var.h(obj);
                return Unit.a;
            case 9:
                ((els) obj2).b = ((Function0) obj).invoke();
                return Unit.a;
            case 10:
                return new Pair(Float.valueOf(((fqw) obj2).g()), Float.valueOf(((fqw) obj).g()));
            case 11:
                xq1 xq1Var = (xq1) obj2;
                qlo qloVar = (qlo) obj;
                xq1Var.c.K4(qloVar);
                xq1Var.f.invoke(qloVar);
                return Unit.a;
            case 12:
                Function1 function2 = (Function1) obj2;
                tfg tfgVar = ((vy1) obj).a;
                ArrayList arrayList = new ArrayList(jz4.q(10, tfgVar));
                Iterator it = tfgVar.b.iterator();
                while (it.hasNext()) {
                    arrayList.add(new gz1(((num) it.next()).a));
                }
                function2.invoke(new lt1(arrayList));
                return Unit.a;
            case 13:
                ((uhl) obj).setValue(Boolean.FALSE);
                ((fhl) obj2).c();
                return Unit.a;
            case 14:
                ((Function1) obj2).invoke(new hf2((mm2) obj));
                return Unit.a;
            case 15:
                riy riyVar = (riy) obj2;
                uhl uhlVar2 = (uhl) obj;
                alf alfVar = (alf) uhlVar2.getValue();
                alfVar.getClass();
                riyVar.getClass();
                uhlVar2.setValue(new ykf(alfVar.getTitle(), riyVar, alfVar.a()));
                return Unit.a;
            case 16:
                qy2 qy2Var = (qy2) obj2;
                dvh dvhVar = (dvh) obj;
                qy2Var.x = qy2Var.s.a(dvhVar.b.e(), dvhVar.getLayoutDirection(), dvhVar);
                return Unit.a;
            case 17:
                ((uhl) obj).setValue((nhg) obj2);
                return Unit.a;
            case 18:
                Iterator it2 = CollectionsKt.s0((tfg) obj2, (tfg) obj).iterator();
                if (it2.hasNext()) {
                    float fMax = ((h13) it2.next()).a;
                    while (it2.hasNext()) {
                        fMax = Math.max(fMax, ((h13) it2.next()).a);
                    }
                    fValueOf = Float.valueOf(fMax);
                }
                return Float.valueOf(fValueOf != 0 ? fValueOf.floatValue() : 0.0f);
            case 19:
                m53 m53Var = (m53) obj2;
                l53 l53Var = (l53) obj;
                SensorManager sensorManager = m53Var.a;
                Sensor sensor = m53Var.c;
                if (sensor != null) {
                    sensorManager.unregisterListener(l53Var, sensor);
                }
                Sensor sensor2 = m53Var.d;
                if (sensor2 != null) {
                    sensorManager.unregisterListener(l53Var, sensor2);
                }
                Sensor sensor3 = m53Var.e;
                if (sensor3 != null) {
                    sensorManager.unregisterListener(l53Var, sensor3);
                }
                return Unit.a;
            case 20:
                vly vlyVar = (vly) obj2;
                uhl uhlVar3 = (uhl) obj;
                if (!tny.b(vlyVar.b, ((vly) uhlVar3.getValue()).b) || !Intrinsics.f(vlyVar.c, ((vly) uhlVar3.getValue()).c)) {
                    uhlVar3.setValue(vlyVar);
                }
                return Unit.a;
            case 21:
                iny inyVar = (iny) obj2;
                vf1 vf1Var = (vf1) obj;
                if (inyVar == null) {
                    return vf1Var;
                }
                SnapshotStateList snapshotStateList = inyVar.c;
                boolean zIsEmpty = snapshotStateList.isEmpty();
                vf1 vf1Var2 = inyVar.b;
                if (!zIsEmpty) {
                    eiy eiyVar = new eiy(vf1Var2);
                    int size = snapshotStateList.size();
                    for (int i = 0; i < size; i++) {
                        ((Function1) snapshotStateList.get(i)).invoke(eiyVar);
                    }
                    vf1Var2 = eiyVar.b;
                }
                inyVar.b = vf1Var2;
                return vf1Var2 == null ? vf1Var : vf1Var2;
            case 22:
                ((Function1) obj2).invoke(Long.valueOf(((uh) obj).a));
                return Unit.a;
            case 23:
                ((Function1) obj2).invoke(new q30(((wd4) obj).a()));
                return Unit.a;
            case 24:
                ((Function1) obj2).invoke(new q30(((vd4) obj).a));
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                rd4 rd4Var = (rd4) obj;
                ((Function2) obj2).invoke(rd4Var.h, rd4Var.j);
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                ((Function1) obj2).invoke(((qg4) ((tg4) obj)).e);
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                ((Function1) obj2).invoke(((wg4) obj).a);
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                Boolean bool2 = (Boolean) ((Function1) obj2).invoke((bi3) obj);
                bool2.getClass();
                return bool2;
            default:
                wce wceVar = ((am5) obj2).b;
                bkw bkwVar = wceVar.c;
                zjw zjwVarV2 = bkwVar.v();
                int i2 = 0;
                while (true) {
                    try {
                        if (i2 < bkwVar.c) {
                            if (zjwVarV2.l(i2)) {
                                Object objN = zjwVarV2.n(i2);
                                if (objN != obj) {
                                    uxs uxsVar = objN instanceof uxs ? (uxs) objN : null;
                                    if ((uxsVar != null ? ((ade) uxsVar).a : null) == obj) {
                                    }
                                }
                                lgn lgnVar2 = new lgn(null, i2);
                                zjwVarV2.c();
                                lgnVar = lgnVar2;
                                if (lgnVar != null) {
                                    int i3 = lgnVar.a;
                                    Integer num = lgnVar.b;
                                    zjwVarV = bkwVar.v();
                                    try {
                                        ArrayList arrayListZ = oy2.Z(zjwVarV, i3, num);
                                        zjwVarV.c();
                                        listS0 = CollectionsKt.s0(arrayListZ, wceVar.d0());
                                    } catch (Throwable th) {
                                        zjwVarV.c();
                                        throw th;
                                    }
                                } else {
                                    listS0 = y9a.b;
                                }
                                return new ak5(listS0, wceVar.C);
                            }
                            int[] iArr = zjwVarV2.b;
                            int i4 = i2 + 1;
                            int iD = (i4 < zjwVarV2.c ? iArr[(i4 * 5) + 4] : zjwVarV2.e) - dkw.d(i2, iArr);
                            int i5 = 0;
                            while (true) {
                                if (i5 >= iD) {
                                    i2 = i4;
                                } else {
                                    Object objH = zjwVarV2.h(i2, i5);
                                    if (objH != obj) {
                                        uxs uxsVar2 = objH instanceof uxs ? (uxs) objH : null;
                                        if ((uxsVar2 != null ? ((ade) uxsVar2).a : null) != obj) {
                                            i5++;
                                        }
                                    }
                                    lgnVar = new lgn(Integer.valueOf(i5), i2);
                                }
                            }
                        } else {
                            Unit unit = Unit.a;
                        }
                        zjwVarV2.c();
                        if (lgnVar != null) {
                            int i6 = lgnVar.a;
                            Integer num2 = lgnVar.b;
                            zjwVarV = bkwVar.v();
                            ArrayList arrayListZ2 = oy2.Z(zjwVarV, i6, num2);
                            zjwVarV.c();
                            listS0 = CollectionsKt.s0(arrayListZ2, wceVar.d0());
                        } else {
                            listS0 = y9a.b;
                        }
                        return new ak5(listS0, wceVar.C);
                    } catch (Throwable th2) {
                        zjwVarV2.c();
                        throw th2;
                    }
                }
        }
    }
}
