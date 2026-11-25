package defpackage;

import ch.qos.logback.classic.Level;
import com.mapbox.common.location.Location;
import com.mapbox.geojson.Point;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class cp7 implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ add c;

    public cp7(add addVar, y89 y89Var) {
        this.b = (byte) 24;
        this.c = addVar;
    }

    /* JADX WARN: Code duplicated, block: B:107:0x0192  */
    /* JADX WARN: Code duplicated, block: B:134:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:156:0x022a  */
    /* JADX WARN: Code duplicated, block: B:172:0x0272  */
    /* JADX WARN: Code duplicated, block: B:194:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:210:0x030e  */
    /* JADX WARN: Code duplicated, block: B:229:0x0350  */
    /* JADX WARN: Code duplicated, block: B:239:0x038c  */
    /* JADX WARN: Code duplicated, block: B:250:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:25:0x0067  */
    /* JADX WARN: Code duplicated, block: B:266:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:294:0x047c  */
    /* JADX WARN: Code duplicated, block: B:310:0x04bf  */
    /* JADX WARN: Code duplicated, block: B:341:0x0522  */
    /* JADX WARN: Code duplicated, block: B:365:0x0577  */
    /* JADX WARN: Code duplicated, block: B:381:0x05bd  */
    /* JADX WARN: Code duplicated, block: B:397:0x05fa  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:422:0x0659  */
    /* JADX WARN: Code duplicated, block: B:449:0x06c2  */
    /* JADX WARN: Code duplicated, block: B:465:0x070a  */
    /* JADX WARN: Code duplicated, block: B:481:0x074c  */
    /* JADX WARN: Code duplicated, block: B:500:0x0796  */
    /* JADX WARN: Code duplicated, block: B:516:0x07d3  */
    /* JADX WARN: Code duplicated, block: B:535:0x0817  */
    /* JADX WARN: Code duplicated, block: B:553:0x085c  */
    /* JADX WARN: Code duplicated, block: B:569:0x0899  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:587:0x08d8  */
    /* JADX WARN: Code duplicated, block: B:76:0x0133  */
    /* JADX WARN: Code duplicated, block: B:9:0x0028  */
    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) throws Throwable {
        bp7 bp7Var;
        qp7 qp7Var;
        vp7 vp7Var;
        bq7 bq7Var;
        gq7 gq7Var;
        iq7 iq7Var;
        kq7 kq7Var;
        mq7 mq7Var;
        oq7 oq7Var;
        qq7 qq7Var;
        sq7 sq7Var;
        uq7 uq7Var;
        wq7 wq7Var;
        rv7 rv7Var;
        r98 r98Var;
        kg8 kg8Var;
        mg8 mg8Var;
        og8 og8Var;
        uo8 uo8Var;
        Point pointFromLngLat;
        xo8 xo8Var;
        qe9 qe9Var;
        uj9 uj9Var;
        mm9 mm9Var;
        h1a h1aVar;
        j2a j2aVar;
        l2a l2aVar;
        mx10 mx10Var;
        o5a o5aVar;
        gcb gcbVar;
        icb icbVar;
        kcb kcbVar;
        byte b = this.b;
        boolean z = false;
        add addVar = this.c;
        boolean z2 = true;
        Object obj2 = null;
        switch (b) {
            case 0:
                if (continuation instanceof bp7) {
                    bp7Var = (bp7) continuation;
                    int i = bp7Var.i;
                    if ((i & Level.ALL_INT) != 0) {
                        bp7Var.i = i - Level.ALL_INT;
                    } else {
                        bp7Var = new bp7(this, continuation);
                    }
                } else {
                    bp7Var = new bp7(this, continuation);
                }
                Object obj3 = bp7Var.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = bp7Var.i;
                if (i2 == 0) {
                    hzg.W(obj3);
                    Integer num = new Integer(((br7) obj).b);
                    bp7Var.i = 1;
                    if (addVar.emit(num, bp7Var) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (i2 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj3);
                }
                return Unit.a;
            case 1:
                if (continuation instanceof qp7) {
                    qp7Var = (qp7) continuation;
                    int i3 = qp7Var.i;
                    if ((i3 & Level.ALL_INT) != 0) {
                        qp7Var.i = i3 - Level.ALL_INT;
                    } else {
                        qp7Var = new qp7(this, continuation);
                    }
                } else {
                    qp7Var = new qp7(this, continuation);
                }
                Object obj4 = qp7Var.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = qp7Var.i;
                if (i4 == 0) {
                    hzg.W(obj4);
                    if (((lhc) obj) == lhc.EndPreviewShowUpsell) {
                        qp7Var.i = 1;
                        if (addVar.emit(obj, qp7Var) == vo6Var2) {
                            return vo6Var2;
                        }
                    }
                } else {
                    if (i4 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj4);
                }
                return Unit.a;
            case 2:
                if (continuation instanceof vp7) {
                    vp7Var = (vp7) continuation;
                    int i5 = vp7Var.i;
                    if ((i5 & Level.ALL_INT) != 0) {
                        vp7Var.i = i5 - Level.ALL_INT;
                    } else {
                        vp7Var = new vp7(this, continuation);
                    }
                } else {
                    vp7Var = new vp7(this, continuation);
                }
                Object obj5 = vp7Var.h;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                int i6 = vp7Var.i;
                if (i6 == 0) {
                    hzg.W(obj5);
                    Boolean bool = Boolean.TRUE;
                    vp7Var.i = 1;
                    if (addVar.emit(bool, vp7Var) == vo6Var3) {
                        return vo6Var3;
                    }
                } else {
                    if (i6 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj5);
                }
                return Unit.a;
            case 3:
                if (continuation instanceof bq7) {
                    bq7Var = (bq7) continuation;
                    int i7 = bq7Var.i;
                    if ((i7 & Level.ALL_INT) != 0) {
                        bq7Var.i = i7 - Level.ALL_INT;
                    } else {
                        bq7Var = new bq7(this, continuation);
                    }
                } else {
                    bq7Var = new bq7(this, continuation);
                }
                Object obj6 = bq7Var.h;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                int i8 = bq7Var.i;
                if (i8 == 0) {
                    hzg.W(obj6);
                    if (!z1o.d(((z1o) obj).a, 0L)) {
                        bq7Var.i = 1;
                        if (addVar.emit(obj, bq7Var) == vo6Var4) {
                            return vo6Var4;
                        }
                    }
                } else {
                    if (i8 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj6);
                }
                return Unit.a;
            case 4:
                if (continuation instanceof gq7) {
                    gq7Var = (gq7) continuation;
                    int i9 = gq7Var.i;
                    if ((i9 & Level.ALL_INT) != 0) {
                        gq7Var.i = i9 - Level.ALL_INT;
                    } else {
                        gq7Var = new gq7(this, continuation);
                    }
                } else {
                    gq7Var = new gq7(this, continuation);
                }
                Object obj7 = gq7Var.h;
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                int i10 = gq7Var.i;
                if (i10 == 0) {
                    hzg.W(obj7);
                    Boolean boolValueOf = Boolean.valueOf(((bfl) obj).b != null);
                    gq7Var.i = 1;
                    if (addVar.emit(boolValueOf, gq7Var) == vo6Var5) {
                        return vo6Var5;
                    }
                } else {
                    if (i10 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj7);
                }
                return Unit.a;
            case 5:
                if (continuation instanceof iq7) {
                    iq7Var = (iq7) continuation;
                    int i11 = iq7Var.i;
                    if ((i11 & Level.ALL_INT) != 0) {
                        iq7Var.i = i11 - Level.ALL_INT;
                    } else {
                        iq7Var = new iq7(this, continuation);
                    }
                } else {
                    iq7Var = new iq7(this, continuation);
                }
                Object obj8 = iq7Var.h;
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                int i12 = iq7Var.i;
                if (i12 == 0) {
                    hzg.W(obj8);
                    qj7 qj7Var = ((rj7) obj).c;
                    iq7Var.i = 1;
                    if (addVar.emit(qj7Var, iq7Var) == vo6Var6) {
                        return vo6Var6;
                    }
                } else {
                    if (i12 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj8);
                }
                return Unit.a;
            case 6:
                if (continuation instanceof kq7) {
                    kq7Var = (kq7) continuation;
                    int i13 = kq7Var.i;
                    if ((i13 & Level.ALL_INT) != 0) {
                        kq7Var.i = i13 - Level.ALL_INT;
                    } else {
                        kq7Var = new kq7(this, continuation);
                    }
                } else {
                    kq7Var = new kq7(this, continuation);
                }
                Object obj9 = kq7Var.h;
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                int i14 = kq7Var.i;
                if (i14 == 0) {
                    hzg.W(obj9);
                    Boolean boolValueOf2 = Boolean.valueOf(((br7) obj).a.b.size() > 1);
                    kq7Var.i = 1;
                    if (addVar.emit(boolValueOf2, kq7Var) == vo6Var7) {
                        return vo6Var7;
                    }
                } else {
                    if (i14 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj9);
                }
                return Unit.a;
            case 7:
                if (continuation instanceof mq7) {
                    mq7Var = (mq7) continuation;
                    int i15 = mq7Var.i;
                    if ((i15 & Level.ALL_INT) != 0) {
                        mq7Var.i = i15 - Level.ALL_INT;
                    } else {
                        mq7Var = new mq7(this, continuation);
                    }
                } else {
                    mq7Var = new mq7(this, continuation);
                }
                Object obj10 = mq7Var.h;
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                int i16 = mq7Var.i;
                if (i16 == 0) {
                    hzg.W(obj10);
                    zel zelVar = new zel(((bfl) obj).d, z2);
                    mq7Var.i = 1;
                    if (addVar.emit(zelVar, mq7Var) == vo6Var8) {
                        return vo6Var8;
                    }
                } else {
                    if (i16 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj10);
                }
                return Unit.a;
            case 8:
                if (continuation instanceof oq7) {
                    oq7Var = (oq7) continuation;
                    int i17 = oq7Var.i;
                    if ((i17 & Level.ALL_INT) != 0) {
                        oq7Var.i = i17 - Level.ALL_INT;
                    } else {
                        oq7Var = new oq7(this, continuation);
                    }
                } else {
                    oq7Var = new oq7(this, continuation);
                }
                Object obj11 = oq7Var.h;
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                int i18 = oq7Var.i;
                if (i18 == 0) {
                    hzg.W(obj11);
                    Boolean boolValueOf3 = Boolean.valueOf(!((br7) obj).a.b.isEmpty());
                    oq7Var.i = 1;
                    if (addVar.emit(boolValueOf3, oq7Var) == vo6Var9) {
                        return vo6Var9;
                    }
                } else {
                    if (i18 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj11);
                }
                return Unit.a;
            case 9:
                if (continuation instanceof qq7) {
                    qq7Var = (qq7) continuation;
                    int i19 = qq7Var.i;
                    if ((i19 & Level.ALL_INT) != 0) {
                        qq7Var.i = i19 - Level.ALL_INT;
                    } else {
                        qq7Var = new qq7(this, continuation);
                    }
                } else {
                    qq7Var = new qq7(this, continuation);
                }
                Object obj12 = qq7Var.h;
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                int i20 = qq7Var.i;
                if (i20 == 0) {
                    hzg.W(obj12);
                    tfg tfgVar = ((bfl) obj).c;
                    if (tfgVar == null || !tfgVar.b.isEmpty()) {
                        Iterator it = tfgVar.b.iterator();
                        while (it.hasNext()) {
                            if (!((r0u) it.next()).d.isEmpty()) {
                                z = true;
                            }
                        }
                    }
                    Boolean boolValueOf4 = Boolean.valueOf(z);
                    qq7Var.i = 1;
                    if (addVar.emit(boolValueOf4, qq7Var) == vo6Var10) {
                        return vo6Var10;
                    }
                } else {
                    if (i20 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj12);
                }
                return Unit.a;
            case 10:
                if (continuation instanceof sq7) {
                    sq7Var = (sq7) continuation;
                    int i21 = sq7Var.i;
                    if ((i21 & Level.ALL_INT) != 0) {
                        sq7Var.i = i21 - Level.ALL_INT;
                    } else {
                        sq7Var = new sq7(this, continuation);
                    }
                } else {
                    sq7Var = new sq7(this, continuation);
                }
                Object obj13 = sq7Var.h;
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                int i22 = sq7Var.i;
                if (i22 == 0) {
                    hzg.W(obj13);
                    List list = ((qv20) obj).a.b;
                    if (!list.isEmpty()) {
                        Iterator it2 = list.iterator();
                        while (it2.hasNext()) {
                            if (!((h50) it2.next()).q) {
                                z = true;
                            }
                        }
                    }
                    Boolean boolValueOf5 = Boolean.valueOf(z);
                    sq7Var.i = 1;
                    if (addVar.emit(boolValueOf5, sq7Var) == vo6Var11) {
                        return vo6Var11;
                    }
                } else {
                    if (i22 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj13);
                }
                return Unit.a;
            case 11:
                if (continuation instanceof uq7) {
                    uq7Var = (uq7) continuation;
                    int i23 = uq7Var.i;
                    if ((i23 & Level.ALL_INT) != 0) {
                        uq7Var.i = i23 - Level.ALL_INT;
                    } else {
                        uq7Var = new uq7(this, continuation);
                    }
                } else {
                    uq7Var = new uq7(this, continuation);
                }
                Object obj14 = uq7Var.h;
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                int i24 = uq7Var.i;
                if (i24 == 0) {
                    hzg.W(obj14);
                    q0u q0uVar = ((bfl) obj).b;
                    uq7Var.i = 1;
                    if (addVar.emit(q0uVar, uq7Var) == vo6Var12) {
                        return vo6Var12;
                    }
                } else {
                    if (i24 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj14);
                }
                return Unit.a;
            case 12:
                if (continuation instanceof wq7) {
                    wq7Var = (wq7) continuation;
                    int i25 = wq7Var.i;
                    if ((i25 & Level.ALL_INT) != 0) {
                        wq7Var.i = i25 - Level.ALL_INT;
                    } else {
                        wq7Var = new wq7(this, continuation);
                    }
                } else {
                    wq7Var = new wq7(this, continuation);
                }
                Object obj15 = wq7Var.h;
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                int i26 = wq7Var.i;
                if (i26 == 0) {
                    hzg.W(obj15);
                    nv20 nv20Var = new nv20(fti.O(((qv20) obj).f), true);
                    wq7Var.i = 1;
                    if (addVar.emit(nv20Var, wq7Var) == vo6Var13) {
                        return vo6Var13;
                    }
                } else {
                    if (i26 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj15);
                }
                return Unit.a;
            case 13:
                if (continuation instanceof rv7) {
                    rv7Var = (rv7) continuation;
                    int i27 = rv7Var.i;
                    if ((i27 & Level.ALL_INT) != 0) {
                        rv7Var.i = i27 - Level.ALL_INT;
                    } else {
                        rv7Var = new rv7(this, continuation);
                    }
                } else {
                    rv7Var = new rv7(this, continuation);
                }
                Object obj16 = rv7Var.h;
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                int i28 = rv7Var.i;
                if (i28 == 0) {
                    hzg.W(obj16);
                    int i29 = pv7.a[((f7w) obj).ordinal()];
                    if (i29 == 1 || i29 == 2) {
                        z = true;
                    } else if (i29 != 3 && i29 != 4) {
                        k530.a();
                        return null;
                    }
                    Boolean boolValueOf6 = Boolean.valueOf(z);
                    rv7Var.i = 1;
                    if (addVar.emit(boolValueOf6, rv7Var) == vo6Var14) {
                        return vo6Var14;
                    }
                } else {
                    if (i28 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj16);
                }
                return Unit.a;
            case 14:
                if (continuation instanceof r98) {
                    r98Var = (r98) continuation;
                    int i30 = r98Var.i;
                    if ((i30 & Level.ALL_INT) != 0) {
                        r98Var.i = i30 - Level.ALL_INT;
                    } else {
                        r98Var = new r98(this, continuation);
                    }
                } else {
                    r98Var = new r98(this, continuation);
                }
                Object obj17 = r98Var.h;
                vo6 vo6Var15 = vo6.COROUTINE_SUSPENDED;
                int i31 = r98Var.i;
                if (i31 == 0) {
                    hzg.W(obj17);
                    s5x s5xVar = (s5x) obj;
                    if (s5xVar instanceof g0s) {
                        throw ((g0s) s5xVar).b;
                    }
                    if (!(s5xVar instanceof a68)) {
                        if ((s5xVar instanceof r1d) || (s5xVar instanceof ga10) || (s5xVar instanceof k4n)) {
                            k530.f("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                            return null;
                        }
                        k530.a();
                        return null;
                    }
                    Object obj18 = ((a68) s5xVar).b;
                    r98Var.i = 1;
                    if (addVar.emit(obj18, r98Var) == vo6Var15) {
                        return vo6Var15;
                    }
                } else {
                    if (i31 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj17);
                }
                return Unit.a;
            case 15:
                if (continuation instanceof kg8) {
                    kg8Var = (kg8) continuation;
                    int i32 = kg8Var.i;
                    if ((i32 & Level.ALL_INT) != 0) {
                        kg8Var.i = i32 - Level.ALL_INT;
                    } else {
                        kg8Var = new kg8(this, continuation);
                    }
                } else {
                    kg8Var = new kg8(this, continuation);
                }
                Object obj19 = kg8Var.h;
                vo6 vo6Var16 = vo6.COROUTINE_SUSPENDED;
                int i33 = kg8Var.i;
                if (i33 == 0) {
                    hzg.W(obj19);
                    Boolean boolValueOf7 = Boolean.valueOf(((lxm) obj).c());
                    kg8Var.i = 1;
                    if (addVar.emit(boolValueOf7, kg8Var) == vo6Var16) {
                        return vo6Var16;
                    }
                } else {
                    if (i33 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj19);
                }
                return Unit.a;
            case 16:
                if (continuation instanceof mg8) {
                    mg8Var = (mg8) continuation;
                    int i34 = mg8Var.i;
                    if ((i34 & Level.ALL_INT) != 0) {
                        mg8Var.i = i34 - Level.ALL_INT;
                    } else {
                        mg8Var = new mg8(this, continuation);
                    }
                } else {
                    mg8Var = new mg8(this, continuation);
                }
                Object obj20 = mg8Var.h;
                vo6 vo6Var17 = vo6.COROUTINE_SUSPENDED;
                int i35 = mg8Var.i;
                if (i35 == 0) {
                    hzg.W(obj20);
                    String str = (String) obj;
                    str.getClass();
                    if (str.equals("")) {
                        str = null;
                    }
                    if (str != null) {
                        for (Object obj21 : iz4.j(hxm.c, ixm.c, kxm.c, gxm.c, jxm.c)) {
                            if (((lxm) obj21).a.equals(str)) {
                                obj2 = obj21;
                                obj2 = (lxm) obj2;
                            }
                        }
                        obj2 = (lxm) obj2;
                    }
                    mg8Var.i = 1;
                    if (addVar.emit(obj2, mg8Var) == vo6Var17) {
                        return vo6Var17;
                    }
                } else {
                    if (i35 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj20);
                }
                return Unit.a;
            case 17:
                if (continuation instanceof og8) {
                    og8Var = (og8) continuation;
                    int i36 = og8Var.i;
                    if ((i36 & Level.ALL_INT) != 0) {
                        og8Var.i = i36 - Level.ALL_INT;
                    } else {
                        og8Var = new og8(this, continuation);
                    }
                } else {
                    og8Var = new og8(this, continuation);
                }
                Object obj22 = og8Var.h;
                vo6 vo6Var18 = vo6.COROUTINE_SUSPENDED;
                int i37 = og8Var.i;
                if (i37 == 0) {
                    hzg.W(obj22);
                    Boolean boolValueOf8 = Boolean.valueOf(((lxm) obj).c());
                    og8Var.i = 1;
                    if (addVar.emit(boolValueOf8, og8Var) == vo6Var18) {
                        return vo6Var18;
                    }
                } else {
                    if (i37 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj22);
                }
                return Unit.a;
            case 18:
                if (continuation instanceof uo8) {
                    uo8Var = (uo8) continuation;
                    int i38 = uo8Var.i;
                    if ((i38 & Level.ALL_INT) != 0) {
                        uo8Var.i = i38 - Level.ALL_INT;
                    } else {
                        uo8Var = new uo8(this, continuation);
                    }
                } else {
                    uo8Var = new uo8(this, continuation);
                }
                Object obj23 = uo8Var.h;
                vo6 vo6Var19 = vo6.COROUTINE_SUSPENDED;
                int i39 = uo8Var.i;
                if (i39 == 0) {
                    hzg.W(obj23);
                    Location location = (Location) obj;
                    if (location.getAltitude() != null) {
                        double longitude = location.getLongitude();
                        double latitude = location.getLatitude();
                        Double altitude = location.getAltitude();
                        altitude.getClass();
                        pointFromLngLat = Point.fromLngLat(longitude, latitude, altitude.doubleValue());
                        if (pointFromLngLat == null) {
                            pointFromLngLat = Point.fromLngLat(location.getLongitude(), location.getLatitude());
                        }
                    } else {
                        pointFromLngLat = Point.fromLngLat(location.getLongitude(), location.getLatitude());
                    }
                    uo8Var.i = 1;
                    if (addVar.emit(pointFromLngLat, uo8Var) == vo6Var19) {
                        return vo6Var19;
                    }
                } else {
                    if (i39 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj23);
                }
                return Unit.a;
            case 19:
                if (continuation instanceof xo8) {
                    xo8Var = (xo8) continuation;
                    int i40 = xo8Var.i;
                    if ((i40 & Level.ALL_INT) != 0) {
                        xo8Var.i = i40 - Level.ALL_INT;
                    } else {
                        xo8Var = new xo8(this, continuation);
                    }
                } else {
                    xo8Var = new xo8(this, continuation);
                }
                Object obj24 = xo8Var.h;
                vo6 vo6Var20 = vo6.COROUTINE_SUSPENDED;
                int i41 = xo8Var.i;
                if (i41 == 0) {
                    hzg.W(obj24);
                    Double bearing = ((Location) obj).getBearing();
                    if (bearing != null) {
                        xo8Var.i = 1;
                        if (addVar.emit(bearing, xo8Var) == vo6Var20) {
                            return vo6Var20;
                        }
                    }
                } else {
                    if (i41 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj24);
                }
                return Unit.a;
            case 20:
                if (continuation instanceof qe9) {
                    qe9Var = (qe9) continuation;
                    int i42 = qe9Var.i;
                    if ((i42 & Level.ALL_INT) != 0) {
                        qe9Var.i = i42 - Level.ALL_INT;
                    } else {
                        qe9Var = new qe9(this, continuation);
                    }
                } else {
                    qe9Var = new qe9(this, continuation);
                }
                Object obj25 = qe9Var.h;
                vo6 vo6Var21 = vo6.COROUTINE_SUSPENDED;
                int i43 = qe9Var.i;
                if (i43 == 0) {
                    hzg.W(obj25);
                    sm2 sm2Var = (sm2) obj;
                    Pair pair = new Pair(new w30(sm2Var.a), Boolean.valueOf(sm2Var.c));
                    qe9Var.i = 1;
                    if (addVar.emit(pair, qe9Var) == vo6Var21) {
                        return vo6Var21;
                    }
                } else {
                    if (i43 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj25);
                }
                return Unit.a;
            case 21:
                if (continuation instanceof uj9) {
                    uj9Var = (uj9) continuation;
                    int i44 = uj9Var.i;
                    if ((i44 & Level.ALL_INT) != 0) {
                        uj9Var.i = i44 - Level.ALL_INT;
                    } else {
                        uj9Var = new uj9(this, continuation);
                    }
                } else {
                    uj9Var = new uj9(this, continuation);
                }
                Object obj26 = uj9Var.h;
                vo6 vo6Var22 = vo6.COROUTINE_SUSPENDED;
                int i45 = uj9Var.i;
                if (i45 == 0) {
                    hzg.W(obj26);
                    android.location.Location location2 = (android.location.Location) obj;
                    if (location2.getLatitude() != 0.0d && location2.getLongitude() != 0.0d) {
                        uj9Var.i = 1;
                        if (addVar.emit(obj, uj9Var) == vo6Var22) {
                            return vo6Var22;
                        }
                    }
                } else {
                    if (i45 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj26);
                }
                return Unit.a;
            case 22:
                if (continuation instanceof mm9) {
                    mm9Var = (mm9) continuation;
                    int i46 = mm9Var.i;
                    if ((i46 & Level.ALL_INT) != 0) {
                        mm9Var.i = i46 - Level.ALL_INT;
                    } else {
                        mm9Var = new mm9(this, continuation);
                    }
                } else {
                    mm9Var = new mm9(this, continuation);
                }
                Object obj27 = mm9Var.h;
                vo6 vo6Var23 = vo6.COROUTINE_SUSPENDED;
                int i47 = mm9Var.i;
                if (i47 == 0) {
                    hzg.W(obj27);
                    Pair pair2 = (Pair) obj;
                    pm9 pm9Var = new pm9((vn9) pair2.b, (vn9) pair2.c);
                    mm9Var.i = 1;
                    if (addVar.emit(pm9Var, mm9Var) == vo6Var23) {
                        return vo6Var23;
                    }
                } else {
                    if (i47 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj27);
                }
                return Unit.a;
            case 23:
                if (continuation instanceof h1a) {
                    h1aVar = (h1a) continuation;
                    int i48 = h1aVar.i;
                    if ((i48 & Level.ALL_INT) != 0) {
                        h1aVar.i = i48 - Level.ALL_INT;
                    } else {
                        h1aVar = new h1a(this, continuation);
                    }
                } else {
                    h1aVar = new h1a(this, continuation);
                }
                Object obj28 = h1aVar.h;
                vo6 vo6Var24 = vo6.COROUTINE_SUSPENDED;
                int i49 = h1aVar.i;
                if (i49 == 0) {
                    hzg.W(obj28);
                    w7s w7sVar = (w7s) obj;
                    u7s u7sVar = w7sVar instanceof u7s ? (u7s) w7sVar : null;
                    obj2 = u7sVar != null ? u7sVar.m : null;
                    h1aVar.i = 1;
                    if (addVar.emit(obj2, h1aVar) == vo6Var24) {
                        return vo6Var24;
                    }
                } else {
                    if (i49 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj28);
                }
                return Unit.a;
            case 24:
                if (continuation instanceof j2a) {
                    j2aVar = (j2a) continuation;
                    int i50 = j2aVar.i;
                    if ((i50 & Level.ALL_INT) != 0) {
                        j2aVar.i = i50 - Level.ALL_INT;
                    } else {
                        j2aVar = new j2a(this, continuation);
                    }
                } else {
                    j2aVar = new j2a(this, continuation);
                }
                Object obj29 = j2aVar.h;
                vo6 vo6Var25 = vo6.COROUTINE_SUSPENDED;
                int i51 = j2aVar.i;
                if (i51 == 0) {
                    hzg.W(obj29);
                    w7s w7sVar2 = (w7s) obj;
                    u7s u7sVar2 = w7sVar2 instanceof u7s ? (u7s) w7sVar2 : null;
                    if (u7sVar2 != null) {
                        if (u7sVar2.d != mx10.Forward) {
                            u7sVar2 = null;
                        }
                        if (u7sVar2 != null) {
                            obj2 = u7sVar2.c;
                        }
                    }
                    j2aVar.i = 1;
                    if (addVar.emit(obj2, j2aVar) == vo6Var25) {
                        return vo6Var25;
                    }
                } else {
                    if (i51 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj29);
                }
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                if (continuation instanceof l2a) {
                    l2aVar = (l2a) continuation;
                    int i52 = l2aVar.i;
                    if ((i52 & Level.ALL_INT) != 0) {
                        l2aVar.i = i52 - Level.ALL_INT;
                    } else {
                        l2aVar = new l2a(this, continuation);
                    }
                } else {
                    l2aVar = new l2a(this, continuation);
                }
                Object obj30 = l2aVar.h;
                vo6 vo6Var26 = vo6.COROUTINE_SUSPENDED;
                int i53 = l2aVar.i;
                if (i53 == 0) {
                    hzg.W(obj30);
                    w7s w7sVar3 = (w7s) obj;
                    u7s u7sVar3 = w7sVar3 instanceof u7s ? (u7s) w7sVar3 : null;
                    if (u7sVar3 != null) {
                        u7s u7sVar4 = u7sVar3.d == mx10.Forward ? u7sVar3 : null;
                        if (u7sVar4 != null) {
                            obj2 = u7sVar4.m;
                        }
                    }
                    if (u7sVar3 == null || (mx10Var = u7sVar3.d) == null) {
                        mx10Var = mx10.Forward;
                    }
                    Pair pair3 = new Pair(obj2, mx10Var);
                    l2aVar.i = 1;
                    if (addVar.emit(pair3, l2aVar) == vo6Var26) {
                        return vo6Var26;
                    }
                } else {
                    if (i53 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj30);
                }
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                if (continuation instanceof o5a) {
                    o5aVar = (o5a) continuation;
                    int i54 = o5aVar.i;
                    if ((i54 & Level.ALL_INT) != 0) {
                        o5aVar.i = i54 - Level.ALL_INT;
                    } else {
                        o5aVar = new o5a(this, continuation);
                    }
                } else {
                    o5aVar = new o5a(this, continuation);
                }
                Object obj31 = o5aVar.h;
                vo6 vo6Var27 = vo6.COROUTINE_SUSPENDED;
                int i55 = o5aVar.i;
                if (i55 == 0) {
                    hzg.W(obj31);
                    Boolean bool2 = (Boolean) ((ghl) obj).c(s5a.c);
                    Boolean boolValueOf9 = Boolean.valueOf(bool2 != null ? bool2.booleanValue() : false);
                    o5aVar.i = 1;
                    if (addVar.emit(boolValueOf9, o5aVar) == vo6Var27) {
                        return vo6Var27;
                    }
                } else {
                    if (i55 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj31);
                }
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                if (continuation instanceof gcb) {
                    gcbVar = (gcb) continuation;
                    int i56 = gcbVar.i;
                    if ((i56 & Level.ALL_INT) != 0) {
                        gcbVar.i = i56 - Level.ALL_INT;
                    } else {
                        gcbVar = new gcb(this, continuation);
                    }
                } else {
                    gcbVar = new gcb(this, continuation);
                }
                Object obj32 = gcbVar.h;
                vo6 vo6Var28 = vo6.COROUTINE_SUSPENDED;
                int i57 = gcbVar.i;
                if (i57 == 0) {
                    hzg.W(obj32);
                    ((Boolean) obj).getClass();
                    gcbVar.i = 1;
                    if (addVar.emit(obj, gcbVar) == vo6Var28) {
                        return vo6Var28;
                    }
                } else {
                    if (i57 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj32);
                }
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                if (continuation instanceof icb) {
                    icbVar = (icb) continuation;
                    int i58 = icbVar.i;
                    if ((i58 & Level.ALL_INT) != 0) {
                        icbVar.i = i58 - Level.ALL_INT;
                    } else {
                        icbVar = new icb(this, continuation);
                    }
                } else {
                    icbVar = new icb(this, continuation);
                }
                Object obj33 = icbVar.h;
                vo6 vo6Var29 = vo6.COROUTINE_SUSPENDED;
                int i59 = icbVar.i;
                if (i59 == 0) {
                    hzg.W(obj33);
                    Boolean boolValueOf10 = Boolean.valueOf(((gtj) obj).e);
                    icbVar.i = 1;
                    if (addVar.emit(boolValueOf10, icbVar) == vo6Var29) {
                        return vo6Var29;
                    }
                } else {
                    if (i59 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj33);
                }
                return Unit.a;
            default:
                if (continuation instanceof kcb) {
                    kcbVar = (kcb) continuation;
                    int i60 = kcbVar.i;
                    if ((i60 & Level.ALL_INT) != 0) {
                        kcbVar.i = i60 - Level.ALL_INT;
                    } else {
                        kcbVar = new kcb(this, continuation);
                    }
                } else {
                    kcbVar = new kcb(this, continuation);
                }
                Object obj34 = kcbVar.h;
                vo6 vo6Var30 = vo6.COROUTINE_SUSPENDED;
                int i61 = kcbVar.i;
                if (i61 == 0) {
                    hzg.W(obj34);
                    i43 i43Var = ((mek) obj).f.a;
                    kcbVar.i = 1;
                    if (addVar.emit(i43Var, kcbVar) == vo6Var30) {
                        return vo6Var30;
                    }
                } else {
                    if (i61 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj34);
                }
                return Unit.a;
        }
    }

    public /* synthetic */ cp7(add addVar, byte b) {
        this.b = b;
        this.c = addVar;
    }
}
