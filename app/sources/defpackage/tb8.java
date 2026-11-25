package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class tb8 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ dc8 c;

    public /* synthetic */ tb8(dc8 dc8Var, byte b) {
        this.b = b;
        this.c = dc8Var;
    }

    private final Object a(Object obj) throws Exception {
        dc8 dc8Var = this.c;
        ofu ofuVar = (ofu) obj;
        ofuVar.getClass();
        ufu ufuVarI1 = ofuVar.i1("\n                SELECT * FROM table_park_stamp\n            ");
        try {
            int iG = syi.G(ufuVarI1, "local_id");
            int iG2 = syi.G(ufuVarI1, "park_canonical_id");
            int iG3 = syi.G(ufuVarI1, "park_name");
            int iG4 = syi.G(ufuVarI1, "asset_name");
            int iG5 = syi.G(ufuVarI1, "visited");
            int iG6 = syi.G(ufuVarI1, "share_asset_order");
            qjj qjjVar = new qjj((Object) null);
            while (ufuVarI1.g1()) {
                long j = ufuVarI1.getLong(iG2);
                if (!qjjVar.b(j)) {
                    qjjVar.g(j, new ArrayList());
                }
            }
            ufuVarI1.reset();
            dc8Var.m(ofuVar, qjjVar);
            ArrayList arrayList = new ArrayList();
            while (ufuVarI1.g1()) {
                yqa yqaVar = new yqa(ufuVarI1.getLong(iG), ufuVarI1.getLong(iG2), ufuVarI1.Q0(iG3), ufuVarI1.Q0(iG4), ((int) ufuVarI1.getLong(iG5)) != 0, ufuVarI1.isNull(iG6) ? null : Integer.valueOf((int) ufuVarI1.getLong(iG6)));
                Object objC = qjjVar.c(ufuVarI1.getLong(iG2));
                if (objC == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                arrayList.add(new f8h(yqaVar, (List) objC));
            }
            ufuVarI1.close();
            return arrayList;
        } catch (Throwable th) {
            ufuVarI1.close();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:110:0x0270 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x019a A[Catch: all -> 0x00a3, TryCatch #0 {all -> 0x00a3, blocks: (B:3:0x0011, B:4:0x0081, B:6:0x0087, B:8:0x0093, B:13:0x00a9, B:14:0x00b8, B:16:0x00be, B:20:0x00d5, B:24:0x00e4, B:28:0x00f7, B:30:0x00fd, B:32:0x0103, B:34:0x0109, B:36:0x010f, B:38:0x0117, B:40:0x011f, B:42:0x0127, B:44:0x012f, B:55:0x0171, B:57:0x017b, B:59:0x0181, B:61:0x0187, B:63:0x018d, B:72:0x01cf, B:74:0x01d5, B:76:0x01db, B:86:0x0209, B:87:0x0212, B:89:0x0218, B:94:0x0228, B:95:0x023d, B:97:0x024e, B:98:0x0270, B:99:0x0277, B:81:0x01e6, B:85:0x0201, B:84:0x01f7, B:67:0x019a, B:71:0x01bd, B:70:0x01af, B:27:0x00f1, B:23:0x00de, B:19:0x00cb), top: B:104:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:70:0x01af A[Catch: all -> 0x00a3, TryCatch #0 {all -> 0x00a3, blocks: (B:3:0x0011, B:4:0x0081, B:6:0x0087, B:8:0x0093, B:13:0x00a9, B:14:0x00b8, B:16:0x00be, B:20:0x00d5, B:24:0x00e4, B:28:0x00f7, B:30:0x00fd, B:32:0x0103, B:34:0x0109, B:36:0x010f, B:38:0x0117, B:40:0x011f, B:42:0x0127, B:44:0x012f, B:55:0x0171, B:57:0x017b, B:59:0x0181, B:61:0x0187, B:63:0x018d, B:72:0x01cf, B:74:0x01d5, B:76:0x01db, B:86:0x0209, B:87:0x0212, B:89:0x0218, B:94:0x0228, B:95:0x023d, B:97:0x024e, B:98:0x0270, B:99:0x0277, B:81:0x01e6, B:85:0x0201, B:84:0x01f7, B:67:0x019a, B:71:0x01bd, B:70:0x01af, B:27:0x00f1, B:23:0x00de, B:19:0x00cb), top: B:104:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x01e6 A[Catch: all -> 0x00a3, TryCatch #0 {all -> 0x00a3, blocks: (B:3:0x0011, B:4:0x0081, B:6:0x0087, B:8:0x0093, B:13:0x00a9, B:14:0x00b8, B:16:0x00be, B:20:0x00d5, B:24:0x00e4, B:28:0x00f7, B:30:0x00fd, B:32:0x0103, B:34:0x0109, B:36:0x010f, B:38:0x0117, B:40:0x011f, B:42:0x0127, B:44:0x012f, B:55:0x0171, B:57:0x017b, B:59:0x0181, B:61:0x0187, B:63:0x018d, B:72:0x01cf, B:74:0x01d5, B:76:0x01db, B:86:0x0209, B:87:0x0212, B:89:0x0218, B:94:0x0228, B:95:0x023d, B:97:0x024e, B:98:0x0270, B:99:0x0277, B:81:0x01e6, B:85:0x0201, B:84:0x01f7, B:67:0x019a, B:71:0x01bd, B:70:0x01af, B:27:0x00f1, B:23:0x00de, B:19:0x00cb), top: B:104:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:84:0x01f7 A[Catch: all -> 0x00a3, TryCatch #0 {all -> 0x00a3, blocks: (B:3:0x0011, B:4:0x0081, B:6:0x0087, B:8:0x0093, B:13:0x00a9, B:14:0x00b8, B:16:0x00be, B:20:0x00d5, B:24:0x00e4, B:28:0x00f7, B:30:0x00fd, B:32:0x0103, B:34:0x0109, B:36:0x010f, B:38:0x0117, B:40:0x011f, B:42:0x0127, B:44:0x012f, B:55:0x0171, B:57:0x017b, B:59:0x0181, B:61:0x0187, B:63:0x018d, B:72:0x01cf, B:74:0x01d5, B:76:0x01db, B:86:0x0209, B:87:0x0212, B:89:0x0218, B:94:0x0228, B:95:0x023d, B:97:0x024e, B:98:0x0270, B:99:0x0277, B:81:0x01e6, B:85:0x0201, B:84:0x01f7, B:67:0x019a, B:71:0x01bd, B:70:0x01af, B:27:0x00f1, B:23:0x00de, B:19:0x00cb), top: B:104:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x0218 A[Catch: all -> 0x00a3, TryCatch #0 {all -> 0x00a3, blocks: (B:3:0x0011, B:4:0x0081, B:6:0x0087, B:8:0x0093, B:13:0x00a9, B:14:0x00b8, B:16:0x00be, B:20:0x00d5, B:24:0x00e4, B:28:0x00f7, B:30:0x00fd, B:32:0x0103, B:34:0x0109, B:36:0x010f, B:38:0x0117, B:40:0x011f, B:42:0x0127, B:44:0x012f, B:55:0x0171, B:57:0x017b, B:59:0x0181, B:61:0x0187, B:63:0x018d, B:72:0x01cf, B:74:0x01d5, B:76:0x01db, B:86:0x0209, B:87:0x0212, B:89:0x0218, B:94:0x0228, B:95:0x023d, B:97:0x024e, B:98:0x0270, B:99:0x0277, B:81:0x01e6, B:85:0x0201, B:84:0x01f7, B:67:0x019a, B:71:0x01bd, B:70:0x01af, B:27:0x00f1, B:23:0x00de, B:19:0x00cb), top: B:104:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x0220  */
    /* JADX WARN: Code duplicated, block: B:92:0x0221  */
    /* JADX WARN: Code duplicated, block: B:93:0x0226  */
    /* JADX WARN: Code duplicated, block: B:97:0x024e A[Catch: all -> 0x00a3, LOOP:1: B:14:0x00b8->B:97:0x024e, LOOP_END, TryCatch #0 {all -> 0x00a3, blocks: (B:3:0x0011, B:4:0x0081, B:6:0x0087, B:8:0x0093, B:13:0x00a9, B:14:0x00b8, B:16:0x00be, B:20:0x00d5, B:24:0x00e4, B:28:0x00f7, B:30:0x00fd, B:32:0x0103, B:34:0x0109, B:36:0x010f, B:38:0x0117, B:40:0x011f, B:42:0x0127, B:44:0x012f, B:55:0x0171, B:57:0x017b, B:59:0x0181, B:61:0x0187, B:63:0x018d, B:72:0x01cf, B:74:0x01d5, B:76:0x01db, B:86:0x0209, B:87:0x0212, B:89:0x0218, B:94:0x0228, B:95:0x023d, B:97:0x024e, B:98:0x0270, B:99:0x0277, B:81:0x01e6, B:85:0x0201, B:84:0x01f7, B:67:0x019a, B:71:0x01bd, B:70:0x01af, B:27:0x00f1, B:23:0x00de, B:19:0x00cb), top: B:104:0x0011 }] */
    private final Object b(Object obj) throws Exception {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        jqa jqaVar;
        int i7;
        kqa kqaVar;
        nqa nqaVar;
        Object objC;
        Double dValueOf;
        mqa mqaVar;
        Double dValueOf2;
        iqa iqaVar;
        dc8 dc8Var = this.c;
        ofu ofuVar = (ofu) obj;
        ofuVar.getClass();
        ufu ufuVarI1 = ofuVar.i1("\n                SELECT * FROM table_observation\n                WHERE canonical_id IS NULL\n                ORDER BY datetime_millis DESC\n            ");
        try {
            int iG = syi.G(ufuVarI1, "local_id");
            int iG2 = syi.G(ufuVarI1, "canonical_id");
            int iG3 = syi.G(ufuVarI1, "default_name");
            int iG4 = syi.G(ufuVarI1, "image_file_name");
            int iG5 = syi.G(ufuVarI1, "image_file_name_compressed");
            int iG6 = syi.G(ufuVarI1, "datetime_millis");
            int iG7 = syi.G(ufuVarI1, "trail_id");
            int iG8 = syi.G(ufuVarI1, "name");
            int iG9 = syi.G(ufuVarI1, "rating");
            int iG10 = syi.G(ufuVarI1, "difficulty");
            int iG11 = syi.G(ufuVarI1, "distance_meters");
            int iG12 = syi.G(ufuVarI1, "latitude");
            int iG13 = syi.G(ufuVarI1, "longitude");
            int iG14 = syi.G(ufuVarI1, "elevation");
            int iG15 = syi.G(ufuVarI1, "created_at_millis");
            int iG16 = syi.G(ufuVarI1, "status");
            int i8 = iG12;
            qjj qjjVar = new qjj((Object) null);
            while (ufuVarI1.g1()) {
                iG11 = iG11;
                long j = ufuVarI1.getLong(iG);
                if (!qjjVar.b(j)) {
                    qjjVar.g(j, new ArrayList());
                    iG10 = iG10;
                }
            }
            int i9 = iG10;
            int i10 = iG11;
            ufuVarI1.reset();
            dc8Var.k(ofuVar, qjjVar);
            ArrayList arrayList = new ArrayList();
            while (ufuVarI1.g1()) {
                long j2 = ufuVarI1.getLong(iG);
                Long lValueOf = ufuVarI1.isNull(iG2) ? null : Long.valueOf(ufuVarI1.getLong(iG2));
                String strQ0 = ufuVarI1.isNull(iG3) ? null : ufuVarI1.Q0(iG3);
                String strQ1 = ufuVarI1.Q0(iG4);
                String strQ2 = ufuVarI1.isNull(iG5) ? null : ufuVarI1.Q0(iG5);
                if (ufuVarI1.isNull(iG6) && ufuVarI1.isNull(iG7) && ufuVarI1.isNull(iG8) && ufuVarI1.isNull(iG9)) {
                    i4 = i9;
                    if (ufuVarI1.isNull(i4)) {
                        i3 = i10;
                        if (ufuVarI1.isNull(i3)) {
                            i2 = i8;
                            if (ufuVarI1.isNull(i2)) {
                                i = iG13;
                                if (ufuVarI1.isNull(i)) {
                                    iG2 = iG2;
                                    i5 = iG14;
                                    if (ufuVarI1.isNull(i5)) {
                                        i6 = i4;
                                        iG5 = iG5;
                                        iG6 = iG6;
                                        jqaVar = null;
                                    } else {
                                        long j3 = ufuVarI1.getLong(iG6);
                                        if (!ufuVarI1.isNull(iG7) && ufuVarI1.isNull(iG8) && ufuVarI1.isNull(iG9) && ufuVarI1.isNull(i4) && ufuVarI1.isNull(i3)) {
                                            iG5 = iG5;
                                            iG6 = iG6;
                                            mqaVar = null;
                                        } else {
                                            long j4 = ufuVarI1.getLong(iG7);
                                            String strQ3 = ufuVarI1.Q0(iG8);
                                            if (ufuVarI1.isNull(iG9)) {
                                                dValueOf = null;
                                            } else {
                                                dValueOf = Double.valueOf(ufuVarI1.getDouble(iG9));
                                            }
                                            mqaVar = new mqa(j4, strQ3, dValueOf, (int) ufuVarI1.getLong(i4), ufuVarI1.getDouble(i3));
                                        }
                                        if (!ufuVarI1.isNull(i2) && ufuVarI1.isNull(i) && ufuVarI1.isNull(i5)) {
                                            iqaVar = null;
                                        } else {
                                            double d = ufuVarI1.getDouble(i2);
                                            double d2 = ufuVarI1.getDouble(i);
                                            if (ufuVarI1.isNull(i5)) {
                                                dValueOf2 = null;
                                            } else {
                                                dValueOf2 = Double.valueOf(ufuVarI1.getDouble(i5));
                                            }
                                            iqaVar = new iqa(d, d2, dValueOf2);
                                        }
                                        i6 = i4;
                                        jqaVar = new jqa(mqaVar, iqaVar, j3);
                                    }
                                }
                                iG15 = iG15;
                                if (ufuVarI1.isNull(iG15)) {
                                    i7 = iG16;
                                    if (!ufuVarI1.isNull(i7)) {
                                        kqaVar = null;
                                    }
                                    nqaVar = new nqa(j2, lValueOf, strQ0, strQ1, strQ2, jqaVar, kqaVar);
                                    objC = qjjVar.c(ufuVarI1.getLong(iG));
                                    if (objC != null) {
                                        throw new IllegalStateException("Required value was null.");
                                    }
                                    arrayList.add(new d8h(nqaVar, (List) objC));
                                    iG16 = i7;
                                    iG4 = iG4;
                                    iG5 = iG5;
                                    iG6 = iG6;
                                    i9 = i6;
                                    iG3 = iG3;
                                    iG14 = i5;
                                    i10 = i3;
                                    i8 = i2;
                                    iG2 = iG2;
                                    iG13 = i;
                                } else {
                                    i7 = iG16;
                                }
                                kqaVar = new kqa(ufuVarI1.getLong(iG15), dc8.d(ufuVarI1.Q0(i7)));
                                nqaVar = new nqa(j2, lValueOf, strQ0, strQ1, strQ2, jqaVar, kqaVar);
                                objC = qjjVar.c(ufuVarI1.getLong(iG));
                                if (objC != null) {
                                    throw new IllegalStateException("Required value was null.");
                                }
                                arrayList.add(new d8h(nqaVar, (List) objC));
                                iG16 = i7;
                                iG4 = iG4;
                                iG5 = iG5;
                                iG6 = iG6;
                                i9 = i6;
                                iG3 = iG3;
                                iG14 = i5;
                                i10 = i3;
                                i8 = i2;
                                iG2 = iG2;
                                iG13 = i;
                            } else {
                                i = iG13;
                            }
                        } else {
                            i = iG13;
                            i2 = i8;
                        }
                    } else {
                        i = iG13;
                        i2 = i8;
                        i3 = i10;
                    }
                } else {
                    i = iG13;
                    i2 = i8;
                    i3 = i10;
                    i4 = i9;
                }
                i5 = iG14;
                long j5 = ufuVarI1.getLong(iG6);
                if (!ufuVarI1.isNull(iG7)) {
                    long j6 = ufuVarI1.getLong(iG7);
                    String strQ4 = ufuVarI1.Q0(iG8);
                    if (ufuVarI1.isNull(iG9)) {
                        dValueOf = null;
                    } else {
                        dValueOf = Double.valueOf(ufuVarI1.getDouble(iG9));
                    }
                    mqaVar = new mqa(j6, strQ4, dValueOf, (int) ufuVarI1.getLong(i4), ufuVarI1.getDouble(i3));
                } else {
                    long j7 = ufuVarI1.getLong(iG7);
                    String strQ5 = ufuVarI1.Q0(iG8);
                    if (ufuVarI1.isNull(iG9)) {
                        dValueOf = null;
                    } else {
                        dValueOf = Double.valueOf(ufuVarI1.getDouble(iG9));
                    }
                    mqaVar = new mqa(j7, strQ5, dValueOf, (int) ufuVarI1.getLong(i4), ufuVarI1.getDouble(i3));
                }
                if (!ufuVarI1.isNull(i2)) {
                    double d3 = ufuVarI1.getDouble(i2);
                    double d4 = ufuVarI1.getDouble(i);
                    if (ufuVarI1.isNull(i5)) {
                        dValueOf2 = null;
                    } else {
                        dValueOf2 = Double.valueOf(ufuVarI1.getDouble(i5));
                    }
                    iqaVar = new iqa(d3, d4, dValueOf2);
                } else {
                    double d5 = ufuVarI1.getDouble(i2);
                    double d6 = ufuVarI1.getDouble(i);
                    if (ufuVarI1.isNull(i5)) {
                        dValueOf2 = null;
                    } else {
                        dValueOf2 = Double.valueOf(ufuVarI1.getDouble(i5));
                    }
                    iqaVar = new iqa(d5, d6, dValueOf2);
                }
                i6 = i4;
                jqaVar = new jqa(mqaVar, iqaVar, j5);
                iG15 = iG15;
                if (ufuVarI1.isNull(iG15)) {
                    i7 = iG16;
                    if (!ufuVarI1.isNull(i7)) {
                        kqaVar = null;
                    }
                    nqaVar = new nqa(j2, lValueOf, strQ0, strQ1, strQ2, jqaVar, kqaVar);
                    objC = qjjVar.c(ufuVarI1.getLong(iG));
                    if (objC != null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    arrayList.add(new d8h(nqaVar, (List) objC));
                    iG16 = i7;
                    iG4 = iG4;
                    iG5 = iG5;
                    iG6 = iG6;
                    i9 = i6;
                    iG3 = iG3;
                    iG14 = i5;
                    i10 = i3;
                    i8 = i2;
                    iG2 = iG2;
                    iG13 = i;
                } else {
                    i7 = iG16;
                }
                kqaVar = new kqa(ufuVarI1.getLong(iG15), dc8.d(ufuVarI1.Q0(i7)));
                nqaVar = new nqa(j2, lValueOf, strQ0, strQ1, strQ2, jqaVar, kqaVar);
                objC = qjjVar.c(ufuVarI1.getLong(iG));
                if (objC != null) {
                    throw new IllegalStateException("Required value was null.");
                }
                arrayList.add(new d8h(nqaVar, (List) objC));
                iG16 = i7;
                iG4 = iG4;
                iG5 = iG5;
                iG6 = iG6;
                i9 = i6;
                iG3 = iG3;
                iG14 = i5;
                i10 = i3;
                i8 = i2;
                iG2 = iG2;
                iG13 = i;
            }
            ufuVarI1.close();
            return arrayList;
        } catch (Throwable th) {
            ufuVarI1.close();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:191:0x045a A[Catch: all -> 0x0319, TryCatch #3 {all -> 0x0319, blocks: (B:110:0x02a4, B:111:0x02f8, B:113:0x02fe, B:115:0x030a, B:119:0x031f, B:121:0x0331, B:125:0x0348, B:129:0x0357, B:133:0x036a, B:135:0x0370, B:137:0x0376, B:139:0x037c, B:141:0x0382, B:143:0x0388, B:145:0x0390, B:147:0x0398, B:149:0x03a0, B:158:0x03c6, B:160:0x03d0, B:162:0x03d6, B:164:0x03dc, B:166:0x03e2, B:175:0x0418, B:177:0x041e, B:179:0x0424, B:188:0x044b, B:189:0x0454, B:191:0x045a, B:196:0x0468, B:197:0x047b, B:199:0x048c, B:200:0x0494, B:201:0x049b, B:183:0x042d, B:187:0x0446, B:186:0x043d, B:170:0x03eb, B:174:0x0406, B:173:0x03fc, B:132:0x0364, B:128:0x0351, B:124:0x033e), top: B:344:0x02a4 }] */
    /* JADX WARN: Code duplicated, block: B:193:0x0462  */
    /* JADX WARN: Code duplicated, block: B:194:0x0463  */
    /* JADX WARN: Code duplicated, block: B:195:0x0466  */
    /* JADX WARN: Code duplicated, block: B:199:0x048c A[Catch: all -> 0x0319, TryCatch #3 {all -> 0x0319, blocks: (B:110:0x02a4, B:111:0x02f8, B:113:0x02fe, B:115:0x030a, B:119:0x031f, B:121:0x0331, B:125:0x0348, B:129:0x0357, B:133:0x036a, B:135:0x0370, B:137:0x0376, B:139:0x037c, B:141:0x0382, B:143:0x0388, B:145:0x0390, B:147:0x0398, B:149:0x03a0, B:158:0x03c6, B:160:0x03d0, B:162:0x03d6, B:164:0x03dc, B:166:0x03e2, B:175:0x0418, B:177:0x041e, B:179:0x0424, B:188:0x044b, B:189:0x0454, B:191:0x045a, B:196:0x0468, B:197:0x047b, B:199:0x048c, B:200:0x0494, B:201:0x049b, B:183:0x042d, B:187:0x0446, B:186:0x043d, B:170:0x03eb, B:174:0x0406, B:173:0x03fc, B:132:0x0364, B:128:0x0351, B:124:0x033e), top: B:344:0x02a4 }] */
    /* JADX WARN: Code duplicated, block: B:200:0x0494 A[Catch: all -> 0x0319, TryCatch #3 {all -> 0x0319, blocks: (B:110:0x02a4, B:111:0x02f8, B:113:0x02fe, B:115:0x030a, B:119:0x031f, B:121:0x0331, B:125:0x0348, B:129:0x0357, B:133:0x036a, B:135:0x0370, B:137:0x0376, B:139:0x037c, B:141:0x0382, B:143:0x0388, B:145:0x0390, B:147:0x0398, B:149:0x03a0, B:158:0x03c6, B:160:0x03d0, B:162:0x03d6, B:164:0x03dc, B:166:0x03e2, B:175:0x0418, B:177:0x041e, B:179:0x0424, B:188:0x044b, B:189:0x0454, B:191:0x045a, B:196:0x0468, B:197:0x047b, B:199:0x048c, B:200:0x0494, B:201:0x049b, B:183:0x042d, B:187:0x0446, B:186:0x043d, B:170:0x03eb, B:174:0x0406, B:173:0x03fc, B:132:0x0364, B:128:0x0351, B:124:0x033e), top: B:344:0x02a4 }] */
    /* JADX WARN: Code duplicated, block: B:300:0x06d9 A[Catch: all -> 0x05f1, TryCatch #0 {all -> 0x05f1, blocks: (B:238:0x057b, B:239:0x05cf, B:241:0x05d5, B:243:0x05e1, B:248:0x05f7, B:249:0x0608, B:251:0x060e, B:255:0x0625, B:259:0x0634, B:263:0x0647, B:265:0x064d, B:267:0x0653, B:269:0x0659, B:271:0x065f, B:273:0x0665, B:275:0x066d, B:277:0x0675, B:279:0x067d, B:288:0x06b0, B:290:0x06ba, B:292:0x06c0, B:294:0x06c6, B:296:0x06cc, B:306:0x070b, B:308:0x0711, B:310:0x0717, B:320:0x0745, B:321:0x074e, B:323:0x0754, B:328:0x0764, B:329:0x0779, B:331:0x078a, B:332:0x07ab, B:333:0x07b2, B:315:0x0722, B:319:0x073d, B:318:0x0733, B:300:0x06d9, B:305:0x06f9, B:304:0x06ee, B:262:0x0641, B:258:0x062e, B:254:0x061b), top: B:338:0x057b }] */
    /* JADX WARN: Code duplicated, block: B:302:0x06e7  */
    /* JADX WARN: Code duplicated, block: B:304:0x06ee A[Catch: all -> 0x05f1, TryCatch #0 {all -> 0x05f1, blocks: (B:238:0x057b, B:239:0x05cf, B:241:0x05d5, B:243:0x05e1, B:248:0x05f7, B:249:0x0608, B:251:0x060e, B:255:0x0625, B:259:0x0634, B:263:0x0647, B:265:0x064d, B:267:0x0653, B:269:0x0659, B:271:0x065f, B:273:0x0665, B:275:0x066d, B:277:0x0675, B:279:0x067d, B:288:0x06b0, B:290:0x06ba, B:292:0x06c0, B:294:0x06c6, B:296:0x06cc, B:306:0x070b, B:308:0x0711, B:310:0x0717, B:320:0x0745, B:321:0x074e, B:323:0x0754, B:328:0x0764, B:329:0x0779, B:331:0x078a, B:332:0x07ab, B:333:0x07b2, B:315:0x0722, B:319:0x073d, B:318:0x0733, B:300:0x06d9, B:305:0x06f9, B:304:0x06ee, B:262:0x0641, B:258:0x062e, B:254:0x061b), top: B:338:0x057b }] */
    /* JADX WARN: Code duplicated, block: B:315:0x0722 A[Catch: all -> 0x05f1, TryCatch #0 {all -> 0x05f1, blocks: (B:238:0x057b, B:239:0x05cf, B:241:0x05d5, B:243:0x05e1, B:248:0x05f7, B:249:0x0608, B:251:0x060e, B:255:0x0625, B:259:0x0634, B:263:0x0647, B:265:0x064d, B:267:0x0653, B:269:0x0659, B:271:0x065f, B:273:0x0665, B:275:0x066d, B:277:0x0675, B:279:0x067d, B:288:0x06b0, B:290:0x06ba, B:292:0x06c0, B:294:0x06c6, B:296:0x06cc, B:306:0x070b, B:308:0x0711, B:310:0x0717, B:320:0x0745, B:321:0x074e, B:323:0x0754, B:328:0x0764, B:329:0x0779, B:331:0x078a, B:332:0x07ab, B:333:0x07b2, B:315:0x0722, B:319:0x073d, B:318:0x0733, B:300:0x06d9, B:305:0x06f9, B:304:0x06ee, B:262:0x0641, B:258:0x062e, B:254:0x061b), top: B:338:0x057b }] */
    /* JADX WARN: Code duplicated, block: B:317:0x0730  */
    /* JADX WARN: Code duplicated, block: B:318:0x0733 A[Catch: all -> 0x05f1, TryCatch #0 {all -> 0x05f1, blocks: (B:238:0x057b, B:239:0x05cf, B:241:0x05d5, B:243:0x05e1, B:248:0x05f7, B:249:0x0608, B:251:0x060e, B:255:0x0625, B:259:0x0634, B:263:0x0647, B:265:0x064d, B:267:0x0653, B:269:0x0659, B:271:0x065f, B:273:0x0665, B:275:0x066d, B:277:0x0675, B:279:0x067d, B:288:0x06b0, B:290:0x06ba, B:292:0x06c0, B:294:0x06c6, B:296:0x06cc, B:306:0x070b, B:308:0x0711, B:310:0x0717, B:320:0x0745, B:321:0x074e, B:323:0x0754, B:328:0x0764, B:329:0x0779, B:331:0x078a, B:332:0x07ab, B:333:0x07b2, B:315:0x0722, B:319:0x073d, B:318:0x0733, B:300:0x06d9, B:305:0x06f9, B:304:0x06ee, B:262:0x0641, B:258:0x062e, B:254:0x061b), top: B:338:0x057b }] */
    /* JADX WARN: Code duplicated, block: B:323:0x0754 A[Catch: all -> 0x05f1, TryCatch #0 {all -> 0x05f1, blocks: (B:238:0x057b, B:239:0x05cf, B:241:0x05d5, B:243:0x05e1, B:248:0x05f7, B:249:0x0608, B:251:0x060e, B:255:0x0625, B:259:0x0634, B:263:0x0647, B:265:0x064d, B:267:0x0653, B:269:0x0659, B:271:0x065f, B:273:0x0665, B:275:0x066d, B:277:0x0675, B:279:0x067d, B:288:0x06b0, B:290:0x06ba, B:292:0x06c0, B:294:0x06c6, B:296:0x06cc, B:306:0x070b, B:308:0x0711, B:310:0x0717, B:320:0x0745, B:321:0x074e, B:323:0x0754, B:328:0x0764, B:329:0x0779, B:331:0x078a, B:332:0x07ab, B:333:0x07b2, B:315:0x0722, B:319:0x073d, B:318:0x0733, B:300:0x06d9, B:305:0x06f9, B:304:0x06ee, B:262:0x0641, B:258:0x062e, B:254:0x061b), top: B:338:0x057b }] */
    /* JADX WARN: Code duplicated, block: B:325:0x075c  */
    /* JADX WARN: Code duplicated, block: B:326:0x075d  */
    /* JADX WARN: Code duplicated, block: B:327:0x0762  */
    /* JADX WARN: Code duplicated, block: B:331:0x078a A[Catch: all -> 0x05f1, LOOP:6: B:249:0x0608->B:331:0x078a, LOOP_END, TryCatch #0 {all -> 0x05f1, blocks: (B:238:0x057b, B:239:0x05cf, B:241:0x05d5, B:243:0x05e1, B:248:0x05f7, B:249:0x0608, B:251:0x060e, B:255:0x0625, B:259:0x0634, B:263:0x0647, B:265:0x064d, B:267:0x0653, B:269:0x0659, B:271:0x065f, B:273:0x0665, B:275:0x066d, B:277:0x0675, B:279:0x067d, B:288:0x06b0, B:290:0x06ba, B:292:0x06c0, B:294:0x06c6, B:296:0x06cc, B:306:0x070b, B:308:0x0711, B:310:0x0717, B:320:0x0745, B:321:0x074e, B:323:0x0754, B:328:0x0764, B:329:0x0779, B:331:0x078a, B:332:0x07ab, B:333:0x07b2, B:315:0x0722, B:319:0x073d, B:318:0x0733, B:300:0x06d9, B:305:0x06f9, B:304:0x06ee, B:262:0x0641, B:258:0x062e, B:254:0x061b), top: B:338:0x057b }] */
    /* JADX WARN: Code duplicated, block: B:352:0x0274 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:369:0x07ab A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x01a3 A[Catch: all -> 0x00b5, TryCatch #1 {all -> 0x00b5, blocks: (B:5:0x0042, B:6:0x0094, B:8:0x009a, B:10:0x00a6, B:14:0x00bb, B:15:0x00cc, B:17:0x00d2, B:21:0x00e9, B:25:0x00f8, B:29:0x010b, B:31:0x0111, B:33:0x0117, B:35:0x011d, B:37:0x0123, B:39:0x0129, B:41:0x0131, B:43:0x0139, B:45:0x0141, B:55:0x017a, B:57:0x0184, B:59:0x018a, B:61:0x0190, B:63:0x0196, B:73:0x01d5, B:75:0x01db, B:77:0x01e1, B:87:0x020f, B:88:0x0218, B:90:0x021e, B:95:0x022e, B:96:0x0243, B:98:0x0254, B:99:0x0274, B:100:0x027b, B:82:0x01ec, B:86:0x0207, B:85:0x01fd, B:67:0x01a3, B:72:0x01c3, B:71:0x01b8, B:28:0x0105, B:24:0x00f2, B:20:0x00df), top: B:340:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:71:0x01b8 A[Catch: all -> 0x00b5, TryCatch #1 {all -> 0x00b5, blocks: (B:5:0x0042, B:6:0x0094, B:8:0x009a, B:10:0x00a6, B:14:0x00bb, B:15:0x00cc, B:17:0x00d2, B:21:0x00e9, B:25:0x00f8, B:29:0x010b, B:31:0x0111, B:33:0x0117, B:35:0x011d, B:37:0x0123, B:39:0x0129, B:41:0x0131, B:43:0x0139, B:45:0x0141, B:55:0x017a, B:57:0x0184, B:59:0x018a, B:61:0x0190, B:63:0x0196, B:73:0x01d5, B:75:0x01db, B:77:0x01e1, B:87:0x020f, B:88:0x0218, B:90:0x021e, B:95:0x022e, B:96:0x0243, B:98:0x0254, B:99:0x0274, B:100:0x027b, B:82:0x01ec, B:86:0x0207, B:85:0x01fd, B:67:0x01a3, B:72:0x01c3, B:71:0x01b8, B:28:0x0105, B:24:0x00f2, B:20:0x00df), top: B:340:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x01ec A[Catch: all -> 0x00b5, TryCatch #1 {all -> 0x00b5, blocks: (B:5:0x0042, B:6:0x0094, B:8:0x009a, B:10:0x00a6, B:14:0x00bb, B:15:0x00cc, B:17:0x00d2, B:21:0x00e9, B:25:0x00f8, B:29:0x010b, B:31:0x0111, B:33:0x0117, B:35:0x011d, B:37:0x0123, B:39:0x0129, B:41:0x0131, B:43:0x0139, B:45:0x0141, B:55:0x017a, B:57:0x0184, B:59:0x018a, B:61:0x0190, B:63:0x0196, B:73:0x01d5, B:75:0x01db, B:77:0x01e1, B:87:0x020f, B:88:0x0218, B:90:0x021e, B:95:0x022e, B:96:0x0243, B:98:0x0254, B:99:0x0274, B:100:0x027b, B:82:0x01ec, B:86:0x0207, B:85:0x01fd, B:67:0x01a3, B:72:0x01c3, B:71:0x01b8, B:28:0x0105, B:24:0x00f2, B:20:0x00df), top: B:340:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:85:0x01fd A[Catch: all -> 0x00b5, TryCatch #1 {all -> 0x00b5, blocks: (B:5:0x0042, B:6:0x0094, B:8:0x009a, B:10:0x00a6, B:14:0x00bb, B:15:0x00cc, B:17:0x00d2, B:21:0x00e9, B:25:0x00f8, B:29:0x010b, B:31:0x0111, B:33:0x0117, B:35:0x011d, B:37:0x0123, B:39:0x0129, B:41:0x0131, B:43:0x0139, B:45:0x0141, B:55:0x017a, B:57:0x0184, B:59:0x018a, B:61:0x0190, B:63:0x0196, B:73:0x01d5, B:75:0x01db, B:77:0x01e1, B:87:0x020f, B:88:0x0218, B:90:0x021e, B:95:0x022e, B:96:0x0243, B:98:0x0254, B:99:0x0274, B:100:0x027b, B:82:0x01ec, B:86:0x0207, B:85:0x01fd, B:67:0x01a3, B:72:0x01c3, B:71:0x01b8, B:28:0x0105, B:24:0x00f2, B:20:0x00df), top: B:340:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x021e A[Catch: all -> 0x00b5, TryCatch #1 {all -> 0x00b5, blocks: (B:5:0x0042, B:6:0x0094, B:8:0x009a, B:10:0x00a6, B:14:0x00bb, B:15:0x00cc, B:17:0x00d2, B:21:0x00e9, B:25:0x00f8, B:29:0x010b, B:31:0x0111, B:33:0x0117, B:35:0x011d, B:37:0x0123, B:39:0x0129, B:41:0x0131, B:43:0x0139, B:45:0x0141, B:55:0x017a, B:57:0x0184, B:59:0x018a, B:61:0x0190, B:63:0x0196, B:73:0x01d5, B:75:0x01db, B:77:0x01e1, B:87:0x020f, B:88:0x0218, B:90:0x021e, B:95:0x022e, B:96:0x0243, B:98:0x0254, B:99:0x0274, B:100:0x027b, B:82:0x01ec, B:86:0x0207, B:85:0x01fd, B:67:0x01a3, B:72:0x01c3, B:71:0x01b8, B:28:0x0105, B:24:0x00f2, B:20:0x00df), top: B:340:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x0226  */
    /* JADX WARN: Code duplicated, block: B:93:0x0227  */
    /* JADX WARN: Code duplicated, block: B:94:0x022c  */
    /* JADX WARN: Code duplicated, block: B:98:0x0254 A[Catch: all -> 0x00b5, LOOP:1: B:15:0x00cc->B:98:0x0254, LOOP_END, TryCatch #1 {all -> 0x00b5, blocks: (B:5:0x0042, B:6:0x0094, B:8:0x009a, B:10:0x00a6, B:14:0x00bb, B:15:0x00cc, B:17:0x00d2, B:21:0x00e9, B:25:0x00f8, B:29:0x010b, B:31:0x0111, B:33:0x0117, B:35:0x011d, B:37:0x0123, B:39:0x0129, B:41:0x0131, B:43:0x0139, B:45:0x0141, B:55:0x017a, B:57:0x0184, B:59:0x018a, B:61:0x0190, B:63:0x0196, B:73:0x01d5, B:75:0x01db, B:77:0x01e1, B:87:0x020f, B:88:0x0218, B:90:0x021e, B:95:0x022e, B:96:0x0243, B:98:0x0254, B:99:0x0274, B:100:0x027b, B:82:0x01ec, B:86:0x0207, B:85:0x01fd, B:67:0x01a3, B:72:0x01c3, B:71:0x01b8, B:28:0x0105, B:24:0x00f2, B:20:0x00df), top: B:340:0x0042 }] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Exception {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        jqa jqaVar;
        int i7;
        kqa kqaVar;
        nqa nqaVar;
        Object objC;
        Double dValueOf;
        mqa mqaVar;
        Double dValueOf2;
        iqa iqaVar;
        d8h d8hVar;
        int i8;
        int i9;
        int i10;
        int i11;
        jqa jqaVar2;
        int i12;
        kqa kqaVar2;
        nqa nqaVar2;
        Object objC2;
        mqa mqaVar2;
        iqa iqaVar2;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        jqa jqaVar3;
        int i18;
        kqa kqaVar3;
        nqa nqaVar3;
        Object objC3;
        Double dValueOf3;
        mqa mqaVar3;
        Double dValueOf4;
        iqa iqaVar3;
        byte b = this.b;
        dc8 dc8Var = this.c;
        switch (b) {
            case 0:
                ofu ofuVar = (ofu) obj;
                ofuVar.getClass();
                ufu ufuVarI1 = ofuVar.i1("\n                SELECT * FROM table_observation\n                WHERE canonical_id IS NOT NULL\n                ORDER BY datetime_millis DESC\n            ");
                try {
                    int iG = syi.G(ufuVarI1, "local_id");
                    int iG2 = syi.G(ufuVarI1, "canonical_id");
                    int iG3 = syi.G(ufuVarI1, "default_name");
                    int iG4 = syi.G(ufuVarI1, "image_file_name");
                    int iG5 = syi.G(ufuVarI1, "image_file_name_compressed");
                    int iG6 = syi.G(ufuVarI1, "datetime_millis");
                    int iG7 = syi.G(ufuVarI1, "trail_id");
                    int iG8 = syi.G(ufuVarI1, "name");
                    int iG9 = syi.G(ufuVarI1, "rating");
                    int iG10 = syi.G(ufuVarI1, "difficulty");
                    int iG11 = syi.G(ufuVarI1, "distance_meters");
                    int iG12 = syi.G(ufuVarI1, "latitude");
                    int iG13 = syi.G(ufuVarI1, "longitude");
                    int iG14 = syi.G(ufuVarI1, "elevation");
                    int iG15 = syi.G(ufuVarI1, "created_at_millis");
                    int iG16 = syi.G(ufuVarI1, "status");
                    int i19 = iG13;
                    qjj qjjVar = new qjj((Object) null);
                    while (ufuVarI1.g1()) {
                        iG12 = iG12;
                        long j = ufuVarI1.getLong(iG);
                        if (!qjjVar.b(j)) {
                            qjjVar.g(j, new ArrayList());
                            iG11 = iG11;
                        }
                    }
                    int i20 = iG12;
                    int i21 = iG11;
                    ufuVarI1.reset();
                    dc8Var.k(ofuVar, qjjVar);
                    ArrayList arrayList = new ArrayList();
                    while (ufuVarI1.g1()) {
                        long j2 = ufuVarI1.getLong(iG);
                        Long lValueOf = ufuVarI1.isNull(iG2) ? null : Long.valueOf(ufuVarI1.getLong(iG2));
                        String strQ0 = ufuVarI1.isNull(iG3) ? null : ufuVarI1.Q0(iG3);
                        String strQ1 = ufuVarI1.Q0(iG4);
                        String strQ2 = ufuVarI1.isNull(iG5) ? null : ufuVarI1.Q0(iG5);
                        if (ufuVarI1.isNull(iG6) && ufuVarI1.isNull(iG7) && ufuVarI1.isNull(iG8) && ufuVarI1.isNull(iG9) && ufuVarI1.isNull(iG10)) {
                            i3 = i21;
                            if (ufuVarI1.isNull(i3)) {
                                i2 = i20;
                                if (ufuVarI1.isNull(i2)) {
                                    i = i19;
                                    if (ufuVarI1.isNull(i)) {
                                        i4 = iG2;
                                        i5 = iG14;
                                        if (ufuVarI1.isNull(i5)) {
                                            i6 = i5;
                                            iG9 = iG9;
                                            iG8 = iG8;
                                            jqaVar = null;
                                        }
                                        iG15 = iG15;
                                        if (ufuVarI1.isNull(iG15)) {
                                            i7 = iG16;
                                            if (ufuVarI1.isNull(i7)) {
                                                kqaVar = null;
                                            }
                                            nqaVar = new nqa(j2, lValueOf, strQ0, strQ1, strQ2, jqaVar, kqaVar);
                                            objC = qjjVar.c(ufuVarI1.getLong(iG));
                                            if (objC != null) {
                                                throw new IllegalStateException("Required value was null.");
                                            }
                                            ArrayList arrayList2 = arrayList;
                                            arrayList2.add(new d8h(nqaVar, (List) objC));
                                            arrayList = arrayList2;
                                            iG16 = i7;
                                            i20 = i2;
                                            iG2 = i4;
                                            iG8 = iG8;
                                            iG9 = iG9;
                                            iG4 = iG4;
                                            i21 = i3;
                                            i19 = i;
                                            iG14 = i6;
                                        } else {
                                            i7 = iG16;
                                        }
                                        kqaVar = new kqa(ufuVarI1.getLong(iG15), dc8.d(ufuVarI1.Q0(i7)));
                                        nqaVar = new nqa(j2, lValueOf, strQ0, strQ1, strQ2, jqaVar, kqaVar);
                                        objC = qjjVar.c(ufuVarI1.getLong(iG));
                                        if (objC != null) {
                                            throw new IllegalStateException("Required value was null.");
                                        }
                                        ArrayList arrayList3 = arrayList;
                                        arrayList3.add(new d8h(nqaVar, (List) objC));
                                        arrayList = arrayList3;
                                        iG16 = i7;
                                        i20 = i2;
                                        iG2 = i4;
                                        iG8 = iG8;
                                        iG9 = iG9;
                                        iG4 = iG4;
                                        i21 = i3;
                                        i19 = i;
                                        iG14 = i6;
                                    }
                                    long j3 = ufuVarI1.getLong(iG6);
                                    if (!ufuVarI1.isNull(iG7) && ufuVarI1.isNull(iG8) && ufuVarI1.isNull(iG9) && ufuVarI1.isNull(iG10) && ufuVarI1.isNull(i3)) {
                                        mqaVar = null;
                                    } else {
                                        long j4 = ufuVarI1.getLong(iG7);
                                        String strQ3 = ufuVarI1.Q0(iG8);
                                        if (ufuVarI1.isNull(iG9)) {
                                            dValueOf = null;
                                        } else {
                                            dValueOf = Double.valueOf(ufuVarI1.getDouble(iG9));
                                        }
                                        mqaVar = new mqa(j4, strQ3, dValueOf, (int) ufuVarI1.getLong(iG10), ufuVarI1.getDouble(i3));
                                    }
                                    if (!ufuVarI1.isNull(i2) && ufuVarI1.isNull(i) && ufuVarI1.isNull(i5)) {
                                        iqaVar = null;
                                    } else {
                                        double d = ufuVarI1.getDouble(i2);
                                        double d2 = ufuVarI1.getDouble(i);
                                        if (ufuVarI1.isNull(i5)) {
                                            dValueOf2 = null;
                                        } else {
                                            dValueOf2 = Double.valueOf(ufuVarI1.getDouble(i5));
                                        }
                                        iqaVar = new iqa(d, d2, dValueOf2);
                                    }
                                    i6 = i5;
                                    jqaVar = new jqa(mqaVar, iqaVar, j3);
                                    iG15 = iG15;
                                    if (ufuVarI1.isNull(iG15)) {
                                        i7 = iG16;
                                        if (ufuVarI1.isNull(i7)) {
                                            kqaVar = null;
                                        }
                                        nqaVar = new nqa(j2, lValueOf, strQ0, strQ1, strQ2, jqaVar, kqaVar);
                                        objC = qjjVar.c(ufuVarI1.getLong(iG));
                                        if (objC != null) {
                                            throw new IllegalStateException("Required value was null.");
                                        }
                                        ArrayList arrayList4 = arrayList;
                                        arrayList4.add(new d8h(nqaVar, (List) objC));
                                        arrayList = arrayList4;
                                        iG16 = i7;
                                        i20 = i2;
                                        iG2 = i4;
                                        iG8 = iG8;
                                        iG9 = iG9;
                                        iG4 = iG4;
                                        i21 = i3;
                                        i19 = i;
                                        iG14 = i6;
                                    } else {
                                        i7 = iG16;
                                    }
                                    kqaVar = new kqa(ufuVarI1.getLong(iG15), dc8.d(ufuVarI1.Q0(i7)));
                                    nqaVar = new nqa(j2, lValueOf, strQ0, strQ1, strQ2, jqaVar, kqaVar);
                                    objC = qjjVar.c(ufuVarI1.getLong(iG));
                                    if (objC != null) {
                                        throw new IllegalStateException("Required value was null.");
                                    }
                                    ArrayList arrayList5 = arrayList;
                                    arrayList5.add(new d8h(nqaVar, (List) objC));
                                    arrayList = arrayList5;
                                    iG16 = i7;
                                    i20 = i2;
                                    iG2 = i4;
                                    iG8 = iG8;
                                    iG9 = iG9;
                                    iG4 = iG4;
                                    i21 = i3;
                                    i19 = i;
                                    iG14 = i6;
                                } else {
                                    i = i19;
                                }
                            } else {
                                i = i19;
                                i2 = i20;
                            }
                        } else {
                            i = i19;
                            i2 = i20;
                            i3 = i21;
                        }
                        i4 = iG2;
                        i5 = iG14;
                        long j5 = ufuVarI1.getLong(iG6);
                        if (!ufuVarI1.isNull(iG7)) {
                            long j6 = ufuVarI1.getLong(iG7);
                            String strQ4 = ufuVarI1.Q0(iG8);
                            if (ufuVarI1.isNull(iG9)) {
                                dValueOf = null;
                            } else {
                                dValueOf = Double.valueOf(ufuVarI1.getDouble(iG9));
                            }
                            mqaVar = new mqa(j6, strQ4, dValueOf, (int) ufuVarI1.getLong(iG10), ufuVarI1.getDouble(i3));
                        } else {
                            long j7 = ufuVarI1.getLong(iG7);
                            String strQ5 = ufuVarI1.Q0(iG8);
                            if (ufuVarI1.isNull(iG9)) {
                                dValueOf = null;
                            } else {
                                dValueOf = Double.valueOf(ufuVarI1.getDouble(iG9));
                            }
                            mqaVar = new mqa(j7, strQ5, dValueOf, (int) ufuVarI1.getLong(iG10), ufuVarI1.getDouble(i3));
                        }
                        if (!ufuVarI1.isNull(i2)) {
                            double d3 = ufuVarI1.getDouble(i2);
                            double d4 = ufuVarI1.getDouble(i);
                            if (ufuVarI1.isNull(i5)) {
                                dValueOf2 = null;
                            } else {
                                dValueOf2 = Double.valueOf(ufuVarI1.getDouble(i5));
                            }
                            iqaVar = new iqa(d3, d4, dValueOf2);
                        } else {
                            double d5 = ufuVarI1.getDouble(i2);
                            double d6 = ufuVarI1.getDouble(i);
                            if (ufuVarI1.isNull(i5)) {
                                dValueOf2 = null;
                            } else {
                                dValueOf2 = Double.valueOf(ufuVarI1.getDouble(i5));
                            }
                            iqaVar = new iqa(d5, d6, dValueOf2);
                        }
                        i6 = i5;
                        jqaVar = new jqa(mqaVar, iqaVar, j5);
                        iG15 = iG15;
                        if (ufuVarI1.isNull(iG15)) {
                            i7 = iG16;
                            if (ufuVarI1.isNull(i7)) {
                                kqaVar = null;
                            }
                            nqaVar = new nqa(j2, lValueOf, strQ0, strQ1, strQ2, jqaVar, kqaVar);
                            objC = qjjVar.c(ufuVarI1.getLong(iG));
                            if (objC != null) {
                                throw new IllegalStateException("Required value was null.");
                            }
                            ArrayList arrayList6 = arrayList;
                            arrayList6.add(new d8h(nqaVar, (List) objC));
                            arrayList = arrayList6;
                            iG16 = i7;
                            i20 = i2;
                            iG2 = i4;
                            iG8 = iG8;
                            iG9 = iG9;
                            iG4 = iG4;
                            i21 = i3;
                            i19 = i;
                            iG14 = i6;
                        } else {
                            i7 = iG16;
                        }
                        kqaVar = new kqa(ufuVarI1.getLong(iG15), dc8.d(ufuVarI1.Q0(i7)));
                        nqaVar = new nqa(j2, lValueOf, strQ0, strQ1, strQ2, jqaVar, kqaVar);
                        objC = qjjVar.c(ufuVarI1.getLong(iG));
                        if (objC != null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        ArrayList arrayList7 = arrayList;
                        arrayList7.add(new d8h(nqaVar, (List) objC));
                        arrayList = arrayList7;
                        iG16 = i7;
                        i20 = i2;
                        iG2 = i4;
                        iG8 = iG8;
                        iG9 = iG9;
                        iG4 = iG4;
                        i21 = i3;
                        i19 = i;
                        iG14 = i6;
                    }
                    ArrayList arrayList8 = arrayList;
                    ufuVarI1.close();
                    return arrayList8;
                } catch (Throwable th) {
                    ufuVarI1.close();
                    throw th;
                }
            case 1:
                ofu ofuVar2 = (ofu) obj;
                ofuVar2.getClass();
                ufu ufuVarI2 = ofuVar2.i1("\n                SELECT * FROM table_park_stamp\n            ");
                try {
                    int iG17 = syi.G(ufuVarI2, "local_id");
                    int iG18 = syi.G(ufuVarI2, "park_canonical_id");
                    int iG19 = syi.G(ufuVarI2, "park_name");
                    int iG20 = syi.G(ufuVarI2, "asset_name");
                    int iG21 = syi.G(ufuVarI2, "visited");
                    int iG22 = syi.G(ufuVarI2, "share_asset_order");
                    qjj qjjVar2 = new qjj((Object) null);
                    while (ufuVarI2.g1()) {
                        long j8 = ufuVarI2.getLong(iG18);
                        if (!qjjVar2.b(j8)) {
                            qjjVar2.g(j8, new ArrayList());
                        }
                    }
                    ufuVarI2.reset();
                    dc8Var.m(ofuVar2, qjjVar2);
                    ArrayList arrayList9 = new ArrayList();
                    while (ufuVarI2.g1()) {
                        int i22 = iG19;
                        yqa yqaVar = new yqa(ufuVarI2.getLong(iG17), ufuVarI2.getLong(iG18), ufuVarI2.Q0(iG19), ufuVarI2.Q0(iG20), ((int) ufuVarI2.getLong(iG21)) != 0, ufuVarI2.isNull(iG22) ? null : Integer.valueOf((int) ufuVarI2.getLong(iG22)));
                        Object objC4 = qjjVar2.c(ufuVarI2.getLong(iG18));
                        if (objC4 == null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        arrayList9.add(new f8h(yqaVar, (List) objC4));
                        iG19 = i22;
                    }
                    ufuVarI2.close();
                    return arrayList9;
                } catch (Throwable th2) {
                    ufuVarI2.close();
                    throw th2;
                }
            case 2:
                ofu ofuVar3 = (ofu) obj;
                ofuVar3.getClass();
                ufu ufuVarI3 = ofuVar3.i1("\n                SELECT * FROM table_observation\n                ORDER BY datetime_millis DESC\n                LIMIT 1\n            ");
                try {
                    int iG23 = syi.G(ufuVarI3, "local_id");
                    int iG24 = syi.G(ufuVarI3, "canonical_id");
                    int iG25 = syi.G(ufuVarI3, "default_name");
                    int iG26 = syi.G(ufuVarI3, "image_file_name");
                    int iG27 = syi.G(ufuVarI3, "image_file_name_compressed");
                    int iG28 = syi.G(ufuVarI3, "datetime_millis");
                    int iG29 = syi.G(ufuVarI3, "trail_id");
                    int iG30 = syi.G(ufuVarI3, "name");
                    int iG31 = syi.G(ufuVarI3, "rating");
                    int iG32 = syi.G(ufuVarI3, "difficulty");
                    int iG33 = syi.G(ufuVarI3, "distance_meters");
                    int iG34 = syi.G(ufuVarI3, "latitude");
                    int iG35 = syi.G(ufuVarI3, "longitude");
                    int iG36 = syi.G(ufuVarI3, "elevation");
                    int iG37 = syi.G(ufuVarI3, "created_at_millis");
                    int iG38 = syi.G(ufuVarI3, "status");
                    qjj qjjVar3 = new qjj((Object) null);
                    while (ufuVarI3.g1()) {
                        iG34 = iG34;
                        long j9 = ufuVarI3.getLong(iG23);
                        if (!qjjVar3.b(j9)) {
                            qjjVar3.g(j9, new ArrayList());
                            iG33 = iG33;
                        }
                    }
                    int i23 = iG34;
                    int i24 = iG33;
                    ufuVarI3.reset();
                    dc8Var.k(ofuVar3, qjjVar3);
                    if (ufuVarI3.g1()) {
                        long j10 = ufuVarI3.getLong(iG23);
                        Long lValueOf2 = ufuVarI3.isNull(iG24) ? null : Long.valueOf(ufuVarI3.getLong(iG24));
                        String strQ6 = ufuVarI3.isNull(iG25) ? null : ufuVarI3.Q0(iG25);
                        String strQ7 = ufuVarI3.Q0(iG26);
                        String strQ8 = ufuVarI3.isNull(iG27) ? null : ufuVarI3.Q0(iG27);
                        if (ufuVarI3.isNull(iG28) && ufuVarI3.isNull(iG29) && ufuVarI3.isNull(iG30) && ufuVarI3.isNull(iG31) && ufuVarI3.isNull(iG32)) {
                            i11 = i24;
                            if (ufuVarI3.isNull(i11)) {
                                i10 = i23;
                                if (ufuVarI3.isNull(i10)) {
                                    i9 = iG35;
                                    if (ufuVarI3.isNull(i9)) {
                                        i8 = iG36;
                                        if (ufuVarI3.isNull(i8)) {
                                            jqaVar2 = null;
                                        }
                                        if (ufuVarI3.isNull(iG37)) {
                                            i12 = iG38;
                                            if (!ufuVarI3.isNull(i12)) {
                                                kqaVar2 = null;
                                            }
                                            nqaVar2 = new nqa(j10, lValueOf2, strQ6, strQ7, strQ8, jqaVar2, kqaVar2);
                                            objC2 = qjjVar3.c(ufuVarI3.getLong(iG23));
                                            if (objC2 != null) {
                                                throw new IllegalStateException("Required value was null.");
                                            }
                                            d8hVar = new d8h(nqaVar2, (List) objC2);
                                        } else {
                                            i12 = iG38;
                                        }
                                        kqaVar2 = new kqa(ufuVarI3.getLong(iG37), dc8.d(ufuVarI3.Q0(i12)));
                                        nqaVar2 = new nqa(j10, lValueOf2, strQ6, strQ7, strQ8, jqaVar2, kqaVar2);
                                        objC2 = qjjVar3.c(ufuVarI3.getLong(iG23));
                                        if (objC2 != null) {
                                            throw new IllegalStateException("Required value was null.");
                                        }
                                        d8hVar = new d8h(nqaVar2, (List) objC2);
                                    } else {
                                        i8 = iG36;
                                    }
                                } else {
                                    i8 = iG36;
                                    i9 = iG35;
                                }
                            } else {
                                i8 = iG36;
                                i9 = iG35;
                                i10 = i23;
                            }
                        } else {
                            i8 = iG36;
                            i9 = iG35;
                            i10 = i23;
                            i11 = i24;
                        }
                        long j11 = ufuVarI3.getLong(iG28);
                        if (ufuVarI3.isNull(iG29) && ufuVarI3.isNull(iG30) && ufuVarI3.isNull(iG31) && ufuVarI3.isNull(iG32) && ufuVarI3.isNull(i11)) {
                            mqaVar2 = null;
                        } else {
                            mqaVar2 = new mqa(ufuVarI3.getLong(iG29), ufuVarI3.Q0(iG30), ufuVarI3.isNull(iG31) ? null : Double.valueOf(ufuVarI3.getDouble(iG31)), (int) ufuVarI3.getLong(iG32), ufuVarI3.getDouble(i11));
                        }
                        if (ufuVarI3.isNull(i10) && ufuVarI3.isNull(i9) && ufuVarI3.isNull(i8)) {
                            iqaVar2 = null;
                        } else {
                            iqaVar2 = new iqa(ufuVarI3.getDouble(i10), ufuVarI3.getDouble(i9), ufuVarI3.isNull(i8) ? null : Double.valueOf(ufuVarI3.getDouble(i8)));
                        }
                        jqaVar2 = new jqa(mqaVar2, iqaVar2, j11);
                        if (ufuVarI3.isNull(iG37)) {
                            i12 = iG38;
                            if (!ufuVarI3.isNull(i12)) {
                                kqaVar2 = null;
                            }
                            nqaVar2 = new nqa(j10, lValueOf2, strQ6, strQ7, strQ8, jqaVar2, kqaVar2);
                            objC2 = qjjVar3.c(ufuVarI3.getLong(iG23));
                            if (objC2 != null) {
                                throw new IllegalStateException("Required value was null.");
                            }
                            d8hVar = new d8h(nqaVar2, (List) objC2);
                        } else {
                            i12 = iG38;
                        }
                        kqaVar2 = new kqa(ufuVarI3.getLong(iG37), dc8.d(ufuVarI3.Q0(i12)));
                        nqaVar2 = new nqa(j10, lValueOf2, strQ6, strQ7, strQ8, jqaVar2, kqaVar2);
                        objC2 = qjjVar3.c(ufuVarI3.getLong(iG23));
                        if (objC2 != null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        d8hVar = new d8h(nqaVar2, (List) objC2);
                    } else {
                        d8hVar = null;
                    }
                    ufuVarI3.close();
                    return d8hVar;
                } catch (Throwable th3) {
                    ufuVarI3.close();
                    throw th3;
                }
            case 3:
                return a(obj);
            case 4:
                return b(obj);
            default:
                ofu ofuVar4 = (ofu) obj;
                ofuVar4.getClass();
                ufu ufuVarI4 = ofuVar4.i1("\n                SELECT * FROM table_observation\n                ORDER BY datetime_millis DESC\n            ");
                try {
                    int iG39 = syi.G(ufuVarI4, "local_id");
                    int iG40 = syi.G(ufuVarI4, "canonical_id");
                    int iG41 = syi.G(ufuVarI4, "default_name");
                    int iG42 = syi.G(ufuVarI4, "image_file_name");
                    int iG43 = syi.G(ufuVarI4, "image_file_name_compressed");
                    int iG44 = syi.G(ufuVarI4, "datetime_millis");
                    int iG45 = syi.G(ufuVarI4, "trail_id");
                    int iG46 = syi.G(ufuVarI4, "name");
                    int iG47 = syi.G(ufuVarI4, "rating");
                    int iG48 = syi.G(ufuVarI4, "difficulty");
                    int iG49 = syi.G(ufuVarI4, "distance_meters");
                    int iG50 = syi.G(ufuVarI4, "latitude");
                    int iG51 = syi.G(ufuVarI4, "longitude");
                    int iG52 = syi.G(ufuVarI4, "elevation");
                    int iG53 = syi.G(ufuVarI4, "created_at_millis");
                    int iG54 = syi.G(ufuVarI4, "status");
                    int i25 = iG51;
                    qjj qjjVar4 = new qjj((Object) null);
                    while (ufuVarI4.g1()) {
                        iG50 = iG50;
                        long j12 = ufuVarI4.getLong(iG39);
                        if (!qjjVar4.b(j12)) {
                            qjjVar4.g(j12, new ArrayList());
                            iG49 = iG49;
                        }
                    }
                    int i26 = iG50;
                    int i27 = iG49;
                    ufuVarI4.reset();
                    dc8Var.k(ofuVar4, qjjVar4);
                    ArrayList arrayList10 = new ArrayList();
                    while (ufuVarI4.g1()) {
                        long j13 = ufuVarI4.getLong(iG39);
                        Long lValueOf3 = ufuVarI4.isNull(iG40) ? null : Long.valueOf(ufuVarI4.getLong(iG40));
                        String strQ9 = ufuVarI4.isNull(iG41) ? null : ufuVarI4.Q0(iG41);
                        String strQ10 = ufuVarI4.Q0(iG42);
                        String strQ11 = ufuVarI4.isNull(iG43) ? null : ufuVarI4.Q0(iG43);
                        if (ufuVarI4.isNull(iG44) && ufuVarI4.isNull(iG45) && ufuVarI4.isNull(iG46) && ufuVarI4.isNull(iG47) && ufuVarI4.isNull(iG48)) {
                            i15 = i27;
                            if (ufuVarI4.isNull(i15)) {
                                i14 = i26;
                                if (ufuVarI4.isNull(i14)) {
                                    i13 = i25;
                                    if (ufuVarI4.isNull(i13)) {
                                        iG40 = iG40;
                                        i16 = iG52;
                                        if (ufuVarI4.isNull(i16)) {
                                            i17 = i16;
                                            iG47 = iG47;
                                            iG46 = iG46;
                                            jqaVar3 = null;
                                        } else {
                                            long j14 = ufuVarI4.getLong(iG44);
                                            if (!ufuVarI4.isNull(iG45) && ufuVarI4.isNull(iG46) && ufuVarI4.isNull(iG47) && ufuVarI4.isNull(iG48) && ufuVarI4.isNull(i15)) {
                                                mqaVar3 = null;
                                            } else {
                                                long j15 = ufuVarI4.getLong(iG45);
                                                String strQ12 = ufuVarI4.Q0(iG46);
                                                if (ufuVarI4.isNull(iG47)) {
                                                    dValueOf3 = null;
                                                } else {
                                                    dValueOf3 = Double.valueOf(ufuVarI4.getDouble(iG47));
                                                }
                                                mqaVar3 = new mqa(j15, strQ12, dValueOf3, (int) ufuVarI4.getLong(iG48), ufuVarI4.getDouble(i15));
                                            }
                                            if (!ufuVarI4.isNull(i14) && ufuVarI4.isNull(i13) && ufuVarI4.isNull(i16)) {
                                                iqaVar3 = null;
                                            } else {
                                                double d7 = ufuVarI4.getDouble(i14);
                                                double d8 = ufuVarI4.getDouble(i13);
                                                if (ufuVarI4.isNull(i16)) {
                                                    dValueOf4 = null;
                                                } else {
                                                    dValueOf4 = Double.valueOf(ufuVarI4.getDouble(i16));
                                                }
                                                iqaVar3 = new iqa(d7, d8, dValueOf4);
                                            }
                                            i17 = i16;
                                            jqaVar3 = new jqa(mqaVar3, iqaVar3, j14);
                                        }
                                    }
                                    iG53 = iG53;
                                    if (ufuVarI4.isNull(iG53)) {
                                        i18 = iG54;
                                        if (!ufuVarI4.isNull(i18)) {
                                            kqaVar3 = null;
                                        }
                                        nqaVar3 = new nqa(j13, lValueOf3, strQ9, strQ10, strQ11, jqaVar3, kqaVar3);
                                        objC3 = qjjVar4.c(ufuVarI4.getLong(iG39));
                                        if (objC3 != null) {
                                            throw new IllegalStateException("Required value was null.");
                                        }
                                        arrayList10.add(new d8h(nqaVar3, (List) objC3));
                                        iG42 = iG42;
                                        iG54 = i18;
                                        iG40 = iG40;
                                        iG43 = iG43;
                                        iG46 = iG46;
                                        iG47 = iG47;
                                        iG52 = i17;
                                        i27 = i15;
                                        i26 = i14;
                                        i25 = i13;
                                    } else {
                                        i18 = iG54;
                                    }
                                    kqaVar3 = new kqa(ufuVarI4.getLong(iG53), dc8.d(ufuVarI4.Q0(i18)));
                                    nqaVar3 = new nqa(j13, lValueOf3, strQ9, strQ10, strQ11, jqaVar3, kqaVar3);
                                    objC3 = qjjVar4.c(ufuVarI4.getLong(iG39));
                                    if (objC3 != null) {
                                        throw new IllegalStateException("Required value was null.");
                                    }
                                    arrayList10.add(new d8h(nqaVar3, (List) objC3));
                                    iG42 = iG42;
                                    iG54 = i18;
                                    iG40 = iG40;
                                    iG43 = iG43;
                                    iG46 = iG46;
                                    iG47 = iG47;
                                    iG52 = i17;
                                    i27 = i15;
                                    i26 = i14;
                                    i25 = i13;
                                } else {
                                    i13 = i25;
                                }
                            } else {
                                i13 = i25;
                                i14 = i26;
                            }
                        } else {
                            i13 = i25;
                            i14 = i26;
                            i15 = i27;
                        }
                        i16 = iG52;
                        long j16 = ufuVarI4.getLong(iG44);
                        if (!ufuVarI4.isNull(iG45)) {
                            long j17 = ufuVarI4.getLong(iG45);
                            String strQ13 = ufuVarI4.Q0(iG46);
                            if (ufuVarI4.isNull(iG47)) {
                                dValueOf3 = null;
                            } else {
                                dValueOf3 = Double.valueOf(ufuVarI4.getDouble(iG47));
                            }
                            mqaVar3 = new mqa(j17, strQ13, dValueOf3, (int) ufuVarI4.getLong(iG48), ufuVarI4.getDouble(i15));
                        } else {
                            long j18 = ufuVarI4.getLong(iG45);
                            String strQ14 = ufuVarI4.Q0(iG46);
                            if (ufuVarI4.isNull(iG47)) {
                                dValueOf3 = null;
                            } else {
                                dValueOf3 = Double.valueOf(ufuVarI4.getDouble(iG47));
                            }
                            mqaVar3 = new mqa(j18, strQ14, dValueOf3, (int) ufuVarI4.getLong(iG48), ufuVarI4.getDouble(i15));
                        }
                        if (!ufuVarI4.isNull(i14)) {
                            double d9 = ufuVarI4.getDouble(i14);
                            double d10 = ufuVarI4.getDouble(i13);
                            if (ufuVarI4.isNull(i16)) {
                                dValueOf4 = null;
                            } else {
                                dValueOf4 = Double.valueOf(ufuVarI4.getDouble(i16));
                            }
                            iqaVar3 = new iqa(d9, d10, dValueOf4);
                        } else {
                            double d11 = ufuVarI4.getDouble(i14);
                            double d12 = ufuVarI4.getDouble(i13);
                            if (ufuVarI4.isNull(i16)) {
                                dValueOf4 = null;
                            } else {
                                dValueOf4 = Double.valueOf(ufuVarI4.getDouble(i16));
                            }
                            iqaVar3 = new iqa(d11, d12, dValueOf4);
                        }
                        i17 = i16;
                        jqaVar3 = new jqa(mqaVar3, iqaVar3, j16);
                        iG53 = iG53;
                        if (ufuVarI4.isNull(iG53)) {
                            i18 = iG54;
                            if (!ufuVarI4.isNull(i18)) {
                                kqaVar3 = null;
                            }
                            nqaVar3 = new nqa(j13, lValueOf3, strQ9, strQ10, strQ11, jqaVar3, kqaVar3);
                            objC3 = qjjVar4.c(ufuVarI4.getLong(iG39));
                            if (objC3 != null) {
                                throw new IllegalStateException("Required value was null.");
                            }
                            arrayList10.add(new d8h(nqaVar3, (List) objC3));
                            iG42 = iG42;
                            iG54 = i18;
                            iG40 = iG40;
                            iG43 = iG43;
                            iG46 = iG46;
                            iG47 = iG47;
                            iG52 = i17;
                            i27 = i15;
                            i26 = i14;
                            i25 = i13;
                        } else {
                            i18 = iG54;
                        }
                        kqaVar3 = new kqa(ufuVarI4.getLong(iG53), dc8.d(ufuVarI4.Q0(i18)));
                        nqaVar3 = new nqa(j13, lValueOf3, strQ9, strQ10, strQ11, jqaVar3, kqaVar3);
                        objC3 = qjjVar4.c(ufuVarI4.getLong(iG39));
                        if (objC3 != null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        arrayList10.add(new d8h(nqaVar3, (List) objC3));
                        iG42 = iG42;
                        iG54 = i18;
                        iG40 = iG40;
                        iG43 = iG43;
                        iG46 = iG46;
                        iG47 = iG47;
                        iG52 = i17;
                        i27 = i15;
                        i26 = i14;
                        i25 = i13;
                    }
                    ufuVarI4.close();
                    return arrayList10;
                } catch (Throwable th4) {
                    ufuVarI4.close();
                    throw th4;
                }
        }
    }
}
