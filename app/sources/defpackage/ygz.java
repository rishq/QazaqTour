package defpackage;

import com.qazaqtour.model.MapIdentifier;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public interface ygz {
    static /* synthetic */ void E(ygz ygzVar, y60 y60Var, Integer num, int i) {
        if ((i & 2) != 0) {
            num = null;
        }
        ygzVar.f(y60Var, num, false);
    }

    static /* synthetic */ void H(ygz ygzVar, MapIdentifier mapIdentifier, Integer num, int i) {
        if ((i & 2) != 0) {
            num = null;
        }
        ygzVar.D(mapIdentifier, num, null);
    }

    static /* synthetic */ void v(ygz ygzVar, y60 y60Var, Integer num, int i) {
        if ((i & 2) != 0) {
            num = null;
        }
        ygzVar.z(y60Var, num, false);
    }

    void D(MapIdentifier mapIdentifier, Integer num, q6p q6pVar);

    void f(y60 y60Var, Integer num, boolean z);

    void k(long j);

    void z(y60 y60Var, Integer num, boolean z);
}
