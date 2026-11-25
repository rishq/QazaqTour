package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public enum blh {
    UNKNOWN(0),
    CLASS(1),
    FILE_FACADE(2),
    SYNTHETIC_CLASS(3),
    MULTIFILE_CLASS(4),
    MULTIFILE_CLASS_PART(5);

    public static final alh Companion = new alh();
    public static final LinkedHashMap c;
    public final byte b;

    static {
        blh[] blhVarArrValues = values();
        int iA = rjk.a(blhVarArrValues.length);
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA < 16 ? 16 : iA);
        for (blh blhVar : blhVarArrValues) {
            linkedHashMap.put(Integer.valueOf(blhVar.b), blhVar);
        }
        c = linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    blh(int i) {
        this.b = i;
    }

    public static final blh getById(int i) {
        Companion.getClass();
        blh blhVar = (blh) c.get(Integer.valueOf(i));
        return blhVar == null ? UNKNOWN : blhVar;
    }
}
