package defpackage;

import java.util.List;
import kotlin.collections.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class xgj {
    public static final rgj c;
    public final fhj a;
    public final String b;

    static {
        List listC = a.c(new ogj(e0t.g));
        listC.getClass();
        pch pchVar = new pch();
        pchVar.a = l43.a;
        pchVar.b = listC;
        c = new rgj(pchVar, "");
    }

    public xgj(fhj fhjVar, String str) {
        str.getClass();
        this.a = fhjVar;
        this.b = str;
    }

    public String a() {
        return this.b;
    }

    public final void b(xvv xvvVar, String str, String str2) {
        xvvVar.getClass();
        str.getClass();
        for (sfj sfjVar : this.a.b()) {
            sfjVar.getClass();
            sfjVar.a(xvvVar, str2, str);
        }
    }

    public final xgj c(String str) {
        str.getClass();
        return new xgj(this.a, str);
    }
}
