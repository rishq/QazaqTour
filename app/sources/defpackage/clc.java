package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class clc {
    public static final blc replaceConnection(blc blcVar, uz5 uz5Var) {
        blcVar.getClass();
        uz5Var.getClass();
        if (blcVar != null) {
            if (blcVar instanceof xkc) {
                return xkc.copy$default((xkc) blcVar, null, null, null, null, null, uz5Var, null, null, null, 479, null);
            }
            if (blcVar instanceof zkc) {
                return zkc.copy$default((zkc) blcVar, null, null, null, null, null, uz5Var, null, null, null, 479, null);
            }
            if (blcVar instanceof vkc) {
                return vkc.copy$default((vkc) blcVar, null, null, null, null, null, uz5Var, null, null, null, 479, null);
            }
            if (blcVar instanceof ykc) {
                return ykc.copy$default((ykc) blcVar, null, null, null, null, null, null, uz5Var, null, 191, null);
            }
            if (blcVar instanceof ukc) {
                return ukc.copy$default((ukc) blcVar, null, null, null, null, null, null, uz5Var, null, null, null, null, null, 4031, null);
            }
            if (blcVar instanceof wkc) {
                return wkc.copy$default((wkc) blcVar, null, null, null, null, null, uz5Var, null, null, null, null, 991, null);
            }
            if (blcVar instanceof alc) {
                return blcVar;
            }
        }
        k530.a();
        return null;
    }

    public static final lr10 toDomainConnection(blc blcVar) {
        blcVar.getClass();
        uz5 connection = blcVar.getConnection();
        if (connection != null) {
            Object domain$default = s06.toDomain$default(connection, null, 1, null);
            if (gct.b(domain$default) == null) {
                return (lr10) domain$default;
            }
        }
        return null;
    }
}
