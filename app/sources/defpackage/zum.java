package defpackage;

import ch.qos.logback.classic.Level;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class zum extends bl20 {
    public static final eke z = new eke(4.0d, 1.0d);
    public final rt60 c;
    public final vge d;
    public final evg e;
    public final ir5 f;
    public final c3h g;
    public final o220 h;
    public final sx5 i;
    public final hw5 j;
    public final s9 k;
    public final g0d l;
    public final io6 m;
    public final ofy n;
    public final e6x o;
    public final g1s p;
    public final e6x q;
    public final g1s r;
    public final m4w s;
    public final e1s t;
    public final et8 u;
    public final et8 v;
    public dke w;
    public List x;
    public List y;

    public zum(rt60 rt60Var, vge vgeVar, evg evgVar, ir5 ir5Var, c3h c3hVar, o220 o220Var, sx5 sx5Var, hw5 hw5Var, s9 s9Var, g0d g0dVar, io6 io6Var, ofy ofyVar) {
        o220Var.getClass();
        s9Var.getClass();
        g0dVar.getClass();
        io6Var.getClass();
        ofyVar.getClass();
        this.c = rt60Var;
        this.d = vgeVar;
        this.e = evgVar;
        this.f = ir5Var;
        this.g = c3hVar;
        this.h = o220Var;
        this.i = sx5Var;
        this.j = hw5Var;
        this.k = s9Var;
        this.l = g0dVar;
        this.m = io6Var;
        this.n = ofyVar;
        e6x e6xVarO = al6.O(tum.g);
        this.o = e6xVarO;
        this.p = oo3.s(e6xVarO);
        e6x e6xVarO2 = al6.O(Boolean.FALSE);
        this.q = e6xVarO2;
        this.r = oo3.s(e6xVarO2);
        Continuation continuation = null;
        m4w m4wVarC = cn1.c(0, 0, null, 7);
        this.s = m4wVarC;
        this.t = oo3.r(m4wVarC);
        this.u = ln1.i(a930.G(this), io6Var, new vum(this, continuation, (byte) 1), 2);
        this.v = ln1.i(a930.G(this), io6Var, new vum(this, continuation, (byte) 0), 2);
        y9a y9aVar = y9a.b;
        this.x = y9aVar;
        this.y = y9aVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object B6(yk6 yk6Var) {
        wum wumVar;
        if (yk6Var instanceof wum) {
            wumVar = (wum) yk6Var;
            int i = wumVar.j;
            if ((i & Level.ALL_INT) != 0) {
                wumVar.j = i - Level.ALL_INT;
            } else {
                wumVar = new wum(this, yk6Var);
            }
        } else {
            wumVar = new wum(this, yk6Var);
        }
        Object objM = wumVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = wumVar.j;
        if (i2 == 0) {
            hzg.W(objM);
            ws10 ws10Var = this.k.a.k;
            ws10Var.getClass();
            x220 x220VarD = ((p320) this.h).d(ws10Var.p());
            wumVar.j = 1;
            objM = cn3.M(x220VarD, wumVar);
            if (objM == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objM);
        }
        this.i.getClass();
        Map mapO = sx5.o((List) objM);
        Set setKeySet = mapO.keySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : setKeySet) {
            long j = ((v30) obj).a;
            this.j.getClass();
            if (hw5.c(mapO, j) instanceof lf5) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            phd.g(((v30) it.next()).a, arrayList2);
        }
        return CollectionsKt.Q0(arrayList2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x006b, code lost:
    
        if (E6(r8, r0) == r1) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object C6(defpackage.h5n r8, kotlin.coroutines.Continuation r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof defpackage.xum
            if (r0 == 0) goto L13
            r0 = r9
            xum r0 = (defpackage.xum) r0
            int r1 = r0.k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.k = r1
            goto L18
        L13:
            xum r0 = new xum
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.i
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.k
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L37
            if (r2 == r5) goto L31
            if (r2 != r4) goto L2b
            defpackage.hzg.W(r9)
            goto L6e
        L2b:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r7)
            return r3
        L31:
            h5n r8 = r0.h
            defpackage.hzg.W(r9)
            goto L63
        L37:
            defpackage.hzg.W(r9)
            dke r9 = r7.w
            rie r2 = r8.a
            eke r6 = defpackage.zum.z
            boolean r9 = r6.c(r9, r2)
            if (r9 == 0) goto L63
            rie r9 = r8.a
            dke r9 = defpackage.eke.a(r9)
            r0.h = r8
            r0.k = r5
            zz0 r2 = new zz0
            r5 = 10
            r2.<init>(r7, r9, r3, r5)
            java.lang.Object r9 = defpackage.al6.a0(r2, r0)
            if (r9 != r1) goto L5e
            goto L60
        L5e:
            kotlin.Unit r9 = kotlin.Unit.a
        L60:
            if (r9 != r1) goto L63
            goto L6d
        L63:
            r0.h = r3
            r0.k = r4
            java.lang.Object r7 = r7.E6(r8, r0)
            if (r7 != r1) goto L6e
        L6d:
            return r1
        L6e:
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zum.C6(h5n, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void D6(gf00 gf00Var) {
        e6x e6xVar;
        Object value;
        tum tumVar;
        Continuation continuation;
        b9k a9kVar;
        b9k b9kVar;
        do {
            e6xVar = this.o;
            value = e6xVar.getValue();
            tumVar = (tum) value;
            this.f.getClass();
            continuation = null;
            if (gf00Var == null) {
                b9kVar = null;
            } else {
                if (gf00Var instanceof ef00) {
                    a9kVar = new z8k((ef00) gf00Var);
                } else if (gf00Var instanceof cf00) {
                    a9kVar = new y8k((cf00) gf00Var);
                } else {
                    if (!(gf00Var instanceof df00)) {
                        k530.a();
                        return;
                    }
                    a9kVar = new a9k((df00) gf00Var, 0);
                }
                b9kVar = a9kVar;
            }
        } while (!e6xVar.k(value, tum.a(tumVar, null, null, null, b9kVar, 7)));
        if (gf00Var != null) {
            ln1.f0(a930.G(this), null, null, new tim((Object) this, (Object) gf00Var, continuation, (byte) 7), 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0298 A[LOOP:5: B:102:0x0292->B:104:0x0298, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:108:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:114:0x02e1 A[LOOP:7: B:112:0x02db->B:114:0x02e1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:116:0x0314  */
    /* JADX WARN: Code duplicated, block: B:118:0x031d  */
    /* JADX WARN: Code duplicated, block: B:120:0x0325  */
    /* JADX WARN: Code duplicated, block: B:122:0x0329  */
    /* JADX WARN: Code duplicated, block: B:124:0x034f  */
    /* JADX WARN: Code duplicated, block: B:126:0x035c  */
    /* JADX WARN: Code duplicated, block: B:127:0x035f  */
    /* JADX WARN: Code duplicated, block: B:131:0x0367  */
    /* JADX WARN: Code duplicated, block: B:133:0x036c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:134:0x036e  */
    /* JADX WARN: Code duplicated, block: B:135:0x0371 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:136:0x0373  */
    /* JADX WARN: Code duplicated, block: B:137:0x0376  */
    /* JADX WARN: Code duplicated, block: B:139:0x038c  */
    /* JADX WARN: Code duplicated, block: B:141:0x0392  */
    /* JADX WARN: Code duplicated, block: B:146:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:153:0x03ca  */
    /* JADX WARN: Code duplicated, block: B:163:0x0407  */
    /* JADX WARN: Code duplicated, block: B:167:0x041a  */
    /* JADX WARN: Code duplicated, block: B:170:0x0438  */
    /* JADX WARN: Code duplicated, block: B:184:0x0465  */
    /* JADX WARN: Code duplicated, block: B:189:0x0473  */
    /* JADX WARN: Code duplicated, block: B:190:0x0476  */
    /* JADX WARN: Code duplicated, block: B:193:0x0492  */
    /* JADX WARN: Code duplicated, block: B:196:0x04a0  */
    /* JADX WARN: Code duplicated, block: B:199:0x04aa  */
    /* JADX WARN: Code duplicated, block: B:207:0x04e8  */
    /* JADX WARN: Code duplicated, block: B:213:0x0507  */
    /* JADX WARN: Code duplicated, block: B:219:0x0526  */
    /* JADX WARN: Code duplicated, block: B:229:0x014e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:230:0x0180 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:233:0x0168 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:236:0x03da A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:237:0x03da A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:239:0x03de A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:244:0x01e6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:246:0x027f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:248:0x0271 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:252:0x02c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:254:0x02ba A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:257:0x0265 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:258:0x0212 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:259:? A[LOOP:8: B:71:0x0200->B:259:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:260:0x0262 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:261:0x0237 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:262:? A[LOOP:9: B:79:0x021d->B:262:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:263:0x025f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:264:0x025c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:265:? A[LOOP:10: B:87:0x0242->B:265:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:269:0x0459 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:271:0x0455 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:272:0x0461 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:273:0x045d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:274:0x0469 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:281:0x04b7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:282:0x04b7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:287:0x04f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:290:0x04e2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:293:0x050f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:295:0x0501 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:298:0x052e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:300:0x0520 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x0130  */
    /* JADX WARN: Code duplicated, block: B:43:0x0144  */
    /* JADX WARN: Code duplicated, block: B:48:0x016e  */
    /* JADX WARN: Code duplicated, block: B:54:0x019c  */
    /* JADX WARN: Code duplicated, block: B:56:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:59:0x01db  */
    /* JADX WARN: Code duplicated, block: B:61:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:65:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:67:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:70:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:73:0x0206  */
    /* JADX WARN: Code duplicated, block: B:78:0x0219  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:81:0x0223  */
    /* JADX WARN: Code duplicated, block: B:86:0x023e  */
    /* JADX WARN: Code duplicated, block: B:89:0x0248  */
    /* JADX WARN: Code duplicated, block: B:92:0x025f A[EDGE_INSN: B:92:0x025f->B:66:0x01f1 BREAK  A[LOOP:8: B:71:0x0200->B:259:?]] */
    /* JADX WARN: Code duplicated, block: B:93:0x0262 A[EDGE_INSN: B:93:0x0262->B:66:0x01f1 BREAK  A[LOOP:8: B:71:0x0200->B:259:?]] */
    /* JADX WARN: Code duplicated, block: B:94:0x0265 A[EDGE_INSN: B:94:0x0265->B:66:0x01f1 BREAK  A[LOOP:8: B:71:0x0200->B:259:?]] */
    /* JADX WARN: Code duplicated, block: B:98:0x0277  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v22, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v28, types: [y9a] */
    public final Object E6(h5n h5nVar, yk6 yk6Var) throws Throwable {
        yum yumVar;
        gf00 gf00VarA;
        h5n h5nVar2;
        evg evgVar;
        List list;
        Set set;
        h5n h5nVar3;
        List list2;
        evg evgVar2;
        Set set2;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        LinkedHashMap linkedHashMap;
        Long l;
        LinkedHashMap linkedHashMap2;
        Iterator it;
        ArrayList<gf00> arrayListS0;
        b9k b9kVar;
        Long l2;
        double d;
        double d2;
        g0d g0dVar;
        ArrayList arrayList4;
        tfg tfgVarC0;
        ArrayList arrayList5;
        tfg tfgVarC1;
        ArrayList arrayList6;
        tfg tfgVarC2;
        Object value;
        ArrayList arrayList7;
        ArrayList arrayList8;
        ArrayList arrayList9;
        ArrayList arrayList10;
        ?? arrayList11;
        Iterator it2;
        gf00 gf00VarA2;
        vie vieVar;
        List list3;
        Iterator it3;
        rl6 rl6Var;
        boolean z2;
        cck mapSummaryStats;
        double dDoubleValue;
        Double distanceTotal;
        isb isbVar;
        long j;
        boolean zContains;
        boolean zContains2;
        boolean z3;
        ff00 ff00Var;
        ArrayList arrayList12;
        ff00 ff00Var2;
        Iterator it4;
        Iterator it5;
        Iterator it6;
        ArrayList arrayList13;
        ArrayList arrayList14;
        Iterator it7;
        ArrayList arrayList15;
        ArrayList arrayList16;
        Iterator it8;
        vie vieVarA;
        Object obj;
        if (yk6Var instanceof yum) {
            yumVar = (yum) yk6Var;
            int i = yumVar.o;
            if ((i & Level.ALL_INT) != 0) {
                yumVar.o = i - Level.ALL_INT;
            } else {
                yumVar = new yum(this, yk6Var);
            }
        } else {
            yumVar = new yum(this, yk6Var);
        }
        Object obj2 = yumVar.m;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = yumVar.o;
        e6x e6xVar = this.o;
        int i3 = 2;
        Long l3 = null;
        if (i2 == 0) {
            hzg.W(obj2);
            List list4 = this.x;
            ArrayList arrayList17 = new ArrayList(jz4.q(10, list4));
            Iterator it9 = list4.iterator();
            while (it9.hasNext()) {
                arrayList17.add(new ql6((isb) it9.next()));
            }
            List list5 = this.y;
            ArrayList arrayList18 = new ArrayList(jz4.q(10, list5));
            Iterator it10 = list5.iterator();
            while (it10.hasNext()) {
                arrayList18.add(new pl6((b40) it10.next()));
            }
            ArrayList arrayListS1 = CollectionsKt.s0(arrayList17, arrayList18);
            b9k b9kVar2 = ((tum) e6xVar.getValue()).d;
            gf00VarA = b9kVar2 != null ? b9kVar2.a() : null;
            h5nVar2 = h5nVar;
            yumVar.h = h5nVar2;
            evg evgVar3 = this.e;
            yumVar.i = evgVar3;
            yumVar.j = arrayListS1;
            yumVar.k = gf00VarA;
            yumVar.o = 1;
            Object objS = this.u.s(yumVar);
            vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
            if (objS != vo6Var) {
                evgVar = evgVar3;
                list = arrayListS1;
                obj2 = objS;
            }
            return vo6Var;
        }
        if (i2 == 1) {
            gf00VarA = yumVar.k;
            List list6 = yumVar.j;
            evg evgVar4 = yumVar.i;
            h5n h5nVar4 = yumVar.h;
            hzg.W(obj2);
            evgVar = evgVar4;
            list = list6;
            h5nVar2 = h5nVar4;
        } else {
            if (i2 != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            set = yumVar.l;
            gf00VarA = yumVar.k;
            list2 = yumVar.j;
            evgVar2 = yumVar.i;
            h5nVar3 = yumVar.h;
            hzg.W(obj2);
        }
        set2 = (Set) obj2;
        evgVar2.getClass();
        list2.getClass();
        set.getClass();
        set2.getClass();
        arrayList = new ArrayList();
        arrayList2 = new ArrayList();
        arrayList3 = new ArrayList();
        linkedHashMap = new LinkedHashMap();
        for (Object obj3 : list2) {
            Long l4 = l3;
            vieVarA = ((rl6) obj3).a();
            obj = linkedHashMap.get(vieVarA);
            if (obj == null) {
                ArrayList arrayList19 = new ArrayList();
                linkedHashMap.put(vieVarA, arrayList19);
                obj = arrayList19;
            }
            ((List) obj).add(obj3);
            l3 = l4;
        }
        l = l3;
        linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (!Intrinsics.f(entry.getKey(), evg.h)) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        it = linkedHashMap2.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry2 = (Map.Entry) it.next();
            vieVar = (vie) entry2.getKey();
            list3 = (List) entry2.getValue();
            if (list3.size() >= i3) {
                it3 = it;
                vie vieVar2 = new vie(vieVar.b, vieVar.c, (n3l) null);
                long jHashCode = list3.hashCode();
                List list7 = list3;
                arrayList12 = new ArrayList();
                for (Object obj4 : list7) {
                    if (obj4 instanceof ql6) {
                        arrayList12.add(obj4);
                    }
                }
                if (arrayList12.isEmpty()) {
                    ff00Var2 = ff00.Default;
                } else {
                    if (arrayList12.isEmpty()) {
                        ff00Var2 = ff00.Closed;
                        break;
                    }
                    it4 = arrayList12.iterator();
                    while (true) {
                        if (it4.hasNext()) {
                            ff00Var2 = ff00.Closed;
                            break;
                        }
                        if (!((ql6) it4.next()).a.t) {
                            if (arrayList12.isEmpty()) {
                                ff00Var2 = ff00.Saved;
                                break;
                            }
                            it5 = arrayList12.iterator();
                            while (true) {
                                if (it5.hasNext()) {
                                    ff00Var2 = ff00.Saved;
                                    break;
                                }
                                if (!set.contains(Long.valueOf(((ql6) it5.next()).a.a))) {
                                    if (arrayList12.isEmpty()) {
                                        ff00Var2 = ff00.Completed;
                                        break;
                                    }
                                    it6 = arrayList12.iterator();
                                    while (true) {
                                        if (it6.hasNext()) {
                                            ff00Var2 = ff00.Completed;
                                            break;
                                        }
                                        if (!set2.contains(Long.valueOf(((ql6) it6.next()).a.a))) {
                                            ff00Var2 = ff00.Default;
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                ff00 ff00Var3 = ff00Var2;
                arrayList13 = new ArrayList();
                for (Object obj5 : list7) {
                    if (obj5 instanceof pl6) {
                        arrayList13.add(obj5);
                    }
                }
                arrayList14 = new ArrayList(jz4.q(10, arrayList13));
                for (it7 = arrayList13.iterator(); it7.hasNext(); it7 = it7) {
                    arrayList14.add(new r30(((pl6) it7.next()).a.getRemoteId()));
                }
                arrayList15 = new ArrayList();
                for (Object obj6 : list7) {
                    if (obj6 instanceof ql6) {
                        arrayList15.add(obj6);
                    }
                }
                arrayList16 = new ArrayList(jz4.q(10, arrayList15));
                for (it8 = arrayList15.iterator(); it8.hasNext(); it8 = it8) {
                    arrayList16.add(new v30(((ql6) it8.next()).a.a));
                }
                arrayList.add(new df00(jHashCode, vieVar2, 0.0d, false, ff00Var3, false, arrayList14, arrayList16));
            } else {
                it3 = it;
                if (list3.size() != 1) {
                    rl6Var = (rl6) CollectionsKt.U(list3);
                    if (rl6Var == null) {
                        if (rl6Var instanceof ql6) {
                            isbVar = ((ql6) rl6Var).a;
                            j = isbVar.a;
                            zContains = set.contains(Long.valueOf(j));
                            zContains2 = set2.contains(Long.valueOf(isbVar.a));
                            double d3 = isbVar.i;
                            if (gf00VarA instanceof ef00) {
                                z3 = zContains;
                                boolean z4 = n9g.a(((ef00) gf00VarA).j, j);
                                if (isbVar.t) {
                                    ff00Var = ff00.Closed;
                                } else if (z3) {
                                    ff00Var = ff00.Saved;
                                } else if (zContains2) {
                                    ff00Var = ff00.Completed;
                                } else {
                                    ff00Var = ff00.Default;
                                }
                                arrayList2.add(new ef00(j, vieVar, d3, z4, ff00Var, false, zContains2, isbVar.n));
                            } else {
                                z3 = zContains;
                            }
                            if (isbVar.t) {
                                ff00Var = ff00.Closed;
                            } else if (z3) {
                                ff00Var = ff00.Saved;
                            } else if (zContains2) {
                                ff00Var = ff00.Completed;
                            } else {
                                ff00Var = ff00.Default;
                            }
                            arrayList2.add(new ef00(j, vieVar, d3, z4, ff00Var, false, zContains2, isbVar.n));
                        } else if (rl6Var instanceof pl6) {
                            b40 b40Var = ((pl6) rl6Var).a;
                            long remoteId = b40Var.getRemoteId();
                            if ((gf00VarA instanceof cf00) || !n9g.a(((cf00) gf00VarA).j, b40Var.getRemoteId())) {
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                            ff00 ff00Var4 = ff00.Default;
                            mapSummaryStats = b40Var.getMapSummaryStats();
                            if (mapSummaryStats != null || (distanceTotal = mapSummaryStats.getDistanceTotal()) == null) {
                                dDoubleValue = 0.0d;
                            } else {
                                dDoubleValue = distanceTotal.doubleValue();
                            }
                            arrayList3.add(new cf00(remoteId, vieVar, 0.0d, z2, ff00Var4, false, dDoubleValue));
                        }
                    }
                    k530.a();
                    return l;
                }
                continue;
            }
            it = it3;
            i3 = 2;
        }
        arrayListS0 = CollectionsKt.s0(CollectionsKt.s0(arrayList2, arrayList), arrayList3);
        b9kVar = ((tum) e6xVar.getValue()).d;
        if (b9kVar != null || (gf00VarA2 = b9kVar.a()) == null) {
            l2 = l;
        } else {
            l2 = new Long(gf00VarA2.c());
        }
        d = h5nVar3.b;
        d2 = h5nVar3.e;
        g0dVar = this.l;
        g0dVar.getClass();
        if (!arrayListS0.isEmpty()) {
            arrayList7 = new ArrayList();
            arrayList8 = new ArrayList();
            arrayList9 = new ArrayList();
            arrayList10 = new ArrayList();
            for (gf00 gf00Var : arrayListS0) {
                long jC = gf00Var.c();
                if (l2 != null && jC == l2.longValue()) {
                    arrayList7.add(gf00Var);
                } else if (gf00Var instanceof df00) {
                    arrayList8.add(gf00Var);
                } else if (gf00Var instanceof cf00) {
                    arrayList9.add(gf00Var);
                } else {
                    if (gf00Var instanceof ef00) {
                        k530.a();
                        return l;
                    }
                    arrayList10.add(gf00Var);
                }
            }
            if (arrayList8.isEmpty()) {
                arrayList11 = y9a.b;
            } else {
                arrayList11 = new ArrayList();
                for (df00 df00Var : CollectionsKt.B0(arrayList8, new ms7((byte) 19))) {
                    if (arrayList11.isEmpty()) {
                        it2 = arrayList11.iterator();
                        do {
                            if (it2.hasNext()) {
                            }
                        } while (!g0dVar.b((df00) it2.next(), df00Var, d, d2));
                    }
                    arrayList11.add(df00Var);
                }
            }
            List listA = g0dVar.a(arrayList9, y9a.b, d, d2);
            arrayListS0 = CollectionsKt.s0(CollectionsKt.s0(CollectionsKt.s0((Collection) arrayList11, listA), g0dVar.a(arrayList10, listA, d, d2)), arrayList7);
        }
        arrayList4 = new ArrayList();
        for (Object obj7 : arrayListS0) {
            if (obj7 instanceof df00) {
                arrayList4.add(obj7);
            }
        }
        tfgVarC0 = isg.c0(arrayList4);
        arrayList5 = new ArrayList();
        for (Object obj8 : arrayListS0) {
            if (obj8 instanceof ef00) {
                arrayList5.add(obj8);
            }
        }
        tfgVarC1 = isg.c0(arrayList5);
        arrayList6 = new ArrayList();
        for (Object obj9 : arrayListS0) {
            if (obj9 instanceof cf00) {
                arrayList6.add(obj9);
            }
        }
        tfgVarC2 = isg.c0(arrayList6);
        do {
            value = e6xVar.getValue();
        } while (!e6xVar.k(value, tum.a((tum) value, tfgVarC0, tfgVarC1, tfgVarC2, null, 8)));
        return Unit.a;
        evg evgVar5 = evgVar;
        Set set3 = (Set) obj2;
        yumVar.h = h5nVar2;
        yumVar.i = evgVar5;
        yumVar.j = list;
        yumVar.k = gf00VarA;
        yumVar.l = set3;
        yumVar.o = 2;
        Object objS2 = this.v.s(yumVar);
        if (objS2 != vo6Var) {
            set = set3;
            obj2 = objS2;
            h5nVar3 = h5nVar2;
            list2 = list;
            evgVar2 = evgVar5;
            set2 = (Set) obj2;
            evgVar2.getClass();
            list2.getClass();
            set.getClass();
            set2.getClass();
            arrayList = new ArrayList();
            arrayList2 = new ArrayList();
            arrayList3 = new ArrayList();
            linkedHashMap = new LinkedHashMap();
            while (r10.hasNext()) {
                Long l5 = l3;
                vieVarA = ((rl6) obj3).a();
                obj = linkedHashMap.get(vieVarA);
                if (obj == null) {
                    ArrayList arrayList110 = new ArrayList();
                    linkedHashMap.put(vieVarA, arrayList110);
                    obj = arrayList110;
                }
                ((List) obj).add(obj3);
                l3 = l5;
            }
            l = l3;
            linkedHashMap2 = new LinkedHashMap();
            while (r9.hasNext()) {
                if (!Intrinsics.f(entry.getKey(), evg.h)) {
                    linkedHashMap2.put(entry.getKey(), entry.getValue());
                }
            }
            it = linkedHashMap2.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry3 = (Map.Entry) it.next();
                vieVar = (vie) entry3.getKey();
                list3 = (List) entry3.getValue();
                if (list3.size() >= i3) {
                    it3 = it;
                    vie vieVar3 = new vie(vieVar.b, vieVar.c, (n3l) null);
                    long jHashCode2 = list3.hashCode();
                    List list8 = list3;
                    arrayList12 = new ArrayList();
                    while (r14.hasNext()) {
                        if (obj4 instanceof ql6) {
                            arrayList12.add(obj4);
                        }
                    }
                    if (arrayList12.isEmpty()) {
                        ff00Var2 = ff00.Default;
                    } else {
                        if (arrayList12.isEmpty()) {
                            ff00Var2 = ff00.Closed;
                            break;
                        }
                        it4 = arrayList12.iterator();
                        while (true) {
                            if (it4.hasNext()) {
                                ff00Var2 = ff00.Closed;
                                break;
                            }
                            if (!((ql6) it4.next()).a.t) {
                                if (arrayList12.isEmpty()) {
                                    ff00Var2 = ff00.Saved;
                                    break;
                                }
                                it5 = arrayList12.iterator();
                                while (true) {
                                    if (it5.hasNext()) {
                                        ff00Var2 = ff00.Saved;
                                        break;
                                    }
                                    if (!set.contains(Long.valueOf(((ql6) it5.next()).a.a))) {
                                        if (arrayList12.isEmpty()) {
                                            ff00Var2 = ff00.Completed;
                                            break;
                                        }
                                        it6 = arrayList12.iterator();
                                        while (true) {
                                            if (it6.hasNext()) {
                                                ff00Var2 = ff00.Completed;
                                                break;
                                            }
                                            if (!set2.contains(Long.valueOf(((ql6) it6.next()).a.a))) {
                                                ff00Var2 = ff00.Default;
                                                break;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    ff00 ff00Var5 = ff00Var2;
                    arrayList13 = new ArrayList();
                    while (r10.hasNext()) {
                        if (obj5 instanceof pl6) {
                            arrayList13.add(obj5);
                        }
                    }
                    arrayList14 = new ArrayList(jz4.q(10, arrayList13));
                    while (it7.hasNext()) {
                        arrayList14.add(new r30(((pl6) it7.next()).a.getRemoteId()));
                    }
                    arrayList15 = new ArrayList();
                    while (r9.hasNext()) {
                        if (obj6 instanceof ql6) {
                            arrayList15.add(obj6);
                        }
                    }
                    arrayList16 = new ArrayList(jz4.q(10, arrayList15));
                    while (it8.hasNext()) {
                        arrayList16.add(new v30(((ql6) it8.next()).a.a));
                    }
                    arrayList.add(new df00(jHashCode2, vieVar3, 0.0d, false, ff00Var5, false, arrayList14, arrayList16));
                } else {
                    it3 = it;
                    if (list3.size() != 1) {
                        rl6Var = (rl6) CollectionsKt.U(list3);
                        if (rl6Var == null) {
                            if (rl6Var instanceof ql6) {
                                isbVar = ((ql6) rl6Var).a;
                                j = isbVar.a;
                                zContains = set.contains(Long.valueOf(j));
                                zContains2 = set2.contains(Long.valueOf(isbVar.a));
                                double d4 = isbVar.i;
                                if (gf00VarA instanceof ef00) {
                                    z3 = zContains;
                                    if (n9g.a(((ef00) gf00VarA).j, j)) {
                                    }
                                    if (isbVar.t) {
                                        ff00Var = ff00.Closed;
                                    } else if (z3) {
                                        ff00Var = ff00.Saved;
                                    } else if (zContains2) {
                                        ff00Var = ff00.Completed;
                                    } else {
                                        ff00Var = ff00.Default;
                                    }
                                    arrayList2.add(new ef00(j, vieVar, d4, z4, ff00Var, false, zContains2, isbVar.n));
                                } else {
                                    z3 = zContains;
                                }
                                if (isbVar.t) {
                                    ff00Var = ff00.Closed;
                                } else if (z3) {
                                    ff00Var = ff00.Saved;
                                } else if (zContains2) {
                                    ff00Var = ff00.Completed;
                                } else {
                                    ff00Var = ff00.Default;
                                }
                                arrayList2.add(new ef00(j, vieVar, d4, z4, ff00Var, false, zContains2, isbVar.n));
                            } else if (rl6Var instanceof pl6) {
                                b40 b40Var2 = ((pl6) rl6Var).a;
                                long remoteId2 = b40Var2.getRemoteId();
                                if (gf00VarA instanceof cf00) {
                                    z2 = false;
                                } else {
                                    z2 = false;
                                }
                                ff00 ff00Var6 = ff00.Default;
                                mapSummaryStats = b40Var2.getMapSummaryStats();
                                if (mapSummaryStats != null) {
                                    dDoubleValue = 0.0d;
                                } else {
                                    dDoubleValue = 0.0d;
                                }
                                arrayList3.add(new cf00(remoteId2, vieVar, 0.0d, z2, ff00Var6, false, dDoubleValue));
                            }
                        }
                        k530.a();
                        return l;
                    }
                    continue;
                }
                it = it3;
                i3 = 2;
            }
            arrayListS0 = CollectionsKt.s0(CollectionsKt.s0(arrayList2, arrayList), arrayList3);
            b9kVar = ((tum) e6xVar.getValue()).d;
            if (b9kVar != null) {
                l2 = l;
            } else {
                l2 = l;
            }
            d = h5nVar3.b;
            d2 = h5nVar3.e;
            g0dVar = this.l;
            g0dVar.getClass();
            if (!arrayListS0.isEmpty()) {
                arrayList7 = new ArrayList();
                arrayList8 = new ArrayList();
                arrayList9 = new ArrayList();
                arrayList10 = new ArrayList();
                while (r1.hasNext()) {
                    long jC2 = gf00Var.c();
                    if (l2 != null) {
                        arrayList7.add(gf00Var);
                    }
                    if (gf00Var instanceof df00) {
                        arrayList8.add(gf00Var);
                    } else if (gf00Var instanceof cf00) {
                        arrayList9.add(gf00Var);
                    } else {
                        if (gf00Var instanceof ef00) {
                            k530.a();
                            return l;
                        }
                        arrayList10.add(gf00Var);
                    }
                }
                if (arrayList8.isEmpty()) {
                    arrayList11 = y9a.b;
                } else {
                    arrayList11 = new ArrayList();
                    while (r2.hasNext()) {
                        if (arrayList11.isEmpty()) {
                            it2 = arrayList11.iterator();
                            do {
                                if (it2.hasNext()) {
                                }
                            } while (!g0dVar.b((df00) it2.next(), df00Var, d, d2));
                        }
                        arrayList11.add(df00Var);
                    }
                }
                List listA2 = g0dVar.a(arrayList9, y9a.b, d, d2);
                arrayListS0 = CollectionsKt.s0(CollectionsKt.s0(CollectionsKt.s0((Collection) arrayList11, listA2), g0dVar.a(arrayList10, listA2, d, d2)), arrayList7);
            }
            arrayList4 = new ArrayList();
            while (r2.hasNext()) {
                if (obj7 instanceof df00) {
                    arrayList4.add(obj7);
                }
            }
            tfgVarC0 = isg.c0(arrayList4);
            arrayList5 = new ArrayList();
            while (r2.hasNext()) {
                if (obj8 instanceof ef00) {
                    arrayList5.add(obj8);
                }
            }
            tfgVarC1 = isg.c0(arrayList5);
            arrayList6 = new ArrayList();
            while (r1.hasNext()) {
                if (obj9 instanceof cf00) {
                    arrayList6.add(obj9);
                }
            }
            tfgVarC2 = isg.c0(arrayList6);
            do {
                value = e6xVar.getValue();
            } while (!e6xVar.k(value, tum.a((tum) value, tfgVarC0, tfgVarC1, tfgVarC2, null, 8)));
            return Unit.a;
        }
        return vo6Var;
    }
}
