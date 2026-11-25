package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class cq20 implements e2l {
    public final String a;
    public final String b;

    public cq20(String str, String str2) {
        this.a = yqk.H(str);
        this.b = str2;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // defpackage.e2l
    public final void b(s18 s18Var) {
        String str = this.a;
        str.getClass();
        byte b = -1;
        switch (str.hashCode()) {
            case -1935137620:
                if (str.equals("TOTALTRACKS")) {
                    b = 0;
                }
                break;
            case -215998278:
                if (str.equals("TOTALDISCS")) {
                    b = 1;
                }
                break;
            case -113312716:
                if (str.equals("TRACKNUMBER")) {
                    b = 2;
                }
                break;
            case 62359119:
                if (str.equals("ALBUM")) {
                    b = 3;
                }
                break;
            case 67703139:
                if (str.equals("GENRE")) {
                    b = 4;
                }
                break;
            case 79833656:
                if (str.equals("TITLE")) {
                    b = 5;
                }
                break;
            case 428414940:
                if (str.equals("DESCRIPTION")) {
                    b = 6;
                }
                break;
            case 905239725:
                if (str.equals("DISCSUBTITLE")) {
                    b = 7;
                }
                break;
            case 993300766:
                if (str.equals("DISCNUMBER")) {
                    b = 8;
                }
                break;
            case 1746739798:
                if (str.equals("ALBUMARTIST")) {
                    b = 9;
                }
                break;
            case 1939198791:
                if (str.equals("ARTIST")) {
                    b = 10;
                }
                break;
        }
        String str2 = this.b;
        switch (b) {
            case 0:
                Integer numC0 = j62.c0(str2);
                if (numC0 != null) {
                    s18Var.k = numC0;
                }
                break;
            case 1:
                Integer numC1 = j62.c0(str2);
                if (numC1 != null) {
                    s18Var.y = numC1;
                }
                break;
            case 2:
                Integer numC2 = j62.c0(str2);
                if (numC2 != null) {
                    s18Var.j = numC2;
                }
                break;
            case 3:
                s18Var.e = str2;
                break;
            case 4:
                s18Var.z = str2;
                break;
            case 5:
                s18Var.c = str2;
                break;
            case 6:
                s18Var.g = str2;
                break;
            case 7:
                s18Var.w = str2;
                break;
            case 8:
                Integer numC3 = j62.c0(str2);
                if (numC3 != null) {
                    s18Var.x = numC3;
                }
                break;
            case 9:
                s18Var.f = str2;
                break;
            case 10:
                s18Var.d = str2;
                break;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && cq20.class == obj.getClass()) {
            cq20 cq20Var = (cq20) obj;
            if (this.a.equals(cq20Var.a) && this.b.equals(cq20Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + fbu.a(527, 31, this.a);
    }

    public final String toString() {
        return "VC: " + this.a + "=" + this.b;
    }
}
