package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class fq00 {
    public final View b;
    public final HashMap a = new HashMap();
    public final ArrayList c = new ArrayList();

    public fq00(View view) {
        this.b = view;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof fq00)) {
            return false;
        }
        fq00 fq00Var = (fq00) obj;
        return this.b == fq00Var.b && this.a.equals(fq00Var.a);
    }

    public final int hashCode() {
        return this.a.hashCode() + (this.b.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sbV = d6e.v("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n", "    view = ");
        sbV.append(this.b);
        sbV.append("\n");
        String strConcat = sbV.toString().concat("    values:");
        HashMap map = this.a;
        for (String str : map.keySet()) {
            strConcat = strConcat + "    " + str + ": " + map.get(str) + "\n";
        }
        return strConcat;
    }
}
