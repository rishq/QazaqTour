package defpackage;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class wis {
    public Object a;
    public Object b;
    public Object c;
    public Object d;

    public wis(String str, List list, ofy ofyVar, Function1 function1) {
        this.a = str;
        this.b = list;
        this.c = ofyVar;
        this.d = function1;
    }

    public static Boolean f(Boolean bool, boolean z) {
        if (bool == null) {
            return null;
        }
        return Boolean.valueOf(bool.booleanValue() != z);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static Boolean g(String str, dx50 dx50Var, qc60 qc60Var) {
        List listQ;
        cn1.x(dx50Var);
        if (str != null && dx50Var.u() && dx50Var.n() != cx50.UNKNOWN_MATCH_TYPE) {
            cx50 cx50VarN = dx50Var.n();
            cx50 cx50Var = cx50.IN_LIST;
            if (cx50VarN != cx50Var ? dx50Var.t() : dx50Var.m() != 0) {
                cx50 cx50VarN2 = dx50Var.n();
                boolean zR = dx50Var.r();
                String strP = (zR || cx50VarN2 == cx50.REGEXP || cx50VarN2 == cx50Var) ? dx50Var.p() : dx50Var.p().toUpperCase(Locale.ENGLISH);
                if (dx50Var.m() == 0) {
                    listQ = null;
                } else {
                    listQ = dx50Var.q();
                    if (!zR) {
                        ArrayList arrayList = new ArrayList(listQ.size());
                        Iterator it = listQ.iterator();
                        while (it.hasNext()) {
                            arrayList.add(((String) it.next()).toUpperCase(Locale.ENGLISH));
                        }
                        listQ = Collections.unmodifiableList(arrayList);
                    }
                }
                cx50 cx50Var2 = cx50.REGEXP;
                String str2 = cx50VarN2 == cx50Var2 ? strP : null;
                if (cx50VarN2 != cx50.IN_LIST ? strP != null : listQ != null && !listQ.isEmpty()) {
                    if (!zR && cx50VarN2 != cx50Var2) {
                        str = str.toUpperCase(Locale.ENGLISH);
                    }
                    switch (v470.a[cx50VarN2.ordinal()]) {
                        case 1:
                            if (str2 != null) {
                                try {
                                    return Boolean.valueOf(Pattern.compile(str2, zR ? 0 : 66).matcher(str).matches());
                                } catch (PatternSyntaxException unused) {
                                    qc60Var.k.a(str2, "Invalid regular expression in REGEXP audience filter. expression");
                                }
                            }
                            break;
                        case 2:
                            return Boolean.valueOf(str.startsWith(strP));
                        case 3:
                            return Boolean.valueOf(str.endsWith(strP));
                        case 4:
                            return Boolean.valueOf(str.contains(strP));
                        case 5:
                            return Boolean.valueOf(str.equals(strP));
                        case 6:
                            if (listQ != null) {
                                return Boolean.valueOf(listQ.contains(str));
                            }
                            break;
                    }
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0092  */
    /* JADX WARN: Code duplicated, block: B:39:0x0095  */
    /* JADX WARN: Code duplicated, block: B:41:0x0098  */
    /* JADX WARN: Code duplicated, block: B:44:0x009d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:48:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:53:0x00b3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:56:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:58:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:65:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:68:0x00fd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:71:0x0105  */
    /* JADX WARN: Code duplicated, block: B:74:0x010b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x010d  */
    /* JADX WARN: Code duplicated, block: B:77:0x0113  */
    public static Boolean h(BigDecimal bigDecimal, zw50 zw50Var, double d) {
        BigDecimal bigDecimal2;
        BigDecimal bigDecimal3;
        BigDecimal bigDecimal4;
        int i;
        boolean z;
        cn1.x(zw50Var);
        if (zw50Var.s() && zw50Var.m() != yw50.UNKNOWN_COMPARISON_TYPE) {
            yw50 yw50VarM = zw50Var.m();
            yw50 yw50Var = yw50.BETWEEN;
            if (yw50VarM != yw50Var ? zw50Var.t() : zw50Var.w() && zw50Var.v()) {
                yw50 yw50VarM2 = zw50Var.m();
                try {
                    if (zw50Var.m() == yw50Var) {
                        if (pe60.G2(zw50Var.q()) && pe60.G2(zw50Var.p())) {
                            BigDecimal bigDecimal5 = new BigDecimal(zw50Var.q());
                            bigDecimal4 = new BigDecimal(zw50Var.p());
                            bigDecimal3 = bigDecimal5;
                            bigDecimal2 = null;
                            if (yw50VarM2 == yw50Var ? bigDecimal2 != null : bigDecimal3 != null) {
                                i = v470.b[yw50VarM2.ordinal()];
                                z = false;
                                if (i != 1) {
                                    if (i != 2) {
                                        if (i != 3) {
                                            if (i == 4 && bigDecimal3 != null) {
                                                if (bigDecimal.compareTo(bigDecimal3) >= 0 && bigDecimal.compareTo(bigDecimal4) <= 0) {
                                                    z = true;
                                                }
                                                return Boolean.valueOf(z);
                                            }
                                        } else if (bigDecimal2 != null) {
                                            if (d == 0.0d) {
                                                return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) == 0);
                                            }
                                            if (bigDecimal.compareTo(bigDecimal2.subtract(new BigDecimal(d).multiply(new BigDecimal(2)))) > 0 && bigDecimal.compareTo(bigDecimal2.add(new BigDecimal(d).multiply(new BigDecimal(2)))) < 0) {
                                                z = true;
                                            }
                                            return Boolean.valueOf(z);
                                        }
                                    } else if (bigDecimal2 != null) {
                                        return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) > 0);
                                    }
                                } else if (bigDecimal2 != null) {
                                    return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) < 0);
                                }
                            }
                        }
                    } else if (pe60.G2(zw50Var.o())) {
                        bigDecimal2 = new BigDecimal(zw50Var.o());
                        bigDecimal3 = null;
                        bigDecimal4 = null;
                        if (yw50VarM2 == yw50Var) {
                            i = v470.b[yw50VarM2.ordinal()];
                            z = false;
                            if (i != 1) {
                                if (i != 2) {
                                    if (i != 3) {
                                        if (i == 4) {
                                            if (bigDecimal.compareTo(bigDecimal3) >= 0) {
                                                z = true;
                                            }
                                            return Boolean.valueOf(z);
                                        }
                                    } else if (bigDecimal2 != null) {
                                        if (d == 0.0d) {
                                            return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) == 0);
                                        }
                                        if (bigDecimal.compareTo(bigDecimal2.subtract(new BigDecimal(d).multiply(new BigDecimal(2)))) > 0) {
                                            z = true;
                                        }
                                        return Boolean.valueOf(z);
                                    }
                                } else if (bigDecimal2 != null) {
                                    return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) > 0);
                                }
                            } else if (bigDecimal2 != null) {
                                return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) < 0);
                            }
                        } else {
                            i = v470.b[yw50VarM2.ordinal()];
                            z = false;
                            if (i != 1) {
                                if (i != 2) {
                                    if (i != 3) {
                                        if (i == 4) {
                                            if (bigDecimal.compareTo(bigDecimal3) >= 0) {
                                                z = true;
                                            }
                                            return Boolean.valueOf(z);
                                        }
                                    } else if (bigDecimal2 != null) {
                                        if (d == 0.0d) {
                                            return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) == 0);
                                        }
                                        if (bigDecimal.compareTo(bigDecimal2.subtract(new BigDecimal(d).multiply(new BigDecimal(2)))) > 0) {
                                            z = true;
                                        }
                                        return Boolean.valueOf(z);
                                    }
                                } else if (bigDecimal2 != null) {
                                    return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) > 0);
                                }
                            } else if (bigDecimal2 != null) {
                                return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) < 0);
                            }
                        }
                    }
                } catch (NumberFormatException unused) {
                }
            }
        }
        return null;
    }

    public void a(StringBuilder sb) {
        List list = (List) this.b;
        ArrayList arrayList = new ArrayList(jz4.q(10, list));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((ifu) it.next()).a);
        }
        sb.append(CollectionsKt.b0(arrayList, ", ", null, null, null, 62));
    }

    public String b() {
        return u.p(new StringBuilder(d6e.B("CREATE TABLE ", (String) this.a, " (")), CollectionsKt.b0((List) this.b, ", ", null, null, vfu.b, 30), ");");
    }

    public ArrayList c() {
        String str = (String) this.a;
        String strConcat = str.concat("_old");
        ArrayList arrayList = new ArrayList();
        arrayList.add(u.k("ALTER TABLE ", str, " RENAME TO ", strConcat, ";"));
        arrayList.add(b());
        StringBuilder sb = new StringBuilder();
        sb.append("INSERT INTO " + str + " (");
        a(sb);
        sb.append(") ");
        sb.append("SELECT ");
        a(sb);
        sb.append(" FROM " + strConcat + ";");
        arrayList.add(sb.toString());
        arrayList.add("DROP TABLE IF EXISTS " + strConcat + ";");
        return arrayList;
    }

    public void d(q0e q0eVar, String str) {
        q0eVar.getClass();
        try {
            Iterator it = c().iterator();
            while (it.hasNext()) {
                q0eVar.g((String) it.next());
            }
        } catch (Exception e) {
            tfj.k(((ofy) this.c).a(), str, "Problem with drop column migration, performing destructive operation", e, null, null, 24);
            try {
                ArrayList arrayList = new ArrayList();
                arrayList.add("DROP TABLE IF EXISTS " + ((String) this.a) + ";");
                arrayList.add(b());
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    q0eVar.g((String) it2.next());
                }
            } catch (Exception e2) {
                y.b(str, "Could not perform destructive migration", e2);
            }
            ((Function1) this.d).invoke(q0eVar);
        }
    }

    public abstract int e();

    public abstract boolean i();

    public abstract boolean j();
}
