package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ugi implements tgi {
    public final void a(long j, Object obj) {
        i5 i5Var = (i5) ((bwg) hd10.h(obj, j));
        if (i5Var.b) {
            i5Var.b = false;
        }
    }

    public final void b(Object obj, long j, Object obj2) {
        bwg bwgVarN = (bwg) hd10.h(obj, j);
        bwg bwgVar = (bwg) hd10.h(obj2, j);
        int size = bwgVarN.size();
        int size2 = bwgVar.size();
        if (size > 0 && size2 > 0) {
            if (!((i5) bwgVarN).b) {
                bwgVarN = ((vnr) bwgVarN).n(size2 + size);
            }
            bwgVarN.addAll(bwgVar);
        }
        if (size > 0) {
            bwgVar = bwgVarN;
        }
        hd10.o(obj, j, bwgVar);
    }

    public final bwg c(long j, Object obj) {
        bwg bwgVar = (bwg) hd10.h(obj, j);
        if (((i5) bwgVar).b) {
            return bwgVar;
        }
        int size = bwgVar.size();
        vnr vnrVarN = ((vnr) bwgVar).n(size == 0 ? 10 : size * 2);
        hd10.o(obj, j, vnrVarN);
        return vnrVarN;
    }
}
