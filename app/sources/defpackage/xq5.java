package defpackage;

import com.typesafe.config.ConfigException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Stack;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class xq5 {
    public final i0z c;
    public final et5 d;
    public final ns5 e;
    public int a = 1;
    public final Stack b = new Stack();
    public int f = 0;

    public xq5(et5 et5Var, ns5 ns5Var, i0z i0zVar) {
        this.c = i0zVar;
        this.d = et5Var;
        this.e = ns5Var;
    }

    public static String b(String str, String str2, boolean z) {
        if (str.equals(q0z.b.toString())) {
            return str2;
        }
        String strJ = u.j(str2, " (if you intended ", str, " to be part of a key or string value, try enclosing the key or value in double quotes");
        return z ? strJ.concat(", or you may be able to rename the file .properties rather than .conf)") : strJ.concat(")");
    }

    public static boolean e(lxy lxyVar) {
        lxy lxyVar2 = q0z.a;
        if (!(lxyVar instanceof o0z)) {
            return false;
        }
        String strA = q0z.a(lxyVar);
        for (int i = 0; i < strA.length(); i++) {
            if (!rr5.c(strA.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public final String a(String str, String str2) {
        return b(str, str2, this.f > 0);
    }

    public final boolean c(ArrayList arrayList) {
        boolean z = false;
        if (this.d == et5.JSON) {
            lxy lxyVarG = g(arrayList);
            if (lxyVarG == q0z.c) {
                arrayList.add(new js5(lxyVarG));
                return true;
            }
            l(lxyVarG);
            return false;
        }
        lxy lxyVarF = f();
        while (true) {
            lxy lxyVar = q0z.a;
            if (!(lxyVarF instanceof k0z) && !e(lxyVarF)) {
                if (!(lxyVarF instanceof j0z)) {
                    if (!(lxyVarF instanceof l0z)) {
                        break;
                    }
                    this.a++;
                    arrayList.add(new js5(lxyVarF));
                    z = true;
                } else {
                    arrayList.add(new as5((j0z) lxyVarF));
                }
            } else {
                arrayList.add(new js5(lxyVarF));
            }
            lxyVarF = f();
        }
        if (lxyVarF == q0z.c) {
            arrayList.add(new js5(lxyVarF));
            return true;
        }
        l(lxyVarF);
        return z;
    }

    public final d2 d(ArrayList arrayList) {
        d2 d2Var = null;
        if (this.d == et5.JSON) {
            return null;
        }
        ArrayList<c2> arrayList2 = new ArrayList();
        lxy lxyVarG = g(arrayList);
        int i = 0;
        while (true) {
            lxy lxyVar = q0z.a;
            if (!(lxyVarG instanceof k0z)) {
                if (!(lxyVarG instanceof p0z) && !(lxyVarG instanceof o0z) && !(lxyVarG instanceof n0z) && lxyVarG != q0z.f && lxyVarG != q0z.h) {
                    break;
                }
                i++;
                arrayList2.add(k(lxyVarG));
                lxyVarG = f();
            } else {
                arrayList2.add(new js5(lxyVarG));
                lxyVarG = f();
            }
        }
        l(lxyVarG);
        if (i >= 2) {
            for (int size = arrayList2.size() - 1; size >= 0 && (arrayList2.get(size) instanceof js5); size--) {
                l(((js5) arrayList2.get(size)).a);
                arrayList2.remove(size);
            }
            return new cs5(arrayList2);
        }
        for (c2 c2Var : arrayList2) {
            if (c2Var instanceof d2) {
                d2Var = (d2) c2Var;
            } else if (d2Var == null) {
                arrayList.add(c2Var);
            } else {
                l((lxy) new ArrayList(c2Var.b()).get(0));
            }
        }
        return d2Var;
    }

    public final lxy f() {
        Stack stack = this.b;
        lxy lxyVar = stack.isEmpty() ? (lxy) this.c.next() : (lxy) stack.pop();
        if (this.d == et5.JSON) {
            lxy lxyVar2 = q0z.a;
            if ((lxyVar instanceof o0z) && !e(lxyVar)) {
                throw h("Token not allowed in valid JSON: '" + q0z.a(lxyVar) + "'");
            }
            if (lxyVar instanceof n0z) {
                throw h("Substitutions (${} syntax) not allowed in JSON");
            }
        }
        return lxyVar;
    }

    public final lxy g(ArrayList arrayList) {
        lxy lxyVarF;
        while (true) {
            lxyVarF = f();
            lxy lxyVar = q0z.a;
            if (!(lxyVarF instanceof k0z) && !(lxyVarF instanceof l0z) && !e(lxyVarF)) {
                if (!(lxyVarF instanceof j0z)) {
                    break;
                }
                arrayList.add(new as5((j0z) lxyVarF));
            } else {
                arrayList.add(new js5(lxyVarF));
                if (lxyVarF instanceof l0z) {
                    this.a = lxyVarF.b() + 1;
                }
            }
        }
        int iB = lxyVarF.b();
        if (iB >= 0) {
            this.a = iB;
        }
        return lxyVarF;
    }

    public final ConfigException.Parse h(String str) {
        return new ConfigException.Parse(((ecw) this.e).j(this.a), str, null);
    }

    public final es5 i(ArrayList arrayList, boolean z) {
        sr5 sr5Var;
        lxy lxyVarG = g(arrayList);
        lxy lxyVar = q0z.a;
        if (!(lxyVarG instanceof o0z)) {
            if (q0z.c(lxyVarG, ht5.STRING)) {
                arrayList.add(new is5(lxyVarG));
                return new es5(arrayList, sr5.HEURISTIC, z);
            }
            throw h("include keyword is not followed by a quoted string, but by: " + lxyVarG);
        }
        String strA = q0z.a(lxyVarG);
        String str = "url(";
        if (strA.startsWith("url(")) {
            sr5Var = sr5.URL;
        } else {
            str = "file(";
            if (strA.startsWith("file(")) {
                sr5Var = sr5.FILE;
            } else {
                str = "classpath(";
                if (!strA.startsWith("classpath(")) {
                    throw h("expecting include parameter to be quoted filename, file(), classpath(), or url(). No spaces are allowed before the open paren. Not expecting: " + lxyVarG);
                }
                sr5Var = sr5.CLASSPATH;
            }
        }
        String strReplaceFirst = strA.replaceFirst("[^(]*\\(", "");
        if (strReplaceFirst.length() > 0) {
            l(new o0z(lxyVarG.d(), strReplaceFirst));
        }
        arrayList.add(new js5(lxyVarG));
        lxy lxyVarG2 = g(arrayList);
        if (!q0z.c(lxyVarG2, ht5.STRING)) {
            throw h("expecting include " + str + ") parameter to be a quoted string, rather than: " + lxyVarG2);
        }
        arrayList.add(new is5(lxyVarG2));
        lxy lxyVarG3 = g(arrayList);
        if (!(lxyVarG3 instanceof o0z) || !q0z.a(lxyVarG3).startsWith(")")) {
            throw h("expecting a close parentheses ')' here, not: " + lxyVarG3);
        }
        String strSubstring = q0z.a(lxyVarG3).substring(1);
        if (strSubstring.length() > 0) {
            l(new o0z(lxyVarG3.d(), strSubstring));
        }
        return new es5(arrayList, sr5Var, z);
    }

    /* JADX WARN: Code duplicated, block: B:82:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:83:0x01da  */
    /* JADX WARN: Code duplicated, block: B:86:0x01e1  */
    public final fs5 j(boolean z) {
        et5 et5Var;
        gs5 gs5Var;
        boolean z2;
        d2 d2VarD;
        boolean z3;
        d2 d2VarK;
        es5 es5VarI;
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        if (z) {
            arrayList.add(new js5(q0z.f));
        }
        boolean z4 = false;
        boolean z5 = false;
        while (true) {
            lxy lxyVarG = g(arrayList);
            lxy lxyVar = q0z.g;
            et5 et5Var2 = this.d;
            if (lxyVarG != lxyVar) {
                if (lxyVarG == q0z.b && !z) {
                    l(lxyVarG);
                    break;
                }
                et5 et5Var3 = et5.JSON;
                if (et5Var2 != et5Var3 && (lxyVarG instanceof o0z) && q0z.a(lxyVarG).equals("include")) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(new js5(lxyVarG));
                    lxy lxyVarG2 = g(arrayList2);
                    if (lxyVarG2 instanceof o0z) {
                        String strA = q0z.a(lxyVarG2);
                        if (strA.startsWith("required(")) {
                            String strReplaceFirst = strA.replaceFirst("required\\(", "");
                            if (strReplaceFirst.length() > 0) {
                                l(new o0z(lxyVarG2.d(), strReplaceFirst));
                            }
                            arrayList2.add(new js5(lxyVarG2));
                            es5VarI = i(arrayList2, true);
                            lxy lxyVarG3 = g(arrayList2);
                            if (!(lxyVarG3 instanceof o0z) || !q0z.a(lxyVarG3).equals(")")) {
                                throw h("expecting a close parentheses ')' here, not: " + lxyVarG3);
                            }
                        } else {
                            l(lxyVarG2);
                            es5VarI = i(arrayList2, false);
                        }
                    } else {
                        l(lxyVarG2);
                        es5VarI = i(arrayList2, false);
                    }
                    arrayList.add(es5VarI);
                } else {
                    ArrayList arrayList3 = new ArrayList();
                    ns5 ns5Var = this.e;
                    if (et5Var2 != et5Var3) {
                        ArrayList arrayList4 = new ArrayList();
                        while (true) {
                            lxy lxyVar2 = q0z.a;
                            if (!(lxyVarG instanceof p0z) && !(lxyVarG instanceof o0z)) {
                                break;
                            }
                            arrayList4.add(lxyVarG);
                            lxyVarG = f();
                        }
                        if (arrayList4.isEmpty()) {
                            throw h("expecting a close parentheses ')' here, not: " + lxyVarG);
                        }
                        l(lxyVarG);
                        Iterator it = arrayList4.iterator();
                        ecw ecwVarJ = ((ecw) ns5Var).j(this.a);
                        ecw ecwVar = urp.a;
                        et5Var = et5.CONF;
                        ArrayList arrayList5 = new ArrayList();
                        gs5Var = new gs5(urp.d(it, ecwVarJ, null, arrayList5, et5Var), arrayList5);
                    } else {
                        if (!q0z.c(lxyVarG, ht5.STRING)) {
                            throw h("Expecting close brace } or a field name here, got " + lxyVarG);
                        }
                        Iterator it2 = Collections.singletonList(lxyVarG).iterator();
                        ecw ecwVarJ2 = ((ecw) ns5Var).j(this.a);
                        ecw ecwVar2 = urp.a;
                        et5Var = et5.CONF;
                        ArrayList arrayList6 = new ArrayList();
                        gs5Var = new gs5(urp.d(it2, ecwVarJ2, null, arrayList6, et5Var), arrayList6);
                    }
                    arrayList3.add(gs5Var);
                    lxy lxyVarG4 = g(arrayList3);
                    if (et5Var2 == et5Var && lxyVarG4 == q0z.f) {
                        d2VarK = k(lxyVarG4);
                        z3 = false;
                    } else if (et5Var2 == et5.JSON) {
                        if (lxyVarG4 != q0z.e) {
                            throw h(a(lxyVarG4.toString(), "Key '" + gs5Var.a() + "' may not be followed by token: " + lxyVarG4));
                        }
                        arrayList3.add(new js5(lxyVarG4));
                        if (lxyVarG4 == q0z.d) {
                            this.f++;
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        d2VarD = d(arrayList3);
                        if (d2VarD == null) {
                            d2VarD = k(g(arrayList3));
                        }
                        d2 d2Var = d2VarD;
                        z3 = z2;
                        d2VarK = d2Var;
                    } else {
                        if (lxyVarG4 != q0z.e && lxyVarG4 != q0z.d && lxyVarG4 != q0z.j) {
                            throw h(a(lxyVarG4.toString(), "Key '" + gs5Var.a() + "' may not be followed by token: " + lxyVarG4));
                        }
                        arrayList3.add(new js5(lxyVarG4));
                        if (lxyVarG4 == q0z.d) {
                            this.f++;
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        d2VarD = d(arrayList3);
                        if (d2VarD == null) {
                            d2VarD = k(g(arrayList3));
                        }
                        d2 d2Var2 = d2VarD;
                        z3 = z2;
                        d2VarK = d2Var2;
                    }
                    arrayList3.add(d2VarK);
                    if (z3) {
                        this.f--;
                    }
                    nqp nqpVar = gs5Var.a;
                    String str = nqpVar.a;
                    if (nqpVar.b == null) {
                        if (((Boolean) map.get(str)) != null && et5Var2 == et5.JSON) {
                            throw h("JSON does not allow duplicate fields: '" + str + "' was already seen");
                        }
                        map.put(str, Boolean.TRUE);
                    } else {
                        if (et5Var2 == et5.JSON) {
                            yll.n("somehow got multi-element path in JSON mode", null);
                            return null;
                        }
                        map.put(str, Boolean.TRUE);
                    }
                    arrayList.add(new ds5(arrayList3));
                    z5 = z3;
                }
                if (!c(arrayList)) {
                    lxy lxyVarG5 = g(arrayList);
                    if (lxyVarG5 == q0z.g) {
                        if (!z) {
                            throw h(b(lxyVarG5.toString(), "unbalanced close brace '}' with no open brace", z5));
                        }
                        arrayList.add(new js5(lxyVarG5));
                        break;
                    }
                    if (z) {
                        throw h(b(lxyVarG5.toString(), "Expecting close brace } or a comma, got " + lxyVarG5, z5));
                    }
                    if (lxyVarG5 == q0z.b) {
                        l(lxyVarG5);
                        break;
                    }
                    throw h(b(lxyVarG5.toString(), "Expecting end of input or a comma, got " + lxyVarG5, z5));
                }
                z4 = true;
            } else {
                if (et5Var2 == et5.JSON && z4) {
                    throw h(a(lxyVarG.toString(), "expecting a field name after a comma, got a close brace } instead"));
                }
                if (!z) {
                    throw h(a(lxyVarG.toString(), "unbalanced close brace '}' with no open brace"));
                }
                arrayList.add(new js5(lxyVar));
                break;
            }
        }
        return new fs5(arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:67:0x013b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:68:0x013c  */
    public final d2 k(lxy lxyVar) {
        d2 is5Var;
        d2 d2VarJ;
        int i = this.f;
        lxy lxyVar2 = q0z.a;
        if (!(lxyVar instanceof p0z) && !(lxyVar instanceof o0z) && !(lxyVar instanceof n0z)) {
            lxy lxyVar3 = q0z.f;
            if (lxyVar == lxyVar3) {
                d2VarJ = j(true);
            } else {
                lxy lxyVar4 = q0z.h;
                if (lxyVar != lxyVar4) {
                    throw h(a(lxyVar.toString(), "Expecting a value but got wrong token: " + lxyVar));
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(new js5(lxyVar4));
                d2 d2VarD = d(arrayList);
                if (d2VarD != null) {
                    arrayList.add(d2VarD);
                } else {
                    lxy lxyVarG = g(arrayList);
                    if (lxyVarG == q0z.i) {
                        arrayList.add(new js5(lxyVarG));
                        is5Var = new zr5(arrayList);
                    } else {
                        if (!(lxyVarG instanceof p0z) && lxyVarG != lxyVar3 && lxyVarG != lxyVar4 && !(lxyVarG instanceof o0z) && !(lxyVarG instanceof n0z)) {
                            throw h("List should have ] or a first element after the open [, instead had token: " + lxyVarG + " (if you want " + lxyVarG + " to be part of a string value, then double-quote it)");
                        }
                        arrayList.add(k(lxyVarG));
                    }
                }
                while (c(arrayList)) {
                    d2 d2VarD2 = d(arrayList);
                    if (d2VarD2 != null) {
                        arrayList.add(d2VarD2);
                    } else {
                        lxy lxyVarG2 = g(arrayList);
                        if ((lxyVarG2 instanceof p0z) || lxyVarG2 == q0z.f || lxyVarG2 == q0z.h || (lxyVarG2 instanceof o0z) || (lxyVarG2 instanceof n0z)) {
                            arrayList.add(k(lxyVarG2));
                        } else {
                            if (this.d == et5.JSON || lxyVarG2 != q0z.i) {
                                throw h("List should have had new element after a comma, instead had token: " + lxyVarG2 + " (if you want the comma or " + lxyVarG2 + " to be part of a string value, then double-quote it)");
                            }
                            l(lxyVarG2);
                        }
                    }
                }
                lxy lxyVarG3 = g(arrayList);
                if (lxyVarG3 != q0z.i) {
                    throw h("List should have ended with ] or had a comma, instead had token: " + lxyVarG3 + " (if you want " + lxyVarG3 + " to be part of a string value, then double-quote it)");
                }
                arrayList.add(new js5(lxyVarG3));
                is5Var = new zr5(arrayList);
            }
            if (this.f == i) {
                return d2VarJ;
            }
            yll.n("Bug in config parser: unbalanced equals count", null);
            return null;
        }
        is5Var = new is5(lxyVar);
        d2VarJ = is5Var;
        if (this.f == i) {
            return d2VarJ;
        }
        yll.n("Bug in config parser: unbalanced equals count", null);
        return null;
    }

    public final void l(lxy lxyVar) {
        this.b.push(lxyVar);
    }
}
