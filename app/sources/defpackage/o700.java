package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.text.b;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class o700 {
    /* JADX WARN: Code duplicated, block: B:31:0x007f  */
    /* JADX WARN: Code duplicated, block: B:58:0x00c6  */
    public static List a(List list) {
        x70 x70Var;
        r70 r70Var;
        List<ra8> list2 = list;
        ArrayList arrayList = new ArrayList(jz4.q(10, list2));
        for (ra8 ra8Var : list2) {
            ra8Var.getClass();
            int i = ra8Var.b;
            String str = ra8Var.c;
            str.getClass();
            String str2 = ra8Var.g;
            str2.getClass();
            String str3 = ra8Var.h;
            str3.getClass();
            String str4 = ra8Var.i;
            str4.getClass();
            String str5 = ra8Var.j;
            if (str5 == null) {
                x70Var = v70.a;
            } else {
                int iHashCode = str5.hashCode();
                if (iHashCode != 67) {
                    if (iHashCode != 68) {
                        if (iHashCode != 73) {
                            if (iHashCode == 87 && str5.equals("W")) {
                                x70Var = w70.a;
                            } else {
                                x70Var = v70.a;
                            }
                        } else if (str5.equals("I")) {
                            x70Var = u70.a;
                        } else {
                            x70Var = v70.a;
                        }
                    } else if (str5.equals("D")) {
                        x70Var = t70.a;
                    } else {
                        x70Var = v70.a;
                    }
                } else if (str5.equals("C")) {
                    x70Var = s70.a;
                } else {
                    x70Var = v70.a;
                }
            }
            String str6 = ra8Var.f;
            if (str6 == null) {
                r70Var = q70.a;
            } else {
                int iHashCode2 = str6.hashCode();
                if (iHashCode2 != 65) {
                    if (iHashCode2 != 68) {
                        if (iHashCode2 != 83) {
                            if (iHashCode2 == 88 && str6.equals("X")) {
                                r70Var = o70.a;
                            } else {
                                r70Var = q70.a;
                            }
                        } else if (str6.equals("S")) {
                            r70Var = p70.a;
                        } else {
                            r70Var = q70.a;
                        }
                    } else if (str6.equals("D")) {
                        r70Var = n70.a;
                    } else {
                        r70Var = q70.a;
                    }
                } else if (str6.equals("A")) {
                    r70Var = m70.a;
                } else {
                    r70Var = q70.a;
                }
            }
            String str7 = ra8Var.m;
            if (str7 == null) {
                str7 = "";
            }
            String str8 = ra8Var.n;
            if (str8 == null) {
                str8 = "";
            }
            String str9 = ra8Var.p;
            arrayList.add(new y70(i, str, r70Var, str2, str3, str4, x70Var, str7, str8, str9 == null ? "" : str9));
        }
        return arrayList;
    }

    public static i80 b(za8 za8Var, String str) {
        h80 d80Var;
        c80 c80Var = new c80(za8Var != null ? za8Var.f : -1, za8Var != null ? za8Var.g : -1);
        long j = za8Var != null ? za8Var.b : 0L;
        int i = za8Var != null ? za8Var.d : 0;
        int i2 = n700.a[k600.Companion.parseFromRating(i).ordinal()];
        if (i2 == 1) {
            d80Var = new d80(i);
        } else if (i2 == 2) {
            d80Var = new f80(i);
        } else if (i2 == 3) {
            d80Var = new e80(i);
        } else {
            if (i2 != 4) {
                k530.a();
                return null;
            }
            d80Var = new g80(i);
        }
        vu9 vu9Var = wu9.c;
        double dDoubleValue = 0.0d;
        long jF0 = bb20.F0(za8Var != null ? za8Var.e : 0.0d, cv9.MINUTES);
        if (za8Var != null) {
            dDoubleValue = za8Var.h;
        } else {
            Double dF = str != null ? b.f(str) : null;
            if (dF != null) {
                dDoubleValue = dF.doubleValue();
            }
        }
        return new i80(c80Var, j, d80Var, jF0, dDoubleValue, za8Var != null ? za8Var.i : 0);
    }

    public static l80 c(ab8 ab8Var) {
        Double d;
        double d2 = ab8Var != null ? ab8Var.c : 0.0d;
        vu9 vu9Var = wu9.c;
        long jF0 = bb20.F0((ab8Var == null || (d = ab8Var.g) == null) ? 0.0d : d.doubleValue(), cv9.MINUTES);
        k80 k80Var = new k80(ab8Var != null ? ab8Var.d : 0.0d, ab8Var != null ? ab8Var.f : 0.0d, ab8Var != null ? ab8Var.e : 0.0d);
        j80 j80Var = null;
        String str = ab8Var != null ? ab8Var.h : null;
        String str2 = ab8Var != null ? ab8Var.i : null;
        if (str != null && str2 != null) {
            j80Var = new j80(str, str2);
        }
        return new l80(d2, k80Var, jF0, j80Var);
    }

    public static List d(List list) {
        List<bb8> list2 = list;
        ArrayList arrayList = new ArrayList(jz4.q(10, list2));
        for (bb8 bb8Var : list2) {
            String strValueOf = String.valueOf(bb8Var.b);
            strValueOf.getClass();
            String str = bb8Var.c;
            str.getClass();
            arrayList.add(new n80(strValueOf, str));
        }
        return arrayList;
    }

    public static k60 e(k8h k8hVar) {
        if (k8hVar == null) {
            return null;
        }
        sa8 sa8Var = k8hVar.a;
        Long l = sa8Var.l;
        int iLongValue = l != null ? (int) l.longValue() : 0;
        Long l2 = sa8Var.k;
        int iLongValue2 = l2 != null ? (int) l2.longValue() : 0;
        Long l3 = sa8Var.m;
        int iLongValue3 = l3 != null ? (int) l3.longValue() : 0;
        Long l4 = sa8Var.j;
        j60 j60Var = new j60(iLongValue, iLongValue2, iLongValue3, l4 != null ? (int) l4.longValue() : 0);
        long j = sa8Var.n;
        la8 la8Var = k8hVar.c;
        Long l5 = la8Var.c;
        String str = la8Var.d;
        String str2 = la8Var.e;
        String str3 = la8Var.f;
        String str4 = la8Var.i;
        String str5 = la8Var.g;
        h70 h70Var = new h70(l5, str, str2, str3, str5, la8Var.h, str4, la8Var.j, str5);
        ma8 ma8Var = k8hVar.b;
        i70 i70Var = new i70(h70Var, new vie(ma8Var.b, ma8Var.c, (n3l) null));
        String str6 = sa8Var.h;
        String str7 = sa8Var.f;
        String str8 = str7 == null ? "" : str7;
        Double d = sa8Var.i;
        double dDoubleValue = d != null ? d.doubleValue() : 0.0d;
        long j2 = sa8Var.a;
        String str9 = sa8Var.g;
        String str10 = str9 == null ? "" : str9;
        String str11 = sa8Var.c;
        String str12 = sa8Var.o;
        return new k60(j60Var, j, i70Var, str6, str8, dDoubleValue, j2, str12 != null ? str12 : null, str10, str11);
    }
}
