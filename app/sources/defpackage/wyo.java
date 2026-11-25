package defpackage;

import android.database.DataSetObservable;
import android.database.DataSetObserver;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class wyo {
    public final DataSetObservable a = new DataSetObservable();
    public DataSetObserver b;

    public void b(lm20 lm20Var, int i, Object obj) {
        c(lm20Var, obj);
    }

    public void c(lm20 lm20Var, Object obj) {
        throw new UnsupportedOperationException("Required method destroyItem was not overridden");
    }

    public abstract int d();

    public int e() {
        return -1;
    }

    public abstract Object f(lm20 lm20Var, int i);

    public boolean g(View view, Object obj) {
        return view == obj;
    }

    public void h(Object obj) {
    }
}
