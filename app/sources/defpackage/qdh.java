package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class qdh extends mxc {
    @Override // defpackage.mxc
    public final void e(oqp oqpVar) throws IOException {
        oqpVar.getClass();
        if (oqpVar.toFile().mkdir()) {
            return;
        }
        c78 c78VarM = m(oqpVar);
        if (c78VarM == null || !c78VarM.c) {
            k530.e(oqpVar, "failed to create directory: ");
        }
    }

    public String toString() {
        return "JvmSystemFileSystem";
    }
}
