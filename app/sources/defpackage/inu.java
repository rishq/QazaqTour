package defpackage;

import android.graphics.Bitmap;
import ch.qos.logback.classic.Level;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class inu implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ add c;

    public /* synthetic */ inu(add addVar, byte b) {
        this.b = b;
        this.c = addVar;
    }

    /* JADX WARN: Code duplicated, block: B:112:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:141:0x023b  */
    /* JADX WARN: Code duplicated, block: B:160:0x0279  */
    /* JADX WARN: Code duplicated, block: B:178:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:194:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:223:0x035a  */
    /* JADX WARN: Code duplicated, block: B:239:0x0396  */
    /* JADX WARN: Code duplicated, block: B:258:0x03dd  */
    /* JADX WARN: Code duplicated, block: B:25:0x005e  */
    /* JADX WARN: Code duplicated, block: B:278:0x0442  */
    /* JADX WARN: Code duplicated, block: B:298:0x04a4  */
    /* JADX WARN: Code duplicated, block: B:319:0x04ef  */
    /* JADX WARN: Code duplicated, block: B:338:0x0530  */
    /* JADX WARN: Code duplicated, block: B:354:0x0573  */
    /* JADX WARN: Code duplicated, block: B:370:0x05af  */
    /* JADX WARN: Code duplicated, block: B:388:0x05eb  */
    /* JADX WARN: Code duplicated, block: B:406:0x062c  */
    /* JADX WARN: Code duplicated, block: B:424:0x066d  */
    /* JADX WARN: Code duplicated, block: B:43:0x009a  */
    /* JADX WARN: Code duplicated, block: B:444:0x06b7  */
    /* JADX WARN: Code duplicated, block: B:460:0x0700  */
    /* JADX WARN: Code duplicated, block: B:484:0x07be  */
    /* JADX WARN: Code duplicated, block: B:508:0x0878  */
    /* JADX WARN: Code duplicated, block: B:524:0x08b7  */
    /* JADX WARN: Code duplicated, block: B:543:0x08fc  */
    /* JADX WARN: Code duplicated, block: B:559:0x0938  */
    /* JADX WARN: Code duplicated, block: B:62:0x00df  */
    /* JADX WARN: Code duplicated, block: B:78:0x0130  */
    /* JADX WARN: Code duplicated, block: B:94:0x016e  */
    /* JADX WARN: Code duplicated, block: B:9:0x0022  */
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
        hnu hnuVar;
        cpu cpuVar;
        zsu zsuVar;
        wxu wxuVar;
        y4v y4vVar;
        a5v a5vVar;
        mrv mrvVar;
        o0w o0wVar;
        w0w w0wVar;
        y0w y0wVar;
        e1w e1wVar;
        g1w g1wVar;
        i1w i1wVar;
        m1w m1wVar;
        e6w e6wVar;
        wlw wlwVar;
        qmw qmwVar;
        smw smwVar;
        a4x a4xVar;
        c7x c7xVar;
        t60 t60Var;
        l0u l0uVarV;
        azt aztVar;
        l7x l7xVar;
        nbx nbxVar;
        aqx aqxVar;
        jqx jqxVar;
        lp20 lp20Var;
        v9y v9yVar;
        rey reyVar;
        uey ueyVar;
        l8z l8zVar;
        t8z t8zVar;
        v8z v8zVar;
        byte b = this.b;
        byte b2 = 3;
        boolean z = false;
        add addVar = this.c;
        switch (b) {
            case 0:
                if (continuation instanceof hnu) {
                    hnuVar = (hnu) continuation;
                    int i = hnuVar.i;
                    if ((i & Level.ALL_INT) != 0) {
                        hnuVar.i = i - Level.ALL_INT;
                    } else {
                        hnuVar = new hnu(this, continuation);
                    }
                } else {
                    hnuVar = new hnu(this, continuation);
                }
                Object obj2 = hnuVar.h;
                Object obj3 = vo6.COROUTINE_SUSPENDED;
                int i2 = hnuVar.i;
                if (i2 == 0) {
                    hzg.W(obj2);
                    Object obj4 = ((nnu) obj).b.e;
                    hnuVar.i = 1;
                    if (addVar.emit(obj4, hnuVar) == obj3) {
                        return obj3;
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
                if (continuation instanceof cpu) {
                    cpuVar = (cpu) continuation;
                    int i3 = cpuVar.i;
                    if ((i3 & Level.ALL_INT) != 0) {
                        cpuVar.i = i3 - Level.ALL_INT;
                    } else {
                        cpuVar = new cpu(this, continuation);
                    }
                } else {
                    cpuVar = new cpu(this, continuation);
                }
                Object obj5 = cpuVar.h;
                Object obj6 = vo6.COROUTINE_SUSPENDED;
                int i4 = cpuVar.i;
                if (i4 == 0) {
                    hzg.W(obj5);
                    Object obj7 = ((jpu) obj).b;
                    cpuVar.i = 1;
                    if (addVar.emit(obj7, cpuVar) == obj6) {
                        return obj6;
                    }
                } else {
                    if (i4 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj5);
                }
                return Unit.a;
            case 2:
                if (continuation instanceof zsu) {
                    zsuVar = (zsu) continuation;
                    int i5 = zsuVar.i;
                    if ((i5 & Level.ALL_INT) != 0) {
                        zsuVar.i = i5 - Level.ALL_INT;
                    } else {
                        zsuVar = new zsu(this, continuation);
                    }
                } else {
                    zsuVar = new zsu(this, continuation);
                }
                Object obj8 = zsuVar.h;
                Object obj9 = vo6.COROUTINE_SUSPENDED;
                int i6 = zsuVar.i;
                if (i6 == 0) {
                    hzg.W(obj8);
                    sm2 sm2Var = (sm2) obj;
                    Object l = sm2Var.c ? new Long(sm2Var.a) : null;
                    zsuVar.i = 1;
                    if (addVar.emit(l, zsuVar) == obj9) {
                        return obj9;
                    }
                } else {
                    if (i6 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj8);
                }
                return Unit.a;
            case 3:
                if (continuation instanceof wxu) {
                    wxuVar = (wxu) continuation;
                    int i7 = wxuVar.i;
                    if ((i7 & Level.ALL_INT) != 0) {
                        wxuVar.i = i7 - Level.ALL_INT;
                    } else {
                        wxuVar = new wxu(this, continuation);
                    }
                } else {
                    wxuVar = new wxu(this, continuation);
                }
                Object obj10 = wxuVar.h;
                Object obj11 = vo6.COROUTINE_SUSPENDED;
                int i8 = wxuVar.i;
                if (i8 == 0) {
                    hzg.W(obj10);
                    Object l61Var = new l61((Bitmap) obj);
                    wxuVar.i = 1;
                    if (addVar.emit(l61Var, wxuVar) == obj11) {
                        return obj11;
                    }
                } else {
                    if (i8 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj10);
                }
                return Unit.a;
            case 4:
                if (continuation instanceof y4v) {
                    y4vVar = (y4v) continuation;
                    int i9 = y4vVar.i;
                    if ((i9 & Level.ALL_INT) != 0) {
                        y4vVar.i = i9 - Level.ALL_INT;
                    } else {
                        y4vVar = new y4v(this, continuation);
                    }
                } else {
                    y4vVar = new y4v(this, continuation);
                }
                Object obj12 = y4vVar.h;
                Object obj13 = vo6.COROUTINE_SUSPENDED;
                int i10 = y4vVar.i;
                if (i10 == 0) {
                    hzg.W(obj12);
                    Map map = (Map) obj;
                    map.getClass();
                    ArrayList arrayList = new ArrayList(map.size());
                    for (Map.Entry entry : map.entrySet()) {
                        b40.c cVarM29boximpl = b40.c.m29boximpl(b40.c.m30constructorimpl(((Number) entry.getKey()).longValue()));
                        Iterable<s0k> iterable = (Iterable) entry.getValue();
                        ArrayList arrayList2 = new ArrayList(jz4.q(10, iterable));
                        for (s0k s0kVar : iterable) {
                            String str = s0kVar.c;
                            str.getClass();
                            arrayList2.add(new a60(str, (z50) z50.getEntries().get(s0kVar.d), b40.c.m30constructorimpl(s0kVar.b)));
                        }
                        arrayList.add(new Pair(cVarM29boximpl, arrayList2));
                    }
                    Object objL = sjk.l(arrayList);
                    y4vVar.i = 1;
                    if (addVar.emit(objL, y4vVar) == obj13) {
                        return obj13;
                    }
                } else {
                    if (i10 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj12);
                }
                return Unit.a;
            case 5:
                if (continuation instanceof a5v) {
                    a5vVar = (a5v) continuation;
                    int i11 = a5vVar.i;
                    if ((i11 & Level.ALL_INT) != 0) {
                        a5vVar.i = i11 - Level.ALL_INT;
                    } else {
                        a5vVar = new a5v(this, continuation);
                    }
                } else {
                    a5vVar = new a5v(this, continuation);
                }
                Object obj14 = a5vVar.h;
                Object obj15 = vo6.COROUTINE_SUSPENDED;
                int i12 = a5vVar.i;
                if (i12 == 0) {
                    hzg.W(obj14);
                    Map map2 = (Map) obj;
                    map2.getClass();
                    ArrayList arrayList3 = new ArrayList(map2.size());
                    for (Map.Entry entry2 : map2.entrySet()) {
                        Map map3 = (Map) entry2.getValue();
                        ArrayList arrayList4 = new ArrayList(map3.size());
                        for (Map.Entry entry3 : map3.entrySet()) {
                            String str2 = (String) entry3.getKey();
                            str2.getClass();
                            arrayList4.add(new b60(str2, ((i1k) entry3.getValue()).a().floatValue()));
                        }
                        arrayList3.add(new Pair(b40.c.m29boximpl(b40.c.m30constructorimpl(((Number) entry2.getKey()).longValue())), arrayList4));
                    }
                    Object objL2 = sjk.l(arrayList3);
                    a5vVar.i = 1;
                    if (addVar.emit(objL2, a5vVar) == obj15) {
                        return obj15;
                    }
                } else {
                    if (i12 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj14);
                }
                return Unit.a;
            case 6:
                if (continuation instanceof mrv) {
                    mrvVar = (mrv) continuation;
                    int i13 = mrvVar.i;
                    if ((i13 & Level.ALL_INT) != 0) {
                        mrvVar.i = i13 - Level.ALL_INT;
                    } else {
                        mrvVar = new mrv(this, continuation);
                    }
                } else {
                    mrvVar = new mrv(this, continuation);
                }
                Object obj16 = mrvVar.h;
                Object obj17 = vo6.COROUTINE_SUSPENDED;
                int i14 = mrvVar.i;
                if (i14 == 0) {
                    hzg.W(obj16);
                    krv krvVar = orv.e;
                    Object o4dVar = new o4d((String) ((ghl) obj).c(lrv.a));
                    mrvVar.i = 1;
                    if (addVar.emit(o4dVar, mrvVar) == obj17) {
                        return obj17;
                    }
                } else {
                    if (i14 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj16);
                }
                return Unit.a;
            case 7:
                if (continuation instanceof o0w) {
                    o0wVar = (o0w) continuation;
                    int i15 = o0wVar.i;
                    if ((i15 & Level.ALL_INT) != 0) {
                        o0wVar.i = i15 - Level.ALL_INT;
                    } else {
                        o0wVar = new o0w(this, continuation);
                    }
                } else {
                    o0wVar = new o0w(this, continuation);
                }
                Object obj18 = o0wVar.h;
                Object obj19 = vo6.COROUTINE_SUSPENDED;
                int i16 = o0wVar.i;
                if (i16 == 0) {
                    hzg.W(obj18);
                    b40 b40Var = (b40) obj;
                    Object jxkVar = b40Var.getDetailLevel() == 100 ? new jxk(b40Var) : ixk.a;
                    o0wVar.i = 1;
                    if (addVar.emit(jxkVar, o0wVar) == obj19) {
                        return obj19;
                    }
                } else {
                    if (i16 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj18);
                }
                return Unit.a;
            case 8:
                if (continuation instanceof w0w) {
                    w0wVar = (w0w) continuation;
                    int i17 = w0wVar.i;
                    if ((i17 & Level.ALL_INT) != 0) {
                        w0wVar.i = i17 - Level.ALL_INT;
                    } else {
                        w0wVar = new w0w(this, continuation);
                    }
                } else {
                    w0wVar = new w0w(this, continuation);
                }
                Object obj20 = w0wVar.h;
                Object obj21 = vo6.COROUTINE_SUSPENDED;
                int i18 = w0wVar.i;
                if (i18 == 0) {
                    hzg.W(obj20);
                    if (((jyk) obj).getPlayRecap()) {
                        w0wVar.i = 1;
                        if (addVar.emit(obj, w0wVar) == obj21) {
                            return obj21;
                        }
                    }
                } else {
                    if (i18 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj20);
                }
                return Unit.a;
            case 9:
                if (continuation instanceof y0w) {
                    y0wVar = (y0w) continuation;
                    int i19 = y0wVar.i;
                    if ((i19 & Level.ALL_INT) != 0) {
                        y0wVar.i = i19 - Level.ALL_INT;
                    } else {
                        y0wVar = new y0w(this, continuation);
                    }
                } else {
                    y0wVar = new y0w(this, continuation);
                }
                Object obj22 = y0wVar.h;
                Object obj23 = vo6.COROUTINE_SUSPENDED;
                int i20 = y0wVar.i;
                if (i20 == 0) {
                    hzg.W(obj22);
                    if (!((jyk) obj).getPlayRecap()) {
                        y0wVar.i = 1;
                        if (addVar.emit(obj, y0wVar) == obj23) {
                            return obj23;
                        }
                    }
                } else {
                    if (i20 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj22);
                }
                return Unit.a;
            case 10:
                if (continuation instanceof e1w) {
                    e1wVar = (e1w) continuation;
                    int i21 = e1wVar.i;
                    if ((i21 & Level.ALL_INT) != 0) {
                        e1wVar.i = i21 - Level.ALL_INT;
                    } else {
                        e1wVar = new e1w(this, continuation);
                    }
                } else {
                    e1wVar = new e1w(this, continuation);
                }
                Object obj24 = e1wVar.h;
                Object obj25 = vo6.COROUTINE_SUSPENDED;
                int i22 = e1wVar.i;
                if (i22 == 0) {
                    hzg.W(obj24);
                    if (obj instanceof jxk) {
                        e1wVar.i = 1;
                        if (addVar.emit(obj, e1wVar) == obj25) {
                            return obj25;
                        }
                    }
                } else {
                    if (i22 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj24);
                }
                return Unit.a;
            case 11:
                if (continuation instanceof g1w) {
                    g1wVar = (g1w) continuation;
                    int i23 = g1wVar.i;
                    if ((i23 & Level.ALL_INT) != 0) {
                        g1wVar.i = i23 - Level.ALL_INT;
                    } else {
                        g1wVar = new g1w(this, continuation);
                    }
                } else {
                    g1wVar = new g1w(this, continuation);
                }
                Object obj26 = g1wVar.h;
                Object obj27 = vo6.COROUTINE_SUSPENDED;
                int i24 = g1wVar.i;
                if (i24 == 0) {
                    hzg.W(obj26);
                    Object obj28 = ((jxk) obj).a;
                    g1wVar.i = 1;
                    if (addVar.emit(obj28, g1wVar) == obj27) {
                        return obj27;
                    }
                } else {
                    if (i24 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj26);
                }
                return Unit.a;
            case 12:
                if (continuation instanceof i1w) {
                    i1wVar = (i1w) continuation;
                    int i25 = i1wVar.i;
                    if ((i25 & Level.ALL_INT) != 0) {
                        i1wVar.i = i25 - Level.ALL_INT;
                    } else {
                        i1wVar = new i1w(this, continuation);
                    }
                } else {
                    i1wVar = new i1w(this, continuation);
                }
                Object obj29 = i1wVar.h;
                Object obj30 = vo6.COROUTINE_SUSPENDED;
                int i26 = i1wVar.i;
                if (i26 == 0) {
                    hzg.W(obj29);
                    Object r30Var = new r30(((b40) obj).getRemoteId());
                    i1wVar.i = 1;
                    if (addVar.emit(r30Var, i1wVar) == obj30) {
                        return obj30;
                    }
                } else {
                    if (i26 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj29);
                }
                return Unit.a;
            case 13:
                if (continuation instanceof m1w) {
                    m1wVar = (m1w) continuation;
                    int i27 = m1wVar.i;
                    if ((i27 & Level.ALL_INT) != 0) {
                        m1wVar.i = i27 - Level.ALL_INT;
                    } else {
                        m1wVar = new m1w(this, continuation);
                    }
                } else {
                    m1wVar = new m1w(this, continuation);
                }
                Object obj31 = m1wVar.h;
                Object obj32 = vo6.COROUTINE_SUSPENDED;
                int i28 = m1wVar.i;
                if (i28 == 0) {
                    hzg.W(obj31);
                    Object objValueOf = Boolean.valueOf(((k0w) obj) != null);
                    m1wVar.i = 1;
                    if (addVar.emit(objValueOf, m1wVar) == obj32) {
                        return obj32;
                    }
                } else {
                    if (i28 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj31);
                }
                return Unit.a;
            case 14:
                if (continuation instanceof e6w) {
                    e6wVar = (e6w) continuation;
                    int i29 = e6wVar.i;
                    if ((i29 & Level.ALL_INT) != 0) {
                        e6wVar.i = i29 - Level.ALL_INT;
                    } else {
                        e6wVar = new e6w(this, continuation);
                    }
                } else {
                    e6wVar = new e6w(this, continuation);
                }
                Object obj33 = e6wVar.h;
                Object obj34 = vo6.COROUTINE_SUSPENDED;
                int i30 = e6wVar.i;
                if (i30 == 0) {
                    hzg.W(obj33);
                    float fFloatValue = ((Number) obj).floatValue();
                    if (fFloatValue == 0.0f || fFloatValue == 1.0f) {
                        e6wVar.i = 1;
                        if (addVar.emit(obj, e6wVar) == obj34) {
                            return obj34;
                        }
                    }
                } else {
                    if (i30 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj33);
                }
                return Unit.a;
            case 15:
                if (continuation instanceof wlw) {
                    wlwVar = (wlw) continuation;
                    int i31 = wlwVar.i;
                    if ((i31 & Level.ALL_INT) != 0) {
                        wlwVar.i = i31 - Level.ALL_INT;
                    } else {
                        wlwVar = new wlw(this, continuation);
                    }
                } else {
                    wlwVar = new wlw(this, continuation);
                }
                Object obj35 = wlwVar.h;
                Object obj36 = vo6.COROUTINE_SUSPENDED;
                int i32 = wlwVar.i;
                if (i32 == 0) {
                    hzg.W(obj35);
                    List<hc8> list = (List) obj;
                    ArrayList arrayList5 = new ArrayList(jz4.q(10, list));
                    for (hc8 hc8Var : list) {
                        arrayList5.add(new ykw(hc8Var.a, hc8Var.b));
                    }
                    wlwVar.i = 1;
                    if (addVar.emit(arrayList5, wlwVar) == obj36) {
                        return obj36;
                    }
                } else {
                    if (i32 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj35);
                }
                return Unit.a;
            case 16:
                if (continuation instanceof qmw) {
                    qmwVar = (qmw) continuation;
                    int i33 = qmwVar.i;
                    if ((i33 & Level.ALL_INT) != 0) {
                        qmwVar.i = i33 - Level.ALL_INT;
                    } else {
                        qmwVar = new qmw(this, continuation);
                    }
                } else {
                    qmwVar = new qmw(this, continuation);
                }
                Object obj37 = qmwVar.h;
                Object obj38 = vo6.COROUTINE_SUSPENDED;
                int i34 = qmwVar.i;
                if (i34 == 0) {
                    hzg.W(obj37);
                    List list2 = (List) obj;
                    ArrayList arrayList6 = new ArrayList(jz4.q(10, list2));
                    Iterator it = list2.iterator();
                    while (it.hasNext()) {
                        arrayList6.add(yiz.a((yiz) it.next(), false, 4194239));
                    }
                    Object umwVar = new umw(arrayList6);
                    qmwVar.i = 1;
                    if (addVar.emit(umwVar, qmwVar) == obj38) {
                        return obj38;
                    }
                } else {
                    if (i34 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj37);
                }
                return Unit.a;
            case 17:
                if (continuation instanceof smw) {
                    smwVar = (smw) continuation;
                    int i35 = smwVar.i;
                    if ((i35 & Level.ALL_INT) != 0) {
                        smwVar.i = i35 - Level.ALL_INT;
                    } else {
                        smwVar = new smw(this, continuation);
                    }
                } else {
                    smwVar = new smw(this, continuation);
                }
                Object obj39 = smwVar.h;
                Object obj40 = vo6.COROUTINE_SUSPENDED;
                int i36 = smwVar.i;
                if (i36 == 0) {
                    hzg.W(obj39);
                    Object objValueOf2 = Boolean.valueOf(((umw) obj).a.size() > 3);
                    smwVar.i = 1;
                    if (addVar.emit(objValueOf2, smwVar) == obj40) {
                        return obj40;
                    }
                } else {
                    if (i36 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj39);
                }
                return Unit.a;
            case 18:
                if (continuation instanceof a4x) {
                    a4xVar = (a4x) continuation;
                    int i37 = a4xVar.i;
                    if ((i37 & Level.ALL_INT) != 0) {
                        a4xVar.i = i37 - Level.ALL_INT;
                    } else {
                        a4xVar = new a4x(this, continuation);
                    }
                } else {
                    a4xVar = new a4x(this, continuation);
                }
                Object obj41 = a4xVar.h;
                Object obj42 = vo6.COROUTINE_SUSPENDED;
                int i38 = a4xVar.i;
                if (i38 == 0) {
                    hzg.W(obj41);
                    Object obj43 = ((Pair) obj).c;
                    a4xVar.i = 1;
                    if (addVar.emit(obj43, a4xVar) == obj42) {
                        return obj42;
                    }
                } else {
                    if (i38 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj41);
                }
                return Unit.a;
            case 19:
                if (continuation instanceof c7x) {
                    c7xVar = (c7x) continuation;
                    int i39 = c7xVar.i;
                    if ((i39 & Level.ALL_INT) != 0) {
                        c7xVar.i = i39 - Level.ALL_INT;
                    } else {
                        c7xVar = new c7x(this, continuation);
                    }
                } else {
                    c7xVar = new c7x(this, continuation);
                }
                Object obj44 = c7xVar.h;
                Object obj45 = vo6.COROUTINE_SUSPENDED;
                int i40 = c7xVar.i;
                if (i40 == 0) {
                    hzg.W(obj44);
                    fb00 fb00Var = (fb00) obj;
                    eb00 eb00Var = fb00Var instanceof eb00 ? (eb00) fb00Var : null;
                    if (eb00Var != null && (t60Var = eb00Var.a) != null && (l0uVarV = baj.V(t60Var)) != null && (aztVar = l0uVarV.a) != null && (!aztVar.b.a.isEmpty())) {
                        z = true;
                    }
                    Object objValueOf3 = Boolean.valueOf(z);
                    c7xVar.i = 1;
                    if (addVar.emit(objValueOf3, c7xVar) == obj45) {
                        return obj45;
                    }
                } else {
                    if (i40 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj44);
                }
                return Unit.a;
            case 20:
                if (continuation instanceof l7x) {
                    l7xVar = (l7x) continuation;
                    int i41 = l7xVar.i;
                    if ((i41 & Level.ALL_INT) != 0) {
                        l7xVar.i = i41 - Level.ALL_INT;
                    } else {
                        l7xVar = new l7x(this, continuation);
                    }
                } else {
                    l7xVar = new l7x(this, continuation);
                }
                Object obj46 = l7xVar.h;
                Object obj47 = vo6.COROUTINE_SUSPENDED;
                int i42 = l7xVar.i;
                if (i42 == 0) {
                    hzg.W(obj46);
                    Object j7xVar = new j7x((t60) obj);
                    l7xVar.i = 1;
                    if (addVar.emit(j7xVar, l7xVar) == obj47) {
                        return obj47;
                    }
                } else {
                    if (i42 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj46);
                }
                return Unit.a;
            case 21:
                if (continuation instanceof nbx) {
                    nbxVar = (nbx) continuation;
                    int i43 = nbxVar.i;
                    if ((i43 & Level.ALL_INT) != 0) {
                        nbxVar.i = i43 - Level.ALL_INT;
                    } else {
                        nbxVar = new nbx(this, continuation);
                    }
                } else {
                    nbxVar = new nbx(this, continuation);
                }
                Object obj48 = nbxVar.h;
                Object obj49 = vo6.COROUTINE_SUSPENDED;
                int i44 = nbxVar.i;
                if (i44 == 0) {
                    hzg.W(obj48);
                    if (((Boolean) obj).booleanValue()) {
                        nbxVar.i = 1;
                        if (addVar.emit(obj, nbxVar) == obj49) {
                            return obj49;
                        }
                    }
                } else {
                    if (i44 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj48);
                }
                return Unit.a;
            case 22:
                if (continuation instanceof aqx) {
                    aqxVar = (aqx) continuation;
                    int i45 = aqxVar.i;
                    if ((i45 & Level.ALL_INT) != 0) {
                        aqxVar.i = i45 - Level.ALL_INT;
                    } else {
                        aqxVar = new aqx(this, continuation);
                    }
                } else {
                    aqxVar = new aqx(this, continuation);
                }
                Object obj50 = aqxVar.h;
                Object obj51 = vo6.COROUTINE_SUSPENDED;
                int i46 = aqxVar.i;
                if (i46 == 0) {
                    hzg.W(obj50);
                    iun iunVar = (iun) obj;
                    Object obj52 = iunVar != null ? iunVar.a : null;
                    aqxVar.i = 1;
                    if (addVar.emit(obj52, aqxVar) == obj51) {
                        return obj51;
                    }
                } else {
                    if (i46 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj50);
                }
                return Unit.a;
            case 23:
                if (continuation instanceof jqx) {
                    jqxVar = (jqx) continuation;
                    int i47 = jqxVar.i;
                    if ((i47 & Level.ALL_INT) != 0) {
                        jqxVar.i = i47 - Level.ALL_INT;
                    } else {
                        jqxVar = new jqx(this, continuation);
                    }
                } else {
                    jqxVar = new jqx(this, continuation);
                }
                Object obj53 = jqxVar.h;
                Object obj54 = vo6.COROUTINE_SUSPENDED;
                int i48 = jqxVar.i;
                if (i48 == 0) {
                    hzg.W(obj53);
                    n0x n0xVar = (n0x) obj;
                    if (n0xVar instanceof m0x) {
                        List list3 = ((m0x) n0xVar).a;
                        ArrayList arrayList7 = new ArrayList();
                        for (Object obj55 : list3) {
                            if (((k0x) obj55).e) {
                                arrayList7.add(obj55);
                            }
                        }
                        lp20Var = new lp20(list3.size(), CollectionsKt.B0(arrayList7, new lsw(b2)));
                    } else {
                        if (!Intrinsics.f(n0xVar, l0x.a)) {
                            k530.a();
                            return null;
                        }
                        lp20Var = new lp20(0, y9a.b);
                    }
                    Object nqxVar = new nqx(lp20Var);
                    jqxVar.i = 1;
                    if (addVar.emit(nqxVar, jqxVar) == obj54) {
                        return obj54;
                    }
                } else {
                    if (i48 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj53);
                }
                return Unit.a;
            case 24:
                if (continuation instanceof v9y) {
                    v9yVar = (v9y) continuation;
                    int i49 = v9yVar.i;
                    if ((i49 & Level.ALL_INT) != 0) {
                        v9yVar.i = i49 - Level.ALL_INT;
                    } else {
                        v9yVar = new v9y(this, continuation);
                    }
                } else {
                    v9yVar = new v9y(this, continuation);
                }
                Object obj56 = v9yVar.h;
                Object obj57 = vo6.COROUTINE_SUSPENDED;
                int i50 = v9yVar.i;
                if (i50 == 0) {
                    hzg.W(obj56);
                    if (((eez) obj) == eez.RECORDING) {
                        v9yVar.i = 1;
                        if (addVar.emit(obj, v9yVar) == obj57) {
                            return obj57;
                        }
                    }
                } else {
                    if (i50 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj56);
                }
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                if (continuation instanceof rey) {
                    reyVar = (rey) continuation;
                    int i51 = reyVar.i;
                    if ((i51 & Level.ALL_INT) != 0) {
                        reyVar.i = i51 - Level.ALL_INT;
                    } else {
                        reyVar = new rey(this, continuation);
                    }
                } else {
                    reyVar = new rey(this, continuation);
                }
                Object obj58 = reyVar.h;
                Object obj59 = vo6.COROUTINE_SUSPENDED;
                int i52 = reyVar.i;
                if (i52 == 0) {
                    hzg.W(obj58);
                    Object obj60 = ((t60) obj).g.b;
                    reyVar.i = 1;
                    if (addVar.emit(obj60, reyVar) == obj59) {
                        return obj59;
                    }
                } else {
                    if (i52 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj58);
                }
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                if (continuation instanceof uey) {
                    ueyVar = (uey) continuation;
                    int i53 = ueyVar.i;
                    if ((i53 & Level.ALL_INT) != 0) {
                        ueyVar.i = i53 - Level.ALL_INT;
                    } else {
                        ueyVar = new uey(this, continuation);
                    }
                } else {
                    ueyVar = new uey(this, continuation);
                }
                Object obj61 = ueyVar.h;
                Object obj62 = vo6.COROUTINE_SUSPENDED;
                int i54 = ueyVar.i;
                if (i54 == 0) {
                    hzg.W(obj61);
                    Object objS = zlv.s(zlv.o(new p1d(CollectionsKt.J((List) obj), true, hbw.i), hbw.j));
                    ueyVar.i = 1;
                    if (addVar.emit(objS, ueyVar) == obj62) {
                        return obj62;
                    }
                } else {
                    if (i54 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj61);
                }
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                if (continuation instanceof l8z) {
                    l8zVar = (l8z) continuation;
                    int i55 = l8zVar.i;
                    if ((i55 & Level.ALL_INT) != 0) {
                        l8zVar.i = i55 - Level.ALL_INT;
                    } else {
                        l8zVar = new l8z(this, continuation);
                    }
                } else {
                    l8zVar = new l8z(this, continuation);
                }
                Object obj63 = l8zVar.h;
                Object obj64 = vo6.COROUTINE_SUSPENDED;
                int i56 = l8zVar.i;
                if (i56 == 0) {
                    hzg.W(obj63);
                    Object objValueOf4 = Boolean.valueOf(((obe) obj).a == i8e.List);
                    l8zVar.i = 1;
                    if (addVar.emit(objValueOf4, l8zVar) == obj64) {
                        return obj64;
                    }
                } else {
                    if (i56 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj63);
                }
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                if (continuation instanceof t8z) {
                    t8zVar = (t8z) continuation;
                    int i57 = t8zVar.i;
                    if ((i57 & Level.ALL_INT) != 0) {
                        t8zVar.i = i57 - Level.ALL_INT;
                    } else {
                        t8zVar = new t8z(this, continuation);
                    }
                } else {
                    t8zVar = new t8z(this, continuation);
                }
                Object obj65 = t8zVar.h;
                Object obj66 = vo6.COROUTINE_SUSPENDED;
                int i58 = t8zVar.i;
                if (i58 == 0) {
                    hzg.W(obj65);
                    if (obj instanceof r7z) {
                        t8zVar.i = 1;
                        if (addVar.emit(obj, t8zVar) == obj66) {
                            return obj66;
                        }
                    }
                } else {
                    if (i58 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj65);
                }
                return Unit.a;
            default:
                if (continuation instanceof v8z) {
                    v8zVar = (v8z) continuation;
                    int i59 = v8zVar.i;
                    if ((i59 & Level.ALL_INT) != 0) {
                        v8zVar.i = i59 - Level.ALL_INT;
                    } else {
                        v8zVar = new v8z(this, continuation);
                    }
                } else {
                    v8zVar = new v8z(this, continuation);
                }
                Object obj67 = v8zVar.h;
                Object obj68 = vo6.COROUTINE_SUSPENDED;
                int i60 = v8zVar.i;
                if (i60 == 0) {
                    hzg.W(obj67);
                    Object obj69 = ((r7z) obj).a;
                    v8zVar.i = 1;
                    if (addVar.emit(obj69, v8zVar) == obj68) {
                        return obj68;
                    }
                } else {
                    if (i60 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj67);
                }
                return Unit.a;
        }
    }

    public /* synthetic */ inu(add addVar, Object obj, byte b) {
        this.b = b;
        this.c = addVar;
    }
}
