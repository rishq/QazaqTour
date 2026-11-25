package defpackage;

import io.ktor.util.date.GMTDateParser;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class ytw implements wtw, la2, vb2, yuw, tgg {
    public final vtw a;
    public final ud5 b;
    public final ConcurrentHashMap c;
    public final ConcurrentLinkedQueue d;
    public final ConcurrentLinkedQueue e;
    public final buw f;

    public ytw(vtw vtwVar, xp30 xp30Var, ri6 ri6Var, suw suwVar, ud5 ud5Var) {
        vtw vtwVarM;
        xp30Var.getClass();
        suwVar.getClass();
        this.a = vtwVar;
        this.b = ud5Var;
        this.c = new ConcurrentHashMap();
        this.d = new ConcurrentLinkedQueue();
        this.e = new ConcurrentLinkedQueue();
        mt2 mt2VarA = (ri6Var == null || (vtwVarM = vtw.m(ri6Var)) == null || (mt2VarA = vtwVarM.a()) == null) ? mt2.g : mt2VarA;
        mt2VarA.getClass();
        String str = mt2VarA.b;
        String str2 = mt2VarA.a;
        str2.getClass();
        ta20.Q(str2);
        str.getClass();
        ta20.Q(str);
        mt2VarA.c.getClass();
        mt2VarA.d.getClass();
        mt2 mt2VarA2 = vtwVar.a();
        mt2VarA2.getClass();
        this.f = new buw(mt2VarA2);
    }

    @Override // defpackage.wtw
    public final void A(String str, Long l, y7a y7aVar) {
        str.getClass();
        ld5 ld5Var = new ld5((byte) 0);
        y7aVar.invoke(ld5Var);
        long jLongValue = l.longValue();
        ConcurrentLinkedQueue concurrentLinkedQueue = this.d;
        if (concurrentLinkedQueue.size() < this.b.d) {
            concurrentLinkedQueue.add(new kuw(str, jLongValue, ld5Var));
        }
        this.a.n(str, ((lb1) ld5Var.b).j(), jLongValue);
    }

    @Override // defpackage.vb2
    public final void B(String str, List list) {
        str.getClass();
        list.getClass();
        this.a.g(iwg.a(ra2.BOOLEAN_ARRAY, str), list);
        ConcurrentHashMap concurrentHashMap = this.c;
        if (concurrentHashMap.size() < this.b.b) {
            concurrentHashMap.put(str, list);
        }
    }

    @Override // defpackage.vb2
    public final void D(String str, List list) {
        str.getClass();
        list.getClass();
        this.a.g(iwg.a(ra2.STRING_ARRAY, str), list);
        ConcurrentHashMap concurrentHashMap = this.c;
        if (concurrentHashMap.size() < this.b.b) {
            concurrentHashMap.put(str, list);
        }
    }

    @Override // defpackage.vb2
    public final void F(String str, List list) {
        str.getClass();
        list.getClass();
        this.a.g(iwg.a(ra2.LONG_ARRAY, str), list);
        ConcurrentHashMap concurrentHashMap = this.c;
        if (concurrentHashMap.size() < this.b.b) {
            concurrentHashMap.put(str, list);
        }
    }

    @Override // defpackage.wtw
    public final auw a() {
        return this.f;
    }

    @Override // defpackage.wtw
    public final boolean c() {
        return this.a.c();
    }

    @Override // defpackage.wtw
    public final void e(k92 k92Var) {
        k92Var.getClass();
        nt2 nt2VarM = b3j.M(k92Var);
        this.a.H(nt2VarM.a, nt2VarM.b);
    }

    @Override // defpackage.tgg
    public final ri6 f(ri6 ri6Var) {
        return ri6Var.a(oo3.i, this.a);
    }

    @Override // defpackage.la2
    public final Map getAttributes() {
        return sjk.m(this.c);
    }

    @Override // defpackage.vb2
    public final void k(double d, String str) {
        str.getClass();
        this.a.C(d, str);
        ConcurrentHashMap concurrentHashMap = this.c;
        if (concurrentHashMap.size() < this.b.b) {
            concurrentHashMap.put(str, Double.valueOf(d));
        }
    }

    @Override // defpackage.vb2
    public final void l(String str, ArrayList arrayList) {
        str.getClass();
        this.a.g(iwg.a(ra2.DOUBLE_ARRAY, str), arrayList);
        ConcurrentHashMap concurrentHashMap = this.c;
        if (concurrentHashMap.size() < this.b.b) {
            concurrentHashMap.put(str, arrayList);
        }
    }

    @Override // defpackage.vb2
    public final void p(String str, boolean z) {
        str.getClass();
        this.a.J(str, z);
        ConcurrentHashMap concurrentHashMap = this.c;
        if (concurrentHashMap.size() < this.b.b) {
            concurrentHashMap.put(str, Boolean.valueOf(z));
        }
    }

    @Override // defpackage.wtw
    public final void r(long j) {
        this.a.y(j);
    }

    @Override // defpackage.vb2
    public final void s(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.a.o(str, str2);
        ConcurrentHashMap concurrentHashMap = this.c;
        if (concurrentHashMap.size() < this.b.b) {
            concurrentHashMap.put(str, str2);
        }
    }

    @Override // defpackage.wtw
    public final void setName(String str) {
        str.getClass();
        this.a.d(str);
    }

    @Override // defpackage.vb2
    public final void u(long j, String str) {
        str.getClass();
        this.a.w(j, str);
        ConcurrentHashMap concurrentHashMap = this.c;
        if (concurrentHashMap.size() < this.b.b) {
            concurrentHashMap.put(str, Long.valueOf(j));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.yuw
    public final void v(auw auwVar, y7a y7aVar) {
        byte b;
        ArrayList arrayList;
        tq2 tq2Var;
        tq2 tq2Var2;
        int i;
        int length;
        int i2 = 0;
        Object[] objArr = 0;
        ld5 ld5Var = new ld5((byte) 0);
        y7aVar.invoke(ld5Var);
        ConcurrentLinkedQueue concurrentLinkedQueue = this.e;
        if (concurrentLinkedQueue.size() < this.b.c) {
            concurrentLinkedQueue.add(new xuw(auwVar, ld5Var, objArr == true ? 1 : 0));
        }
        String strD = auwVar.d();
        String strF = auwVar.f();
        x9z x9zVarC = auwVar.c();
        x9zVarC.getClass();
        String strConcat = (x9zVarC.b() ? "1" : "0").concat(x9zVarC.a() ? "1" : "0");
        fgg[] fggVarArr = fgg.c;
        char cCharAt = strConcat.charAt(0);
        int i3 = 1;
        char cCharAt2 = strConcat.charAt(1);
        if (cCharAt < 128) {
            byte[] bArr = tbo.b;
            byte b2 = bArr[cCharAt];
            if (b2 != -1) {
                if (cCharAt2 >= 128 || (b = bArr[cCharAt2]) == -1) {
                    nxa.b(cCharAt2, "invalid character ");
                    return;
                }
                fgg fggVar = fgg.c[((byte) ((b2 << 4) | b)) & 255 ? 1 : 0];
                fggVar.getClass();
                maz mazVarB = auwVar.b();
                mazVarB.getClass();
                s42 s42Var = new s42();
                Iterator it = mazVarB.a().entrySet().iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    arrayList = s42Var.a;
                    if (!zHasNext) {
                        break;
                    }
                    Map.Entry entry = (Map.Entry) it.next();
                    String str = (String) entry.getKey();
                    String str2 = (String) entry.getValue();
                    if (str == null || str.length() > 256 || str.isEmpty()) {
                        i = i3;
                    } else {
                        char cCharAt3 = str.charAt(i2);
                        char c = GMTDateParser.ZONE;
                        i = i3;
                        if ((cCharAt3 >= 'a' && cCharAt3 <= 'z') || (cCharAt3 >= '0' && cCharAt3 <= '9')) {
                            int i4 = i;
                            int i5 = i2;
                            while (true) {
                                if (i4 < str.length()) {
                                    char cCharAt4 = str.charAt(i4);
                                    if ((cCharAt4 >= 'a' && cCharAt4 <= c) || ((cCharAt4 >= '0' && cCharAt4 <= '9') || cCharAt4 == '_' || cCharAt4 == '-' || cCharAt4 == '@' || cCharAt4 == '*' || cCharAt4 == '/')) {
                                        if (cCharAt4 == '@') {
                                            if (i5 == 0 && i4 <= 241 && (length = (str.length() - i4) - 1) <= 14 && length != 0) {
                                                i5 = i;
                                            }
                                        }
                                        i4++;
                                        c = GMTDateParser.ZONE;
                                    }
                                    i2 = 0;
                                    break;
                                }
                                if (i5 == 0) {
                                    i2 = 0;
                                    i2 = 0;
                                    i2 = 0;
                                    char cCharAt5 = str.charAt(0);
                                    if (cCharAt5 >= '0' && cCharAt5 <= '9') {
                                        break;
                                    }
                                } else {
                                    i2 = 0;
                                }
                                if (str2 == null || str2.isEmpty() || str2.length() > 256 || str2.charAt(str2.length() - 1) == ' ') {
                                    break;
                                }
                                int i6 = i2;
                                while (true) {
                                    if (i6 < str2.length()) {
                                        char cCharAt6 = str2.charAt(i6);
                                        if (cCharAt6 == ',' || cCharAt6 == '=' || cCharAt6 < ' ' || cCharAt6 > '~') {
                                            break;
                                        } else {
                                            i6++;
                                        }
                                    } else {
                                        if (s42Var.b >= 32) {
                                            break;
                                        }
                                        int i7 = i2;
                                        while (true) {
                                            if (i7 >= arrayList.size()) {
                                                arrayList.add(str);
                                                arrayList.add(str2);
                                                s42Var.b++;
                                                break;
                                            } else {
                                                if (((String) arrayList.get(i7)).equals(str)) {
                                                    int i8 = i7 + 1;
                                                    String str3 = (String) arrayList.get(i8);
                                                    arrayList.set(i8, str2);
                                                    if (str3 != null) {
                                                        break;
                                                    }
                                                    s42Var.b++;
                                                    break;
                                                }
                                                i7 += 2;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    i3 = i;
                }
                if (s42Var.b == 0) {
                    tq2Var2 = s42.c;
                } else {
                    if (arrayList.size() == 2) {
                        tq2Var = new tq2(new ArrayList(arrayList));
                    } else {
                        String[] strArr = new String[s42Var.b * 2];
                        for (int size = arrayList.size() - 2; size >= 0; size -= 2) {
                            String str4 = (String) arrayList.get(size);
                            String str5 = (String) arrayList.get(size + 1);
                            if (str5 != null) {
                                int i9 = i2 + 1;
                                strArr[i2] = str4;
                                i2 += 2;
                                strArr[i9] = str5;
                            }
                        }
                        tq2Var = new tq2(Arrays.asList(strArr));
                    }
                    tq2Var2 = tq2Var;
                }
                tq2Var2.getClass();
                this.a.E(mt2.a(strD, strF, fggVar, tq2Var2, auwVar.a(), false), ((lb1) ld5Var.b).j());
                return;
            }
        } else {
            char[] cArr = tbo.a;
        }
        nxa.b(cCharAt, "invalid character ");
    }

    @Override // defpackage.vb2
    public final void x(String str, byte[] bArr) {
        str.getClass();
    }

    @Override // defpackage.vb2
    public final void z(String str, kh1 kh1Var) {
        str.getClass();
        z0v.N(this, str, kh1Var);
    }
}
