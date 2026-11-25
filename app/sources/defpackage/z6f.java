package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class z6f {
    public static final mad a = new mad(epy.a, null, iz4.j(Double.valueOf(0.0d), Double.valueOf(-1.5d)), Boolean.FALSE, null, 898);

    /* JADX WARN: Code duplicated, block: B:37:0x0087  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v35 */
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
    public static final void a(List list, v6f v6fVar, rk5 rk5Var, int i) {
        wce wceVar;
        int i2;
        boolean z;
        list.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1631872259);
        int i3 = i | (wceVar2.h(list) ? 4 : 2) | (wceVar2.h(v6fVar) ? 32 : 16);
        boolean z2 = true;
        boolean z3 = 0;
        if (wceVar2.t0(i3 & 1, (i3 & 19) != 18)) {
            int i4 = i3 & 14;
            boolean z4 = i4 == 4;
            int i5 = i3 & SyslogConstants.LOG_ALERT;
            boolean z5 = z4 | (i5 == 32);
            Object objO0 = wceVar2.o0();
            Object obj = qk5.a;
            if (z5 || objO0 == obj) {
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list) {
                    v6f v6fVar2 = (v6f) obj2;
                    int i6 = i4;
                    if (v6fVar == null) {
                        arrayList.add(obj2);
                    } else if (v6fVar2.i != v6fVar.i) {
                        arrayList.add(obj2);
                    }
                    i4 = i6;
                }
                i2 = i4;
                ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(kf60.S((v6f) it.next()));
                }
                wceVar2.R0(arrayList2);
                objO0 = arrayList2;
            } else {
                i2 = i4;
            }
            List list2 = (List) objO0;
            wceVar2.F0(566198145);
            wra<to5> entries = to5.getEntries();
            ArrayList arrayList3 = new ArrayList();
            for (to5 to5Var : entries) {
                String attributeUid = to5Var.getAttributeUid();
                w6f w6fVarZ = sao.Z(to5Var);
                uex uexVarH = hvo.H(attributeUid, w6fVarZ, z3, wceVar2);
                uex uexVarH2 = hvo.H(attributeUid.concat("-selected"), w6fVarZ, z2, wceVar2);
                String strConcat = attributeUid.concat("-cluster");
                b2p b2pVarO0 = cn3.o0(R.drawable.condition_pin_default, wceVar2, z3);
                List list3 = list2;
                long j = w6fVarZ.b.a(wceVar2, z3).a;
                boolean zH = wceVar2.h(strConcat) | wceVar2.h(b2pVarO0) | wceVar2.g(j);
                Object objO1 = wceVar2.o0();
                if (zH || objO1 == obj) {
                    objO1 = hvo.v(b2pVarO0, j, 0.33333334f, null, 0.0f, 0L, SyslogConstants.LOG_CLOCK);
                    wceVar2.R0(objO1);
                }
                oz4.w(arrayList3, iz4.j(uexVarH, uexVarH2, wgj.S(strConcat, (l61) objO1, null, wceVar2, 124)));
                list2 = list3;
                z2 = true;
                z3 = 0;
            }
            List list4 = list2;
            wceVar2.w(z3);
            wceVar2.F0(566212862);
            wra entries2 = to5.getEntries();
            int iA = rjk.a(jz4.q(10, entries2));
            if (iA < 16) {
                iA = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
            for (Object obj3 : entries2) {
                linkedHashMap.put(obj3, sao.Z((to5) obj3).c.a(wceVar2, 0));
            }
            wceVar2.w(false);
            boolean z6 = i2 == 4;
            Object objO2 = wceVar2.o0();
            if (z6 || objO2 == obj) {
                ArrayList arrayList4 = new ArrayList();
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    v6f v6fVar3 = (v6f) it2.next();
                    so5 so5Var = to5.Companion;
                    String str = v6fVar3.k;
                    so5Var.getClass();
                    to5 to5VarA = so5.a(str);
                    Pair pair = to5VarA != null ? new Pair(Integer.valueOf(v6fVar3.l), to5VarA) : null;
                    if (pair != null) {
                        arrayList4.add(pair);
                    }
                }
                objO2 = sjk.l(arrayList4);
                wceVar2.R0(objO2);
            }
            Map map = (Map) objO2;
            bxe bxeVar = new bxe((byte) 9);
            boolean zH2 = wceVar2.h(null);
            Object objO3 = wceVar2.o0();
            if (zH2 || objO3 == obj) {
                objO3 = new xje("condition-reports");
                bxeVar.invoke(objO3);
                wceVar2.R0(objO3);
            }
            xje xjeVar = (xje) objO3;
            boolean zH3 = wceVar2.h(null);
            Object objO4 = wceVar2.o0();
            if (zH3 || objO4 == obj) {
                objO4 = new xje("condition-reports-selected");
                Unit unit = Unit.a;
                wceVar2.R0(objO4);
            }
            xje xjeVar2 = (xje) objO4;
            boolean zJ = wceVar2.j(arrayList3);
            Object objO5 = wceVar2.o0();
            if (zJ || objO5 == obj) {
                objO5 = new y6f(arrayList3, null);
                wceVar2.R0(objO5);
            }
            f6j.b(arrayList3, (y3e) objO5, wceVar2, 0);
            boolean zH4 = wceVar2.h(xjeVar) | wceVar2.j(list4);
            Object objO6 = wceVar2.o0();
            if (zH4 || objO6 == obj) {
                z = true;
                objO6 = new py4(xjeVar, list4, null, (byte) 1);
                wceVar2.R0(objO6);
            } else {
                z = true;
            }
            isg.k(wceVar2, list4, (Function2) objO6);
            Long lValueOf = v6fVar != null ? Long.valueOf(v6fVar.i) : null;
            boolean zH5 = (i5 == 32 ? z : false) | wceVar2.h(xjeVar2);
            Object objO7 = wceVar2.o0();
            if (zH5 || objO7 == obj) {
                objO7 = new hkd(xjeVar2, v6fVar, null, (byte) 25);
                wceVar2.R0(objO7);
            }
            isg.k(wceVar2, lValueOf, (Function2) objO7);
            s2l s2lVar = s2l.t;
            Object objO8 = wceVar2.o0();
            if (objO8 == obj) {
                objO8 = hsh.Default.getId();
                wceVar2.R0(objO8);
            }
            String str2 = (String) objO8;
            p9d p9dVar = p9d.ConditionType;
            b5c b5cVarY = e78.y(p9dVar.getKey());
            s7g s7gVar = s7g.BOTTOM;
            b5c b5cVarB = b();
            Object objO9 = wceVar2.o0();
            if (objO9 == obj) {
                objO9 = new bxe((byte) 10);
                wceVar2.R0(objO9);
            }
            s2lVar.s(xjeVar, str2, b5cVarY, s7gVar, false, false, b5cVarB, (Function1) objO9, wceVar2, 12586032, 48);
            Object objO10 = wceVar2.o0();
            if (objO10 == obj) {
                objO10 = esh.GroundReports.getId();
                wceVar2.R0(objO10);
            }
            String str3 = (String) objO10;
            Object objO11 = wceVar2.o0();
            if (objO11 == obj) {
                objO11 = new bxe((byte) 11);
                wceVar2.R0(objO11);
            }
            b5c b5cVarC = c(map, (Function1) objO11);
            b5c b5cVarB2 = b();
            boolean zJ2 = wceVar2.j(map) | wceVar2.j(linkedHashMap);
            Object objO12 = wceVar2.o0();
            if (zJ2 || objO12 == obj) {
                objO12 = new uxd(map, linkedHashMap, (byte) 6);
                wceVar2.R0(objO12);
            }
            s2lVar.u(xjeVar, str3, b5cVarC, a, s7gVar, b5cVarB2, (Function1) objO12, wceVar2, 24624);
            wce wceVar3 = wceVar2;
            Object objO13 = wceVar3.o0();
            if (objO13 == obj) {
                objO13 = hsh.Selected.getId();
                wceVar3.R0(objO13);
            }
            String str4 = (String) objO13;
            b5c[] b5cVarArr = {e78.y(p9dVar.getKey()), new b5c("-selected")};
            y4c y4cVar = new y4c("concat");
            for (int i7 = 0; i7 < 2; i7++) {
                y4cVar.a(b5cVarArr[i7]);
            }
            s2lVar.s(xjeVar2, str4, y4cVar.c(), s7gVar, true, false, null, null, wceVar3, 27696, 224);
            wceVar = wceVar3;
        } else {
            wceVar2.w0();
            wceVar = wceVar2;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new my4(list, v6fVar, i, (byte) 1);
        }
    }

    public static final b5c b() {
        String key = p9d.GroundReportSortOrder.getKey();
        key.getClass();
        b5c[] b5cVarArr = {new b5c(key)};
        y4c y4cVar = new y4c("get");
        y4cVar.a(b5cVarArr[0]);
        return y4cVar.c();
    }

    public static final b5c c(Map map, Function1 function1) {
        b5c b5cVar = (b5c) function1.invoke(CollectionsKt.d0(to5.getEntries()));
        if (map.isEmpty()) {
            return b5cVar;
        }
        y4c y4cVar = new y4c("match");
        y4cVar.e(p9d.GroundReportSortOrder.getKey());
        for (Map.Entry entry : map.entrySet()) {
            int iIntValue = ((Number) entry.getKey()).intValue();
            to5 to5Var = (to5) entry.getValue();
            y4cVar.g(iIntValue);
            y4cVar.a((b5c) function1.invoke(to5Var));
        }
        y4cVar.a(b5cVar);
        Unit unit = Unit.a;
        return y4cVar.c();
    }
}
