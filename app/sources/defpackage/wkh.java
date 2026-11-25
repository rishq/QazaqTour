package defpackage;

import android.graphics.Rect;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.constraintlayout.core.parser.CLParsingException;
import com.mapbox.maps.MapInteraction;
import com.mapbox.maps.MapboxMap;
import com.userleap.EventPayload;
import com.userleap.SprigSurveyResult;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.RandomAccess;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class wkh extends unh implements Function1 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Serializable l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wkh(uhl uhlVar, uhl uhlVar2, els elsVar, uhl uhlVar3) {
        super(1);
        this.h = (byte) 0;
        this.i = uhlVar;
        this.j = uhlVar2;
        this.l = elsVar;
        this.k = uhlVar3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v13, types: [y9a] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws CLParsingException {
        long j;
        uhl uhlVar;
        long j2;
        ?? arrayList;
        char c;
        float f;
        Rect rect;
        gwq gwqVar;
        byte b = this.h;
        Object obj2 = this.k;
        Object obj3 = this.j;
        Object obj4 = this.i;
        Serializable serializable = this.l;
        switch (b) {
            case 0:
                long jLongValue = ((Number) obj).longValue();
                uhl uhlVar2 = (uhl) obj4;
                long j3 = 0;
                long jLongValue2 = ((Number) uhlVar2.getValue()).longValue() > 0 ? jLongValue - ((Number) uhlVar2.getValue()).longValue() : 0L;
                uhlVar2.setValue(Long.valueOf(jLongValue));
                uhl uhlVar3 = (uhl) obj3;
                Object obj5 = ((els) serializable).b;
                if (obj5 == null) {
                    Intrinsics.l("partySystems");
                    throw null;
                }
                List list = (List) obj5;
                uhl uhlVar4 = (uhl) obj2;
                char c2 = '\n';
                ArrayList arrayList2 = new ArrayList(jz4.q(10, list));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    rpp rppVar = (rpp) it.next();
                    long j4 = rppVar.b;
                    nz2 nz2Var = rppVar.c;
                    m8a m8aVar = (m8a) nz2Var.d;
                    ArrayList<iq5> arrayList3 = rppVar.d;
                    qpp qppVar = rppVar.a;
                    long jCurrentTimeMillis = System.currentTimeMillis() - j4;
                    qppVar.getClass();
                    if (jCurrentTimeMillis < j3) {
                        arrayList = y9a.b;
                        uhlVar = uhlVar4;
                        j2 = jLongValue2;
                        j = j3;
                        c = c2;
                    } else {
                        long j5 = m8aVar.a;
                        if (j5 > j3) {
                            j = j3;
                            if (nz2Var.b >= j5) {
                                arrayList3.size();
                            }
                        } else {
                            j = j3;
                        }
                        float f2 = jLongValue2 / 1000.0f;
                        Rect rect2 = (Rect) uhlVar4.getValue();
                        rect2.getClass();
                        float f3 = nz2Var.c + f2;
                        nz2Var.c = f3;
                        Rect rect3 = rect2;
                        long j6 = m8aVar.a;
                        float f4 = j6;
                        float f5 = f4 / 1000.0f;
                        float f6 = nz2Var.b;
                        if (f6 == 0.0f && f2 > f5) {
                            nz2Var.c = f5;
                            f3 = f5;
                        }
                        RandomAccess randomAccess = y9a.b;
                        float f7 = 0.0f;
                        float f8 = m8aVar.b;
                        if (f3 < f8 || (j6 != j && f6 >= f4)) {
                            uhlVar = uhlVar4;
                            j2 = jLongValue2;
                        } else {
                            IntRange intRange = new IntRange(1, (int) (f3 / f8), 1);
                            ArrayList arrayList4 = new ArrayList(jz4.q(10, intRange));
                            Iterator it2 = intRange.iterator();
                            while (((oug) it2).d) {
                                ((hug) it2).nextInt();
                                List list2 = qppVar.a;
                                hwt hwtVar = qppVar.e;
                                Random random = (Random) nz2Var.e;
                                ehw ehwVar = (ehw) list2.get(random.nextInt(list2.size()));
                                iaj iajVar = qppVar.d;
                                Iterator it3 = it2;
                                if (iajVar instanceof gwq) {
                                    gwq gwqVar2 = (gwq) iajVar;
                                    gwqVar = new gwq(gwqVar2.b, gwqVar2.c);
                                } else {
                                    if (!(iajVar instanceof hwq)) {
                                        k530.a();
                                        return null;
                                    }
                                    gwqVar = new gwq(rect3.width() * 0.5f, ((float) ((hwq) iajVar).b) * rect3.height());
                                }
                                fd20 fd20Var = new fd20(gwqVar.b, gwqVar.c);
                                float f9 = ehwVar.a * nz2Var.a;
                                float f10 = ehwVar.b;
                                float fNextFloat = (random.nextFloat() * 0.2f * f10) + f10;
                                List list3 = qppVar.c;
                                qwv qwvVar = (qwv) list3.get(random.nextInt(list3.size()));
                                List list4 = qppVar.b;
                                int iIntValue = ((Number) list4.get(random.nextInt(list4.size()))).intValue();
                                float fNextFloat2 = (random.nextFloat() * 30.0f) + 0.0f;
                                double radians = Math.toRadians((random.nextDouble() * 360.0d) - 180.0d);
                                arrayList4.add(new iq5(fd20Var, iIntValue, f9, fNextFloat, qwvVar, new fd20(((float) Math.cos(radians)) * fNextFloat2, fNextFloat2 * ((float) Math.sin(radians))), nz2Var.s(hwtVar) * 1.5f, nz2Var.s(hwtVar) * 8.0f, nz2Var.a));
                                it2 = it3;
                                uhlVar4 = uhlVar4;
                                jLongValue2 = jLongValue2;
                            }
                            uhlVar = uhlVar4;
                            j2 = jLongValue2;
                            nz2Var.c %= m8aVar.b;
                            randomAccess = arrayList4;
                        }
                        nz2Var.b = (f2 * 1000.0f) + nz2Var.b;
                        arrayList3.addAll((Collection) randomAccess);
                        for (iq5 iq5Var : arrayList3) {
                            iq5Var.getClass();
                            fd20 fd20Var2 = iq5Var.n;
                            fd20 fd20Var3 = iq5Var.g;
                            float f11 = 1.0f / iq5Var.d;
                            fd20Var3.a = (fd20Var2.a * f11) + fd20Var3.a;
                            fd20Var3.b = (fd20Var2.b * f11) + fd20Var3.b;
                            float f12 = iq5Var.c;
                            fd20 fd20Var4 = iq5Var.h;
                            fd20 fd20Var5 = iq5Var.a;
                            if (fd20Var5.b > rect3.height()) {
                                iq5Var.o = 0;
                                rect = rect3;
                                f = f7;
                            } else {
                                float f13 = fd20Var4.a + fd20Var3.a;
                                float f14 = fd20Var4.b + fd20Var3.b;
                                float f15 = f13 * 0.9f;
                                fd20Var4.a = f15;
                                float f16 = f14 * 0.9f;
                                fd20Var4.b = f16;
                                float f17 = f2 * 60.0f * iq5Var.k;
                                fd20Var5.a = (f15 * f17) + fd20Var5.a;
                                fd20Var5.b = (f16 * f17) + fd20Var5.b;
                                long j7 = iq5Var.f - ((long) (f2 * 1000.0f));
                                iq5Var.f = j7;
                                if (j7 <= j) {
                                    int i = iq5Var.o - ((int) ((5.0f * f2) * 60.0f));
                                    iq5Var.o = i >= 0 ? i : 0;
                                }
                                float fA = h18.a(iq5Var.j, f2, 60.0f, iq5Var.l);
                                iq5Var.l = fA;
                                if (fA >= 360.0f) {
                                    f = f7;
                                    iq5Var.l = f;
                                } else {
                                    f = f7;
                                }
                                float fAbs = iq5Var.m - ((Math.abs(iq5Var.i) * f2) * 60.0f);
                                iq5Var.m = fAbs;
                                if (fAbs < f) {
                                    iq5Var.m = f12;
                                    fAbs = f12;
                                }
                                iq5Var.p = Math.abs((fAbs / f12) - 0.5f) * 2.0f;
                                iq5Var.q = (iq5Var.o << 24) | (iq5Var.b & 16777215);
                                rect = rect3;
                                iq5Var.r = rect.contains((int) fd20Var5.a, (int) fd20Var5.b);
                            }
                            f7 = f;
                            rect3 = rect;
                        }
                        oz4.A(arrayList3, zoa.I);
                        ArrayList<iq5> arrayList5 = new ArrayList();
                        for (Object obj6 : arrayList3) {
                            if (((iq5) obj6).r) {
                                arrayList5.add(obj6);
                            }
                        }
                        c = '\n';
                        arrayList = new ArrayList(jz4.q(10, arrayList5));
                        for (iq5 iq5Var2 : arrayList5) {
                            iq5Var2.getClass();
                            fd20 fd20Var6 = iq5Var2.a;
                            float f18 = fd20Var6.a;
                            float f19 = fd20Var6.b;
                            float f20 = iq5Var2.c;
                            arrayList.add(new lpp(f18, f19, f20, f20, iq5Var2.q, iq5Var2.l, iq5Var2.p, iq5Var2.e, iq5Var2.o));
                        }
                    }
                    arrayList2.add(arrayList);
                    c2 = c;
                    j3 = j;
                    it = it;
                    uhlVar4 = uhlVar;
                    jLongValue2 = j2;
                }
                uhlVar3.setValue(jz4.r(arrayList2));
                return Unit.a;
            case 1:
                ((gj9) obj).getClass();
                SnapshotStateList snapshotStateList = (SnapshotStateList) obj3;
                MapboxMap mapboxMap = (MapboxMap) obj2;
                String str = (String) serializable;
                Iterator it4 = ((vsh) obj4).b.iterator();
                while (it4.hasNext()) {
                    snapshotStateList.add(mapboxMap.addInteraction((MapInteraction) ((Function1) it4.next()).invoke(str)));
                }
                return new j83(snapshotStateList, (byte) 1);
            default:
                SprigSurveyResult sprigSurveyResult = (SprigSurveyResult) obj;
                w04 w04Var = (w04) serializable;
                sprigSurveyResult.getClass();
                try {
                    zk30 zk30Var = zk30.b;
                    zk30Var.getClass();
                    zk30.s().removeCallbacks((ovx) obj4);
                    zk30Var.a((EventPayload) obj3, (WeakReference) obj2, sprigSurveyResult);
                    return Unit.a;
                } finally {
                    w04Var.invoke();
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wkh(byte b, Serializable serializable, Object obj, Object obj2, Object obj3) {
        super(1);
        this.h = b;
        this.i = obj;
        this.j = obj2;
        this.k = obj3;
        this.l = serializable;
    }
}
