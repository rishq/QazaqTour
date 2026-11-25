package defpackage;

import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class uu30 extends pu30 {
    public final String b;
    public final o160 c;

    public uu30(String str, String str2, g260 g260Var) {
        super(str);
        i150.d(!g260Var.isEmpty());
        this.b = str2;
        o160 o160VarT = o160.t(g260Var);
        this.c = o160VarT;
    }

    public static ArrayList b(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            if (str.length() >= 10) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(8, 10))));
                return arrayList;
            }
            if (str.length() >= 7) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(5, 7))));
                return arrayList;
            }
            if (str.length() >= 4) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str.substring(0, 4))));
            }
            return arrayList;
        } catch (NumberFormatException unused) {
            return new ArrayList();
        }
    }

    /* JADX WARN: Code duplicated, block: B:84:0x0168 A[Catch: NumberFormatException | StringIndexOutOfBoundsException -> 0x01fd, TryCatch #0 {NumberFormatException | StringIndexOutOfBoundsException -> 0x01fd, blocks: (B:69:0x0115, B:82:0x015f, B:84:0x0168, B:86:0x0174, B:102:0x01b8), top: B:113:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:85:0x0173  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // defpackage.pu30, defpackage.s340
    public final void a(p18 p18Var) {
        String[] strArrSplit;
        Integer numValueOf;
        String str = this.a;
        int iHashCode = str.hashCode();
        o160 o160Var = this.c;
        try {
            switch (iHashCode) {
                case 82815:
                    if (!str.equals("TAL")) {
                    }
                    p18Var.d = (CharSequence) o160Var.get(0);
                    break;
                case 82878:
                    if (!str.equals("TCM")) {
                    }
                    p18Var.u = (CharSequence) o160Var.get(0);
                    break;
                case 82897:
                    if (!str.equals("TDA")) {
                    }
                    String str2 = (String) o160Var.get(0);
                    int i = Integer.parseInt(str2.substring(2, 4));
                    int i2 = Integer.parseInt(str2.substring(0, 2));
                    p18Var.n = Integer.valueOf(i);
                    p18Var.o = Integer.valueOf(i2);
                    break;
                case 83253:
                    if (!str.equals("TP1")) {
                    }
                    p18Var.r = (CharSequence) o160Var.get(0);
                    break;
                case 83254:
                    if (!str.equals("TP2")) {
                    }
                    p18Var.e = (CharSequence) o160Var.get(0);
                    break;
                case 83255:
                    if (!str.equals("TP3")) {
                    }
                    p18Var.v = (CharSequence) o160Var.get(0);
                    break;
                case 83341:
                    if (!str.equals("TRK")) {
                    }
                    String str3 = (String) o160Var.get(0);
                    int i3 = vi50.a;
                    strArrSplit = str3.split("/", -1);
                    int i4 = Integer.parseInt(strArrSplit[0]);
                    if (strArrSplit.length > 1) {
                        numValueOf = Integer.valueOf(Integer.parseInt(strArrSplit[1]));
                    } else {
                        numValueOf = null;
                    }
                    p18Var.i = Integer.valueOf(i4);
                    p18Var.j = numValueOf;
                    break;
                case 83378:
                    if (!str.equals("TT2")) {
                    }
                    p18Var.c = (CharSequence) o160Var.get(0);
                    break;
                case 83536:
                    if (!str.equals("TXT")) {
                    }
                    p18Var.t = (CharSequence) o160Var.get(0);
                    break;
                case 83552:
                    if (!str.equals("TYE")) {
                    }
                    p18Var.m = Integer.valueOf(Integer.parseInt((String) o160Var.get(0)));
                    break;
                case 2567331:
                    if (!str.equals("TALB")) {
                    }
                    p18Var.d = (CharSequence) o160Var.get(0);
                    break;
                case 2569357:
                    if (!str.equals("TCOM")) {
                    }
                    p18Var.u = (CharSequence) o160Var.get(0);
                    break;
                case 2569358:
                    if (str.equals("TCON")) {
                        Integer numE = dz40.e((String) o160Var.get(0));
                        if (numE != null) {
                            String strA = qu30.a(numE.intValue());
                            if (strA != null) {
                                p18Var.y = strA;
                            }
                        } else {
                            p18Var.y = (CharSequence) o160Var.get(0);
                        }
                    }
                    break;
                case 2569891:
                    if (!str.equals("TDAT")) {
                    }
                    String str4 = (String) o160Var.get(0);
                    int i5 = Integer.parseInt(str4.substring(2, 4));
                    int i6 = Integer.parseInt(str4.substring(0, 2));
                    p18Var.n = Integer.valueOf(i5);
                    p18Var.o = Integer.valueOf(i6);
                    break;
                case 2570401:
                    if (str.equals("TDRC")) {
                        ArrayList arrayListB = b((String) o160Var.get(0));
                        int size = arrayListB.size();
                        if (size != 1) {
                            if (size != 2) {
                                if (size == 3) {
                                    p18Var.o = (Integer) arrayListB.get(2);
                                }
                            }
                            p18Var.n = (Integer) arrayListB.get(1);
                        }
                        p18Var.m = (Integer) arrayListB.get(0);
                    }
                    break;
                case 2570410:
                    if (str.equals("TDRL")) {
                        ArrayList arrayListB2 = b((String) o160Var.get(0));
                        int size2 = arrayListB2.size();
                        if (size2 != 1) {
                            if (size2 != 2) {
                                if (size2 == 3) {
                                    p18Var.s = (Integer) arrayListB2.get(2);
                                }
                            }
                            p18Var.q = (Integer) arrayListB2.get(1);
                        }
                        p18Var.p = (Integer) arrayListB2.get(0);
                    }
                    break;
                case 2571565:
                    if (!str.equals("TEXT")) {
                    }
                    p18Var.t = (CharSequence) o160Var.get(0);
                    break;
                case 2575251:
                    if (!str.equals("TIT2")) {
                    }
                    p18Var.c = (CharSequence) o160Var.get(0);
                    break;
                case 2581512:
                    if (!str.equals("TPE1")) {
                    }
                    p18Var.r = (CharSequence) o160Var.get(0);
                    break;
                case 2581513:
                    if (!str.equals("TPE2")) {
                    }
                    p18Var.e = (CharSequence) o160Var.get(0);
                    break;
                case 2581514:
                    if (!str.equals("TPE3")) {
                    }
                    p18Var.v = (CharSequence) o160Var.get(0);
                    break;
                case 2583398:
                    if (!str.equals("TRCK")) {
                    }
                    String str5 = (String) o160Var.get(0);
                    int i7 = vi50.a;
                    strArrSplit = str5.split("/", -1);
                    int i8 = Integer.parseInt(strArrSplit[0]);
                    if (strArrSplit.length > 1) {
                        numValueOf = Integer.valueOf(Integer.parseInt(strArrSplit[1]));
                    } else {
                        numValueOf = null;
                    }
                    p18Var.i = Integer.valueOf(i8);
                    p18Var.j = numValueOf;
                    break;
                case 2590194:
                    if (!str.equals("TYER")) {
                    }
                    p18Var.m = Integer.valueOf(Integer.parseInt((String) o160Var.get(0)));
                    break;
            }
        } catch (NumberFormatException | StringIndexOutOfBoundsException unused) {
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || uu30.class != obj.getClass()) {
            return false;
        }
        uu30 uu30Var = (uu30) obj;
        String str = uu30Var.a;
        int i = vi50.a;
        return this.a.equals(str) && Objects.equals(this.b, uu30Var.b) && this.c.equals(uu30Var.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() + 527;
        String str = this.b;
        return this.c.hashCode() + (((iHashCode * 31) + (str != null ? str.hashCode() : 0)) * 31);
    }

    @Override // defpackage.pu30
    public final String toString() {
        String strValueOf = String.valueOf(this.c);
        StringBuilder sb = new StringBuilder(this.a);
        sb.append(": description=");
        return u.q(sb, this.b, ": values=", strValueOf);
    }
}
