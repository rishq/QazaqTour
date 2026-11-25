package defpackage;

import android.content.Context;
import androidx.compose.ui.platform.ComposeView;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.community.feed.community.CommunityFeedConfiguration;
import com.alltrails.alltrails.ui.homepage.HomepageFragment;
import com.mapbox.maps.MapView;
import com.mapbox.maps.Style;
import io.netty.handler.codec.http.HttpConstants;
import java.io.Serializable;
import java.time.Duration;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class jz extends lwx implements y3e {
    public final /* synthetic */ byte h;
    public boolean i;
    public Object j;
    public /* synthetic */ Object k;
    public /* synthetic */ Object l;
    public final /* synthetic */ Object m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jz(uhl uhlVar, String str, boolean z, njp njpVar, Continuation continuation) {
        super(3, continuation);
        this.h = (byte) 16;
        this.k = uhlVar;
        this.l = str;
        this.i = z;
        this.m = njpVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:212:0x051f  */
    /* JADX WARN: Code duplicated, block: B:241:0x05a7  */
    /* JADX WARN: Code duplicated, block: B:244:0x05c6  */
    /* JADX WARN: Code duplicated, block: B:247:0x05d0  */
    /* JADX WARN: Code duplicated, block: B:248:0x05d6  */
    /* JADX WARN: Code duplicated, block: B:251:0x05e0  */
    /* JADX WARN: Code duplicated, block: B:252:0x05e6  */
    /* JADX WARN: Code duplicated, block: B:255:0x05f0  */
    /* JADX WARN: Code duplicated, block: B:256:0x05f6  */
    /* JADX WARN: Code duplicated, block: B:259:0x0600  */
    /* JADX WARN: Code duplicated, block: B:260:0x0606  */
    /* JADX WARN: Code duplicated, block: B:263:0x0610  */
    /* JADX WARN: Code duplicated, block: B:264:0x0616  */
    /* JADX WARN: Code duplicated, block: B:267:0x0620  */
    /* JADX WARN: Code duplicated, block: B:268:0x0626  */
    /* JADX WARN: Code duplicated, block: B:271:0x0630  */
    /* JADX WARN: Code duplicated, block: B:272:0x0636  */
    /* JADX WARN: Code duplicated, block: B:275:0x0640  */
    /* JADX WARN: Code duplicated, block: B:276:0x0646  */
    /* JADX WARN: Code duplicated, block: B:279:0x064f  */
    /* JADX WARN: Code duplicated, block: B:280:0x0655  */
    /* JADX WARN: Code duplicated, block: B:283:0x065e  */
    /* JADX WARN: Code duplicated, block: B:284:0x0663  */
    /* JADX WARN: Code duplicated, block: B:287:0x066c  */
    /* JADX WARN: Code duplicated, block: B:288:0x0671  */
    /* JADX WARN: Code duplicated, block: B:291:0x067a  */
    /* JADX WARN: Code duplicated, block: B:292:0x067f  */
    /* JADX WARN: Code duplicated, block: B:295:0x0688  */
    /* JADX WARN: Code duplicated, block: B:296:0x068d  */
    /* JADX WARN: Code duplicated, block: B:299:0x0696  */
    /* JADX WARN: Code duplicated, block: B:300:0x069b  */
    /* JADX WARN: Code duplicated, block: B:302:0x06a3  */
    /* JADX WARN: Code duplicated, block: B:303:0x06c1  */
    /* JADX WARN: Code duplicated, block: B:307:0x06eb  */
    /* JADX WARN: Code duplicated, block: B:309:0x06ee  */
    /* JADX WARN: Code duplicated, block: B:311:0x06f1  */
    /* JADX WARN: Code duplicated, block: B:313:0x0708  */
    /* JADX WARN: Code duplicated, block: B:316:0x072c  */
    /* JADX WARN: Code duplicated, block: B:319:0x0732  */
    /* JADX WARN: Code duplicated, block: B:320:0x0741  */
    /* JADX WARN: Code duplicated, block: B:323:0x0766  */
    /* JADX WARN: Code duplicated, block: B:325:0x076c  */
    /* JADX WARN: Code duplicated, block: B:327:0x076f  */
    /* JADX WARN: Code duplicated, block: B:329:0x0772  */
    /* JADX WARN: Code duplicated, block: B:331:0x0775  */
    /* JADX WARN: Code duplicated, block: B:333:0x0778  */
    /* JADX WARN: Code duplicated, block: B:335:0x077b  */
    /* JADX WARN: Code duplicated, block: B:336:0x0781  */
    /* JADX WARN: Code duplicated, block: B:337:0x078a  */
    /* JADX WARN: Code duplicated, block: B:338:0x0793  */
    /* JADX WARN: Code duplicated, block: B:339:0x079c  */
    /* JADX WARN: Code duplicated, block: B:340:0x07a5  */
    /* JADX WARN: Code duplicated, block: B:341:0x07ae  */
    /* JADX WARN: Code duplicated, block: B:343:0x07c1  */
    /* JADX WARN: Code duplicated, block: B:346:0x07c6  */
    /* JADX WARN: Code duplicated, block: B:348:0x07cb  */
    /* JADX WARN: Code duplicated, block: B:351:0x07d2  */
    /* JADX WARN: Code duplicated, block: B:353:0x07d8  */
    /* JADX WARN: Code duplicated, block: B:354:0x07db  */
    /* JADX WARN: Code duplicated, block: B:357:0x082b  */
    /* JADX WARN: Code duplicated, block: B:358:0x0830  */
    /* JADX WARN: Code duplicated, block: B:360:0x0835  */
    /* JADX WARN: Code duplicated, block: B:361:0x0838  */
    /* JADX WARN: Code duplicated, block: B:362:0x083b  */
    /* JADX WARN: Code duplicated, block: B:363:0x083e  */
    /* JADX WARN: Code duplicated, block: B:364:0x0841  */
    /* JADX WARN: Code duplicated, block: B:365:0x0844  */
    /* JADX WARN: Code duplicated, block: B:366:0x0847  */
    /* JADX WARN: Code duplicated, block: B:368:0x0856  */
    /* JADX WARN: Code duplicated, block: B:382:0x0889  */
    /* JADX WARN: Code duplicated, block: B:385:0x088f  */
    /* JADX WARN: Code duplicated, block: B:386:0x0897  */
    /* JADX WARN: Code duplicated, block: B:389:0x089d  */
    /* JADX WARN: Code duplicated, block: B:391:0x08ce  */
    /* JADX WARN: Code duplicated, block: B:394:0x08de  */
    /* JADX WARN: Code duplicated, block: B:395:0x08f6  */
    /* JADX WARN: Code duplicated, block: B:397:0x08ff  */
    /* JADX WARN: Code duplicated, block: B:398:0x0914  */
    /* JADX WARN: Code duplicated, block: B:400:0x0923  */
    /* JADX WARN: Code duplicated, block: B:401:0x0926  */
    /* JADX WARN: Code duplicated, block: B:404:0x0958  */
    /* JADX WARN: Code duplicated, block: B:408:0x0979 A[RETURN] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v26, types: [java.lang.Object, java.time.ZonedDateTime] */
    /* JADX WARN: Type inference failed for: r6v27, types: [java.lang.Object, java.time.ZonedDateTime] */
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
    private final Object b(Object obj) {
        int hour;
        tfg tfgVar;
        mcj rb30Var;
        mcj mcjVar;
        tfg tfgVarH;
        g47 g47Var;
        Pair pair;
        op5 np5Var;
        cpy cpyVarE;
        CharSequence charSequence;
        cpy apyVar;
        fq5 fq5Var;
        ArrayList arrayList;
        final z48 z48Var;
        final boolean z;
        final ub10 ub10Var;
        int i;
        byte b;
        tfg tfgVarG;
        gfo gfoVar;
        o48 o48Var;
        hfo hfoVar;
        o48 o48Var2;
        rz20 rz20Var;
        ZoneId zoneId;
        srx srxVar;
        uws uwsVar;
        String str;
        apy apyVar2;
        lfo lfoVar;
        ez20 ez20Var;
        Object fz20Var;
        Object obj2;
        Locale locale;
        Instant instant;
        Duration durationBetween;
        long minutes;
        long hours;
        ZonedDateTime zonedDateTimeAtZone;
        String str2;
        uoy uoyVarE;
        List list;
        Object next;
        boolean z2;
        rrx rrxVar;
        int i2;
        cpy bpyVar;
        vei veiVarB;
        String str3;
        x8g x8gVar;
        hp5 hp5Var;
        Integer numA;
        Double d;
        Float fValueOf;
        Float fValueOf2;
        Float fValueOf3;
        Float fValueOf4;
        gp5 gp5Var;
        sfo sfoVar = (sfo) this.m;
        hfo hfoVar2 = sfoVar.c;
        add addVar = (add) this.j;
        Object[] objArr = (Object[]) this.k;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z3 = this.i;
        if (!z3) {
            hzg.W(obj);
            Object obj3 = objArr[0];
            Object obj4 = objArr[1];
            Object obj5 = objArr[2];
            Object obj6 = objArr[3];
            Object obj7 = objArr[4];
            Object obj8 = objArr[5];
            rvp rvpVar = (rvp) objArr[6];
            bot botVar = (bot) obj8;
            Map map = (Map) obj7;
            Integer num = (Integer) obj6;
            int iIntValue = ((Number) obj5).intValue();
            cno cnoVar = (cno) obj4;
            bko bkoVar = (bko) obj3;
            iz20 iz20Var = ((ipo) this.l).k;
            tfg tfgVarH2 = cnoVar != null ? cnoVar.b : isg.H(new hp5[0]);
            u7s u7sVar = cnoVar != null ? cnoVar.a : null;
            long j = bkoVar.a;
            ZoneId zoneId2 = bkoVar.b;
            hfo hfoVar3 = hfo.SnowDepth;
            rvp rvpVar2 = hfoVar2 == hfoVar3 ? rvpVar : null;
            iz20Var.getClass();
            zoneId2.getClass();
            map.getClass();
            ArrayList arrayList2 = sfoVar.a;
            if (hfoVar2 == hfoVar3) {
                hour = 0;
            } else {
                ZonedDateTime zonedDateTimeOfInstant = ZonedDateTime.ofInstant(Instant.ofEpochMilli(wu9.f(j)), zoneId2);
                zonedDateTimeOfInstant.getClass();
                hour = zonedDateTimeOfInstant.getHour();
            }
            jp5 jp5Var = iz20Var.b;
            jp5Var.getClass();
            n030 n030Var = jp5Var.b;
            ArrayList arrayList3 = new ArrayList();
            int i3 = 0;
            for (Object obj9 : arrayList2) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    iz4.p();
                    throw null;
                }
                ifo ifoVar = (ifo) obj9;
                vo6 vo6Var2 = vo6Var;
                rfo rfoVar = (rfo) CollectionsKt.W(hour, ifoVar.g);
                if (rfoVar == null) {
                    tfj.h(jp5Var.c.a(), "ConditionsGraphViewStateMapper", d6e.l("timeStep ", hour, i3, " not found in point index "), null, null, null, 28);
                    gp5Var = null;
                } else {
                    gp5Var = new gp5(ifoVar.b, rfoVar.d.getValue(), uq50.c(rfoVar.c), i3, ifoVar.a);
                }
                if (gp5Var != null) {
                    arrayList3.add(gp5Var);
                }
                i3 = i4;
                vo6Var = vo6Var2;
                botVar = botVar;
                zoneId2 = zoneId2;
            }
            vo6 vo6Var3 = vo6Var;
            bot botVar2 = botVar;
            ZoneId zoneId3 = zoneId2;
            tfg tfgVarC0 = isg.c0(arrayList3);
            List list2 = tfgVarC0.b;
            boolean z4 = n030Var.k() == vok.Metric;
            hfoVar2.getClass();
            int i5 = qb30.a[hfoVar2.ordinal()];
            if (i5 == 1) {
                tfgVar = tfgVarC0;
                rb30Var = new rb30(z4);
            } else if (i5 == 2) {
                tfgVar = tfgVarC0;
                Iterator it = list2.iterator();
                if (it.hasNext()) {
                    float fMin = ((gp5) it.next()).b;
                    while (it.hasNext()) {
                        fMin = Math.min(fMin, ((gp5) it.next()).b);
                    }
                    fValueOf = Float.valueOf(fMin);
                } else {
                    fValueOf = null;
                }
                Integer numValueOf = fValueOf != null ? Integer.valueOf((int) fValueOf.floatValue()) : null;
                Iterator it2 = list2.iterator();
                if (it2.hasNext()) {
                    float fMax = ((gp5) it2.next()).b;
                    while (it2.hasNext()) {
                        fMax = Math.max(fMax, ((gp5) it2.next()).b);
                    }
                    fValueOf2 = Float.valueOf(fMax);
                } else {
                    fValueOf2 = null;
                }
                rb30Var = new tb30(z4, numValueOf, fValueOf2 != null ? Integer.valueOf((int) fValueOf2.floatValue()) : null);
            } else {
                if (i5 != 3) {
                    k530.a();
                    return null;
                }
                Iterator it3 = list2.iterator();
                if (it3.hasNext()) {
                    float fMin2 = ((gp5) it3.next()).b;
                    while (it3.hasNext()) {
                        fMin2 = Math.min(fMin2, ((gp5) it3.next()).b);
                    }
                    fValueOf3 = Float.valueOf(fMin2);
                } else {
                    fValueOf3 = null;
                }
                Integer numValueOf2 = fValueOf3 != null ? Integer.valueOf((int) fValueOf3.floatValue()) : null;
                Iterator it4 = list2.iterator();
                if (it4.hasNext()) {
                    float fMax2 = ((gp5) it4.next()).b;
                    while (it4.hasNext()) {
                        fMax2 = Math.max(fMax2, ((gp5) it4.next()).b);
                        tfgVarC0 = tfgVarC0;
                    }
                    tfgVar = tfgVarC0;
                    fValueOf4 = Float.valueOf(fMax2);
                } else {
                    tfgVar = tfgVarC0;
                    fValueOf4 = null;
                }
                rb30Var = new sb30(z4, numValueOf2, fValueOf4 != null ? Integer.valueOf((int) fValueOf4.floatValue()) : null);
            }
            ifo ifoVar2 = (ifo) CollectionsKt.f0(arrayList2);
            if (ifoVar2 != null) {
                double d2 = ifoVar2.b;
                IntRange intRangeL = ixr.l(0, 5);
                ArrayList arrayList4 = new ArrayList(jz4.q(10, intRangeL));
                Iterator it5 = intRangeL.iterator();
                while (((oug) it5).d) {
                    Iterator it6 = it5;
                    mcj mcjVar2 = rb30Var;
                    n3l n3lVar = new n3l((((double) ((hug) it5).nextInt()) * d2) / 4.0d);
                    jp5 jp5Var2 = jp5Var;
                    Serializable serializableH = chj.H(n030Var.k() == vok.Metric ? new xih(n3lVar.e()) : new w3l(n3lVar.b()), jp5Var.a.b, 1);
                    ect ectVar = gct.c;
                    if (serializableH instanceof fct) {
                        serializableH = "";
                    }
                    arrayList4.add(new apy((CharSequence) serializableH));
                    it5 = it6;
                    rb30Var = mcjVar2;
                    jp5Var = jp5Var2;
                }
                mcjVar = rb30Var;
                tfgVarH = isg.c0(arrayList4);
            } else {
                mcjVar = rb30Var;
                tfgVarH = isg.H(new cpy[0]);
            }
            tfg tfgVar2 = tfgVar;
            ip5 ip5Var = new ip5(tfgVar2, tfgVarH2, tfgVarH, isg.H(new wb30(mcjVar.Q()), new vb30(), new wb30(mcjVar.R())), mcjVar.O(), num, (u7sVar == null || (d = u7sVar.c) == null) ? null : Float.valueOf((float) d.doubleValue()));
            n3l n3lVar2 = u7sVar != null ? u7sVar.m : null;
            Integer numValueOf3 = num == null ? (n3lVar2 == null || (numA = gsv.A(tfgVar2, n3lVar2)) == null) ? null : Integer.valueOf(((gp5) list2.get(numA.intValue())).d) : num;
            ifo ifoVar3 = (ifo) CollectionsKt.W(numValueOf3 != null ? numValueOf3.intValue() : 0, arrayList2);
            if (ifoVar3 == null) {
                fz20Var = bz20.a;
            } else {
                ArrayList arrayList5 = ifoVar3.c;
                final ArrayList arrayList6 = ifoVar3.g;
                ArrayList arrayList7 = ifoVar3.d;
                double d3 = ifoVar3.b;
                rfo rfoVar2 = (rfo) CollectionsKt.W(hour, arrayList6);
                if (rfoVar2 == null) {
                    fz20Var = bz20.a;
                } else {
                    jy20 jy20Var = rfoVar2.e;
                    final int i6 = hour;
                    vws vwsVarA = iz20Var.g.a(sfoVar.b, map, iIntValue);
                    int i7 = hz20.a[hfoVar2.ordinal()];
                    if (i7 == 1) {
                        g47Var = g47.Precipitation;
                    } else if (i7 == 2) {
                        g47Var = g47.Temperature;
                    } else {
                        if (i7 != 3) {
                            k530.a();
                            return null;
                        }
                        g47Var = g47.SnowDepth;
                    }
                    g47 g47Var2 = g47Var;
                    rp5 rp5Var = iz20Var.a;
                    rp5Var.getClass();
                    n030 n030Var2 = rp5Var.b;
                    int i8 = qp5.a[hfoVar2.ordinal()];
                    if (i8 == 1) {
                        String str4 = rfoVar2.f;
                        if (str4 == null) {
                            str4 = "";
                        }
                        pair = new Pair(new apy(str4), jy20Var != null ? ly20.a(jy20Var.a) : null);
                    } else if (i8 == 2) {
                        pair = new Pair(new bpy(R.string.trail_advanced_conditions_overlay_snow_depth), null);
                    } else {
                        if (i8 != 3) {
                            k530.a();
                            return null;
                        }
                        pair = new Pair(new bpy(R.string.trail_advanced_conditions_overlay_chance_of_precipitation), jy20Var != null ? ly20.a(jy20Var.a) : null);
                    }
                    cpy cpyVar = (cpy) pair.b;
                    x8g x8gVar2 = (x8g) pair.c;
                    pfo pfoVar = rfoVar2.d;
                    if (pfoVar instanceof mfo) {
                        np5Var = new mp5(new pf1(String.valueOf(((mfo) pfoVar).a)));
                    } else if (pfoVar instanceof nfo) {
                        nfo nfoVar = (nfo) pfoVar;
                        boolean z5 = n030Var2.k() == vok.Metric;
                        lb10 lb10Var = nfoVar.a;
                        np5Var = z5 ? new mp5(new if1(rp5Var.a((float) lb10Var.d()))) : new np5(dpy.e(R.string.inches_indicator, new apy(rp5Var.a((float) lb10Var.a()))));
                    } else {
                        if (!(pfoVar instanceof ofo)) {
                            k530.a();
                            return null;
                        }
                        np5Var = new np5(rp5Var.c.a(((ofo) pfoVar).a));
                    }
                    op5 op5Var = np5Var;
                    Context context = rp5Var.a.b;
                    Integer numA2 = gsv.A(tfgVarH2, new n3l(d3));
                    n3l n3lVar3 = (numA2 == null || (hp5Var = (hp5) CollectionsKt.W(numA2.intValue(), tfgVarH2)) == null) ? null : new n3l(hp5Var.b);
                    if (n3lVar3 == null) {
                        cpyVarE = null;
                    } else {
                        boolean z6 = n030Var2.k() == vok.Metric;
                        double d4 = n3lVar3.a;
                        lb10 lqcVar = n3lVar3;
                        if (!z6) {
                            lqcVar = new lqc(n3l.h(d4));
                        }
                        Serializable serializableH2 = chj.H(lqcVar, context, 1);
                        ect ectVar2 = gct.c;
                        if (serializableH2 instanceof fct) {
                            serializableH2 = null;
                        }
                        String str5 = (String) serializableH2;
                        if (str5 != null) {
                            cpyVarE = new apy(str5);
                        } else {
                            cpyVarE = null;
                        }
                    }
                    Serializable serializableH3 = chj.H(n030Var2.k() == vok.Metric ? new xih(n3l.i(d3)) : new w3l(n3l.j(d3)), context, 1);
                    ect ectVar3 = gct.c;
                    if (serializableH3 instanceof fct) {
                        serializableH3 = null;
                    }
                    String str6 = (String) serializableH3;
                    apy apyVar3 = str6 != null ? new apy(str6) : null;
                    if (cpyVarE == null || apyVar3 == null) {
                        if (cpyVarE == null && apyVar3 != null) {
                            apyVar = apyVar3;
                            charSequence = "";
                        } else if (cpyVarE == null || apyVar3 != null) {
                            charSequence = "";
                            apyVar = new apy(charSequence);
                        }
                        pp5 pp5Var = new pp5(x8gVar2, op5Var, cpyVar, apyVar, rvpVar2);
                        fq5Var = iz20Var.c;
                        ArrayList<qfo> arrayList8 = rfoVar2.i;
                        fq5Var.getClass();
                        arrayList = new ArrayList(jz4.q(10, arrayList8));
                        for (qfo qfoVar : arrayList8) {
                            apy apyVarF = dpy.f(qfoVar.a);
                            apy apyVarF2 = dpy.f(qfoVar.d);
                            str3 = qfoVar.c;
                            switch (str3) {
                                case "thermometer":
                                    mx8 mx8Var = mx8.a;
                                    x8gVar = hx8.i;
                                    break;
                                case "thermometer-degree":
                                    mx8 mx8Var2 = mx8.a;
                                    x8gVar = hx8.h;
                                    break;
                                case "uv":
                                    mx8 mx8Var3 = mx8.a;
                                    x8gVar = hx8.s;
                                    break;
                                case "wind":
                                    mx8 mx8Var4 = mx8.a;
                                    x8gVar = lx8.m;
                                    break;
                                case "ruler":
                                    mx8 mx8Var5 = mx8.a;
                                    x8gVar = gx8.v;
                                    break;
                                case "waves":
                                    mx8 mx8Var6 = mx8.a;
                                    x8gVar = hx8.w;
                                    break;
                                case "weather-12":
                                    mx8 mx8Var7 = mx8.a;
                                    x8gVar = ix8.h;
                                    break;
                                case "weather-16":
                                    mx8 mx8Var8 = mx8.a;
                                    x8gVar = ix8.l;
                                    break;
                                case "weather-18":
                                    mx8 mx8Var9 = mx8.a;
                                    x8gVar = ix8.n;
                                    break;
                                case "weather-23":
                                    mx8 mx8Var10 = mx8.a;
                                    x8gVar = ix8.t;
                                    break;
                                case "weather-24":
                                    mx8 mx8Var11 = mx8.a;
                                    x8gVar = ix8.u;
                                    break;
                                case "weather-26":
                                    mx8 mx8Var12 = mx8.a;
                                    x8gVar = ix8.w;
                                    break;
                                case "weather-42":
                                    mx8 mx8Var13 = mx8.a;
                                    x8gVar = kx8.k;
                                    break;
                                case "droplet":
                                    mx8 mx8Var14 = mx8.a;
                                    x8gVar = bx8.H;
                                    break;
                                case "showing":
                                    mx8 mx8Var15 = mx8.a;
                                    x8gVar = gx8.B;
                                    break;
                                default:
                                    tfj.h(fq5Var.a.a(), "ConditionsParametersViewStateMapper", "Could not find drawable resource ".concat(str3), null, null, null, 28);
                                    mx8 mx8Var16 = mx8.a;
                                    x8gVar = kx8.m;
                                    break;
                            }
                            arrayList.add(new dq5(apyVarF, apyVarF2, x8gVar));
                        }
                        eq5 eq5Var = new eq5(isg.c0(arrayList));
                        z48Var = iz20Var.d;
                        z = sfoVar.d;
                        ub10Var = sfoVar.f;
                        z48Var.getClass();
                        i = y48.a[hfoVar2.ordinal()];
                        b = 7;
                        if (i != 1) {
                            tfgVarG = isg.G(z48Var.a(arrayList5, new vj2(z, b), new Function1() { // from class: w48
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj10) {
                                    ub10 ub10Var2;
                                    int i9;
                                    int iIntValue2 = ((Integer) obj10).intValue();
                                    boolean z7 = z;
                                    if (z7 && iIntValue2 == 0 && (i9 = i6) >= 0) {
                                        ArrayList arrayList9 = arrayList6;
                                        if (i9 < arrayList9.size()) {
                                            ub10 ub10Var3 = ((rfo) arrayList9.get(i9)).g;
                                            if (ub10Var3 != null) {
                                                return Float.valueOf((float) ub10Var3.a(z48Var.b.k()).getValue());
                                            }
                                            return null;
                                        }
                                    }
                                    if (!z7 || (ub10Var2 = ub10Var) == null) {
                                        return null;
                                    }
                                    return Float.valueOf((float) ub10Var2.getValue());
                                }
                            }));
                        } else if (i != 2) {
                            tfgVarG = isg.G(z48.b(arrayList7, new vj2(z, (byte) 5)));
                        } else {
                            if (i == 3) {
                                k530.a();
                                return null;
                            }
                            veiVarB = a.b();
                            veiVarB.add(z48.b(arrayList7, new vj2(z, (byte) 6)));
                            if (!arrayList5.isEmpty()) {
                                final ub10 ub10Var2 = null;
                                veiVarB.add(z48Var.a(arrayList5, new vj2(z, b), new Function1() { // from class: w48
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj10) {
                                        ub10 ub10Var3;
                                        int i9;
                                        int iIntValue2 = ((Integer) obj10).intValue();
                                        boolean z7 = z;
                                        if (z7 && iIntValue2 == 0 && (i9 = i6) >= 0) {
                                            ArrayList arrayList9 = arrayList6;
                                            if (i9 < arrayList9.size()) {
                                                ub10 ub10Var4 = ((rfo) arrayList9.get(i9)).g;
                                                if (ub10Var4 != null) {
                                                    return Float.valueOf((float) ub10Var4.a(z48Var.b.k()).getValue());
                                                }
                                                return null;
                                            }
                                        }
                                        if (!z7 || (ub10Var3 = ub10Var2) == null) {
                                            return null;
                                        }
                                        return Float.valueOf((float) ub10Var3.getValue());
                                    }
                                }));
                            }
                            tfgVarG = isg.c0(a.a(veiVarB));
                        }
                        tfg tfgVar3 = tfgVarG;
                        iz20Var.e.getClass();
                        gfoVar = rfoVar2.h;
                        if (gfoVar != null) {
                            i2 = gfoVar.a;
                            if (i2 != 0) {
                                bpyVar = new bpy(R.string.trail_conditions_aqi_good);
                            } else if (i2 != 1) {
                                bpyVar = new bpy(R.string.trail_conditions_aqi_fair);
                            } else if (i2 != 2) {
                                bpyVar = new bpy(R.string.trail_conditions_aqi_moderate);
                            } else if (i2 != 3) {
                                bpyVar = new bpy(R.string.trail_conditions_aqi_poor);
                            } else if (i2 != 4) {
                                bpyVar = new bpy(R.string.trail_conditions_aqi_very_poor);
                            } else if (i2 != 5) {
                                bpyVar = new apy(charSequence);
                            } else {
                                bpyVar = new bpy(R.string.trail_conditions_aqi_extremely_poor);
                            }
                            o48Var = new o48(ixr.c(i2, 0.0f, 5.0f), bpyVar);
                        } else {
                            o48Var = null;
                        }
                        hfoVar = hfo.SnowDepth;
                        if (hfoVar2 != hfoVar) {
                            o48Var2 = o48Var;
                        } else {
                            o48Var2 = null;
                        }
                        rz20Var = ifoVar3.e;
                        if (rz20Var != null) {
                            ZonedDateTime zonedDateTime = rz20Var.b;
                            urx urxVar = iz20Var.f;
                            if (hfoVar2 != hfoVar) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            urxVar.getClass();
                            long epochSecond = zonedDateTime.toEpochSecond();
                            ZonedDateTime zonedDateTime2 = rz20Var.a;
                            long epochSecond2 = zonedDateTime2.toEpochSecond();
                            float fC = ixr.c(((wu9.f(j) / 1000) - epochSecond2) / (epochSecond - epochSecond2), 0.0f, 1.0f);
                            nlo nloVar = urxVar.a;
                            zoneId = zoneId3;
                            ?? WithZoneSameInstant = zonedDateTime2.withZoneSameInstant(zoneId);
                            WithZoneSameInstant.getClass();
                            apy apyVarA = nloVar.a(WithZoneSameInstant);
                            ?? WithZoneSameInstant2 = zonedDateTime.withZoneSameInstant(zoneId);
                            WithZoneSameInstant2.getClass();
                            apy apyVarA2 = nloVar.a(WithZoneSameInstant2);
                            apy apyVarF3 = dpy.f(rz20Var.d);
                            switch (trx.a[rz20Var.c.ordinal()]) {
                                case 1:
                                    rrxVar = rrx.NewMoon;
                                    break;
                                case 2:
                                    rrxVar = rrx.WaxingCrescent;
                                    break;
                                case 3:
                                    rrxVar = rrx.FirstQuarter;
                                    break;
                                case 4:
                                    rrxVar = rrx.WaxingGibbous;
                                    break;
                                case 5:
                                    rrxVar = rrx.FullMoon;
                                    break;
                                case 6:
                                    rrxVar = rrx.WaningGibbous;
                                    break;
                                case 7:
                                    rrxVar = rrx.ThirdQuarter;
                                    break;
                                case 8:
                                    rrxVar = rrx.WaningCrescent;
                                    break;
                                default:
                                    k530.a();
                                    return null;
                            }
                            srxVar = new srx(fC, apyVarA, apyVarA2, apyVarF3, rrxVar, dpy.f(rz20Var.e), z2);
                        } else {
                            zoneId = zoneId3;
                            srxVar = null;
                        }
                        if (vwsVarA != 0 || (list = vwsVarA.a) == null) {
                            uwsVar = null;
                        } else {
                            Iterator it7 = list.iterator();
                            while (true) {
                                if (it7.hasNext()) {
                                    next = it7.next();
                                    bot botVar3 = botVar2;
                                    if (!bot.a(((uws) next).a, botVar3)) {
                                        botVar2 = botVar3;
                                    }
                                } else {
                                    next = null;
                                }
                            }
                            uwsVar = (uws) next;
                        }
                        str = sfoVar.g;
                        if (str != null) {
                            apyVar2 = new apy(str);
                        } else {
                            apyVar2 = null;
                        }
                        lfoVar = sfoVar.e;
                        if (lfoVar != null) {
                            pqh pqhVar = iz20Var.h;
                            String str7 = lfoVar.b;
                            locale = Locale.getDefault();
                            locale.getClass();
                            pqhVar.getClass();
                            str7.getClass();
                            instant = Instant.parse(str7);
                            instant.getClass();
                            ((duy) pqhVar.a).getClass();
                            durationBetween = Duration.between(instant, Instant.ofEpochMilli(System.currentTimeMillis()));
                            if (durationBetween.isNegative()) {
                                durationBetween = Duration.ZERO;
                            }
                            minutes = durationBetween.toMinutes();
                            hours = durationBetween.toHours();
                            if (minutes < 60) {
                                uoyVarE = dpy.e(R.string.snow_depth_updated_at_minutes_ago, dpy.f(String.valueOf((int) minutes)));
                            } else if (hours < 24) {
                                uoyVarE = dpy.e(R.string.snow_depth_updated_at_hours_ago, dpy.f(String.valueOf((int) hours)));
                            } else {
                                zonedDateTimeAtZone = instant.atZone(zoneId);
                                if (zonedDateTimeAtZone.getDayOfMonth() < 10) {
                                    str2 = "MMM d";
                                } else {
                                    str2 = "MMM dd";
                                }
                                String str8 = DateTimeFormatter.ofPattern(str2, locale).withZone(zoneId).format(zonedDateTimeAtZone);
                                str8.getClass();
                                uoyVarE = dpy.e(R.string.snow_depth_updated_at_updated_label, new apy(str8));
                            }
                            ez20Var = new ez20(dpy.f(lfoVar.a), uoyVarE);
                        } else {
                            ez20Var = null;
                        }
                        fz20Var = new fz20(g47Var2, pp5Var, ip5Var, eq5Var, tfgVar3, o48Var2, srxVar, vwsVarA, uwsVar, apyVar2, ez20Var);
                        obj2 = null;
                    } else {
                        cpyVarE = dpy.e(R.string.text_separator_2_parameters, apyVar3, cpyVarE);
                    }
                    apyVar = cpyVarE;
                    charSequence = "";
                    pp5 pp5Var2 = new pp5(x8gVar2, op5Var, cpyVar, apyVar, rvpVar2);
                    fq5Var = iz20Var.c;
                    ArrayList<qfo> arrayList9 = rfoVar2.i;
                    fq5Var.getClass();
                    arrayList = new ArrayList(jz4.q(10, arrayList9));
                    while (r5.hasNext()) {
                        apy apyVarF4 = dpy.f(qfoVar.a);
                        apy apyVarF5 = dpy.f(qfoVar.d);
                        str3 = qfoVar.c;
                        switch (str3) {
                            case -1067610650:
                                if (!str3.equals("thermometer")) {
                                    tfj.h(fq5Var.a.a(), "ConditionsParametersViewStateMapper", "Could not find drawable resource ".concat(str3), null, null, null, 28);
                                    mx8 mx8Var17 = mx8.a;
                                    x8gVar = kx8.m;
                                } else {
                                    mx8 mx8Var18 = mx8.a;
                                    x8gVar = hx8.i;
                                }
                                break;
                            case -471532397:
                                if (!str3.equals("thermometer-degree")) {
                                    tfj.h(fq5Var.a.a(), "ConditionsParametersViewStateMapper", "Could not find drawable resource ".concat(str3), null, null, null, 28);
                                    mx8 mx8Var19 = mx8.a;
                                    x8gVar = kx8.m;
                                } else {
                                    mx8 mx8Var20 = mx8.a;
                                    x8gVar = hx8.h;
                                }
                                break;
                            case 3745:
                                if (!str3.equals("uv")) {
                                    tfj.h(fq5Var.a.a(), "ConditionsParametersViewStateMapper", "Could not find drawable resource ".concat(str3), null, null, null, 28);
                                    mx8 mx8Var110 = mx8.a;
                                    x8gVar = kx8.m;
                                } else {
                                    mx8 mx8Var21 = mx8.a;
                                    x8gVar = hx8.s;
                                }
                                break;
                            case 3649544:
                                if (!str3.equals("wind")) {
                                    tfj.h(fq5Var.a.a(), "ConditionsParametersViewStateMapper", "Could not find drawable resource ".concat(str3), null, null, null, 28);
                                    mx8 mx8Var111 = mx8.a;
                                    x8gVar = kx8.m;
                                } else {
                                    mx8 mx8Var22 = mx8.a;
                                    x8gVar = lx8.m;
                                }
                                break;
                            case 108873974:
                                if (!str3.equals("ruler")) {
                                    tfj.h(fq5Var.a.a(), "ConditionsParametersViewStateMapper", "Could not find drawable resource ".concat(str3), null, null, null, 28);
                                    mx8 mx8Var112 = mx8.a;
                                    x8gVar = kx8.m;
                                } else {
                                    mx8 mx8Var23 = mx8.a;
                                    x8gVar = gx8.v;
                                }
                                break;
                            case 112905370:
                                if (!str3.equals("waves")) {
                                    tfj.h(fq5Var.a.a(), "ConditionsParametersViewStateMapper", "Could not find drawable resource ".concat(str3), null, null, null, 28);
                                    mx8 mx8Var113 = mx8.a;
                                    x8gVar = kx8.m;
                                } else {
                                    mx8 mx8Var24 = mx8.a;
                                    x8gVar = hx8.w;
                                }
                                break;
                            case 419693210:
                                if (!str3.equals("weather-12")) {
                                    tfj.h(fq5Var.a.a(), "ConditionsParametersViewStateMapper", "Could not find drawable resource ".concat(str3), null, null, null, 28);
                                    mx8 mx8Var114 = mx8.a;
                                    x8gVar = kx8.m;
                                } else {
                                    mx8 mx8Var25 = mx8.a;
                                    x8gVar = ix8.h;
                                }
                                break;
                            case 419693214:
                                if (!str3.equals("weather-16")) {
                                    tfj.h(fq5Var.a.a(), "ConditionsParametersViewStateMapper", "Could not find drawable resource ".concat(str3), null, null, null, 28);
                                    mx8 mx8Var115 = mx8.a;
                                    x8gVar = kx8.m;
                                } else {
                                    mx8 mx8Var26 = mx8.a;
                                    x8gVar = ix8.l;
                                }
                                break;
                            case 419693216:
                                if (!str3.equals("weather-18")) {
                                    tfj.h(fq5Var.a.a(), "ConditionsParametersViewStateMapper", "Could not find drawable resource ".concat(str3), null, null, null, 28);
                                    mx8 mx8Var116 = mx8.a;
                                    x8gVar = kx8.m;
                                } else {
                                    mx8 mx8Var27 = mx8.a;
                                    x8gVar = ix8.n;
                                }
                                break;
                            case 419693242:
                                if (!str3.equals("weather-23")) {
                                    tfj.h(fq5Var.a.a(), "ConditionsParametersViewStateMapper", "Could not find drawable resource ".concat(str3), null, null, null, 28);
                                    mx8 mx8Var117 = mx8.a;
                                    x8gVar = kx8.m;
                                } else {
                                    mx8 mx8Var118 = mx8.a;
                                    x8gVar = ix8.t;
                                }
                                break;
                            case 419693243:
                                if (!str3.equals("weather-24")) {
                                    tfj.h(fq5Var.a.a(), "ConditionsParametersViewStateMapper", "Could not find drawable resource ".concat(str3), null, null, null, 28);
                                    mx8 mx8Var119 = mx8.a;
                                    x8gVar = kx8.m;
                                } else {
                                    mx8 mx8Var120 = mx8.a;
                                    x8gVar = ix8.u;
                                }
                                break;
                            case 419693245:
                                if (!str3.equals("weather-26")) {
                                    tfj.h(fq5Var.a.a(), "ConditionsParametersViewStateMapper", "Could not find drawable resource ".concat(str3), null, null, null, 28);
                                    mx8 mx8Var1110 = mx8.a;
                                    x8gVar = kx8.m;
                                } else {
                                    mx8 mx8Var121 = mx8.a;
                                    x8gVar = ix8.w;
                                }
                                break;
                            case 419693303:
                                if (!str3.equals("weather-42")) {
                                    tfj.h(fq5Var.a.a(), "ConditionsParametersViewStateMapper", "Could not find drawable resource ".concat(str3), null, null, null, 28);
                                    mx8 mx8Var1111 = mx8.a;
                                    x8gVar = kx8.m;
                                } else {
                                    mx8 mx8Var122 = mx8.a;
                                    x8gVar = kx8.k;
                                }
                                break;
                            case 1925732556:
                                if (!str3.equals("droplet")) {
                                    tfj.h(fq5Var.a.a(), "ConditionsParametersViewStateMapper", "Could not find drawable resource ".concat(str3), null, null, null, 28);
                                    mx8 mx8Var1112 = mx8.a;
                                    x8gVar = kx8.m;
                                } else {
                                    mx8 mx8Var123 = mx8.a;
                                    x8gVar = bx8.H;
                                }
                                break;
                            case 2067300293:
                                if (!str3.equals("showing")) {
                                    tfj.h(fq5Var.a.a(), "ConditionsParametersViewStateMapper", "Could not find drawable resource ".concat(str3), null, null, null, 28);
                                    mx8 mx8Var1113 = mx8.a;
                                    x8gVar = kx8.m;
                                } else {
                                    mx8 mx8Var124 = mx8.a;
                                    x8gVar = gx8.B;
                                }
                                break;
                            default:
                                tfj.h(fq5Var.a.a(), "ConditionsParametersViewStateMapper", "Could not find drawable resource ".concat(str3), null, null, null, 28);
                                mx8 mx8Var1114 = mx8.a;
                                x8gVar = kx8.m;
                                break;
                        }
                        arrayList.add(new dq5(apyVarF4, apyVarF5, x8gVar));
                    }
                    eq5 eq5Var2 = new eq5(isg.c0(arrayList));
                    z48Var = iz20Var.d;
                    z = sfoVar.d;
                    ub10Var = sfoVar.f;
                    z48Var.getClass();
                    i = y48.a[hfoVar2.ordinal()];
                    b = 7;
                    if (i != 1) {
                        tfgVarG = isg.G(z48Var.a(arrayList5, new vj2(z, b), new Function1() { // from class: w48
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj10) {
                                ub10 ub10Var3;
                                int i9;
                                int iIntValue2 = ((Integer) obj10).intValue();
                                boolean z7 = z;
                                if (z7 && iIntValue2 == 0 && (i9 = i6) >= 0) {
                                    ArrayList arrayList10 = arrayList6;
                                    if (i9 < arrayList10.size()) {
                                        ub10 ub10Var4 = ((rfo) arrayList10.get(i9)).g;
                                        if (ub10Var4 != null) {
                                            return Float.valueOf((float) ub10Var4.a(z48Var.b.k()).getValue());
                                        }
                                        return null;
                                    }
                                }
                                if (!z7 || (ub10Var3 = ub10Var) == null) {
                                    return null;
                                }
                                return Float.valueOf((float) ub10Var3.getValue());
                            }
                        }));
                    } else if (i != 2) {
                        tfgVarG = isg.G(z48.b(arrayList7, new vj2(z, (byte) 5)));
                    } else {
                        if (i == 3) {
                            k530.a();
                            return null;
                        }
                        veiVarB = a.b();
                        veiVarB.add(z48.b(arrayList7, new vj2(z, (byte) 6)));
                        if (!arrayList5.isEmpty()) {
                            final ub10 ub10Var3 = null;
                            veiVarB.add(z48Var.a(arrayList5, new vj2(z, b), new Function1() { // from class: w48
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj10) {
                                    ub10 ub10Var4;
                                    int i9;
                                    int iIntValue2 = ((Integer) obj10).intValue();
                                    boolean z7 = z;
                                    if (z7 && iIntValue2 == 0 && (i9 = i6) >= 0) {
                                        ArrayList arrayList10 = arrayList6;
                                        if (i9 < arrayList10.size()) {
                                            ub10 ub10Var5 = ((rfo) arrayList10.get(i9)).g;
                                            if (ub10Var5 != null) {
                                                return Float.valueOf((float) ub10Var5.a(z48Var.b.k()).getValue());
                                            }
                                            return null;
                                        }
                                    }
                                    if (!z7 || (ub10Var4 = ub10Var3) == null) {
                                        return null;
                                    }
                                    return Float.valueOf((float) ub10Var4.getValue());
                                }
                            }));
                        }
                        tfgVarG = isg.c0(a.a(veiVarB));
                    }
                    tfg tfgVar4 = tfgVarG;
                    iz20Var.e.getClass();
                    gfoVar = rfoVar2.h;
                    if (gfoVar != null) {
                        i2 = gfoVar.a;
                        if (i2 != 0) {
                            bpyVar = new bpy(R.string.trail_conditions_aqi_good);
                        } else if (i2 != 1) {
                            bpyVar = new bpy(R.string.trail_conditions_aqi_fair);
                        } else if (i2 != 2) {
                            bpyVar = new bpy(R.string.trail_conditions_aqi_moderate);
                        } else if (i2 != 3) {
                            bpyVar = new bpy(R.string.trail_conditions_aqi_poor);
                        } else if (i2 != 4) {
                            bpyVar = new bpy(R.string.trail_conditions_aqi_very_poor);
                        } else if (i2 != 5) {
                            bpyVar = new apy(charSequence);
                        } else {
                            bpyVar = new bpy(R.string.trail_conditions_aqi_extremely_poor);
                        }
                        o48Var = new o48(ixr.c(i2, 0.0f, 5.0f), bpyVar);
                    } else {
                        o48Var = null;
                    }
                    hfoVar = hfo.SnowDepth;
                    if (hfoVar2 != hfoVar) {
                        o48Var2 = o48Var;
                    } else {
                        o48Var2 = null;
                    }
                    rz20Var = ifoVar3.e;
                    if (rz20Var != null) {
                        ZonedDateTime zonedDateTime3 = rz20Var.b;
                        urx urxVar2 = iz20Var.f;
                        if (hfoVar2 != hfoVar) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        urxVar2.getClass();
                        long epochSecond3 = zonedDateTime3.toEpochSecond();
                        ZonedDateTime zonedDateTime4 = rz20Var.a;
                        long epochSecond4 = zonedDateTime4.toEpochSecond();
                        float fC2 = ixr.c(((wu9.f(j) / 1000) - epochSecond4) / (epochSecond3 - epochSecond4), 0.0f, 1.0f);
                        nlo nloVar2 = urxVar2.a;
                        zoneId = zoneId3;
                        ?? WithZoneSameInstant3 = zonedDateTime4.withZoneSameInstant(zoneId);
                        WithZoneSameInstant3.getClass();
                        apy apyVarA3 = nloVar2.a(WithZoneSameInstant3);
                        ?? WithZoneSameInstant4 = zonedDateTime3.withZoneSameInstant(zoneId);
                        WithZoneSameInstant4.getClass();
                        apy apyVarA4 = nloVar2.a(WithZoneSameInstant4);
                        apy apyVarF6 = dpy.f(rz20Var.d);
                        switch (trx.a[rz20Var.c.ordinal()]) {
                            case 1:
                                rrxVar = rrx.NewMoon;
                                break;
                            case 2:
                                rrxVar = rrx.WaxingCrescent;
                                break;
                            case 3:
                                rrxVar = rrx.FirstQuarter;
                                break;
                            case 4:
                                rrxVar = rrx.WaxingGibbous;
                                break;
                            case 5:
                                rrxVar = rrx.FullMoon;
                                break;
                            case 6:
                                rrxVar = rrx.WaningGibbous;
                                break;
                            case 7:
                                rrxVar = rrx.ThirdQuarter;
                                break;
                            case 8:
                                rrxVar = rrx.WaningCrescent;
                                break;
                            default:
                                k530.a();
                                return null;
                        }
                        srxVar = new srx(fC2, apyVarA3, apyVarA4, apyVarF6, rrxVar, dpy.f(rz20Var.e), z2);
                    } else {
                        zoneId = zoneId3;
                        srxVar = null;
                    }
                    if (vwsVarA != 0) {
                        uwsVar = null;
                    } else {
                        uwsVar = null;
                    }
                    str = sfoVar.g;
                    if (str != null) {
                        apyVar2 = new apy(str);
                    } else {
                        apyVar2 = null;
                    }
                    lfoVar = sfoVar.e;
                    if (lfoVar != null) {
                        pqh pqhVar2 = iz20Var.h;
                        String str9 = lfoVar.b;
                        locale = Locale.getDefault();
                        locale.getClass();
                        pqhVar2.getClass();
                        str9.getClass();
                        instant = Instant.parse(str9);
                        instant.getClass();
                        ((duy) pqhVar2.a).getClass();
                        durationBetween = Duration.between(instant, Instant.ofEpochMilli(System.currentTimeMillis()));
                        if (durationBetween.isNegative()) {
                            durationBetween = Duration.ZERO;
                        }
                        minutes = durationBetween.toMinutes();
                        hours = durationBetween.toHours();
                        if (minutes < 60) {
                            uoyVarE = dpy.e(R.string.snow_depth_updated_at_minutes_ago, dpy.f(String.valueOf((int) minutes)));
                        } else if (hours < 24) {
                            uoyVarE = dpy.e(R.string.snow_depth_updated_at_hours_ago, dpy.f(String.valueOf((int) hours)));
                        } else {
                            zonedDateTimeAtZone = instant.atZone(zoneId);
                            if (zonedDateTimeAtZone.getDayOfMonth() < 10) {
                                str2 = "MMM d";
                            } else {
                                str2 = "MMM dd";
                            }
                            String str10 = DateTimeFormatter.ofPattern(str2, locale).withZone(zoneId).format(zonedDateTimeAtZone);
                            str10.getClass();
                            uoyVarE = dpy.e(R.string.snow_depth_updated_at_updated_label, new apy(str10));
                        }
                        ez20Var = new ez20(dpy.f(lfoVar.a), uoyVarE);
                    } else {
                        ez20Var = null;
                    }
                    fz20Var = new fz20(g47Var2, pp5Var2, ip5Var, eq5Var2, tfgVar4, o48Var2, srxVar, vwsVarA, uwsVar, apyVar2, ez20Var);
                    obj2 = null;
                }
                this.j = obj2;
                this.k = obj2;
                this.i = true;
                if (addVar.emit(fz20Var, this) == vo6Var3) {
                    return vo6Var3;
                }
            }
            obj2 = null;
            this.j = obj2;
            this.k = obj2;
            this.i = true;
            if (addVar.emit(fz20Var, this) == vo6Var3) {
                return vo6Var3;
            }
        } else {
            if (!z3) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        return Unit.a;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.h;
        Object obj4 = this.m;
        switch (b) {
            case 0:
                jz jzVar = new jz((rz) obj4, (Continuation) obj3);
                jzVar.k = (iz) obj;
                jzVar.l = (Pair) obj2;
                return jzVar.invokeSuspend(Unit.a);
            case 1:
                jz jzVar2 = new jz((Continuation) obj3, (a42) this.l, (l22) obj4, (byte) 1);
                jzVar2.j = (add) obj;
                jzVar2.k = obj2;
                return jzVar2.invokeSuspend(Unit.a);
            case 2:
                jz jzVar3 = new jz((Continuation) obj3, (l85) this.l, (t65) obj4, (byte) 2);
                jzVar3.j = (add) obj;
                jzVar3.k = obj2;
                return jzVar3.invokeSuspend(Unit.a);
            case 3:
                jz jzVar4 = new jz((Continuation) obj3, (ap8) this.l, (ycd) obj4, (byte) 3);
                jzVar4.j = (add) obj;
                jzVar4.k = obj2;
                return jzVar4.invokeSuspend(Unit.a);
            case 4:
                jz jzVar5 = new jz((Continuation) obj3, (w07) this.l, (nfd) obj4, (byte) 4);
                jzVar5.j = (add) obj;
                jzVar5.k = obj2;
                return jzVar5.invokeSuspend(Unit.a);
            case 5:
                jz jzVar6 = new jz((Continuation) obj3, (nub) this.l, (mr4) obj4, (byte) 5);
                jzVar6.j = (add) obj;
                jzVar6.k = obj2;
                return jzVar6.invokeSuspend(Unit.a);
            case 6:
                jz jzVar7 = new jz((Continuation) obj3, (vhi) this.l, (ycd) obj4, (byte) 6);
                jzVar7.j = (add) obj;
                jzVar7.k = obj2;
                return jzVar7.invokeSuspend(Unit.a);
            case 7:
                jz jzVar8 = new jz((HomepageFragment) this.l, (ComposeView) obj4, (Continuation) obj3);
                jzVar8.j = (s5w) obj;
                jzVar8.k = (kyf) obj2;
                return jzVar8.invokeSuspend(Unit.a);
            case 8:
                jz jzVar9 = new jz((Continuation) obj3, (ftg) this.l, (t60) obj4, (byte) 8);
                jzVar9.j = (add) obj;
                jzVar9.k = obj2;
                return jzVar9.invokeSuspend(Unit.a);
            case 9:
                jz jzVar10 = new jz((Continuation) obj3, (uql) this.l, (nfd) obj4, (byte) 9);
                jzVar10.j = (add) obj;
                jzVar10.k = obj2;
                return jzVar10.invokeSuspend(Unit.a);
            case 10:
                jz jzVar11 = new jz((Continuation) obj3, (Function0) this.l, (Function0) obj4, (byte) 10);
                jzVar11.j = (add) obj;
                jzVar11.k = obj2;
                return jzVar11.invokeSuspend(Unit.a);
            case 11:
                jz jzVar12 = new jz((Continuation) obj3, (kbm) this.l, (g1s) obj4, (byte) 11);
                jzVar12.j = (add) obj;
                jzVar12.k = obj2;
                return jzVar12.invokeSuspend(Unit.a);
            case 12:
                jz jzVar13 = new jz((Continuation) obj3, (zks) this.l, (ycd) obj4, (byte) 12);
                jzVar13.j = (add) obj;
                jzVar13.k = obj2;
                return jzVar13.invokeSuspend(Unit.a);
            case 13:
                jz jzVar14 = new jz((Continuation) obj3, (ipo) this.l, (sfo) obj4, HttpConstants.CR);
                jzVar14.j = (add) obj;
                jzVar14.k = (Object[]) obj2;
                return jzVar14.invokeSuspend(Unit.a);
            case 14:
                jz jzVar15 = new jz((Continuation) obj3, (eto) this.l, (szs) obj4, (byte) 14);
                jzVar15.j = (add) obj;
                jzVar15.k = obj2;
                return jzVar15.invokeSuspend(Unit.a);
            case 15:
                jz jzVar16 = new jz((Continuation) obj3, (x8p) this.l, (e60) obj4, (byte) 15);
                jzVar16.j = (add) obj;
                jzVar16.k = obj2;
                return jzVar16.invokeSuspend(Unit.a);
            case 16:
                jz jzVar17 = new jz((uhl) this.k, (String) this.l, this.i, (njp) obj4, (Continuation) obj3);
                jzVar17.j = (MapView) obj2;
                return jzVar17.invokeSuspend(Unit.a);
            case 17:
                jz jzVar18 = new jz((Continuation) obj3, (stt) this.l, (ntt) obj4, (byte) 17);
                jzVar18.j = (add) obj;
                jzVar18.k = (Object[]) obj2;
                return jzVar18.invokeSuspend(Unit.a);
            case 18:
                jz jzVar19 = new jz((Continuation) obj3, (n4x) this.l, (php) obj4, (byte) 18);
                jzVar19.j = (add) obj;
                jzVar19.k = obj2;
                return jzVar19.invokeSuspend(Unit.a);
            default:
                jz jzVar20 = new jz((Continuation) obj3, (qkz) this.l, (ZonedDateTime) obj4, (byte) 19);
                jzVar20.j = (add) obj;
                jzVar20.k = obj2;
                return jzVar20.invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:155:0x048e  */
    /* JADX WARN: Code duplicated, block: B:156:0x0491  */
    /* JADX WARN: Code duplicated, block: B:158:0x0494  */
    /* JADX WARN: Code duplicated, block: B:161:0x04a1  */
    /* JADX WARN: Code duplicated, block: B:164:0x04be A[LOOP:1: B:162:0x04b8->B:164:0x04be, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:166:0x04d5  */
    /* JADX WARN: Code duplicated, block: B:168:0x04de  */
    /* JADX WARN: Code duplicated, block: B:171:0x04f3 A[LOOP:2: B:169:0x04ed->B:171:0x04f3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:173:0x050f  */
    /* JADX WARN: Code duplicated, block: B:176:0x0519  */
    /* JADX WARN: Code duplicated, block: B:177:0x0521  */
    /* JADX WARN: Code duplicated, block: B:179:0x0525  */
    /* JADX WARN: Code duplicated, block: B:180:0x0539  */
    /* JADX WARN: Code duplicated, block: B:182:0x053d  */
    /* JADX WARN: Code duplicated, block: B:185:0x0556  */
    /* JADX WARN: Code duplicated, block: B:187:0x055b  */
    /* JADX WARN: Code duplicated, block: B:345:0x09ba  */
    /* JADX WARN: Type inference failed for: r6v32 */
    /* JADX WARN: Type inference failed for: r6v33, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r6v34 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v12 */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) throws Throwable {
        iz izVar;
        lxm lxmVar;
        ?? r8;
        ycd cedVar;
        ycd wn7Var;
        ycd gv6Var;
        ?? r6;
        a4p a4pVar;
        Collection collection;
        boolean zIsEmpty;
        bo4 bo4Var;
        Object ao4Var;
        ArrayList arrayList;
        ycd cguVar;
        ArrayList arrayList2;
        Iterator it;
        Continuation continuation;
        ycd ycdVarR;
        ycd e2kVar;
        byte b = this.h;
        byte b2 = 23;
        byte b3 = 10;
        byte b4 = 6;
        ycd wn7Var2 = w9a.b;
        byte b5 = 24;
        byte b6 = 5;
        byte b7 = 3;
        boolean z = false;
        z = false;
        z = false;
        byte b8 = 2;
        Object obj2 = this.m;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        boolean z7 = false;
        boolean z8 = false;
        boolean z9 = false;
        boolean z10 = false;
        boolean z11 = false;
        boolean z12 = false;
        boolean z13 = false;
        switch (b) {
            case 0:
                rz rzVar = (rz) obj2;
                iz izVar2 = (iz) this.k;
                Pair pair = (Pair) this.l;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z14 = this.i;
                if (z14) {
                    if (!z14) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    iz izVar3 = (iz) this.j;
                    hzg.W(obj);
                    return izVar3;
                }
                hzg.W(obj);
                lxm lxmVar2 = (lxm) pair.b;
                h03 h03Var = (h03) pair.c;
                lxm lxmVar3 = izVar2.a;
                if (lxmVar3.c() == lxmVar2.c()) {
                    if (!(lxmVar2 instanceof kxm) && !(lxmVar2 instanceof hxm)) {
                        if (Intrinsics.f(h03Var, f03.a)) {
                            lxmVar = gxm.c;
                        } else if (Intrinsics.f(h03Var, e03.a)) {
                            lxmVar = ixm.c;
                        }
                    }
                    tfj.i(rzVar.e, "AllBandwidthsOfflineController", "Resolved network tier: " + lxmVar + " (previous connectivity tier: " + lxmVar3 + ")", null, 12);
                    izVar = new iz(lxmVar2, lxmVar);
                    if (Intrinsics.f(izVar2.b, ixm.c) && lxmVar.equals(hxm.c)) {
                        mdj mdjVar = (mdj) rzVar.h.get();
                        this.k = null;
                        this.l = null;
                        this.j = izVar;
                        this.i = true;
                        mdjVar.a.b(new bud());
                        if (Unit.a == vo6Var) {
                            return vo6Var;
                        }
                    }
                    return izVar;
                }
                rzVar.d.c();
                lxmVar = lxmVar2;
                tfj.i(rzVar.e, "AllBandwidthsOfflineController", "Resolved network tier: " + lxmVar + " (previous connectivity tier: " + lxmVar3 + ")", null, 12);
                izVar = new iz(lxmVar2, lxmVar);
                if (Intrinsics.f(izVar2.b, ixm.c)) {
                    mdj mdjVar2 = (mdj) rzVar.h.get();
                    this.k = null;
                    this.l = null;
                    this.j = izVar;
                    this.i = true;
                    mdjVar2.a.b(new bud());
                    if (Unit.a == vo6Var) {
                        return vo6Var;
                    }
                }
                return izVar;
            case 1:
                a42 a42Var = (a42) this.l;
                add addVar = (add) this.j;
                Object obj3 = this.k;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z15 = this.i;
                if (!z15) {
                    hzg.W(obj);
                    Pair pair2 = (Pair) obj3;
                    Set set = (Set) pair2.b;
                    boolean zBooleanValue = ((Boolean) pair2.c).booleanValue();
                    a42Var.p.l(set);
                    ycd ycdVarA = vxe.a(a42Var.h, CollectionsKt.M0(set), null, (l22) obj2, !zBooleanValue, 6);
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (uq50.B(addVar, ycdVarA, this) == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z15) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 2:
                add addVar2 = (add) this.j;
                Object obj4 = this.k;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z16 = this.i;
                if (!z16) {
                    hzg.W(obj);
                    CommunityFeedConfiguration communityFeedConfiguration = (CommunityFeedConfiguration) obj4;
                    l85 l85Var = (l85) this.l;
                    ymg ymgVar = l85Var.q;
                    t65 t65Var = (t65) obj2;
                    i710 i710Var = l85Var.j;
                    mr4 mr4VarG = a930.G(l85Var);
                    s65 s65Var = l85Var.t;
                    ldj ldjVar = l85Var.m;
                    mr4 mr4VarG2 = a930.G(l85Var);
                    m4w m4wVar = l85Var.r;
                    ldjVar.getClass();
                    m4wVar.getClass();
                    rc2 rc2Var = new rc2(ldjVar.a, oo3.U(new p2d(m4wVar, (byte) 23), mr4VarG2, i5w.a, s2l.i), ldjVar.b, ldjVar.c);
                    ldjVar.c = false;
                    communityFeedConfiguration.getClass();
                    s65Var.getClass();
                    o0p o0pVar = t65.b;
                    f32 f32Var = new f32(t65Var, communityFeedConfiguration, s65Var, rc2Var, (byte) 4);
                    o0pVar.getClass();
                    nfd nfdVarJ = r9j.J(i710Var, lig.b, nw4.r(new eto(new gb1(f32Var, z3 ? 1 : 0, (byte) 7), o0pVar, null).e, mr4VarG));
                    ymgVar.getClass();
                    k85 k85Var = new k85(new nfd(nfdVarJ, (e6x) ymgVar.c, new e6m(3, (Continuation) (z2 ? 1 : 0), (byte) 9)), (byte) 0);
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (uq50.B(addVar2, k85Var, this) == vo6Var3) {
                        return vo6Var3;
                    }
                } else {
                    if (!z16) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 3:
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                boolean z17 = this.i;
                if (!z17) {
                    hzg.W(obj);
                    add addVar3 = (add) this.j;
                    opr oprVar = (opr) this.k;
                    int i = oprVar == null ? -1 : wo8.a[oprVar.ordinal()];
                    if (i != -1) {
                        if (i == 1) {
                            wn7Var2 = ((ap8) this.l).e;
                        } else {
                            if (i != 2) {
                                k530.a();
                                return null;
                            }
                            wn7Var2 = new wn7((ycd) obj2, (byte) 15);
                        }
                    }
                    this.i = true;
                    if (uq50.B(addVar3, wn7Var2, this) == vo6Var4) {
                        return vo6Var4;
                    }
                } else {
                    if (!z17) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 4:
                w07 w07Var = (w07) this.l;
                add addVar4 = (add) this.j;
                Object obj5 = this.k;
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                boolean z18 = this.i;
                if (!z18) {
                    hzg.W(obj);
                    tfg tfgVar = (tfg) obj5;
                    if (tfgVar == null) {
                        cedVar = new gv6(null, (byte) 2);
                        r8 = 1;
                    } else {
                        ycd ycdVarA2 = ((faj) w07Var.j).a((io6) w07Var.k, "ElevationGraphStateContainer");
                        long jN0 = cn1.n0(l1a.a);
                        if (jN0 <= 0) {
                            k530.l("Sample period should be positive");
                            return null;
                        }
                        r8 = 1;
                        cedVar = new ced(new qm(new gv6(new sdd(jN0, ycdVarA2, null), (byte) 1), w07Var, tfgVar, b8), new cb9(b8, z4 ? 1 : 0, true ? 1 : 0));
                    }
                    v8 v8Var = new v8((Object) w07Var, (Continuation) (z6 ? 1 : 0), (byte) 16);
                    this.j = null;
                    this.k = null;
                    this.i = r8;
                    cn1.L(addVar4);
                    ycd[] ycdVarArr = new ycd[2];
                    ycdVarArr[0] = (nfd) obj2;
                    ycdVarArr[r8] = cedVar;
                    Object objH = ln1.H(addVar4, new ted((b4e) v8Var, (Continuation) (z5 ? 1 : 0), (byte) 4), this, va6.e, ycdVarArr);
                    Object obj6 = objH;
                    if (objH != vo6.COROUTINE_SUSPENDED) {
                        obj6 = Unit.a;
                    }
                    Object obj7 = obj6;
                    if (obj6 != vo6.COROUTINE_SUSPENDED) {
                        obj7 = Unit.a;
                    }
                    if (obj7 == vo6Var5) {
                        return vo6Var5;
                    }
                } else {
                    if (!z18) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 5:
                nub nubVar = (nub) this.l;
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                boolean z19 = this.i;
                if (!z19) {
                    hzg.W(obj);
                    add addVar5 = (add) this.j;
                    int i2 = gub.a[((e7w) this.k).ordinal()];
                    if (i2 == 1) {
                        wn7Var = nubVar.c;
                    } else if (i2 == 2) {
                        wn7Var = new wn7(nubVar.g, (byte) 24);
                    } else if (i2 == 3) {
                        wn7Var = new wn7(nubVar.h, (byte) 25);
                    } else {
                        if (i2 != 4) {
                            k530.a();
                            return null;
                        }
                        wn7Var = new qz(oo3.U(nubVar.i, (mr4) obj2, new t4x(5000L, Long.MAX_VALUE), nu20.a), (byte) 28);
                    }
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (uq50.B(addVar5, wn7Var, this) == vo6Var6) {
                        return vo6Var6;
                    }
                } else {
                    if (!z19) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 6:
                vhi vhiVar = (vhi) this.l;
                add addVar6 = (add) this.j;
                Object obj8 = this.k;
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                boolean z20 = this.i;
                if (!z20) {
                    hzg.W(obj);
                    boolean zBooleanValue2 = ((Boolean) obj8).booleanValue();
                    ws10 ws10Var = ((s9) vhiVar.f).a.k;
                    ws10Var.getClass();
                    boolean zU = ws10Var.u();
                    if (zBooleanValue2) {
                        ycd ycdVar = (ycd) obj2;
                        gv6Var = j740.v(new w2f(new ced(new qm(new l2f(new z2f(m2f.None, false, null, null, zU), false, 0L, null, 0L, null), new nfd(ycdVar, ued.c(j740.v(new p2d(ycdVar, (byte) 7)), new v8((Continuation) (z8 ? 1 : 0), (Object) vhiVar, (byte) 28)), t2f.b), new a21(zU, (Continuation) null), b6), new hkd((Object) vhiVar, (Continuation) (z7 ? 1 : 0), b5), (byte) 2), (byte) 0));
                    } else {
                        gv6Var = new gv6(new z2f(m2f.None, false, null, null, zU), (byte) 2);
                    }
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (uq50.B(addVar6, gv6Var, this) == vo6Var7) {
                        return vo6Var7;
                    }
                } else {
                    if (!z20) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 7:
                ComposeView composeView = (ComposeView) obj2;
                HomepageFragment homepageFragment = (HomepageFragment) this.l;
                s5w s5wVar = (s5w) this.j;
                kyf kyfVar = (kyf) this.k;
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                boolean z21 = this.i;
                if (!z21) {
                    hzg.W(obj);
                    f7w f7wVar = s5wVar.f;
                    f7w f7wVar2 = f7w.Expanded;
                    if (f7wVar == f7wVar2 && s5wVar.a.b == f7wVar2 && (kyfVar instanceof jyf)) {
                        z = true;
                    }
                    c56 c56Var = HomepageFragment.G;
                    ((q5z) homepageFragment.B.getValue()).H6(z);
                    composeView.setVisibility(doy.c(z));
                    if (z) {
                        this.j = null;
                        this.k = null;
                        r6 = 1;
                        this.i = true;
                        if (cn1.I(1000L, this) == vo6Var8) {
                            return vo6Var8;
                        }
                    }
                    return Unit.a;
                }
                if (!z21) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                r6 = 1;
                composeView.setContent(new gh5(r6, 264141776, new mxf(homepageFragment, r6)));
                return Unit.a;
            case 8:
                add addVar7 = (add) this.j;
                Object obj9 = this.k;
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                boolean z22 = this.i;
                if (!z22) {
                    hzg.W(obj);
                    ftg ftgVar = (ftg) this.l;
                    t60 t60Var = (t60) obj2;
                    e6x e6xVar = rdl.a;
                    xk4 xk4VarG = ml6.G(t60Var);
                    Collection collection2 = xk4VarG != null ? xk4VarG.a : null;
                    if (collection2 == null) {
                        collection2 = y9a.b;
                    }
                    Iterator it2 = t60Var.m.iterator();
                    do {
                        if (it2.hasNext()) {
                            b80 b80Var = (b80) it2.next();
                            a4pVar = b80Var instanceof a4p ? (a4p) b80Var : null;
                        } else {
                            a4pVar = null;
                        }
                        if (a4pVar != null) {
                            collection = a4pVar.a;
                        } else {
                            collection = null;
                        }
                        if (collection == null) {
                            collection = y9a.b;
                        }
                        zIsEmpty = collection2.isEmpty();
                        bo4Var = bo4.a;
                        if (!zIsEmpty) {
                            String str = t60Var.c.c;
                            vie vieVar = t60Var.g.b;
                            Collection collection3 = collection2;
                            arrayList2 = new ArrayList(jz4.q(10, collection3));
                            it = collection3.iterator();
                            while (it.hasNext()) {
                                arrayList2.add(new v30(((wk4) it.next()).a));
                            }
                            ao4Var = new co4(str, vieVar, arrayList2);
                        } else if (collection.isEmpty()) {
                            ao4Var = bo4Var;
                        } else {
                            Collection<z3p> collection4 = collection;
                            arrayList = new ArrayList(jz4.q(10, collection4));
                            for (z3p z3pVar : collection4) {
                                arrayList.add(new xdl(z3pVar.a, z3pVar.b, z3pVar.c));
                            }
                            ao4Var = new ao4(arrayList);
                        }
                        ftgVar.getClass();
                        if (ao4Var.equals(bo4Var)) {
                            cguVar = new gv6(zdl.a, (byte) 2);
                        } else if (ao4Var instanceof ao4) {
                            cguVar = new gv6(new ydl(isg.c0(((ao4) ao4Var).a)), (byte) 2);
                        } else {
                            if (ao4Var instanceof co4) {
                                k530.a();
                                return null;
                            }
                            cguVar = new cgu(new hdl((co4) ao4Var, ftgVar, null));
                        }
                        this.j = null;
                        this.k = null;
                        this.i = true;
                        if (uq50.B(addVar7, cguVar, this) == vo6Var9) {
                            return vo6Var9;
                        }
                    } while (a4pVar == null);
                    if (a4pVar != null) {
                        collection = a4pVar.a;
                    } else {
                        collection = null;
                    }
                    if (collection == null) {
                        collection = y9a.b;
                    }
                    zIsEmpty = collection2.isEmpty();
                    bo4Var = bo4.a;
                    if (!zIsEmpty) {
                        String str2 = t60Var.c.c;
                        vie vieVar2 = t60Var.g.b;
                        Collection collection5 = collection2;
                        arrayList2 = new ArrayList(jz4.q(10, collection5));
                        it = collection5.iterator();
                        while (it.hasNext()) {
                            arrayList2.add(new v30(((wk4) it.next()).a));
                        }
                        ao4Var = new co4(str2, vieVar2, arrayList2);
                    } else if (collection.isEmpty()) {
                        Collection<z3p> collection6 = collection;
                        arrayList = new ArrayList(jz4.q(10, collection6));
                        while (r6.hasNext()) {
                            arrayList.add(new xdl(z3pVar.a, z3pVar.b, z3pVar.c));
                        }
                        ao4Var = new ao4(arrayList);
                    } else {
                        ao4Var = bo4Var;
                    }
                    ftgVar.getClass();
                    if (ao4Var.equals(bo4Var)) {
                        cguVar = new gv6(zdl.a, (byte) 2);
                    } else if (ao4Var instanceof ao4) {
                        cguVar = new gv6(new ydl(isg.c0(((ao4) ao4Var).a)), (byte) 2);
                    } else {
                        if (ao4Var instanceof co4) {
                            k530.a();
                            return null;
                        }
                        cguVar = new cgu(new hdl((co4) ao4Var, ftgVar, null));
                    }
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (uq50.B(addVar7, cguVar, this) == vo6Var9) {
                        return vo6Var9;
                    }
                } else {
                    if (!z22) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 9:
                add addVar8 = (add) this.j;
                Object obj10 = this.k;
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                boolean z23 = this.i;
                if (!z23) {
                    hzg.W(obj);
                    boolean zBooleanValue3 = ((Boolean) obj10).booleanValue();
                    if (zBooleanValue3) {
                        uql uqlVar = (uql) this.l;
                        ycd ycdVarA3 = uqlVar.c.a(uqlVar.e, "NavigationDetectorStateContainer");
                        long jN1 = cn1.n0(hql.a);
                        if (jN1 <= 0) {
                            k530.l("Sample period should be positive");
                            return null;
                        }
                        wn7Var2 = uf30.L(new gv6(new sdd(jN1, ycdVarA3, null), (byte) 1), (nfd) obj2, new fd((int) b7, (Continuation) (z9 ? 1 : 0), (byte) 28));
                    } else if (zBooleanValue3) {
                        k530.a();
                        return null;
                    }
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (uq50.B(addVar8, wn7Var2, this) == vo6Var10) {
                        return vo6Var10;
                    }
                } else {
                    if (!z23) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 10:
                add addVar9 = (add) this.j;
                Object obj11 = this.k;
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                boolean z24 = this.i;
                if (!z24) {
                    hzg.W(obj);
                    ycd ycdVar2 = ((Boolean) obj11).booleanValue() ? (ycd) ((Function0) this.l).invoke() : (ycd) ((Function0) obj2).invoke();
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (uq50.B(addVar9, ycdVar2, this) == vo6Var11) {
                        return vo6Var11;
                    }
                } else {
                    if (!z24) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 11:
                add addVar10 = (add) this.j;
                Object obj12 = this.k;
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                boolean z25 = this.i;
                if (!z25) {
                    hzg.W(obj);
                    b40 b40Var = (b40) obj12;
                    kbm kbmVar = (kbm) this.l;
                    g1s g1sVar = (g1s) obj2;
                    ybp ybpVar = kbmVar.b;
                    om9 om9Var = kbmVar.c;
                    skd skdVar = kbmVar.d;
                    s0o s0oVar = kbmVar.e;
                    yif yifVar = kbmVar.f;
                    gv6 gv6Var2 = new gv6(Boolean.TRUE, (byte) 2);
                    oh4 oh4VarC = ued.c(gv6Var2, new rbm(z10 ? 1 : 0, new tbm(ybpVar, om9Var, skdVar, s0oVar, yifVar, gv6Var2, al6.O(new v30(b40Var.getTrailId())), kbmVar.i.b(b40Var.getLocalId()), g1sVar), z ? (byte) 1 : (byte) 0));
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (uq50.B(addVar10, oh4VarC, this) == vo6Var12) {
                        return vo6Var12;
                    }
                } else {
                    if (!z25) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 12:
                add addVar11 = (add) this.j;
                Object obj13 = this.k;
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                boolean z26 = this.i;
                if (!z26) {
                    hzg.W(obj);
                    if (((Boolean) obj13).booleanValue()) {
                        zks zksVar = (zks) this.l;
                        zksVar.b = true;
                        wn7Var2 = new gv6(new qdd(new c1(zksVar, b2), (ycd) obj2, null), (byte) 1);
                    }
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (uq50.B(addVar11, wn7Var2, this) == vo6Var13) {
                        return vo6Var13;
                    }
                } else {
                    if (!z26) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 13:
                return b(obj);
            case 14:
                eto etoVar = (eto) this.l;
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                boolean z27 = this.i;
                if (!z27) {
                    hzg.W(obj);
                    add addVar12 = (add) this.j;
                    uso usoVar = (uso) this.k;
                    sto stoVar = usoVar.a;
                    n7h n7hVar = usoVar.c;
                    szs szsVar = (szs) obj2;
                    Continuation continuation2 = null;
                    if (szsVar == null) {
                        ycdVarR = stoVar.n;
                        continuation = null;
                    } else {
                        continuation = null;
                        ycdVarR = pgj.R(new p1(n7hVar, new unf((Object) szsVar, (Object) stoVar, (Object) new vge((byte) 19), continuation2, (byte) 27), continuation, (byte) 18));
                    }
                    p0p p0pVar = new p0p(new ced(ycdVarR, new lpn(b8, continuation, b8), (byte) 2), new zxm(etoVar, etoVar.d), new j3h(usoVar.a, b3), bw2.q);
                    this.i = true;
                    if (addVar12.emit(p0pVar, this) == vo6Var14) {
                        return vo6Var14;
                    }
                } else {
                    if (!z27) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 15:
                x8p x8pVar = (x8p) this.l;
                add addVar13 = (add) this.j;
                Object obj14 = this.k;
                vo6 vo6Var15 = vo6.COROUTINE_SUSPENDED;
                boolean z28 = this.i;
                if (!z28) {
                    hzg.W(obj);
                    Pair pair3 = (Pair) obj14;
                    Set set2 = (Set) pair3.b;
                    boolean zBooleanValue4 = ((Boolean) pair3.c).booleanValue();
                    x8pVar.q.l(set2);
                    ycd ycdVarA4 = vxe.a(x8pVar.i, CollectionsKt.M0(set2), (e60) obj2, null, !zBooleanValue4, 10);
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (uq50.B(addVar13, ycdVarA4, this) == vo6Var15) {
                        return vo6Var15;
                    }
                } else {
                    if (!z28) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 16:
                MapView mapView = (MapView) this.j;
                vo6 vo6Var16 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                mapView.getMapboxMapDeprecated().subscribeStyleLoaded(new wco((uhl) this.k, b7));
                Style styleDeprecated = mapView.getMapboxMapDeprecated().getStyleDeprecated();
                if (styleDeprecated != null) {
                    String str3 = (String) this.l;
                    boolean z29 = this.i;
                    njp njpVar = (njp) obj2;
                    qrh qrhVarI = vbh.I(styleDeprecated, str3);
                    ayx ayxVar = qrhVarI instanceof ayx ? (ayx) qrhVarI : null;
                    if (ayxVar != null) {
                        double d = z29 ? 0.0d : 8.0d;
                        ayxVar.i(njpVar.c());
                        ayxVar.g(new skr("text-allow-overlap", Boolean.valueOf(z29)));
                        y4c y4cVar = new y4c("step");
                        y4cVar.n();
                        y4cVar.h("");
                        y4cVar.f(d);
                        y4cVar.e(p9d.Name.getKey());
                        Unit unit = Unit.a;
                        ayxVar.n(y4cVar.c());
                    }
                }
                return Unit.a;
            case 17:
                add addVar14 = (add) this.j;
                Object[] objArr = (Object[]) this.k;
                vo6 vo6Var17 = vo6.COROUTINE_SUSPENDED;
                boolean z30 = this.i;
                if (!z30) {
                    hzg.W(obj);
                    Object obj15 = objArr[0];
                    Object obj16 = objArr[1];
                    Object obj17 = objArr[2];
                    Object obj18 = objArr[3];
                    Object obj19 = objArr[4];
                    Object obj20 = objArr[5];
                    Map map = (Map) objArr[6];
                    boolean zBooleanValue5 = ((Boolean) obj20).booleanValue();
                    boolean zBooleanValue6 = ((Boolean) obj18).booleanValue();
                    stt sttVar = (stt) this.l;
                    ntt nttVar = (ntt) obj2;
                    p0p p0pVarB0 = bti.b0(bti.N((p0p) obj15, new n4l((Object) sttVar, (Object) nttVar, (Continuation) (z11 ? 1 : 0), b5)), new qmq((Map) obj16, (Map) obj17, sttVar, nttVar, zBooleanValue6, (wf9) obj19, zBooleanValue5, map, null));
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (addVar14.emit(p0pVarB0, this) == vo6Var17) {
                        return vo6Var17;
                    }
                } else {
                    if (!z30) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 18:
                add addVar15 = (add) this.j;
                Object obj21 = this.k;
                vo6 vo6Var18 = vo6.COROUTINE_SUSPENDED;
                boolean z31 = this.i;
                if (!z31) {
                    hzg.W(obj);
                    mea.a aVar = (mea.a) obj21;
                    if (aVar == null) {
                        e2kVar = new gv6(e4x.a, (byte) 2);
                    } else {
                        n4x n4xVar = (n4x) this.l;
                        php phpVar = (php) obj2;
                        ofy ofyVar = n4xVar.e;
                        mcp mcpVar = mcp.MapDownload;
                        ofyVar.f(mcpVar);
                        ofyVar.m(new dvp(mcp.ParkIdAttributeKey, Long.valueOf(phpVar.a)), mcpVar);
                        long j = phpVar.a;
                        List coordinates = aVar.getCoordinates();
                        h010 h010Var = i010.Companion;
                        m22 m22Var = new m22(j, coordinates, njk.Zoom0to16, y50.AllTrails);
                        hvp hvpVar = new hvp("StartParkMapboxTilesDownloadUseCase", "map tile download");
                        b4x b4xVar = n4xVar.c;
                        e2kVar = new e2k(p45.G(ued.c(new cgu(new dpu((Object) b4xVar, (Object) m22Var, (Continuation) (z12 ? 1 : 0), b6)), new w3x(null, b4xVar, m22Var)), b4xVar.g), n4xVar, phpVar, hvpVar, (byte) 2);
                    }
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (uq50.B(addVar15, e2kVar, this) == vo6Var18) {
                        return vo6Var18;
                    }
                } else {
                    if (!z31) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            default:
                add addVar16 = (add) this.j;
                Object obj22 = this.k;
                vo6 vo6Var19 = vo6.COROUTINE_SUSPENDED;
                boolean z32 = this.i;
                if (!z32) {
                    hzg.W(obj);
                    ((Number) obj22).intValue();
                    cgu cguVar2 = new cgu(new c1w((qkz) this.l, (ZonedDateTime) obj2, z13 ? 1 : 0, b4));
                    this.j = null;
                    this.k = null;
                    this.i = true;
                    if (uq50.B(addVar16, cguVar2, this) == vo6Var19) {
                        return vo6Var19;
                    }
                } else {
                    if (!z32) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jz(rz rzVar, Continuation continuation) {
        super(3, continuation);
        this.h = (byte) 0;
        this.m = rzVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jz(HomepageFragment homepageFragment, ComposeView composeView, Continuation continuation) {
        super(3, continuation);
        this.h = (byte) 7;
        this.l = homepageFragment;
        this.m = composeView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jz(Continuation continuation, Object obj, Object obj2, byte b) {
        super(3, continuation);
        this.h = b;
        this.l = obj;
        this.m = obj2;
    }
}
