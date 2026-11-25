package defpackage;

import android.net.Uri;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class eqk {
    public final Uri a;
    public final String b;
    public final List c;
    public final sfg d;
    public final long e;

    static {
        cy3.p(0, 1, 2, 3, 4);
        va20.L(5);
        va20.L(6);
        va20.L(7);
    }

    public eqk(Uri uri, String str, f9j f9jVar, List list, sfg sfgVar, long j) {
        this.a = uri;
        this.b = b4l.n(str);
        this.c = list;
        this.d = sfgVar;
        nfg nfgVarS = sfg.s();
        for (int i = 0; i < sfgVar.size(); i++) {
            ((gqk) sfgVar.get(i)).getClass();
            nfgVarS.b(new gqk());
        }
        nfgVarS.g();
        this.e = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eqk)) {
            return false;
        }
        eqk eqkVar = (eqk) obj;
        return this.a.equals(eqkVar.a) && Objects.equals(this.b, eqkVar.b) && Objects.equals(null, null) && this.c.equals(eqkVar.c) && this.d.equals(eqkVar.d) && this.e == eqkVar.e;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return (int) ((((long) ((this.d.hashCode() + ((this.c.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 29791)) * 961)) * 31)) * 31) + this.e);
    }
}
