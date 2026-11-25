package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class cwa extends jwa {
    public final String a;
    public final String b;
    public final /* synthetic */ byte c;

    public cwa(String str, String str2, boolean z, byte b) {
        this.c = b;
        tb20.I(str);
        tb20.I(str2);
        this.a = syi.N(str);
        boolean z2 = (str2.startsWith("'") && str2.endsWith("'")) || (str2.startsWith("\"") && str2.endsWith("\""));
        str2 = z2 ? d6e.g(1, 1, str2) : str2;
        String strK = (!z && z2) ? syi.K(str2) : syi.N(str2);
        this.b = strK;
    }

    @Override // defpackage.jwa
    public final boolean a(d0a d0aVar, d0a d0aVar2) {
        byte b = this.c;
        String str = this.b;
        String str2 = this.a;
        switch (b) {
            case 0:
                return d0aVar2.k(str2) && str.equalsIgnoreCase(d0aVar2.c(str2).trim());
            case 1:
                return d0aVar2.k(str2) && syi.K(d0aVar2.c(str2)).contains(str);
            case 2:
                return d0aVar2.k(str2) && syi.K(d0aVar2.c(str2)).endsWith(str);
            case 3:
                return !str.equalsIgnoreCase(d0aVar2.c(str2));
            default:
                return d0aVar2.k(str2) && syi.K(d0aVar2.c(str2)).startsWith(str);
        }
    }

    public final String toString() {
        switch (this.c) {
            case 0:
                return u.k("[", this.a, "=", this.b, "]");
            case 1:
                return u.k("[", this.a, "*=", this.b, "]");
            case 2:
                return u.k("[", this.a, "$=", this.b, "]");
            case 3:
                return u.k("[", this.a, "!=", this.b, "]");
            default:
                return u.k("[", this.a, "^=", this.b, "]");
        }
    }
}
