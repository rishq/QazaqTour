package defpackage;

import ch.qos.logback.classic.Level;
import com.alltrails.alltrails.community.feed.community.CommunityFeedConfiguration;
import com.mapbox.maps.CameraChangedCoalesced;
import com.mapbox.maps.StyleDataLoaded;
import com.mapbox.maps.StyleDataLoadedType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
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
public final class m1j implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ add c;

    public /* synthetic */ m1j(add addVar, byte b) {
        this.b = b;
        this.c = addVar;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:116:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:134:0x0234  */
    /* JADX WARN: Code duplicated, block: B:153:0x0279  */
    /* JADX WARN: Code duplicated, block: B:172:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:188:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:208:0x033f  */
    /* JADX WARN: Code duplicated, block: B:230:0x039a  */
    /* JADX WARN: Code duplicated, block: B:248:0x03dd  */
    /* JADX WARN: Code duplicated, block: B:266:0x0420  */
    /* JADX WARN: Code duplicated, block: B:284:0x0463  */
    /* JADX WARN: Code duplicated, block: B:303:0x04a4  */
    /* JADX WARN: Code duplicated, block: B:337:0x055a  */
    /* JADX WARN: Code duplicated, block: B:366:0x0602  */
    /* JADX WARN: Code duplicated, block: B:382:0x063e  */
    /* JADX WARN: Code duplicated, block: B:409:0x06af  */
    /* JADX WARN: Code duplicated, block: B:425:0x06eb  */
    /* JADX WARN: Code duplicated, block: B:441:0x0727  */
    /* JADX WARN: Code duplicated, block: B:460:0x0779  */
    /* JADX WARN: Code duplicated, block: B:478:0x07ba  */
    /* JADX WARN: Code duplicated, block: B:494:0x0802  */
    /* JADX WARN: Code duplicated, block: B:50:0x00db  */
    /* JADX WARN: Code duplicated, block: B:510:0x0842  */
    /* JADX WARN: Code duplicated, block: B:529:0x0898  */
    /* JADX WARN: Code duplicated, block: B:548:0x08ee  */
    /* JADX WARN: Code duplicated, block: B:564:0x092d  */
    /* JADX WARN: Code duplicated, block: B:580:0x0969  */
    /* JADX WARN: Code duplicated, block: B:68:0x011a  */
    /* JADX WARN: Code duplicated, block: B:84:0x0160  */
    /* JADX WARN: Code duplicated, block: B:9:0x0023  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [add] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v26, types: [aaa, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v27, types: [java.util.LinkedHashMap, java.util.Map] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        l1j l1jVar;
        o5j o5jVar;
        kdj kdjVar;
        rdj rdjVar;
        boolean z;
        tdj tdjVar;
        vdj vdjVar;
        nsj nsjVar;
        zvj zvjVar;
        qwj qwjVar;
        twj twjVar;
        vwj vwjVar;
        xwj xwjVar;
        zwj zwjVar;
        p1k p1kVar;
        s1k s1kVar;
        List list;
        HashMap map;
        e7k e7kVar;
        sbk sbkVar;
        tbk tbkVar;
        vbk vbkVar;
        xfk xfkVar;
        cok cokVar;
        gwk gwkVar;
        iwk iwkVar;
        qwk qwkVar;
        j4l j4lVar;
        m5l m5lVar;
        jdl jdlVar;
        ldl ldlVar;
        sil silVar;
        fjl fjlVar;
        Object jjlVar;
        byte b = this.b;
        ?? r4 = this.c;
        ?? linkedHashMap = 0;
        switch (b) {
            case 0:
                if (continuation instanceof l1j) {
                    l1jVar = (l1j) continuation;
                    int i = l1jVar.i;
                    if ((i & Level.ALL_INT) != 0) {
                        l1jVar.i = i - Level.ALL_INT;
                    } else {
                        l1jVar = new l1j(this, continuation);
                    }
                } else {
                    l1jVar = new l1j(this, continuation);
                }
                Object obj2 = l1jVar.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i2 = l1jVar.i;
                if (i2 == 0) {
                    hzg.W(obj2);
                    xt10 xt10Var = new xt10((wq10) obj);
                    l1jVar.i = 1;
                    if (r4.emit(xt10Var, l1jVar) == vo6Var) {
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
                if (continuation instanceof o5j) {
                    o5jVar = (o5j) continuation;
                    int i3 = o5jVar.i;
                    if ((i3 & Level.ALL_INT) != 0) {
                        o5jVar.i = i3 - Level.ALL_INT;
                    } else {
                        o5jVar = new o5j(this, continuation);
                    }
                } else {
                    o5jVar = new o5j(this, continuation);
                }
                Object obj3 = o5jVar.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i4 = o5jVar.i;
                if (i4 == 0) {
                    hzg.W(obj3);
                    String str = ((p2v) obj).b;
                    o5jVar.i = 1;
                    if (r4.emit(str, o5jVar) == vo6Var2) {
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
                if (continuation instanceof kdj) {
                    kdjVar = (kdj) continuation;
                    int i5 = kdjVar.i;
                    if ((i5 & Level.ALL_INT) != 0) {
                        kdjVar.i = i5 - Level.ALL_INT;
                    } else {
                        kdjVar = new kdj(this, continuation);
                    }
                } else {
                    kdjVar = new kdj(this, continuation);
                }
                Object obj4 = kdjVar.h;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                int i6 = kdjVar.i;
                if (i6 == 0) {
                    hzg.W(obj4);
                    ajc ajcVar = new ajc((CommunityFeedConfiguration) obj);
                    kdjVar.i = 1;
                    if (r4.emit(ajcVar, kdjVar) == vo6Var3) {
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
                if (continuation instanceof rdj) {
                    rdjVar = (rdj) continuation;
                    int i7 = rdjVar.i;
                    if ((i7 & Level.ALL_INT) != 0) {
                        rdjVar.i = i7 - Level.ALL_INT;
                    } else {
                        rdjVar = new rdj(this, continuation);
                    }
                } else {
                    rdjVar = new rdj(this, continuation);
                }
                Object obj5 = rdjVar.h;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                int i8 = rdjVar.i;
                if (i8 == 0) {
                    hzg.W(obj5);
                    z = ((ydj) obj).a == r4g.BASIC;
                    y.a("LogLevelPickerFragment", "Is basic network option selected: " + z);
                    Boolean boolValueOf = Boolean.valueOf(z);
                    rdjVar.i = 1;
                    if (r4.emit(boolValueOf, rdjVar) == vo6Var4) {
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
                if (continuation instanceof tdj) {
                    tdjVar = (tdj) continuation;
                    int i9 = tdjVar.i;
                    if ((i9 & Level.ALL_INT) != 0) {
                        tdjVar.i = i9 - Level.ALL_INT;
                    } else {
                        tdjVar = new tdj(this, continuation);
                    }
                } else {
                    tdjVar = new tdj(this, continuation);
                }
                Object obj6 = tdjVar.h;
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                int i10 = tdjVar.i;
                if (i10 == 0) {
                    hzg.W(obj6);
                    z = ((ydj) obj).a == r4g.BODY;
                    y.a("LogLevelPickerFragment", "Is detailed network option selected: " + z);
                    Boolean boolValueOf2 = Boolean.valueOf(z);
                    tdjVar.i = 1;
                    if (r4.emit(boolValueOf2, tdjVar) == vo6Var5) {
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
                if (continuation instanceof vdj) {
                    vdjVar = (vdj) continuation;
                    int i11 = vdjVar.i;
                    if ((i11 & Level.ALL_INT) != 0) {
                        vdjVar.i = i11 - Level.ALL_INT;
                    } else {
                        vdjVar = new vdj(this, continuation);
                    }
                } else {
                    vdjVar = new vdj(this, continuation);
                }
                Object obj7 = vdjVar.h;
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                int i12 = vdjVar.i;
                if (i12 == 0) {
                    hzg.W(obj7);
                    Boolean boolValueOf3 = Boolean.valueOf(((ydj) obj).b);
                    vdjVar.i = 1;
                    if (r4.emit(boolValueOf3, vdjVar) == vo6Var6) {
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
                if (continuation instanceof nsj) {
                    nsjVar = (nsj) continuation;
                    int i13 = nsjVar.i;
                    if ((i13 & Level.ALL_INT) != 0) {
                        nsjVar.i = i13 - Level.ALL_INT;
                    } else {
                        nsjVar = new nsj(this, continuation);
                    }
                } else {
                    nsjVar = new nsj(this, continuation);
                }
                Object obj8 = nsjVar.h;
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                int i14 = nsjVar.i;
                if (i14 == 0) {
                    hzg.W(obj8);
                    Float f = new Float((float) ((CameraChangedCoalesced) obj).getCameraState().getBearing());
                    nsjVar.i = 1;
                    if (r4.emit(f, nsjVar) == vo6Var7) {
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
                if (continuation instanceof zvj) {
                    zvjVar = (zvj) continuation;
                    int i15 = zvjVar.i;
                    if ((i15 & Level.ALL_INT) != 0) {
                        zvjVar.i = i15 - Level.ALL_INT;
                    } else {
                        zvjVar = new zvj(this, continuation);
                    }
                } else {
                    zvjVar = new zvj(this, continuation);
                }
                Object obj9 = zvjVar.h;
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                int i16 = zvjVar.i;
                if (i16 == 0) {
                    hzg.W(obj9);
                    if (!((Boolean) obj).booleanValue()) {
                        zvjVar.i = 1;
                        if (r4.emit(obj, zvjVar) == vo6Var8) {
                            return vo6Var8;
                        }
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
                if (continuation instanceof qwj) {
                    qwjVar = (qwj) continuation;
                    int i17 = qwjVar.i;
                    if ((i17 & Level.ALL_INT) != 0) {
                        qwjVar.i = i17 - Level.ALL_INT;
                    } else {
                        qwjVar = new qwj(this, continuation);
                    }
                } else {
                    qwjVar = new qwj(this, continuation);
                }
                Object obj10 = qwjVar.h;
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                int i18 = qwjVar.i;
                if (i18 == 0) {
                    hzg.W(obj10);
                    k50 k50Var = y50.Companion;
                    String layerUid = ((hxj) obj).b.getLayerUid();
                    k50Var.getClass();
                    Boolean boolValueOf4 = Boolean.valueOf(k50.b(layerUid) == y50.Satellite);
                    qwjVar.i = 1;
                    if (r4.emit(boolValueOf4, qwjVar) == vo6Var9) {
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
                if (continuation instanceof twj) {
                    twjVar = (twj) continuation;
                    int i19 = twjVar.i;
                    if ((i19 & Level.ALL_INT) != 0) {
                        twjVar.i = i19 - Level.ALL_INT;
                    } else {
                        twjVar = new twj(this, continuation);
                    }
                } else {
                    twjVar = new twj(this, continuation);
                }
                Object obj11 = twjVar.h;
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                int i20 = twjVar.i;
                if (i20 == 0) {
                    hzg.W(obj11);
                    List list2 = ((hxj) obj).f;
                    twjVar.i = 1;
                    if (r4.emit(list2, twjVar) == vo6Var10) {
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
                if (continuation instanceof vwj) {
                    vwjVar = (vwj) continuation;
                    int i21 = vwjVar.i;
                    if ((i21 & Level.ALL_INT) != 0) {
                        vwjVar.i = i21 - Level.ALL_INT;
                    } else {
                        vwjVar = new vwj(this, continuation);
                    }
                } else {
                    vwjVar = new vwj(this, continuation);
                }
                Object obj12 = vwjVar.h;
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                int i22 = vwjVar.i;
                if (i22 == 0) {
                    hzg.W(obj12);
                    i43 i43Var = ((hxj) obj).b;
                    vwjVar.i = 1;
                    if (r4.emit(i43Var, vwjVar) == vo6Var11) {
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
                if (continuation instanceof xwj) {
                    xwjVar = (xwj) continuation;
                    int i23 = xwjVar.i;
                    if ((i23 & Level.ALL_INT) != 0) {
                        xwjVar.i = i23 - Level.ALL_INT;
                    } else {
                        xwjVar = new xwj(this, continuation);
                    }
                } else {
                    xwjVar = new xwj(this, continuation);
                }
                Object obj13 = xwjVar.h;
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                int i24 = xwjVar.i;
                if (i24 == 0) {
                    hzg.W(obj13);
                    List list3 = ((nsy) obj).b;
                    if (list3 != null) {
                        List<s0k> list4 = list3;
                        int iA = rjk.a(jz4.q(10, list4));
                        if (iA < 16) {
                            iA = 16;
                        }
                        linkedHashMap = new LinkedHashMap(iA);
                        for (s0k s0kVar : list4) {
                            linkedHashMap.put(s0kVar.c, s0kVar.m);
                        }
                    }
                    if (linkedHashMap == 0) {
                        linkedHashMap = aaa.b;
                        linkedHashMap.getClass();
                    }
                    xwjVar.i = 1;
                    if (r4.emit(linkedHashMap, xwjVar) == vo6Var12) {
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
                if (continuation instanceof zwj) {
                    zwjVar = (zwj) continuation;
                    int i25 = zwjVar.i;
                    if ((i25 & Level.ALL_INT) != 0) {
                        zwjVar.i = i25 - Level.ALL_INT;
                    } else {
                        zwjVar = new zwj(this, continuation);
                    }
                } else {
                    zwjVar = new zwj(this, continuation);
                }
                Object obj14 = zwjVar.h;
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                int i26 = zwjVar.i;
                if (i26 == 0) {
                    hzg.W(obj14);
                    i43 i43Var2 = ((hxj) obj).b;
                    zwjVar.i = 1;
                    if (r4.emit(i43Var2, zwjVar) == vo6Var13) {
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
                if (continuation instanceof p1k) {
                    p1kVar = (p1k) continuation;
                    int i27 = p1kVar.i;
                    if ((i27 & Level.ALL_INT) != 0) {
                        p1kVar.i = i27 - Level.ALL_INT;
                    } else {
                        p1kVar = new p1k(this, continuation);
                    }
                } else {
                    p1kVar = new p1k(this, continuation);
                }
                Object obj15 = p1kVar.h;
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                int i28 = p1kVar.i;
                if (i28 == 0) {
                    hzg.W(obj15);
                    List<s0k> list5 = (List) obj;
                    ArrayList arrayList = new ArrayList(jz4.q(10, list5));
                    for (s0k s0kVar2 : list5) {
                        arrayList.add(new Pair(Long.valueOf(s0kVar2.b), s0kVar2));
                    }
                    sjk.l(arrayList);
                    HashMap map2 = new HashMap();
                    for (s0k s0kVar3 : list5) {
                        long j = s0kVar3.b;
                        long j2 = s0kVar3.b;
                        if (!map2.containsKey(Long.valueOf(j))) {
                            map2.put(Long.valueOf(j2), new ArrayList());
                        }
                        List list6 = (List) map2.get(Long.valueOf(j2));
                        if (list6 != null) {
                            list6.add(s0kVar3);
                        }
                    }
                    p1kVar.i = 1;
                    if (r4.emit(map2, p1kVar) == vo6Var14) {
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
                if (continuation instanceof s1k) {
                    s1kVar = (s1k) continuation;
                    int i29 = s1kVar.i;
                    if ((i29 & Level.ALL_INT) != 0) {
                        s1kVar.i = i29 - Level.ALL_INT;
                    } else {
                        s1kVar = new s1k(this, continuation);
                    }
                } else {
                    s1kVar = new s1k(this, continuation);
                }
                Object obj16 = s1kVar.h;
                vo6 vo6Var15 = vo6.COROUTINE_SUSPENDED;
                int i30 = s1kVar.i;
                if (i30 == 0) {
                    hzg.W(obj16);
                    HashMap map3 = new HashMap();
                    for (u0k u0kVar : (List) obj) {
                        long j3 = u0kVar.b;
                        long j4 = u0kVar.b;
                        if (!map3.containsKey(Long.valueOf(j3))) {
                            map3.put(Long.valueOf(j4), new HashMap());
                        }
                        String str2 = thj.M(u0kVar.c).c;
                        HashMap map4 = (HashMap) map3.get(Long.valueOf(j4));
                        if (map4 != null && !map4.containsKey(str2) && (map = (HashMap) map3.get(Long.valueOf(j4))) != null) {
                        }
                        HashMap map5 = (HashMap) map3.get(Long.valueOf(j4));
                        if (map5 != null && (list = (List) map5.get(str2)) != null) {
                            list.add(u0kVar);
                        }
                    }
                    s1kVar.i = 1;
                    if (r4.emit(map3, s1kVar) == vo6Var15) {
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
                if (continuation instanceof e7k) {
                    e7kVar = (e7k) continuation;
                    int i31 = e7kVar.i;
                    if ((i31 & Level.ALL_INT) != 0) {
                        e7kVar.i = i31 - Level.ALL_INT;
                    } else {
                        e7kVar = new e7k(this, continuation);
                    }
                } else {
                    e7kVar = new e7k(this, continuation);
                }
                Object obj17 = e7kVar.h;
                vo6 vo6Var16 = vo6.COROUTINE_SUSPENDED;
                int i32 = e7kVar.i;
                if (i32 == 0) {
                    hzg.W(obj17);
                    Boolean boolValueOf5 = Boolean.valueOf(((sd) obj) != null);
                    e7kVar.i = 1;
                    if (r4.emit(boolValueOf5, e7kVar) == vo6Var16) {
                        return vo6Var16;
                    }
                } else {
                    if (i32 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj17);
                }
                return Unit.a;
            case 16:
                if (continuation instanceof sbk) {
                    sbkVar = (sbk) continuation;
                    int i33 = sbkVar.i;
                    if ((i33 & Level.ALL_INT) != 0) {
                        sbkVar.i = i33 - Level.ALL_INT;
                    } else {
                        sbkVar = new sbk(this, continuation);
                    }
                } else {
                    sbkVar = new sbk(this, continuation);
                }
                Object obj18 = sbkVar.h;
                vo6 vo6Var17 = vo6.COROUTINE_SUSPENDED;
                int i34 = sbkVar.i;
                if (i34 == 0) {
                    hzg.W(obj18);
                    if (((StyleDataLoaded) obj).getType() == StyleDataLoadedType.SOURCES) {
                        sbkVar.i = 1;
                        if (r4.emit(obj, sbkVar) == vo6Var17) {
                            return vo6Var17;
                        }
                    }
                } else {
                    if (i34 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj18);
                }
                return Unit.a;
            case 17:
                if (continuation instanceof tbk) {
                    tbkVar = (tbk) continuation;
                    int i35 = tbkVar.i;
                    if ((i35 & Level.ALL_INT) != 0) {
                        tbkVar.i = i35 - Level.ALL_INT;
                    } else {
                        tbkVar = new tbk(this, continuation);
                    }
                } else {
                    tbkVar = new tbk(this, continuation);
                }
                Object obj19 = tbkVar.h;
                vo6 vo6Var18 = vo6.COROUTINE_SUSPENDED;
                int i36 = tbkVar.i;
                if (i36 == 0) {
                    hzg.W(obj19);
                    if (((StyleDataLoaded) obj).getType() == StyleDataLoadedType.STYLE) {
                        tbkVar.i = 1;
                        if (r4.emit(obj, tbkVar) == vo6Var18) {
                            return vo6Var18;
                        }
                    }
                } else {
                    if (i36 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj19);
                }
                return Unit.a;
            case 18:
                if (continuation instanceof vbk) {
                    vbkVar = (vbk) continuation;
                    int i37 = vbkVar.i;
                    if ((i37 & Level.ALL_INT) != 0) {
                        vbkVar.i = i37 - Level.ALL_INT;
                    } else {
                        vbkVar = new vbk(this, continuation);
                    }
                } else {
                    vbkVar = new vbk(this, continuation);
                }
                Object obj20 = vbkVar.h;
                vo6 vo6Var19 = vo6.COROUTINE_SUSPENDED;
                int i38 = vbkVar.i;
                if (i38 == 0) {
                    hzg.W(obj20);
                    if (((StyleDataLoaded) obj).getType() == StyleDataLoadedType.SPRITE) {
                        vbkVar.i = 1;
                        if (r4.emit(obj, vbkVar) == vo6Var19) {
                            return vo6Var19;
                        }
                    }
                } else {
                    if (i38 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj20);
                }
                return Unit.a;
            case 19:
                if (continuation instanceof xfk) {
                    xfkVar = (xfk) continuation;
                    int i39 = xfkVar.i;
                    if ((i39 & Level.ALL_INT) != 0) {
                        xfkVar.i = i39 - Level.ALL_INT;
                    } else {
                        xfkVar = new xfk(this, continuation);
                    }
                } else {
                    xfkVar = new xfk(this, continuation);
                }
                Object obj21 = xfkVar.h;
                vo6 vo6Var20 = vo6.COROUTINE_SUSPENDED;
                int i40 = xfkVar.i;
                if (i40 == 0) {
                    hzg.W(obj21);
                    Long l = new Long(((kfk) obj).b);
                    if (l.longValue() <= 0) {
                        l = null;
                    }
                    b40.a aVarM22boximpl = l != null ? b40.a.m22boximpl(b40.a.m23constructorimpl(l.longValue())) : null;
                    xfkVar.i = 1;
                    if (r4.emit(aVarM22boximpl, xfkVar) == vo6Var20) {
                        return vo6Var20;
                    }
                } else {
                    if (i40 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj21);
                }
                return Unit.a;
            case 20:
                if (continuation instanceof cok) {
                    cokVar = (cok) continuation;
                    int i41 = cokVar.i;
                    if ((i41 & Level.ALL_INT) != 0) {
                        cokVar.i = i41 - Level.ALL_INT;
                    } else {
                        cokVar = new cok(this, continuation);
                    }
                } else {
                    cokVar = new cok(this, continuation);
                }
                Object obj22 = cokVar.h;
                vo6 vo6Var21 = vo6.COROUTINE_SUSPENDED;
                int i42 = cokVar.i;
                if (i42 == 0) {
                    hzg.W(obj22);
                    dok dokVar = (dok) obj;
                    if (dokVar.a > 0 || dokVar.b > 0) {
                        cokVar.i = 1;
                        if (r4.emit(obj, cokVar) == vo6Var21) {
                            return vo6Var21;
                        }
                    }
                } else {
                    if (i42 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj22);
                }
                return Unit.a;
            case 21:
                if (continuation instanceof gwk) {
                    gwkVar = (gwk) continuation;
                    int i43 = gwkVar.i;
                    if ((i43 & Level.ALL_INT) != 0) {
                        gwkVar.i = i43 - Level.ALL_INT;
                    } else {
                        gwkVar = new gwk(this, continuation);
                    }
                } else {
                    gwkVar = new gwk(this, continuation);
                }
                Object obj23 = gwkVar.h;
                vo6 vo6Var22 = vo6.COROUTINE_SUSPENDED;
                int i44 = gwkVar.i;
                if (i44 == 0) {
                    hzg.W(obj23);
                    Boolean boolValueOf6 = Boolean.valueOf(((f3r) obj) instanceof b3r);
                    gwkVar.i = 1;
                    if (r4.emit(boolValueOf6, gwkVar) == vo6Var22) {
                        return vo6Var22;
                    }
                } else {
                    if (i44 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj23);
                }
                return Unit.a;
            case 22:
                if (continuation instanceof iwk) {
                    iwkVar = (iwk) continuation;
                    int i45 = iwkVar.i;
                    if ((i45 & Level.ALL_INT) != 0) {
                        iwkVar.i = i45 - Level.ALL_INT;
                    } else {
                        iwkVar = new iwk(this, continuation);
                    }
                } else {
                    iwkVar = new iwk(this, continuation);
                }
                Object obj24 = iwkVar.h;
                vo6 vo6Var23 = vo6.COROUTINE_SUSPENDED;
                int i46 = iwkVar.i;
                if (i46 == 0) {
                    hzg.W(obj24);
                    Boolean boolValueOf7 = Boolean.valueOf(((kwk) obj) == kwk.TREATMENT);
                    iwkVar.i = 1;
                    if (r4.emit(boolValueOf7, iwkVar) == vo6Var23) {
                        return vo6Var23;
                    }
                } else {
                    if (i46 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj24);
                }
                return Unit.a;
            case 23:
                if (continuation instanceof qwk) {
                    qwkVar = (qwk) continuation;
                    int i47 = qwkVar.i;
                    if ((i47 & Level.ALL_INT) != 0) {
                        qwkVar.i = i47 - Level.ALL_INT;
                    } else {
                        qwkVar = new qwk(this, continuation);
                    }
                } else {
                    qwkVar = new qwk(this, continuation);
                }
                Object obj25 = qwkVar.h;
                vo6 vo6Var24 = vo6.COROUTINE_SUSPENDED;
                int i48 = qwkVar.i;
                if (i48 == 0) {
                    hzg.W(obj25);
                    sm2 sm2Var = (sm2) obj;
                    Long l2 = sm2Var.c ? new Long(sm2Var.a) : null;
                    qwkVar.i = 1;
                    if (r4.emit(l2, qwkVar) == vo6Var24) {
                        return vo6Var24;
                    }
                } else {
                    if (i48 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj25);
                }
                return Unit.a;
            case 24:
                if (continuation instanceof j4l) {
                    j4lVar = (j4l) continuation;
                    int i49 = j4lVar.i;
                    if ((i49 & Level.ALL_INT) != 0) {
                        j4lVar.i = i49 - Level.ALL_INT;
                    } else {
                        j4lVar = new j4l(this, continuation);
                    }
                } else {
                    j4lVar = new j4l(this, continuation);
                }
                Object obj26 = j4lVar.h;
                vo6 vo6Var25 = vo6.COROUTINE_SUSPENDED;
                int i50 = j4lVar.i;
                if (i50 == 0) {
                    hzg.W(obj26);
                    if (((Number) obj).floatValue() == 1.0f) {
                        j4lVar.i = 1;
                        if (r4.emit(obj, j4lVar) == vo6Var25) {
                            return vo6Var25;
                        }
                    }
                } else {
                    if (i50 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj26);
                }
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                if (continuation instanceof m5l) {
                    m5lVar = (m5l) continuation;
                    int i51 = m5lVar.i;
                    if ((i51 & Level.ALL_INT) != 0) {
                        m5lVar.i = i51 - Level.ALL_INT;
                    } else {
                        m5lVar = new m5l(this, continuation);
                    }
                } else {
                    m5lVar = new m5l(this, continuation);
                }
                Object obj27 = m5lVar.h;
                vo6 vo6Var26 = vo6.COROUTINE_SUSPENDED;
                int i52 = m5lVar.i;
                if (i52 == 0) {
                    hzg.W(obj27);
                    List listA = q5l.a((ghl) obj);
                    m5lVar.i = 1;
                    if (r4.emit(listA, m5lVar) == vo6Var26) {
                        return vo6Var26;
                    }
                } else {
                    if (i52 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj27);
                }
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                if (continuation instanceof jdl) {
                    jdlVar = (jdl) continuation;
                    int i53 = jdlVar.i;
                    if ((i53 & Level.ALL_INT) != 0) {
                        jdlVar.i = i53 - Level.ALL_INT;
                    } else {
                        jdlVar = new jdl(this, continuation);
                    }
                } else {
                    jdlVar = new jdl(this, continuation);
                }
                Object obj28 = jdlVar.h;
                vo6 vo6Var27 = vo6.COROUTINE_SUSPENDED;
                int i54 = jdlVar.i;
                if (i54 == 0) {
                    hzg.W(obj28);
                    Set setS = zlv.s(zlv.o(new p1d(CollectionsKt.J((List) obj), true, x4h.A), x4h.B));
                    jdlVar.i = 1;
                    if (r4.emit(setS, jdlVar) == vo6Var27) {
                        return vo6Var27;
                    }
                } else {
                    if (i54 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj28);
                }
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                if (continuation instanceof ldl) {
                    ldlVar = (ldl) continuation;
                    int i55 = ldlVar.i;
                    if ((i55 & Level.ALL_INT) != 0) {
                        ldlVar.i = i55 - Level.ALL_INT;
                    } else {
                        ldlVar = new ldl(this, continuation);
                    }
                } else {
                    ldlVar = new ldl(this, continuation);
                }
                Object obj29 = ldlVar.h;
                vo6 vo6Var28 = vo6.COROUTINE_SUSPENDED;
                int i56 = ldlVar.i;
                if (i56 == 0) {
                    hzg.W(obj29);
                    Boolean boolValueOf8 = Boolean.valueOf(Intrinsics.f(((pm9) obj).b, pn9.a));
                    ldlVar.i = 1;
                    if (r4.emit(boolValueOf8, ldlVar) == vo6Var28) {
                        return vo6Var28;
                    }
                } else {
                    if (i56 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj29);
                }
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                if (continuation instanceof sil) {
                    silVar = (sil) continuation;
                    int i57 = silVar.i;
                    if ((i57 & Level.ALL_INT) != 0) {
                        silVar.i = i57 - Level.ALL_INT;
                    } else {
                        silVar = new sil(this, continuation);
                    }
                } else {
                    silVar = new sil(this, continuation);
                }
                Object obj30 = silVar.h;
                vo6 vo6Var29 = vo6.COROUTINE_SUSPENDED;
                int i58 = silVar.i;
                if (i58 == 0) {
                    hzg.W(obj30);
                    if (((xh10) obj) instanceof vh10) {
                        silVar.i = 1;
                        if (r4.emit(obj, silVar) == vo6Var29) {
                            return vo6Var29;
                        }
                    }
                } else {
                    if (i58 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj30);
                }
                return Unit.a;
            default:
                if (continuation instanceof fjl) {
                    fjlVar = (fjl) continuation;
                    int i59 = fjlVar.i;
                    if ((i59 & Level.ALL_INT) != 0) {
                        fjlVar.i = i59 - Level.ALL_INT;
                    } else {
                        fjlVar = new fjl(this, continuation);
                    }
                } else {
                    fjlVar = new fjl(this, continuation);
                }
                Object obj31 = fjlVar.h;
                vo6 vo6Var30 = vo6.COROUTINE_SUSPENDED;
                int i60 = fjlVar.i;
                if (i60 == 0) {
                    hzg.W(obj31);
                    Map map6 = (Map) obj;
                    map6.getClass();
                    Collection collectionValues = map6.values();
                    if ((collectionValues instanceof Collection) && collectionValues.isEmpty()) {
                        jjlVar = gjl.a;
                    } else {
                        Iterator it = collectionValues.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                jjlVar = gjl.a;
                            } else if (((pjl) it.next()) != pjl.Granted) {
                                if (map6.isEmpty()) {
                                    k530.l("Failed requirement.");
                                    return null;
                                }
                                pjl pjlVar = pjl.RequestAgain;
                                if (nv5.z(map6, pjlVar)) {
                                    jjlVar = new mjl(nv5.n(map6, pjlVar), false);
                                } else {
                                    pjl pjlVar2 = pjl.Denied;
                                    if (nv5.z(map6, pjlVar2)) {
                                        jjlVar = new ijl(nv5.n(map6, pjlVar2));
                                    } else {
                                        pjl pjlVar3 = pjl.DeniedPermanently;
                                        jjlVar = nv5.z(map6, pjlVar3) ? new jjl(nv5.n(map6, pjlVar3)) : new mjl(nv5.n(map6, pjl.NotRequested), true);
                                    }
                                }
                            }
                        }
                    }
                    fjlVar.i = 1;
                    if (r4.emit(jjlVar, fjlVar) == vo6Var30) {
                        return vo6Var30;
                    }
                } else {
                    if (i60 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj31);
                }
                return Unit.a;
        }
    }

    public /* synthetic */ m1j(add addVar, Object obj, byte b) {
        this.b = b;
        this.c = addVar;
    }
}
