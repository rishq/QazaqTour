package defpackage;

import android.content.res.Configuration;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class x0a implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ x0a(Function0 function0, o7l o7lVar, dm9 dm9Var, int i) {
        this.b = (byte) 17;
        this.e = function0;
        this.f = o7lVar;
        this.d = dm9Var;
        this.c = i;
    }

    /* JADX WARN: Code duplicated, block: B:72:0x02b5 A[LOOP:0: B:58:0x026e->B:72:0x02b5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:76:0x02cd A[LOOP:3: B:74:0x02c7->B:76:0x02cd, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:95:0x02b8 A[SYNTHETIC] */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ArrayList arrayList;
        Iterator it;
        byte b = this.b;
        int i = 1;
        int i2 = this.c;
        Object obj3 = this.f;
        Object obj4 = this.e;
        Object obj5 = this.d;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                zvz.i((cpy) obj5, (Function0) obj4, (o7l) obj3, (rk5) obj, p45.i0(i2 | 1));
                break;
            case 1:
                ((Integer) obj2).intValue();
                j62.q((dk2) obj5, (vmd) obj4, (Function2) obj3, (rk5) obj, p45.i0(i2 | 1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                coj.f((yi10) obj5, (Function0) obj4, (Function0) obj3, (rk5) obj, p45.i0(i2 | 1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                hbb.m((Integer) obj5, (Function0) obj4, (o7l) obj3, (rk5) obj, p45.i0(i2 | 1));
                break;
            case 4:
                ((Integer) obj2).getClass();
                wv7.r((poh) obj5, (q3c) obj3, (Function0) obj4, (rk5) obj, p45.i0(i2 | 1));
                break;
            case 5:
                ((Integer) obj2).getClass();
                ml6.f((r3c) obj5, (acb) obj4, (vi7) obj3, (rk5) obj, p45.i0(i2 | 1));
                break;
            case 6:
                ((Integer) obj2).getClass();
                hj30.D((gfc) obj5, (Function1) obj4, (Function1) obj3, (rk5) obj, p45.i0(i2 | 1));
                break;
            case 7:
                ArrayList arrayList2 = (ArrayList) obj5;
                b96 b96Var = (b96) obj4;
                Function1 function1 = (Function1) obj3;
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    int iH = b96.h(b96Var.a);
                    ArrayList arrayList3 = new ArrayList();
                    int i3 = ((Configuration) wceVar.n(AndroidCompositionLocals_androidKt.a)).screenHeightDp >= 650 ? 3 : 1;
                    while (true) {
                        ArrayList arrayList4 = new ArrayList();
                        for (Object obj6 : arrayList2) {
                            if (!arrayList3.contains((zyc) obj6)) {
                                arrayList4.add(obj6);
                            }
                        }
                        ArrayList arrayList5 = new ArrayList();
                        int i4 = 0;
                        for (Object obj7 : arrayList4) {
                            i4 += ((zyc) obj7).b.b;
                            if (i4 < iH) {
                                arrayList5.add(obj7);
                            } else {
                                arrayList3.addAll(arrayList5);
                                if (i != i3) {
                                    i++;
                                } else {
                                    arrayList = new ArrayList(jz4.q(10, arrayList3));
                                    it = arrayList3.iterator();
                                    while (it.hasNext()) {
                                        arrayList.add(((zyc) it.next()).a);
                                    }
                                    v5g.z(i2, new vyc(arrayList), function1, wceVar, 0);
                                }
                            }
                        }
                        arrayList3.addAll(arrayList5);
                        if (i != i3) {
                            i++;
                        } else {
                            arrayList = new ArrayList(jz4.q(10, arrayList3));
                            it = arrayList3.iterator();
                            while (it.hasNext()) {
                                arrayList.add(((zyc) it.next()).a);
                            }
                            v5g.z(i2, new vyc(arrayList), function1, wceVar, 0);
                        }
                    }
                } else {
                    wceVar.w0();
                }
                break;
            case 8:
                ((Integer) obj2).getClass();
                p510.H((cm10) obj5, (Function0) obj4, (o7l) obj3, (rk5) obj, p45.i0(i2 | 1));
                break;
            case 9:
                ((Integer) obj2).getClass();
                p510.u((bm10) obj5, (Function0) obj4, (o7l) obj3, (rk5) obj, p45.i0(i2 | 1));
                break;
            case 10:
                ((Integer) obj2).getClass();
                ml6.j((z2f) obj5, (Function0) obj4, (o7l) obj3, (rk5) obj, p45.i0(i2 | 1));
                break;
            case 11:
                ((Integer) obj2).getClass();
                cb60.m((Function1) obj5, (th3) obj4, (tfg) obj3, (rk5) obj, p45.i0(i2 | 1));
                break;
            case 12:
                ((Integer) obj2).getClass();
                ml6.a((jnq) obj5, (Function0) obj4, (Function0) obj3, (rk5) obj, p45.i0(i2 | 1));
                break;
            case 13:
                ((Integer) obj2).getClass();
                ((a0t) obj5).u((i0g) obj4, (o7l) obj3, (rk5) obj, p45.i0(i2 | 1));
                break;
            case 14:
                ((Integer) obj2).getClass();
                nn1.m((rd30) obj5, (Function0) obj4, (o7l) obj3, (rk5) obj, p45.i0(i2 | 1));
                break;
            case 15:
                ((Integer) obj2).getClass();
                fos.o((l6a) obj5, (xp3) obj3, (Function0) obj4, (rk5) obj, p45.i0(i2 | 1));
                break;
            case 16:
                ((Integer) obj2).getClass();
                ((ss4) obj5).q((gh5) obj4, (gh5) obj3, (rk5) obj, p45.i0(i2 | 1));
                break;
            case 17:
                ((Integer) obj2).getClass();
                k4q.n((Function0) obj4, (o7l) obj3, (dm9) obj5, (rk5) obj, p45.i0(i2 | 1));
                break;
            case 18:
                ((Integer) obj2).getClass();
                k4q.l((tfg) obj5, (cph) obj4, (o7l) obj3, (rk5) obj, p45.i0(i2 | 1));
                break;
            case 19:
                ((Integer) obj2).getClass();
                ((elv) obj5).M(p45.i0(i2 | 1), (rk5) obj, (o7l) obj3, (Function0) obj4);
                break;
            case 20:
                ((Integer) obj2).getClass();
                d0f.i(obj5, (l8i) obj4, (Function1) obj3, (rk5) obj, p45.i0(i2 | 1));
                break;
            case 21:
                ((Integer) obj2).intValue();
                d0f.m((l8i) obj5, (y8i) obj4, (Function1) obj3, (rk5) obj, p45.i0(i2 | 1));
                break;
            case 22:
                ((Integer) obj2).intValue();
                d0f.k((l8i) obj5, (r8i) obj4, (Function1) obj3, (rk5) obj, p45.i0(i2 | 1));
                break;
            case 23:
                ((Integer) obj2).getClass();
                tb20.s((qli) obj5, (Function0) obj4, (o7l) obj3, (rk5) obj, p45.i0(i2 | 1));
                break;
            case 24:
                ((Integer) obj2).getClass();
                tb20.u((nli) obj5, (Function0) obj4, (o7l) obj3, (rk5) obj, p45.i0(i2 | 1));
                break;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                ((Integer) obj2).getClass();
                ((evg) obj5).t((x8g) obj4, (o7l) obj3, (rk5) obj, p45.i0(i2 | 1));
                break;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                ((Integer) obj2).getClass();
                zfj.B((z4r) obj5, (Function0) obj4, (o7l) obj3, (rk5) obj, p45.i0(i2 | 1));
                break;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                ((Integer) obj2).getClass();
                ((gjk) obj5).w0((x0k) obj3, (Function0) obj4, (rk5) obj, p45.i0(i2 | 1));
                break;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                ((Integer) obj2).getClass();
                wdl.c((eel) obj5, (Function0) obj4, (o7l) obj3, (rk5) obj, p45.i0(i2 | 1));
                break;
            default:
                ((Integer) obj2).intValue();
                fti.k((lwl) obj5, (Function2) obj4, (Function1) obj3, (rk5) obj, p45.i0(i2 | 1));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ x0a(Object obj, Object obj2, Function0 function0, int i, byte b) {
        this.b = b;
        this.d = obj;
        this.f = obj2;
        this.e = function0;
        this.c = i;
    }

    public /* synthetic */ x0a(ArrayList arrayList, b96 b96Var, int i, Function1 function1) {
        this.b = (byte) 7;
        this.d = arrayList;
        this.e = b96Var;
        this.c = i;
        this.f = function1;
    }

    public /* synthetic */ x0a(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.b = b;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
        this.c = i;
    }
}
