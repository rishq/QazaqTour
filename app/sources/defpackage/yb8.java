package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.ImageView;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.worker.exception.ApiException;
import com.qazaqtour.qazaqtour.worker.exception.InsufficientSpaceForDownloadException;
import com.qazaqtour.model.rpc.Error;
import com.qazaqtour.shared.premium.upsell.ui.embedded.EmbeddedUpsell;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class yb8 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ yb8(ftg ftgVar, Context context, cm9 cm9Var) {
        this.b = (byte) 23;
        this.c = context;
        this.d = cm9Var;
    }

    /* JADX WARN: Code duplicated, block: B:200:0x0625 A[Catch: all -> 0x0530, TryCatch #0 {all -> 0x0530, blocks: (B:135:0x049e, B:136:0x050e, B:138:0x0514, B:140:0x0520, B:145:0x0536, B:146:0x0545, B:148:0x054b, B:152:0x0562, B:156:0x0571, B:160:0x0584, B:162:0x058a, B:164:0x0590, B:166:0x0596, B:168:0x059c, B:170:0x05a4, B:172:0x05ac, B:174:0x05b4, B:176:0x05bc, B:188:0x05fc, B:190:0x0606, B:192:0x060c, B:194:0x0612, B:196:0x0618, B:205:0x065a, B:207:0x0660, B:209:0x0666, B:219:0x0694, B:220:0x069d, B:222:0x06a3, B:227:0x06b3, B:228:0x06c8, B:230:0x06d9, B:231:0x06fb, B:232:0x0702, B:214:0x0671, B:218:0x068c, B:217:0x0682, B:200:0x0625, B:204:0x0648, B:203:0x063a, B:159:0x057e, B:155:0x056b, B:151:0x0558), top: B:247:0x049e }] */
    /* JADX WARN: Code duplicated, block: B:202:0x0633  */
    /* JADX WARN: Code duplicated, block: B:203:0x063a A[Catch: all -> 0x0530, TryCatch #0 {all -> 0x0530, blocks: (B:135:0x049e, B:136:0x050e, B:138:0x0514, B:140:0x0520, B:145:0x0536, B:146:0x0545, B:148:0x054b, B:152:0x0562, B:156:0x0571, B:160:0x0584, B:162:0x058a, B:164:0x0590, B:166:0x0596, B:168:0x059c, B:170:0x05a4, B:172:0x05ac, B:174:0x05b4, B:176:0x05bc, B:188:0x05fc, B:190:0x0606, B:192:0x060c, B:194:0x0612, B:196:0x0618, B:205:0x065a, B:207:0x0660, B:209:0x0666, B:219:0x0694, B:220:0x069d, B:222:0x06a3, B:227:0x06b3, B:228:0x06c8, B:230:0x06d9, B:231:0x06fb, B:232:0x0702, B:214:0x0671, B:218:0x068c, B:217:0x0682, B:200:0x0625, B:204:0x0648, B:203:0x063a, B:159:0x057e, B:155:0x056b, B:151:0x0558), top: B:247:0x049e }] */
    /* JADX WARN: Code duplicated, block: B:214:0x0671 A[Catch: all -> 0x0530, TryCatch #0 {all -> 0x0530, blocks: (B:135:0x049e, B:136:0x050e, B:138:0x0514, B:140:0x0520, B:145:0x0536, B:146:0x0545, B:148:0x054b, B:152:0x0562, B:156:0x0571, B:160:0x0584, B:162:0x058a, B:164:0x0590, B:166:0x0596, B:168:0x059c, B:170:0x05a4, B:172:0x05ac, B:174:0x05b4, B:176:0x05bc, B:188:0x05fc, B:190:0x0606, B:192:0x060c, B:194:0x0612, B:196:0x0618, B:205:0x065a, B:207:0x0660, B:209:0x0666, B:219:0x0694, B:220:0x069d, B:222:0x06a3, B:227:0x06b3, B:228:0x06c8, B:230:0x06d9, B:231:0x06fb, B:232:0x0702, B:214:0x0671, B:218:0x068c, B:217:0x0682, B:200:0x0625, B:204:0x0648, B:203:0x063a, B:159:0x057e, B:155:0x056b, B:151:0x0558), top: B:247:0x049e }] */
    /* JADX WARN: Code duplicated, block: B:216:0x067f  */
    /* JADX WARN: Code duplicated, block: B:217:0x0682 A[Catch: all -> 0x0530, TryCatch #0 {all -> 0x0530, blocks: (B:135:0x049e, B:136:0x050e, B:138:0x0514, B:140:0x0520, B:145:0x0536, B:146:0x0545, B:148:0x054b, B:152:0x0562, B:156:0x0571, B:160:0x0584, B:162:0x058a, B:164:0x0590, B:166:0x0596, B:168:0x059c, B:170:0x05a4, B:172:0x05ac, B:174:0x05b4, B:176:0x05bc, B:188:0x05fc, B:190:0x0606, B:192:0x060c, B:194:0x0612, B:196:0x0618, B:205:0x065a, B:207:0x0660, B:209:0x0666, B:219:0x0694, B:220:0x069d, B:222:0x06a3, B:227:0x06b3, B:228:0x06c8, B:230:0x06d9, B:231:0x06fb, B:232:0x0702, B:214:0x0671, B:218:0x068c, B:217:0x0682, B:200:0x0625, B:204:0x0648, B:203:0x063a, B:159:0x057e, B:155:0x056b, B:151:0x0558), top: B:247:0x049e }] */
    /* JADX WARN: Code duplicated, block: B:222:0x06a3 A[Catch: all -> 0x0530, TryCatch #0 {all -> 0x0530, blocks: (B:135:0x049e, B:136:0x050e, B:138:0x0514, B:140:0x0520, B:145:0x0536, B:146:0x0545, B:148:0x054b, B:152:0x0562, B:156:0x0571, B:160:0x0584, B:162:0x058a, B:164:0x0590, B:166:0x0596, B:168:0x059c, B:170:0x05a4, B:172:0x05ac, B:174:0x05b4, B:176:0x05bc, B:188:0x05fc, B:190:0x0606, B:192:0x060c, B:194:0x0612, B:196:0x0618, B:205:0x065a, B:207:0x0660, B:209:0x0666, B:219:0x0694, B:220:0x069d, B:222:0x06a3, B:227:0x06b3, B:228:0x06c8, B:230:0x06d9, B:231:0x06fb, B:232:0x0702, B:214:0x0671, B:218:0x068c, B:217:0x0682, B:200:0x0625, B:204:0x0648, B:203:0x063a, B:159:0x057e, B:155:0x056b, B:151:0x0558), top: B:247:0x049e }] */
    /* JADX WARN: Code duplicated, block: B:224:0x06ab  */
    /* JADX WARN: Code duplicated, block: B:225:0x06ac  */
    /* JADX WARN: Code duplicated, block: B:226:0x06b1  */
    /* JADX WARN: Code duplicated, block: B:230:0x06d9 A[Catch: all -> 0x0530, LOOP:3: B:146:0x0545->B:230:0x06d9, LOOP_END, TryCatch #0 {all -> 0x0530, blocks: (B:135:0x049e, B:136:0x050e, B:138:0x0514, B:140:0x0520, B:145:0x0536, B:146:0x0545, B:148:0x054b, B:152:0x0562, B:156:0x0571, B:160:0x0584, B:162:0x058a, B:164:0x0590, B:166:0x0596, B:168:0x059c, B:170:0x05a4, B:172:0x05ac, B:174:0x05b4, B:176:0x05bc, B:188:0x05fc, B:190:0x0606, B:192:0x060c, B:194:0x0612, B:196:0x0618, B:205:0x065a, B:207:0x0660, B:209:0x0666, B:219:0x0694, B:220:0x069d, B:222:0x06a3, B:227:0x06b3, B:228:0x06c8, B:230:0x06d9, B:231:0x06fb, B:232:0x0702, B:214:0x0671, B:218:0x068c, B:217:0x0682, B:200:0x0625, B:204:0x0648, B:203:0x063a, B:159:0x057e, B:155:0x056b, B:151:0x0558), top: B:247:0x049e }] */
    /* JADX WARN: Code duplicated, block: B:257:0x06fb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x0145  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        jqa jqaVar;
        int i6;
        kqa kqaVar;
        nqa nqaVar;
        Object objC;
        Double dValueOf;
        mqa mqaVar;
        Double dValueOf2;
        iqa iqaVar;
        String string;
        byte b = this.b;
        byte b2 = 9;
        byte b3 = 3;
        byte b4 = 0;
        byte b5 = 1;
        Continuation continuation = null;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                ofu ofuVar = (ofu) obj;
                ofuVar.getClass();
                return ((dc8) obj3).o.I(ofuVar, (qa8[]) obj2);
            case 1:
                ofu ofuVar2 = (ofu) obj;
                ofuVar2.getClass();
                return ((dc8) obj3).l.I(ofuVar2, (oa8[]) obj2);
            case 2:
                ofu ofuVar3 = (ofu) obj;
                ofuVar3.getClass();
                ((dc8) obj3).L.E(ofuVar3, (ora) obj2);
                return Unit.a;
            case 3:
                ofu ofuVar4 = (ofu) obj;
                ofuVar4.getClass();
                ((dc8) obj3).R.R(ofuVar4, (oqa) obj2);
                return Unit.a;
            case 4:
                ofu ofuVar5 = (ofu) obj;
                ofuVar5.getClass();
                ((dc8) obj3).M.R(ofuVar5, (qpa) obj2);
                return Unit.a;
            case 5:
                hvt hvtVar = (hvt) obj2;
                dc8 dc8Var = (dc8) obj3;
                ofu ofuVar6 = (ofu) obj;
                ofuVar6.getClass();
                ufu ufuVarI1 = ofuVar6.i1(hvtVar.a);
                hvtVar.b.invoke(ufuVarI1);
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
                    int i7 = iG12;
                    qjj qjjVar = new qjj((Object) null);
                    while (ufuVarI1.g1()) {
                        iG11 = iG11;
                        long j = ufuVarI1.getLong(iG);
                        if (!qjjVar.b(j)) {
                            qjjVar.g(j, new ArrayList());
                            iG10 = iG10;
                        }
                    }
                    int i8 = iG10;
                    int i9 = iG11;
                    ufuVarI1.reset();
                    dc8Var.k(ofuVar6, qjjVar);
                    ArrayList arrayList = new ArrayList();
                    while (ufuVarI1.g1()) {
                        long j2 = ufuVarI1.getLong(iG);
                        Long lValueOf = ufuVarI1.isNull(iG2) ? null : Long.valueOf(ufuVarI1.getLong(iG2));
                        String strQ0 = ufuVarI1.isNull(iG3) ? null : ufuVarI1.Q0(iG3);
                        String strQ1 = ufuVarI1.Q0(iG4);
                        String strQ2 = ufuVarI1.isNull(iG5) ? null : ufuVarI1.Q0(iG5);
                        if (ufuVarI1.isNull(iG6) && ufuVarI1.isNull(iG7) && ufuVarI1.isNull(iG8) && ufuVarI1.isNull(iG9)) {
                            i3 = i8;
                            if (ufuVarI1.isNull(i3)) {
                                i = i9;
                                if (ufuVarI1.isNull(i)) {
                                    i2 = i7;
                                    if (ufuVarI1.isNull(i2)) {
                                        iG13 = iG13;
                                        if (ufuVarI1.isNull(iG13)) {
                                            iG2 = iG2;
                                            i4 = iG14;
                                            if (ufuVarI1.isNull(i4)) {
                                                i5 = i3;
                                                iG5 = iG5;
                                                iG6 = iG6;
                                                jqaVar = null;
                                            } else {
                                                long j3 = ufuVarI1.getLong(iG6);
                                                if (!ufuVarI1.isNull(iG7) && ufuVarI1.isNull(iG8) && ufuVarI1.isNull(iG9) && ufuVarI1.isNull(i3) && ufuVarI1.isNull(i)) {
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
                                                    mqaVar = new mqa(j4, strQ3, dValueOf, (int) ufuVarI1.getLong(i3), ufuVarI1.getDouble(i));
                                                }
                                                if (!ufuVarI1.isNull(i2) && ufuVarI1.isNull(iG13) && ufuVarI1.isNull(i4)) {
                                                    iqaVar = null;
                                                } else {
                                                    double d = ufuVarI1.getDouble(i2);
                                                    double d2 = ufuVarI1.getDouble(iG13);
                                                    if (ufuVarI1.isNull(i4)) {
                                                        dValueOf2 = null;
                                                    } else {
                                                        dValueOf2 = Double.valueOf(ufuVarI1.getDouble(i4));
                                                    }
                                                    iqaVar = new iqa(d, d2, dValueOf2);
                                                }
                                                i5 = i3;
                                                jqaVar = new jqa(mqaVar, iqaVar, j3);
                                            }
                                        }
                                    } else {
                                        iG13 = iG13;
                                    }
                                    iG2 = iG2;
                                }
                                iG15 = iG15;
                                if (ufuVarI1.isNull(iG15)) {
                                    i6 = iG16;
                                    if (!ufuVarI1.isNull(i6)) {
                                        kqaVar = null;
                                    }
                                    nqaVar = new nqa(j2, lValueOf, strQ0, strQ1, strQ2, jqaVar, kqaVar);
                                    objC = qjjVar.c(ufuVarI1.getLong(iG));
                                    if (objC != null) {
                                        throw new IllegalStateException("Required value was null.");
                                    }
                                    arrayList.add(new d8h(nqaVar, (List) objC));
                                    iG16 = i6;
                                    iG4 = iG4;
                                    iG5 = iG5;
                                    iG6 = iG6;
                                    i8 = i5;
                                    iG3 = iG3;
                                    iG14 = i4;
                                    i9 = i;
                                    i7 = i2;
                                    iG2 = iG2;
                                    iG13 = iG13;
                                } else {
                                    i6 = iG16;
                                }
                                kqaVar = new kqa(ufuVarI1.getLong(iG15), dc8.d(ufuVarI1.Q0(i6)));
                                nqaVar = new nqa(j2, lValueOf, strQ0, strQ1, strQ2, jqaVar, kqaVar);
                                objC = qjjVar.c(ufuVarI1.getLong(iG));
                                if (objC != null) {
                                    throw new IllegalStateException("Required value was null.");
                                }
                                arrayList.add(new d8h(nqaVar, (List) objC));
                                iG16 = i6;
                                iG4 = iG4;
                                iG5 = iG5;
                                iG6 = iG6;
                                i8 = i5;
                                iG3 = iG3;
                                iG14 = i4;
                                i9 = i;
                                i7 = i2;
                                iG2 = iG2;
                                iG13 = iG13;
                            } else {
                                i = i9;
                            }
                            i2 = i7;
                        } else {
                            iG13 = iG13;
                            iG2 = iG2;
                            i = i9;
                            i2 = i7;
                            i3 = i8;
                        }
                        i4 = iG14;
                        long j5 = ufuVarI1.getLong(iG6);
                        if (!ufuVarI1.isNull(iG7)) {
                            long j6 = ufuVarI1.getLong(iG7);
                            String strQ4 = ufuVarI1.Q0(iG8);
                            if (ufuVarI1.isNull(iG9)) {
                                dValueOf = null;
                            } else {
                                dValueOf = Double.valueOf(ufuVarI1.getDouble(iG9));
                            }
                            mqaVar = new mqa(j6, strQ4, dValueOf, (int) ufuVarI1.getLong(i3), ufuVarI1.getDouble(i));
                        } else {
                            long j7 = ufuVarI1.getLong(iG7);
                            String strQ5 = ufuVarI1.Q0(iG8);
                            if (ufuVarI1.isNull(iG9)) {
                                dValueOf = null;
                            } else {
                                dValueOf = Double.valueOf(ufuVarI1.getDouble(iG9));
                            }
                            mqaVar = new mqa(j7, strQ5, dValueOf, (int) ufuVarI1.getLong(i3), ufuVarI1.getDouble(i));
                        }
                        if (!ufuVarI1.isNull(i2)) {
                            double d3 = ufuVarI1.getDouble(i2);
                            double d4 = ufuVarI1.getDouble(iG13);
                            if (ufuVarI1.isNull(i4)) {
                                dValueOf2 = null;
                            } else {
                                dValueOf2 = Double.valueOf(ufuVarI1.getDouble(i4));
                            }
                            iqaVar = new iqa(d3, d4, dValueOf2);
                        } else {
                            double d5 = ufuVarI1.getDouble(i2);
                            double d6 = ufuVarI1.getDouble(iG13);
                            if (ufuVarI1.isNull(i4)) {
                                dValueOf2 = null;
                            } else {
                                dValueOf2 = Double.valueOf(ufuVarI1.getDouble(i4));
                            }
                            iqaVar = new iqa(d5, d6, dValueOf2);
                        }
                        i5 = i3;
                        jqaVar = new jqa(mqaVar, iqaVar, j5);
                        iG15 = iG15;
                        if (ufuVarI1.isNull(iG15)) {
                            i6 = iG16;
                            if (!ufuVarI1.isNull(i6)) {
                                kqaVar = null;
                            }
                            nqaVar = new nqa(j2, lValueOf, strQ0, strQ1, strQ2, jqaVar, kqaVar);
                            objC = qjjVar.c(ufuVarI1.getLong(iG));
                            if (objC != null) {
                                throw new IllegalStateException("Required value was null.");
                            }
                            arrayList.add(new d8h(nqaVar, (List) objC));
                            iG16 = i6;
                            iG4 = iG4;
                            iG5 = iG5;
                            iG6 = iG6;
                            i8 = i5;
                            iG3 = iG3;
                            iG14 = i4;
                            i9 = i;
                            i7 = i2;
                            iG2 = iG2;
                            iG13 = iG13;
                        } else {
                            i6 = iG16;
                        }
                        kqaVar = new kqa(ufuVarI1.getLong(iG15), dc8.d(ufuVarI1.Q0(i6)));
                        nqaVar = new nqa(j2, lValueOf, strQ0, strQ1, strQ2, jqaVar, kqaVar);
                        objC = qjjVar.c(ufuVarI1.getLong(iG));
                        if (objC != null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        arrayList.add(new d8h(nqaVar, (List) objC));
                        iG16 = i6;
                        iG4 = iG4;
                        iG5 = iG5;
                        iG6 = iG6;
                        i8 = i5;
                        iG3 = iG3;
                        iG14 = i4;
                        i9 = i;
                        i7 = i2;
                        iG2 = iG2;
                        iG13 = iG13;
                    }
                    return arrayList;
                } finally {
                    ufuVarI1.close();
                }
            case 6:
                ofu ofuVar7 = (ofu) obj;
                ofuVar7.getClass();
                ((lc8) obj3).d.E(ofuVar7, (hc8) obj2);
                return Unit.a;
            case 7:
                ofu ofuVar8 = (ofu) obj;
                ofuVar8.getClass();
                return ((lc8) obj3).b.I(ofuVar8, (fc8[]) obj2);
            case 8:
                ofu ofuVar9 = (ofu) obj;
                ofuVar9.getClass();
                return Long.valueOf(((lc8) obj3).e.T(ofuVar9, (fc8) obj2));
            case 9:
                qjj qjjVar2 = (qjj) obj;
                qjjVar2.getClass();
                ((lc8) obj3).a((ofu) obj2, qjjVar2);
                return Unit.a;
            case 10:
                ofu ofuVar10 = (ofu) obj;
                ofuVar10.getClass();
                return ((lc8) obj3).c.H(ofuVar10, (ArrayList) obj2);
            case 11:
                ofu ofuVar11 = (ofu) obj;
                ofuVar11.getClass();
                return ((id8) obj3).b.I(ofuVar11, (cqa[]) obj2);
            case 12:
                ofu ofuVar12 = (ofu) obj;
                ofuVar12.getClass();
                return ((id8) obj3).c.I(ofuVar12, (zpa[]) obj2);
            case 13:
                ofu ofuVar13 = (ofu) obj;
                ofuVar13.getClass();
                return ((id8) obj3).f.H(ofuVar13, (ArrayList) obj2);
            case 14:
                ofu ofuVar14 = (ofu) obj;
                ofuVar14.getClass();
                return ((id8) obj3).e.I(ofuVar14, (aqa[]) obj2);
            case 15:
                ofu ofuVar15 = (ofu) obj;
                ofuVar15.getClass();
                return ((id8) obj3).f.I(ofuVar15, (bqa[]) obj2);
            case 16:
                ofu ofuVar16 = (ofu) obj;
                ofuVar16.getClass();
                return ((id8) obj3).d.I(ofuVar16, (dqa[]) obj2);
            case 17:
                ke8 ke8Var = (ke8) obj3;
                m0i m0iVar = (m0i) obj;
                m0iVar.getClass();
                tfg tfgVar = ke8Var.a;
                m0iVar.f(tfgVar.b.size(), null, new sk(tfgVar, (byte) 8), new gh5(true, 2039820996, new fe8(tfgVar, ke8Var, (Function1) obj2, b4)));
                return Unit.a;
            case 18:
                rdt rdtVar = (rdt) obj;
                rdtVar.getClass();
                float fFloatValue = (1.0f - ((Number) ((hb1) obj3).e()).floatValue()) * Float.intBitsToFloat((int) (rdtVar.s >> 32));
                int i10 = bf8.a[((bt9) obj2).a().ordinal()];
                if (i10 == 1) {
                    fFloatValue = -fFloatValue;
                } else if (i10 != 2) {
                    k530.a();
                    return null;
                }
                rdtVar.B(fFloatValue);
                return Unit.a;
            case 19:
                tfg tfgVar2 = (tfg) obj3;
                lf8 lf8Var = (lf8) obj2;
                m0i m0iVar2 = (m0i) obj;
                m0iVar2.getClass();
                m0i.e(m0iVar2, "searchBar", null, new gh5(true, -1146371088, new uu1(lf8Var, (byte) 15)), 2);
                m0iVar2.f(tfgVar2.b.size(), new z5(new xb8((byte) 20), tfgVar2, (byte) 5), new sk(tfgVar2, (byte) 9), new gh5(true, 802480018, new g01(tfgVar2, lf8Var, b3)));
                return Unit.a;
            case 20:
                sx8 sx8Var = (sx8) obj2;
                View view = (View) obj;
                view.getClass();
                ((Function1) obj3).invoke(view);
                if (sx8Var.b.g) {
                    sx8Var.setSelected(!sx8Var.isSelected());
                    View viewFindViewById = sx8Var.findViewById(R.id.denali_pill_drawable_start);
                    viewFindViewById.getClass();
                    ImageView imageView = (ImageView) viewFindViewById;
                    if (sx8Var.isSelected()) {
                        imageView.setVisibility(0);
                        imageView.setImageDrawable(sx8Var.b.d);
                    } else {
                        imageView.setVisibility(8);
                    }
                }
                return Unit.a;
            case 21:
                View view2 = (View) obj;
                view2.getClass();
                boolean zIsSelected = ((View) obj3).isSelected();
                rx8 rx8Var = ((sx8) obj2).b;
                if (zIsSelected) {
                    rx8Var.i.invoke(view2);
                } else {
                    rx8Var.h.invoke(view2);
                }
                return Unit.a;
            case 22:
                Integer num = (Integer) obj2;
                l6i l6iVar = (l6i) obj;
                l6iVar.getClass();
                return (num != null && ((Number) sjk.c(new v30(l6iVar.a.c.b), (LinkedHashMap) obj3)).intValue() == num.intValue()) ? 0 : 1;
            case 23:
                Context context = (Context) obj3;
                cm9 cm9Var = (cm9) obj2;
                Throwable th = (Throwable) obj;
                if (th instanceof InsufficientSpaceForDownloadException) {
                    InsufficientSpaceForDownloadException insufficientSpaceForDownloadException = (InsufficientSpaceForDownloadException) th;
                    ntk ntkVarC = new es3(insufficientSpaceForDownloadException.b).c();
                    Resources resources = context.getResources();
                    resources.getClass();
                    String strL = ftg.l(ntkVarC, resources);
                    ntk ntkVarC2 = new es3(insufficientSpaceForDownloadException.c).c();
                    Resources resources2 = context.getResources();
                    resources2.getClass();
                    string = String.format("Unable to download this map layer.  The estimated space for this download would be %s but there is only %s available.", Arrays.copyOf(new Object[]{ftg.l(ntkVarC2, resources2), strL}, 2));
                } else {
                    string = context.getString(R.string.map_unable_to_download);
                    string.getClass();
                }
                cm9Var.i(string);
                return Unit.a;
            case 24:
                er9 er9Var = (er9) obj3;
                pr9 pr9Var = (pr9) obj2;
                long j8 = ((zp9) obj).a;
                long j9 = pr9Var.P ? z1o.j(j8, -1.0f) : z1o.j(j8, 1.0f);
                lbo lboVar = pr9Var.L;
                bv3 bv3Var = or9.a;
                er9Var.a(Float.intBitsToFloat((int) (lboVar == lbo.Vertical ? j9 & 4294967295L : j9 >> 32)));
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                lz9 lz9Var = (lz9) obj3;
                jdr jdrVar = (jdr) obj2;
                Pair pair = (Pair) obj;
                scr scrVar = (scr) pair.b;
                List list = (List) pair.c;
                list.getClass();
                List<ggz> list2 = list;
                ArrayList arrayList2 = new ArrayList(jz4.q(10, list2));
                for (ggz ggzVar : list2) {
                    String uid = ggzVar.getUid();
                    uid.getClass();
                    String name = ggzVar.getName();
                    name.getClass();
                    arrayList2.add(new h6y(uid, name, scrVar.f.contains(ggzVar.getUid())));
                }
                List listB0 = CollectionsKt.B0(arrayList2, new ms7(b2));
                mgl mglVar = lz9Var.i;
                Object objD = mglVar.d();
                if (objD != null) {
                    mglVar.k(mz9.a((mz9) objD, scrVar.a, scrVar.b, scrVar.c, scrVar.d, listB0, scrVar.e, jdrVar, null, null, null, null, false, 3968));
                }
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                lz9 lz9Var2 = (lz9) obj3;
                mgl mglVar2 = lz9Var2.i;
                iz9 iz9Var = lz9Var2.f;
                hpr hprVar = lz9Var2.j;
                zi6 zi6Var = (zi6) obj2;
                qyi qyiVar = (qyi) obj;
                if (qyiVar != null) {
                    if (qyiVar instanceof kyi) {
                        hprVar.g(new gz9(iz9Var.a));
                        Unit unit = Unit.a;
                    } else if (qyiVar instanceof myi) {
                        Object objD2 = mglVar2.d();
                        if (objD2 != null) {
                            mglVar2.k(mz9.a((mz9) objD2, null, null, null, null, null, null, null, null, null, null, null, false, 2047));
                        }
                        Throwable th2 = ((myi) qyiVar).a;
                        if (th2 instanceof kz9) {
                            Object objD3 = mglVar2.d();
                            if (objD3 != null) {
                                mglVar2.k(mz9.a((mz9) objD3, null, null, null, null, null, null, null, null, null, ((kz9) th2).b, null, false, 3583));
                            }
                        } else if (th2 instanceof ApiException) {
                            List<Error> errors = ((ApiException) th2).b.getErrors();
                            errors.getClass();
                            List<Error> list3 = errors;
                            if ((list3 instanceof Collection) && list3.isEmpty()) {
                                String string2 = zi6Var.a.getString(R.string.failure_unknown_error);
                                string2.getClass();
                                iz9Var.getClass();
                                hprVar.g(new gz9(string2));
                                Unit unit2 = Unit.a;
                            } else {
                                Iterator<T> it = list3.iterator();
                                while (it.hasNext()) {
                                    if (Intrinsics.f(((Error) it.next()).getTarget(), "phone")) {
                                        tfj.k(lz9Var2.h.a(), "EditProfileViewModel", "Phone number validation failed on server", null, null, null, 28);
                                        Object objD4 = mglVar2.d();
                                        if (objD4 != null) {
                                            String string3 = zi6Var.a.getString(R.string.input_rule_phone_invalid);
                                            string3.getClass();
                                            mglVar2.k(mz9.a((mz9) objD4, null, null, null, null, null, null, null, null, null, null, string3, false, 3071));
                                        }
                                    }
                                }
                                String string4 = zi6Var.a.getString(R.string.failure_unknown_error);
                                string4.getClass();
                                iz9Var.getClass();
                                hprVar.g(new gz9(string4));
                                Unit unit3 = Unit.a;
                            }
                        } else {
                            String string5 = zi6Var.a.getString(R.string.failure_unknown_error);
                            string5.getClass();
                            iz9Var.getClass();
                            hprVar.g(new gz9(string5));
                            Unit unit4 = Unit.a;
                        }
                    } else if (qyiVar instanceof nyi) {
                        Object objD5 = mglVar2.d();
                        if (objD5 != null) {
                            mglVar2.k(mz9.a((mz9) objD5, null, null, null, null, null, null, null, null, null, null, null, true, 2047));
                        }
                    }
                    return Unit.a;
                }
                k530.a();
                return null;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                to6 to6Var = (to6) obj3;
                hb1 hb1Var = (hb1) obj2;
                float fFloatValue2 = ((Float) obj).floatValue();
                if (fFloatValue2 > 0.0f) {
                    ln1.f0(to6Var, null, null, new nw9(hb1Var, fFloatValue2, continuation, b5), 3);
                }
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                ((Function2) obj3).invoke((xgc) obj2, obj);
                return Unit.a;
            default:
                ((hw6) obj).getClass();
                return ((t5a) obj3).d.a((EmbeddedUpsell.FeatureManaged) obj2);
        }
    }

    public /* synthetic */ yb8(hvt hvtVar, dc8 dc8Var) {
        this.b = (byte) 5;
        this.d = hvtVar;
        this.c = dc8Var;
    }

    public /* synthetic */ yb8(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }
}
