package defpackage;

import android.util.SparseArray;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public enum uf5 {
    NOT_SET(0),
    EVENT_OVERRIDE(5);

    public static final SparseArray c;
    public final byte b;

    static {
        uf5 uf5Var = NOT_SET;
        uf5 uf5Var2 = EVENT_OVERRIDE;
        SparseArray sparseArray = new SparseArray();
        c = sparseArray;
        sparseArray.put(0, uf5Var);
        sparseArray.put(5, uf5Var2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    uf5(int i) {
        this.b = i;
    }

    public static uf5 forNumber(int i) {
        return (uf5) c.get(i);
    }

    public int getValue() {
        return this.b;
    }
}
