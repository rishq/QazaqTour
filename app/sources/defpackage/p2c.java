package defpackage;

import ch.qos.logback.classic.Level;
import io.netty.handler.codec.http.HttpConstants;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class p2c implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ add c;

    public p2c(add addVar, fac facVar) {
        this.b = HttpConstants.CR;
        this.c = addVar;
    }

    /* JADX WARN: Code duplicated, block: B:109:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:125:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:141:0x0226  */
    /* JADX WARN: Code duplicated, block: B:157:0x0262  */
    /* JADX WARN: Code duplicated, block: B:176:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:192:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:208:0x0332  */
    /* JADX WARN: Code duplicated, block: B:224:0x0374  */
    /* JADX WARN: Code duplicated, block: B:242:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:276:0x044b  */
    /* JADX WARN: Code duplicated, block: B:27:0x0069  */
    /* JADX WARN: Code duplicated, block: B:332:0x0526  */
    /* JADX WARN: Code duplicated, block: B:357:0x0581  */
    /* JADX WARN: Code duplicated, block: B:373:0x05c5  */
    /* JADX WARN: Code duplicated, block: B:389:0x0609  */
    /* JADX WARN: Code duplicated, block: B:405:0x0649  */
    /* JADX WARN: Code duplicated, block: B:421:0x0685  */
    /* JADX WARN: Code duplicated, block: B:437:0x06c5  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:456:0x0706  */
    /* JADX WARN: Code duplicated, block: B:475:0x0747  */
    /* JADX WARN: Code duplicated, block: B:491:0x078c  */
    /* JADX WARN: Code duplicated, block: B:512:0x07d9  */
    /* JADX WARN: Code duplicated, block: B:528:0x081d  */
    /* JADX WARN: Code duplicated, block: B:544:0x085d  */
    /* JADX WARN: Code duplicated, block: B:560:0x0899  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:77:0x012a  */
    /* JADX WARN: Code duplicated, block: B:93:0x0170  */
    /* JADX WARN: Code duplicated, block: B:9:0x0024  */
    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        o2c o2cVar;
        r2c r2cVar;
        t2c t2cVar;
        v2c v2cVar;
        x2c x2cVar;
        z2c z2cVar;
        b3c b3cVar;
        d3c d3cVar;
        f3c f3cVar;
        h3c h3cVar;
        j3c j3cVar;
        l3c l3cVar;
        n3c n3cVar;
        eac eacVar;
        v1d v1dVar;
        vn9 rn9Var;
        x1d x1dVar;
        o2d o2dVar;
        r2d r2dVar;
        p8d p8dVar;
        r8d r8dVar;
        t8d t8dVar;
        v8d v8dVar;
        x8d x8dVar;
        a9d a9dVar;
        aad aadVar;
        gad gadVar;
        iad iadVar;
        sad sadVar;
        fod fodVar;
        xod xodVar;
        byte b = this.b;
        boolean z = false;
        add addVar = this.c;
        uac uacVar = null;
        switch (b) {
            case 0:
                if (continuation instanceof o2c) {
                    o2cVar = (o2c) continuation;
                    int i = o2cVar.i;
                    if ((i & Level.ALL_INT) != 0) {
                        o2cVar.i = i - Level.ALL_INT;
                    } else {
                        o2cVar = new o2c(this, continuation);
                    }
                } else {
                    o2cVar = new o2c(this, continuation);
                }
                Object obj2 = o2cVar.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = o2cVar.i;
                if (i2 == 0) {
                    hzg.W(obj2);
                    Boolean boolValueOf = Boolean.valueOf(((r3c) obj).g.a);
                    o2cVar.i = 1;
                    if (addVar.emit(boolValueOf, o2cVar) == vo6Var) {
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
                if (continuation instanceof r2c) {
                    r2cVar = (r2c) continuation;
                    int i3 = r2cVar.i;
                    if ((i3 & Level.ALL_INT) != 0) {
                        r2cVar.i = i3 - Level.ALL_INT;
                    } else {
                        r2cVar = new r2c(this, continuation);
                    }
                } else {
                    r2cVar = new r2c(this, continuation);
                }
                Object obj3 = r2cVar.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = r2cVar.i;
                if (i4 == 0) {
                    hzg.W(obj3);
                    iap iapVar = ((r3c) obj).m;
                    r2cVar.i = 1;
                    if (addVar.emit(iapVar, r2cVar) == vo6Var2) {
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
                if (continuation instanceof t2c) {
                    t2cVar = (t2c) continuation;
                    int i5 = t2cVar.i;
                    if ((i5 & Level.ALL_INT) != 0) {
                        t2cVar.i = i5 - Level.ALL_INT;
                    } else {
                        t2cVar = new t2c(this, continuation);
                    }
                } else {
                    t2cVar = new t2c(this, continuation);
                }
                Object obj4 = t2cVar.h;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                int i6 = t2cVar.i;
                if (i6 == 0) {
                    hzg.W(obj4);
                    List listM0 = CollectionsKt.M0((Set) obj);
                    t2cVar.i = 1;
                    if (addVar.emit(listM0, t2cVar) == vo6Var3) {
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
                if (continuation instanceof v2c) {
                    v2cVar = (v2c) continuation;
                    int i7 = v2cVar.i;
                    if ((i7 & Level.ALL_INT) != 0) {
                        v2cVar.i = i7 - Level.ALL_INT;
                    } else {
                        v2cVar = new v2c(this, continuation);
                    }
                } else {
                    v2cVar = new v2c(this, continuation);
                }
                Object obj5 = v2cVar.h;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                int i8 = v2cVar.i;
                if (i8 == 0) {
                    hzg.W(obj5);
                    Boolean boolValueOf2 = Boolean.valueOf(((r3c) obj).n.k());
                    v2cVar.i = 1;
                    if (addVar.emit(boolValueOf2, v2cVar) == vo6Var4) {
                        return vo6Var4;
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
                if (continuation instanceof x2c) {
                    x2cVar = (x2c) continuation;
                    int i9 = x2cVar.i;
                    if ((i9 & Level.ALL_INT) != 0) {
                        x2cVar.i = i9 - Level.ALL_INT;
                    } else {
                        x2cVar = new x2c(this, continuation);
                    }
                } else {
                    x2cVar = new x2c(this, continuation);
                }
                Object obj6 = x2cVar.h;
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                int i10 = x2cVar.i;
                if (i10 == 0) {
                    hzg.W(obj6);
                    qv20 qv20Var = (qv20) obj;
                    if (qv20Var.d && !qv20Var.f.b.isEmpty()) {
                        z = true;
                    }
                    Boolean boolValueOf3 = Boolean.valueOf(z);
                    x2cVar.i = 1;
                    if (addVar.emit(boolValueOf3, x2cVar) == vo6Var5) {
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
                if (continuation instanceof z2c) {
                    z2cVar = (z2c) continuation;
                    int i11 = z2cVar.i;
                    if ((i11 & Level.ALL_INT) != 0) {
                        z2cVar.i = i11 - Level.ALL_INT;
                    } else {
                        z2cVar = new z2c(this, continuation);
                    }
                } else {
                    z2cVar = new z2c(this, continuation);
                }
                Object obj7 = z2cVar.h;
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                int i12 = z2cVar.i;
                if (i12 == 0) {
                    hzg.W(obj7);
                    Boolean boolValueOf4 = Boolean.valueOf(!((tfg) obj).b.isEmpty());
                    z2cVar.i = 1;
                    if (addVar.emit(boolValueOf4, z2cVar) == vo6Var6) {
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
                if (continuation instanceof b3c) {
                    b3cVar = (b3c) continuation;
                    int i13 = b3cVar.i;
                    if ((i13 & Level.ALL_INT) != 0) {
                        b3cVar.i = i13 - Level.ALL_INT;
                    } else {
                        b3cVar = new b3c(this, continuation);
                    }
                } else {
                    b3cVar = new b3c(this, continuation);
                }
                Object obj8 = b3cVar.h;
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                int i14 = b3cVar.i;
                if (i14 == 0) {
                    hzg.W(obj8);
                    Boolean boolValueOf5 = Boolean.valueOf(((vrb) obj) != null);
                    b3cVar.i = 1;
                    if (addVar.emit(boolValueOf5, b3cVar) == vo6Var7) {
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
                if (continuation instanceof d3c) {
                    d3cVar = (d3c) continuation;
                    int i15 = d3cVar.i;
                    if ((i15 & Level.ALL_INT) != 0) {
                        d3cVar.i = i15 - Level.ALL_INT;
                    } else {
                        d3cVar = new d3c(this, continuation);
                    }
                } else {
                    d3cVar = new d3c(this, continuation);
                }
                Object obj9 = d3cVar.h;
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                int i16 = d3cVar.i;
                if (i16 == 0) {
                    hzg.W(obj9);
                    Boolean boolValueOf6 = Boolean.valueOf(((wrb) obj) != null);
                    d3cVar.i = 1;
                    if (addVar.emit(boolValueOf6, d3cVar) == vo6Var8) {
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
                if (continuation instanceof f3c) {
                    f3cVar = (f3c) continuation;
                    int i17 = f3cVar.i;
                    if ((i17 & Level.ALL_INT) != 0) {
                        f3cVar.i = i17 - Level.ALL_INT;
                    } else {
                        f3cVar = new f3c(this, continuation);
                    }
                } else {
                    f3cVar = new f3c(this, continuation);
                }
                Object obj10 = f3cVar.h;
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                int i18 = f3cVar.i;
                if (i18 == 0) {
                    hzg.W(obj10);
                    Boolean boolValueOf7 = Boolean.valueOf(((ftb) obj) instanceof btb);
                    f3cVar.i = 1;
                    if (addVar.emit(boolValueOf7, f3cVar) == vo6Var9) {
                        return vo6Var9;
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
                if (continuation instanceof h3c) {
                    h3cVar = (h3c) continuation;
                    int i19 = h3cVar.i;
                    if ((i19 & Level.ALL_INT) != 0) {
                        h3cVar.i = i19 - Level.ALL_INT;
                    } else {
                        h3cVar = new h3c(this, continuation);
                    }
                } else {
                    h3cVar = new h3c(this, continuation);
                }
                Object obj11 = h3cVar.h;
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                int i20 = h3cVar.i;
                if (i20 == 0) {
                    hzg.W(obj11);
                    Map map = ((r3c) obj).l;
                    h3cVar.i = 1;
                    if (addVar.emit(map, h3cVar) == vo6Var10) {
                        return vo6Var10;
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
                if (continuation instanceof j3c) {
                    j3cVar = (j3c) continuation;
                    int i21 = j3cVar.i;
                    if ((i21 & Level.ALL_INT) != 0) {
                        j3cVar.i = i21 - Level.ALL_INT;
                    } else {
                        j3cVar = new j3c(this, continuation);
                    }
                } else {
                    j3cVar = new j3c(this, continuation);
                }
                Object obj12 = j3cVar.h;
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                int i22 = j3cVar.i;
                if (i22 == 0) {
                    hzg.W(obj12);
                    Boolean boolValueOf8 = Boolean.valueOf(((r3c) obj).o);
                    j3cVar.i = 1;
                    if (addVar.emit(boolValueOf8, j3cVar) == vo6Var11) {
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
                if (continuation instanceof l3c) {
                    l3cVar = (l3c) continuation;
                    int i23 = l3cVar.i;
                    if ((i23 & Level.ALL_INT) != 0) {
                        l3cVar.i = i23 - Level.ALL_INT;
                    } else {
                        l3cVar = new l3c(this, continuation);
                    }
                } else {
                    l3cVar = new l3c(this, continuation);
                }
                Object obj13 = l3cVar.h;
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                int i24 = l3cVar.i;
                if (i24 == 0) {
                    hzg.W(obj13);
                    Boolean boolValueOf9 = Boolean.valueOf(((r3c) obj).n.k());
                    l3cVar.i = 1;
                    if (addVar.emit(boolValueOf9, l3cVar) == vo6Var12) {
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
                if (continuation instanceof n3c) {
                    n3cVar = (n3c) continuation;
                    int i25 = n3cVar.i;
                    if ((i25 & Level.ALL_INT) != 0) {
                        n3cVar.i = i25 - Level.ALL_INT;
                    } else {
                        n3cVar = new n3c(this, continuation);
                    }
                } else {
                    n3cVar = new n3c(this, continuation);
                }
                Object obj14 = n3cVar.h;
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                int i26 = n3cVar.i;
                if (i26 == 0) {
                    hzg.W(obj14);
                    Boolean boolValueOf10 = Boolean.valueOf(((r3c) obj).n.k());
                    n3cVar.i = 1;
                    if (addVar.emit(boolValueOf10, n3cVar) == vo6Var13) {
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
                if (continuation instanceof eac) {
                    eacVar = (eac) continuation;
                    int i27 = eacVar.i;
                    if ((i27 & Level.ALL_INT) != 0) {
                        eacVar.i = i27 - Level.ALL_INT;
                    } else {
                        eacVar = new eac(this, continuation);
                    }
                } else {
                    eacVar = new eac(this, continuation);
                }
                Object obj15 = eacVar.h;
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                int i28 = eacVar.i;
                if (i28 == 0) {
                    hzg.W(obj15);
                    jac jacVar = (jac) obj;
                    iac iacVar = jacVar instanceof iac ? (iac) jacVar : null;
                    if (iacVar != null) {
                        int iB = iacVar.b() + 1;
                        if (iB < 1) {
                            wg3.l(fbu.f(iB, "Fall foliage weeks are 1-based, got "));
                            return null;
                        }
                        uacVar = new uac(iB);
                    }
                    eacVar.i = 1;
                    if (addVar.emit(uacVar, eacVar) == vo6Var14) {
                        return vo6Var14;
                    }
                } else {
                    if (i28 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj15);
                }
                return Unit.a;
            case 14:
                if (continuation instanceof v1d) {
                    v1dVar = (v1d) continuation;
                    int i29 = v1dVar.i;
                    if ((i29 & Level.ALL_INT) != 0) {
                        v1dVar.i = i29 - Level.ALL_INT;
                    } else {
                        v1dVar = new v1d(this, continuation);
                    }
                } else {
                    v1dVar = new v1d(this, continuation);
                }
                Object obj16 = v1dVar.h;
                vo6 vo6Var15 = vo6.COROUTINE_SUSPENDED;
                int i30 = v1dVar.i;
                if (i30 == 0) {
                    hzg.W(obj16);
                    nsy nsyVar = (nsy) obj;
                    Iterable iterable = nsyVar.b;
                    if (iterable == null) {
                        iterable = y9a.b;
                    }
                    Map map2 = nsyVar.c;
                    if (map2 == null) {
                        map2 = aaa.b;
                        map2.getClass();
                    }
                    Iterable<s0k> iterable2 = iterable;
                    int iA = rjk.a(jz4.q(10, iterable2));
                    if (iA < 16) {
                        iA = 16;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
                    for (s0k s0kVar : iterable2) {
                        i1k i1kVar = (i1k) map2.get(s0kVar.c);
                        linkedHashMap.put(s0kVar.c, new Float(i1kVar != null ? i1kVar.a().floatValue() : 0.0f));
                    }
                    int iA2 = rjk.a(jz4.q(10, iterable2));
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(iA2 >= 16 ? iA2 : 16);
                    for (s0k s0kVar2 : iterable2) {
                        String str = s0kVar2.c;
                        int i31 = s0kVar2.d;
                        if (i31 == 0) {
                            Float f = (Float) linkedHashMap.get(str);
                            rn9Var = new rn9(f != null ? f.floatValue() : 0.0f);
                        } else if (i31 == 1 || i31 == 2) {
                            rn9Var = pn9.a;
                        } else {
                            rn9Var = i31 != 3 ? un9.a : qn9.a;
                        }
                        linkedHashMap2.put(str, rn9Var);
                    }
                    v1dVar.i = 1;
                    if (addVar.emit(linkedHashMap2, v1dVar) == vo6Var15) {
                        return vo6Var15;
                    }
                } else {
                    if (i30 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj16);
                }
                return Unit.a;
            case 15:
                if (continuation instanceof x1d) {
                    x1dVar = (x1d) continuation;
                    int i32 = x1dVar.i;
                    if ((i32 & Level.ALL_INT) != 0) {
                        x1dVar.i = i32 - Level.ALL_INT;
                    } else {
                        x1dVar = new x1d(this, continuation);
                    }
                } else {
                    x1dVar = new x1d(this, continuation);
                }
                Object obj17 = x1dVar.h;
                vo6 vo6Var16 = vo6.COROUTINE_SUSPENDED;
                int i33 = x1dVar.i;
                if (i33 == 0) {
                    hzg.W(obj17);
                    nsy nsyVar2 = (nsy) obj;
                    Iterable iterable3 = nsyVar2.b;
                    if (iterable3 == null) {
                        iterable3 = y9a.b;
                    }
                    Map map3 = nsyVar2.c;
                    if (map3 == null) {
                        map3 = aaa.b;
                        map3.getClass();
                    }
                    Iterable<s0k> iterable4 = iterable3;
                    int iA3 = rjk.a(jz4.q(10, iterable4));
                    LinkedHashMap linkedHashMap3 = new LinkedHashMap(iA3 >= 16 ? iA3 : 16);
                    for (s0k s0kVar3 : iterable4) {
                        i1k i1kVar2 = (i1k) map3.get(s0kVar3.c);
                        linkedHashMap3.put(s0kVar3.c, new Pair(s0kVar3, new Integer((int) ((i1kVar2 != null ? i1kVar2.a().floatValue() : 0.0f) * 100.0f))));
                    }
                    x1dVar.i = 1;
                    if (addVar.emit(linkedHashMap3, x1dVar) == vo6Var16) {
                        return vo6Var16;
                    }
                } else {
                    if (i33 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj17);
                }
                return Unit.a;
            case 16:
                if (continuation instanceof o2d) {
                    o2dVar = (o2d) continuation;
                    int i34 = o2dVar.i;
                    if ((i34 & Level.ALL_INT) != 0) {
                        o2dVar.i = i34 - Level.ALL_INT;
                    } else {
                        o2dVar = new o2d(this, continuation);
                    }
                } else {
                    o2dVar = new o2d(this, continuation);
                }
                Object obj18 = o2dVar.h;
                vo6 vo6Var17 = vo6.COROUTINE_SUSPENDED;
                int i35 = o2dVar.i;
                if (i35 == 0) {
                    hzg.W(obj18);
                    if (!((Boolean) obj).booleanValue()) {
                        o2dVar.i = 1;
                        if (addVar.emit(obj, o2dVar) == vo6Var17) {
                            return vo6Var17;
                        }
                    }
                } else {
                    if (i35 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj18);
                }
                return Unit.a;
            case 17:
                if (continuation instanceof r2d) {
                    r2dVar = (r2d) continuation;
                    int i36 = r2dVar.i;
                    if ((i36 & Level.ALL_INT) != 0) {
                        r2dVar.i = i36 - Level.ALL_INT;
                    } else {
                        r2dVar = new r2d(this, continuation);
                    }
                } else {
                    r2dVar = new r2d(this, continuation);
                }
                Object obj19 = r2dVar.h;
                vo6 vo6Var18 = vo6.COROUTINE_SUSPENDED;
                int i37 = r2dVar.i;
                if (i37 == 0) {
                    hzg.W(obj19);
                    Boolean boolValueOf11 = Boolean.valueOf(((eez) obj).isRecording());
                    r2dVar.i = 1;
                    if (addVar.emit(boolValueOf11, r2dVar) == vo6Var18) {
                        return vo6Var18;
                    }
                } else {
                    if (i37 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj19);
                }
                return Unit.a;
            case 18:
                if (continuation instanceof p8d) {
                    p8dVar = (p8d) continuation;
                    int i38 = p8dVar.i;
                    if ((i38 & Level.ALL_INT) != 0) {
                        p8dVar.i = i38 - Level.ALL_INT;
                    } else {
                        p8dVar = new p8d(this, continuation);
                    }
                } else {
                    p8dVar = new p8d(this, continuation);
                }
                Object obj20 = p8dVar.h;
                vo6 vo6Var19 = vo6.COROUTINE_SUSPENDED;
                int i39 = p8dVar.i;
                if (i39 == 0) {
                    hzg.W(obj20);
                    Boolean boolValueOf12 = Boolean.valueOf(((mek) obj).e.e);
                    p8dVar.i = 1;
                    if (addVar.emit(boolValueOf12, p8dVar) == vo6Var19) {
                        return vo6Var19;
                    }
                } else {
                    if (i39 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj20);
                }
                return Unit.a;
            case 19:
                if (continuation instanceof r8d) {
                    r8dVar = (r8d) continuation;
                    int i40 = r8dVar.i;
                    if ((i40 & Level.ALL_INT) != 0) {
                        r8dVar.i = i40 - Level.ALL_INT;
                    } else {
                        r8dVar = new r8d(this, continuation);
                    }
                } else {
                    r8dVar = new r8d(this, continuation);
                }
                Object obj21 = r8dVar.h;
                vo6 vo6Var20 = vo6.COROUTINE_SUSPENDED;
                int i41 = r8dVar.i;
                if (i41 == 0) {
                    hzg.W(obj21);
                    i43 i43Var = ((mek) obj).f.a;
                    r8dVar.i = 1;
                    if (addVar.emit(i43Var, r8dVar) == vo6Var20) {
                        return vo6Var20;
                    }
                } else {
                    if (i41 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj21);
                }
                return Unit.a;
            case 20:
                if (continuation instanceof t8d) {
                    t8dVar = (t8d) continuation;
                    int i42 = t8dVar.i;
                    if ((i42 & Level.ALL_INT) != 0) {
                        t8dVar.i = i42 - Level.ALL_INT;
                    } else {
                        t8dVar = new t8d(this, continuation);
                    }
                } else {
                    t8dVar = new t8d(this, continuation);
                }
                Object obj22 = t8dVar.h;
                vo6 vo6Var21 = vo6.COROUTINE_SUSPENDED;
                int i43 = t8dVar.i;
                if (i43 == 0) {
                    hzg.W(obj22);
                    k50 k50Var = y50.Companion;
                    String layerUid = ((i43) obj).getLayerUid();
                    k50Var.getClass();
                    Boolean boolValueOf13 = Boolean.valueOf(k50.b(layerUid) == y50.Satellite);
                    t8dVar.i = 1;
                    if (addVar.emit(boolValueOf13, t8dVar) == vo6Var21) {
                        return vo6Var21;
                    }
                } else {
                    if (i43 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj22);
                }
                return Unit.a;
            case 21:
                if (continuation instanceof v8d) {
                    v8dVar = (v8d) continuation;
                    int i44 = v8dVar.i;
                    if ((i44 & Level.ALL_INT) != 0) {
                        v8dVar.i = i44 - Level.ALL_INT;
                    } else {
                        v8dVar = new v8d(this, continuation);
                    }
                } else {
                    v8dVar = new v8d(this, continuation);
                }
                Object obj23 = v8dVar.h;
                vo6 vo6Var22 = vo6.COROUTINE_SUSPENDED;
                int i45 = v8dVar.i;
                if (i45 == 0) {
                    hzg.W(obj23);
                    irj irjVar = ((mek) obj).a;
                    v8dVar.i = 1;
                    if (addVar.emit(irjVar, v8dVar) == vo6Var22) {
                        return vo6Var22;
                    }
                } else {
                    if (i45 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj23);
                }
                return Unit.a;
            case 22:
                if (continuation instanceof x8d) {
                    x8dVar = (x8d) continuation;
                    int i46 = x8dVar.i;
                    if ((i46 & Level.ALL_INT) != 0) {
                        x8dVar.i = i46 - Level.ALL_INT;
                    } else {
                        x8dVar = new x8d(this, continuation);
                    }
                } else {
                    x8dVar = new x8d(this, continuation);
                }
                Object obj24 = x8dVar.h;
                vo6 vo6Var23 = vo6.COROUTINE_SUSPENDED;
                int i47 = x8dVar.i;
                if (i47 == 0) {
                    hzg.W(obj24);
                    Unit unit = Unit.a;
                    x8dVar.i = 1;
                    if (addVar.emit(unit, x8dVar) == vo6Var23) {
                        return vo6Var23;
                    }
                } else {
                    if (i47 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj24);
                }
                return Unit.a;
            case 23:
                if (continuation instanceof a9d) {
                    a9dVar = (a9d) continuation;
                    int i48 = a9dVar.i;
                    if ((i48 & Level.ALL_INT) != 0) {
                        a9dVar.i = i48 - Level.ALL_INT;
                    } else {
                        a9dVar = new a9d(this, continuation);
                    }
                } else {
                    a9dVar = new a9d(this, continuation);
                }
                Object obj25 = a9dVar.h;
                vo6 vo6Var24 = vo6.COROUTINE_SUSPENDED;
                int i49 = a9dVar.i;
                if (i49 == 0) {
                    hzg.W(obj25);
                    rie rieVar = ((mek) obj).a.g;
                    a9dVar.i = 1;
                    if (addVar.emit(rieVar, a9dVar) == vo6Var24) {
                        return vo6Var24;
                    }
                } else {
                    if (i49 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj25);
                }
                return Unit.a;
            case 24:
                if (continuation instanceof aad) {
                    aadVar = (aad) continuation;
                    int i50 = aadVar.i;
                    if ((i50 & Level.ALL_INT) != 0) {
                        aadVar.i = i50 - Level.ALL_INT;
                    } else {
                        aadVar = new aad(this, continuation);
                    }
                } else {
                    aadVar = new aad(this, continuation);
                }
                Object obj26 = aadVar.h;
                vo6 vo6Var25 = vo6.COROUTINE_SUSPENDED;
                int i51 = aadVar.i;
                if (i51 == 0) {
                    hzg.W(obj26);
                    i43 i43Var2 = ((l4k) obj).a;
                    aadVar.i = 1;
                    if (addVar.emit(i43Var2, aadVar) == vo6Var25) {
                        return vo6Var25;
                    }
                } else {
                    if (i51 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj26);
                }
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                if (continuation instanceof gad) {
                    gadVar = (gad) continuation;
                    int i52 = gadVar.i;
                    if ((i52 & Level.ALL_INT) != 0) {
                        gadVar.i = i52 - Level.ALL_INT;
                    } else {
                        gadVar = new gad(this, continuation);
                    }
                } else {
                    gadVar = new gad(this, continuation);
                }
                Object obj27 = gadVar.h;
                vo6 vo6Var26 = vo6.COROUTINE_SUSPENDED;
                int i53 = gadVar.i;
                if (i53 == 0) {
                    hzg.W(obj27);
                    Boolean boolValueOf14 = Boolean.valueOf(((p7k) obj).a.contains(o7k.FallFoliageOverlay));
                    gadVar.i = 1;
                    if (addVar.emit(boolValueOf14, gadVar) == vo6Var26) {
                        return vo6Var26;
                    }
                } else {
                    if (i53 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj27);
                }
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                if (continuation instanceof iad) {
                    iadVar = (iad) continuation;
                    int i54 = iadVar.i;
                    if ((i54 & Level.ALL_INT) != 0) {
                        iadVar.i = i54 - Level.ALL_INT;
                    } else {
                        iadVar = new iad(this, continuation);
                    }
                } else {
                    iadVar = new iad(this, continuation);
                }
                Object obj28 = iadVar.h;
                vo6 vo6Var27 = vo6.COROUTINE_SUSPENDED;
                int i55 = iadVar.i;
                if (i55 == 0) {
                    hzg.W(obj28);
                    List list = ((p7k) obj).d;
                    iadVar.i = 1;
                    if (addVar.emit(list, iadVar) == vo6Var27) {
                        return vo6Var27;
                    }
                } else {
                    if (i55 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj28);
                }
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                if (continuation instanceof sad) {
                    sadVar = (sad) continuation;
                    int i56 = sadVar.i;
                    if ((i56 & Level.ALL_INT) != 0) {
                        sadVar.i = i56 - Level.ALL_INT;
                    } else {
                        sadVar = new sad(this, continuation);
                    }
                } else {
                    sadVar = new sad(this, continuation);
                }
                Object obj29 = sadVar.h;
                vo6 vo6Var28 = vo6.COROUTINE_SUSPENDED;
                int i57 = sadVar.i;
                if (i57 == 0) {
                    hzg.W(obj29);
                    if (!Intrinsics.f(((qvj) obj).a, lcw.Companion.getEMPTY())) {
                        sadVar.i = 1;
                        if (addVar.emit(obj, sadVar) == vo6Var28) {
                            return vo6Var28;
                        }
                    }
                } else {
                    if (i57 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj29);
                }
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                if (continuation instanceof fod) {
                    fodVar = (fod) continuation;
                    int i58 = fodVar.i;
                    if ((i58 & Level.ALL_INT) != 0) {
                        fodVar.i = i58 - Level.ALL_INT;
                    } else {
                        fodVar = new fod(this, continuation);
                    }
                } else {
                    fodVar = new fod(this, continuation);
                }
                Object obj30 = fodVar.h;
                vo6 vo6Var29 = vo6.COROUTINE_SUSPENDED;
                int i59 = fodVar.i;
                if (i59 == 0) {
                    hzg.W(obj30);
                    String str2 = ((znd) obj).d;
                    fodVar.i = 1;
                    if (addVar.emit(str2, fodVar) == vo6Var29) {
                        return vo6Var29;
                    }
                } else {
                    if (i59 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj30);
                }
                return Unit.a;
            default:
                if (continuation instanceof xod) {
                    xodVar = (xod) continuation;
                    int i60 = xodVar.i;
                    if ((i60 & Level.ALL_INT) != 0) {
                        xodVar.i = i60 - Level.ALL_INT;
                    } else {
                        xodVar = new xod(this, continuation);
                    }
                } else {
                    xodVar = new xod(this, continuation);
                }
                Object obj31 = xodVar.h;
                vo6 vo6Var30 = vo6.COROUTINE_SUSPENDED;
                int i61 = xodVar.i;
                if (i61 == 0) {
                    hzg.W(obj31);
                    if (((Number) obj).longValue() != 0) {
                        xodVar.i = 1;
                        if (addVar.emit(obj, xodVar) == vo6Var30) {
                            return vo6Var30;
                        }
                    }
                } else {
                    if (i61 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj31);
                }
                return Unit.a;
        }
    }

    public /* synthetic */ p2c(add addVar, byte b) {
        this.b = b;
        this.c = addVar;
    }
}
