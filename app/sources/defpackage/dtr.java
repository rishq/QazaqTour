package defpackage;

import android.util.SparseArray;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public enum dtr {
    DEFAULT(0),
    UNMETERED_ONLY(1),
    UNMETERED_OR_DAILY(2),
    FAST_IF_RADIO_AWAKE(3),
    NEVER(4),
    UNRECOGNIZED(-1);

    public final int b;

    static {
        dtr dtrVar = DEFAULT;
        dtr dtrVar2 = UNMETERED_ONLY;
        dtr dtrVar3 = UNMETERED_OR_DAILY;
        dtr dtrVar4 = FAST_IF_RADIO_AWAKE;
        dtr dtrVar5 = NEVER;
        dtr dtrVar6 = UNRECOGNIZED;
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, dtrVar);
        sparseArray.put(1, dtrVar2);
        sparseArray.put(2, dtrVar3);
        sparseArray.put(3, dtrVar4);
        sparseArray.put(4, dtrVar5);
        sparseArray.put(-1, dtrVar6);
    }

    dtr(int i) {
        this.b = i;
    }

    public static dtr forNumber(int i) {
        if (i == 0) {
            return DEFAULT;
        }
        if (i == 1) {
            return UNMETERED_ONLY;
        }
        if (i == 2) {
            return UNMETERED_OR_DAILY;
        }
        if (i == 3) {
            return FAST_IF_RADIO_AWAKE;
        }
        if (i != 4) {
            return null;
        }
        return NEVER;
    }

    public final int getNumber() {
        return this.b;
    }
}
