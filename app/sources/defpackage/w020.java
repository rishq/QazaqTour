package defpackage;

import io.ktor.http.LinkHeader;
import java.time.Instant;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class w020 implements Function1 {
    public final /* synthetic */ byte b;

    public /* synthetic */ w020(byte b) {
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Exception {
        switch (this.b) {
            case 0:
                ofu ofuVar = (ofu) obj;
                ofuVar.getClass();
                ufu ufuVarI1 = ofuVar.i1("SELECT * FROM UserListItem2 WHERE markedForSync <> 0 OR markedForDeletion <> 0");
                try {
                    int iT = iyi.t(ufuVarI1, "id");
                    int iT2 = iyi.t(ufuVarI1, "remoteId");
                    int iT3 = iyi.t(ufuVarI1, r020.LIST_LOCAL_ID_COLUMN);
                    int iT4 = iyi.t(ufuVarI1, LinkHeader.Parameters.Type);
                    int iT5 = iyi.t(ufuVarI1, r020.ITEM_REMOTE_ID_COLUMN);
                    int iT6 = iyi.t(ufuVarI1, "itemLocalId");
                    int iT7 = iyi.t(ufuVarI1, "sortOrder");
                    int iT8 = iyi.t(ufuVarI1, "markedForSync");
                    int iT9 = iyi.t(ufuVarI1, r020.MARKED_FOR_DELETION_COLUMN);
                    int iT10 = iyi.t(ufuVarI1, "createdAt");
                    int iT11 = iyi.t(ufuVarI1, "updatedAt");
                    ArrayList arrayList = new ArrayList();
                    while (ufuVarI1.g1()) {
                        long j = ufuVarI1.getLong(iT);
                        String strQ0 = null;
                        Long lValueOf = ufuVarI1.isNull(iT2) ? null : Long.valueOf(ufuVarI1.getLong(iT2));
                        long j2 = ufuVarI1.getLong(iT3);
                        String strQ1 = ufuVarI1.Q0(iT4);
                        c120.a aVar = c120.Companion;
                        r020.b listItemType = aVar.toListItemType(strQ1);
                        Long lValueOf2 = ufuVarI1.isNull(iT5) ? null : Long.valueOf(ufuVarI1.getLong(iT5));
                        Long lValueOf3 = ufuVarI1.isNull(iT6) ? null : Long.valueOf(ufuVarI1.getLong(iT6));
                        long j3 = ufuVarI1.getLong(iT7);
                        int i = iT2;
                        int i2 = iT3;
                        boolean z = ((int) ufuVarI1.getLong(iT8)) != 0;
                        int i3 = iT4;
                        boolean z2 = ((int) ufuVarI1.getLong(iT9)) != 0;
                        Instant instantInstantFromIsoDateTimeString = aVar.instantFromIsoDateTimeString(ufuVarI1.isNull(iT10) ? null : ufuVarI1.Q0(iT10));
                        if (!ufuVarI1.isNull(iT11)) {
                            strQ0 = ufuVarI1.Q0(iT11);
                        }
                        arrayList.add(new r020(j, lValueOf, j2, listItemType, lValueOf2, lValueOf3, j3, z, z2, instantInstantFromIsoDateTimeString, aVar.instantFromIsoDateTimeString(strQ0)));
                        iT4 = i3;
                        iT3 = i2;
                        iT2 = i;
                        break;
                    }
                    return arrayList;
                } finally {
                    ufuVarI1.close();
                }
            case 1:
                return new we1(((Float) obj).floatValue());
            case 2:
                return new we1(((Integer) obj).intValue());
            case 3:
                return Integer.valueOf((int) ((we1) obj).a);
            case 4:
                return new we1(((fp9) obj).b);
            case 5:
                return new fp9(((we1) obj).a);
            case 6:
                hp9 hp9Var = (hp9) obj;
                return new xe1(Float.intBitsToFloat((int) (hp9Var.a >> 32)), Float.intBitsToFloat((int) (4294967295L & hp9Var.a)));
            case 7:
                xe1 xe1Var = (xe1) obj;
                return new hp9((((long) Float.floatToRawIntBits(xe1Var.b)) & 4294967295L) | (((long) Float.floatToRawIntBits(xe1Var.a)) << 32));
            case 8:
                bhw bhwVar = (bhw) obj;
                return new xe1(Float.intBitsToFloat((int) (bhwVar.a >> 32)), Float.intBitsToFloat((int) (4294967295L & bhwVar.a)));
            case 9:
                xe1 xe1Var2 = (xe1) obj;
                return new bhw((((long) Float.floatToRawIntBits(xe1Var2.b)) & 4294967295L) | (((long) Float.floatToRawIntBits(xe1Var2.a)) << 32));
            case 10:
                z1o z1oVar = (z1o) obj;
                return new xe1(Float.intBitsToFloat((int) (z1oVar.a >> 32)), Float.intBitsToFloat((int) (4294967295L & z1oVar.a)));
            case 11:
                xe1 xe1Var3 = (xe1) obj;
                return new z1o((((long) Float.floatToRawIntBits(xe1Var3.b)) & 4294967295L) | (((long) Float.floatToRawIntBits(xe1Var3.a)) << 32));
            case 12:
                long j4 = ((mug) obj).a;
                return new xe1((int) (j4 >> 32), (int) (4294967295L & j4));
            case 13:
                xe1 xe1Var4 = (xe1) obj;
                return new mug((((long) Math.round(xe1Var4.b)) & 4294967295L) | (((long) Math.round(xe1Var4.a)) << 32));
            case 14:
                long j5 = ((uug) obj).a;
                return new xe1((int) (j5 >> 32), (int) (4294967295L & j5));
            case 15:
                xe1 xe1Var5 = (xe1) obj;
                int iRound = Math.round(xe1Var5.a);
                if (iRound < 0) {
                    iRound = 0;
                }
                int iRound2 = Math.round(xe1Var5.b);
                return new uug((((long) (iRound2 < 0 ? 0 : iRound2)) & 4294967295L) | (((long) iRound) << 32));
            case 16:
                zis zisVar = (zis) obj;
                return new ze1(zisVar.a, zisVar.b, zisVar.c, zisVar.d);
            case 17:
                ze1 ze1Var = (ze1) obj;
                return new zis(ze1Var.a, ze1Var.b, ze1Var.c, ze1Var.d);
            default:
                return Float.valueOf(((we1) obj).a);
        }
    }
}
