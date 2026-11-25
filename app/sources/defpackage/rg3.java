package defpackage;

import android.text.Layout;
import com.alltrails.model.rpc.Meta;
import com.alltrails.model.rpc.response.SyncStatusResponse;
import io.ktor.http.LinkHeader;
import java.io.Serializable;
import java.time.Instant;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class rg3 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ rg3(tvh tvhVar, long j, ArrayList arrayList, ArrayList arrayList2) {
        this.b = (byte) 1;
        this.d = tvhVar;
        this.c = j;
        this.e = arrayList;
        this.f = arrayList2;
    }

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
        bm6 bm6Var;
        kvw kvwVar;
        int i;
        String timestamp;
        long j;
        q71 q71Var;
        boolean z;
        q71 q71Var2;
        float fA;
        float fA2;
        byte b = this.b;
        r020 r020Var = null;
        String strQ0 = null;
        long j2 = this.c;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        switch (b) {
            case 0:
                zis zisVar = (zis) obj4;
                els elsVar = (els) obj3;
                long j3 = this.c;
                wz4 wz4Var = (wz4) obj2;
                dvh dvhVar = (dvh) obj;
                dvhVar.a();
                float f = zisVar.a;
                float f2 = zisVar.b;
                m74 m74Var = dvhVar.b;
                ((s0f) m74Var.c.b).C(f, f2);
                try {
                    yr9.k0(dvhVar, (l61) elsVar.b, j3, 0L, 0.0f, wz4Var, 0, 890);
                    return Unit.a;
                } finally {
                    ((s0f) m74Var.c.b).C(-f, -f2);
                }
            case 1:
                tvh tvhVar = (tvh) obj4;
                ArrayList arrayList = (ArrayList) obj3;
                ArrayList arrayList2 = (ArrayList) obj2;
                idq idqVar = (idq) obj;
                idqVar.getClass();
                bm6 bm6Var2 = new bm6(tvhVar == tvh.SingleRow ? b96.h(j2) : 0, 0);
                bm6 bm6Var3 = bm6Var2;
                int i2 = 0;
                for (Object obj5 : arrayList) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        iz4.p();
                        throw null;
                    }
                    jdq jdqVar = (jdq) obj5;
                    int i4 = mq3.b[tvhVar.ordinal()];
                    int i5 = bm6Var3.a;
                    int i6 = bm6Var3.b;
                    if (i4 == 1) {
                        idqVar.h(jdqVar, ((aq3) arrayList2.get(i2)).b == tc.Tertiary ? 0 : i5 - jdqVar.b, i6, 0.0f);
                        bm6Var = new bm6(i5 - jdqVar.b, i6);
                    } else {
                        if (i4 != 2) {
                            k530.a();
                            return null;
                        }
                        idqVar.h(jdqVar, i5, i6, 0.0f);
                        bm6Var = new bm6(i5, i6 + jdqVar.c);
                    }
                    bm6Var3 = bm6Var;
                    i2 = i3;
                }
                return Unit.a;
            case 2:
                ArrayList<x0o> arrayList3 = (ArrayList) obj3;
                hkb hkbVar = (hkb) obj2;
                ((ikb) obj).getClass();
                pw5 pw5Var = ((ekb) obj4).d;
                ArrayList arrayList4 = new ArrayList(jz4.q(10, arrayList3));
                for (x0o w0oVar : arrayList3) {
                    if (w0oVar instanceof w0o) {
                        yiz yizVar = ((w0o) w0oVar).a;
                        if (v30.b(yizVar.l, j2)) {
                            w0oVar = new w0o(yiz.a(yizVar, !yizVar.o, 4161535));
                        }
                    }
                    arrayList4.add(w0oVar);
                }
                i1r i1rVar = hkbVar.d;
                pw5Var.getClass();
                return pw5.u(arrayList4, i1rVar);
            case 3:
                wni wniVar = (wni) obj4;
                lvw lvwVar = (lvw) obj3;
                kvw kvwVar2 = lvwVar.d;
                ihn ihnVar = (ihn) obj2;
                long j4 = this.c;
                SyncStatusResponse syncStatusResponse = (SyncStatusResponse) obj;
                syncStatusResponse.getClass();
                ArrayList arrayList5 = new ArrayList();
                try {
                    try {
                        if (syncStatusResponse == SyncStatusResponse.NONE) {
                            kvwVar = kvwVar2;
                        } else {
                            List<Long> deletedIds = syncStatusResponse.getDeletedIds();
                            yni.r(lvwVar, syncStatusResponse);
                            if (deletedIds != null) {
                                Iterator<Long> it = deletedIds.iterator();
                                int i7 = 0;
                                while (it.hasNext()) {
                                    long jLongValue = it.next().longValue();
                                    try {
                                        try {
                                            jpi jpiVar = ((nni) wniVar.n).a;
                                            jpiVar.getClass();
                                            long j5 = j4;
                                            try {
                                                j4 = j5;
                                                try {
                                                    new de5(new uoi(jpiVar, j5, jLongValue), (byte) 1).k(jpiVar.z).d();
                                                    i7++;
                                                } catch (Exception e) {
                                                    e = e;
                                                    Exception exc = e;
                                                    yni.b.getClass();
                                                    kvw kvwVar3 = kvwVar2;
                                                    tfj.k(kvwVar3, xni.b, "Error processing deleted list Id " + jLongValue, exc, null, null, 24);
                                                    wniVar.C(exc);
                                                    kvwVar2 = kvwVar3;
                                                }
                                            } catch (Exception e2) {
                                                e = e2;
                                                j4 = j5;
                                                Exception exc2 = e;
                                                yni.b.getClass();
                                                kvw kvwVar4 = kvwVar2;
                                                tfj.k(kvwVar4, xni.b, "Error processing deleted list Id " + jLongValue, exc2, null, null, 24);
                                                wniVar.C(exc2);
                                                kvwVar2 = kvwVar4;
                                            }
                                        } catch (Exception e3) {
                                            e = e3;
                                        }
                                    } catch (Exception e4) {
                                        e = e4;
                                    }
                                }
                                kvwVar = kvwVar2;
                                i = i7;
                            } else {
                                kvwVar = kvwVar2;
                                syncStatusResponse.setDeletedIds(y9a.b);
                                i = 0;
                            }
                            HashSet hashSet = new HashSet();
                            List<Long> newIds = syncStatusResponse.getNewIds();
                            if (newIds != null) {
                                hashSet.addAll(newIds);
                            }
                            List<Long> updatedIds = syncStatusResponse.getUpdatedIds();
                            if (updatedIds != null) {
                                hashSet.addAll(updatedIds);
                            }
                            ugn ugnVarH = qgn.t(hashSet).q(new qni(new w94(deletedIds, (byte) 2), (byte) 3)).h(25, 25);
                            gd8 gd8Var = new gd8((Object) arrayList5, (Object) wniVar, (Object) lvwVar, (byte) 28);
                            yni.b.getClass();
                            ln1.D0(ugnVarH, xni.b, "Error retrieving list contents by id", null, gd8Var, 4);
                            Meta meta = syncStatusResponse.getMeta();
                            wniVar.v = (meta == null || (timestamp = meta.getTimestamp()) == null) ? 0L : hyg.e(timestamp).b.getTimeInMillis();
                            wniVar.a(lvwVar, i, arrayList5.size(), hashSet.size());
                        }
                        ihnVar.a();
                    } catch (Exception e5) {
                        e = e5;
                        Exception exc3 = e;
                        yni.b.getClass();
                        tfj.k(kvwVar, xni.b, "Error processing sync status response", exc3, null, null, 24);
                        ihnVar.b(exc3);
                    }
                    break;
                } catch (Exception e6) {
                    e = e6;
                    kvwVar = kvwVar2;
                }
                return Unit.a;
            case 4:
                wni wniVar2 = (wni) obj4;
                ihn ihnVar2 = (ihn) obj3;
                String str = (String) obj2;
                lvw lvwVar2 = (lvw) obj;
                lvwVar2.getClass();
                xni xniVar = yni.b;
                str.getClass();
                kvw kvwVar5 = lvwVar2.d;
                yni.b.getClass();
                tfj.b(kvwVar5, xni.b, "syncServerToDevice - utc timestamp: ".concat(str), null, 12);
                ((iyx) wniVar2.m).a.syncLists(str, syx.a).y(whn.b).r(SyncStatusResponse.NONE).h(new m00(new rg3((Object) wniVar2, (Object) lvwVar2, (Object) ihnVar2, this.c, (byte) 3), (byte) 26), new m00(new pni(ihnVar2, (byte) 0), (byte) 27));
                ihnVar2.a();
                return Unit.a;
            case 5:
                sfk sfkVar = (sfk) obj4;
                hvp hvpVar = (hvp) obj2;
                Throwable th = (Throwable) obj;
                tfj.k(sfkVar.F, "MapWorker", "Error creating map", th, null, null, 24);
                ((ihn) obj3).b(th);
                sfkVar.z.c(hvpVar, j2);
                hvpVar.b("");
                return Unit.a;
            case 6:
                float[] fArr = (float[]) obj4;
                cls clsVar = (cls) obj3;
                bls blsVar = (bls) obj2;
                j2p j2pVar = (j2p) obj;
                int i8 = j2pVar.b;
                q71 q71Var3 = j2pVar.a;
                int iE = j2pVar.c;
                int iF = i8 > tny.f(j2) ? j2pVar.b : tny.f(j2);
                if (iE >= tny.e(j2)) {
                    iE = tny.e(j2);
                }
                long jA = uny.a(j2pVar.d(iF), j2pVar.d(iE));
                int i9 = clsVar.b;
                bny bnyVar = q71Var3.d;
                int iF2 = tny.f(jA);
                int iE2 = tny.e(jA);
                Layout layout = bnyVar.f;
                int length = layout.getText().length();
                if (iF2 < 0) {
                    hmg.a("startOffset must be > 0");
                }
                if (iF2 >= length) {
                    hmg.a("startOffset must be less than text length");
                }
                if (iE2 <= iF2) {
                    hmg.a("endOffset must be greater than startOffset");
                }
                if (iE2 > length) {
                    hmg.a("endOffset must be smaller or equal to text length");
                }
                if (fArr.length - i9 < (iE2 - iF2) * 4) {
                    hmg.a("array.size - arrayStart must be greater or equal than (endOffset - startOffset) * 4");
                }
                int lineForOffset = layout.getLineForOffset(iF2);
                int lineForOffset2 = layout.getLineForOffset(iE2 - 1);
                q0g q0gVar = new q0g(bnyVar);
                if (lineForOffset <= lineForOffset2) {
                    while (true) {
                        int lineStart = layout.getLineStart(lineForOffset);
                        int iF3 = bnyVar.f(lineForOffset);
                        int iMax = Math.max(iF2, lineStart);
                        int iMin = Math.min(iE2, iF3);
                        float fG = bnyVar.g(lineForOffset);
                        float fE = bnyVar.e(lineForOffset);
                        j = jA;
                        boolean z2 = true;
                        boolean z3 = layout.getParagraphDirection(lineForOffset) == 1;
                        while (iMax < iMin) {
                            boolean zIsRtlCharAt = layout.isRtlCharAt(iMax);
                            if (!z3 || zIsRtlCharAt) {
                                z = z3;
                                if (z && zIsRtlCharAt) {
                                    float fA3 = q0gVar.a(false, false, iMax, false);
                                    q71Var2 = q71Var3;
                                    fA2 = q0gVar.a(z2, z2, iMax + 1, false);
                                    fA = fA3;
                                } else {
                                    q71Var2 = q71Var3;
                                    if (z || !zIsRtlCharAt) {
                                        float fA4 = q0gVar.a(false, false, iMax, false);
                                        fA = q0gVar.a(z2, z2, iMax + 1, false);
                                        fA2 = fA4;
                                    } else {
                                        float fA5 = q0gVar.a(false, false, iMax, z2);
                                        fA2 = q0gVar.a(z2, z2, iMax + 1, z2);
                                        fA = fA5;
                                    }
                                }
                            } else {
                                z = z3;
                                float fA6 = q0gVar.a(false, false, iMax, z2);
                                fA = q0gVar.a(z2, z2, iMax + 1, z2);
                                q71Var2 = q71Var3;
                                fA2 = fA6;
                            }
                            fArr[i9] = fA2;
                            fArr[i9 + 1] = fG;
                            fArr[i9 + 2] = fA;
                            fArr[i9 + 3] = fE;
                            i9 += 4;
                            iMax++;
                            z3 = z;
                            q71Var3 = q71Var2;
                            z2 = true;
                        }
                        q71Var = q71Var3;
                        if (lineForOffset != lineForOffset2) {
                            lineForOffset++;
                            jA = j;
                            q71Var3 = q71Var;
                        }
                    }
                } else {
                    j = jA;
                    q71Var = q71Var3;
                }
                int iD = (tny.d(j) * 4) + clsVar.b;
                for (int i10 = clsVar.b; i10 < iD; i10 += 4) {
                    int i11 = i10 + 1;
                    float f3 = fArr[i11];
                    float f4 = blsVar.b;
                    fArr[i11] = f3 + f4;
                    int i12 = i10 + 3;
                    fArr[i12] = fArr[i12] + f4;
                }
                clsVar.b = iD;
                blsVar.b = q71Var.b() + blsVar.b;
                return Unit.a;
            case 7:
                ypr yprVar = (ypr) obj4;
                w5x w5xVar = (w5x) obj3;
                long j6 = this.c;
                v71 v71Var = (v71) obj2;
                yr9 yr9Var = (yr9) obj;
                float fA7 = yprVar.a() / yprVar.c();
                float fMax = (Math.max(Math.min(1.0f, fA7) - 0.4f, 0.0f) * 5.0f) / 3.0f;
                float fAbs = Math.abs(fA7) - 1.0f;
                float f5 = fAbs >= 0.0f ? fAbs : 0.0f;
                if (f5 > 2.0f) {
                    f5 = 2.0f;
                }
                float fPow = (((0.4f * fMax) - 0.25f) + (f5 - (((float) Math.pow(f5, 2.0d)) / 4.0f))) * 0.5f;
                float f6 = fPow * 360.0f;
                float f7 = ((0.8f * fMax) + fPow) * 360.0f;
                float fMin = Math.min(1.0f, fMax);
                i62 i62Var = new i62();
                i62Var.b = f7;
                i62Var.c = fMin;
                float fFloatValue = ((Number) w5xVar.getValue()).floatValue();
                long jH0 = yr9Var.H0();
                rt60 rt60VarB0 = yr9Var.B0();
                long jO = rt60VarB0.o();
                rt60VarB0.k().q();
                try {
                    ((s0f) rt60VarB0.b).z(jH0, fPow);
                    float fX0 = yr9Var.x0(upr.b);
                    float f8 = upr.c;
                    float fX1 = (yr9Var.x0(f8) / 2.0f) + fX0;
                    zis zisVar2 = new zis(Float.intBitsToFloat((int) (o41.y(yr9Var.e()) >> 32)) - fX1, Float.intBitsToFloat((int) (o41.y(yr9Var.e()) & 4294967295L)) - fX1, Float.intBitsToFloat((int) (o41.y(yr9Var.e()) >> 32)) + fX1, Float.intBitsToFloat((int) (o41.y(yr9Var.e()) & 4294967295L)) + fX1);
                    yr9.g0(yr9Var, j6, f6, f7 - f6, zisVar2.e(), zisVar2.d(), fFloatValue, new tdx(yr9Var.x0(f8), 0.0f, 2, 0, null, 26), 768);
                    upr.c(yr9Var, v71Var, zisVar2, j6, fFloatValue, i62Var);
                    return Unit.a;
                } finally {
                    u.D(rt60VarB0, jO);
                }
            default:
                r020.b bVar = (r020.b) obj4;
                Long l = (Long) obj3;
                Long l2 = (Long) obj2;
                ofu ofuVar = (ofu) obj;
                ofuVar.getClass();
                ufu ufuVarI1 = ofuVar.i1("SELECT * FROM UserListItem2 WHERE listLocalId = ? AND type = ? AND (itemRemoteId = ? OR itemLocalId = ?) AND markedForDeletion = 0");
                try {
                    ufuVarI1.p(1, j2);
                    c120.a aVar = c120.Companion;
                    ufuVarI1.I(2, aVar.fromListItemType(bVar));
                    if (l == null) {
                        ufuVarI1.t(3);
                    } else {
                        ufuVarI1.p(3, l.longValue());
                    }
                    if (l2 == null) {
                        ufuVarI1.t(4);
                    } else {
                        ufuVarI1.p(4, l2.longValue());
                    }
                    int iG = syi.G(ufuVarI1, "id");
                    int iG2 = syi.G(ufuVarI1, "remoteId");
                    int iG3 = syi.G(ufuVarI1, r020.LIST_LOCAL_ID_COLUMN);
                    int iG4 = syi.G(ufuVarI1, LinkHeader.Parameters.Type);
                    int iG5 = syi.G(ufuVarI1, r020.ITEM_REMOTE_ID_COLUMN);
                    int iG6 = syi.G(ufuVarI1, "itemLocalId");
                    int iG7 = syi.G(ufuVarI1, "sortOrder");
                    int iG8 = syi.G(ufuVarI1, "markedForSync");
                    int iG9 = syi.G(ufuVarI1, r020.MARKED_FOR_DELETION_COLUMN);
                    int iG10 = syi.G(ufuVarI1, "createdAt");
                    int iG11 = syi.G(ufuVarI1, "updatedAt");
                    if (ufuVarI1.g1()) {
                        long j7 = ufuVarI1.getLong(iG);
                        Long lValueOf = ufuVarI1.isNull(iG2) ? null : Long.valueOf(ufuVarI1.getLong(iG2));
                        long j8 = ufuVarI1.getLong(iG3);
                        r020.b listItemType = aVar.toListItemType(ufuVarI1.Q0(iG4));
                        Long lValueOf2 = ufuVarI1.isNull(iG5) ? null : Long.valueOf(ufuVarI1.getLong(iG5));
                        Long lValueOf3 = ufuVarI1.isNull(iG6) ? null : Long.valueOf(ufuVarI1.getLong(iG6));
                        long j9 = ufuVarI1.getLong(iG7);
                        boolean z4 = ((int) ufuVarI1.getLong(iG8)) != 0;
                        boolean z5 = ((int) ufuVarI1.getLong(iG9)) != 0;
                        Instant instantInstantFromIsoDateTimeString = aVar.instantFromIsoDateTimeString(ufuVarI1.isNull(iG10) ? null : ufuVarI1.Q0(iG10));
                        if (!ufuVarI1.isNull(iG11)) {
                            strQ0 = ufuVarI1.Q0(iG11);
                        }
                        r020Var = new r020(j7, lValueOf, j8, listItemType, lValueOf2, lValueOf3, j9, z4, z5, instantInstantFromIsoDateTimeString, aVar.instantFromIsoDateTimeString(strQ0));
                    }
                    return r020Var;
                } finally {
                    ufuVarI1.close();
                }
        }
    }

    public /* synthetic */ rg3(long j, Serializable serializable, Serializable serializable2, Serializable serializable3, byte b) {
        this.b = b;
        this.c = j;
        this.d = serializable;
        this.e = serializable2;
        this.f = serializable3;
    }

    public /* synthetic */ rg3(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.b = b;
        this.d = obj;
        this.e = obj2;
        this.c = j;
        this.f = obj3;
    }

    public /* synthetic */ rg3(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.b = b;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
        this.c = j;
    }
}
