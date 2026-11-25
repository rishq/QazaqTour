package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mgk {
    public final ofy a;

    public mgk(ofy ofyVar) {
        ofyVar.getClass();
        this.a = ofyVar;
    }

    public final void a(String str) {
        yci yciVar = new yci(str);
        while (yciVar.hasNext()) {
            String str2 = (String) yciVar.next();
            int length = str2.length();
            ofy ofyVar = this.a;
            if (length <= 3000) {
                tfj.i(ofyVar.a(), "MapboxDebugTooling", str2, null, 12);
            } else {
                Iterator it = sdx.D(3000, str2).iterator();
                while (it.hasNext()) {
                    tfj.i(ofyVar.a(), "MapboxDebugTooling", (String) it.next(), null, 12);
                }
            }
        }
    }
}
