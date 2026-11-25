package defpackage;

import android.text.format.DateFormat;
import ch.qos.logback.classic.Level;
import java.time.DayOfWeek;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002¨\u0006\u0004"}, d2 = {"Lcm00;", "Lbl20;", "La6x;", "Ljm00;", "trails-ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class cm00 extends bl20 implements a6x {
    public final /* synthetic */ b6x c;
    public final ti00 d;
    public final jp20 e;
    public final km00 f;
    public final ol00 g;
    public final tfj h;
    public final kpe i;
    public final long j;
    public final long k;
    public le8 l;
    public List m;
    public List n;
    public final gc2 o;

    public cm00(ti00 ti00Var, spu spuVar, jp20 jp20Var, km00 km00Var, ol00 ol00Var, tfj tfjVar, yif yifVar, kpe kpeVar) {
        ti00Var.getClass();
        spuVar.getClass();
        jp20Var.getClass();
        km00Var.getClass();
        ol00Var.getClass();
        tfjVar.getClass();
        yifVar.getClass();
        kpeVar.getClass();
        xfe xfeVar = xfe.b;
        this.c = new b6x(new fm00(chj.Z(xfe.c)));
        this.d = ti00Var;
        this.e = jp20Var;
        this.f = km00Var;
        this.g = ol00Var;
        this.h = tfjVar;
        this.i = kpeVar;
        Object objH = spuVar.b.h("KEY_TRAIL_REMOTE_ID");
        Continuation continuation = null;
        if (objH == null) {
            k530.f("Required value was null.");
            throw null;
        }
        long jLongValue = ((Number) objH).longValue();
        this.j = jLongValue;
        this.k = jLongValue;
        y9a y9aVar = y9a.b;
        this.m = y9aVar;
        this.n = y9aVar;
        this.o = new gc2();
        byte b = 2;
        uq50.O(new ced(ued.c(((zif) yifVar).a(xfeVar), new jnz(continuation, this, b)), new h7x((Object) this, continuation, (byte) 25), b), a930.G(this));
    }

    public static ux0 D6(em00 em00Var) {
        int i = am00.a[em00Var.ordinal()];
        if (i == 1) {
            return ux0.ByDay;
        }
        if (i == 2) {
            return ux0.ByMonth;
        }
        k530.a();
        return null;
    }

    @Override // defpackage.a6x
    /* JADX INFO: renamed from: B6, reason: merged with bridge method [inline-methods] */
    public final jm00 U4() {
        return (jm00) this.c.U4();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object C6(thj thjVar, yk6 yk6Var) {
        bm00 bm00Var;
        if (yk6Var instanceof bm00) {
            bm00Var = (bm00) yk6Var;
            int i = bm00Var.j;
            if ((i & Level.ALL_INT) != 0) {
                bm00Var.j = i - Level.ALL_INT;
            } else {
                bm00Var = new bm00(this, yk6Var);
            }
        } else {
            bm00Var = new bm00(this, yk6Var);
        }
        Object objB = bm00Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = bm00Var.j;
        if (i2 == 0) {
            hzg.W(objB);
            yh00 yh00Var = new yh00(this.k, null, null, thjVar, 14);
            bm00Var.j = 1;
            objB = this.d.b(yh00Var, bm00Var);
            if (objB == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objB);
        }
        return aij.O((xkz) objB);
    }

    public final jm00 E6(t60 t60Var, boolean z, i1r i1rVar) {
        vl00 vl00Var;
        DayOfWeek dayOfWeek;
        int i;
        ArrayList arrayList;
        dm00 dm00Var;
        ArrayList arrayList2;
        int i2;
        dm00 dm00Var2;
        char c;
        IntRange intRange;
        if (t60Var != null) {
            boolean z2 = true;
            if (t60Var.d.h) {
                if (!z) {
                    return new im00(i1rVar);
                }
                Iterator it = t60Var.m.iterator();
                do {
                    if (!it.hasNext()) {
                        vl00Var = null;
                        break;
                    }
                    b80 b80Var = (b80) it.next();
                    zl00 zl00Var = b80Var instanceof zl00 ? (zl00) b80Var : null;
                    vl00Var = zl00Var != null ? zl00Var.a : null;
                } while (vl00Var == null);
                if (vl00Var == null) {
                    tfj.h(this.h, "TrailVisitationsViewModel", d6e.i(this.j, "visitations payload is null for trailId="), null, null, null, 28);
                    return new fm00(i1rVar);
                }
                ZonedDateTime zonedDateTimeNow = ZonedDateTime.now();
                pl00 pl00Var = vl00Var.b;
                List list = vl00Var.a;
                ArrayList arrayList3 = pl00Var.c;
                zonedDateTimeNow.getClass();
                km00 km00Var = this.f;
                km00Var.getClass();
                int i3 = 21;
                if (zonedDateTimeNow.getHour() >= 21) {
                    dayOfWeek = zonedDateTimeNow.getDayOfWeek().plus(1L);
                    dayOfWeek.getClass();
                } else {
                    dayOfWeek = zonedDateTimeNow.getDayOfWeek();
                    dayOfWeek.getClass();
                }
                Iterator it2 = arrayList3.iterator();
                int i4 = 0;
                while (true) {
                    if (!it2.hasNext()) {
                        i4 = -1;
                        break;
                    }
                    if (((ql00) it2.next()).a == dayOfWeek) {
                        break;
                    }
                    i4++;
                }
                if (i4 < 0) {
                    i4 = 0;
                }
                ArrayList arrayListS0 = CollectionsKt.s0(CollectionsKt.Q(i4, arrayList3), CollectionsKt.F0(i4, arrayList3));
                this.m = arrayListS0;
                IntRange intRange2 = km00.b;
                list.getClass();
                ArrayList arrayList4 = new ArrayList(jz4.q(10, arrayListS0));
                Iterator it3 = arrayListS0.iterator();
                while (true) {
                    boolean z3 = z2;
                    if (!it3.hasNext()) {
                        ZonedDateTime zonedDateTime = zonedDateTimeNow;
                        ArrayList arrayList5 = arrayList4;
                        this.n = arrayList5;
                        List list2 = this.m;
                        le8 le8Var = this.l;
                        wl00 wl00Var = new wl00();
                        list2.getClass();
                        this.e.getClass();
                        i1rVar.getClass();
                        dm00 dm00Var3 = (dm00) CollectionsKt.W(0, arrayList5);
                        if (dm00Var3 == null) {
                            i = 63;
                            arrayList = null;
                            dm00Var3 = new dm00(0, 63, null, null);
                        } else {
                            i = 63;
                            arrayList = null;
                        }
                        ArrayList arrayList6 = vl00Var.c.c;
                        if (arrayList6.isEmpty()) {
                            dm00Var = new dm00(0, i, arrayList, arrayList);
                        } else {
                            ArrayList arrayList7 = new ArrayList(jz4.q(10, arrayList6));
                            Iterator it4 = arrayList6.iterator();
                            while (it4.hasNext()) {
                                arrayList7.add(new bpy(((Number) km00.e.get(((sl00) it4.next()).a.getValue() - 1)).intValue()));
                            }
                            ArrayList arrayList8 = new ArrayList(jz4.q(10, arrayList6));
                            Iterator it5 = arrayList6.iterator();
                            while (it5.hasNext()) {
                                float f = (float) ((sl00) it5.next()).b;
                                if (f < 0.15f) {
                                    f = 0.15f;
                                }
                                arrayList8.add(Float.valueOf(f));
                            }
                            ArrayList arrayList9 = new ArrayList(jz4.q(10, arrayList6));
                            Iterator it6 = arrayList6.iterator();
                            while (it6.hasNext()) {
                                arrayList9.add(Integer.valueOf(((sl00) it6.next()).c));
                            }
                            Iterator it7 = arrayList6.iterator();
                            int i5 = 0;
                            while (true) {
                                if (!it7.hasNext()) {
                                    i5 = -1;
                                    break;
                                }
                                if (((sl00) it7.next()).a == zonedDateTime.getMonth()) {
                                    break;
                                }
                                i5++;
                            }
                            if (i5 < 0) {
                                i5 = 0;
                            }
                            String str = (String) CollectionsKt.W(((Number) arrayList9.get(i5)).intValue(), list);
                            if (str == null) {
                                arrayList2 = arrayList9;
                                str = "";
                            } else {
                                arrayList2 = arrayList9;
                            }
                            dm00Var = new dm00(arrayList7, arrayList8, arrayList2, list, i5, str);
                        }
                        em00 em00Var = (dm00Var3.b.isEmpty() && !dm00Var.b.isEmpty()) ? em00.Month : em00.Day;
                        le8 le8VarA = jp20.a(list2, 0, le8Var);
                        hm00 hm00Var = new hm00(i1rVar, wl00Var, em00Var, le8VarA, dm00Var3, dm00Var, vl00Var.d);
                        this.l = le8VarA;
                        return hm00Var;
                    }
                    ArrayList arrayList10 = ((ql00) it3.next()).b;
                    int iD = zonedDateTimeNow.getHour() >= i3 ? intRange2.b : ixr.d(zonedDateTimeNow.getHour(), intRange2.b, intRange2.c);
                    ArrayList arrayList11 = new ArrayList();
                    for (Object obj : arrayList10) {
                        int i6 = intRange2.b;
                        int i7 = intRange2.c;
                        int i8 = ((rl00) obj).a;
                        if (i6 <= i8 && i8 <= i7) {
                            arrayList11.add(obj);
                        }
                    }
                    List<rl00> listB0 = CollectionsKt.B0(arrayList11, new lsw((byte) 14));
                    ArrayList arrayList12 = new ArrayList(jz4.q(10, listB0));
                    for (rl00 rl00Var : listB0) {
                        arrayList12.add(new tz00(Integer.valueOf(rl00Var.a), Double.valueOf(rl00Var.b), Integer.valueOf(rl00Var.c)));
                        zonedDateTimeNow = zonedDateTimeNow;
                    }
                    ZonedDateTime zonedDateTime2 = zonedDateTimeNow;
                    if (arrayList12.isEmpty()) {
                        intRange = intRange2;
                        c = '\n';
                        dm00Var2 = new dm00(0, 63, null, null);
                    } else {
                        ArrayList arrayList13 = new ArrayList(jz4.q(10, arrayList12));
                        Iterator it8 = arrayList12.iterator();
                        while (it8.hasNext()) {
                            ArrayList arrayList14 = arrayList12;
                            float fDoubleValue = (float) ((Number) ((tz00) it8.next()).c).doubleValue();
                            if (fDoubleValue < 0.15f) {
                                fDoubleValue = 0.15f;
                            }
                            arrayList13.add(Float.valueOf(fDoubleValue));
                            arrayList12 = arrayList14;
                        }
                        ArrayList arrayList15 = arrayList12;
                        ArrayList arrayList16 = new ArrayList(jz4.q(10, arrayList15));
                        Iterator it9 = arrayList15.iterator();
                        while (it9.hasNext()) {
                            int iIntValue = ((Number) ((tz00) it9.next()).b).intValue();
                            IntRange intRange3 = km00.b;
                            arrayList16.add(r2j.J(iIntValue, DateFormat.is24HourFormat(km00Var.a)));
                        }
                        ArrayList arrayList17 = new ArrayList(jz4.q(10, arrayList15));
                        Iterator it10 = arrayList15.iterator();
                        while (it10.hasNext()) {
                            arrayList17.add(Integer.valueOf(((Number) ((tz00) it10.next()).d).intValue()));
                        }
                        Iterator it11 = iz4.h(arrayList15).iterator();
                        oug ougVar = (oug) it11;
                        if (!ougVar.d) {
                            ea20.f();
                            return null;
                        }
                        hug hugVar = (hug) it11;
                        int iNextInt = hugVar.nextInt();
                        if (ougVar.d) {
                            int iAbs = Math.abs(((Number) ((tz00) arrayList15.get(iNextInt)).b).intValue() - iD);
                            int i9 = iNextInt;
                            while (true) {
                                int iNextInt2 = hugVar.nextInt();
                                int iAbs2 = Math.abs(((Number) ((tz00) arrayList15.get(iNextInt2)).b).intValue() - iD);
                                if (iAbs > iAbs2) {
                                    iAbs = iAbs2;
                                    i9 = iNextInt2;
                                }
                                if (!ougVar.d) {
                                    break;
                                }
                                intRange2 = intRange2;
                                arrayList17 = arrayList17;
                            }
                            i2 = i9;
                        } else {
                            i2 = iNextInt;
                        }
                        IntRange intRange4 = intRange2;
                        String str2 = (String) CollectionsKt.W(((Number) arrayList17.get(i2)).intValue(), list);
                        ArrayList arrayList18 = arrayList17;
                        c = '\n';
                        intRange = intRange4;
                        dm00Var2 = new dm00(arrayList16, arrayList13, arrayList18, list, i2, str2 == null ? "" : str2);
                    }
                    arrayList4.add(dm00Var2);
                    arrayList4 = arrayList4;
                    intRange2 = intRange;
                    zonedDateTimeNow = zonedDateTime2;
                    z2 = z3;
                    i3 = 21;
                }
            }
        }
        return new fm00(i1rVar);
    }

    @Override // defpackage.a6x
    public final void I4(Function1 function1) {
        this.c.I4(function1);
    }
}
