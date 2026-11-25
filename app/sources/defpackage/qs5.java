package defpackage;

import com.typesafe.config.ConfigException;
import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class qs5 {
    public final y1e b;
    public final unm c;
    public final et5 d;
    public final ns5 e;
    public int a = 1;
    public final LinkedList f = new LinkedList();
    public int g = 0;

    public qs5(et5 et5Var, ns5 ns5Var, hs5 hs5Var, y1e y1eVar, unm unmVar) {
        this.d = et5Var;
        this.e = ns5Var;
        this.b = y1eVar;
        this.c = unmVar;
    }

    public final ConfigException.Parse a(String str, MalformedURLException malformedURLException) {
        return new ConfigException.Parse(((ecw) this.e).j(this.a), str, malformedURLException);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0242  */
    /* JADX WARN: Code duplicated, block: B:104:0x025c  */
    /* JADX WARN: Code duplicated, block: B:106:0x0278  */
    /* JADX WARN: Code duplicated, block: B:109:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:112:0x02b5 A[LOOP:5: B:112:0x02b5->B:251:0x02b5, LOOP_START, PHI: r11
  0x02b5: PHI (r11v5 int) = (r11v3 int), (r11v6 int) binds: [B:111:0x02b3, B:251:0x02b5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:114:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:117:0x02de  */
    /* JADX WARN: Code duplicated, block: B:119:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:127:0x0302  */
    /* JADX WARN: Code duplicated, block: B:129:0x030a  */
    /* JADX WARN: Code duplicated, block: B:131:0x030e  */
    /* JADX WARN: Code duplicated, block: B:135:0x0332  */
    /* JADX WARN: Code duplicated, block: B:137:0x0336  */
    /* JADX WARN: Code duplicated, block: B:139:0x0341  */
    /* JADX WARN: Code duplicated, block: B:142:0x0347 A[LOOP:6: B:138:0x033f->B:142:0x0347, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:146:0x0370 A[LOOP:7: B:144:0x036a->B:146:0x0370, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:149:0x038d  */
    /* JADX WARN: Code duplicated, block: B:154:0x039e A[LOOP:4: B:98:0x023c->B:154:0x039e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:157:0x03b2 A[LOOP:2: B:79:0x01d7->B:157:0x03b2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:160:0x03ca  */
    /* JADX WARN: Code duplicated, block: B:226:0x03c3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:227:0x0233 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:228:0x03ab A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:229:0x02a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:230:0x0313 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:231:0x0397 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:241:0x01e5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:244:0x0215 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:245:0x024a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:246:0x02f9 A[EDGE_INSN: B:246:0x02f9->B:125:0x02f9 BREAK  A[LOOP:5: B:112:0x02b5->B:251:0x02b5], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:247:0x02c5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:248:0x02f7 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:255:0x034c A[EDGE_INSN: B:255:0x034c->B:143:0x034c BREAK  A[LOOP:6: B:138:0x033f->B:142:0x0347], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:76:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:78:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:81:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:86:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:88:0x020c  */
    /* JADX WARN: Code duplicated, block: B:92:0x022a  */
    /* JADX WARN: Code duplicated, block: B:94:0x022e  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v3, types: [et5, java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v36 */
    public final i2 b(d2 d2Var, ArrayList arrayList) {
        i2 i2VarQ;
        et5 et5Var;
        LinkedList linkedList;
        ds5 ds5Var;
        ArrayList arrayList2;
        int i;
        nqp nqpVar;
        ArrayList arrayList3;
        Iterator it;
        ds5 ds5Var2;
        int i2;
        i2 i2VarB;
        LinkedList linkedList2;
        String str;
        nqp nqpVar2;
        ArrayList arrayList4;
        String str2;
        nqp nqpVar3;
        ListIterator listIterator;
        e2 ccwVar;
        List list;
        i2 i2Var;
        i2 i2Var2;
        lxy lxyVar;
        ArrayList arrayList5;
        ecw ecwVar;
        int i3;
        c2 c2Var;
        e2 e2VarV;
        int i4 = this.g;
        int i5 = 0;
        ?? r6 = 0;
        if (d2Var instanceof is5) {
            lxy lxyVar2 = ((is5) d2Var).a;
            lxy lxyVar3 = q0z.a;
            if (lxyVar2 instanceof p0z) {
                i2VarQ = q0z.b(lxyVar2);
            } else if (lxyVar2 instanceof o0z) {
                i2VarQ = new ct5(lxyVar2.d(), q0z.a(lxyVar2));
            } else {
                if (!(lxyVar2 instanceof n0z)) {
                    yll.n("ConfigNodeSimpleValue did not contain a valid value token", null);
                    return null;
                }
                n0z n0zVar = (n0z) lxyVar2;
                i2VarQ = new ts5(lxyVar2.d(), new vnx(urp.d(n0zVar.f.iterator(), lxyVar2.d(), null, null, et5.CONF), n0zVar.e), 0);
            }
        } else {
            boolean z = d2Var instanceof fs5;
            ns5 ns5Var = this.e;
            int i6 = 1;
            et5 et5Var2 = this.d;
            if (z) {
                HashMap map = new HashMap();
                ecw ecwVarJ = ((ecw) ns5Var).j(this.a);
                ArrayList arrayList6 = new ArrayList(((fs5) d2Var).a);
                ArrayList arrayList7 = new ArrayList();
                int i7 = 0;
                int i8 = 0;
                while (i7 < arrayList6.size()) {
                    c2 c2Var2 = (c2) arrayList6.get(i7);
                    if (c2Var2 instanceof as5) {
                        arrayList7.add(((as5) c2Var2).c());
                        arrayList7 = arrayList7;
                        i8 = i5;
                    } else if (c2Var2 instanceof js5) {
                        lxy lxyVar4 = ((js5) c2Var2).a;
                        lxy lxyVar5 = q0z.a;
                        if (lxyVar4 instanceof l0z) {
                            this.a += i6;
                            if (i8 != 0) {
                                arrayList7.clear();
                            }
                            arrayList7 = arrayList7;
                            i8 = i6;
                        } else {
                            et5Var = et5.JSON;
                            linkedList = this.f;
                            int i9 = i6;
                            if (et5Var2 == et5Var && (c2Var2 instanceof es5)) {
                                es5 es5Var = (es5) c2Var2;
                                boolean z2 = es5Var.c;
                                unm unmVar = this.c;
                                unm unmVar2 = new unm(unmVar.c, (Object) ((lp3) unmVar.d).s(!z2).w(r6).u(r6), (byte) 18);
                                int i10 = ps5.a[es5Var.b.ordinal()];
                                y1e y1eVar = this.b;
                                if (i10 == i9) {
                                    try {
                                        e2VarV = (e2) y1eVar.s(unmVar2, new URL(es5Var.c()));
                                    } catch (MalformedURLException e) {
                                        throw a("include url() specifies an invalid URL: " + es5Var.c(), e);
                                    }
                                } else if (i10 == 2) {
                                    e2VarV = (e2) y1eVar.n(unmVar2, new File(es5Var.c()));
                                } else if (i10 == 3) {
                                    e2VarV = (e2) y1eVar.e(unmVar2, es5Var.c());
                                } else {
                                    if (i10 != 4) {
                                        yll.n("should not be reached", null);
                                        return null;
                                    }
                                    e2VarV = (e2) y1eVar.j(unmVar2, es5Var.c());
                                }
                                if (this.g > 0 && e2VarV.J() != s9t.RESOLVED) {
                                    throw a("Due to current limitations of the config parser, when an include statement is nested inside a list value, ${} substitutions inside the included file cannot be resolved correctly. Either move the include outside of the list value or remove the ${} statements from the included file.", null);
                                }
                                if (!linkedList.isEmpty()) {
                                    if (linkedList.isEmpty()) {
                                        yll.n("Bug in parser; tried to get current path when at root", null);
                                        return null;
                                    }
                                    e2VarV = e2VarV.V(new nqp(linkedList.descendingIterator()));
                                }
                                for (String str3 : e2VarV.keySet()) {
                                    i2 i2Var3 = e2VarV.get(str3);
                                    i2 i2Var4 = (i2) map.get(str3);
                                    if (i2Var4 != null) {
                                        map.put(str3, i2Var3.f(i2Var4));
                                    } else {
                                        map.put(str3, i2Var3);
                                    }
                                }
                                arrayList7 = arrayList7;
                                i5 = 0;
                                i8 = 0;
                            } else if (c2Var2 instanceof ds5) {
                                ds5Var = (ds5) c2Var2;
                                arrayList2 = ds5Var.a;
                                i = 0;
                                while (true) {
                                    if (i >= arrayList2.size()) {
                                        yll.n("Field node doesn't have a path", null);
                                        return null;
                                    }
                                    if (arrayList2.get(i) instanceof gs5) {
                                        nqpVar = ((gs5) arrayList2.get(i)).a;
                                        arrayList3 = new ArrayList();
                                        it = arrayList2.iterator();
                                        while (it.hasNext()) {
                                            ds5 ds5Var3 = ds5Var;
                                            c2Var = (c2) it.next();
                                            Iterator it2 = it;
                                            if (c2Var instanceof as5) {
                                                arrayList3.add(((as5) c2Var).c());
                                            }
                                            it = it2;
                                            ds5Var = ds5Var3;
                                        }
                                        ds5Var2 = ds5Var;
                                        arrayList7.addAll(arrayList3);
                                        linkedList.push(nqpVar);
                                        if (ds5Var2.c() == q0z.j) {
                                            i3 = this.g;
                                            if (i3 > 0) {
                                                throw a("Due to current limitations of the config parser, += does not work nested inside a list. += expands to a ${} substitution and the path in ${} cannot currently refer to list elements. You might be able to move the += outside of the list and then refer to it from inside the list with ${}.", null);
                                            }
                                            this.g = i3 + 1;
                                        }
                                        i2 = 0;
                                        while (true) {
                                            if (i2 >= arrayList2.size()) {
                                                yll.n("Field node doesn't have a value", null);
                                                return null;
                                            }
                                            if (arrayList2.get(i2) instanceof d2) {
                                                i2VarB = b((d2) arrayList2.get(i2), arrayList7);
                                                if (ds5Var2.c() == q0z.j) {
                                                    this.g--;
                                                    arrayList5 = new ArrayList(2);
                                                    ecwVar = i2VarB.b;
                                                    if (linkedList.isEmpty()) {
                                                        yll.n("Bug in parser; tried to get current path when at root", null);
                                                        return null;
                                                    }
                                                    linkedList2 = linkedList;
                                                    i5 = 0;
                                                    ts5 ts5Var = new ts5(ecwVar, new vnx(new nqp(linkedList2.descendingIterator()), true), 0);
                                                    acw acwVar = new acw(i2VarB.b, Collections.singletonList(i2VarB));
                                                    arrayList5.add(ts5Var);
                                                    arrayList5.add(acwVar);
                                                    i2VarB = sq5.Q(arrayList5);
                                                } else {
                                                    linkedList2 = linkedList;
                                                    i5 = 0;
                                                }
                                                if (i7 < arrayList6.size() - 1) {
                                                    while (true) {
                                                        i7++;
                                                        if (i7 >= arrayList6.size()) {
                                                            break;
                                                        }
                                                        if (arrayList6.get(i7) instanceof as5) {
                                                            i2VarB = i2VarB.P(i2VarB.b.a(Collections.singletonList(((as5) arrayList6.get(i7)).c())));
                                                            break;
                                                        }
                                                        if ((arrayList6.get(i7) instanceof js5) || ((lxyVar = ((js5) arrayList6.get(i7)).a) != q0z.c && !(lxyVar instanceof k0z))) {
                                                            i7--;
                                                            break;
                                                        }
                                                    }
                                                }
                                                linkedList2.pop();
                                                str = nqpVar.a;
                                                nqpVar2 = nqpVar.b;
                                                if (nqpVar2 == null) {
                                                    i2Var2 = (i2) map.get(str);
                                                    if (i2Var2 != null) {
                                                        if (et5Var2 == et5.JSON) {
                                                            StringBuilder sbU = u.u("JSON does not allow duplicate fields: '", str, "' was already seen at ");
                                                            sbU.append(i2Var2.b.b());
                                                            throw a(sbU.toString(), null);
                                                        }
                                                        i2VarB = i2VarB.f(i2Var2);
                                                    }
                                                    map.put(str, i2VarB);
                                                } else {
                                                    if (et5Var2 == et5.JSON) {
                                                        yll.n("somehow got multi-element path in JSON mode", null);
                                                        return null;
                                                    }
                                                    arrayList4 = new ArrayList();
                                                    str2 = nqpVar2.a;
                                                    nqpVar3 = nqpVar2.b;
                                                    while (str2 != null) {
                                                        arrayList4.add(str2);
                                                        if (nqpVar3 == null) {
                                                            break;
                                                        }
                                                        str2 = nqpVar3.a;
                                                        nqpVar3 = nqpVar3.b;
                                                    }
                                                    listIterator = arrayList4.listIterator(arrayList4.size());
                                                    list = null;
                                                    ccwVar = new ccw(i2VarB.b.i(null), Collections.singletonMap((String) listIterator.previous(), i2VarB));
                                                    while (listIterator.hasPrevious()) {
                                                        ccwVar = new ccw(i2VarB.b.i(list), Collections.singletonMap(listIterator.previous(), ccwVar));
                                                        list = null;
                                                    }
                                                    i2Var = (i2) map.get(str);
                                                    if (i2Var != null) {
                                                        ccwVar = ccwVar.N(i2Var);
                                                    }
                                                    map.put(str, ccwVar);
                                                }
                                                i8 = i5;
                                                break;
                                            }
                                            i2++;
                                            linkedList = linkedList;
                                        }
                                    } else {
                                        i++;
                                        linkedList = linkedList;
                                        ds5Var = ds5Var;
                                    }
                                }
                            } else {
                                arrayList7 = arrayList7;
                                i5 = 0;
                            }
                        }
                    } else {
                        et5Var = et5.JSON;
                        linkedList = this.f;
                        int i11 = i6;
                        if (et5Var2 == et5Var) {
                            if (c2Var2 instanceof ds5) {
                                ds5Var = (ds5) c2Var2;
                                arrayList2 = ds5Var.a;
                                i = 0;
                                while (true) {
                                    if (i >= arrayList2.size()) {
                                        yll.n("Field node doesn't have a path", null);
                                        return null;
                                    }
                                    if (arrayList2.get(i) instanceof gs5) {
                                        nqpVar = ((gs5) arrayList2.get(i)).a;
                                        arrayList3 = new ArrayList();
                                        it = arrayList2.iterator();
                                        while (it.hasNext()) {
                                            ds5 ds5Var4 = ds5Var;
                                            c2Var = (c2) it.next();
                                            Iterator it3 = it;
                                            if (c2Var instanceof as5) {
                                                arrayList3.add(((as5) c2Var).c());
                                            }
                                            it = it3;
                                            ds5Var = ds5Var4;
                                        }
                                        ds5Var2 = ds5Var;
                                        arrayList7.addAll(arrayList3);
                                        linkedList.push(nqpVar);
                                        if (ds5Var2.c() == q0z.j) {
                                            i3 = this.g;
                                            if (i3 > 0) {
                                                throw a("Due to current limitations of the config parser, += does not work nested inside a list. += expands to a ${} substitution and the path in ${} cannot currently refer to list elements. You might be able to move the += outside of the list and then refer to it from inside the list with ${}.", null);
                                            }
                                            this.g = i3 + 1;
                                        }
                                        i2 = 0;
                                        while (true) {
                                            if (i2 >= arrayList2.size()) {
                                                yll.n("Field node doesn't have a value", null);
                                                return null;
                                            }
                                            if (arrayList2.get(i2) instanceof d2) {
                                                i2VarB = b((d2) arrayList2.get(i2), arrayList7);
                                                if (ds5Var2.c() == q0z.j) {
                                                    this.g--;
                                                    arrayList5 = new ArrayList(2);
                                                    ecwVar = i2VarB.b;
                                                    if (linkedList.isEmpty()) {
                                                        yll.n("Bug in parser; tried to get current path when at root", null);
                                                        return null;
                                                    }
                                                    linkedList2 = linkedList;
                                                    i5 = 0;
                                                    ts5 ts5Var2 = new ts5(ecwVar, new vnx(new nqp(linkedList2.descendingIterator()), true), 0);
                                                    acw acwVar2 = new acw(i2VarB.b, Collections.singletonList(i2VarB));
                                                    arrayList5.add(ts5Var2);
                                                    arrayList5.add(acwVar2);
                                                    i2VarB = sq5.Q(arrayList5);
                                                } else {
                                                    linkedList2 = linkedList;
                                                    i5 = 0;
                                                }
                                                if (i7 < arrayList6.size() - 1) {
                                                    while (true) {
                                                        i7++;
                                                        if (i7 >= arrayList6.size()) {
                                                            if (arrayList6.get(i7) instanceof as5) {
                                                                if (arrayList6.get(i7) instanceof js5) {
                                                                }
                                                                i7--;
                                                                break;
                                                            }
                                                            i2VarB = i2VarB.P(i2VarB.b.a(Collections.singletonList(((as5) arrayList6.get(i7)).c())));
                                                            break;
                                                        }
                                                        break;
                                                        break;
                                                    }
                                                }
                                                linkedList2.pop();
                                                str = nqpVar.a;
                                                nqpVar2 = nqpVar.b;
                                                if (nqpVar2 == null) {
                                                    i2Var2 = (i2) map.get(str);
                                                    if (i2Var2 != null) {
                                                        if (et5Var2 == et5.JSON) {
                                                            StringBuilder sbU2 = u.u("JSON does not allow duplicate fields: '", str, "' was already seen at ");
                                                            sbU2.append(i2Var2.b.b());
                                                            throw a(sbU2.toString(), null);
                                                        }
                                                        i2VarB = i2VarB.f(i2Var2);
                                                    }
                                                    map.put(str, i2VarB);
                                                } else {
                                                    if (et5Var2 == et5.JSON) {
                                                        yll.n("somehow got multi-element path in JSON mode", null);
                                                        return null;
                                                    }
                                                    arrayList4 = new ArrayList();
                                                    str2 = nqpVar2.a;
                                                    nqpVar3 = nqpVar2.b;
                                                    while (str2 != null) {
                                                        arrayList4.add(str2);
                                                        if (nqpVar3 == null) {
                                                            break;
                                                            break;
                                                        }
                                                        str2 = nqpVar3.a;
                                                        nqpVar3 = nqpVar3.b;
                                                    }
                                                    listIterator = arrayList4.listIterator(arrayList4.size());
                                                    list = null;
                                                    ccwVar = new ccw(i2VarB.b.i(null), Collections.singletonMap((String) listIterator.previous(), i2VarB));
                                                    while (listIterator.hasPrevious()) {
                                                        ccwVar = new ccw(i2VarB.b.i(list), Collections.singletonMap(listIterator.previous(), ccwVar));
                                                        list = null;
                                                    }
                                                    i2Var = (i2) map.get(str);
                                                    if (i2Var != null) {
                                                        ccwVar = ccwVar.N(i2Var);
                                                    }
                                                    map.put(str, ccwVar);
                                                }
                                                i8 = i5;
                                                break;
                                            }
                                            i2++;
                                            linkedList = linkedList;
                                        }
                                    } else {
                                        i++;
                                        linkedList = linkedList;
                                        ds5Var = ds5Var;
                                    }
                                }
                            } else {
                                arrayList7 = arrayList7;
                                i5 = 0;
                            }
                        } else if (c2Var2 instanceof ds5) {
                            ds5Var = (ds5) c2Var2;
                            arrayList2 = ds5Var.a;
                            i = 0;
                            while (true) {
                                if (i >= arrayList2.size()) {
                                    yll.n("Field node doesn't have a path", null);
                                    return null;
                                }
                                if (arrayList2.get(i) instanceof gs5) {
                                    nqpVar = ((gs5) arrayList2.get(i)).a;
                                    arrayList3 = new ArrayList();
                                    it = arrayList2.iterator();
                                    while (it.hasNext()) {
                                        ds5 ds5Var5 = ds5Var;
                                        c2Var = (c2) it.next();
                                        Iterator it4 = it;
                                        if (c2Var instanceof as5) {
                                            arrayList3.add(((as5) c2Var).c());
                                        }
                                        it = it4;
                                        ds5Var = ds5Var5;
                                    }
                                    ds5Var2 = ds5Var;
                                    arrayList7.addAll(arrayList3);
                                    linkedList.push(nqpVar);
                                    if (ds5Var2.c() == q0z.j) {
                                        i3 = this.g;
                                        if (i3 > 0) {
                                            throw a("Due to current limitations of the config parser, += does not work nested inside a list. += expands to a ${} substitution and the path in ${} cannot currently refer to list elements. You might be able to move the += outside of the list and then refer to it from inside the list with ${}.", null);
                                        }
                                        this.g = i3 + 1;
                                    }
                                    i2 = 0;
                                    while (true) {
                                        if (i2 >= arrayList2.size()) {
                                            yll.n("Field node doesn't have a value", null);
                                            return null;
                                        }
                                        if (arrayList2.get(i2) instanceof d2) {
                                            i2VarB = b((d2) arrayList2.get(i2), arrayList7);
                                            if (ds5Var2.c() == q0z.j) {
                                                this.g--;
                                                arrayList5 = new ArrayList(2);
                                                ecwVar = i2VarB.b;
                                                if (linkedList.isEmpty()) {
                                                    yll.n("Bug in parser; tried to get current path when at root", null);
                                                    return null;
                                                }
                                                linkedList2 = linkedList;
                                                i5 = 0;
                                                ts5 ts5Var3 = new ts5(ecwVar, new vnx(new nqp(linkedList2.descendingIterator()), true), 0);
                                                acw acwVar3 = new acw(i2VarB.b, Collections.singletonList(i2VarB));
                                                arrayList5.add(ts5Var3);
                                                arrayList5.add(acwVar3);
                                                i2VarB = sq5.Q(arrayList5);
                                            } else {
                                                linkedList2 = linkedList;
                                                i5 = 0;
                                            }
                                            if (i7 < arrayList6.size() - 1) {
                                                while (true) {
                                                    i7++;
                                                    if (i7 >= arrayList6.size()) {
                                                        if (arrayList6.get(i7) instanceof as5) {
                                                            if (arrayList6.get(i7) instanceof js5) {
                                                            }
                                                            i7--;
                                                            break;
                                                        }
                                                        i2VarB = i2VarB.P(i2VarB.b.a(Collections.singletonList(((as5) arrayList6.get(i7)).c())));
                                                        break;
                                                    }
                                                    break;
                                                    break;
                                                }
                                            }
                                            linkedList2.pop();
                                            str = nqpVar.a;
                                            nqpVar2 = nqpVar.b;
                                            if (nqpVar2 == null) {
                                                i2Var2 = (i2) map.get(str);
                                                if (i2Var2 != null) {
                                                    if (et5Var2 == et5.JSON) {
                                                        StringBuilder sbU3 = u.u("JSON does not allow duplicate fields: '", str, "' was already seen at ");
                                                        sbU3.append(i2Var2.b.b());
                                                        throw a(sbU3.toString(), null);
                                                    }
                                                    i2VarB = i2VarB.f(i2Var2);
                                                }
                                                map.put(str, i2VarB);
                                            } else {
                                                if (et5Var2 == et5.JSON) {
                                                    yll.n("somehow got multi-element path in JSON mode", null);
                                                    return null;
                                                }
                                                arrayList4 = new ArrayList();
                                                str2 = nqpVar2.a;
                                                nqpVar3 = nqpVar2.b;
                                                while (str2 != null) {
                                                    arrayList4.add(str2);
                                                    if (nqpVar3 == null) {
                                                        break;
                                                        break;
                                                    }
                                                    str2 = nqpVar3.a;
                                                    nqpVar3 = nqpVar3.b;
                                                }
                                                listIterator = arrayList4.listIterator(arrayList4.size());
                                                list = null;
                                                ccwVar = new ccw(i2VarB.b.i(null), Collections.singletonMap((String) listIterator.previous(), i2VarB));
                                                while (listIterator.hasPrevious()) {
                                                    ccwVar = new ccw(i2VarB.b.i(list), Collections.singletonMap(listIterator.previous(), ccwVar));
                                                    list = null;
                                                }
                                                i2Var = (i2) map.get(str);
                                                if (i2Var != null) {
                                                    ccwVar = ccwVar.N(i2Var);
                                                }
                                                map.put(str, ccwVar);
                                            }
                                            i8 = i5;
                                            break;
                                        }
                                        i2++;
                                        linkedList = linkedList;
                                    }
                                } else {
                                    i++;
                                    linkedList = linkedList;
                                    ds5Var = ds5Var;
                                }
                            }
                        } else {
                            arrayList7 = arrayList7;
                            i5 = 0;
                        }
                    }
                    i7++;
                    arrayList7 = arrayList7;
                    r6 = 0;
                    i6 = 1;
                }
                i2VarQ = new ccw(ecwVarJ, map);
            } else if (d2Var instanceof zr5) {
                this.g = i4 + 1;
                ecw ecwVarJ2 = ((ecw) ns5Var).j(this.a);
                ArrayList arrayList8 = new ArrayList();
                ArrayList arrayList9 = new ArrayList();
                boolean z3 = false;
                i2 i2VarB2 = null;
                for (c2 c2Var3 : ((zr5) d2Var).a) {
                    if (c2Var3 instanceof as5) {
                        arrayList9.add(((as5) c2Var3).c());
                    } else {
                        if (c2Var3 instanceof js5) {
                            lxy lxyVar6 = ((js5) c2Var3).a;
                            lxy lxyVar7 = q0z.a;
                            if (lxyVar6 instanceof l0z) {
                                this.a++;
                                if (z3 && i2VarB2 == null) {
                                    arrayList9.clear();
                                } else if (i2VarB2 != null) {
                                    arrayList8.add(i2VarB2.P(i2VarB2.b.a(new ArrayList(arrayList9))));
                                    arrayList9.clear();
                                    i2VarB2 = null;
                                }
                                z3 = true;
                            }
                        }
                        if (c2Var3 instanceof d2) {
                            if (i2VarB2 != null) {
                                arrayList8.add(i2VarB2.P(i2VarB2.b.a(new ArrayList(arrayList9))));
                                arrayList9.clear();
                            }
                            i2VarB2 = b((d2) c2Var3, arrayList9);
                        }
                    }
                    z3 = false;
                }
                if (i2VarB2 != null) {
                    arrayList8.add(i2VarB2.P(i2VarB2.b.a(new ArrayList(arrayList9))));
                }
                this.g--;
                i2VarQ = new acw(ecwVarJ2, arrayList8, s9t.b(arrayList8));
            } else {
                if (!(d2Var instanceof cs5)) {
                    throw a("Expecting a value but got wrong node type: " + d2Var.getClass(), null);
                }
                ArrayList<c2> arrayList10 = ((cs5) d2Var).a;
                if (et5Var2 == et5.JSON) {
                    yll.n("Found a concatenation node in JSON", null);
                    return null;
                }
                ArrayList arrayList11 = new ArrayList(arrayList10.size());
                for (c2 c2Var4 : arrayList10) {
                    if (c2Var4 instanceof d2) {
                        arrayList11.add(b((d2) c2Var4, null));
                    }
                }
                i2VarQ = sq5.Q(arrayList11);
            }
        }
        if (arrayList != null && !arrayList.isEmpty()) {
            ecw ecwVarI = i2VarQ.b;
            ArrayList arrayList12 = new ArrayList(arrayList);
            List list2 = ecwVarI.g;
            if (!rr5.a(arrayList12, list2)) {
                if (list2 == null) {
                    ecwVarI = ecwVarI.i(arrayList12);
                } else {
                    ArrayList arrayList13 = new ArrayList(list2.size() + arrayList12.size());
                    arrayList13.addAll(arrayList12);
                    arrayList13.addAll(list2);
                    ecwVarI = ecwVarI.i(arrayList13);
                }
            }
            i2VarQ = i2VarQ.P(ecwVarI);
            arrayList.clear();
        }
        if (this.g == i4) {
            return i2VarQ;
        }
        yll.n("Bug in config parser: unbalanced array count", null);
        return null;
    }
}
