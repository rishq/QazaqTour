package defpackage;

import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class zly extends r9g {
    public final String b;
    public final sfg c;

    public zly(String str, String str2, cqs cqsVar) {
        super(str);
        ln1.w(!cqsVar.isEmpty());
        this.b = str2;
        sfg sfgVarU = sfg.u(cqsVar);
        this.c = sfgVarU;
    }

    public static ArrayList d(String str) {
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

    @Override // defpackage.e2l
    public final void b(s18 s18Var) {
        byte b;
        Integer numValueOf;
        switch (this.a) {
            case "TAL":
                b = 0;
                break;
            case "TCM":
                b = 1;
                break;
            case "TDA":
                b = 2;
                break;
            case "TP1":
                b = 3;
                break;
            case "TP2":
                b = 4;
                break;
            case "TP3":
                b = 5;
                break;
            case "TRK":
                b = 6;
                break;
            case "TT2":
                b = 7;
                break;
            case "TXT":
                b = 8;
                break;
            case "TYE":
                b = 9;
                break;
            case "TALB":
                b = 10;
                break;
            case "TCOM":
                b = 11;
                break;
            case "TCON":
                b = 12;
                break;
            case "TDAT":
                b = HttpConstants.CR;
                break;
            case "TDRC":
                b = 14;
                break;
            case "TDRL":
                b = 15;
                break;
            case "TEXT":
                b = 16;
                break;
            case "TIT2":
                b = 17;
                break;
            case "TPE1":
                b = 18;
                break;
            case "TPE2":
                b = 19;
                break;
            case "TPE3":
                b = 20;
                break;
            case "TPOS":
                b = 21;
                break;
            case "TRCK":
                b = 22;
                break;
            case "TSST":
                b = 23;
                break;
            case "TYER":
                b = 24;
                break;
            default:
                b = -1;
                break;
        }
        sfg sfgVar = this.c;
        try {
            switch (b) {
                case 0:
                case 10:
                    s18Var.e = (CharSequence) sfgVar.get(0);
                    break;
                case 1:
                case 11:
                    s18Var.u = (CharSequence) sfgVar.get(0);
                    break;
                case 2:
                case 13:
                    String str = (String) sfgVar.get(0);
                    int i = Integer.parseInt(str.substring(2, 4));
                    int i2 = Integer.parseInt(str.substring(0, 2));
                    s18Var.o = Integer.valueOf(i);
                    s18Var.p = Integer.valueOf(i2);
                    break;
                case 3:
                case 18:
                    s18Var.d = (CharSequence) sfgVar.get(0);
                    break;
                case 4:
                case 19:
                    s18Var.f = (CharSequence) sfgVar.get(0);
                    break;
                case 5:
                case 20:
                    s18Var.v = (CharSequence) sfgVar.get(0);
                    break;
                case 6:
                case 22:
                    String str2 = (String) sfgVar.get(0);
                    String str3 = va20.a;
                    String[] strArrSplit = str2.split("/", -1);
                    int i3 = Integer.parseInt(strArrSplit[0]);
                    numValueOf = strArrSplit.length > 1 ? Integer.valueOf(Integer.parseInt(strArrSplit[1])) : null;
                    s18Var.j = Integer.valueOf(i3);
                    s18Var.k = numValueOf;
                    break;
                case 7:
                case 17:
                    s18Var.c = (CharSequence) sfgVar.get(0);
                    break;
                case 8:
                case 16:
                    s18Var.t = (CharSequence) sfgVar.get(0);
                    break;
                case 9:
                case 24:
                    s18Var.n = Integer.valueOf(Integer.parseInt((String) sfgVar.get(0)));
                    break;
                case 12:
                    Integer numC0 = j62.c0((String) sfgVar.get(0));
                    if (numC0 != null) {
                        String strA = s9g.a(numC0.intValue());
                        if (strA != null) {
                            s18Var.z = strA;
                        }
                    } else {
                        s18Var.z = (CharSequence) sfgVar.get(0);
                    }
                    break;
                case 14:
                    ArrayList arrayListD = d((String) sfgVar.get(0));
                    int size = arrayListD.size();
                    if (size != 1) {
                        if (size != 2) {
                            if (size == 3) {
                                s18Var.p = (Integer) arrayListD.get(2);
                            }
                        }
                        s18Var.o = (Integer) arrayListD.get(1);
                    }
                    s18Var.n = (Integer) arrayListD.get(0);
                    break;
                case 15:
                    ArrayList arrayListD2 = d((String) sfgVar.get(0));
                    int size2 = arrayListD2.size();
                    if (size2 != 1) {
                        if (size2 != 2) {
                            if (size2 == 3) {
                                s18Var.s = (Integer) arrayListD2.get(2);
                            }
                        }
                        s18Var.r = (Integer) arrayListD2.get(1);
                    }
                    s18Var.q = (Integer) arrayListD2.get(0);
                    break;
                case 21:
                    String str4 = (String) sfgVar.get(0);
                    String str5 = va20.a;
                    String[] strArrSplit2 = str4.split("/", -1);
                    int i4 = Integer.parseInt(strArrSplit2[0]);
                    numValueOf = strArrSplit2.length > 1 ? Integer.valueOf(Integer.parseInt(strArrSplit2[1])) : null;
                    s18Var.x = Integer.valueOf(i4);
                    s18Var.y = numValueOf;
                    break;
                case 23:
                    s18Var.w = (CharSequence) sfgVar.get(0);
                    break;
            }
        } catch (NumberFormatException | StringIndexOutOfBoundsException unused) {
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || zly.class != obj.getClass()) {
            return false;
        }
        zly zlyVar = (zly) obj;
        return this.a.equals(zlyVar.a) && Objects.equals(this.b, zlyVar.b) && this.c.equals(zlyVar.c);
    }

    public final int hashCode() {
        int iA = fbu.a(527, 31, this.a);
        String str = this.b;
        return this.c.hashCode() + ((iA + (str != null ? str.hashCode() : 0)) * 31);
    }

    @Override // defpackage.r9g
    public final String toString() {
        return this.a + ": description=" + this.b + ": values=" + this.c;
    }
}
