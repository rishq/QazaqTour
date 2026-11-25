package defpackage;

import ch.qos.logback.core.CoreConstants;
import com.typesafe.config.ConfigException;
import io.netty.util.internal.StringUtil;
import java.io.IOException;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class i0z implements Iterator {
    public final ecw b;
    public final Reader c;
    public final LinkedList d = new LinkedList();
    public int e = 1;
    public ecw f;
    public final LinkedList g;
    public final bur h;
    public final boolean i;

    public i0z(ns5 ns5Var, Reader reader, boolean z) {
        ecw ecwVar = (ecw) ns5Var;
        this.b = ecwVar;
        this.c = reader;
        this.i = z;
        this.f = ecwVar.j(1);
        LinkedList linkedList = new LinkedList();
        this.g = linkedList;
        linkedList.add(q0z.a);
        this.h = new bur();
    }

    public static h0z b(ecw ecwVar, String str, String str2, boolean z, Throwable th) {
        lxy lxyVar = q0z.a;
        return new h0z(new m0z(ecwVar, str, str2, z, th));
    }

    public final int a() {
        LinkedList linkedList = this.d;
        if (!linkedList.isEmpty()) {
            return ((Integer) linkedList.pop()).intValue();
        }
        try {
            return this.c.read();
        } catch (IOException e) {
            throw new ConfigException.IO(this.b, "read error: " + e.getMessage(), e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r15v8, types: [int] */
    /* JADX WARN: Type inference failed for: r19v0, types: [i0z] */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12, types: [int] */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [int] */
    /* JADX WARN: Type inference failed for: r8v7 */
    public final lxy c(bur burVar) throws h0z {
        int iA;
        lxy p0zVar;
        ?? r8;
        boolean z;
        boolean z2;
        int iA2;
        while (true) {
            iA = a();
            if (iA == -1) {
                iA = -1;
                break;
            }
            if (iA == 10 || !rr5.c(iA)) {
                break;
            }
            burVar.b.appendCodePoint(iA);
        }
        if (iA == -1) {
            return q0z.b;
        }
        ecw ecwVar = this.b;
        if (iA == 10) {
            ecw ecwVar2 = this.f;
            lxy lxyVar = q0z.a;
            l0z l0zVar = new l0z(oxy.NEWLINE, ecwVar2, null, null);
            int i = this.e + 1;
            this.e = i;
            this.f = ecwVar.j(i);
            return l0zVar;
        }
        boolean z3 = false;
        if (e(iA)) {
            if (iA != 47) {
                z2 = false;
            } else {
                if (a() != 47) {
                    yll.n("called pullComment but // not seen", null);
                    return null;
                }
                z2 = true;
            }
            StringBuilder sb = new StringBuilder();
            while (true) {
                iA2 = a();
                if (iA2 == -1 || iA2 == 10) {
                    break;
                }
                sb.appendCodePoint(iA2);
            }
            d(iA2);
            ecw ecwVar3 = this.f;
            if (z2) {
                String string = sb.toString();
                lxy lxyVar2 = q0z.a;
                return new j0z(ecwVar3, string, (byte) 0);
            }
            String string2 = sb.toString();
            lxy lxyVar3 = q0z.a;
            return new j0z(ecwVar3, string2, (byte) 1);
        }
        int i2 = 4;
        if (iA == 34) {
            StringBuilder sb2 = new StringBuilder();
            StringBuilder sb3 = new StringBuilder();
            sb3.appendCodePoint(34);
            while (true) {
                int iA3 = a();
                if (iA3 == -1) {
                    throw b(this.f, "", "End of input but string quote was still open", z3, null);
                }
                if (iA3 == 92) {
                    int iA4 = a();
                    if (iA4 == -1) {
                        throw b(this.f, "", "End of input but backslash in string had nothing after it", z3, null);
                    }
                    sb3.appendCodePoint(92);
                    sb3.appendCodePoint(iA4);
                    if (iA4 == 34) {
                        sb2.append('\"');
                    } else if (iA4 == 47) {
                        sb2.append('/');
                    } else if (iA4 == 92) {
                        sb2.append(CoreConstants.ESCAPE_CHAR);
                    } else if (iA4 == 98) {
                        sb2.append('\b');
                    } else if (iA4 == 102) {
                        sb2.append('\f');
                    } else if (iA4 == 110) {
                        sb2.append('\n');
                    } else if (iA4 == 114) {
                        sb2.append(StringUtil.CARRIAGE_RETURN);
                    } else if (iA4 == 116) {
                        sb2.append('\t');
                    } else {
                        if (iA4 != 117) {
                            throw b(this.f, iyi.n(iA4), d6e.B("backslash followed by '", iyi.n(iA4), "', this is not a valid escape sequence (quoted strings use JSON escaping, so use double-backslash \\\\ for literal backslash)"), z3, null);
                        }
                        char[] cArr = new char[i2];
                        for (?? r15 = z3; r15 < i2; r15++) {
                            int iA5 = a();
                            if (iA5 == -1) {
                                throw b(this.f, "", "End of input but expecting 4 hex digits for \\uXXXX escape", z3, null);
                            }
                            cArr[r15] = (char) iA5;
                            i2 = 4;
                        }
                        String str = new String(cArr);
                        sb3.append(cArr);
                        try {
                            sb2.appendCodePoint(Integer.parseInt(str, 16));
                        } catch (NumberFormatException e) {
                            throw b(this.f, str, d6e.B("Malformed hex digits after \\u escape in string: '", str, "'"), z3, e);
                        }
                    }
                    i2 = 4;
                } else {
                    if (iA3 == 34) {
                        sb3.appendCodePoint(iA3);
                        if (sb2.length() == 0) {
                            int iA6 = a();
                            if (iA6 == 34) {
                                sb3.appendCodePoint(iA6);
                                ?? r9 = z3;
                                while (true) {
                                    int iA7 = a();
                                    if (iA7 == 34) {
                                        r8 = r9 + 1;
                                    } else {
                                        if (r9 >= 3) {
                                            sb2.setLength(sb2.length() - 3);
                                            d(iA7);
                                            break;
                                        }
                                        if (iA7 == -1) {
                                            throw b(this.f, "", "End of input but triple-quoted string was still open", z3, null);
                                        }
                                        if (iA7 == 10) {
                                            int i3 = this.e + 1;
                                            this.e = i3;
                                            this.f = ecwVar.j(i3);
                                        }
                                        r8 = z3;
                                    }
                                    sb2.appendCodePoint(iA7);
                                    sb3.appendCodePoint(iA7);
                                    r9 = r8;
                                }
                            } else {
                                d(iA6);
                            }
                        }
                        ecw ecwVar4 = this.f;
                        String string3 = sb2.toString();
                        String string4 = sb3.toString();
                        lxy lxyVar4 = q0z.a;
                        p0zVar = new p0z(new bt5(ecwVar4, string3), string4);
                        break;
                    }
                    i2 = 4;
                    if (iA3 >= 0 && iA3 <= 31) {
                        throw b(this.f, iyi.n(iA3), "JSON does not allow unescaped " + iyi.n(iA3) + " in quoted strings, use a backslash escape", false, null);
                    }
                    z3 = false;
                    sb2.appendCodePoint(iA3);
                    sb3.appendCodePoint(iA3);
                }
            }
        } else if (iA == 36) {
            ecw ecwVar5 = this.f;
            int iA8 = a();
            if (iA8 != 123) {
                throw b(this.f, iyi.n(iA8), "'$' not followed by {, '" + iyi.n(iA8) + "' not allowed after '$'", true, null);
            }
            int iA9 = a();
            if (iA9 == 63) {
                z = true;
            } else {
                d(iA9);
                z = false;
            }
            bur burVar2 = new bur();
            ArrayList arrayList = new ArrayList();
            while (true) {
                lxy lxyVarC = c(burVar2);
                if (lxyVarC == q0z.g) {
                    p0zVar = new n0z(ecwVar5, z, arrayList);
                    break;
                }
                if (lxyVarC == q0z.b) {
                    throw b(ecwVar5, "", "Substitution ${ was not closed with a }", false, null);
                }
                lxy lxyVarA = burVar2.a(lxyVarC, ecwVar5, this.e);
                if (lxyVarA != null) {
                    arrayList.add(lxyVarA);
                }
                arrayList.add(lxyVarC);
            }
        } else if (iA == 58) {
            p0zVar = q0z.e;
        } else if (iA == 61) {
            p0zVar = q0z.d;
        } else if (iA == 91) {
            p0zVar = q0z.h;
        } else if (iA == 93) {
            p0zVar = q0z.i;
        } else if (iA == 123) {
            p0zVar = q0z.f;
        } else if (iA == 125) {
            p0zVar = q0z.g;
        } else if (iA != 43) {
            p0zVar = iA != 44 ? null : q0z.c;
        } else {
            int iA10 = a();
            if (iA10 != 61) {
                throw b(this.f, iyi.n(iA10), "'+' not followed by =, '" + iyi.n(iA10) + "' not allowed after '+'", true, null);
            }
            p0zVar = q0z.j;
        }
        if (p0zVar != null) {
            return p0zVar;
        }
        if ("0123456789-".indexOf(iA) < 0) {
            if ("$\"{}[]:=,+#`^?!@*&\\".indexOf(iA) >= 0) {
                throw b(this.f, iyi.n(iA), "Reserved character '" + iyi.n(iA) + "' is not allowed outside quotes", true, null);
            }
            d(iA);
            ecw ecwVar6 = this.f;
            StringBuilder sb4 = new StringBuilder();
            int iA11 = a();
            while (iA11 != -1 && "$\"{}[]:=,+#`^?!@*&\\".indexOf(iA11) < 0 && !rr5.c(iA11) && !e(iA11)) {
                sb4.appendCodePoint(iA11);
                if (sb4.length() == 4) {
                    String string5 = sb4.toString();
                    if (string5.equals("true")) {
                        lxy lxyVar5 = q0z.a;
                        return new p0z(new oq5(ecwVar6, true), "true");
                    }
                    if (string5.equals("null")) {
                        lxy lxyVar6 = q0z.a;
                        return new p0z(new ks5(ecwVar6), "null");
                    }
                } else if (sb4.length() == 5 && sb4.toString().equals("false")) {
                    lxy lxyVar7 = q0z.a;
                    return new p0z(new oq5(ecwVar6, false), "false");
                }
                iA11 = a();
            }
            d(iA11);
            String string6 = sb4.toString();
            lxy lxyVar8 = q0z.a;
            return new o0z(ecwVar6, string6);
        }
        StringBuilder sb5 = new StringBuilder();
        sb5.appendCodePoint(iA);
        int iA12 = a();
        boolean z4 = z3;
        while (iA12 != -1 && "0123456789eE+-.".indexOf(iA12) >= 0) {
            if (iA12 == 46 || iA12 == 101 || iA12 == 69) {
                z4 = true;
            }
            sb5.appendCodePoint(iA12);
            iA12 = a();
        }
        d(iA12);
        String string7 = sb5.toString();
        ecw ecwVar7 = this.f;
        try {
            if (!z4) {
                long j = Long.parseLong(string7);
                lxy lxyVar9 = q0z.a;
                return new p0z((j > 2147483647L || j < -2147483648L) ? new vr5(ecwVar7, j, string7) : new tr5(ecwVar7, (int) j, string7), string7);
            }
            double d = Double.parseDouble(string7);
            lxy lxyVar10 = q0z.a;
            long j2 = (long) d;
            return new p0z(j2 == d ? (j2 > 2147483647L || j2 < -2147483648L) ? new vr5(ecwVar7, j2, string7) : new tr5(ecwVar7, (int) j2, string7) : new yq5(ecwVar7, d, string7), string7);
        } catch (NumberFormatException unused) {
            for (char c : string7.toCharArray()) {
                if ("$\"{}[]:=,+#`^?!@*&\\".indexOf(c) >= 0) {
                    throw b(this.f, iyi.n(c), "Reserved character '" + iyi.n(c) + "' is not allowed outside quotes", true, null);
                }
            }
            ecw ecwVar8 = this.f;
            lxy lxyVar11 = q0z.a;
            return new o0z(ecwVar8, string7);
        }
    }

    public final void d(int i) {
        LinkedList linkedList = this.d;
        if (linkedList.size() <= 2) {
            linkedList.push(Integer.valueOf(i));
        } else {
            yll.n("bug: putBack() three times, undesirable look-ahead", null);
        }
    }

    public final boolean e(int i) {
        if (i != -1 && this.i) {
            if (i == 35) {
                return true;
            }
            if (i == 47) {
                int iA = a();
                d(iA);
                if (iA == 47) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.g.isEmpty();
    }

    @Override // java.util.Iterator
    public final Object next() {
        LinkedList linkedList = this.g;
        lxy lxyVar = (lxy) linkedList.remove();
        if (linkedList.isEmpty() && lxyVar != q0z.b) {
            try {
                bur burVar = this.h;
                lxy lxyVarC = c(burVar);
                lxy lxyVarA = burVar.a(lxyVarC, this.b, this.e);
                if (lxyVarA != null) {
                    linkedList.add(lxyVarA);
                }
                linkedList.add(lxyVarC);
            } catch (h0z e) {
                linkedList.add(e.b);
            }
            if (linkedList.isEmpty()) {
                yll.n("bug: tokens queue should not be empty here", null);
                return null;
            }
        }
        return lxyVar;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Does not make sense to remove items from token stream");
    }
}
