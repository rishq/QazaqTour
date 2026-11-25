package defpackage;

import ch.qos.logback.classic.Level;
import com.qazaqtour.qazaqtour.ui.content.ListId;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class kgg implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ add c;

    public kgg(add addVar, nv5 nv5Var) {
        this.b = (byte) 7;
        this.c = addVar;
    }

    /* JADX WARN: Code duplicated, block: B:112:0x01da  */
    /* JADX WARN: Code duplicated, block: B:128:0x0218  */
    /* JADX WARN: Code duplicated, block: B:144:0x0256  */
    /* JADX WARN: Code duplicated, block: B:160:0x0299  */
    /* JADX WARN: Code duplicated, block: B:186:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:204:0x033c  */
    /* JADX WARN: Code duplicated, block: B:231:0x039d  */
    /* JADX WARN: Code duplicated, block: B:250:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:25:0x0067  */
    /* JADX WARN: Code duplicated, block: B:266:0x0422  */
    /* JADX WARN: Code duplicated, block: B:282:0x0460  */
    /* JADX WARN: Code duplicated, block: B:298:0x049e  */
    /* JADX WARN: Code duplicated, block: B:316:0x04db  */
    /* JADX WARN: Code duplicated, block: B:334:0x0518  */
    /* JADX WARN: Code duplicated, block: B:350:0x0556  */
    /* JADX WARN: Code duplicated, block: B:370:0x05ab  */
    /* JADX WARN: Code duplicated, block: B:388:0x05ed  */
    /* JADX WARN: Code duplicated, block: B:406:0x062a  */
    /* JADX WARN: Code duplicated, block: B:424:0x066a  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:449:0x070f  */
    /* JADX WARN: Code duplicated, block: B:467:0x0750  */
    /* JADX WARN: Code duplicated, block: B:485:0x0795  */
    /* JADX WARN: Code duplicated, block: B:512:0x0818  */
    /* JADX WARN: Code duplicated, block: B:528:0x085c  */
    /* JADX WARN: Code duplicated, block: B:544:0x089b  */
    /* JADX WARN: Code duplicated, block: B:566:0x08e7  */
    /* JADX WARN: Code duplicated, block: B:61:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:81:0x0149  */
    /* JADX WARN: Code duplicated, block: B:9:0x0026  */
    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        jgg jggVar;
        mgg mggVar;
        ogg oggVar;
        zlg zlgVar;
        uog uogVar;
        a3h a3hVar;
        mph mphVar;
        sph sphVar;
        zph zphVar;
        xqh xqhVar;
        irh irhVar;
        krh krhVar;
        d5i d5iVar;
        f5i f5iVar;
        h5i h5iVar;
        j5i j5iVar;
        l5i l5iVar;
        n5i n5iVar;
        p5i p5iVar;
        q9i q9iVar;
        o9i o9iVar;
        hgi hgiVar;
        uji ujiVar;
        h220 h220Var;
        gki gkiVar;
        oki okiVar;
        ski skiVar;
        gni gniVar;
        ngv lgvVar;
        hqi hqiVar;
        sqi sqiVar;
        xxi xxiVar;
        u0j u0jVar;
        byte b = this.b;
        add addVar = this.c;
        int i = 1;
        switch (b) {
            case 0:
                if (continuation instanceof jgg) {
                    jggVar = (jgg) continuation;
                    int i2 = jggVar.i;
                    if ((i2 & Level.ALL_INT) != 0) {
                        jggVar.i = i2 - Level.ALL_INT;
                    } else {
                        jggVar = new jgg(this, continuation);
                    }
                } else {
                    jggVar = new jgg(this, continuation);
                }
                Object obj2 = jggVar.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i3 = jggVar.i;
                if (i3 == 0) {
                    hzg.W(obj2);
                    tfg tfgVar = ((zi) obj).b;
                    jggVar.i = 1;
                    if (addVar.emit(tfgVar, jggVar) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (i3 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj2);
                }
                return Unit.a;
            case 1:
                if (continuation instanceof mgg) {
                    mggVar = (mgg) continuation;
                    int i4 = mggVar.i;
                    if ((i4 & Level.ALL_INT) != 0) {
                        mggVar.i = i4 - Level.ALL_INT;
                    } else {
                        mggVar = new mgg(this, continuation);
                    }
                } else {
                    mggVar = new mgg(this, continuation);
                }
                Object obj3 = mggVar.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i5 = mggVar.i;
                if (i5 == 0) {
                    hzg.W(obj3);
                    fj fjVar = ((zi) obj).c;
                    Long l = fjVar != null ? new Long(fjVar.a) : null;
                    mggVar.i = 1;
                    if (addVar.emit(l, mggVar) == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (i5 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj3);
                }
                return Unit.a;
            case 2:
                if (continuation instanceof ogg) {
                    oggVar = (ogg) continuation;
                    int i6 = oggVar.i;
                    if ((i6 & Level.ALL_INT) != 0) {
                        oggVar.i = i6 - Level.ALL_INT;
                    } else {
                        oggVar = new ogg(this, continuation);
                    }
                } else {
                    oggVar = new ogg(this, continuation);
                }
                Object obj4 = oggVar.h;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                int i7 = oggVar.i;
                if (i7 == 0) {
                    hzg.W(obj4);
                    tfg tfgVar2 = ((zi) obj).b;
                    oggVar.i = 1;
                    if (addVar.emit(tfgVar2, oggVar) == vo6Var3) {
                        return vo6Var3;
                    }
                } else {
                    if (i7 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj4);
                }
                return Unit.a;
            case 3:
                if (continuation instanceof zlg) {
                    zlgVar = (zlg) continuation;
                    int i8 = zlgVar.i;
                    if ((i8 & Level.ALL_INT) != 0) {
                        zlgVar.i = i8 - Level.ALL_INT;
                    } else {
                        zlgVar = new zlg(this, continuation);
                    }
                } else {
                    zlgVar = new zlg(this, continuation);
                }
                Object obj5 = zlgVar.h;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                int i9 = zlgVar.i;
                if (i9 == 0) {
                    hzg.W(obj5);
                    Long l2 = new Long(((sm2) obj).a);
                    zlgVar.i = 1;
                    if (addVar.emit(l2, zlgVar) == vo6Var4) {
                        return vo6Var4;
                    }
                } else {
                    if (i9 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj5);
                }
                return Unit.a;
            case 4:
                if (continuation instanceof uog) {
                    uogVar = (uog) continuation;
                    int i10 = uogVar.i;
                    if ((i10 & Level.ALL_INT) != 0) {
                        uogVar.i = i10 - Level.ALL_INT;
                    } else {
                        uogVar = new uog(this, continuation);
                    }
                } else {
                    uogVar = new uog(this, continuation);
                }
                Object obj6 = uogVar.h;
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                int i11 = uogVar.i;
                if (i11 == 0) {
                    hzg.W(obj6);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj7 : (List) obj) {
                        if (((e120) obj7).c == x120.Trail) {
                            arrayList.add(obj7);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        phd.g(((e120) it.next()).a, arrayList2);
                    }
                    Set setQ0 = CollectionsKt.Q0(arrayList2);
                    uogVar.i = 1;
                    if (addVar.emit(setQ0, uogVar) == vo6Var5) {
                        return vo6Var5;
                    }
                } else {
                    if (i11 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj6);
                }
                return Unit.a;
            case 5:
                if (continuation instanceof a3h) {
                    a3hVar = (a3h) continuation;
                    int i12 = a3hVar.i;
                    if ((i12 & Level.ALL_INT) != 0) {
                        a3hVar.i = i12 - Level.ALL_INT;
                    } else {
                        a3hVar = new a3h(this, continuation);
                    }
                } else {
                    a3hVar = new a3h(this, continuation);
                }
                Object obj8 = a3hVar.h;
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                int i13 = a3hVar.i;
                if (i13 == 0) {
                    hzg.W(obj8);
                    if (!Intrinsics.f((d4y) obj, c4y.a)) {
                        a3hVar.i = 1;
                        if (addVar.emit(obj, a3hVar) == vo6Var6) {
                            return vo6Var6;
                        }
                    }
                } else {
                    if (i13 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj8);
                }
                return Unit.a;
            case 6:
                if (continuation instanceof mph) {
                    mphVar = (mph) continuation;
                    int i14 = mphVar.i;
                    if ((i14 & Level.ALL_INT) != 0) {
                        mphVar.i = i14 - Level.ALL_INT;
                    } else {
                        mphVar = new mph(this, continuation);
                    }
                } else {
                    mphVar = new mph(this, continuation);
                }
                Object obj9 = mphVar.h;
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                int i15 = mphVar.i;
                if (i15 == 0) {
                    hzg.W(obj9);
                    if (((c84) obj) instanceof b84) {
                        mphVar.i = 1;
                        if (addVar.emit(obj, mphVar) == vo6Var7) {
                            return vo6Var7;
                        }
                    }
                } else {
                    if (i15 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj9);
                }
                return Unit.a;
            case 7:
                if (continuation instanceof sph) {
                    sphVar = (sph) continuation;
                    int i16 = sphVar.i;
                    if ((i16 & Level.ALL_INT) != 0) {
                        sphVar.i = i16 - Level.ALL_INT;
                    } else {
                        sphVar = new sph(this, continuation);
                    }
                } else {
                    sphVar = new sph(this, continuation);
                }
                Object obj10 = sphVar.h;
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                int i17 = sphVar.i;
                if (i17 == 0) {
                    hzg.W(obj10);
                    List list = (List) obj;
                    list.getClass();
                    List<ypa> list2 = list;
                    ArrayList arrayList3 = new ArrayList(jz4.q(10, list2));
                    for (ypa ypaVar : list2) {
                        long j = ypaVar.b;
                        qph qphVar = ypaVar.f;
                        vie vieVar = new vie(qphVar.a, qphVar.b, new n3l(qphVar.c));
                        String str = ypaVar.c;
                        Double d = ypaVar.g;
                        double dDoubleValue = d != null ? d.doubleValue() : 0.0d;
                        kqq kqqVar = lqq.Companion;
                        String str2 = ypaVar.d;
                        kqqVar.getClass();
                        arrayList3.add(new dz1(j, vieVar, str, dDoubleValue, kqq.a(str2), ypaVar.j, ypaVar.e));
                        i = 1;
                    }
                    sphVar.i = i;
                    if (addVar.emit(arrayList3, sphVar) == vo6Var8) {
                        return vo6Var8;
                    }
                } else {
                    if (i17 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj10);
                }
                return Unit.a;
            case 8:
                if (continuation instanceof zph) {
                    zphVar = (zph) continuation;
                    int i18 = zphVar.i;
                    if ((i18 & Level.ALL_INT) != 0) {
                        zphVar.i = i18 - Level.ALL_INT;
                    } else {
                        zphVar = new zph(this, continuation);
                    }
                } else {
                    zphVar = new zph(this, continuation);
                }
                Object obj11 = zphVar.h;
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                int i19 = zphVar.i;
                if (i19 == 0) {
                    hzg.W(obj11);
                    if (((c84) obj) instanceof b84) {
                        zphVar.i = 1;
                        if (addVar.emit(obj, zphVar) == vo6Var9) {
                            return vo6Var9;
                        }
                    }
                } else {
                    if (i19 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj11);
                }
                return Unit.a;
            case 9:
                if (continuation instanceof xqh) {
                    xqhVar = (xqh) continuation;
                    int i20 = xqhVar.i;
                    if ((i20 & Level.ALL_INT) != 0) {
                        xqhVar.i = i20 - Level.ALL_INT;
                    } else {
                        xqhVar = new xqh(this, continuation);
                    }
                } else {
                    xqhVar = new xqh(this, continuation);
                }
                Object obj12 = xqhVar.h;
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                int i21 = xqhVar.i;
                if (i21 == 0) {
                    hzg.W(obj12);
                    if (obj instanceof ar9) {
                        xqhVar.i = 1;
                        if (addVar.emit(obj, xqhVar) == vo6Var10) {
                            return vo6Var10;
                        }
                    }
                } else {
                    if (i21 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj12);
                }
                return Unit.a;
            case 10:
                if (continuation instanceof irh) {
                    irhVar = (irh) continuation;
                    int i22 = irhVar.i;
                    if ((i22 & Level.ALL_INT) != 0) {
                        irhVar.i = i22 - Level.ALL_INT;
                    } else {
                        irhVar = new irh(this, continuation);
                    }
                } else {
                    irhVar = new irh(this, continuation);
                }
                Object obj13 = irhVar.h;
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                int i23 = irhVar.i;
                if (i23 == 0) {
                    hzg.W(obj13);
                    if (((Boolean) obj).booleanValue()) {
                        irhVar.i = 1;
                        if (addVar.emit(obj, irhVar) == vo6Var11) {
                            return vo6Var11;
                        }
                    }
                } else {
                    if (i23 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj13);
                }
                return Unit.a;
            case 11:
                if (continuation instanceof krh) {
                    krhVar = (krh) continuation;
                    int i24 = krhVar.i;
                    if ((i24 & Level.ALL_INT) != 0) {
                        krhVar.i = i24 - Level.ALL_INT;
                    } else {
                        krhVar = new krh(this, continuation);
                    }
                } else {
                    krhVar = new krh(this, continuation);
                }
                Object obj14 = krhVar.h;
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                int i25 = krhVar.i;
                if (i25 == 0) {
                    hzg.W(obj14);
                    Pair pair = (Pair) obj;
                    Boolean boolValueOf = Boolean.valueOf(((Boolean) pair.b).booleanValue() || ((Boolean) pair.c).booleanValue());
                    krhVar.i = 1;
                    if (addVar.emit(boolValueOf, krhVar) == vo6Var12) {
                        return vo6Var12;
                    }
                } else {
                    if (i25 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj14);
                }
                return Unit.a;
            case 12:
                if (continuation instanceof d5i) {
                    d5iVar = (d5i) continuation;
                    int i26 = d5iVar.i;
                    if ((i26 & Level.ALL_INT) != 0) {
                        d5iVar.i = i26 - Level.ALL_INT;
                    } else {
                        d5iVar = new d5i(this, continuation);
                    }
                } else {
                    d5iVar = new d5i(this, continuation);
                }
                Object obj15 = d5iVar.h;
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                int i27 = d5iVar.i;
                if (i27 == 0) {
                    hzg.W(obj15);
                    rie rieVar = ((h5n) obj).a;
                    d5iVar.i = 1;
                    if (addVar.emit(rieVar, d5iVar) == vo6Var13) {
                        return vo6Var13;
                    }
                } else {
                    if (i27 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj15);
                }
                return Unit.a;
            case 13:
                if (continuation instanceof f5i) {
                    f5iVar = (f5i) continuation;
                    int i28 = f5iVar.i;
                    if ((i28 & Level.ALL_INT) != 0) {
                        f5iVar.i = i28 - Level.ALL_INT;
                    } else {
                        f5iVar = new f5i(this, continuation);
                    }
                } else {
                    f5iVar = new f5i(this, continuation);
                }
                Object obj16 = f5iVar.h;
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                int i29 = f5iVar.i;
                if (i29 == 0) {
                    hzg.W(obj16);
                    if (obj instanceof rxj) {
                        f5iVar.i = 1;
                        if (addVar.emit(obj, f5iVar) == vo6Var14) {
                            return vo6Var14;
                        }
                    }
                } else {
                    if (i29 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj16);
                }
                return Unit.a;
            case 14:
                if (continuation instanceof h5i) {
                    h5iVar = (h5i) continuation;
                    int i30 = h5iVar.i;
                    if ((i30 & Level.ALL_INT) != 0) {
                        h5iVar.i = i30 - Level.ALL_INT;
                    } else {
                        h5iVar = new h5i(this, continuation);
                    }
                } else {
                    h5iVar = new h5i(this, continuation);
                }
                Object obj17 = h5iVar.h;
                vo6 vo6Var15 = vo6.COROUTINE_SUSPENDED;
                int i31 = h5iVar.i;
                if (i31 == 0) {
                    hzg.W(obj17);
                    if (obj instanceof oxj) {
                        h5iVar.i = 1;
                        if (addVar.emit(obj, h5iVar) == vo6Var15) {
                            return vo6Var15;
                        }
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
                if (continuation instanceof j5i) {
                    j5iVar = (j5i) continuation;
                    int i32 = j5iVar.i;
                    if ((i32 & Level.ALL_INT) != 0) {
                        j5iVar.i = i32 - Level.ALL_INT;
                    } else {
                        j5iVar = new j5i(this, continuation);
                    }
                } else {
                    j5iVar = new j5i(this, continuation);
                }
                Object obj18 = j5iVar.h;
                vo6 vo6Var16 = vo6.COROUTINE_SUSPENDED;
                int i33 = j5iVar.i;
                if (i33 == 0) {
                    hzg.W(obj18);
                    Unit unit = Unit.a;
                    j5iVar.i = 1;
                    if (addVar.emit(unit, j5iVar) == vo6Var16) {
                        return vo6Var16;
                    }
                } else {
                    if (i33 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj18);
                }
                return Unit.a;
            case 16:
                if (continuation instanceof l5i) {
                    l5iVar = (l5i) continuation;
                    int i34 = l5iVar.i;
                    if ((i34 & Level.ALL_INT) != 0) {
                        l5iVar.i = i34 - Level.ALL_INT;
                    } else {
                        l5iVar = new l5i(this, continuation);
                    }
                } else {
                    l5iVar = new l5i(this, continuation);
                }
                Object obj19 = l5iVar.h;
                vo6 vo6Var17 = vo6.COROUTINE_SUSPENDED;
                int i35 = l5iVar.i;
                if (i35 == 0) {
                    hzg.W(obj19);
                    Unit unit2 = Unit.a;
                    l5iVar.i = 1;
                    if (addVar.emit(unit2, l5iVar) == vo6Var17) {
                        return vo6Var17;
                    }
                } else {
                    if (i35 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj19);
                }
                return Unit.a;
            case 17:
                if (continuation instanceof n5i) {
                    n5iVar = (n5i) continuation;
                    int i36 = n5iVar.i;
                    if ((i36 & Level.ALL_INT) != 0) {
                        n5iVar.i = i36 - Level.ALL_INT;
                    } else {
                        n5iVar = new n5i(this, continuation);
                    }
                } else {
                    n5iVar = new n5i(this, continuation);
                }
                Object obj20 = n5iVar.h;
                vo6 vo6Var18 = vo6.COROUTINE_SUSPENDED;
                int i37 = n5iVar.i;
                if (i37 == 0) {
                    hzg.W(obj20);
                    Unit unit3 = Unit.a;
                    n5iVar.i = 1;
                    if (addVar.emit(unit3, n5iVar) == vo6Var18) {
                        return vo6Var18;
                    }
                } else {
                    if (i37 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj20);
                }
                return Unit.a;
            case 18:
                if (continuation instanceof p5i) {
                    p5iVar = (p5i) continuation;
                    int i38 = p5iVar.i;
                    if ((i38 & Level.ALL_INT) != 0) {
                        p5iVar.i = i38 - Level.ALL_INT;
                    } else {
                        p5iVar = new p5i(this, continuation);
                    }
                } else {
                    p5iVar = new p5i(this, continuation);
                }
                Object obj21 = p5iVar.h;
                vo6 vo6Var19 = vo6.COROUTINE_SUSPENDED;
                int i39 = p5iVar.i;
                if (i39 == 0) {
                    hzg.W(obj21);
                    Boolean boolValueOf2 = Boolean.valueOf(((hxj) obj).c == n4k.INTEGRATED);
                    p5iVar.i = 1;
                    if (addVar.emit(boolValueOf2, p5iVar) == vo6Var19) {
                        return vo6Var19;
                    }
                } else {
                    if (i39 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj21);
                }
                return Unit.a;
            case 19:
                if (continuation instanceof q9i) {
                    q9iVar = (q9i) continuation;
                    int i40 = q9iVar.i;
                    if ((i40 & Level.ALL_INT) != 0) {
                        q9iVar.i = i40 - Level.ALL_INT;
                    } else {
                        q9iVar = new q9i(this, continuation);
                    }
                } else {
                    q9iVar = new q9i(this, continuation);
                }
                Object obj22 = q9iVar.h;
                vo6 vo6Var20 = vo6.COROUTINE_SUSPENDED;
                int i41 = q9iVar.i;
                if (i41 != 0) {
                    if (i41 == 1) {
                        hzg.W(obj22);
                        return Unit.a;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj22);
                onx onxVar = (onx) obj;
                if (Intrinsics.f(onxVar, jnx.INSTANCE)) {
                    o9iVar = o9i.Lite;
                } else if (Intrinsics.f(onxVar, mnx.INSTANCE)) {
                    o9iVar = o9i.Plus;
                } else {
                    if (!Intrinsics.f(onxVar, lnx.INSTANCE)) {
                        k530.a();
                        return null;
                    }
                    o9iVar = o9i.Peak;
                }
                q9iVar.i = 1;
                if (addVar.emit(o9iVar, q9iVar) == vo6Var20) {
                    return vo6Var20;
                }
                return Unit.a;
            case 20:
                if (continuation instanceof hgi) {
                    hgiVar = (hgi) continuation;
                    int i42 = hgiVar.i;
                    if ((i42 & Level.ALL_INT) != 0) {
                        hgiVar.i = i42 - Level.ALL_INT;
                    } else {
                        hgiVar = new hgi(this, continuation);
                    }
                } else {
                    hgiVar = new hgi(this, continuation);
                }
                Object obj23 = hgiVar.h;
                vo6 vo6Var21 = vo6.COROUTINE_SUSPENDED;
                int i43 = hgiVar.i;
                if (i43 == 0) {
                    hzg.W(obj23);
                    if (iz4.j(agi.a, bgi.a).contains((egi) obj)) {
                        hgiVar.i = 1;
                        if (addVar.emit(obj, hgiVar) == vo6Var21) {
                            return vo6Var21;
                        }
                    }
                } else {
                    if (i43 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj23);
                }
                return Unit.a;
            case 21:
                if (continuation instanceof uji) {
                    ujiVar = (uji) continuation;
                    int i44 = ujiVar.i;
                    if ((i44 & Level.ALL_INT) != 0) {
                        ujiVar.i = i44 - Level.ALL_INT;
                    } else {
                        ujiVar = new uji(this, continuation);
                    }
                } else {
                    ujiVar = new uji(this, continuation);
                }
                Object obj24 = ujiVar.h;
                vo6 vo6Var22 = vo6.COROUTINE_SUSPENDED;
                int i45 = ujiVar.i;
                if (i45 != 0) {
                    if (i45 == 1) {
                        hzg.W(obj24);
                        return Unit.a;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj24);
                g220 g220Var = (g220) obj;
                if (g220Var != null) {
                    if (g220Var instanceof e220) {
                        h220Var = h220.e;
                    } else if (g220Var instanceof f220) {
                        h220Var = ((f220) g220Var).a;
                    }
                    ujiVar.i = 1;
                    if (addVar.emit(h220Var, ujiVar) == vo6Var22) {
                        return vo6Var22;
                    }
                    return Unit.a;
                }
                k530.a();
                return null;
            case 22:
                if (continuation instanceof gki) {
                    gkiVar = (gki) continuation;
                    int i46 = gkiVar.i;
                    if ((i46 & Level.ALL_INT) != 0) {
                        gkiVar.i = i46 - Level.ALL_INT;
                    } else {
                        gkiVar = new gki(this, continuation);
                    }
                } else {
                    gkiVar = new gki(this, continuation);
                }
                Object obj25 = gkiVar.h;
                vo6 vo6Var23 = vo6.COROUTINE_SUSPENDED;
                int i47 = gkiVar.i;
                if (i47 == 0) {
                    hzg.W(obj25);
                    y7k y7kVar = new y7k(true, ((guj) obj).b);
                    gkiVar.i = 1;
                    if (addVar.emit(y7kVar, gkiVar) == vo6Var23) {
                        return vo6Var23;
                    }
                } else {
                    if (i47 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj25);
                }
                return Unit.a;
            case 23:
                if (continuation instanceof oki) {
                    okiVar = (oki) continuation;
                    int i48 = okiVar.i;
                    if ((i48 & Level.ALL_INT) != 0) {
                        okiVar.i = i48 - Level.ALL_INT;
                    } else {
                        okiVar = new oki(this, continuation);
                    }
                } else {
                    okiVar = new oki(this, continuation);
                }
                Object obj26 = okiVar.h;
                vo6 vo6Var24 = vo6.COROUTINE_SUSPENDED;
                int i49 = okiVar.i;
                if (i49 == 0) {
                    hzg.W(obj26);
                    List list3 = ((eli) obj).d;
                    okiVar.i = 1;
                    if (addVar.emit(list3, okiVar) == vo6Var24) {
                        return vo6Var24;
                    }
                } else {
                    if (i49 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj26);
                }
                return Unit.a;
            case 24:
                if (continuation instanceof ski) {
                    skiVar = (ski) continuation;
                    int i50 = skiVar.i;
                    if ((i50 & Level.ALL_INT) != 0) {
                        skiVar.i = i50 - Level.ALL_INT;
                    } else {
                        skiVar = new ski(this, continuation);
                    }
                } else {
                    skiVar = new ski(this, continuation);
                }
                Object obj27 = skiVar.h;
                vo6 vo6Var25 = vo6.COROUTINE_SUSPENDED;
                int i51 = skiVar.i;
                if (i51 == 0) {
                    hzg.W(obj27);
                    List list4 = ((eli) obj).a;
                    skiVar.i = 1;
                    if (addVar.emit(list4, skiVar) == vo6Var25) {
                        return vo6Var25;
                    }
                } else {
                    if (i51 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj27);
                }
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                if (continuation instanceof gni) {
                    gniVar = (gni) continuation;
                    int i52 = gniVar.i;
                    if ((i52 & Level.ALL_INT) != 0) {
                        gniVar.i = i52 - Level.ALL_INT;
                    } else {
                        gniVar = new gni(this, continuation);
                    }
                } else {
                    gniVar = new gni(this, continuation);
                }
                Object obj28 = gniVar.h;
                vo6 vo6Var26 = vo6.COROUTINE_SUSPENDED;
                int i53 = gniVar.i;
                if (i53 != 0) {
                    if (i53 == 1) {
                        hzg.W(obj28);
                        return Unit.a;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj28);
                List<goi> list5 = (List) obj;
                ArrayList arrayList4 = new ArrayList(jz4.q(10, list5));
                for (goi goiVar : list5) {
                    String strG = goiVar.g();
                    String strB = goiVar.b();
                    if (goiVar instanceof foi) {
                        lgvVar = kgv.a;
                    } else if (goiVar instanceof eoi) {
                        lgvVar = mgv.a;
                    } else {
                        if (!(goiVar instanceof doi)) {
                            k530.a();
                            return null;
                        }
                        doi doiVar = (doi) goiVar;
                        String str3 = doiVar.b;
                        ListId listId = doiVar.a;
                        lgvVar = new lgv(str3, listId.b, listId.c);
                    }
                    arrayList4.add(new xc(strG, strB, lgvVar));
                }
                gniVar.i = 1;
                if (addVar.emit(arrayList4, gniVar) == vo6Var26) {
                    return vo6Var26;
                }
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                if (continuation instanceof hqi) {
                    hqiVar = (hqi) continuation;
                    int i54 = hqiVar.i;
                    if ((i54 & Level.ALL_INT) != 0) {
                        hqiVar.i = i54 - Level.ALL_INT;
                    } else {
                        hqiVar = new hqi(this, continuation);
                    }
                } else {
                    hqiVar = new hqi(this, continuation);
                }
                Object obj29 = hqiVar.h;
                vo6 vo6Var27 = vo6.COROUTINE_SUSPENDED;
                int i55 = hqiVar.i;
                if (i55 == 0) {
                    hzg.W(obj29);
                    List list6 = (List) obj;
                    ArrayList arrayList5 = new ArrayList(jz4.q(10, list6));
                    Iterator it2 = list6.iterator();
                    while (it2.hasNext()) {
                        arrayList5.add(new og6((goi) it2.next()));
                    }
                    hqiVar.i = 1;
                    if (addVar.emit(arrayList5, hqiVar) == vo6Var27) {
                        return vo6Var27;
                    }
                } else {
                    if (i55 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj29);
                }
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                if (continuation instanceof sqi) {
                    sqiVar = (sqi) continuation;
                    int i56 = sqiVar.i;
                    if ((i56 & Level.ALL_INT) != 0) {
                        sqiVar.i = i56 - Level.ALL_INT;
                    } else {
                        sqiVar = new sqi(this, continuation);
                    }
                } else {
                    sqiVar = new sqi(this, continuation);
                }
                Object obj30 = sqiVar.h;
                vo6 vo6Var28 = vo6.COROUTINE_SUSPENDED;
                int i57 = sqiVar.i;
                if (i57 == 0) {
                    hzg.W(obj30);
                    if (((Boolean) obj).booleanValue()) {
                        sqiVar.i = 1;
                        if (addVar.emit(obj, sqiVar) == vo6Var28) {
                            return vo6Var28;
                        }
                    }
                } else {
                    if (i57 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj30);
                }
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                if (continuation instanceof xxi) {
                    xxiVar = (xxi) continuation;
                    int i58 = xxiVar.i;
                    if ((i58 & Level.ALL_INT) != 0) {
                        xxiVar.i = i58 - Level.ALL_INT;
                    } else {
                        xxiVar = new xxi(this, continuation);
                    }
                } else {
                    xxiVar = new xxi(this, continuation);
                }
                Object obj31 = xxiVar.h;
                vo6 vo6Var29 = vo6.COROUTINE_SUSPENDED;
                int i59 = xxiVar.i;
                if (i59 == 0) {
                    hzg.W(obj31);
                    if (!(((vfm) obj) instanceof sfm)) {
                        xxiVar.i = 1;
                        if (addVar.emit(obj, xxiVar) == vo6Var29) {
                            return vo6Var29;
                        }
                    }
                } else {
                    if (i59 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj31);
                }
                return Unit.a;
            default:
                if (continuation instanceof u0j) {
                    u0jVar = (u0j) continuation;
                    int i60 = u0jVar.i;
                    if ((i60 & Level.ALL_INT) != 0) {
                        u0jVar.i = i60 - Level.ALL_INT;
                    } else {
                        u0jVar = new u0j(this, continuation);
                    }
                } else {
                    u0jVar = new u0j(this, continuation);
                }
                Object obj32 = u0jVar.h;
                vo6 vo6Var30 = vo6.COROUTINE_SUSPENDED;
                int i61 = u0jVar.i;
                if (i61 == 0) {
                    hzg.W(obj32);
                    f220 f220Var = new f220((h220) obj);
                    u0jVar.i = 1;
                    if (addVar.emit(f220Var, u0jVar) == vo6Var30) {
                        return vo6Var30;
                    }
                } else {
                    if (i61 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj32);
                }
                return Unit.a;
        }
    }

    public /* synthetic */ kgg(add addVar, byte b) {
        this.b = b;
        this.c = addVar;
    }
}
