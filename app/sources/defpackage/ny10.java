package defpackage;

import io.ktor.http.LinkHeader;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ny10 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ long c;

    public /* synthetic */ ny10(long j, byte b) {
        this.b = b;
        this.c = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Exception {
        long j;
        byte b = this.b;
        Object m020Var = null;
        long j2 = this.c;
        switch (b) {
            case 0:
                ofu ofuVar = (ofu) obj;
                ofuVar.getClass();
                ufu ufuVarI1 = ofuVar.i1("SELECT * FROM userlists WHERE _id = ? LIMIT 1");
                try {
                    ufuVarI1.p(1, j2);
                    int iG = syi.G(ufuVarI1, "_id");
                    int iG2 = syi.G(ufuVarI1, "remote_id");
                    int iG3 = syi.G(ufuVarI1, "created_at");
                    int iG4 = syi.G(ufuVarI1, "updated_at");
                    int iG5 = syi.G(ufuVarI1, "user_id");
                    int iG6 = syi.G(ufuVarI1, "name");
                    int iG7 = syi.G(ufuVarI1, "description");
                    int iG8 = syi.G(ufuVarI1, LinkHeader.Parameters.Type);
                    int iG9 = syi.G(ufuVarI1, "needs_reorder");
                    int iG10 = syi.G(ufuVarI1, "sort_order");
                    int iG11 = syi.G(ufuVarI1, "privacy_level");
                    int iG12 = syi.G(ufuVarI1, "isCollaborative");
                    int iG13 = syi.G(ufuVarI1, "isMarkedForSync");
                    int iG14 = syi.G(ufuVarI1, "isMarkedForDeletion");
                    int iG15 = syi.G(ufuVarI1, "ownerId");
                    if (ufuVarI1.g1()) {
                        m020Var = new m020(ufuVarI1.getLong(iG), ufuVarI1.getLong(iG2), ufuVarI1.isNull(iG3) ? null : ufuVarI1.Q0(iG3), ufuVarI1.isNull(iG4) ? null : ufuVarI1.Q0(iG4), ufuVarI1.getLong(iG5), ufuVarI1.Q0(iG6), ufuVarI1.isNull(iG7) ? null : ufuVarI1.Q0(iG7), s7x.f(ufuVarI1.Q0(iG8)), ((int) ufuVarI1.getLong(iG9)) != 0, ufuVarI1.isNull(iG10) ? null : Integer.valueOf((int) ufuVarI1.getLong(iG10)), l7r.b(ufuVarI1.Q0(iG11)), ((int) ufuVarI1.getLong(iG12)) != 0, ((int) ufuVarI1.getLong(iG13)) != 0, ((int) ufuVarI1.getLong(iG14)) != 0, ufuVarI1.getLong(iG15));
                    }
                    return m020Var;
                } finally {
                    ufuVarI1.close();
                }
            case 1:
                ofu ofuVar2 = (ofu) obj;
                ofuVar2.getClass();
                ufu ufuVarI2 = ofuVar2.i1("SELECT * FROM userlists WHERE _id = ? LIMIT 1");
                try {
                    ufuVarI2.p(1, j2);
                    int iG16 = syi.G(ufuVarI2, "_id");
                    int iG17 = syi.G(ufuVarI2, "remote_id");
                    int iG18 = syi.G(ufuVarI2, "created_at");
                    int iG19 = syi.G(ufuVarI2, "updated_at");
                    int iG20 = syi.G(ufuVarI2, "user_id");
                    int iG21 = syi.G(ufuVarI2, "name");
                    int iG22 = syi.G(ufuVarI2, "description");
                    int iG23 = syi.G(ufuVarI2, LinkHeader.Parameters.Type);
                    int iG24 = syi.G(ufuVarI2, "needs_reorder");
                    int iG25 = syi.G(ufuVarI2, "sort_order");
                    int iG26 = syi.G(ufuVarI2, "privacy_level");
                    int iG27 = syi.G(ufuVarI2, "isCollaborative");
                    int iG28 = syi.G(ufuVarI2, "isMarkedForSync");
                    int iG29 = syi.G(ufuVarI2, "isMarkedForDeletion");
                    int iG30 = syi.G(ufuVarI2, "ownerId");
                    if (ufuVarI2.g1()) {
                        m020Var = new m020(ufuVarI2.getLong(iG16), ufuVarI2.getLong(iG17), ufuVarI2.isNull(iG18) ? null : ufuVarI2.Q0(iG18), ufuVarI2.isNull(iG19) ? null : ufuVarI2.Q0(iG19), ufuVarI2.getLong(iG20), ufuVarI2.Q0(iG21), ufuVarI2.isNull(iG22) ? null : ufuVarI2.Q0(iG22), s7x.f(ufuVarI2.Q0(iG23)), ((int) ufuVarI2.getLong(iG24)) != 0, ufuVarI2.isNull(iG25) ? null : Integer.valueOf((int) ufuVarI2.getLong(iG25)), l7r.b(ufuVarI2.Q0(iG26)), ((int) ufuVarI2.getLong(iG27)) != 0, ((int) ufuVarI2.getLong(iG28)) != 0, ((int) ufuVarI2.getLong(iG29)) != 0, ufuVarI2.getLong(iG30));
                    }
                    return m020Var;
                } finally {
                    ufuVarI2.close();
                }
            case 2:
                ofu ofuVar3 = (ofu) obj;
                ofuVar3.getClass();
                ufu ufuVarI3 = ofuVar3.i1("DELETE FROM userlists WHERE _id = ?");
                try {
                    ufuVarI3.p(1, j2);
                    ufuVarI3.g1();
                    return Unit.a;
                } finally {
                    ufuVarI3.close();
                }
            case 3:
                ofu ofuVar4 = (ofu) obj;
                ofuVar4.getClass();
                ufu ufuVarI4 = ofuVar4.i1("UPDATE userlists SET isMarkedForDeletion= 1 WHERE remote_id = ?");
                try {
                    ufuVarI4.p(1, j2);
                    ufuVarI4.g1();
                    return Unit.a;
                } finally {
                    ufuVarI4.close();
                }
            case 4:
                ofu ofuVar5 = (ofu) obj;
                ofuVar5.getClass();
                ufu ufuVarI5 = ofuVar5.i1("SELECT * FROM userlists WHERE user_id = ? AND isMarkedForDeletion = 0");
                try {
                    ufuVarI5.p(1, j2);
                    int iG31 = syi.G(ufuVarI5, "_id");
                    int iG32 = syi.G(ufuVarI5, "remote_id");
                    int iG33 = syi.G(ufuVarI5, "created_at");
                    int iG34 = syi.G(ufuVarI5, "updated_at");
                    int iG35 = syi.G(ufuVarI5, "user_id");
                    int iG36 = syi.G(ufuVarI5, "name");
                    int iG37 = syi.G(ufuVarI5, "description");
                    int iG38 = syi.G(ufuVarI5, LinkHeader.Parameters.Type);
                    int iG39 = syi.G(ufuVarI5, "needs_reorder");
                    int iG40 = syi.G(ufuVarI5, "sort_order");
                    int iG41 = syi.G(ufuVarI5, "privacy_level");
                    int iG42 = syi.G(ufuVarI5, "isCollaborative");
                    int iG43 = syi.G(ufuVarI5, "isMarkedForSync");
                    int iG44 = syi.G(ufuVarI5, "isMarkedForDeletion");
                    int iG45 = syi.G(ufuVarI5, "ownerId");
                    ArrayList arrayList = new ArrayList();
                    while (ufuVarI5.g1()) {
                        long j3 = ufuVarI5.getLong(iG31);
                        int i = iG31;
                        int i2 = iG32;
                        int i3 = iG45;
                        arrayList.add(new m020(j3, ufuVarI5.getLong(iG32), ufuVarI5.isNull(iG33) ? null : ufuVarI5.Q0(iG33), ufuVarI5.isNull(iG34) ? null : ufuVarI5.Q0(iG34), ufuVarI5.getLong(iG35), ufuVarI5.Q0(iG36), ufuVarI5.isNull(iG37) ? null : ufuVarI5.Q0(iG37), s7x.f(ufuVarI5.Q0(iG38)), ((int) ufuVarI5.getLong(iG39)) != 0, ufuVarI5.isNull(iG40) ? null : Integer.valueOf((int) ufuVarI5.getLong(iG40)), l7r.b(ufuVarI5.Q0(iG41)), ((int) ufuVarI5.getLong(iG42)) != 0, ((int) ufuVarI5.getLong(iG43)) != 0, ((int) ufuVarI5.getLong(iG44)) != 0, ufuVarI5.getLong(i3)));
                        iG45 = i3;
                        iG32 = i2;
                        iG31 = i;
                        break;
                    }
                    return arrayList;
                } finally {
                    ufuVarI5.close();
                }
            case 5:
                ofu ofuVar6 = (ofu) obj;
                ofuVar6.getClass();
                ufu ufuVarI6 = ofuVar6.i1("SELECT * FROM UserListItem2 WHERE listLocalId=? AND markedForDeletion = 0");
                try {
                    ufuVarI6.p(1, j2);
                    int iG46 = syi.G(ufuVarI6, "id");
                    int iG47 = syi.G(ufuVarI6, "remoteId");
                    int iG48 = syi.G(ufuVarI6, r020.LIST_LOCAL_ID_COLUMN);
                    int iG49 = syi.G(ufuVarI6, LinkHeader.Parameters.Type);
                    int iG50 = syi.G(ufuVarI6, r020.ITEM_REMOTE_ID_COLUMN);
                    int iG51 = syi.G(ufuVarI6, "itemLocalId");
                    int iG52 = syi.G(ufuVarI6, "sortOrder");
                    int iG53 = syi.G(ufuVarI6, "markedForSync");
                    int iG54 = syi.G(ufuVarI6, r020.MARKED_FOR_DELETION_COLUMN);
                    int iG55 = syi.G(ufuVarI6, "createdAt");
                    int iG56 = syi.G(ufuVarI6, "updatedAt");
                    ArrayList arrayList2 = new ArrayList();
                    while (ufuVarI6.g1()) {
                        long j4 = ufuVarI6.getLong(iG46);
                        Long lValueOf = ufuVarI6.isNull(iG47) ? null : Long.valueOf(ufuVarI6.getLong(iG47));
                        long j5 = ufuVarI6.getLong(iG48);
                        String strQ0 = ufuVarI6.Q0(iG49);
                        c120.a aVar = c120.Companion;
                        int i4 = iG48;
                        int i5 = iG47;
                        arrayList2.add(new r020(j4, lValueOf, j5, aVar.toListItemType(strQ0), ufuVarI6.isNull(iG50) ? null : Long.valueOf(ufuVarI6.getLong(iG50)), ufuVarI6.isNull(iG51) ? null : Long.valueOf(ufuVarI6.getLong(iG51)), ufuVarI6.getLong(iG52), ((int) ufuVarI6.getLong(iG53)) != 0, ((int) ufuVarI6.getLong(iG54)) != 0, aVar.instantFromIsoDateTimeString(ufuVarI6.isNull(iG55) ? null : ufuVarI6.Q0(iG55)), aVar.instantFromIsoDateTimeString(ufuVarI6.isNull(iG56) ? null : ufuVarI6.Q0(iG56))));
                        iG47 = i5;
                        iG48 = i4;
                        break;
                    }
                    return arrayList2;
                } finally {
                    ufuVarI6.close();
                }
            case 6:
                ofu ofuVar7 = (ofu) obj;
                ofuVar7.getClass();
                ufu ufuVarI7 = ofuVar7.i1("DELETE FROM UserListItem2 WHERE listLocalId = ?");
                try {
                    ufuVarI7.p(1, j2);
                    ufuVarI7.g1();
                    return Integer.valueOf(swi.z(ofuVar7));
                } finally {
                    ufuVarI7.close();
                }
            case 7:
                ofu ofuVar8 = (ofu) obj;
                ofuVar8.getClass();
                ufu ufuVarI8 = ofuVar8.i1("SELECT MAX(sortOrder) FROM UserListItem2 WHERE listLocalId = ?");
                try {
                    ufuVarI8.p(1, j2);
                    if (ufuVarI8.g1()) {
                        j = ufuVarI8.getLong(0);
                        break;
                    } else {
                        j = 0;
                    }
                    return Long.valueOf(j);
                } finally {
                    ufuVarI8.close();
                }
            case 8:
                ofu ofuVar9 = (ofu) obj;
                ofuVar9.getClass();
                ufu ufuVarI9 = ofuVar9.i1("DELETE FROM UserListItem2 WHERE listLocalId = ?");
                try {
                    ufuVarI9.p(1, j2);
                    ufuVarI9.g1();
                    return Unit.a;
                } finally {
                    ufuVarI9.close();
                }
            default:
                ofu ofuVar10 = (ofu) obj;
                ofuVar10.getClass();
                ufu ufuVarI10 = ofuVar10.i1("SELECT * FROM UserListItem2 WHERE id=?");
                try {
                    ufuVarI10.p(1, j2);
                    int iG57 = syi.G(ufuVarI10, "id");
                    int iG58 = syi.G(ufuVarI10, "remoteId");
                    int iG59 = syi.G(ufuVarI10, r020.LIST_LOCAL_ID_COLUMN);
                    int iG60 = syi.G(ufuVarI10, LinkHeader.Parameters.Type);
                    int iG61 = syi.G(ufuVarI10, r020.ITEM_REMOTE_ID_COLUMN);
                    int iG62 = syi.G(ufuVarI10, "itemLocalId");
                    int iG63 = syi.G(ufuVarI10, "sortOrder");
                    int iG64 = syi.G(ufuVarI10, "markedForSync");
                    int iG65 = syi.G(ufuVarI10, r020.MARKED_FOR_DELETION_COLUMN);
                    int iG66 = syi.G(ufuVarI10, "createdAt");
                    int iG67 = syi.G(ufuVarI10, "updatedAt");
                    if (ufuVarI10.g1()) {
                        long j6 = ufuVarI10.getLong(iG57);
                        Long lValueOf2 = ufuVarI10.isNull(iG58) ? null : Long.valueOf(ufuVarI10.getLong(iG58));
                        long j7 = ufuVarI10.getLong(iG59);
                        String strQ1 = ufuVarI10.Q0(iG60);
                        c120.a aVar2 = c120.Companion;
                        m020Var = new r020(j6, lValueOf2, j7, aVar2.toListItemType(strQ1), ufuVarI10.isNull(iG61) ? null : Long.valueOf(ufuVarI10.getLong(iG61)), ufuVarI10.isNull(iG62) ? null : Long.valueOf(ufuVarI10.getLong(iG62)), ufuVarI10.getLong(iG63), ((int) ufuVarI10.getLong(iG64)) != 0, ((int) ufuVarI10.getLong(iG65)) != 0, aVar2.instantFromIsoDateTimeString(ufuVarI10.isNull(iG66) ? null : ufuVarI10.Q0(iG66)), aVar2.instantFromIsoDateTimeString(ufuVarI10.isNull(iG67) ? null : ufuVarI10.Q0(iG67)));
                    }
                    return m020Var;
                } finally {
                    ufuVarI10.close();
                }
        }
    }

    public /* synthetic */ ny10(long j, py10 py10Var, byte b) {
        this.b = b;
        this.c = j;
    }
}
