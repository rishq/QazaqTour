package defpackage;

import android.location.Location;
import ch.qos.logback.classic.Level;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.text.StringsKt;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class qoo implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ add c;

    public /* synthetic */ qoo(add addVar, byte b) {
        this.b = b;
        this.c = addVar;
    }

    /* JADX WARN: Code duplicated, block: B:111:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:127:0x0208  */
    /* JADX WARN: Code duplicated, block: B:143:0x0247  */
    /* JADX WARN: Code duplicated, block: B:159:0x0291  */
    /* JADX WARN: Code duplicated, block: B:175:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:191:0x031d  */
    /* JADX WARN: Code duplicated, block: B:210:0x036a  */
    /* JADX WARN: Code duplicated, block: B:230:0x03af  */
    /* JADX WARN: Code duplicated, block: B:249:0x03f1  */
    /* JADX WARN: Code duplicated, block: B:25:0x0068  */
    /* JADX WARN: Code duplicated, block: B:278:0x0459  */
    /* JADX WARN: Code duplicated, block: B:294:0x049a  */
    /* JADX WARN: Code duplicated, block: B:305:0x04e8  */
    /* JADX WARN: Code duplicated, block: B:335:0x0555  */
    /* JADX WARN: Code duplicated, block: B:346:0x05a3  */
    /* JADX WARN: Code duplicated, block: B:374:0x0607  */
    /* JADX WARN: Code duplicated, block: B:398:0x0676  */
    /* JADX WARN: Code duplicated, block: B:418:0x06dd  */
    /* JADX WARN: Code duplicated, block: B:41:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:436:0x071e  */
    /* JADX WARN: Code duplicated, block: B:454:0x075a  */
    /* JADX WARN: Code duplicated, block: B:470:0x07b1  */
    /* JADX WARN: Code duplicated, block: B:486:0x07f2  */
    /* JADX WARN: Code duplicated, block: B:502:0x0833  */
    /* JADX WARN: Code duplicated, block: B:521:0x0877  */
    /* JADX WARN: Code duplicated, block: B:539:0x08b4  */
    /* JADX WARN: Code duplicated, block: B:558:0x08f3  */
    /* JADX WARN: Code duplicated, block: B:574:0x0938  */
    /* JADX WARN: Code duplicated, block: B:59:0x0101  */
    /* JADX WARN: Code duplicated, block: B:79:0x0147  */
    /* JADX WARN: Code duplicated, block: B:95:0x0186  */
    /* JADX WARN: Code duplicated, block: B:9:0x0029  */
    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        poo pooVar;
        rvp rvpVar;
        voo vooVar;
        bpo bpoVar;
        Object num;
        dpo dpoVar;
        hpo hpoVar;
        awo awoVar;
        dwo dwoVar;
        f6p f6pVar;
        wcp wcpVar;
        vdp vdpVar;
        xhp xhpVar;
        dip dipVar;
        Object m0xVar;
        wsp wspVar;
        Object fctVar;
        Pair pair;
        zsp zspVar;
        Object fctVar2;
        Pair pair2;
        czp czpVar;
        s1q s1qVar;
        u1q u1qVar;
        x1q x1qVar;
        enq enqVar;
        dzr dzrVar;
        u3s u3sVar;
        w3s w3sVar;
        a8s a8sVar;
        c8s c8sVar;
        e8s e8sVar;
        g8s g8sVar;
        p8s p8sVar;
        s8s s8sVar;
        u8s u8sVar;
        w8s w8sVar;
        byte b = this.b;
        boolean z = false;
        z = false;
        z = false;
        add addVar = this.c;
        switch (b) {
            case 0:
                if (continuation instanceof poo) {
                    pooVar = (poo) continuation;
                    int i = pooVar.i;
                    if ((i & Level.ALL_INT) != 0) {
                        pooVar.i = i - Level.ALL_INT;
                    } else {
                        pooVar = new poo(this, continuation);
                    }
                } else {
                    pooVar = new poo(this, continuation);
                }
                Object obj2 = pooVar.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = pooVar.i;
                if (i2 == 0) {
                    hzg.W(obj2);
                    ako akoVar = ((jpo) obj).a;
                    if (akoVar instanceof zjo) {
                        rvpVar = ((zjo) akoVar).b;
                    } else {
                        if (!(akoVar instanceof wjo) && !(akoVar instanceof xjo)) {
                            k530.a();
                            return null;
                        }
                        rvpVar = rvp.d;
                    }
                    pooVar.i = 1;
                    if (addVar.emit(rvpVar, pooVar) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (i2 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj2);
                }
                return Unit.a;
            case 1:
                if (continuation instanceof voo) {
                    vooVar = (voo) continuation;
                    int i3 = vooVar.i;
                    if ((i3 & Level.ALL_INT) != 0) {
                        vooVar.i = i3 - Level.ALL_INT;
                    } else {
                        vooVar = new voo(this, continuation);
                    }
                } else {
                    vooVar = new voo(this, continuation);
                }
                Object obj3 = vooVar.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = vooVar.i;
                if (i4 == 0) {
                    hzg.W(obj3);
                    Boolean boolValueOf = Boolean.valueOf(((List) obj).contains(qlo.GroundConditionsOverlay));
                    vooVar.i = 1;
                    if (addVar.emit(boolValueOf, vooVar) == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (i4 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj3);
                }
                return Unit.a;
            case 2:
                if (continuation instanceof bpo) {
                    bpoVar = (bpo) continuation;
                    int i5 = bpoVar.i;
                    if ((i5 & Level.ALL_INT) != 0) {
                        bpoVar.i = i5 - Level.ALL_INT;
                    } else {
                        bpoVar = new bpo(this, continuation);
                    }
                } else {
                    bpoVar = new bpo(this, continuation);
                }
                Object obj4 = bpoVar.h;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                int i6 = bpoVar.i;
                if (i6 == 0) {
                    hzg.W(obj4);
                    vws vwsVar = (vws) obj;
                    num = vwsVar != null ? vwsVar.a : null;
                    bpoVar.i = 1;
                    if (addVar.emit(num, bpoVar) == vo6Var3) {
                        return vo6Var3;
                    }
                } else {
                    if (i6 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj4);
                }
                return Unit.a;
            case 3:
                if (continuation instanceof dpo) {
                    dpoVar = (dpo) continuation;
                    int i7 = dpoVar.i;
                    if ((i7 & Level.ALL_INT) != 0) {
                        dpoVar.i = i7 - Level.ALL_INT;
                    } else {
                        dpoVar = new dpo(this, continuation);
                    }
                } else {
                    dpoVar = new dpo(this, continuation);
                }
                Object obj5 = dpoVar.h;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                int i8 = dpoVar.i;
                if (i8 == 0) {
                    hzg.W(obj5);
                    ZonedDateTime zonedDateTime = (ZonedDateTime) obj;
                    if (zonedDateTime != null) {
                        dpoVar.i = 1;
                        if (addVar.emit(zonedDateTime, dpoVar) == vo6Var4) {
                            return vo6Var4;
                        }
                    }
                } else {
                    if (i8 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj5);
                }
                return Unit.a;
            case 4:
                if (continuation instanceof hpo) {
                    hpoVar = (hpo) continuation;
                    int i9 = hpoVar.i;
                    if ((i9 & Level.ALL_INT) != 0) {
                        hpoVar.i = i9 - Level.ALL_INT;
                    } else {
                        hpoVar = new hpo(this, continuation);
                    }
                } else {
                    hpoVar = new hpo(this, continuation);
                }
                Object obj6 = hpoVar.h;
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                int i10 = hpoVar.i;
                if (i10 == 0) {
                    hzg.W(obj6);
                    gp5 gp5Var = (gp5) obj;
                    num = gp5Var != null ? new Integer(gp5Var.d) : null;
                    hpoVar.i = 1;
                    if (addVar.emit(num, hpoVar) == vo6Var5) {
                        return vo6Var5;
                    }
                } else {
                    if (i10 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj6);
                }
                return Unit.a;
            case 5:
                if (continuation instanceof awo) {
                    awoVar = (awo) continuation;
                    int i11 = awoVar.i;
                    if ((i11 & Level.ALL_INT) != 0) {
                        awoVar.i = i11 - Level.ALL_INT;
                    } else {
                        awoVar = new awo(this, continuation);
                    }
                } else {
                    awoVar = new awo(this, continuation);
                }
                Object obj7 = awoVar.h;
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                int i12 = awoVar.i;
                if (i12 == 0) {
                    hzg.W(obj7);
                    svo svoVarB = gwo.b((v3i) obj, ewo.b);
                    awoVar.i = 1;
                    if (addVar.emit(svoVarB, awoVar) == vo6Var6) {
                        return vo6Var6;
                    }
                } else {
                    if (i12 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj7);
                }
                return Unit.a;
            case 6:
                if (continuation instanceof dwo) {
                    dwoVar = (dwo) continuation;
                    int i13 = dwoVar.i;
                    if ((i13 & Level.ALL_INT) != 0) {
                        dwoVar.i = i13 - Level.ALL_INT;
                    } else {
                        dwoVar = new dwo(this, continuation);
                    }
                } else {
                    dwoVar = new dwo(this, continuation);
                }
                Object obj8 = dwoVar.h;
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                int i14 = dwoVar.i;
                if (i14 == 0) {
                    hzg.W(obj8);
                    svo svoVarB2 = gwo.b((v3i) obj, fwo.b);
                    dwoVar.i = 1;
                    if (addVar.emit(svoVarB2, dwoVar) == vo6Var7) {
                        return vo6Var7;
                    }
                } else {
                    if (i14 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj8);
                }
                return Unit.a;
            case 7:
                if (continuation instanceof f6p) {
                    f6pVar = (f6p) continuation;
                    int i15 = f6pVar.i;
                    if ((i15 & Level.ALL_INT) != 0) {
                        f6pVar.i = i15 - Level.ALL_INT;
                    } else {
                        f6pVar = new f6p(this, continuation);
                    }
                } else {
                    f6pVar = new f6p(this, continuation);
                }
                Object obj9 = f6pVar.h;
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                int i16 = f6pVar.i;
                if (i16 == 0) {
                    hzg.W(obj9);
                    lc8 lc8Var = (lc8) obj;
                    Long l = new Long(((a8h) CollectionsKt.U((List) khg.x0(lc8Var.a, true, true, new kc8(lc8Var, z ? (byte) 1 : (byte) 0)))).a.a);
                    f6pVar.i = 1;
                    if (addVar.emit(l, f6pVar) == vo6Var8) {
                        return vo6Var8;
                    }
                } else {
                    if (i16 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj9);
                }
                return Unit.a;
            case 8:
                if (continuation instanceof wcp) {
                    wcpVar = (wcp) continuation;
                    int i17 = wcpVar.i;
                    if ((i17 & Level.ALL_INT) != 0) {
                        wcpVar.i = i17 - Level.ALL_INT;
                    } else {
                        wcpVar = new wcp(this, continuation);
                    }
                } else {
                    wcpVar = new wcp(this, continuation);
                }
                Object obj10 = wcpVar.h;
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                int i18 = wcpVar.i;
                if (i18 == 0) {
                    hzg.W(obj10);
                    if (obj instanceof i9p) {
                        wcpVar.i = 1;
                        if (addVar.emit(obj, wcpVar) == vo6Var9) {
                            return vo6Var9;
                        }
                    }
                } else {
                    if (i18 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj10);
                }
                return Unit.a;
            case 9:
                if (continuation instanceof vdp) {
                    vdpVar = (vdp) continuation;
                    int i19 = vdpVar.i;
                    if ((i19 & Level.ALL_INT) != 0) {
                        vdpVar.i = i19 - Level.ALL_INT;
                    } else {
                        vdpVar = new vdp(this, continuation);
                    }
                } else {
                    vdpVar = new vdp(this, continuation);
                }
                Object obj11 = vdpVar.h;
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                int i20 = vdpVar.i;
                if (i20 == 0) {
                    hzg.W(obj11);
                    if (!((List) obj).isEmpty()) {
                        vdpVar.i = 1;
                        if (addVar.emit(obj, vdpVar) == vo6Var10) {
                            return vo6Var10;
                        }
                    }
                } else {
                    if (i20 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj11);
                }
                return Unit.a;
            case 10:
                if (continuation instanceof xhp) {
                    xhpVar = (xhp) continuation;
                    int i21 = xhpVar.i;
                    if ((i21 & Level.ALL_INT) != 0) {
                        xhpVar.i = i21 - Level.ALL_INT;
                    } else {
                        xhpVar = new xhp(this, continuation);
                    }
                } else {
                    xhpVar = new xhp(this, continuation);
                }
                Object obj12 = xhpVar.h;
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                int i22 = xhpVar.i;
                if (i22 == 0) {
                    hzg.W(obj12);
                    List<p6p> list = (List) obj;
                    ArrayList arrayList = new ArrayList(jz4.q(10, list));
                    for (p6p p6pVar : list) {
                        arrayList.add(new qkl(nw4.E(p6pVar.a), p6pVar.b));
                    }
                    xhpVar.i = 1;
                    if (addVar.emit(arrayList, xhpVar) == vo6Var11) {
                        return vo6Var11;
                    }
                } else {
                    if (i22 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj12);
                }
                return Unit.a;
            case 11:
                if (continuation instanceof dip) {
                    dipVar = (dip) continuation;
                    int i23 = dipVar.i;
                    if ((i23 & Level.ALL_INT) != 0) {
                        dipVar.i = i23 - Level.ALL_INT;
                    } else {
                        dipVar = new dip(this, continuation);
                    }
                } else {
                    dipVar = new dip(this, continuation);
                }
                Object obj13 = dipVar.h;
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                int i24 = dipVar.i;
                if (i24 == 0) {
                    hzg.W(obj13);
                    List list2 = (List) obj;
                    if (list2.isEmpty()) {
                        m0xVar = l0x.a;
                    } else {
                        List list3 = list2;
                        ArrayList arrayList2 = new ArrayList(jz4.q(10, list3));
                        Iterator it = list3.iterator();
                        while (it.hasNext()) {
                            arrayList2.add(nw4.F((f8h) it.next()));
                        }
                        m0xVar = new m0x(arrayList2);
                    }
                    dipVar.i = 1;
                    if (addVar.emit(m0xVar, dipVar) == vo6Var12) {
                        return vo6Var12;
                    }
                } else {
                    if (i24 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj13);
                }
                return Unit.a;
            case 12:
                if (continuation instanceof wsp) {
                    wspVar = (wsp) continuation;
                    int i25 = wspVar.i;
                    if ((i25 & Level.ALL_INT) != 0) {
                        wspVar.i = i25 - Level.ALL_INT;
                    } else {
                        wspVar = new wsp(this, continuation);
                    }
                } else {
                    wspVar = new wsp(this, continuation);
                }
                Object obj14 = wspVar.h;
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                int i26 = wspVar.i;
                if (i26 == 0) {
                    hzg.W(obj14);
                    Map mapA = ((ghl) obj).a();
                    ArrayList arrayList3 = new ArrayList();
                    for (Map.Entry entry : mapA.entrySet()) {
                        d0r d0rVar = (d0r) entry.getKey();
                        Object value = entry.getValue();
                        if (c.t(d0rVar.a, "custom_variants:", false)) {
                            pair = null;
                        } else {
                            String str = value instanceof String ? (String) value : null;
                            if (str != null) {
                                try {
                                    ect ectVar = gct.c;
                                    t8h t8hVar = u8h.d;
                                    t8hVar.getClass();
                                    fctVar = (d4b) t8hVar.b(d4b.Companion.serializer(), str);
                                } catch (Throwable th) {
                                    ect ectVar2 = gct.c;
                                    fctVar = new fct(th);
                                }
                                boolean z2 = fctVar instanceof fct;
                                Object obj15 = fctVar;
                                if (z2) {
                                    obj15 = null;
                                }
                                d4b d4bVar = (d4b) obj15;
                                if (d4bVar != null) {
                                    pair = new Pair(d0rVar.a, d4bVar);
                                } else {
                                    pair = null;
                                }
                            } else {
                                pair = null;
                            }
                        }
                        if (pair != null) {
                            arrayList3.add(pair);
                        }
                        break;
                    }
                    Map mapL = sjk.l(arrayList3);
                    wspVar.i = 1;
                    if (addVar.emit(mapL, wspVar) == vo6Var13) {
                        return vo6Var13;
                    }
                } else {
                    if (i26 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj14);
                }
                return Unit.a;
            case 13:
                if (continuation instanceof zsp) {
                    zspVar = (zsp) continuation;
                    int i27 = zspVar.i;
                    if ((i27 & Level.ALL_INT) != 0) {
                        zspVar.i = i27 - Level.ALL_INT;
                    } else {
                        zspVar = new zsp(this, continuation);
                    }
                } else {
                    zspVar = new zsp(this, continuation);
                }
                Object obj16 = zspVar.h;
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                int i28 = zspVar.i;
                if (i28 == 0) {
                    hzg.W(obj16);
                    Map mapA2 = ((ghl) obj).a();
                    ArrayList arrayList4 = new ArrayList();
                    for (Map.Entry entry2 : mapA2.entrySet()) {
                        d0r d0rVar2 = (d0r) entry2.getKey();
                        Object value2 = entry2.getValue();
                        if (c.t(d0rVar2.a, "custom_variants:", false)) {
                            String str2 = value2 instanceof String ? (String) value2 : null;
                            if (str2 == null) {
                                pair2 = null;
                            } else {
                                try {
                                    ect ectVar3 = gct.c;
                                    t8h t8hVar2 = u8h.d;
                                    t8hVar2.getClass();
                                    fctVar2 = (List) t8hVar2.b(new a52(nsp.Companion.serializer(), (byte) 0), str2);
                                } catch (Throwable th2) {
                                    ect ectVar4 = gct.c;
                                    fctVar2 = new fct(th2);
                                }
                                boolean z3 = fctVar2 instanceof fct;
                                Object obj17 = fctVar2;
                                if (z3) {
                                    obj17 = null;
                                }
                                List list4 = (List) obj17;
                                if (list4 == null) {
                                    pair2 = null;
                                } else {
                                    pair2 = new Pair(StringsKt.Y("custom_variants:", d0rVar2.a), list4);
                                }
                            }
                        } else {
                            pair2 = null;
                        }
                        if (pair2 != null) {
                            arrayList4.add(pair2);
                        }
                        break;
                    }
                    Map mapL2 = sjk.l(arrayList4);
                    zspVar.i = 1;
                    if (addVar.emit(mapL2, zspVar) == vo6Var14) {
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
                if (continuation instanceof czp) {
                    czpVar = (czp) continuation;
                    int i29 = czpVar.i;
                    if ((i29 & Level.ALL_INT) != 0) {
                        czpVar.i = i29 - Level.ALL_INT;
                    } else {
                        czpVar = new czp(this, continuation);
                    }
                } else {
                    czpVar = new czp(this, continuation);
                }
                Object obj18 = czpVar.h;
                vo6 vo6Var15 = vo6.COROUTINE_SUSPENDED;
                int i30 = czpVar.i;
                if (i30 == 0) {
                    hzg.W(obj18);
                    Boolean boolValueOf2 = Boolean.valueOf(((pxp) obj) instanceof oxp);
                    czpVar.i = 1;
                    if (addVar.emit(boolValueOf2, czpVar) == vo6Var15) {
                        return vo6Var15;
                    }
                } else {
                    if (i30 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj18);
                }
                return Unit.a;
            case 15:
                if (continuation instanceof s1q) {
                    s1qVar = (s1q) continuation;
                    int i31 = s1qVar.i;
                    if ((i31 & Level.ALL_INT) != 0) {
                        s1qVar.i = i31 - Level.ALL_INT;
                    } else {
                        s1qVar = new s1q(this, continuation);
                    }
                } else {
                    s1qVar = new s1q(this, continuation);
                }
                Object obj19 = s1qVar.h;
                vo6 vo6Var16 = vo6.COROUTINE_SUSPENDED;
                int i32 = s1qVar.i;
                if (i32 == 0) {
                    hzg.W(obj19);
                    fd00 fd00Var = (fd00) obj;
                    if (fd00Var != null) {
                        List list5 = fd00Var.m;
                        if (!(list5 instanceof Collection) || !list5.isEmpty()) {
                            Iterator it2 = list5.iterator();
                            while (it2.hasNext()) {
                                if (((vxp) it2.next()).b != null) {
                                    z = true;
                                }
                            }
                        }
                    }
                    Boolean boolValueOf3 = Boolean.valueOf(z);
                    s1qVar.i = 1;
                    if (addVar.emit(boolValueOf3, s1qVar) == vo6Var16) {
                        return vo6Var16;
                    }
                } else {
                    if (i32 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj19);
                }
                return Unit.a;
            case 16:
                if (continuation instanceof u1q) {
                    u1qVar = (u1q) continuation;
                    int i33 = u1qVar.i;
                    if ((i33 & Level.ALL_INT) != 0) {
                        u1qVar.i = i33 - Level.ALL_INT;
                    } else {
                        u1qVar = new u1q(this, continuation);
                    }
                } else {
                    u1qVar = new u1q(this, continuation);
                }
                Object obj20 = u1qVar.h;
                vo6 vo6Var17 = vo6.COROUTINE_SUSPENDED;
                int i34 = u1qVar.i;
                if (i34 == 0) {
                    hzg.W(obj20);
                    Boolean boolValueOf4 = Boolean.valueOf(((fd00) obj) != null);
                    u1qVar.i = 1;
                    if (addVar.emit(boolValueOf4, u1qVar) == vo6Var17) {
                        return vo6Var17;
                    }
                } else {
                    if (i34 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj20);
                }
                return Unit.a;
            case 17:
                if (continuation instanceof x1q) {
                    x1qVar = (x1q) continuation;
                    int i35 = x1qVar.i;
                    if ((i35 & Level.ALL_INT) != 0) {
                        x1qVar.i = i35 - Level.ALL_INT;
                    } else {
                        x1qVar = new x1q(this, continuation);
                    }
                } else {
                    x1qVar = new x1q(this, continuation);
                }
                Object obj21 = x1qVar.h;
                vo6 vo6Var18 = vo6.COROUTINE_SUSPENDED;
                int i36 = x1qVar.i;
                if (i36 == 0) {
                    hzg.W(obj21);
                    fd00 fd00Var2 = (fd00) obj;
                    Object jd00Var = fd00Var2 != null ? new jd00(fd00Var2) : kd00.a;
                    x1qVar.i = 1;
                    if (addVar.emit(jd00Var, x1qVar) == vo6Var18) {
                        return vo6Var18;
                    }
                } else {
                    if (i36 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj21);
                }
                return Unit.a;
            case 18:
                if (continuation instanceof enq) {
                    enqVar = (enq) continuation;
                    int i37 = enqVar.i;
                    if ((i37 & Level.ALL_INT) != 0) {
                        enqVar.i = i37 - Level.ALL_INT;
                    } else {
                        enqVar = new enq(this, continuation);
                    }
                } else {
                    enqVar = new enq(this, continuation);
                }
                Object obj22 = enqVar.h;
                vo6 vo6Var19 = vo6.COROUTINE_SUSPENDED;
                int i38 = enqVar.i;
                if (i38 == 0) {
                    hzg.W(obj22);
                    Location location = (Location) obj;
                    num = location != null ? new vie(location.getLatitude(), location.getLongitude(), (n3l) null) : null;
                    enqVar.i = 1;
                    if (addVar.emit(num, enqVar) == vo6Var19) {
                        return vo6Var19;
                    }
                } else {
                    if (i38 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj22);
                }
                return Unit.a;
            case 19:
                if (continuation instanceof dzr) {
                    dzrVar = (dzr) continuation;
                    int i39 = dzrVar.i;
                    if ((i39 & Level.ALL_INT) != 0) {
                        dzrVar.i = i39 - Level.ALL_INT;
                    } else {
                        dzrVar = new dzr(this, continuation);
                    }
                } else {
                    dzrVar = new dzr(this, continuation);
                }
                Object obj23 = dzrVar.h;
                vo6 vo6Var20 = vo6.COROUTINE_SUSPENDED;
                int i40 = dzrVar.i;
                if (i40 == 0) {
                    hzg.W(obj23);
                    Boolean boolValueOf5 = Boolean.valueOf(((zyr) obj).a);
                    dzrVar.i = 1;
                    if (addVar.emit(boolValueOf5, dzrVar) == vo6Var20) {
                        return vo6Var20;
                    }
                } else {
                    if (i40 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj23);
                }
                return Unit.a;
            case 20:
                if (continuation instanceof u3s) {
                    u3sVar = (u3s) continuation;
                    int i41 = u3sVar.i;
                    if ((i41 & Level.ALL_INT) != 0) {
                        u3sVar.i = i41 - Level.ALL_INT;
                    } else {
                        u3sVar = new u3s(this, continuation);
                    }
                } else {
                    u3sVar = new u3s(this, continuation);
                }
                Object obj24 = u3sVar.h;
                vo6 vo6Var21 = vo6.COROUTINE_SUSPENDED;
                int i42 = u3sVar.i;
                if (i42 == 0) {
                    hzg.W(obj24);
                    Integer num2 = new Integer(doy.c(!((List) obj).isEmpty()));
                    u3sVar.i = 1;
                    if (addVar.emit(num2, u3sVar) == vo6Var21) {
                        return vo6Var21;
                    }
                } else {
                    if (i42 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj24);
                }
                return Unit.a;
            case 21:
                if (continuation instanceof w3s) {
                    w3sVar = (w3s) continuation;
                    int i43 = w3sVar.i;
                    if ((i43 & Level.ALL_INT) != 0) {
                        w3sVar.i = i43 - Level.ALL_INT;
                    } else {
                        w3sVar = new w3s(this, continuation);
                    }
                } else {
                    w3sVar = new w3s(this, continuation);
                }
                Object obj25 = w3sVar.h;
                vo6 vo6Var22 = vo6.COROUTINE_SUSPENDED;
                int i44 = w3sVar.i;
                if (i44 == 0) {
                    hzg.W(obj25);
                    Collection collectionValues = ((jnt) obj).b.values();
                    collectionValues.getClass();
                    List listM0 = CollectionsKt.M0(collectionValues);
                    w3sVar.i = 1;
                    if (addVar.emit(listM0, w3sVar) == vo6Var22) {
                        return vo6Var22;
                    }
                } else {
                    if (i44 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj25);
                }
                return Unit.a;
            case 22:
                if (continuation instanceof a8s) {
                    a8sVar = (a8s) continuation;
                    int i45 = a8sVar.i;
                    if ((i45 & Level.ALL_INT) != 0) {
                        a8sVar.i = i45 - Level.ALL_INT;
                    } else {
                        a8sVar = new a8s(this, continuation);
                    }
                } else {
                    a8sVar = new a8s(this, continuation);
                }
                Object obj26 = a8sVar.h;
                vo6 vo6Var23 = vo6.COROUTINE_SUSPENDED;
                int i46 = a8sVar.i;
                if (i46 == 0) {
                    hzg.W(obj26);
                    ggz activityType = ((dez) obj).getActivityType();
                    a8sVar.i = 1;
                    if (addVar.emit(activityType, a8sVar) == vo6Var23) {
                        return vo6Var23;
                    }
                } else {
                    if (i46 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj26);
                }
                return Unit.a;
            case 23:
                if (continuation instanceof c8s) {
                    c8sVar = (c8s) continuation;
                    int i47 = c8sVar.i;
                    if ((i47 & Level.ALL_INT) != 0) {
                        c8sVar.i = i47 - Level.ALL_INT;
                    } else {
                        c8sVar = new c8s(this, continuation);
                    }
                } else {
                    c8sVar = new c8s(this, continuation);
                }
                Object obj27 = c8sVar.h;
                vo6 vo6Var24 = vo6.COROUTINE_SUSPENDED;
                int i48 = c8sVar.i;
                if (i48 == 0) {
                    hzg.W(obj27);
                    h40 h40Var = ((dez) obj).getB40.PRESENTATION_TYPE_MAP java.lang.String();
                    c8sVar.i = 1;
                    if (addVar.emit(h40Var, c8sVar) == vo6Var24) {
                        return vo6Var24;
                    }
                } else {
                    if (i48 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj27);
                }
                return Unit.a;
            case 24:
                if (continuation instanceof e8s) {
                    e8sVar = (e8s) continuation;
                    int i49 = e8sVar.i;
                    if ((i49 & Level.ALL_INT) != 0) {
                        e8sVar.i = i49 - Level.ALL_INT;
                    } else {
                        e8sVar = new e8s(this, continuation);
                    }
                } else {
                    e8sVar = new e8s(this, continuation);
                }
                Object obj28 = e8sVar.h;
                vo6 vo6Var25 = vo6.COROUTINE_SUSPENDED;
                int i50 = e8sVar.i;
                if (i50 == 0) {
                    hzg.W(obj28);
                    Boolean boolValueOf6 = Boolean.valueOf(((dez) obj).getOffRoute());
                    e8sVar.i = 1;
                    if (addVar.emit(boolValueOf6, e8sVar) == vo6Var25) {
                        return vo6Var25;
                    }
                } else {
                    if (i50 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj28);
                }
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                if (continuation instanceof g8s) {
                    g8sVar = (g8s) continuation;
                    int i51 = g8sVar.i;
                    if ((i51 & Level.ALL_INT) != 0) {
                        g8sVar.i = i51 - Level.ALL_INT;
                    } else {
                        g8sVar = new g8s(this, continuation);
                    }
                } else {
                    g8sVar = new g8s(this, continuation);
                }
                Object obj29 = g8sVar.h;
                vo6 vo6Var26 = vo6.COROUTINE_SUSPENDED;
                int i52 = g8sVar.i;
                if (i52 == 0) {
                    hzg.W(obj29);
                    eez trackRecorderStatus = ((dez) obj).getTrackRecorderStatus();
                    g8sVar.i = 1;
                    if (addVar.emit(trackRecorderStatus, g8sVar) == vo6Var26) {
                        return vo6Var26;
                    }
                } else {
                    if (i52 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj29);
                }
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                if (continuation instanceof p8s) {
                    p8sVar = (p8s) continuation;
                    int i53 = p8sVar.i;
                    if ((i53 & Level.ALL_INT) != 0) {
                        p8sVar.i = i53 - Level.ALL_INT;
                    } else {
                        p8sVar = new p8s(this, continuation);
                    }
                } else {
                    p8sVar = new p8s(this, continuation);
                }
                Object obj30 = p8sVar.h;
                vo6 vo6Var27 = vo6.COROUTINE_SUSPENDED;
                int i54 = p8sVar.i;
                if (i54 == 0) {
                    hzg.W(obj30);
                    pp2 pp2Var = (pp2) obj;
                    pp2Var.getClass();
                    num = pp2Var instanceof lp2 ? i8s.a : null;
                    if (num != null) {
                        p8sVar.i = 1;
                        if (addVar.emit(num, p8sVar) == vo6Var27) {
                            return vo6Var27;
                        }
                    }
                } else {
                    if (i54 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj30);
                }
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                if (continuation instanceof s8s) {
                    s8sVar = (s8s) continuation;
                    int i55 = s8sVar.i;
                    if ((i55 & Level.ALL_INT) != 0) {
                        s8sVar.i = i55 - Level.ALL_INT;
                    } else {
                        s8sVar = new s8s(this, continuation);
                    }
                } else {
                    s8sVar = new s8s(this, continuation);
                }
                Object obj31 = s8sVar.h;
                vo6 vo6Var28 = vo6.COROUTINE_SUSPENDED;
                int i56 = s8sVar.i;
                if (i56 == 0) {
                    hzg.W(obj31);
                    if (!((Boolean) ((Pair) obj).b).booleanValue()) {
                        s8sVar.i = 1;
                        if (addVar.emit(obj, s8sVar) == vo6Var28) {
                            return vo6Var28;
                        }
                    }
                } else {
                    if (i56 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj31);
                }
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                if (continuation instanceof u8s) {
                    u8sVar = (u8s) continuation;
                    int i57 = u8sVar.i;
                    if ((i57 & Level.ALL_INT) != 0) {
                        u8sVar.i = i57 - Level.ALL_INT;
                    } else {
                        u8sVar = new u8s(this, continuation);
                    }
                } else {
                    u8sVar = new u8s(this, continuation);
                }
                Object obj32 = u8sVar.h;
                vo6 vo6Var29 = vo6.COROUTINE_SUSPENDED;
                int i58 = u8sVar.i;
                if (i58 == 0) {
                    hzg.W(obj32);
                    dez dezVar = (dez) obj;
                    Pair pair3 = new Pair(Boolean.valueOf(dezVar.getTrackRecorderStatus().isPaused()), Boolean.valueOf(dezVar.getOffRoute()));
                    u8sVar.i = 1;
                    if (addVar.emit(pair3, u8sVar) == vo6Var29) {
                        return vo6Var29;
                    }
                } else {
                    if (i58 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj32);
                }
                return Unit.a;
            default:
                if (continuation instanceof w8s) {
                    w8sVar = (w8s) continuation;
                    int i59 = w8sVar.i;
                    if ((i59 & Level.ALL_INT) != 0) {
                        w8sVar.i = i59 - Level.ALL_INT;
                    } else {
                        w8sVar = new w8s(this, continuation);
                    }
                } else {
                    w8sVar = new w8s(this, continuation);
                }
                Object obj33 = w8sVar.h;
                vo6 vo6Var30 = vo6.COROUTINE_SUSPENDED;
                int i60 = w8sVar.i;
                if (i60 == 0) {
                    hzg.W(obj33);
                    m8s m8sVar = (m8s) ((Pair) obj).c;
                    w8sVar.i = 1;
                    if (addVar.emit(m8sVar, w8sVar) == vo6Var30) {
                        return vo6Var30;
                    }
                } else {
                    if (i60 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj33);
                }
                return Unit.a;
        }
    }

    public /* synthetic */ qoo(add addVar, Object obj, byte b) {
        this.b = b;
        this.c = addVar;
    }
}
