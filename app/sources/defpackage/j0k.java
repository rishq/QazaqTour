package defpackage;

import com.qazaqtour.model.MapIdentifier;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class j0k {
    public static final tc5 toComparableMapIdentifier(MapIdentifier mapIdentifier) {
        if (mapIdentifier != null) {
            return new tc5(mapIdentifier);
        }
        return null;
    }

    public static final MapIdentifier toLegacyMapIdentifier(h40 h40Var) {
        h40Var.getClass();
        long jC = h40Var.c();
        long jB = h40Var.b();
        String strD = h40Var.d();
        if (strD == null) {
            strD = null;
        }
        g40 g40VarE = h40Var.e();
        return new MapIdentifier(Long.valueOf(jB), Long.valueOf(jC), g40VarE != null ? Long.valueOf(g40VarE.b()) : null, strD);
    }

    public static final MapIdentifier toMapIdentifier(b40 b40Var) {
        return new MapIdentifier(b40Var != null ? Long.valueOf(b40Var.getRemoteId()) : null, b40Var != null ? Long.valueOf(b40Var.getLocalId()) : null, b40Var != null ? Long.valueOf(b40Var.getTrailId()) : null, b40Var != null ? b40Var.getSlug() : null);
    }
}
