package defpackage;

import com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger;
import io.netty.handler.codec.http.HttpHeaders;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class h6i extends lwx implements Function1 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h6i(Object obj, Object obj2, Continuation continuation, byte b) {
        super(1, continuation);
        this.h = b;
        this.i = obj;
        this.j = obj2;
    }

    @Override // defpackage.x23
    public final Continuation create(Continuation continuation) {
        byte b = this.h;
        Object obj = this.j;
        Object obj2 = this.i;
        switch (b) {
            case 0:
                return new h6i((i6i) obj2, (nfz) obj, continuation, (byte) 0);
            case 1:
                return new h6i((imi) obj2, (yj) obj, continuation, (byte) 1);
            case 2:
                return new h6i((g4k) obj2, (String) obj, continuation, (byte) 2);
            case 3:
                return new h6i((g4k) obj2, (r1r) obj, continuation, (byte) 3);
            case 4:
                return new h6i((g4k) obj2, (UpsellTrigger) obj, continuation, (byte) 4);
            case 5:
                return new h6i((g4k) obj2, (qlo) obj, continuation, (byte) 5);
            default:
                return new h6i((b020) obj2, (tfg) obj, continuation, (byte) 6);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Continuation continuation = (Continuation) obj;
        switch (this.h) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
        }
        return ((h6i) create(continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:104:0x0304 A[Catch: all -> 0x02cb, TryCatch #5 {all -> 0x02cb, blocks: (B:94:0x027d, B:96:0x02ba, B:102:0x02d0, B:104:0x0304, B:106:0x030f, B:108:0x0319, B:110:0x0324, B:112:0x032e, B:114:0x0339, B:116:0x0347, B:118:0x034d, B:120:0x036b, B:122:0x036f, B:124:0x0373, B:126:0x037c, B:128:0x03ab, B:130:0x03af, B:132:0x03b3, B:134:0x03bc, B:136:0x03fa, B:138:0x0403, B:140:0x0420, B:142:0x0424, B:144:0x042d, B:146:0x0437, B:148:0x043d, B:150:0x0443, B:152:0x0447, B:157:0x0450, B:159:0x0456, B:161:0x045f, B:164:0x046f, B:166:0x047b, B:169:0x049e, B:171:0x04a2, B:173:0x04ae, B:175:0x04ee, B:178:0x0519, B:179:0x0526, B:180:0x0527, B:181:0x0536, B:182:0x0537, B:183:0x0546, B:184:0x0547, B:185:0x0554, B:188:0x055a, B:189:0x0569, B:190:0x056a, B:191:0x0579, B:192:0x057a, B:193:0x0589, B:196:0x0591, B:197:0x05a2), top: B:212:0x00c3 }] */
    /* JADX WARN: Code duplicated, block: B:105:0x030e  */
    /* JADX WARN: Code duplicated, block: B:108:0x0319 A[Catch: all -> 0x02cb, TryCatch #5 {all -> 0x02cb, blocks: (B:94:0x027d, B:96:0x02ba, B:102:0x02d0, B:104:0x0304, B:106:0x030f, B:108:0x0319, B:110:0x0324, B:112:0x032e, B:114:0x0339, B:116:0x0347, B:118:0x034d, B:120:0x036b, B:122:0x036f, B:124:0x0373, B:126:0x037c, B:128:0x03ab, B:130:0x03af, B:132:0x03b3, B:134:0x03bc, B:136:0x03fa, B:138:0x0403, B:140:0x0420, B:142:0x0424, B:144:0x042d, B:146:0x0437, B:148:0x043d, B:150:0x0443, B:152:0x0447, B:157:0x0450, B:159:0x0456, B:161:0x045f, B:164:0x046f, B:166:0x047b, B:169:0x049e, B:171:0x04a2, B:173:0x04ae, B:175:0x04ee, B:178:0x0519, B:179:0x0526, B:180:0x0527, B:181:0x0536, B:182:0x0537, B:183:0x0546, B:184:0x0547, B:185:0x0554, B:188:0x055a, B:189:0x0569, B:190:0x056a, B:191:0x0579, B:192:0x057a, B:193:0x0589, B:196:0x0591, B:197:0x05a2), top: B:212:0x00c3 }] */
    /* JADX WARN: Code duplicated, block: B:109:0x0323  */
    /* JADX WARN: Code duplicated, block: B:112:0x032e A[Catch: all -> 0x02cb, TryCatch #5 {all -> 0x02cb, blocks: (B:94:0x027d, B:96:0x02ba, B:102:0x02d0, B:104:0x0304, B:106:0x030f, B:108:0x0319, B:110:0x0324, B:112:0x032e, B:114:0x0339, B:116:0x0347, B:118:0x034d, B:120:0x036b, B:122:0x036f, B:124:0x0373, B:126:0x037c, B:128:0x03ab, B:130:0x03af, B:132:0x03b3, B:134:0x03bc, B:136:0x03fa, B:138:0x0403, B:140:0x0420, B:142:0x0424, B:144:0x042d, B:146:0x0437, B:148:0x043d, B:150:0x0443, B:152:0x0447, B:157:0x0450, B:159:0x0456, B:161:0x045f, B:164:0x046f, B:166:0x047b, B:169:0x049e, B:171:0x04a2, B:173:0x04ae, B:175:0x04ee, B:178:0x0519, B:179:0x0526, B:180:0x0527, B:181:0x0536, B:182:0x0537, B:183:0x0546, B:184:0x0547, B:185:0x0554, B:188:0x055a, B:189:0x0569, B:190:0x056a, B:191:0x0579, B:192:0x057a, B:193:0x0589, B:196:0x0591, B:197:0x05a2), top: B:212:0x00c3 }] */
    /* JADX WARN: Code duplicated, block: B:113:0x0338  */
    /* JADX WARN: Code duplicated, block: B:116:0x0347 A[Catch: all -> 0x02cb, TryCatch #5 {all -> 0x02cb, blocks: (B:94:0x027d, B:96:0x02ba, B:102:0x02d0, B:104:0x0304, B:106:0x030f, B:108:0x0319, B:110:0x0324, B:112:0x032e, B:114:0x0339, B:116:0x0347, B:118:0x034d, B:120:0x036b, B:122:0x036f, B:124:0x0373, B:126:0x037c, B:128:0x03ab, B:130:0x03af, B:132:0x03b3, B:134:0x03bc, B:136:0x03fa, B:138:0x0403, B:140:0x0420, B:142:0x0424, B:144:0x042d, B:146:0x0437, B:148:0x043d, B:150:0x0443, B:152:0x0447, B:157:0x0450, B:159:0x0456, B:161:0x045f, B:164:0x046f, B:166:0x047b, B:169:0x049e, B:171:0x04a2, B:173:0x04ae, B:175:0x04ee, B:178:0x0519, B:179:0x0526, B:180:0x0527, B:181:0x0536, B:182:0x0537, B:183:0x0546, B:184:0x0547, B:185:0x0554, B:188:0x055a, B:189:0x0569, B:190:0x056a, B:191:0x0579, B:192:0x057a, B:193:0x0589, B:196:0x0591, B:197:0x05a2), top: B:212:0x00c3 }] */
    /* JADX WARN: Code duplicated, block: B:117:0x034c  */
    /* JADX WARN: Code duplicated, block: B:120:0x036b A[Catch: all -> 0x02cb, TryCatch #5 {all -> 0x02cb, blocks: (B:94:0x027d, B:96:0x02ba, B:102:0x02d0, B:104:0x0304, B:106:0x030f, B:108:0x0319, B:110:0x0324, B:112:0x032e, B:114:0x0339, B:116:0x0347, B:118:0x034d, B:120:0x036b, B:122:0x036f, B:124:0x0373, B:126:0x037c, B:128:0x03ab, B:130:0x03af, B:132:0x03b3, B:134:0x03bc, B:136:0x03fa, B:138:0x0403, B:140:0x0420, B:142:0x0424, B:144:0x042d, B:146:0x0437, B:148:0x043d, B:150:0x0443, B:152:0x0447, B:157:0x0450, B:159:0x0456, B:161:0x045f, B:164:0x046f, B:166:0x047b, B:169:0x049e, B:171:0x04a2, B:173:0x04ae, B:175:0x04ee, B:178:0x0519, B:179:0x0526, B:180:0x0527, B:181:0x0536, B:182:0x0537, B:183:0x0546, B:184:0x0547, B:185:0x0554, B:188:0x055a, B:189:0x0569, B:190:0x056a, B:191:0x0579, B:192:0x057a, B:193:0x0589, B:196:0x0591, B:197:0x05a2), top: B:212:0x00c3 }] */
    /* JADX WARN: Code duplicated, block: B:125:0x037b  */
    /* JADX WARN: Code duplicated, block: B:128:0x03ab A[Catch: all -> 0x02cb, TryCatch #5 {all -> 0x02cb, blocks: (B:94:0x027d, B:96:0x02ba, B:102:0x02d0, B:104:0x0304, B:106:0x030f, B:108:0x0319, B:110:0x0324, B:112:0x032e, B:114:0x0339, B:116:0x0347, B:118:0x034d, B:120:0x036b, B:122:0x036f, B:124:0x0373, B:126:0x037c, B:128:0x03ab, B:130:0x03af, B:132:0x03b3, B:134:0x03bc, B:136:0x03fa, B:138:0x0403, B:140:0x0420, B:142:0x0424, B:144:0x042d, B:146:0x0437, B:148:0x043d, B:150:0x0443, B:152:0x0447, B:157:0x0450, B:159:0x0456, B:161:0x045f, B:164:0x046f, B:166:0x047b, B:169:0x049e, B:171:0x04a2, B:173:0x04ae, B:175:0x04ee, B:178:0x0519, B:179:0x0526, B:180:0x0527, B:181:0x0536, B:182:0x0537, B:183:0x0546, B:184:0x0547, B:185:0x0554, B:188:0x055a, B:189:0x0569, B:190:0x056a, B:191:0x0579, B:192:0x057a, B:193:0x0589, B:196:0x0591, B:197:0x05a2), top: B:212:0x00c3 }] */
    /* JADX WARN: Code duplicated, block: B:133:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:136:0x03fa A[Catch: all -> 0x02cb, TryCatch #5 {all -> 0x02cb, blocks: (B:94:0x027d, B:96:0x02ba, B:102:0x02d0, B:104:0x0304, B:106:0x030f, B:108:0x0319, B:110:0x0324, B:112:0x032e, B:114:0x0339, B:116:0x0347, B:118:0x034d, B:120:0x036b, B:122:0x036f, B:124:0x0373, B:126:0x037c, B:128:0x03ab, B:130:0x03af, B:132:0x03b3, B:134:0x03bc, B:136:0x03fa, B:138:0x0403, B:140:0x0420, B:142:0x0424, B:144:0x042d, B:146:0x0437, B:148:0x043d, B:150:0x0443, B:152:0x0447, B:157:0x0450, B:159:0x0456, B:161:0x045f, B:164:0x046f, B:166:0x047b, B:169:0x049e, B:171:0x04a2, B:173:0x04ae, B:175:0x04ee, B:178:0x0519, B:179:0x0526, B:180:0x0527, B:181:0x0536, B:182:0x0537, B:183:0x0546, B:184:0x0547, B:185:0x0554, B:188:0x055a, B:189:0x0569, B:190:0x056a, B:191:0x0579, B:192:0x057a, B:193:0x0589, B:196:0x0591, B:197:0x05a2), top: B:212:0x00c3 }] */
    /* JADX WARN: Code duplicated, block: B:137:0x0401  */
    /* JADX WARN: Code duplicated, block: B:143:0x042c  */
    /* JADX WARN: Code duplicated, block: B:188:0x055a A[Catch: all -> 0x02cb, TryCatch #5 {all -> 0x02cb, blocks: (B:94:0x027d, B:96:0x02ba, B:102:0x02d0, B:104:0x0304, B:106:0x030f, B:108:0x0319, B:110:0x0324, B:112:0x032e, B:114:0x0339, B:116:0x0347, B:118:0x034d, B:120:0x036b, B:122:0x036f, B:124:0x0373, B:126:0x037c, B:128:0x03ab, B:130:0x03af, B:132:0x03b3, B:134:0x03bc, B:136:0x03fa, B:138:0x0403, B:140:0x0420, B:142:0x0424, B:144:0x042d, B:146:0x0437, B:148:0x043d, B:150:0x0443, B:152:0x0447, B:157:0x0450, B:159:0x0456, B:161:0x045f, B:164:0x046f, B:166:0x047b, B:169:0x049e, B:171:0x04a2, B:173:0x04ae, B:175:0x04ee, B:178:0x0519, B:179:0x0526, B:180:0x0527, B:181:0x0536, B:182:0x0537, B:183:0x0546, B:184:0x0547, B:185:0x0554, B:188:0x055a, B:189:0x0569, B:190:0x056a, B:191:0x0579, B:192:0x057a, B:193:0x0589, B:196:0x0591, B:197:0x05a2), top: B:212:0x00c3 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:83:0x0245  */
    /* JADX WARN: Code duplicated, block: B:86:0x0250  */
    /* JADX WARN: Code duplicated, block: B:91:0x025e  */
    /* JADX WARN: Code duplicated, block: B:96:0x02ba A[Catch: all -> 0x02cb, TryCatch #5 {all -> 0x02cb, blocks: (B:94:0x027d, B:96:0x02ba, B:102:0x02d0, B:104:0x0304, B:106:0x030f, B:108:0x0319, B:110:0x0324, B:112:0x032e, B:114:0x0339, B:116:0x0347, B:118:0x034d, B:120:0x036b, B:122:0x036f, B:124:0x0373, B:126:0x037c, B:128:0x03ab, B:130:0x03af, B:132:0x03b3, B:134:0x03bc, B:136:0x03fa, B:138:0x0403, B:140:0x0420, B:142:0x0424, B:144:0x042d, B:146:0x0437, B:148:0x043d, B:150:0x0443, B:152:0x0447, B:157:0x0450, B:159:0x0456, B:161:0x045f, B:164:0x046f, B:166:0x047b, B:169:0x049e, B:171:0x04a2, B:173:0x04ae, B:175:0x04ee, B:178:0x0519, B:179:0x0526, B:180:0x0527, B:181:0x0536, B:182:0x0537, B:183:0x0546, B:184:0x0547, B:185:0x0554, B:188:0x055a, B:189:0x0569, B:190:0x056a, B:191:0x0579, B:192:0x057a, B:193:0x0589, B:196:0x0591, B:197:0x05a2), top: B:212:0x00c3 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r33v2 */
    /* JADX WARN: Type inference failed for: r33v3 */
    /* JADX WARN: Type inference failed for: r33v6 */
    /* JADX WARN: Type inference failed for: r33v7 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [i6i] */
    /* JADX WARN: Type inference failed for: r3v36 */
    /* JADX WARN: Type inference failed for: r3v37 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) throws Throwable {
        ?? r3;
        Throwable th;
        ?? r4;
        ?? r33;
        Long l;
        Object fctVar;
        Long l2;
        oyr ratingsBreakdown;
        Long l3;
        i8h i8hVar;
        Long l4;
        ufz defaultActivityStats;
        Double d;
        ufz defaultActivityStats2;
        Integer num;
        c900 geoStats;
        Double d2;
        w6u routeType;
        String uid;
        ykz trailCounts;
        Long l5;
        Long l6;
        Boolean lowCellService;
        boolean zBooleanValue;
        Long l7;
        i2l metadata;
        String createdAt;
        ab8 ab8Var;
        wa8 wa8Var;
        wa8 wa8Var2;
        va8 va8Var;
        ta8 ta8Var;
        ya8 ya8Var;
        oa8 oa8Var;
        la8 la8Var;
        byte b = this.h;
        Object obj2 = this.i;
        Object obj3 = this.j;
        switch (b) {
            case 0:
                i6i i6iVar = (i6i) obj2;
                nfz nfzVar = (nfz) obj3;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                try {
                    dc8 dc8VarZ = i6iVar.k.z();
                    long remoteId = nfzVar.getRemoteId();
                    try {
                        i8h i8hVar2 = (i8h) CollectionsKt.firstOrNull(dc8VarZ.L(nfzVar.getRemoteId()));
                        i2l metadata2 = nfzVar.getMetadata();
                        try {
                            if (metadata2 == null) {
                                throw new IllegalStateException(c5q.E("Expiration").toString());
                            }
                            long jC = hyg.c(metadata2.getCreatedAt());
                            i6i i6iVar2 = i6iVar;
                            try {
                                long jC2 = hyg.c(metadata2.getUpdatedAt());
                                if (i8hVar2 != null) {
                                    try {
                                        na8 na8Var = i8hVar2.b;
                                        if (na8Var != null) {
                                            l = new Long(na8Var.a);
                                        } else {
                                            l = null;
                                        }
                                    } catch (Throwable th2) {
                                        r4 = i6iVar2;
                                        th = th2;
                                        nfzVar = nfzVar;
                                    }
                                } else {
                                    l = null;
                                }
                                long jO = dc8VarZ.O(new na8(c5q.G(l), new Long(jC), new Long(jC2), null));
                                k8j location = nfzVar.getLocation();
                                if (location == null) {
                                    throw new IllegalStateException(c5q.E("Coordinates").toString());
                                }
                                long jLongValue = ((Number) dc8VarZ.N(new ma8(c5q.G(i8hVar2 != null ? new Long(i8hVar2.i.a) : null), location.getLat(), location.getLng())).get(0)).longValue();
                                k8j location2 = nfzVar.getLocation();
                                if (location2 == null) {
                                    throw new IllegalStateException(c5q.E(HttpHeaders.Names.LOCATION).toString());
                                }
                                ((Number) dc8VarZ.M(new la8(c5q.G((i8hVar2 == null || (la8Var = i8hVar2.j) == null) ? null : new Long(la8Var.a)), jLongValue, null, location2.getCity(), location2.getCountry(), location2.getCountryName(), null, location2.getRegion(), location2.getPostalCode(), "", "")).get(0)).longValue();
                                try {
                                    ect ectVar = gct.c;
                                    pd00 defaultPhoto = nfzVar.getDefaultPhoto();
                                    try {
                                        if (defaultPhoto == null) {
                                            throw new IllegalStateException(c5q.E("ProfilePhoto").toString());
                                        }
                                        long jG = c5q.G((i8hVar2 == null || (oa8Var = i8hVar2.d) == null) ? null : new Long(oa8Var.a));
                                        Long l8 = new Long(defaultPhoto.getRemoteId());
                                        String title = defaultPhoto.getTitle();
                                        if (title == null) {
                                            throw new IllegalStateException(c5q.D("ProfilePhoto", "Title").toString());
                                        }
                                        String description = defaultPhoto.getDescription();
                                        if (description == null) {
                                            throw new IllegalStateException(c5q.D("ProfilePhoto", "Description").toString());
                                        }
                                        try {
                                            fctVar = new Long(((Number) ((List) khg.x0(dc8VarZ.a, false, true, new yb8((Object) dc8VarZ, (Object) new oa8[]{new oa8(jG, l8, title, description, "LEGACYPHOTOHASH")}, (byte) 1))).get(0)).longValue());
                                        } catch (Throwable th3) {
                                            th = th3;
                                            ect ectVar2 = gct.c;
                                            fctVar = new fct(th);
                                        }
                                        if (fctVar instanceof fct) {
                                            fctVar = null;
                                        }
                                        l2 = (Long) fctVar;
                                        ratingsBreakdown = nfzVar.getRatingsBreakdown();
                                        if (ratingsBreakdown != null) {
                                            throw new IllegalStateException(c5q.E("RatingsBreakdown").toString());
                                        }
                                        if (i8hVar2 == null && (ya8Var = i8hVar2.f) != null) {
                                            l3 = new Long(ya8Var.a);
                                            break;
                                        } else {
                                            l3 = null;
                                        }
                                        ((Number) ((List) khg.x0(dc8VarZ.a, false, true, new ob8(dc8VarZ, new ya8[]{new ya8(nfzVar.getPopularity(), c5q.G(l3), remoteId, ratingsBreakdown.getOneStar(), ratingsBreakdown.getTwoStar(), ratingsBreakdown.getThreeStar(), ratingsBreakdown.getFourStar(), ratingsBreakdown.getFiveStar())}, (byte) 24))).get(0)).longValue();
                                        if (i8hVar2 != null) {
                                            i8hVar = i8hVar2;
                                            l4 = new Long(i8hVar.a.a);
                                        } else {
                                            i8hVar = i8hVar2;
                                            l4 = null;
                                        }
                                        long jG2 = c5q.G(l4);
                                        Long l9 = new Long(jO);
                                        Long l10 = new Long(nfzVar.getDefaultMapRemoteId());
                                        String name = nfzVar.getName();
                                        String name2 = nfzVar.getName();
                                        String overview = nfzVar.getOverview();
                                        String description2 = nfzVar.getTrailDetail().getDescription();
                                        String descriptionHtml = nfzVar.getTrailDetail().getDescriptionHtml();
                                        defaultActivityStats = nfzVar.getDefaultActivityStats();
                                        if (defaultActivityStats != null) {
                                            d = new Double(defaultActivityStats.getRating());
                                        } else {
                                            d = null;
                                        }
                                        String strValueOf = String.valueOf(d);
                                        defaultActivityStats2 = nfzVar.getDefaultActivityStats();
                                        if (defaultActivityStats2 != null) {
                                            num = new Integer(defaultActivityStats2.getDifficulty());
                                        } else {
                                            num = null;
                                        }
                                        String strValueOf2 = String.valueOf(num);
                                        geoStats = nfzVar.getGeoStats();
                                        if (geoStats != null) {
                                            d2 = new Double(geoStats.getLength());
                                        } else {
                                            d2 = null;
                                        }
                                        String strValueOf3 = String.valueOf(d2);
                                        String slug = nfzVar.getSlug();
                                        routeType = nfzVar.getRouteType();
                                        if (routeType != null) {
                                            uid = routeType.getUid();
                                        } else {
                                            uid = null;
                                        }
                                        qa8 qa8Var = new qa8(jG2, remoteId, l9, jLongValue, l2, l10, null, null, name, name2, overview, description2, descriptionHtml, strValueOf, strValueOf2, strValueOf3, slug, uid);
                                        trailCounts = nfzVar.getTrailCounts();
                                        if (trailCounts != null) {
                                            if (i8hVar != null || (ta8Var = i8hVar.k) == null) {
                                                l5 = null;
                                            } else {
                                                l5 = new Long(ta8Var.a);
                                            }
                                            if (((List) khg.x0(dc8VarZ.a, false, true, new ob8(dc8VarZ, new ta8[]{new ta8(c5q.G(l5), trailCounts.getCompletedCount(), trailCounts.getPhotoCount(), trailCounts.getReviewCount(), remoteId, trailCounts.getTrackCount())}, (byte) 28))) != null) {
                                                if (i8hVar != null || (va8Var = i8hVar.l) == null) {
                                                    l6 = null;
                                                } else {
                                                    l6 = new Long(va8Var.a);
                                                }
                                                long jG3 = c5q.G(l6);
                                                String description3 = nfzVar.getTrailDetail().getDescription();
                                                String gettingThere = nfzVar.getTrailDetail().getGettingThere();
                                                String parkingFacilities = nfzVar.getTrailDetail().getParkingFacilities();
                                                String contactInfo = nfzVar.getTrailDetail().getContactInfo();
                                                String tips = nfzVar.getTrailDetail().getTips();
                                                String accessibility = nfzVar.getTrailDetail().getAccessibility();
                                                lowCellService = nfzVar.getTrailDetail().getLowCellService();
                                                if (lowCellService != null) {
                                                    zBooleanValue = lowCellService.booleanValue();
                                                } else {
                                                    zBooleanValue = false;
                                                }
                                                if (i8hVar != null || (wa8Var2 = i8hVar.m) == null) {
                                                    l7 = null;
                                                } else {
                                                    l7 = new Long(wa8Var2.a);
                                                }
                                                long jG4 = c5q.G(l7);
                                                metadata = nfzVar.getMetadata();
                                                if (metadata != null || (createdAt = metadata.getCreatedAt()) == null) {
                                                    throw new IllegalStateException(c5q.D("MetaData", "CreatedAt").toString());
                                                }
                                                int detailLevel = nfzVar.getDetailLevel();
                                                int i = (i8hVar == null || (wa8Var = i8hVar.m) == null) ? 0 : wa8Var.c;
                                                int i2 = detailLevel < i ? i : detailLevel;
                                                Boolean hideSummary = nfzVar.getHideSummary();
                                                boolean zBooleanValue2 = hideSummary != null ? hideSummary.booleanValue() : false;
                                                String strA = hyg.a();
                                                String status = nfzVar.getMetadata().getStatus();
                                                if (status == null) {
                                                    status = "";
                                                }
                                                String str = status;
                                                String updatedAt = nfzVar.getMetadata().getUpdatedAt();
                                                if (updatedAt == null) {
                                                    throw new IllegalStateException(c5q.D("MetaData", "UpdatedAt").toString());
                                                }
                                                c900 geoStats2 = nfzVar.getGeoStats();
                                                if (geoStats2 != null) {
                                                    if (((List) khg.x0(dc8VarZ.a, false, true, new ob8(dc8VarZ, new ab8[]{new ab8(c5q.G((i8hVar == null || (ab8Var = i8hVar.o) == null) ? null : new Long(ab8Var.a)), remoteId, geoStats2.getLength(), geoStats2.getElevationStart(), geoStats2.getElevationMax(), geoStats2.getElevationGain(), new Double(geoStats2.getDurationMinutes()), null, null)}, (byte) 25))) != null) {
                                                        i6i.Q((nfz) obj3, i8hVar, dc8VarZ, jLongValue, remoteId);
                                                        return new Long(((Number) ((List) khg.x0(dc8VarZ.a, false, true, new yb8((Object) dc8VarZ, (Object) new qa8[]{qa8Var}, (byte) 0))).get(0)).longValue());
                                                    }
                                                }
                                                throw new IllegalStateException(c5q.E("GeoStats").toString());
                                            }
                                        }
                                        throw new IllegalStateException(c5q.E("TrailCounts").toString());
                                    } catch (Throwable th4) {
                                        th = th4;
                                    }
                                } catch (Throwable th5) {
                                    th = th5;
                                }
                                ect ectVar3 = gct.c;
                                fctVar = new fct(th);
                                if (fctVar instanceof fct) {
                                    fctVar = null;
                                }
                                l2 = (Long) fctVar;
                                ratingsBreakdown = nfzVar.getRatingsBreakdown();
                                if (ratingsBreakdown != null) {
                                    throw new IllegalStateException(c5q.E("RatingsBreakdown").toString());
                                }
                                if (i8hVar2 == null) {
                                    l3 = null;
                                } else {
                                    l3 = null;
                                }
                                ((Number) ((List) khg.x0(dc8VarZ.a, false, true, new ob8(dc8VarZ, new ya8[]{new ya8(nfzVar.getPopularity(), c5q.G(l3), remoteId, ratingsBreakdown.getOneStar(), ratingsBreakdown.getTwoStar(), ratingsBreakdown.getThreeStar(), ratingsBreakdown.getFourStar(), ratingsBreakdown.getFiveStar())}, (byte) 24))).get(0)).longValue();
                                if (i8hVar2 != null) {
                                    i8hVar = i8hVar2;
                                    l4 = new Long(i8hVar.a.a);
                                } else {
                                    i8hVar = i8hVar2;
                                    l4 = null;
                                }
                                long jG5 = c5q.G(l4);
                                Long l11 = new Long(jO);
                                Long l12 = new Long(nfzVar.getDefaultMapRemoteId());
                                String name3 = nfzVar.getName();
                                String name4 = nfzVar.getName();
                                String overview2 = nfzVar.getOverview();
                                String description4 = nfzVar.getTrailDetail().getDescription();
                                String descriptionHtml2 = nfzVar.getTrailDetail().getDescriptionHtml();
                                defaultActivityStats = nfzVar.getDefaultActivityStats();
                                if (defaultActivityStats != null) {
                                    d = new Double(defaultActivityStats.getRating());
                                } else {
                                    d = null;
                                }
                                String strValueOf4 = String.valueOf(d);
                                defaultActivityStats2 = nfzVar.getDefaultActivityStats();
                                if (defaultActivityStats2 != null) {
                                    num = new Integer(defaultActivityStats2.getDifficulty());
                                } else {
                                    num = null;
                                }
                                String strValueOf5 = String.valueOf(num);
                                geoStats = nfzVar.getGeoStats();
                                if (geoStats != null) {
                                    d2 = new Double(geoStats.getLength());
                                } else {
                                    d2 = null;
                                }
                                String strValueOf6 = String.valueOf(d2);
                                String slug2 = nfzVar.getSlug();
                                routeType = nfzVar.getRouteType();
                                if (routeType != null) {
                                    uid = routeType.getUid();
                                } else {
                                    uid = null;
                                }
                                qa8 qa8Var2 = new qa8(jG5, remoteId, l11, jLongValue, l2, l12, null, null, name3, name4, overview2, description4, descriptionHtml2, strValueOf4, strValueOf5, strValueOf6, slug2, uid);
                                trailCounts = nfzVar.getTrailCounts();
                                if (trailCounts != null) {
                                    if (i8hVar != null) {
                                        l5 = null;
                                    } else {
                                        l5 = null;
                                    }
                                    if (((List) khg.x0(dc8VarZ.a, false, true, new ob8(dc8VarZ, new ta8[]{new ta8(c5q.G(l5), trailCounts.getCompletedCount(), trailCounts.getPhotoCount(), trailCounts.getReviewCount(), remoteId, trailCounts.getTrackCount())}, (byte) 28))) != null) {
                                        if (i8hVar != null) {
                                            l6 = null;
                                        } else {
                                            l6 = null;
                                        }
                                        long jG6 = c5q.G(l6);
                                        String description5 = nfzVar.getTrailDetail().getDescription();
                                        String gettingThere2 = nfzVar.getTrailDetail().getGettingThere();
                                        String parkingFacilities2 = nfzVar.getTrailDetail().getParkingFacilities();
                                        String contactInfo2 = nfzVar.getTrailDetail().getContactInfo();
                                        String tips2 = nfzVar.getTrailDetail().getTips();
                                        String accessibility2 = nfzVar.getTrailDetail().getAccessibility();
                                        lowCellService = nfzVar.getTrailDetail().getLowCellService();
                                        if (lowCellService != null) {
                                            zBooleanValue = lowCellService.booleanValue();
                                        } else {
                                            zBooleanValue = false;
                                        }
                                        if (i8hVar != null) {
                                            l7 = null;
                                        } else {
                                            l7 = null;
                                        }
                                        long jG7 = c5q.G(l7);
                                        metadata = nfzVar.getMetadata();
                                        if (metadata != null) {
                                        }
                                        throw new IllegalStateException(c5q.D("MetaData", "CreatedAt").toString());
                                    }
                                }
                                throw new IllegalStateException(c5q.E("TrailCounts").toString());
                            } catch (Throwable th6) {
                                th = th6;
                                r33 = i6iVar2;
                                r3 = r33;
                                th = th;
                                r4 = r3;
                            }
                        } catch (Throwable th7) {
                            th = th7;
                            this = this;
                        }
                    } catch (Throwable th8) {
                        th = th8;
                        r33 = i6iVar;
                    }
                } catch (Throwable th9) {
                    th = th9;
                    nfzVar = nfzVar;
                    r3 = i6iVar;
                }
                th = th;
                r4 = r3;
                tfj.k(r4.l.a(), "LegacyTrailToDatabaseContentWriter", d6e.j(nfzVar.getRemoteId(), "Unable to write Trail with Id: ", "."), th, null, null, 24);
                throw th;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                yj yjVar = (yj) obj3;
                imu imuVar = (imu) ((imi) obj2).f;
                imuVar.getClass();
                yjVar.getClass();
                ((car) imuVar.c).c(imuVar.a, UpsellTrigger.Feature.Paywall.CustomRouteEditorSavedTabCta, yjVar);
                return Unit.a;
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                Set set = g4k.K;
                ((g4k) obj2).B6((String) obj3);
                return Unit.a;
            case 3:
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                UpsellTrigger upsellTrigger = ((r1r) obj3).a;
                Set set2 = g4k.K;
                ((g4k) obj2).U6(upsellTrigger);
                return Unit.a;
            case 4:
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                Set set3 = g4k.K;
                ((g4k) obj2).U6((UpsellTrigger) obj3);
                return Unit.a;
            case 5:
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                g4k g4kVar = (g4k) obj2;
                Set set4 = g4k.K;
                g4kVar.H = (qlo) obj3;
                g4kVar.U6(UpsellTrigger.Feature.Paywall.SelectAdditionalMapOverlay);
                return Unit.a;
            default:
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                vhi vhiVar = ((b020) obj2).i;
                vhiVar.getClass();
                ((e6x) vhiVar.j).m(null, new fii((tfg) obj3));
                return Unit.a;
        }
    }
}
