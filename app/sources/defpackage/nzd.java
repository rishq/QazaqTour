package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class nzd {
    public static final szd a = new szd();
    public static final uzd b;

    static {
        uzd uzdVar = null;
        try {
            uzdVar = (uzd) zzd.class.getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = uzdVar;
    }

    public static final void a(j52 j52Var, j52 j52Var2) {
        int i = j52Var.d;
        while (true) {
            i--;
            if (-1 >= i) {
                return;
            }
            if (!j52Var2.containsKey((String) j52Var.l(i))) {
                j52Var.j(i);
            }
        }
    }

    public static final void b(int i, ArrayList arrayList) {
        arrayList.getClass();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((View) it.next()).setVisibility(i);
        }
    }
}
