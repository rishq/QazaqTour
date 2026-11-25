package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class kv30 implements s340 {
    public final String a;
    public final String b;

    public kv30(String str, String str2) {
        this.a = gz50.c(str);
        this.b = str2;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // defpackage.s340
    public final void a(p18 p18Var) {
        Integer numE;
        Integer numE2;
        Integer numE3;
        Integer numE4;
        String str = this.a;
        int iHashCode = str.hashCode();
        String str2 = this.b;
        switch (iHashCode) {
            case -1935137620:
                if (str.equals("TOTALTRACKS") && (numE = dz40.e(str2)) != null) {
                    p18Var.j = numE;
                    break;
                }
                break;
            case -215998278:
                if (str.equals("TOTALDISCS") && (numE2 = dz40.e(str2)) != null) {
                    p18Var.x = numE2;
                    break;
                }
                break;
            case -113312716:
                if (str.equals("TRACKNUMBER") && (numE3 = dz40.e(str2)) != null) {
                    p18Var.i = numE3;
                    break;
                }
                break;
            case 62359119:
                if (str.equals("ALBUM")) {
                    p18Var.d = str2;
                }
                break;
            case 67703139:
                if (str.equals("GENRE")) {
                    p18Var.y = str2;
                }
                break;
            case 79833656:
                if (str.equals("TITLE")) {
                    p18Var.c = str2;
                }
                break;
            case 428414940:
                if (str.equals("DESCRIPTION")) {
                    p18Var.f = str2;
                }
                break;
            case 993300766:
                if (str.equals("DISCNUMBER") && (numE4 = dz40.e(str2)) != null) {
                    p18Var.w = numE4;
                    break;
                }
                break;
            case 1746739798:
                if (str.equals("ALBUMARTIST")) {
                    p18Var.e = str2;
                }
                break;
            case 1939198791:
                if (str.equals("ARTIST")) {
                    p18Var.r = str2;
                }
                break;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && kv30.class == obj.getClass()) {
            kv30 kv30Var = (kv30) obj;
            if (this.a.equals(kv30Var.a) && this.b.equals(kv30Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + ((this.a.hashCode() + 527) * 31);
    }

    public final String toString() {
        return "VC: " + this.a + "=" + this.b;
    }
}
