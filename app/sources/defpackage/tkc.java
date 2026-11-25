package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class tkc {
    public final Context a;
    public final ucb b;

    public tkc(Context context, c6x c6xVar) {
        c6xVar.getClass();
        this.a = context;
        this.b = new ucb(c6xVar, this, (byte) 7);
    }

    public static ArrayList a(List list) {
        List list2 = list;
        ArrayList arrayList = new ArrayList(jz4.q(10, list2));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(new qkc(((omc) it.next()).getImgUrl(), null));
        }
        return arrayList;
    }

    public final List b(int i, long j) {
        Context context = this.a;
        if (context == null) {
            return y9a.b;
        }
        int iMin = Math.min(i <= 0 ? 1 : i, 10);
        vei veiVarB = a.b();
        for (int i2 = 0; i2 < iMin; i2++) {
            ri1.a.getClass();
            veiVarB.add(new qkc(new oeg(ri1.a(context), "trails/" + j + "/photos/" + i2, beg.c, tdg.b, null, false, null, false, false, null, null, null, null, null, null, 65520).p, null));
        }
        return a.a(veiVarB);
    }
}
