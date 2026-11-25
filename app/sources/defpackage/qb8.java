package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class qb8 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ String c;
    public final /* synthetic */ long[] d;
    public final /* synthetic */ dc8 e;

    public /* synthetic */ qb8(String str, long[] jArr, dc8 dc8Var, byte b) {
        this.b = b;
        this.c = str;
        this.d = jArr;
        this.e = dc8Var;
    }

    /* JADX WARN: Code duplicated, block: B:266:0x07b6  */
    /* JADX WARN: Code duplicated, block: B:267:0x07b9 A[Catch: all -> 0x064b, TryCatch #2 {all -> 0x064b, blocks: (B:206:0x063c, B:208:0x0641, B:211:0x064e, B:212:0x06b3, B:214:0x06b9, B:216:0x06c5, B:218:0x06d2, B:220:0x06dc, B:222:0x06ea, B:223:0x06fc, B:225:0x0702, B:229:0x0721, B:233:0x0734, B:237:0x0740, B:241:0x074f, B:246:0x0761, B:248:0x0767, B:254:0x077b, B:258:0x0787, B:263:0x079c, B:264:0x07a4, B:268:0x07c3, B:270:0x07e3, B:272:0x07f1, B:273:0x080b, B:274:0x0812, B:275:0x0813, B:276:0x081a, B:267:0x07b9, B:262:0x0793, B:257:0x0783, B:245:0x075a, B:240:0x0749, B:232:0x072a, B:228:0x071b), top: B:284:0x063c }] */
    /* JADX WARN: Code duplicated, block: B:270:0x07e3 A[Catch: all -> 0x064b, TryCatch #2 {all -> 0x064b, blocks: (B:206:0x063c, B:208:0x0641, B:211:0x064e, B:212:0x06b3, B:214:0x06b9, B:216:0x06c5, B:218:0x06d2, B:220:0x06dc, B:222:0x06ea, B:223:0x06fc, B:225:0x0702, B:229:0x0721, B:233:0x0734, B:237:0x0740, B:241:0x074f, B:246:0x0761, B:248:0x0767, B:254:0x077b, B:258:0x0787, B:263:0x079c, B:264:0x07a4, B:268:0x07c3, B:270:0x07e3, B:272:0x07f1, B:273:0x080b, B:274:0x0812, B:275:0x0813, B:276:0x081a, B:267:0x07b9, B:262:0x0793, B:257:0x0783, B:245:0x075a, B:240:0x0749, B:232:0x072a, B:228:0x071b), top: B:284:0x063c }] */
    /* JADX WARN: Code duplicated, block: B:272:0x07f1 A[Catch: all -> 0x064b, LOOP:8: B:223:0x06fc->B:272:0x07f1, LOOP_END, TryCatch #2 {all -> 0x064b, blocks: (B:206:0x063c, B:208:0x0641, B:211:0x064e, B:212:0x06b3, B:214:0x06b9, B:216:0x06c5, B:218:0x06d2, B:220:0x06dc, B:222:0x06ea, B:223:0x06fc, B:225:0x0702, B:229:0x0721, B:233:0x0734, B:237:0x0740, B:241:0x074f, B:246:0x0761, B:248:0x0767, B:254:0x077b, B:258:0x0787, B:263:0x079c, B:264:0x07a4, B:268:0x07c3, B:270:0x07e3, B:272:0x07f1, B:273:0x080b, B:274:0x0812, B:275:0x0813, B:276:0x081a, B:267:0x07b9, B:262:0x0793, B:257:0x0783, B:245:0x075a, B:240:0x0749, B:232:0x072a, B:228:0x071b), top: B:284:0x063c }] */
    /* JADX WARN: Code duplicated, block: B:307:0x0813 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:308:0x080b A[SYNTHETIC] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Exception {
        int i;
        nmq nmqVar;
        int i2;
        int i3;
        Double dValueOf;
        dra draVar;
        int i4;
        Object objC;
        List list;
        int i5;
        Object objC2;
        Object obj2;
        byte b = this.b;
        dc8 dc8Var = this.e;
        long[] jArr = this.d;
        String str = this.c;
        switch (b) {
            case 0:
                dc8 dc8Var2 = dc8Var;
                ofu ofuVar = (ofu) obj;
                ofuVar.getClass();
                ufu ufuVarI1 = ofuVar.i1(str);
                try {
                    int i6 = 1;
                    for (long j : jArr) {
                        ufuVarI1.p(i6, j);
                        i6++;
                    }
                    int iG = syi.G(ufuVarI1, "_rowId");
                    int iG2 = syi.G(ufuVarI1, "canonical_poi_id");
                    int iG3 = syi.G(ufuVarI1, "name");
                    int iG4 = syi.G(ufuVarI1, "poiType");
                    int iG5 = syi.G(ufuVarI1, "poiTypeLabel");
                    int iG6 = syi.G(ufuVarI1, "popularity");
                    int iG7 = syi.G(ufuVarI1, "hasProfilePhoto");
                    int iG8 = syi.G(ufuVarI1, "category");
                    int iG9 = syi.G(ufuVarI1, "locationLabel");
                    int iG10 = syi.G(ufuVarI1, "descriptionText");
                    int iG11 = syi.G(ufuVarI1, "descriptionAttribution");
                    int iG12 = syi.G(ufuVarI1, "latitude");
                    int iG13 = syi.G(ufuVarI1, "longitude");
                    int iG14 = syi.G(ufuVarI1, "altitude");
                    int i7 = iG12;
                    qjj qjjVar = new qjj((Object) null);
                    int i8 = iG11;
                    qjj qjjVar2 = new qjj((Object) null);
                    while (ufuVarI1.g1()) {
                        dc8 dc8Var3 = dc8Var2;
                        long j2 = ufuVarI1.getLong(iG2);
                        if (!qjjVar.b(j2)) {
                            qjjVar.g(j2, new ArrayList());
                        }
                        long j3 = ufuVarI1.getLong(iG2);
                        if (!qjjVar2.b(j3)) {
                            qjjVar2.g(j3, new ArrayList());
                        }
                        iG10 = iG10;
                        dc8Var2 = dc8Var3;
                    }
                    int i9 = iG10;
                    ufuVarI1.reset();
                    dc8Var2.p(ofuVar, qjjVar);
                    dc8Var2.i(ofuVar, qjjVar2);
                    ArrayList arrayList = new ArrayList();
                    while (ufuVarI1.g1()) {
                        long j4 = ufuVarI1.getLong(iG);
                        long j5 = ufuVarI1.getLong(iG2);
                        String strQ0 = ufuVarI1.Q0(iG3);
                        String strQ1 = ufuVarI1.Q0(iG4);
                        String strQ2 = ufuVarI1.isNull(iG5) ? null : ufuVarI1.Q0(iG5);
                        Double dValueOf2 = ufuVarI1.isNull(iG6) ? null : Double.valueOf(ufuVarI1.getDouble(iG6));
                        boolean z = ((int) ufuVarI1.getLong(iG7)) != 0;
                        String strQ3 = ufuVarI1.isNull(iG8) ? null : ufuVarI1.Q0(iG8);
                        String strQ4 = ufuVarI1.isNull(iG9) ? null : ufuVarI1.Q0(iG9);
                        int i10 = i9;
                        if (ufuVarI1.isNull(i10)) {
                            i = i8;
                            if (ufuVarI1.isNull(i)) {
                                iG = iG;
                                nmqVar = null;
                            }
                            int i11 = i7;
                            double d = ufuVarI1.getDouble(i11);
                            i2 = iG13;
                            double d2 = ufuVarI1.getDouble(i2);
                            i3 = iG14;
                            if (ufuVarI1.isNull(i3)) {
                                dValueOf = null;
                            } else {
                                dValueOf = Double.valueOf(ufuVarI1.getDouble(i3));
                            }
                            draVar = new dra(j4, j5, strQ0, nmqVar, strQ1, strQ2, new smq(d, d2, dValueOf), dValueOf2, z, strQ3, strQ4);
                            i7 = i11;
                            i4 = i;
                            objC = qjjVar.c(ufuVarI1.getLong(iG2));
                            if (objC != null) {
                                throw new IllegalStateException("Required value was null.");
                            }
                            list = (List) objC;
                            i5 = iG5;
                            objC2 = qjjVar2.c(ufuVarI1.getLong(iG2));
                            if (objC2 != null) {
                                throw new IllegalStateException("Required value was null.");
                            }
                            arrayList.add(new g8h(draVar, list, (List) objC2));
                            iG5 = i5;
                            iG13 = i2;
                            iG14 = i3;
                            iG3 = iG3;
                            iG = iG;
                            i9 = i10;
                            i8 = i4;
                        } else {
                            i = i8;
                        }
                        nmqVar = new nmq(ufuVarI1.isNull(i10) ? null : ufuVarI1.Q0(i10), ufuVarI1.isNull(i) ? null : ufuVarI1.Q0(i));
                        int i12 = i7;
                        double d3 = ufuVarI1.getDouble(i12);
                        i2 = iG13;
                        double d4 = ufuVarI1.getDouble(i2);
                        i3 = iG14;
                        if (ufuVarI1.isNull(i3)) {
                            dValueOf = null;
                        } else {
                            dValueOf = Double.valueOf(ufuVarI1.getDouble(i3));
                        }
                        draVar = new dra(j4, j5, strQ0, nmqVar, strQ1, strQ2, new smq(d3, d4, dValueOf), dValueOf2, z, strQ3, strQ4);
                        i7 = i12;
                        i4 = i;
                        objC = qjjVar.c(ufuVarI1.getLong(iG2));
                        if (objC != null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        list = (List) objC;
                        i5 = iG5;
                        objC2 = qjjVar2.c(ufuVarI1.getLong(iG2));
                        if (objC2 != null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        arrayList.add(new g8h(draVar, list, (List) objC2));
                        iG5 = i5;
                        iG13 = i2;
                        iG14 = i3;
                        iG3 = iG3;
                        iG = iG;
                        i9 = i10;
                        i8 = i4;
                    }
                    ufuVarI1.close();
                    return arrayList;
                } catch (Throwable th) {
                    ufuVarI1.close();
                    throw th;
                }
            case 1:
                ofu ofuVar2 = (ofu) obj;
                ofuVar2.getClass();
                ufu ufuVarI2 = ofuVar2.i1(str);
                try {
                    int i13 = 1;
                    for (long j6 : jArr) {
                        ufuVarI2.p(i13, j6);
                        i13++;
                    }
                    int iG15 = syi.G(ufuVarI2, "_rowId");
                    int iG16 = syi.G(ufuVarI2, "_canonicalParkId");
                    int iG17 = syi.G(ufuVarI2, "slug");
                    int iG18 = syi.G(ufuVarI2, "expirationId");
                    int iG19 = syi.G(ufuVarI2, "schemaVersion");
                    int iG20 = syi.G(ufuVarI2, "parkPageContentJsonString");
                    qjj qjjVar3 = new qjj((Object) null);
                    qjj qjjVar4 = new qjj((Object) null);
                    while (ufuVarI2.g1()) {
                        Long lValueOf = ufuVarI2.isNull(iG18) ? null : Long.valueOf(ufuVarI2.getLong(iG18));
                        if (lValueOf != null) {
                            qjjVar3.g(lValueOf.longValue(), null);
                        }
                        long j7 = ufuVarI2.getLong(iG16);
                        if (!qjjVar4.b(j7)) {
                            qjjVar4.g(j7, new ArrayList());
                        }
                    }
                    ufuVarI2.reset();
                    dc8Var.h(ofuVar2, qjjVar3);
                    dc8Var.s(ofuVar2, qjjVar4);
                    ArrayList arrayList2 = new ArrayList();
                    while (ufuVarI2.g1()) {
                        uqa uqaVar = new uqa((int) ufuVarI2.getLong(iG19), ufuVarI2.getLong(iG15), ufuVarI2.getLong(iG16), ufuVarI2.isNull(iG18) ? null : Long.valueOf(ufuVarI2.getLong(iG18)), ufuVarI2.isNull(iG17) ? null : ufuVarI2.Q0(iG17), ufuVarI2.isNull(iG20) ? null : ufuVarI2.Q0(iG20));
                        Long lValueOf2 = ufuVarI2.isNull(iG18) ? null : Long.valueOf(ufuVarI2.getLong(iG18));
                        na8 na8Var = lValueOf2 != null ? (na8) qjjVar3.c(lValueOf2.longValue()) : null;
                        Object objC3 = qjjVar4.c(ufuVarI2.getLong(iG16));
                        if (objC3 == null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        arrayList2.add(new e8h(uqaVar, na8Var, (List) objC3));
                    }
                    ufuVarI2.close();
                    return arrayList2;
                } catch (Throwable th2) {
                    ufuVarI2.close();
                    throw th2;
                }
            default:
                ofu ofuVar3 = (ofu) obj;
                ofuVar3.getClass();
                ufu ufuVarI3 = ofuVar3.i1(str);
                try {
                    int i14 = 1;
                    for (long j8 : jArr) {
                        ufuVarI3.p(i14, j8);
                        i14++;
                    }
                    int iG21 = syi.G(ufuVarI3, "_rowId");
                    int iG22 = syi.G(ufuVarI3, "_canonicalTrailId");
                    int iG23 = syi.G(ufuVarI3, "expirationId");
                    int iG24 = syi.G(ufuVarI3, "coordinateId");
                    int iG25 = syi.G(ufuVarI3, "profilePhotoId");
                    int iG26 = syi.G(ufuVarI3, "mapId");
                    int iG27 = syi.G(ufuVarI3, "algoliaObjectId");
                    int iG28 = syi.G(ufuVarI3, "algoliaQueryId");
                    int iG29 = syi.G(ufuVarI3, "name");
                    int iG30 = syi.G(ufuVarI3, "nameWithoutTags");
                    int iG31 = syi.G(ufuVarI3, "overview");
                    int iG32 = syi.G(ufuVarI3, "description");
                    int iG33 = syi.G(ufuVarI3, "descriptionHtml");
                    int iG34 = syi.G(ufuVarI3, "rating");
                    int iG35 = syi.G(ufuVarI3, "difficulty");
                    int iG36 = syi.G(ufuVarI3, "length");
                    int iG37 = syi.G(ufuVarI3, "slug");
                    int iG38 = syi.G(ufuVarI3, "routeTypeIdentifier");
                    int i15 = iG36;
                    qjj qjjVar5 = new qjj((Object) null);
                    int i16 = iG31;
                    qjj qjjVar6 = new qjj((Object) null);
                    int i17 = iG30;
                    qjj qjjVar7 = new qjj((Object) null);
                    int i18 = iG29;
                    qjj qjjVar8 = new qjj((Object) null);
                    int i19 = iG28;
                    qjj qjjVar9 = new qjj((Object) null);
                    int i20 = iG27;
                    qjj qjjVar10 = new qjj((Object) null);
                    int i21 = iG26;
                    qjj qjjVar11 = new qjj((Object) null);
                    qjj qjjVar12 = new qjj((Object) null);
                    qjj qjjVar13 = new qjj((Object) null);
                    qjj qjjVar14 = new qjj((Object) null);
                    qjj qjjVar15 = new qjj((Object) null);
                    qjj qjjVar16 = new qjj((Object) null);
                    qjj qjjVar17 = new qjj((Object) null);
                    qjj qjjVar18 = new qjj((Object) null);
                    qjj qjjVar19 = new qjj((Object) null);
                    while (ufuVarI3.g1()) {
                        Long lValueOf3 = ufuVarI3.isNull(iG23) ? null : Long.valueOf(ufuVarI3.getLong(iG23));
                        if (lValueOf3 != null) {
                            obj2 = null;
                            qjjVar5.g(lValueOf3.longValue(), null);
                        } else {
                            obj2 = null;
                        }
                        qjjVar6.g(ufuVarI3.getLong(iG22), obj2);
                        Long lValueOf4 = ufuVarI3.isNull(iG25) ? null : Long.valueOf(ufuVarI3.getLong(iG25));
                        if (lValueOf4 != null) {
                            qjjVar7.g(lValueOf4.longValue(), null);
                        }
                        long j9 = ufuVarI3.getLong(iG22);
                        if (!qjjVar8.b(j9)) {
                            qjjVar8.g(j9, new ArrayList());
                        }
                        qjjVar9.g(ufuVarI3.getLong(iG22), null);
                        long j10 = ufuVarI3.getLong(iG22);
                        if (!qjjVar10.b(j10)) {
                            qjjVar10.g(j10, new ArrayList());
                        }
                        long j11 = ufuVarI3.getLong(iG22);
                        if (!qjjVar11.b(j11)) {
                            qjjVar11.g(j11, new ArrayList());
                        }
                        qjjVar12.g(ufuVarI3.getLong(iG24), null);
                        qjjVar13.g(ufuVarI3.getLong(iG24), null);
                        int i22 = iG25;
                        qjj qjjVar20 = qjjVar14;
                        qjjVar20.g(ufuVarI3.getLong(iG22), null);
                        iG24 = iG24;
                        qjj qjjVar21 = qjjVar15;
                        qjjVar21.g(ufuVarI3.getLong(iG22), null);
                        qjjVar15 = qjjVar21;
                        qjj qjjVar22 = qjjVar16;
                        qjjVar22.g(ufuVarI3.getLong(iG22), null);
                        qjjVar16 = qjjVar22;
                        qjj qjjVar23 = qjjVar17;
                        qjjVar23.g(ufuVarI3.getLong(iG22), null);
                        qjjVar17 = qjjVar23;
                        qjjVar18 = qjjVar18;
                        qjjVar18.g(ufuVarI3.getLong(iG22), null);
                        long j12 = ufuVarI3.getLong(iG22);
                        qjjVar19 = qjjVar19;
                        if (!qjjVar19.b(j12)) {
                            qjjVar19.g(j12, new ArrayList());
                            iG22 = iG22;
                        }
                        qjjVar14 = qjjVar20;
                        iG25 = i22;
                    }
                    int i23 = iG23;
                    int i24 = iG25;
                    qjj qjjVar24 = qjjVar19;
                    qjj qjjVar25 = qjjVar14;
                    int i25 = iG24;
                    qjj qjjVar26 = qjjVar18;
                    int i26 = iG22;
                    ufuVarI3.reset();
                    dc8Var.h(ofuVar3, qjjVar5);
                    dc8Var.r(ofuVar3, qjjVar6);
                    dc8Var.n(ofuVar3, qjjVar7);
                    dc8Var.z(ofuVar3, qjjVar8);
                    dc8Var.w(ofuVar3, qjjVar9);
                    dc8Var.o(ofuVar3, qjjVar10);
                    dc8Var.j(ofuVar3, qjjVar11);
                    dc8Var.g(ofuVar3, qjjVar12);
                    dc8Var.f(ofuVar3, qjjVar13);
                    dc8Var.t(ofuVar3, qjjVar25);
                    qjj qjjVar27 = qjjVar15;
                    dc8Var.u(ofuVar3, qjjVar27);
                    qjj qjjVar28 = qjjVar27;
                    qjj qjjVar29 = qjjVar16;
                    dc8Var.v(ofuVar3, qjjVar29);
                    qjj qjjVar30 = qjjVar29;
                    qjj qjjVar31 = qjjVar17;
                    dc8Var.x(ofuVar3, qjjVar31);
                    dc8Var.y(ofuVar3, qjjVar26);
                    dc8Var.q(ofuVar3, qjjVar24);
                    ArrayList arrayList3 = new ArrayList();
                    while (ufuVarI3.g1()) {
                        long j13 = ufuVarI3.getLong(iG21);
                        int i27 = i26;
                        long j14 = ufuVarI3.getLong(i27);
                        ArrayList arrayList4 = arrayList3;
                        int i28 = i23;
                        Long lValueOf5 = ufuVarI3.isNull(i28) ? null : Long.valueOf(ufuVarI3.getLong(i28));
                        qjj qjjVar32 = qjjVar24;
                        int i29 = i25;
                        long j15 = ufuVarI3.getLong(i29);
                        qjj qjjVar33 = qjjVar26;
                        int i30 = i24;
                        Long lValueOf6 = ufuVarI3.isNull(i30) ? null : Long.valueOf(ufuVarI3.getLong(i30));
                        qjj qjjVar34 = qjjVar31;
                        int i31 = i21;
                        Long lValueOf7 = ufuVarI3.isNull(i31) ? null : Long.valueOf(ufuVarI3.getLong(i31));
                        i21 = i31;
                        int i32 = i20;
                        String strQ5 = ufuVarI3.isNull(i32) ? null : ufuVarI3.Q0(i32);
                        i20 = i32;
                        int i33 = i19;
                        String strQ6 = ufuVarI3.isNull(i33) ? null : ufuVarI3.Q0(i33);
                        i19 = i33;
                        int i34 = i18;
                        String strQ7 = ufuVarI3.isNull(i34) ? null : ufuVarI3.Q0(i34);
                        i18 = i34;
                        int i35 = i17;
                        String strQ8 = ufuVarI3.isNull(i35) ? null : ufuVarI3.Q0(i35);
                        i17 = i35;
                        int i36 = i16;
                        String strQ9 = ufuVarI3.isNull(i36) ? null : ufuVarI3.Q0(i36);
                        i16 = i36;
                        int i37 = iG32;
                        String strQ10 = ufuVarI3.isNull(i37) ? null : ufuVarI3.Q0(i37);
                        iG32 = i37;
                        int i38 = iG33;
                        String strQ11 = ufuVarI3.isNull(i38) ? null : ufuVarI3.Q0(i38);
                        iG33 = i38;
                        int i39 = iG34;
                        String strQ12 = ufuVarI3.isNull(i39) ? null : ufuVarI3.Q0(i39);
                        iG34 = i39;
                        int i40 = iG35;
                        String strQ13 = ufuVarI3.isNull(i40) ? null : ufuVarI3.Q0(i40);
                        iG35 = i40;
                        int i41 = i15;
                        String strQ14 = ufuVarI3.isNull(i41) ? null : ufuVarI3.Q0(i41);
                        i15 = i41;
                        int i42 = iG37;
                        String strQ15 = ufuVarI3.isNull(i42) ? null : ufuVarI3.Q0(i42);
                        iG37 = i42;
                        int i43 = iG38;
                        qa8 qa8Var = new qa8(j13, j14, lValueOf5, j15, lValueOf6, lValueOf7, strQ5, strQ6, strQ7, strQ8, strQ9, strQ10, strQ11, strQ12, strQ13, strQ14, strQ15, ufuVarI3.isNull(i43) ? null : ufuVarI3.Q0(i43));
                        Long lValueOf8 = ufuVarI3.isNull(i28) ? null : Long.valueOf(ufuVarI3.getLong(i28));
                        na8 na8Var2 = lValueOf8 != null ? (na8) qjjVar5.c(lValueOf8.longValue()) : null;
                        k8h k8hVar = (k8h) qjjVar6.c(ufuVarI3.getLong(i27));
                        Long lValueOf9 = ufuVarI3.isNull(i30) ? null : Long.valueOf(ufuVarI3.getLong(i30));
                        oa8 oa8Var = lValueOf9 != null ? (oa8) qjjVar7.c(lValueOf9.longValue()) : null;
                        Object objC4 = qjjVar8.c(ufuVarI3.getLong(i27));
                        if (objC4 == null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        List list2 = (List) objC4;
                        ya8 ya8Var = (ya8) qjjVar9.c(ufuVarI3.getLong(i27));
                        Object objC5 = qjjVar10.c(ufuVarI3.getLong(i27));
                        if (objC5 == null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        List list3 = (List) objC5;
                        Object objC6 = qjjVar11.c(ufuVarI3.getLong(i27));
                        if (objC6 == null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        List list4 = (List) objC6;
                        qjj qjjVar35 = qjjVar5;
                        qjj qjjVar36 = qjjVar12;
                        ma8 ma8Var = (ma8) qjjVar36.c(ufuVarI3.getLong(i29));
                        if (ma8Var == null) {
                            throw new IllegalStateException("Relationship item 'coordinates' was expected to be NON-NULL but is NULL in @Relation involving a parent column named 'coordinateId' and entityColumn named '_coordinateId'.");
                        }
                        qjj qjjVar37 = qjjVar13;
                        la8 la8Var = (la8) qjjVar37.c(ufuVarI3.getLong(i29));
                        ta8 ta8Var = (ta8) qjjVar25.c(ufuVarI3.getLong(i27));
                        qjj qjjVar38 = qjjVar28;
                        va8 va8Var = (va8) qjjVar38.c(ufuVarI3.getLong(i27));
                        qjjVar28 = qjjVar38;
                        qjj qjjVar39 = qjjVar30;
                        wa8 wa8Var = (wa8) qjjVar39.c(ufuVarI3.getLong(i27));
                        qjjVar30 = qjjVar39;
                        za8 za8Var = (za8) qjjVar34.c(ufuVarI3.getLong(i27));
                        ab8 ab8Var = (ab8) qjjVar33.c(ufuVarI3.getLong(i27));
                        Object objC7 = qjjVar32.c(ufuVarI3.getLong(i27));
                        if (objC7 == null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        arrayList4.add(new i8h(qa8Var, na8Var2, k8hVar, oa8Var, list2, ya8Var, list3, list4, ma8Var, la8Var, ta8Var, va8Var, wa8Var, za8Var, ab8Var, (List) objC7));
                        i23 = i28;
                        i24 = i30;
                        qjjVar12 = qjjVar36;
                        qjjVar26 = qjjVar33;
                        arrayList3 = arrayList4;
                        i26 = i27;
                        qjjVar13 = qjjVar37;
                        i25 = i29;
                        qjjVar24 = qjjVar32;
                        qjjVar5 = qjjVar35;
                        iG38 = i43;
                        qjjVar31 = qjjVar34;
                    }
                    ArrayList arrayList5 = arrayList3;
                    ufuVarI3.close();
                    return arrayList5;
                } catch (Throwable th3) {
                    ufuVarI3.close();
                    throw th3;
                }
        }
    }
}
