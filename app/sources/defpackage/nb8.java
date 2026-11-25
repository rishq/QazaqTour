package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class nb8 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ long c;
    public final /* synthetic */ dc8 d;

    public /* synthetic */ nb8(long j, dc8 dc8Var, byte b) {
        this.b = b;
        this.c = j;
        this.d = dc8Var;
    }

    /* JADX WARN: Code duplicated, block: B:60:0x0186  */
    /* JADX WARN: Code duplicated, block: B:61:0x0189 A[Catch: all -> 0x009b, TryCatch #0 {all -> 0x009b, blocks: (B:3:0x0014, B:4:0x007e, B:6:0x0084, B:8:0x0092, B:11:0x009e, B:13:0x00a8, B:15:0x00b6, B:16:0x00c8, B:18:0x00ce, B:22:0x00ed, B:26:0x0100, B:30:0x010d, B:35:0x011f, B:40:0x0131, B:42:0x0137, B:48:0x014b, B:52:0x0157, B:57:0x016c, B:58:0x0174, B:62:0x0193, B:65:0x01b5, B:67:0x01c5, B:68:0x01e5, B:69:0x01ea, B:70:0x01eb, B:71:0x01f0, B:61:0x0189, B:56:0x0163, B:51:0x0153, B:39:0x012a, B:34:0x0118, B:25:0x00f6, B:21:0x00e7), top: B:76:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x01b5 A[Catch: all -> 0x009b, TRY_ENTER, TryCatch #0 {all -> 0x009b, blocks: (B:3:0x0014, B:4:0x007e, B:6:0x0084, B:8:0x0092, B:11:0x009e, B:13:0x00a8, B:15:0x00b6, B:16:0x00c8, B:18:0x00ce, B:22:0x00ed, B:26:0x0100, B:30:0x010d, B:35:0x011f, B:40:0x0131, B:42:0x0137, B:48:0x014b, B:52:0x0157, B:57:0x016c, B:58:0x0174, B:62:0x0193, B:65:0x01b5, B:67:0x01c5, B:68:0x01e5, B:69:0x01ea, B:70:0x01eb, B:71:0x01f0, B:61:0x0189, B:56:0x0163, B:51:0x0153, B:39:0x012a, B:34:0x0118, B:25:0x00f6, B:21:0x00e7), top: B:76:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x01c5 A[Catch: all -> 0x009b, LOOP:1: B:16:0x00c8->B:67:0x01c5, LOOP_END, TryCatch #0 {all -> 0x009b, blocks: (B:3:0x0014, B:4:0x007e, B:6:0x0084, B:8:0x0092, B:11:0x009e, B:13:0x00a8, B:15:0x00b6, B:16:0x00c8, B:18:0x00ce, B:22:0x00ed, B:26:0x0100, B:30:0x010d, B:35:0x011f, B:40:0x0131, B:42:0x0137, B:48:0x014b, B:52:0x0157, B:57:0x016c, B:58:0x0174, B:62:0x0193, B:65:0x01b5, B:67:0x01c5, B:68:0x01e5, B:69:0x01ea, B:70:0x01eb, B:71:0x01f0, B:61:0x0189, B:56:0x0163, B:51:0x0153, B:39:0x012a, B:34:0x0118, B:25:0x00f6, B:21:0x00e7), top: B:76:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x01eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x01e5 A[SYNTHETIC] */
    private final Object a(Object obj) throws Exception {
        int i;
        nmq nmqVar;
        int i2;
        int i3;
        Double dValueOf;
        dra draVar;
        int i4;
        int i5;
        Object objC;
        List list;
        int i6;
        int i7;
        Object objC2;
        long j = this.c;
        dc8 dc8Var = this.d;
        ofu ofuVar = (ofu) obj;
        ofuVar.getClass();
        ufu ufuVarI1 = ofuVar.i1("\n                SELECT * FROM table_poi\n                INNER JOIN table_join_trail_to_on_trail_poi ON table_poi.canonical_poi_id = table_join_trail_to_on_trail_poi.canonical_poi_id\n                WHERE canonical_trail_id = ?\n            ");
        try {
            ufuVarI1.p(1, j);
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
            int i8 = iG12;
            qjj qjjVar = new qjj((Object) null);
            int i9 = iG11;
            qjj qjjVar2 = new qjj((Object) null);
            while (ufuVarI1.g1()) {
                int i10 = iG9;
                int i11 = iG10;
                long j2 = ufuVarI1.getLong(iG2);
                if (!qjjVar.b(j2)) {
                    qjjVar.g(j2, new ArrayList());
                }
                long j3 = ufuVarI1.getLong(iG2);
                if (!qjjVar2.b(j3)) {
                    qjjVar2.g(j3, new ArrayList());
                }
                iG9 = i10;
                iG10 = i11;
            }
            int i12 = iG9;
            int i13 = iG10;
            ufuVarI1.reset();
            dc8Var.p(ofuVar, qjjVar);
            dc8Var.i(ofuVar, qjjVar2);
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
                int i14 = i12;
                String strQ4 = ufuVarI1.isNull(i14) ? null : ufuVarI1.Q0(i14);
                int i15 = i13;
                if (ufuVarI1.isNull(i15)) {
                    i = i9;
                    if (ufuVarI1.isNull(i)) {
                        iG = iG;
                        nmqVar = null;
                    }
                    int i16 = i8;
                    double d = ufuVarI1.getDouble(i16);
                    i2 = iG13;
                    double d2 = ufuVarI1.getDouble(i2);
                    i3 = iG14;
                    if (ufuVarI1.isNull(i3)) {
                        dValueOf = null;
                    } else {
                        dValueOf = Double.valueOf(ufuVarI1.getDouble(i3));
                    }
                    draVar = new dra(j4, j5, strQ0, nmqVar, strQ1, strQ2, new smq(d, d2, dValueOf), dValueOf2, z, strQ3, strQ4);
                    i8 = i16;
                    i4 = iG3;
                    i5 = iG4;
                    objC = qjjVar.c(ufuVarI1.getLong(iG2));
                    if (objC != null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    list = (List) objC;
                    i6 = iG5;
                    i7 = iG6;
                    objC2 = qjjVar2.c(ufuVarI1.getLong(iG2));
                    if (objC2 != null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    arrayList.add(new g8h(draVar, list, (List) objC2));
                    iG3 = i4;
                    iG13 = i2;
                    iG4 = i5;
                    iG = iG;
                    iG5 = i6;
                    iG6 = i7;
                    i13 = i15;
                    iG14 = i3;
                    i12 = i14;
                    i9 = i;
                } else {
                    i = i9;
                }
                nmqVar = new nmq(ufuVarI1.isNull(i15) ? null : ufuVarI1.Q0(i15), ufuVarI1.isNull(i) ? null : ufuVarI1.Q0(i));
                int i17 = i8;
                double d3 = ufuVarI1.getDouble(i17);
                i2 = iG13;
                double d4 = ufuVarI1.getDouble(i2);
                i3 = iG14;
                if (ufuVarI1.isNull(i3)) {
                    dValueOf = null;
                } else {
                    dValueOf = Double.valueOf(ufuVarI1.getDouble(i3));
                }
                draVar = new dra(j4, j5, strQ0, nmqVar, strQ1, strQ2, new smq(d3, d4, dValueOf), dValueOf2, z, strQ3, strQ4);
                i8 = i17;
                i4 = iG3;
                i5 = iG4;
                objC = qjjVar.c(ufuVarI1.getLong(iG2));
                if (objC != null) {
                    throw new IllegalStateException("Required value was null.");
                }
                list = (List) objC;
                i6 = iG5;
                i7 = iG6;
                objC2 = qjjVar2.c(ufuVarI1.getLong(iG2));
                if (objC2 != null) {
                    throw new IllegalStateException("Required value was null.");
                }
                arrayList.add(new g8h(draVar, list, (List) objC2));
                iG3 = i4;
                iG13 = i2;
                iG4 = i5;
                iG = iG;
                iG5 = i6;
                iG6 = i7;
                i13 = i15;
                iG14 = i3;
                i12 = i14;
                i9 = i;
            }
            ufuVarI1.close();
            return arrayList;
        } catch (Throwable th) {
            ufuVarI1.close();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:223:0x0555 A[Catch: all -> 0x040e, TryCatch #3 {all -> 0x040e, blocks: (B:140:0x0391, B:141:0x03ec, B:143:0x03f2, B:145:0x03fe, B:150:0x0414, B:152:0x0426, B:156:0x043d, B:160:0x044c, B:164:0x045f, B:166:0x0465, B:168:0x046b, B:170:0x0471, B:172:0x0477, B:174:0x047d, B:176:0x0485, B:178:0x048d, B:180:0x0495, B:189:0x04bb, B:191:0x04c5, B:193:0x04cb, B:195:0x04d1, B:197:0x04d7, B:206:0x050d, B:208:0x0513, B:210:0x0519, B:220:0x0546, B:221:0x054f, B:223:0x0555, B:228:0x0563, B:229:0x0576, B:231:0x0587, B:232:0x058f, B:233:0x0596, B:214:0x0522, B:219:0x0541, B:218:0x0537, B:201:0x04e0, B:205:0x04fb, B:204:0x04f1, B:163:0x0459, B:159:0x0446, B:155:0x0433), top: B:280:0x0391 }] */
    /* JADX WARN: Code duplicated, block: B:225:0x055d  */
    /* JADX WARN: Code duplicated, block: B:226:0x055e  */
    /* JADX WARN: Code duplicated, block: B:227:0x0561  */
    /* JADX WARN: Code duplicated, block: B:231:0x0587 A[Catch: all -> 0x040e, TryCatch #3 {all -> 0x040e, blocks: (B:140:0x0391, B:141:0x03ec, B:143:0x03f2, B:145:0x03fe, B:150:0x0414, B:152:0x0426, B:156:0x043d, B:160:0x044c, B:164:0x045f, B:166:0x0465, B:168:0x046b, B:170:0x0471, B:172:0x0477, B:174:0x047d, B:176:0x0485, B:178:0x048d, B:180:0x0495, B:189:0x04bb, B:191:0x04c5, B:193:0x04cb, B:195:0x04d1, B:197:0x04d7, B:206:0x050d, B:208:0x0513, B:210:0x0519, B:220:0x0546, B:221:0x054f, B:223:0x0555, B:228:0x0563, B:229:0x0576, B:231:0x0587, B:232:0x058f, B:233:0x0596, B:214:0x0522, B:219:0x0541, B:218:0x0537, B:201:0x04e0, B:205:0x04fb, B:204:0x04f1, B:163:0x0459, B:159:0x0446, B:155:0x0433), top: B:280:0x0391 }] */
    /* JADX WARN: Code duplicated, block: B:232:0x058f A[Catch: all -> 0x040e, TryCatch #3 {all -> 0x040e, blocks: (B:140:0x0391, B:141:0x03ec, B:143:0x03f2, B:145:0x03fe, B:150:0x0414, B:152:0x0426, B:156:0x043d, B:160:0x044c, B:164:0x045f, B:166:0x0465, B:168:0x046b, B:170:0x0471, B:172:0x0477, B:174:0x047d, B:176:0x0485, B:178:0x048d, B:180:0x0495, B:189:0x04bb, B:191:0x04c5, B:193:0x04cb, B:195:0x04d1, B:197:0x04d7, B:206:0x050d, B:208:0x0513, B:210:0x0519, B:220:0x0546, B:221:0x054f, B:223:0x0555, B:228:0x0563, B:229:0x0576, B:231:0x0587, B:232:0x058f, B:233:0x0596, B:214:0x0522, B:219:0x0541, B:218:0x0537, B:201:0x04e0, B:205:0x04fb, B:204:0x04f1, B:163:0x0459, B:159:0x0446, B:155:0x0433), top: B:280:0x0391 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x01ff A[Catch: all -> 0x00c3, TryCatch #1 {all -> 0x00c3, blocks: (B:5:0x004b, B:6:0x00a2, B:8:0x00a8, B:10:0x00b4, B:14:0x00c9, B:16:0x00dd, B:20:0x00f4, B:24:0x0103, B:28:0x0116, B:30:0x011c, B:32:0x0122, B:34:0x0128, B:36:0x012e, B:38:0x0134, B:40:0x013a, B:42:0x0142, B:44:0x014a, B:52:0x0167, B:54:0x0171, B:56:0x0177, B:58:0x017d, B:60:0x0183, B:69:0x01b9, B:71:0x01bf, B:73:0x01c5, B:82:0x01f0, B:83:0x01f9, B:85:0x01ff, B:90:0x020d, B:91:0x0220, B:93:0x0231, B:94:0x0239, B:95:0x0240, B:77:0x01ce, B:81:0x01e9, B:80:0x01df, B:64:0x018c, B:68:0x01a7, B:67:0x019d, B:27:0x0110, B:23:0x00fd, B:19:0x00ea), top: B:277:0x004b }] */
    /* JADX WARN: Code duplicated, block: B:87:0x0207  */
    /* JADX WARN: Code duplicated, block: B:88:0x0208  */
    /* JADX WARN: Code duplicated, block: B:89:0x020b  */
    /* JADX WARN: Code duplicated, block: B:93:0x0231 A[Catch: all -> 0x00c3, TryCatch #1 {all -> 0x00c3, blocks: (B:5:0x004b, B:6:0x00a2, B:8:0x00a8, B:10:0x00b4, B:14:0x00c9, B:16:0x00dd, B:20:0x00f4, B:24:0x0103, B:28:0x0116, B:30:0x011c, B:32:0x0122, B:34:0x0128, B:36:0x012e, B:38:0x0134, B:40:0x013a, B:42:0x0142, B:44:0x014a, B:52:0x0167, B:54:0x0171, B:56:0x0177, B:58:0x017d, B:60:0x0183, B:69:0x01b9, B:71:0x01bf, B:73:0x01c5, B:82:0x01f0, B:83:0x01f9, B:85:0x01ff, B:90:0x020d, B:91:0x0220, B:93:0x0231, B:94:0x0239, B:95:0x0240, B:77:0x01ce, B:81:0x01e9, B:80:0x01df, B:64:0x018c, B:68:0x01a7, B:67:0x019d, B:27:0x0110, B:23:0x00fd, B:19:0x00ea), top: B:277:0x004b }] */
    /* JADX WARN: Code duplicated, block: B:94:0x0239 A[Catch: all -> 0x00c3, TryCatch #1 {all -> 0x00c3, blocks: (B:5:0x004b, B:6:0x00a2, B:8:0x00a8, B:10:0x00b4, B:14:0x00c9, B:16:0x00dd, B:20:0x00f4, B:24:0x0103, B:28:0x0116, B:30:0x011c, B:32:0x0122, B:34:0x0128, B:36:0x012e, B:38:0x0134, B:40:0x013a, B:42:0x0142, B:44:0x014a, B:52:0x0167, B:54:0x0171, B:56:0x0177, B:58:0x017d, B:60:0x0183, B:69:0x01b9, B:71:0x01bf, B:73:0x01c5, B:82:0x01f0, B:83:0x01f9, B:85:0x01ff, B:90:0x020d, B:91:0x0220, B:93:0x0231, B:94:0x0239, B:95:0x0240, B:77:0x01ce, B:81:0x01e9, B:80:0x01df, B:64:0x018c, B:68:0x01a7, B:67:0x019d, B:27:0x0110, B:23:0x00fd, B:19:0x00ea), top: B:277:0x004b }] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Exception {
        wpa wpaVar;
        d8h d8hVar;
        int i;
        int i2;
        int i3;
        int i4;
        jqa jqaVar;
        int i5;
        kqa kqaVar;
        nqa nqaVar;
        Object objC;
        mqa mqaVar;
        iqa iqaVar;
        j8h j8hVar;
        d8h d8hVar2;
        int i6;
        int i7;
        int i8;
        jqa jqaVar2;
        int i9;
        kqa kqaVar2;
        nqa nqaVar2;
        Object objC2;
        mqa mqaVar2;
        iqa iqaVar2;
        byte b = this.b;
        dc8 dc8Var = this.d;
        long j = this.c;
        switch (b) {
            case 0:
                ofu ofuVar = (ofu) obj;
                ofuVar.getClass();
                ufu ufuVarI1 = ofuVar.i1("SELECT * FROM table_route_directions WHERE canonical_map_id = ?");
                try {
                    ufuVarI1.p(1, j);
                    int iG = syi.G(ufuVarI1, "_rowId");
                    int iG2 = syi.G(ufuVarI1, "canonical_map_id");
                    int iG3 = syi.G(ufuVarI1, "direction");
                    int iG4 = syi.G(ufuVarI1, "index");
                    int iG5 = syi.G(ufuVarI1, "lastFetchedTimeSeconds");
                    int iG6 = syi.G(ufuVarI1, "navigationDescription");
                    int iG7 = syi.G(ufuVarI1, "distanceFromStart");
                    int iG8 = syi.G(ufuVarI1, "latitude");
                    int iG9 = syi.G(ufuVarI1, "longitude");
                    int iG10 = syi.G(ufuVarI1, "altitudeHAE");
                    int iG11 = syi.G(ufuVarI1, "navigationType");
                    int iG12 = syi.G(ufuVarI1, "poiCanonicalId");
                    ArrayList arrayList = new ArrayList();
                    while (ufuVarI1.g1()) {
                        long j2 = ufuVarI1.getLong(iG);
                        long j3 = ufuVarI1.getLong(iG2);
                        String strQ0 = ufuVarI1.Q0(iG3);
                        dc8Var.getClass();
                        int i10 = iG;
                        if (Intrinsics.f(strQ0, "Forward")) {
                            wpaVar = wpa.Forward;
                        } else {
                            if (!Intrinsics.f(strQ0, "Backward")) {
                                throw new IllegalArgumentException("Can't convert value to enum, unknown value: " + strQ0);
                            }
                            wpaVar = wpa.Backward;
                        }
                        wpa wpaVar2 = wpaVar;
                        int i11 = iG2;
                        int i12 = iG3;
                        arrayList.add(new ira(j2, j3, wpaVar2, (int) ufuVarI1.getLong(iG4), new upa(new xpa(ufuVarI1.getDouble(iG8), ufuVarI1.getDouble(iG9), ufuVarI1.isNull(iG10) ? null : Double.valueOf(ufuVarI1.getDouble(iG10))), ufuVarI1.isNull(iG6) ? null : ufuVarI1.Q0(iG6), ufuVarI1.getDouble(iG7), new vpa(ufuVarI1.isNull(iG11) ? null : dc8.a(ufuVarI1.Q0(iG11)), ufuVarI1.isNull(iG12) ? null : Long.valueOf(ufuVarI1.getLong(iG12)))), ufuVarI1.getLong(iG5)));
                        iG = i10;
                        iG2 = i11;
                        iG3 = i12;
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
                ufu ufuVarI2 = ofuVar2.i1("\n                SELECT * FROM table_observation\n                WHERE local_id = ?\n            ");
                try {
                    ufuVarI2.p(1, j);
                    int iG13 = syi.G(ufuVarI2, "local_id");
                    int iG14 = syi.G(ufuVarI2, "canonical_id");
                    int iG15 = syi.G(ufuVarI2, "default_name");
                    int iG16 = syi.G(ufuVarI2, "image_file_name");
                    int iG17 = syi.G(ufuVarI2, "image_file_name_compressed");
                    int iG18 = syi.G(ufuVarI2, "datetime_millis");
                    int iG19 = syi.G(ufuVarI2, "trail_id");
                    int iG20 = syi.G(ufuVarI2, "name");
                    int iG21 = syi.G(ufuVarI2, "rating");
                    int iG22 = syi.G(ufuVarI2, "difficulty");
                    int iG23 = syi.G(ufuVarI2, "distance_meters");
                    int iG24 = syi.G(ufuVarI2, "latitude");
                    int iG25 = syi.G(ufuVarI2, "longitude");
                    int iG26 = syi.G(ufuVarI2, "elevation");
                    int iG27 = syi.G(ufuVarI2, "created_at_millis");
                    int iG28 = syi.G(ufuVarI2, "status");
                    qjj qjjVar = new qjj((Object) null);
                    while (ufuVarI2.g1()) {
                        iG24 = iG24;
                        long j4 = ufuVarI2.getLong(iG13);
                        if (!qjjVar.b(j4)) {
                            qjjVar.g(j4, new ArrayList());
                            iG23 = iG23;
                        }
                    }
                    int i13 = iG23;
                    int i14 = iG24;
                    ufuVarI2.reset();
                    dc8Var.k(ofuVar2, qjjVar);
                    if (ufuVarI2.g1()) {
                        long j5 = ufuVarI2.getLong(iG13);
                        Long lValueOf = ufuVarI2.isNull(iG14) ? null : Long.valueOf(ufuVarI2.getLong(iG14));
                        String strQ1 = ufuVarI2.isNull(iG15) ? null : ufuVarI2.Q0(iG15);
                        String strQ2 = ufuVarI2.Q0(iG16);
                        String strQ3 = ufuVarI2.isNull(iG17) ? null : ufuVarI2.Q0(iG17);
                        if (ufuVarI2.isNull(iG18) && ufuVarI2.isNull(iG19) && ufuVarI2.isNull(iG20) && ufuVarI2.isNull(iG21) && ufuVarI2.isNull(iG22)) {
                            i4 = i13;
                            if (ufuVarI2.isNull(i4)) {
                                i3 = i14;
                                if (ufuVarI2.isNull(i3)) {
                                    i2 = iG25;
                                    if (ufuVarI2.isNull(i2)) {
                                        i = iG26;
                                        if (ufuVarI2.isNull(i)) {
                                            jqaVar = null;
                                        }
                                        if (ufuVarI2.isNull(iG27)) {
                                            i5 = iG28;
                                            if (!ufuVarI2.isNull(i5)) {
                                                kqaVar = null;
                                            }
                                            nqaVar = new nqa(j5, lValueOf, strQ1, strQ2, strQ3, jqaVar, kqaVar);
                                            objC = qjjVar.c(ufuVarI2.getLong(iG13));
                                            if (objC != null) {
                                                throw new IllegalStateException("Required value was null.");
                                            }
                                            d8hVar = new d8h(nqaVar, (List) objC);
                                        } else {
                                            i5 = iG28;
                                        }
                                        kqaVar = new kqa(ufuVarI2.getLong(iG27), dc8.d(ufuVarI2.Q0(i5)));
                                        nqaVar = new nqa(j5, lValueOf, strQ1, strQ2, strQ3, jqaVar, kqaVar);
                                        objC = qjjVar.c(ufuVarI2.getLong(iG13));
                                        if (objC != null) {
                                            throw new IllegalStateException("Required value was null.");
                                        }
                                        d8hVar = new d8h(nqaVar, (List) objC);
                                    } else {
                                        i = iG26;
                                    }
                                } else {
                                    i = iG26;
                                    i2 = iG25;
                                }
                            } else {
                                i = iG26;
                                i2 = iG25;
                                i3 = i14;
                            }
                        } else {
                            i = iG26;
                            i2 = iG25;
                            i3 = i14;
                            i4 = i13;
                        }
                        long j6 = ufuVarI2.getLong(iG18);
                        if (ufuVarI2.isNull(iG19) && ufuVarI2.isNull(iG20) && ufuVarI2.isNull(iG21) && ufuVarI2.isNull(iG22) && ufuVarI2.isNull(i4)) {
                            mqaVar = null;
                        } else {
                            mqaVar = new mqa(ufuVarI2.getLong(iG19), ufuVarI2.Q0(iG20), ufuVarI2.isNull(iG21) ? null : Double.valueOf(ufuVarI2.getDouble(iG21)), (int) ufuVarI2.getLong(iG22), ufuVarI2.getDouble(i4));
                        }
                        if (ufuVarI2.isNull(i3) && ufuVarI2.isNull(i2) && ufuVarI2.isNull(i)) {
                            iqaVar = null;
                        } else {
                            iqaVar = new iqa(ufuVarI2.getDouble(i3), ufuVarI2.getDouble(i2), ufuVarI2.isNull(i) ? null : Double.valueOf(ufuVarI2.getDouble(i)));
                        }
                        jqaVar = new jqa(mqaVar, iqaVar, j6);
                        if (ufuVarI2.isNull(iG27)) {
                            i5 = iG28;
                            if (!ufuVarI2.isNull(i5)) {
                                kqaVar = null;
                            }
                            nqaVar = new nqa(j5, lValueOf, strQ1, strQ2, strQ3, jqaVar, kqaVar);
                            objC = qjjVar.c(ufuVarI2.getLong(iG13));
                            if (objC != null) {
                                throw new IllegalStateException("Required value was null.");
                            }
                            d8hVar = new d8h(nqaVar, (List) objC);
                        } else {
                            i5 = iG28;
                        }
                        kqaVar = new kqa(ufuVarI2.getLong(iG27), dc8.d(ufuVarI2.Q0(i5)));
                        nqaVar = new nqa(j5, lValueOf, strQ1, strQ2, strQ3, jqaVar, kqaVar);
                        objC = qjjVar.c(ufuVarI2.getLong(iG13));
                        if (objC != null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        d8hVar = new d8h(nqaVar, (List) objC);
                    } else {
                        d8hVar = null;
                    }
                    ufuVarI2.close();
                    return d8hVar;
                } catch (Throwable th2) {
                    ufuVarI2.close();
                    throw th2;
                }
            case 2:
                ofu ofuVar3 = (ofu) obj;
                ofuVar3.getClass();
                ufu ufuVarI3 = ofuVar3.i1("SELECT * FROM table_trail_visitations WHERE canonicalTrailId = ?");
                try {
                    ufuVarI3.p(1, j);
                    int iG29 = syi.G(ufuVarI3, "canonicalTrailId");
                    int iG30 = syi.G(ufuVarI3, "dailyTotalActivities");
                    int iG31 = syi.G(ufuVarI3, "dailyRangeMin");
                    int iG32 = syi.G(ufuVarI3, "dailyRangeMax");
                    int iG33 = syi.G(ufuVarI3, "monthlyTotalActivities");
                    int iG34 = syi.G(ufuVarI3, "monthlyRangeMin");
                    int iG35 = syi.G(ufuVarI3, "monthlyRangeMax");
                    int iG36 = syi.G(ufuVarI3, "footer");
                    qjj qjjVar2 = new qjj((Object) null);
                    qjj qjjVar3 = new qjj((Object) null);
                    qjj qjjVar4 = new qjj((Object) null);
                    while (ufuVarI3.g1()) {
                        int i15 = iG35;
                        int i16 = iG36;
                        long j7 = ufuVarI3.getLong(iG29);
                        if (!qjjVar2.b(j7)) {
                            qjjVar2.g(j7, new ArrayList());
                        }
                        long j8 = ufuVarI3.getLong(iG29);
                        if (!qjjVar3.b(j8)) {
                            qjjVar3.g(j8, new ArrayList());
                        }
                        long j9 = ufuVarI3.getLong(iG29);
                        if (!qjjVar4.b(j9)) {
                            qjjVar4.g(j9, new ArrayList());
                        }
                        iG35 = i15;
                        iG36 = i16;
                    }
                    int i17 = iG35;
                    int i18 = iG36;
                    ufuVarI3.reset();
                    dc8Var.A(ofuVar3, qjjVar2);
                    dc8Var.B(ofuVar3, qjjVar3);
                    dc8Var.C(ofuVar3, qjjVar4);
                    if (ufuVarI3.g1()) {
                        cb8 cb8Var = new cb8(ufuVarI3.getLong(iG29), (int) ufuVarI3.getLong(iG30), ufuVarI3.getDouble(iG31), ufuVarI3.getDouble(iG32), (int) ufuVarI3.getLong(iG33), ufuVarI3.getDouble(iG34), ufuVarI3.getDouble(i17), ufuVarI3.Q0(i18));
                        Object objC3 = qjjVar2.c(ufuVarI3.getLong(iG29));
                        if (objC3 == null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        List list = (List) objC3;
                        Object objC4 = qjjVar3.c(ufuVarI3.getLong(iG29));
                        if (objC4 == null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        List list2 = (List) objC4;
                        Object objC5 = qjjVar4.c(ufuVarI3.getLong(iG29));
                        if (objC5 == null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        j8hVar = new j8h(cb8Var, list, list2, (List) objC5);
                    } else {
                        j8hVar = null;
                    }
                    ufuVarI3.close();
                    return j8hVar;
                } catch (Throwable th3) {
                    ufuVarI3.close();
                    throw th3;
                }
            case 3:
                return a(obj);
            default:
                ofu ofuVar4 = (ofu) obj;
                ofuVar4.getClass();
                ufu ufuVarI4 = ofuVar4.i1("\n                SELECT * FROM table_observation\n                WHERE canonical_id = ?\n            ");
                try {
                    ufuVarI4.p(1, j);
                    int iG37 = syi.G(ufuVarI4, "local_id");
                    int iG38 = syi.G(ufuVarI4, "canonical_id");
                    int iG39 = syi.G(ufuVarI4, "default_name");
                    int iG40 = syi.G(ufuVarI4, "image_file_name");
                    int iG41 = syi.G(ufuVarI4, "image_file_name_compressed");
                    int iG42 = syi.G(ufuVarI4, "datetime_millis");
                    int iG43 = syi.G(ufuVarI4, "trail_id");
                    int iG44 = syi.G(ufuVarI4, "name");
                    int iG45 = syi.G(ufuVarI4, "rating");
                    int iG46 = syi.G(ufuVarI4, "difficulty");
                    int iG47 = syi.G(ufuVarI4, "distance_meters");
                    int iG48 = syi.G(ufuVarI4, "latitude");
                    int iG49 = syi.G(ufuVarI4, "longitude");
                    int iG50 = syi.G(ufuVarI4, "elevation");
                    int iG51 = syi.G(ufuVarI4, "created_at_millis");
                    int iG52 = syi.G(ufuVarI4, "status");
                    qjj qjjVar5 = new qjj((Object) null);
                    while (ufuVarI4.g1()) {
                        iG49 = iG49;
                        long j10 = ufuVarI4.getLong(iG37);
                        if (!qjjVar5.b(j10)) {
                            qjjVar5.g(j10, new ArrayList());
                            iG48 = iG48;
                        }
                    }
                    int i19 = iG48;
                    int i20 = iG49;
                    ufuVarI4.reset();
                    dc8Var.k(ofuVar4, qjjVar5);
                    if (ufuVarI4.g1()) {
                        long j11 = ufuVarI4.getLong(iG37);
                        Long lValueOf2 = ufuVarI4.isNull(iG38) ? null : Long.valueOf(ufuVarI4.getLong(iG38));
                        String strQ4 = ufuVarI4.isNull(iG39) ? null : ufuVarI4.Q0(iG39);
                        String strQ5 = ufuVarI4.Q0(iG40);
                        String strQ6 = ufuVarI4.isNull(iG41) ? null : ufuVarI4.Q0(iG41);
                        if (ufuVarI4.isNull(iG42) && ufuVarI4.isNull(iG43) && ufuVarI4.isNull(iG44) && ufuVarI4.isNull(iG45) && ufuVarI4.isNull(iG46) && ufuVarI4.isNull(iG47)) {
                            i8 = i19;
                            if (ufuVarI4.isNull(i8)) {
                                i7 = i20;
                                if (ufuVarI4.isNull(i7)) {
                                    i6 = iG50;
                                    if (ufuVarI4.isNull(i6)) {
                                        jqaVar2 = null;
                                    }
                                    if (ufuVarI4.isNull(iG51)) {
                                        i9 = iG52;
                                        if (!ufuVarI4.isNull(i9)) {
                                            kqaVar2 = null;
                                        }
                                        nqaVar2 = new nqa(j11, lValueOf2, strQ4, strQ5, strQ6, jqaVar2, kqaVar2);
                                        objC2 = qjjVar5.c(ufuVarI4.getLong(iG37));
                                        if (objC2 != null) {
                                            throw new IllegalStateException("Required value was null.");
                                        }
                                        d8hVar2 = new d8h(nqaVar2, (List) objC2);
                                    } else {
                                        i9 = iG52;
                                    }
                                    kqaVar2 = new kqa(ufuVarI4.getLong(iG51), dc8.d(ufuVarI4.Q0(i9)));
                                    nqaVar2 = new nqa(j11, lValueOf2, strQ4, strQ5, strQ6, jqaVar2, kqaVar2);
                                    objC2 = qjjVar5.c(ufuVarI4.getLong(iG37));
                                    if (objC2 != null) {
                                        throw new IllegalStateException("Required value was null.");
                                    }
                                    d8hVar2 = new d8h(nqaVar2, (List) objC2);
                                } else {
                                    i6 = iG50;
                                }
                            } else {
                                i6 = iG50;
                                i7 = i20;
                            }
                        } else {
                            i6 = iG50;
                            i7 = i20;
                            i8 = i19;
                        }
                        long j12 = ufuVarI4.getLong(iG42);
                        if (ufuVarI4.isNull(iG43) && ufuVarI4.isNull(iG44) && ufuVarI4.isNull(iG45) && ufuVarI4.isNull(iG46) && ufuVarI4.isNull(iG47)) {
                            mqaVar2 = null;
                        } else {
                            mqaVar2 = new mqa(ufuVarI4.getLong(iG43), ufuVarI4.Q0(iG44), ufuVarI4.isNull(iG45) ? null : Double.valueOf(ufuVarI4.getDouble(iG45)), (int) ufuVarI4.getLong(iG46), ufuVarI4.getDouble(iG47));
                        }
                        if (ufuVarI4.isNull(i8) && ufuVarI4.isNull(i7) && ufuVarI4.isNull(i6)) {
                            iqaVar2 = null;
                        } else {
                            iqaVar2 = new iqa(ufuVarI4.getDouble(i8), ufuVarI4.getDouble(i7), ufuVarI4.isNull(i6) ? null : Double.valueOf(ufuVarI4.getDouble(i6)));
                        }
                        jqaVar2 = new jqa(mqaVar2, iqaVar2, j12);
                        if (ufuVarI4.isNull(iG51)) {
                            i9 = iG52;
                            if (!ufuVarI4.isNull(i9)) {
                                kqaVar2 = null;
                            }
                            nqaVar2 = new nqa(j11, lValueOf2, strQ4, strQ5, strQ6, jqaVar2, kqaVar2);
                            objC2 = qjjVar5.c(ufuVarI4.getLong(iG37));
                            if (objC2 != null) {
                                throw new IllegalStateException("Required value was null.");
                            }
                            d8hVar2 = new d8h(nqaVar2, (List) objC2);
                        } else {
                            i9 = iG52;
                        }
                        kqaVar2 = new kqa(ufuVarI4.getLong(iG51), dc8.d(ufuVarI4.Q0(i9)));
                        nqaVar2 = new nqa(j11, lValueOf2, strQ4, strQ5, strQ6, jqaVar2, kqaVar2);
                        objC2 = qjjVar5.c(ufuVarI4.getLong(iG37));
                        if (objC2 != null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        d8hVar2 = new d8h(nqaVar2, (List) objC2);
                    } else {
                        d8hVar2 = null;
                    }
                    ufuVarI4.close();
                    return d8hVar2;
                } catch (Throwable th4) {
                    ufuVarI4.close();
                    throw th4;
                }
        }
    }
}
