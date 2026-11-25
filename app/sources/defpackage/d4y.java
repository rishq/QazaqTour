package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class d4y {
    public final lvp a(b40 b40Var) {
        b40Var.getClass();
        int iB = yjx.B(this);
        if (iB == 0) {
            return new jvp();
        }
        if (iB != 1) {
            k530.a();
            return null;
        }
        r020.b listItemType = t020.toListItemType(b40Var.getPresentationType());
        long remoteId = b40Var.getRemoteId();
        Long lValueOf = Long.valueOf(remoteId);
        if (remoteId == 0) {
            lValueOf = null;
        }
        long localId = b40Var.getLocalId();
        Integer num = (Integer) ((b4y) this).a.get(xc5.d(new eji(listItemType, lValueOf, localId != 0 ? Long.valueOf(localId) : null)));
        return new kvp(Integer.valueOf(num != null ? num.intValue() : 0));
    }

    public final lvp b(y60 y60Var) {
        y60Var.getClass();
        int iD = yjx.D(this);
        if (iD == 0) {
            return new jvp();
        }
        if (iD == 1) {
            Integer num = (Integer) ((b4y) this).a.get(xc5.d(new eji(r020.b.Trail, Long.valueOf(y60Var.b()), Long.valueOf(y60Var.c()))));
            return new kvp(Integer.valueOf(num != null ? num.intValue() : 0));
        }
        k530.a();
        return null;
    }

    public final boolean c(y60 y60Var) {
        y60Var.getClass();
        lvp lvpVarB = b(y60Var);
        kvp kvpVar = lvpVarB instanceof kvp ? (kvp) lvpVarB : null;
        return (kvpVar != null ? ((Number) kvpVar.a).intValue() : 0) > 0;
    }
}
