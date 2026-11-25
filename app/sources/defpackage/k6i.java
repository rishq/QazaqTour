package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class k6i {
    public static final l80 a(c900 c900Var) {
        double length = c900Var != null ? c900Var.getLength() : 0.0d;
        k80 k80Var = new k80(c900Var != null ? c900Var.getElevationStart() : 0.0d, c900Var != null ? c900Var.getElevationGain() : 0.0d, c900Var != null ? c900Var.getElevationMax() : 0.0d);
        vu9 vu9Var = wu9.c;
        long jF0 = bb20.F0(c900Var != null ? c900Var.getDurationMinutes() : 0.0d, cv9.MINUTES);
        j80 j80Var = null;
        String averageTimeValue = c900Var != null ? c900Var.getAverageTimeValue() : null;
        String averageTimeUnit = c900Var != null ? c900Var.getAverageTimeUnit() : null;
        if (averageTimeValue != null && averageTimeUnit != null) {
            j80Var = new j80(averageTimeValue, averageTimeUnit);
        }
        return new l80(length, k80Var, jF0, j80Var);
    }

    public static final g70 b(ggz ggzVar) {
        ggzVar.getClass();
        ggz.b attributeType = ggzVar.getAttributeType();
        switch (attributeType == null ? -1 : j6i.a[attributeType.ordinal()]) {
            case 1:
                boolean zIsActive = ggzVar.isActive();
                String name = ggzVar.getName();
                name.getClass();
                long localId = ggzVar.getLocalId();
                int sortOrder = ggzVar.getSortOrder();
                String uid = ggzVar.getUid();
                uid.getClass();
                return new z60(name, uid, zIsActive, sortOrder, localId);
            case 2:
                boolean zIsActive2 = ggzVar.isActive();
                String name2 = ggzVar.getName();
                name2.getClass();
                long localId2 = ggzVar.getLocalId();
                int sortOrder2 = ggzVar.getSortOrder();
                String uid2 = ggzVar.getUid();
                uid2.getClass();
                return new b70(name2, uid2, zIsActive2, sortOrder2, localId2);
            case 3:
                boolean zIsActive3 = ggzVar.isActive();
                String name3 = ggzVar.getName();
                name3.getClass();
                long localId3 = ggzVar.getLocalId();
                int sortOrder3 = ggzVar.getSortOrder();
                String uid3 = ggzVar.getUid();
                uid3.getClass();
                return new c70(name3, uid3, zIsActive3, sortOrder3, localId3);
            case 4:
                boolean zIsActive4 = ggzVar.isActive();
                String name4 = ggzVar.getName();
                name4.getClass();
                long localId4 = ggzVar.getLocalId();
                int sortOrder4 = ggzVar.getSortOrder();
                String uid4 = ggzVar.getUid();
                uid4.getClass();
                return new d70(name4, uid4, zIsActive4, sortOrder4, localId4);
            case 5:
                boolean zIsActive5 = ggzVar.isActive();
                String name5 = ggzVar.getName();
                name5.getClass();
                long localId5 = ggzVar.getLocalId();
                int sortOrder5 = ggzVar.getSortOrder();
                String uid5 = ggzVar.getUid();
                uid5.getClass();
                return new e70(name5, uid5, zIsActive5, sortOrder5, localId5);
            case 6:
                boolean zIsActive6 = ggzVar.isActive();
                String name6 = ggzVar.getName();
                name6.getClass();
                long localId6 = ggzVar.getLocalId();
                int sortOrder6 = ggzVar.getSortOrder();
                String uid6 = ggzVar.getUid();
                uid6.getClass();
                return new a70(name6, uid6, zIsActive6, sortOrder6, localId6);
            default:
                return f70.c;
        }
    }
}
