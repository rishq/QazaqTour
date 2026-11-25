package defpackage;

import ch.qos.logback.classic.Level;
import ch.qos.logback.core.CoreConstants;
import io.ktor.sse.ServerSentEventKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class j0 implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ add c;

    public /* synthetic */ j0(add addVar, byte b) {
        this.b = b;
        this.c = addVar;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:123:0x0204  */
    /* JADX WARN: Code duplicated, block: B:142:0x0247  */
    /* JADX WARN: Code duplicated, block: B:161:0x028a  */
    /* JADX WARN: Code duplicated, block: B:197:0x032f  */
    /* JADX WARN: Code duplicated, block: B:213:0x0378  */
    /* JADX WARN: Code duplicated, block: B:229:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:245:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:261:0x043f  */
    /* JADX WARN: Code duplicated, block: B:277:0x047b  */
    /* JADX WARN: Code duplicated, block: B:295:0x04ba  */
    /* JADX WARN: Code duplicated, block: B:29:0x007f  */
    /* JADX WARN: Code duplicated, block: B:313:0x04f9  */
    /* JADX WARN: Code duplicated, block: B:331:0x0535  */
    /* JADX WARN: Code duplicated, block: B:354:0x0586  */
    /* JADX WARN: Code duplicated, block: B:374:0x05dd  */
    /* JADX WARN: Code duplicated, block: B:393:0x0620  */
    /* JADX WARN: Code duplicated, block: B:417:0x06f7  */
    /* JADX WARN: Code duplicated, block: B:439:0x0744  */
    /* JADX WARN: Code duplicated, block: B:455:0x0786  */
    /* JADX WARN: Code duplicated, block: B:471:0x07c2  */
    /* JADX WARN: Code duplicated, block: B:489:0x0803  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:505:0x083f  */
    /* JADX WARN: Code duplicated, block: B:524:0x0882  */
    /* JADX WARN: Code duplicated, block: B:540:0x08c9  */
    /* JADX WARN: Code duplicated, block: B:556:0x090a  */
    /* JADX WARN: Code duplicated, block: B:69:0x0108  */
    /* JADX WARN: Code duplicated, block: B:85:0x0170  */
    /* JADX WARN: Code duplicated, block: B:9:0x0022  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r8v19, types: [x80] */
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
        i0 i0Var;
        jf jfVar;
        mf mfVar;
        xi xiVar;
        cm cmVar;
        sr srVar;
        nz nzVar;
        pz pzVar;
        z80 z80Var;
        j01 j01Var;
        l01 l01Var;
        uc1 uc1Var;
        zr1 zr1Var;
        bv1 bv1Var;
        jw1 jw1Var;
        sw1 sw1Var;
        ex1 ex1Var;
        nx1 nx1Var;
        sx1 sx1Var;
        yx1 yx1Var;
        gy1 gy1Var;
        m72 m72Var;
        uk2 uk2Var;
        cz2 cz2Var;
        p53 p53Var;
        p93 p93Var;
        av3 av3Var;
        wv4 wv4Var;
        h75 h75Var;
        d85 d85Var;
        byte b = this.b;
        Object obj2 = vr1.a;
        add addVar = this.c;
        Object x80Var = 0;
        dhwVar = null;
        Object dhwVar = null;
        switch (b) {
            case 0:
                if (continuation instanceof i0) {
                    i0Var = (i0) continuation;
                    int i = i0Var.i;
                    if ((i & Level.ALL_INT) != 0) {
                        i0Var.i = i - Level.ALL_INT;
                    } else {
                        i0Var = new i0(this, continuation);
                    }
                } else {
                    i0Var = new i0(this, continuation);
                }
                Object obj3 = i0Var.h;
                Object obj4 = vo6.COROUTINE_SUSPENDED;
                int i2 = i0Var.i;
                if (i2 == 0) {
                    hzg.W(obj3);
                    if (((eez) obj) != eez.OFF) {
                        i0Var.i = 1;
                        if (addVar.emit(obj, i0Var) == obj4) {
                            return obj4;
                        }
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
                if (continuation instanceof jf) {
                    jfVar = (jf) continuation;
                    int i3 = jfVar.i;
                    if ((i3 & Level.ALL_INT) != 0) {
                        jfVar.i = i3 - Level.ALL_INT;
                    } else {
                        jfVar = new jf(this, continuation);
                    }
                } else {
                    jfVar = new jf(this, continuation);
                }
                Object obj5 = jfVar.h;
                Object obj6 = vo6.COROUTINE_SUSPENDED;
                int i4 = jfVar.i;
                if (i4 == 0) {
                    hzg.W(obj5);
                    nsy nsyVar = (nsy) obj;
                    nsyVar.getClass();
                    Object downloadStateUiModel$default = msy.toDownloadStateUiModel$default(nsyVar, null, 1, null);
                    jfVar.i = 1;
                    if (addVar.emit(downloadStateUiModel$default, jfVar) == obj6) {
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
                if (continuation instanceof mf) {
                    mfVar = (mf) continuation;
                    int i5 = mfVar.i;
                    if ((i5 & Level.ALL_INT) != 0) {
                        mfVar.i = i5 - Level.ALL_INT;
                    } else {
                        mfVar = new mf(this, continuation);
                    }
                } else {
                    mfVar = new mf(this, continuation);
                }
                Object obj7 = mfVar.h;
                Object obj8 = vo6.COROUTINE_SUSPENDED;
                int i6 = mfVar.i;
                if (i6 == 0) {
                    hzg.W(obj7);
                    Pair pair = (Pair) obj;
                    Object pm9Var = new pm9((vn9) pair.b, (vn9) pair.c);
                    mfVar.i = 1;
                    if (addVar.emit(pm9Var, mfVar) == obj8) {
                        return obj8;
                    }
                } else {
                    if (i6 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj7);
                }
                return Unit.a;
            case 3:
                if (continuation instanceof xi) {
                    xiVar = (xi) continuation;
                    int i7 = xiVar.i;
                    if ((i7 & Level.ALL_INT) != 0) {
                        xiVar.i = i7 - Level.ALL_INT;
                    } else {
                        xiVar = new xi(this, continuation);
                    }
                } else {
                    xiVar = new xi(this, continuation);
                }
                Object obj9 = xiVar.h;
                Object obj10 = vo6.COROUTINE_SUSPENDED;
                int i8 = xiVar.i;
                if (i8 == 0) {
                    hzg.W(obj9);
                    Object objValueOf = Boolean.valueOf(((qi) obj) == qi.TREATMENT);
                    xiVar.i = 1;
                    if (addVar.emit(objValueOf, xiVar) == obj10) {
                        return obj10;
                    }
                } else {
                    if (i8 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj9);
                }
                return Unit.a;
            case 4:
                if (continuation instanceof cm) {
                    cmVar = (cm) continuation;
                    int i9 = cmVar.i;
                    if ((i9 & Level.ALL_INT) != 0) {
                        cmVar.i = i9 - Level.ALL_INT;
                    } else {
                        cmVar = new cm(this, continuation);
                    }
                } else {
                    cmVar = new cm(this, continuation);
                }
                Object obj11 = cmVar.h;
                Object obj12 = vo6.COROUTINE_SUSPENDED;
                int i10 = cmVar.i;
                if (i10 == 0) {
                    hzg.W(obj11);
                    Object obj13 = Unit.a;
                    cmVar.i = 1;
                    if (addVar.emit(obj13, cmVar) == obj12) {
                        return obj12;
                    }
                } else {
                    if (i10 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj11);
                }
                return Unit.a;
            case 5:
                if (continuation instanceof sr) {
                    srVar = (sr) continuation;
                    int i11 = srVar.i;
                    if ((i11 & Level.ALL_INT) != 0) {
                        srVar.i = i11 - Level.ALL_INT;
                    } else {
                        srVar = new sr(this, continuation);
                    }
                } else {
                    srVar = new sr(this, continuation);
                }
                Object obj14 = srVar.h;
                Object obj15 = vo6.COROUTINE_SUSPENDED;
                int i12 = srVar.i;
                if (i12 == 0) {
                    hzg.W(obj14);
                    if (((Boolean) obj).booleanValue()) {
                        srVar.i = 1;
                        if (addVar.emit(obj, srVar) == obj15) {
                            return obj15;
                        }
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
                if (continuation instanceof nz) {
                    nzVar = (nz) continuation;
                    int i13 = nzVar.i;
                    if ((i13 & Level.ALL_INT) != 0) {
                        nzVar.i = i13 - Level.ALL_INT;
                    } else {
                        nzVar = new nz(this, continuation);
                    }
                } else {
                    nzVar = new nz(this, continuation);
                }
                Object obj16 = nzVar.h;
                Object obj17 = vo6.COROUTINE_SUSPENDED;
                int i14 = nzVar.i;
                if (i14 == 0) {
                    hzg.W(obj16);
                    Object obj18 = ((iz) obj).b;
                    nzVar.i = 1;
                    if (addVar.emit(obj18, nzVar) == obj17) {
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
                if (continuation instanceof pz) {
                    pzVar = (pz) continuation;
                    int i15 = pzVar.i;
                    if ((i15 & Level.ALL_INT) != 0) {
                        pzVar.i = i15 - Level.ALL_INT;
                    } else {
                        pzVar = new pz(this, continuation);
                    }
                } else {
                    pzVar = new pz(this, continuation);
                }
                Object obj19 = pzVar.h;
                Object obj20 = vo6.COROUTINE_SUSPENDED;
                int i16 = pzVar.i;
                if (i16 == 0) {
                    hzg.W(obj19);
                    Object objValueOf2 = Boolean.valueOf(((lxm) obj).c());
                    pzVar.i = 1;
                    if (addVar.emit(objValueOf2, pzVar) == obj20) {
                        return obj20;
                    }
                } else {
                    if (i16 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj19);
                }
                return Unit.a;
            case 8:
                if (continuation instanceof z80) {
                    z80Var = (z80) continuation;
                    int i17 = z80Var.i;
                    if ((i17 & Level.ALL_INT) != 0) {
                        z80Var.i = i17 - Level.ALL_INT;
                    } else {
                        z80Var = new z80(this, continuation);
                    }
                } else {
                    z80Var = new z80(this, continuation);
                }
                Object obj21 = z80Var.h;
                Object obj22 = vo6.COROUTINE_SUSPENDED;
                int i18 = z80Var.i;
                if (i18 == 0) {
                    hzg.W(obj21);
                    w7s w7sVar = (w7s) obj;
                    u7s u7sVar = w7sVar instanceof u7s ? (u7s) w7sVar : null;
                    x80Var = u7sVar != null ? new x80(u7sVar.m, u7sVar.d) : 0;
                    z80Var.i = 1;
                    if (addVar.emit(x80Var, z80Var) == obj22) {
                        return obj22;
                    }
                } else {
                    if (i18 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj21);
                }
                return Unit.a;
            case 9:
                if (continuation instanceof j01) {
                    j01Var = (j01) continuation;
                    int i19 = j01Var.i;
                    if ((i19 & Level.ALL_INT) != 0) {
                        j01Var.i = i19 - Level.ALL_INT;
                    } else {
                        j01Var = new j01(this, continuation);
                    }
                } else {
                    j01Var = new j01(this, continuation);
                }
                Object obj23 = j01Var.h;
                Object obj24 = vo6.COROUTINE_SUSPENDED;
                int i20 = j01Var.i;
                if (i20 == 0) {
                    hzg.W(obj23);
                    List<sy0> list = (List) obj;
                    ArrayList arrayList = new ArrayList(jz4.q(10, list));
                    for (sy0 sy0Var : list) {
                        Regex regex = ty0.a;
                        sy0Var.getClass();
                        String strC = sy0Var.c();
                        List<String> listH = ty0.a.h(0, StringsKt.s0(StringsKt.r0(StringsKt.j0(strC, ServerSentEventKt.COLON, strC)).toString(), CoreConstants.CURLY_LEFT, CoreConstants.CURLY_RIGHT));
                        ArrayList arrayList2 = new ArrayList(jz4.q(10, listH));
                        for (String str : listH) {
                            arrayList2.add(StringsKt.m0('=', str, str) + " = " + StringsKt.i0('=', str, str));
                        }
                        arrayList.add(new o01(isg.c0(arrayList2), StringsKt.r0(StringsKt.n0(strC, ServerSentEventKt.COLON)).toString()));
                    }
                    Object objC0 = isg.c0(arrayList);
                    j01Var.i = 1;
                    if (addVar.emit(objC0, j01Var) == obj24) {
                        return obj24;
                    }
                } else {
                    if (i20 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj23);
                }
                return Unit.a;
            case 10:
                if (continuation instanceof l01) {
                    l01Var = (l01) continuation;
                    int i21 = l01Var.i;
                    if ((i21 & Level.ALL_INT) != 0) {
                        l01Var.i = i21 - Level.ALL_INT;
                    } else {
                        l01Var = new l01(this, continuation);
                    }
                } else {
                    l01Var = new l01(this, continuation);
                }
                Object obj25 = l01Var.h;
                Object obj26 = vo6.COROUTINE_SUSPENDED;
                int i22 = l01Var.i;
                if (i22 == 0) {
                    hzg.W(obj25);
                    Object objValueOf3 = Boolean.valueOf(((qg8) obj) == qg8.AnalyticsEvents);
                    l01Var.i = 1;
                    if (addVar.emit(objValueOf3, l01Var) == obj26) {
                        return obj26;
                    }
                } else {
                    if (i22 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj25);
                }
                return Unit.a;
            case 11:
                if (continuation instanceof uc1) {
                    uc1Var = (uc1) continuation;
                    int i23 = uc1Var.i;
                    if ((i23 & Level.ALL_INT) != 0) {
                        uc1Var.i = i23 - Level.ALL_INT;
                    } else {
                        uc1Var = new uc1(this, continuation);
                    }
                } else {
                    uc1Var = new uc1(this, continuation);
                }
                Object obj27 = uc1Var.h;
                Object obj28 = vo6.COROUTINE_SUSPENDED;
                int i24 = uc1Var.i;
                if (i24 == 0) {
                    hzg.W(obj27);
                    Pair pair2 = (Pair) obj;
                    float fFloatValue = ((Number) pair2.b).floatValue();
                    float fFloatValue2 = ((Number) pair2.c).floatValue();
                    if (!Float.isNaN(fFloatValue) && !Float.isNaN(fFloatValue2)) {
                        uc1Var.i = 1;
                        if (addVar.emit(obj, uc1Var) == obj28) {
                            return obj28;
                        }
                    }
                } else {
                    if (i24 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj27);
                }
                return Unit.a;
            case 12:
                if (continuation instanceof zr1) {
                    zr1Var = (zr1) continuation;
                    int i25 = zr1Var.i;
                    if ((i25 & Level.ALL_INT) != 0) {
                        zr1Var.i = i25 - Level.ALL_INT;
                    } else {
                        zr1Var = new zr1(this, continuation);
                    }
                } else {
                    zr1Var = new zr1(this, continuation);
                }
                Object obj29 = zr1Var.h;
                Object obj30 = vo6.COROUTINE_SUSPENDED;
                int i26 = zr1Var.i;
                if (i26 == 0) {
                    hzg.W(obj29);
                    x1r x1rVar = (x1r) obj;
                    if (!Intrinsics.f(x1rVar, s1r.a)) {
                        if (!Intrinsics.f(x1rVar, v1r.a)) {
                            k530.a();
                            return null;
                        }
                        obj2 = wr1.a;
                    }
                    zr1Var.i = 1;
                    if (addVar.emit(obj2, zr1Var) == obj30) {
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
                if (continuation instanceof bv1) {
                    bv1Var = (bv1) continuation;
                    int i27 = bv1Var.i;
                    if ((i27 & Level.ALL_INT) != 0) {
                        bv1Var.i = i27 - Level.ALL_INT;
                    } else {
                        bv1Var = new bv1(this, continuation);
                    }
                } else {
                    bv1Var = new bv1(this, continuation);
                }
                Object obj31 = bv1Var.h;
                Object obj32 = vo6.COROUTINE_SUSPENDED;
                int i28 = bv1Var.i;
                if (i28 == 0) {
                    hzg.W(obj31);
                    if (obj instanceof gjl) {
                        bv1Var.i = 1;
                        if (addVar.emit(obj, bv1Var) == obj32) {
                            return obj32;
                        }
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
                if (continuation instanceof jw1) {
                    jw1Var = (jw1) continuation;
                    int i29 = jw1Var.i;
                    if ((i29 & Level.ALL_INT) != 0) {
                        jw1Var.i = i29 - Level.ALL_INT;
                    } else {
                        jw1Var = new jw1(this, continuation);
                    }
                } else {
                    jw1Var = new jw1(this, continuation);
                }
                Object obj33 = jw1Var.h;
                Object obj34 = vo6.COROUTINE_SUSPENDED;
                int i30 = jw1Var.i;
                if (i30 == 0) {
                    hzg.W(obj33);
                    if (((c84) obj) instanceof b84) {
                        jw1Var.i = 1;
                        if (addVar.emit(obj, jw1Var) == obj34) {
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
                if (continuation instanceof sw1) {
                    sw1Var = (sw1) continuation;
                    int i31 = sw1Var.i;
                    if ((i31 & Level.ALL_INT) != 0) {
                        sw1Var.i = i31 - Level.ALL_INT;
                    } else {
                        sw1Var = new sw1(this, continuation);
                    }
                } else {
                    sw1Var = new sw1(this, continuation);
                }
                Object obj35 = sw1Var.h;
                Object obj36 = vo6.COROUTINE_SUSPENDED;
                int i32 = sw1Var.i;
                if (i32 == 0) {
                    hzg.W(obj35);
                    if (((c84) obj) instanceof b84) {
                        sw1Var.i = 1;
                        if (addVar.emit(obj, sw1Var) == obj36) {
                            return obj36;
                        }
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
                if (continuation instanceof ex1) {
                    ex1Var = (ex1) continuation;
                    int i33 = ex1Var.i;
                    if ((i33 & Level.ALL_INT) != 0) {
                        ex1Var.i = i33 - Level.ALL_INT;
                    } else {
                        ex1Var = new ex1(this, continuation);
                    }
                } else {
                    ex1Var = new ex1(this, continuation);
                }
                Object obj37 = ex1Var.h;
                Object obj38 = vo6.COROUTINE_SUSPENDED;
                int i34 = ex1Var.i;
                if (i34 == 0) {
                    hzg.W(obj37);
                    Object obj39 = ((f27) obj).b;
                    ex1Var.i = 1;
                    if (addVar.emit(obj39, ex1Var) == obj38) {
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
                if (continuation instanceof nx1) {
                    nx1Var = (nx1) continuation;
                    int i35 = nx1Var.i;
                    if ((i35 & Level.ALL_INT) != 0) {
                        nx1Var.i = i35 - Level.ALL_INT;
                    } else {
                        nx1Var = new nx1(this, continuation);
                    }
                } else {
                    nx1Var = new nx1(this, continuation);
                }
                Object obj40 = nx1Var.h;
                Object obj41 = vo6.COROUTINE_SUSPENDED;
                int i36 = nx1Var.i;
                if (i36 == 0) {
                    hzg.W(obj40);
                    os1 os1Var = (os1) obj;
                    Object pair3 = new Pair(os1Var.b(), os1Var.i());
                    nx1Var.i = 1;
                    if (addVar.emit(pair3, nx1Var) == obj41) {
                        return obj41;
                    }
                } else {
                    if (i36 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj40);
                }
                return Unit.a;
            case 18:
                if (continuation instanceof sx1) {
                    sx1Var = (sx1) continuation;
                    int i37 = sx1Var.i;
                    if ((i37 & Level.ALL_INT) != 0) {
                        sx1Var.i = i37 - Level.ALL_INT;
                    } else {
                        sx1Var = new sx1(this, continuation);
                    }
                } else {
                    sx1Var = new sx1(this, continuation);
                }
                Object obj42 = sx1Var.h;
                Object obj43 = vo6.COROUTINE_SUSPENDED;
                int i38 = sx1Var.i;
                if (i38 == 0) {
                    hzg.W(obj42);
                    Object objI = ((os1) obj).i();
                    sx1Var.i = 1;
                    if (addVar.emit(objI, sx1Var) == obj43) {
                        return obj43;
                    }
                } else {
                    if (i38 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj42);
                }
                return Unit.a;
            case 19:
                if (continuation instanceof yx1) {
                    yx1Var = (yx1) continuation;
                    int i39 = yx1Var.i;
                    if ((i39 & Level.ALL_INT) != 0) {
                        yx1Var.i = i39 - Level.ALL_INT;
                    } else {
                        yx1Var = new yx1(this, continuation);
                    }
                } else {
                    yx1Var = new yx1(this, continuation);
                }
                Object obj44 = yx1Var.h;
                Object obj45 = vo6.COROUTINE_SUSPENDED;
                int i40 = yx1Var.i;
                if (i40 == 0) {
                    hzg.W(obj44);
                    Object objValueOf4 = Boolean.valueOf(Intrinsics.f((xr1) obj, obj2));
                    yx1Var.i = 1;
                    if (addVar.emit(objValueOf4, yx1Var) == obj45) {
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
                if (continuation instanceof gy1) {
                    gy1Var = (gy1) continuation;
                    int i41 = gy1Var.i;
                    if ((i41 & Level.ALL_INT) != 0) {
                        gy1Var.i = i41 - Level.ALL_INT;
                    } else {
                        gy1Var = new gy1(this, continuation);
                    }
                } else {
                    gy1Var = new gy1(this, continuation);
                }
                Object obj46 = gy1Var.h;
                Object obj47 = vo6.COROUTINE_SUSPENDED;
                int i42 = gy1Var.i;
                if (i42 == 0) {
                    hzg.W(obj46);
                    Object rioVar = new rio((float) Math.toDegrees(((mbo) obj).a[2]));
                    gy1Var.i = 1;
                    if (addVar.emit(rioVar, gy1Var) == obj47) {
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
                if (continuation instanceof m72) {
                    m72Var = (m72) continuation;
                    int i43 = m72Var.i;
                    if ((i43 & Level.ALL_INT) != 0) {
                        m72Var.i = i43 - Level.ALL_INT;
                    } else {
                        m72Var = new m72(this, continuation);
                    }
                } else {
                    m72Var = new m72(this, continuation);
                }
                Object obj48 = m72Var.h;
                Object obj49 = vo6.COROUTINE_SUSPENDED;
                int i44 = m72Var.i;
                if (i44 == 0) {
                    hzg.W(obj48);
                    long j = ((bhw) obj).a;
                    ut3 cg9Var = dg9.c;
                    if (j == 9205357640488583168L) {
                        dhwVar = dhw.c;
                    } else {
                        b2s b2sVar = kb20.b;
                        if (bhw.e(j) >= 0.5d && bhw.c(j) >= 0.5d) {
                            float fE = bhw.e(j);
                            ut3 cg9Var2 = (Float.isInfinite(fE) || Float.isNaN(fE)) ? cg9Var : new cg9(gmk.b(bhw.e(j)));
                            float fC = bhw.c(j);
                            if (!Float.isInfinite(fC) && !Float.isNaN(fC)) {
                                cg9Var = new cg9(gmk.b(bhw.c(j)));
                            }
                            dhwVar = new dhw(cg9Var2, cg9Var);
                        }
                    }
                    if (dhwVar != null) {
                        m72Var.i = 1;
                        if (addVar.emit(dhwVar, m72Var) == obj49) {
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
                if (continuation instanceof uk2) {
                    uk2Var = (uk2) continuation;
                    int i45 = uk2Var.i;
                    if ((i45 & Level.ALL_INT) != 0) {
                        uk2Var.i = i45 - Level.ALL_INT;
                    } else {
                        uk2Var = new uk2(this, continuation);
                    }
                } else {
                    uk2Var = new uk2(this, continuation);
                }
                Object obj50 = uk2Var.h;
                Object obj51 = vo6.COROUTINE_SUSPENDED;
                int i46 = uk2Var.i;
                if (i46 == 0) {
                    hzg.W(obj50);
                    Object objValueOf5 = Boolean.valueOf(((gn2) obj) != gn2.AuthorizedFeaturePreviews);
                    uk2Var.i = 1;
                    if (addVar.emit(objValueOf5, uk2Var) == obj51) {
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
                if (continuation instanceof cz2) {
                    cz2Var = (cz2) continuation;
                    int i47 = cz2Var.i;
                    if ((i47 & Level.ALL_INT) != 0) {
                        cz2Var.i = i47 - Level.ALL_INT;
                    } else {
                        cz2Var = new cz2(this, continuation);
                    }
                } else {
                    cz2Var = new cz2(this, continuation);
                }
                Object obj52 = cz2Var.h;
                Object obj53 = vo6.COROUTINE_SUSPENDED;
                int i48 = cz2Var.i;
                if (i48 == 0) {
                    hzg.W(obj52);
                    Object objValueOf6 = Boolean.valueOf(((zy2) obj) == zy2.TREATMENT);
                    cz2Var.i = 1;
                    if (addVar.emit(objValueOf6, cz2Var) == obj53) {
                        return obj53;
                    }
                } else {
                    if (i48 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj52);
                }
                return Unit.a;
            case 24:
                if (continuation instanceof p53) {
                    p53Var = (p53) continuation;
                    int i49 = p53Var.i;
                    if ((i49 & Level.ALL_INT) != 0) {
                        p53Var.i = i49 - Level.ALL_INT;
                    } else {
                        p53Var = new p53(this, continuation);
                    }
                } else {
                    p53Var = new p53(this, continuation);
                }
                Object obj54 = p53Var.h;
                Object obj55 = vo6.COROUTINE_SUSPENDED;
                int i50 = p53Var.i;
                if (i50 == 0) {
                    hzg.W(obj54);
                    Object objValueOf7 = Boolean.valueOf(((y53) obj) == y53.TREATMENT);
                    p53Var.i = 1;
                    if (addVar.emit(objValueOf7, p53Var) == obj55) {
                        return obj55;
                    }
                } else {
                    if (i50 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj54);
                }
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                if (continuation instanceof p93) {
                    p93Var = (p93) continuation;
                    int i51 = p93Var.i;
                    if ((i51 & Level.ALL_INT) != 0) {
                        p93Var.i = i51 - Level.ALL_INT;
                    } else {
                        p93Var = new p93(this, continuation);
                    }
                } else {
                    p93Var = new p93(this, continuation);
                }
                Object obj56 = p93Var.h;
                Object obj57 = vo6.COROUTINE_SUSPENDED;
                int i52 = p93Var.i;
                if (i52 == 0) {
                    hzg.W(obj56);
                    Object ea10Var = new ea10(isg.G(new ca10(ggc.NavigatorNetworkTrafficReduced, ((mf8) obj) == mf8.TOGGLE_ON, da10.Low)));
                    p93Var.i = 1;
                    if (addVar.emit(ea10Var, p93Var) == obj57) {
                        return obj57;
                    }
                } else {
                    if (i52 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj56);
                }
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                if (continuation instanceof av3) {
                    av3Var = (av3) continuation;
                    int i53 = av3Var.i;
                    if ((i53 & Level.ALL_INT) != 0) {
                        av3Var.i = i53 - Level.ALL_INT;
                    } else {
                        av3Var = new av3(this, continuation);
                    }
                } else {
                    av3Var = new av3(this, continuation);
                }
                Object obj58 = av3Var.h;
                Object obj59 = vo6.COROUTINE_SUSPENDED;
                int i54 = av3Var.i;
                if (i54 == 0) {
                    hzg.W(obj58);
                    ufl uflVar = (ufl) obj;
                    xdd xddVar = new xdd(new ced((cgu) uflVar.b.c, new q1d(uflVar, x80Var, (byte) 21)), new vj5((Object) uflVar, (Continuation) x80Var, (byte) 5), (byte) 0);
                    p0p p0pVar = uflVar.a;
                    Object p0pVar2 = new p0p(xddVar, p0pVar.b, p0pVar.c, new tck(uflVar, (byte) 6));
                    av3Var.i = 1;
                    if (addVar.emit(p0pVar2, av3Var) == obj59) {
                        return obj59;
                    }
                } else {
                    if (i54 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj58);
                }
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                if (continuation instanceof wv4) {
                    wv4Var = (wv4) continuation;
                    int i55 = wv4Var.i;
                    if ((i55 & Level.ALL_INT) != 0) {
                        wv4Var.i = i55 - Level.ALL_INT;
                    } else {
                        wv4Var = new wv4(this, continuation);
                    }
                } else {
                    wv4Var = new wv4(this, continuation);
                }
                Object obj60 = wv4Var.h;
                Object obj61 = vo6.COROUTINE_SUSPENDED;
                int i56 = wv4Var.i;
                if (i56 == 0) {
                    hzg.W(obj60);
                    Object obj62 = ((gct) obj).b;
                    Object obj63 = obj62 instanceof fct ? null : obj62;
                    if (obj63 != null) {
                        wv4Var.i = 1;
                        if (addVar.emit(obj63, wv4Var) == obj61) {
                            return obj61;
                        }
                    }
                } else {
                    if (i56 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj60);
                }
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                if (continuation instanceof h75) {
                    h75Var = (h75) continuation;
                    int i57 = h75Var.i;
                    if ((i57 & Level.ALL_INT) != 0) {
                        h75Var.i = i57 - Level.ALL_INT;
                    } else {
                        h75Var = new h75(this, continuation);
                    }
                } else {
                    h75Var = new h75(this, continuation);
                }
                Object obj64 = h75Var.h;
                Object obj65 = vo6.COROUTINE_SUSPENDED;
                int i58 = h75Var.i;
                if (i58 == 0) {
                    hzg.W(obj64);
                    sm2 sm2Var = (sm2) obj;
                    Object l = sm2Var.c ? new Long(sm2Var.a) : null;
                    h75Var.i = 1;
                    if (addVar.emit(l, h75Var) == obj65) {
                        return obj65;
                    }
                } else {
                    if (i58 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj64);
                }
                return Unit.a;
            default:
                if (continuation instanceof d85) {
                    d85Var = (d85) continuation;
                    int i59 = d85Var.i;
                    if ((i59 & Level.ALL_INT) != 0) {
                        d85Var.i = i59 - Level.ALL_INT;
                    } else {
                        d85Var = new d85(this, continuation);
                    }
                } else {
                    d85Var = new d85(this, continuation);
                }
                Object obj66 = d85Var.h;
                Object obj67 = vo6.COROUTINE_SUSPENDED;
                int i60 = d85Var.i;
                if (i60 == 0) {
                    hzg.W(obj66);
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it = ((Map) obj).entrySet().iterator();
                    while (it.hasNext()) {
                        oz4.w(arrayList3, (Iterable) ((Map.Entry) it.next()).getValue());
                    }
                    d85Var.i = 1;
                    if (addVar.emit(arrayList3, d85Var) == obj67) {
                        return obj67;
                    }
                } else {
                    if (i60 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj66);
                }
                return Unit.a;
        }
    }
}
