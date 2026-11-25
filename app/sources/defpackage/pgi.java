package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class pgi extends sgi {
    @Override // defpackage.sgi
    public final void a(long j, Object obj) {
        h5 h5Var = (h5) ((awg) gd10.j(obj, j));
        if (h5Var.b) {
            h5Var.b = false;
        }
    }

    @Override // defpackage.sgi
    public final void b(Object obj, long j, Object obj2) {
        awg awgVarO = (awg) gd10.j(obj, j);
        awg awgVar = (awg) gd10.j(obj2, j);
        int size = awgVarO.size();
        int size2 = awgVar.size();
        if (size > 0 && size2 > 0) {
            if (!((h5) awgVarO).b) {
                awgVarO = awgVarO.o(size2 + size);
            }
            awgVarO.addAll(awgVar);
        }
        if (size > 0) {
            awgVar = awgVarO;
        }
        gd10.q(obj, j, awgVar);
    }

    @Override // defpackage.sgi
    public final List c(long j, Object obj) {
        awg awgVar = (awg) gd10.j(obj, j);
        if (((h5) awgVar).b) {
            return awgVar;
        }
        int size = awgVar.size();
        awg awgVarO = awgVar.o(size == 0 ? 10 : size * 2);
        gd10.q(obj, j, awgVarO);
        return awgVarO;
    }
}
