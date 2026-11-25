package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public interface onx extends Comparable<onx> {
    public static final inx Companion = inx.a;

    static jnx G() {
        Companion.getClass();
        return jnx.INSTANCE;
    }

    default int Z(onx onxVar) {
        onxVar.getClass();
        Companion.getClass();
        boolean z = this instanceof jnx;
        if (z && (onxVar instanceof jnx)) {
            return 0;
        }
        if (z && (onxVar instanceof nnx)) {
            return -1;
        }
        if ((this instanceof nnx) && (onxVar instanceof jnx)) {
            return 1;
        }
        return ((nnx) this).p0() - ((nnx) onxVar).p0();
    }

    String getSerializedName();
}
