package defpackage;

import ch.qos.logback.classic.Level;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.content.ListId;
import com.alltrails.alltrails.ui.homepage.HomepageState;
import com.alltrails.explore.header.ui.ExploreHeaderViewState;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class j85 implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ add c;

    public /* synthetic */ j85(add addVar, byte b) {
        this.b = b;
        this.c = addVar;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0199  */
    /* JADX WARN: Code duplicated, block: B:117:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:141:0x0290  */
    /* JADX WARN: Code duplicated, block: B:157:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:181:0x0383  */
    /* JADX WARN: Code duplicated, block: B:197:0x03bf  */
    /* JADX WARN: Code duplicated, block: B:213:0x0405  */
    /* JADX WARN: Code duplicated, block: B:229:0x044a  */
    /* JADX WARN: Code duplicated, block: B:245:0x048f  */
    /* JADX WARN: Code duplicated, block: B:25:0x0065  */
    /* JADX WARN: Code duplicated, block: B:263:0x04d0  */
    /* JADX WARN: Code duplicated, block: B:279:0x051c  */
    /* JADX WARN: Code duplicated, block: B:300:0x0570  */
    /* JADX WARN: Code duplicated, block: B:321:0x05c4  */
    /* JADX WARN: Code duplicated, block: B:337:0x0610  */
    /* JADX WARN: Code duplicated, block: B:353:0x065b  */
    /* JADX WARN: Code duplicated, block: B:369:0x069d  */
    /* JADX WARN: Code duplicated, block: B:385:0x06dd  */
    /* JADX WARN: Code duplicated, block: B:403:0x0719  */
    /* JADX WARN: Code duplicated, block: B:419:0x0759  */
    /* JADX WARN: Code duplicated, block: B:437:0x0797  */
    /* JADX WARN: Code duplicated, block: B:43:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:456:0x07da  */
    /* JADX WARN: Code duplicated, block: B:475:0x0822  */
    /* JADX WARN: Code duplicated, block: B:491:0x0862  */
    /* JADX WARN: Code duplicated, block: B:507:0x08a2  */
    /* JADX WARN: Code duplicated, block: B:523:0x08e4  */
    /* JADX WARN: Code duplicated, block: B:65:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:85:0x015d  */
    /* JADX WARN: Code duplicated, block: B:9:0x0022  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [add] */
    /* JADX WARN: Type inference failed for: r8v0, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r8v69 */
    /* JADX WARN: Type inference failed for: r8v9, types: [java.lang.Object] */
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
        i85 i85Var;
        m95 m95Var;
        q95 q95Var;
        s95 s95Var;
        u95 u95Var;
        w95 w95Var;
        ju5 ju5Var;
        bv5 bv5Var;
        ev5 ev5Var;
        kv5 kv5Var;
        mv5 mv5Var;
        aw5 aw5Var;
        cw5 cw5Var;
        gx5 gx5Var;
        ix5 ix5Var;
        kx5 kx5Var;
        cy5 cy5Var;
        a56 a56Var;
        x96 x96Var;
        z96 z96Var;
        bb6 bb6Var;
        eb6 eb6Var;
        gb6 gb6Var;
        ib6 ib6Var;
        wd6 wd6Var;
        ae6 ae6Var;
        ie6 ie6Var;
        bt6 bt6Var;
        dt6 dt6Var;
        ft6 ft6Var;
        byte b = this.b;
        int i = 2;
        boolean z = false;
        byte b2 = 10;
        ?? r4 = this.c;
        ?? num = 0;
        switch (b) {
            case 0:
                if (continuation instanceof i85) {
                    i85Var = (i85) continuation;
                    int i2 = i85Var.i;
                    if ((i2 & Level.ALL_INT) != 0) {
                        i85Var.i = i2 - Level.ALL_INT;
                    } else {
                        i85Var = new i85(this, continuation);
                    }
                } else {
                    i85Var = new i85(this, continuation);
                }
                Object obj2 = i85Var.h;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i3 = i85Var.i;
                if (i3 == 0) {
                    hzg.W(obj2);
                    p0p p0pVarN = bti.N((p0p) obj, new tr1(i, num, b2));
                    i85Var.i = 1;
                    if (r4.emit(p0pVarN, i85Var) == vo6Var) {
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
                if (continuation instanceof m95) {
                    m95Var = (m95) continuation;
                    int i4 = m95Var.i;
                    if ((i4 & Level.ALL_INT) != 0) {
                        m95Var.i = i4 - Level.ALL_INT;
                    } else {
                        m95Var = new m95(this, continuation);
                    }
                } else {
                    m95Var = new m95(this, continuation);
                }
                Object obj3 = m95Var.h;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                int i5 = m95Var.i;
                if (i5 == 0) {
                    hzg.W(obj3);
                    Boolean boolValueOf = Boolean.valueOf(((pew) obj).a instanceof kyi);
                    m95Var.i = 1;
                    if (r4.emit(boolValueOf, m95Var) == vo6Var2) {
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
                if (continuation instanceof q95) {
                    q95Var = (q95) continuation;
                    int i6 = q95Var.i;
                    if ((i6 & Level.ALL_INT) != 0) {
                        q95Var.i = i6 - Level.ALL_INT;
                    } else {
                        q95Var = new q95(this, continuation);
                    }
                } else {
                    q95Var = new q95(this, continuation);
                }
                Object obj4 = q95Var.h;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                int i7 = q95Var.i;
                if (i7 == 0) {
                    hzg.W(obj4);
                    Boolean boolValueOf2 = Boolean.valueOf(((f45) obj).c);
                    q95Var.i = 1;
                    if (r4.emit(boolValueOf2, q95Var) == vo6Var3) {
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
                if (continuation instanceof s95) {
                    s95Var = (s95) continuation;
                    int i8 = s95Var.i;
                    if ((i8 & Level.ALL_INT) != 0) {
                        s95Var.i = i8 - Level.ALL_INT;
                    } else {
                        s95Var = new s95(this, continuation);
                    }
                } else {
                    s95Var = new s95(this, continuation);
                }
                Object obj5 = s95Var.h;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                int i9 = s95Var.i;
                if (i9 == 0) {
                    hzg.W(obj5);
                    Boolean boolValueOf3 = Boolean.valueOf(((f45) obj).b);
                    s95Var.i = 1;
                    if (r4.emit(boolValueOf3, s95Var) == vo6Var4) {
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
                if (continuation instanceof u95) {
                    u95Var = (u95) continuation;
                    int i10 = u95Var.i;
                    if ((i10 & Level.ALL_INT) != 0) {
                        u95Var.i = i10 - Level.ALL_INT;
                    } else {
                        u95Var = new u95(this, continuation);
                    }
                } else {
                    u95Var = new u95(this, continuation);
                }
                Object obj6 = u95Var.h;
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                int i11 = u95Var.i;
                if (i11 == 0) {
                    hzg.W(obj6);
                    num = ((Boolean) obj).booleanValue() ? new Integer(R.string.community_post_comments_max_characters_reached) : 0;
                    u95Var.i = 1;
                    if (r4.emit(num, u95Var) == vo6Var5) {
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
                if (continuation instanceof w95) {
                    w95Var = (w95) continuation;
                    int i12 = w95Var.i;
                    if ((i12 & Level.ALL_INT) != 0) {
                        w95Var.i = i12 - Level.ALL_INT;
                    } else {
                        w95Var = new w95(this, continuation);
                    }
                } else {
                    w95Var = new w95(this, continuation);
                }
                Object obj7 = w95Var.h;
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                int i13 = w95Var.i;
                if (i13 == 0) {
                    hzg.W(obj7);
                    Boolean boolValueOf4 = Boolean.valueOf(((j95) obj) == j95.Enabled);
                    w95Var.i = 1;
                    if (r4.emit(boolValueOf4, w95Var) == vo6Var6) {
                        return vo6Var6;
                    }
                } else {
                    if (i13 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj7);
                }
                return Unit.a;
            case 6:
                if (continuation instanceof ju5) {
                    ju5Var = (ju5) continuation;
                    int i14 = ju5Var.i;
                    if ((i14 & Level.ALL_INT) != 0) {
                        ju5Var.i = i14 - Level.ALL_INT;
                    } else {
                        ju5Var = new ju5(this, continuation);
                    }
                } else {
                    ju5Var = new ju5(this, continuation);
                }
                Object obj8 = ju5Var.h;
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                int i15 = ju5Var.i;
                if (i15 == 0) {
                    hzg.W(obj8);
                    Object obj9 = ((Pair) obj).c;
                    if (obj9 != null) {
                        ju5Var.i = 1;
                        if (r4.emit(obj9, ju5Var) == vo6Var7) {
                            return vo6Var7;
                        }
                    }
                } else {
                    if (i15 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj8);
                }
                return Unit.a;
            case 7:
                if (continuation instanceof bv5) {
                    bv5Var = (bv5) continuation;
                    int i16 = bv5Var.i;
                    if ((i16 & Level.ALL_INT) != 0) {
                        bv5Var.i = i16 - Level.ALL_INT;
                    } else {
                        bv5Var = new bv5(this, continuation);
                    }
                } else {
                    bv5Var = new bv5(this, continuation);
                }
                Object obj10 = bv5Var.h;
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                int i17 = bv5Var.i;
                if (i17 == 0) {
                    hzg.W(obj10);
                    Boolean boolValueOf5 = Boolean.valueOf(((ExploreHeaderViewState) obj).f);
                    bv5Var.i = 1;
                    if (r4.emit(boolValueOf5, bv5Var) == vo6Var8) {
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
                if (continuation instanceof ev5) {
                    ev5Var = (ev5) continuation;
                    int i18 = ev5Var.i;
                    if ((i18 & Level.ALL_INT) != 0) {
                        ev5Var.i = i18 - Level.ALL_INT;
                    } else {
                        ev5Var = new ev5(this, continuation);
                    }
                } else {
                    ev5Var = new ev5(this, continuation);
                }
                Object obj11 = ev5Var.h;
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                int i19 = ev5Var.i;
                if (i19 == 0) {
                    hzg.W(obj11);
                    if (obj instanceof aub) {
                        ev5Var.i = 1;
                        if (r4.emit(obj, ev5Var) == vo6Var9) {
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
                if (continuation instanceof kv5) {
                    kv5Var = (kv5) continuation;
                    int i20 = kv5Var.i;
                    if ((i20 & Level.ALL_INT) != 0) {
                        kv5Var.i = i20 - Level.ALL_INT;
                    } else {
                        kv5Var = new kv5(this, continuation);
                    }
                } else {
                    kv5Var = new kv5(this, continuation);
                }
                Object obj12 = kv5Var.h;
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                int i21 = kv5Var.i;
                if (i21 == 0) {
                    hzg.W(obj12);
                    Boolean boolValueOf6 = Boolean.valueOf(((k7w) obj).h);
                    kv5Var.i = 1;
                    if (r4.emit(boolValueOf6, kv5Var) == vo6Var10) {
                        return vo6Var10;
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
                if (continuation instanceof mv5) {
                    mv5Var = (mv5) continuation;
                    int i22 = mv5Var.i;
                    if ((i22 & Level.ALL_INT) != 0) {
                        mv5Var.i = i22 - Level.ALL_INT;
                    } else {
                        mv5Var = new mv5(this, continuation);
                    }
                } else {
                    mv5Var = new mv5(this, continuation);
                }
                Object obj13 = mv5Var.h;
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                int i23 = mv5Var.i;
                if (i23 == 0) {
                    hzg.W(obj13);
                    Boolean boolValueOf7 = Boolean.valueOf(((HomepageState) obj).a());
                    mv5Var.i = 1;
                    if (r4.emit(boolValueOf7, mv5Var) == vo6Var11) {
                        return vo6Var11;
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
                if (continuation instanceof aw5) {
                    aw5Var = (aw5) continuation;
                    int i24 = aw5Var.i;
                    if ((i24 & Level.ALL_INT) != 0) {
                        aw5Var.i = i24 - Level.ALL_INT;
                    } else {
                        aw5Var = new aw5(this, continuation);
                    }
                } else {
                    aw5Var = new aw5(this, continuation);
                }
                Object obj14 = aw5Var.h;
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                int i25 = aw5Var.i;
                if (i25 == 0) {
                    hzg.W(obj14);
                    Integer num2 = new Integer(doy.c(((ow5) obj).b.equals(a0t.e)));
                    aw5Var.i = 1;
                    if (r4.emit(num2, aw5Var) == vo6Var12) {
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
                if (continuation instanceof cw5) {
                    cw5Var = (cw5) continuation;
                    int i26 = cw5Var.i;
                    if ((i26 & Level.ALL_INT) != 0) {
                        cw5Var.i = i26 - Level.ALL_INT;
                    } else {
                        cw5Var = new cw5(this, continuation);
                    }
                } else {
                    cw5Var = new cw5(this, continuation);
                }
                Object obj15 = cw5Var.h;
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                int i27 = cw5Var.i;
                if (i27 == 0) {
                    hzg.W(obj15);
                    Integer num3 = new Integer(doy.c(!((ow5) obj).b.equals(a0t.e)));
                    cw5Var.i = 1;
                    if (r4.emit(num3, cw5Var) == vo6Var13) {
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
                if (continuation instanceof gx5) {
                    gx5Var = (gx5) continuation;
                    int i28 = gx5Var.i;
                    if ((i28 & Level.ALL_INT) != 0) {
                        gx5Var.i = i28 - Level.ALL_INT;
                    } else {
                        gx5Var = new gx5(this, continuation);
                    }
                } else {
                    gx5Var = new gx5(this, continuation);
                }
                Object obj16 = gx5Var.h;
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                int i29 = gx5Var.i;
                if (i29 == 0) {
                    hzg.W(obj16);
                    gy5 gy5Var = (gy5) obj;
                    if (gy5Var.d.equals(gsv.g) && gy5Var.c == ux5.FINISHED) {
                        z = true;
                    }
                    Integer num4 = new Integer(doy.c(z));
                    gx5Var.i = 1;
                    if (r4.emit(num4, gx5Var) == vo6Var14) {
                        return vo6Var14;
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
                if (continuation instanceof ix5) {
                    ix5Var = (ix5) continuation;
                    int i30 = ix5Var.i;
                    if ((i30 & Level.ALL_INT) != 0) {
                        ix5Var.i = i30 - Level.ALL_INT;
                    } else {
                        ix5Var = new ix5(this, continuation);
                    }
                } else {
                    ix5Var = new ix5(this, continuation);
                }
                Object obj17 = ix5Var.h;
                vo6 vo6Var15 = vo6.COROUTINE_SUSPENDED;
                int i31 = ix5Var.i;
                if (i31 == 0) {
                    hzg.W(obj17);
                    gy5 gy5Var2 = (gy5) obj;
                    if (gy5Var2.c == ux5.LOADING && gy5Var2.d.equals(gsv.g)) {
                        z = true;
                    }
                    Integer num5 = new Integer(doy.c(z));
                    ix5Var.i = 1;
                    if (r4.emit(num5, ix5Var) == vo6Var15) {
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
                if (continuation instanceof kx5) {
                    kx5Var = (kx5) continuation;
                    int i32 = kx5Var.i;
                    if ((i32 & Level.ALL_INT) != 0) {
                        kx5Var.i = i32 - Level.ALL_INT;
                    } else {
                        kx5Var = new kx5(this, continuation);
                    }
                } else {
                    kx5Var = new kx5(this, continuation);
                }
                Object obj18 = kx5Var.h;
                vo6 vo6Var16 = vo6.COROUTINE_SUSPENDED;
                int i33 = kx5Var.i;
                if (i33 == 0) {
                    hzg.W(obj18);
                    Integer num6 = new Integer(doy.c(!((gy5) obj).d.equals(gsv.g)));
                    kx5Var.i = 1;
                    if (r4.emit(num6, kx5Var) == vo6Var16) {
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
                if (continuation instanceof cy5) {
                    cy5Var = (cy5) continuation;
                    int i34 = cy5Var.i;
                    if ((i34 & Level.ALL_INT) != 0) {
                        cy5Var.i = i34 - Level.ALL_INT;
                    } else {
                        cy5Var = new cy5(this, continuation);
                    }
                } else {
                    cy5Var = new cy5(this, continuation);
                }
                Object obj19 = cy5Var.h;
                vo6 vo6Var17 = vo6.COROUTINE_SUSPENDED;
                int i35 = cy5Var.i;
                if (i35 == 0) {
                    hzg.W(obj19);
                    if (((z36) obj).b instanceof g16) {
                        cy5Var.i = 1;
                        if (r4.emit(obj, cy5Var) == vo6Var17) {
                            return vo6Var17;
                        }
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
                if (continuation instanceof a56) {
                    a56Var = (a56) continuation;
                    int i36 = a56Var.i;
                    if ((i36 & Level.ALL_INT) != 0) {
                        a56Var.i = i36 - Level.ALL_INT;
                    } else {
                        a56Var = new a56(this, continuation);
                    }
                } else {
                    a56Var = new a56(this, continuation);
                }
                Object obj20 = a56Var.h;
                vo6 vo6Var18 = vo6.COROUTINE_SUSPENDED;
                int i37 = a56Var.i;
                if (i37 == 0) {
                    hzg.W(obj20);
                    p0p p0pVarB0 = bti.b0((p0p) obj, new tr1(i, num, (byte) 14));
                    a56Var.i = 1;
                    if (r4.emit(p0pVarB0, a56Var) == vo6Var18) {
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
                if (continuation instanceof x96) {
                    x96Var = (x96) continuation;
                    int i38 = x96Var.i;
                    if ((i38 & Level.ALL_INT) != 0) {
                        x96Var.i = i38 - Level.ALL_INT;
                    } else {
                        x96Var = new x96(this, continuation);
                    }
                } else {
                    x96Var = new x96(this, continuation);
                }
                Object obj21 = x96Var.h;
                vo6 vo6Var19 = vo6.COROUTINE_SUSPENDED;
                int i39 = x96Var.i;
                if (i39 == 0) {
                    hzg.W(obj21);
                    Integer num7 = new Integer(doy.c(((fa6) obj).b));
                    x96Var.i = 1;
                    if (r4.emit(num7, x96Var) == vo6Var19) {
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
                if (continuation instanceof z96) {
                    z96Var = (z96) continuation;
                    int i40 = z96Var.i;
                    if ((i40 & Level.ALL_INT) != 0) {
                        z96Var.i = i40 - Level.ALL_INT;
                    } else {
                        z96Var = new z96(this, continuation);
                    }
                } else {
                    z96Var = new z96(this, continuation);
                }
                Object obj22 = z96Var.h;
                vo6 vo6Var20 = vo6.COROUTINE_SUSPENDED;
                int i41 = z96Var.i;
                if (i41 == 0) {
                    hzg.W(obj22);
                    Integer num8 = new Integer(doy.c(!((fa6) obj).b));
                    z96Var.i = 1;
                    if (r4.emit(num8, z96Var) == vo6Var20) {
                        return vo6Var20;
                    }
                } else {
                    if (i41 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj22);
                }
                return Unit.a;
            case 20:
                if (continuation instanceof bb6) {
                    bb6Var = (bb6) continuation;
                    int i42 = bb6Var.i;
                    if ((i42 & Level.ALL_INT) != 0) {
                        bb6Var.i = i42 - Level.ALL_INT;
                    } else {
                        bb6Var = new bb6(this, continuation);
                    }
                } else {
                    bb6Var = new bb6(this, continuation);
                }
                Object obj23 = bb6Var.h;
                vo6 vo6Var21 = vo6.COROUTINE_SUSPENDED;
                int i43 = bb6Var.i;
                if (i43 == 0) {
                    hzg.W(obj23);
                    Map map = ((tyj) obj).e;
                    bb6Var.i = 1;
                    if (r4.emit(map, bb6Var) == vo6Var21) {
                        return vo6Var21;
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
                if (continuation instanceof eb6) {
                    eb6Var = (eb6) continuation;
                    int i44 = eb6Var.i;
                    if ((i44 & Level.ALL_INT) != 0) {
                        eb6Var.i = i44 - Level.ALL_INT;
                    } else {
                        eb6Var = new eb6(this, continuation);
                    }
                } else {
                    eb6Var = new eb6(this, continuation);
                }
                Object obj24 = eb6Var.h;
                vo6 vo6Var22 = vo6.COROUTINE_SUSPENDED;
                int i45 = eb6Var.i;
                if (i45 == 0) {
                    hzg.W(obj24);
                    Map map2 = (Map) obj;
                    ArrayList arrayList = new ArrayList(map2.size());
                    for (Map.Entry entry : map2.entrySet()) {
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
                    Map mapL = sjk.l(arrayList);
                    eb6Var.i = 1;
                    if (r4.emit(mapL, eb6Var) == vo6Var22) {
                        return vo6Var22;
                    }
                } else {
                    if (i45 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj24);
                }
                return Unit.a;
            case 22:
                if (continuation instanceof gb6) {
                    gb6Var = (gb6) continuation;
                    int i46 = gb6Var.i;
                    if ((i46 & Level.ALL_INT) != 0) {
                        gb6Var.i = i46 - Level.ALL_INT;
                    } else {
                        gb6Var = new gb6(this, continuation);
                    }
                } else {
                    gb6Var = new gb6(this, continuation);
                }
                Object obj25 = gb6Var.h;
                vo6 vo6Var23 = vo6.COROUTINE_SUSPENDED;
                int i47 = gb6Var.i;
                if (i47 == 0) {
                    hzg.W(obj25);
                    Map map3 = ((tyj) obj).f;
                    gb6Var.i = 1;
                    if (r4.emit(map3, gb6Var) == vo6Var23) {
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
                if (continuation instanceof ib6) {
                    ib6Var = (ib6) continuation;
                    int i48 = ib6Var.i;
                    if ((i48 & Level.ALL_INT) != 0) {
                        ib6Var.i = i48 - Level.ALL_INT;
                    } else {
                        ib6Var = new ib6(this, continuation);
                    }
                } else {
                    ib6Var = new ib6(this, continuation);
                }
                Object obj26 = ib6Var.h;
                vo6 vo6Var24 = vo6.COROUTINE_SUSPENDED;
                int i49 = ib6Var.i;
                if (i49 == 0) {
                    hzg.W(obj26);
                    Map map4 = (Map) obj;
                    ArrayList arrayList3 = new ArrayList(map4.size());
                    for (Map.Entry entry2 : map4.entrySet()) {
                        Map map5 = (Map) entry2.getValue();
                        ArrayList arrayList4 = new ArrayList(map5.size());
                        for (Map.Entry entry3 : map5.entrySet()) {
                            String str2 = (String) entry3.getKey();
                            str2.getClass();
                            arrayList4.add(new b60(str2, ((i1k) entry3.getValue()).a().floatValue()));
                        }
                        arrayList3.add(new Pair(b40.c.m29boximpl(b40.c.m30constructorimpl(((Number) entry2.getKey()).longValue())), arrayList4));
                    }
                    Map mapL2 = sjk.l(arrayList3);
                    ib6Var.i = 1;
                    if (r4.emit(mapL2, ib6Var) == vo6Var24) {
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
                if (continuation instanceof wd6) {
                    wd6Var = (wd6) continuation;
                    int i50 = wd6Var.i;
                    if ((i50 & Level.ALL_INT) != 0) {
                        wd6Var.i = i50 - Level.ALL_INT;
                    } else {
                        wd6Var = new wd6(this, continuation);
                    }
                } else {
                    wd6Var = new wd6(this, continuation);
                }
                Object obj27 = wd6Var.h;
                vo6 vo6Var25 = vo6.COROUTINE_SUSPENDED;
                int i51 = wd6Var.i;
                if (i51 == 0) {
                    hzg.W(obj27);
                    String str3 = ((cf6) obj).b;
                    wd6Var.i = 1;
                    if (r4.emit(str3, wd6Var) == vo6Var25) {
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
                if (continuation instanceof ae6) {
                    ae6Var = (ae6) continuation;
                    int i52 = ae6Var.i;
                    if ((i52 & Level.ALL_INT) != 0) {
                        ae6Var.i = i52 - Level.ALL_INT;
                    } else {
                        ae6Var = new ae6(this, continuation);
                    }
                } else {
                    ae6Var = new ae6(this, continuation);
                }
                Object obj28 = ae6Var.h;
                vo6 vo6Var26 = vo6.COROUTINE_SUSPENDED;
                int i53 = ae6Var.i;
                if (i53 == 0) {
                    hzg.W(obj28);
                    String str4 = ((cf6) obj).b;
                    ae6Var.i = 1;
                    if (r4.emit(str4, ae6Var) == vo6Var26) {
                        return vo6Var26;
                    }
                } else {
                    if (i53 != 1) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj28);
                }
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                if (continuation instanceof ie6) {
                    ie6Var = (ie6) continuation;
                    int i54 = ie6Var.i;
                    if ((i54 & Level.ALL_INT) != 0) {
                        ie6Var.i = i54 - Level.ALL_INT;
                    } else {
                        ie6Var = new ie6(this, continuation);
                    }
                } else {
                    ie6Var = new ie6(this, continuation);
                }
                Object obj29 = ie6Var.h;
                vo6 vo6Var27 = vo6.COROUTINE_SUSPENDED;
                int i55 = ie6Var.i;
                if (i55 == 0) {
                    hzg.W(obj29);
                    List list = (List) obj;
                    ArrayList arrayList5 = new ArrayList(jz4.q(10, list));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        phd.g(((b40) it.next()).getRemoteId(), arrayList5);
                    }
                    Set setQ0 = CollectionsKt.Q0(arrayList5);
                    ie6Var.i = 1;
                    if (r4.emit(setQ0, ie6Var) == vo6Var27) {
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
                if (continuation instanceof bt6) {
                    bt6Var = (bt6) continuation;
                    int i56 = bt6Var.i;
                    if ((i56 & Level.ALL_INT) != 0) {
                        bt6Var.i = i56 - Level.ALL_INT;
                    } else {
                        bt6Var = new bt6(this, continuation);
                    }
                } else {
                    bt6Var = new bt6(this, continuation);
                }
                Object obj30 = bt6Var.h;
                vo6 vo6Var28 = vo6.COROUTINE_SUSPENDED;
                int i57 = bt6Var.i;
                if (i57 == 0) {
                    hzg.W(obj30);
                    gu6 gu6Var = (gu6) obj;
                    ListId listId = gu6Var.d;
                    if ((x2j.l0(listId.c) != null ? listId : null) != null || x2j.l0(gu6Var.d.b) != null) {
                        bt6Var.i = 1;
                        if (r4.emit(obj, bt6Var) == vo6Var28) {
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
                if (continuation instanceof dt6) {
                    dt6Var = (dt6) continuation;
                    int i58 = dt6Var.i;
                    if ((i58 & Level.ALL_INT) != 0) {
                        dt6Var.i = i58 - Level.ALL_INT;
                    } else {
                        dt6Var = new dt6(this, continuation);
                    }
                } else {
                    dt6Var = new dt6(this, continuation);
                }
                Object obj31 = dt6Var.h;
                vo6 vo6Var29 = vo6.COROUTINE_SUSPENDED;
                int i59 = dt6Var.i;
                if (i59 == 0) {
                    hzg.W(obj31);
                    if (mbj.h0((String) ((Pair) obj).b)) {
                        dt6Var.i = 1;
                        if (r4.emit(obj, dt6Var) == vo6Var29) {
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
                if (continuation instanceof ft6) {
                    ft6Var = (ft6) continuation;
                    int i60 = ft6Var.i;
                    if ((i60 & Level.ALL_INT) != 0) {
                        ft6Var.i = i60 - Level.ALL_INT;
                    } else {
                        ft6Var = new ft6(this, continuation);
                    }
                } else {
                    ft6Var = new ft6(this, continuation);
                }
                Object obj32 = ft6Var.h;
                vo6 vo6Var30 = vo6.COROUTINE_SUSPENDED;
                int i61 = ft6Var.i;
                if (i61 == 0) {
                    hzg.W(obj32);
                    gu6 gu6Var2 = (gu6) obj;
                    Pair pair = new Pair(gu6Var2.a, gu6Var2.b);
                    ft6Var.i = 1;
                    if (r4.emit(pair, ft6Var) == vo6Var30) {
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
}
