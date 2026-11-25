package defpackage;

import io.netty.handler.codec.http.HttpHeaders;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class hc00 extends lwx implements Function1 {
    public ec00 h;
    public i8h i;
    public long j;
    public boolean k;
    public final /* synthetic */ jc00 l;
    public final /* synthetic */ ic00 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hc00(jc00 jc00Var, ic00 ic00Var, Continuation continuation) {
        super(1, continuation);
        this.l = jc00Var;
        this.m = ic00Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Continuation continuation) {
        return new hc00(this.l, this.m, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((hc00) create((Continuation) obj)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01f3 A[Catch: all -> 0x01dd, TryCatch #13 {all -> 0x01dd, blocks: (B:91:0x01d6, B:98:0x01e9, B:100:0x01f3, B:102:0x0201, B:104:0x0207, B:106:0x020d, B:107:0x0232, B:108:0x0241, B:109:0x0242, B:110:0x0251, B:111:0x0252, B:112:0x0261, B:113:0x0262, B:114:0x0271, B:115:0x0272, B:116:0x0281), top: B:462:0x01ca }] */
    /* JADX WARN: Code duplicated, block: B:102:0x0201 A[Catch: all -> 0x01dd, TryCatch #13 {all -> 0x01dd, blocks: (B:91:0x01d6, B:98:0x01e9, B:100:0x01f3, B:102:0x0201, B:104:0x0207, B:106:0x020d, B:107:0x0232, B:108:0x0241, B:109:0x0242, B:110:0x0251, B:111:0x0252, B:112:0x0261, B:113:0x0262, B:114:0x0271, B:115:0x0272, B:116:0x0281), top: B:462:0x01ca }] */
    /* JADX WARN: Code duplicated, block: B:104:0x0207 A[Catch: all -> 0x01dd, TryCatch #13 {all -> 0x01dd, blocks: (B:91:0x01d6, B:98:0x01e9, B:100:0x01f3, B:102:0x0201, B:104:0x0207, B:106:0x020d, B:107:0x0232, B:108:0x0241, B:109:0x0242, B:110:0x0251, B:111:0x0252, B:112:0x0261, B:113:0x0262, B:114:0x0271, B:115:0x0272, B:116:0x0281), top: B:462:0x01ca }] */
    /* JADX WARN: Code duplicated, block: B:106:0x020d A[Catch: all -> 0x01dd, TryCatch #13 {all -> 0x01dd, blocks: (B:91:0x01d6, B:98:0x01e9, B:100:0x01f3, B:102:0x0201, B:104:0x0207, B:106:0x020d, B:107:0x0232, B:108:0x0241, B:109:0x0242, B:110:0x0251, B:111:0x0252, B:112:0x0261, B:113:0x0262, B:114:0x0271, B:115:0x0272, B:116:0x0281), top: B:462:0x01ca }] */
    /* JADX WARN: Code duplicated, block: B:107:0x0232 A[Catch: all -> 0x01dd, TryCatch #13 {all -> 0x01dd, blocks: (B:91:0x01d6, B:98:0x01e9, B:100:0x01f3, B:102:0x0201, B:104:0x0207, B:106:0x020d, B:107:0x0232, B:108:0x0241, B:109:0x0242, B:110:0x0251, B:111:0x0252, B:112:0x0261, B:113:0x0262, B:114:0x0271, B:115:0x0272, B:116:0x0281), top: B:462:0x01ca }] */
    /* JADX WARN: Code duplicated, block: B:109:0x0242 A[Catch: all -> 0x01dd, TryCatch #13 {all -> 0x01dd, blocks: (B:91:0x01d6, B:98:0x01e9, B:100:0x01f3, B:102:0x0201, B:104:0x0207, B:106:0x020d, B:107:0x0232, B:108:0x0241, B:109:0x0242, B:110:0x0251, B:111:0x0252, B:112:0x0261, B:113:0x0262, B:114:0x0271, B:115:0x0272, B:116:0x0281), top: B:462:0x01ca }] */
    /* JADX WARN: Code duplicated, block: B:111:0x0252 A[Catch: all -> 0x01dd, TryCatch #13 {all -> 0x01dd, blocks: (B:91:0x01d6, B:98:0x01e9, B:100:0x01f3, B:102:0x0201, B:104:0x0207, B:106:0x020d, B:107:0x0232, B:108:0x0241, B:109:0x0242, B:110:0x0251, B:111:0x0252, B:112:0x0261, B:113:0x0262, B:114:0x0271, B:115:0x0272, B:116:0x0281), top: B:462:0x01ca }] */
    /* JADX WARN: Code duplicated, block: B:113:0x0262 A[Catch: all -> 0x01dd, TryCatch #13 {all -> 0x01dd, blocks: (B:91:0x01d6, B:98:0x01e9, B:100:0x01f3, B:102:0x0201, B:104:0x0207, B:106:0x020d, B:107:0x0232, B:108:0x0241, B:109:0x0242, B:110:0x0251, B:111:0x0252, B:112:0x0261, B:113:0x0262, B:114:0x0271, B:115:0x0272, B:116:0x0281), top: B:462:0x01ca }] */
    /* JADX WARN: Code duplicated, block: B:115:0x0272 A[Catch: all -> 0x01dd, TryCatch #13 {all -> 0x01dd, blocks: (B:91:0x01d6, B:98:0x01e9, B:100:0x01f3, B:102:0x0201, B:104:0x0207, B:106:0x020d, B:107:0x0232, B:108:0x0241, B:109:0x0242, B:110:0x0251, B:111:0x0252, B:112:0x0261, B:113:0x0262, B:114:0x0271, B:115:0x0272, B:116:0x0281), top: B:462:0x01ca }] */
    /* JADX WARN: Code duplicated, block: B:120:0x028c  */
    /* JADX WARN: Code duplicated, block: B:123:0x0295 A[Catch: all -> 0x00e5, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x00e5, blocks: (B:51:0x00c6, B:59:0x0107, B:61:0x010b, B:68:0x013a, B:78:0x017c, B:80:0x0180, B:123:0x0295, B:128:0x02c9, B:133:0x02d9, B:138:0x02e9, B:143:0x02fd, B:150:0x031f, B:152:0x0323, B:158:0x0337, B:163:0x034b, B:168:0x035b, B:173:0x036b, B:178:0x037b, B:183:0x038b, B:190:0x03c9, B:192:0x03cd, B:197:0x03df, B:202:0x03f2, B:207:0x0401, B:212:0x0414, B:220:0x0440, B:222:0x0444, B:227:0x046e, B:232:0x047d, B:237:0x04a2, B:239:0x04a6), top: B:442:0x00c6 }] */
    /* JADX WARN: Code duplicated, block: B:125:0x029e  */
    /* JADX WARN: Code duplicated, block: B:128:0x02c9 A[Catch: all -> 0x00e5, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x00e5, blocks: (B:51:0x00c6, B:59:0x0107, B:61:0x010b, B:68:0x013a, B:78:0x017c, B:80:0x0180, B:123:0x0295, B:128:0x02c9, B:133:0x02d9, B:138:0x02e9, B:143:0x02fd, B:150:0x031f, B:152:0x0323, B:158:0x0337, B:163:0x034b, B:168:0x035b, B:173:0x036b, B:178:0x037b, B:183:0x038b, B:190:0x03c9, B:192:0x03cd, B:197:0x03df, B:202:0x03f2, B:207:0x0401, B:212:0x0414, B:220:0x0440, B:222:0x0444, B:227:0x046e, B:232:0x047d, B:237:0x04a2, B:239:0x04a6), top: B:442:0x00c6 }] */
    /* JADX WARN: Code duplicated, block: B:130:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:133:0x02d9 A[Catch: all -> 0x00e5, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x00e5, blocks: (B:51:0x00c6, B:59:0x0107, B:61:0x010b, B:68:0x013a, B:78:0x017c, B:80:0x0180, B:123:0x0295, B:128:0x02c9, B:133:0x02d9, B:138:0x02e9, B:143:0x02fd, B:150:0x031f, B:152:0x0323, B:158:0x0337, B:163:0x034b, B:168:0x035b, B:173:0x036b, B:178:0x037b, B:183:0x038b, B:190:0x03c9, B:192:0x03cd, B:197:0x03df, B:202:0x03f2, B:207:0x0401, B:212:0x0414, B:220:0x0440, B:222:0x0444, B:227:0x046e, B:232:0x047d, B:237:0x04a2, B:239:0x04a6), top: B:442:0x00c6 }] */
    /* JADX WARN: Code duplicated, block: B:135:0x02de  */
    /* JADX WARN: Code duplicated, block: B:138:0x02e9 A[Catch: all -> 0x00e5, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x00e5, blocks: (B:51:0x00c6, B:59:0x0107, B:61:0x010b, B:68:0x013a, B:78:0x017c, B:80:0x0180, B:123:0x0295, B:128:0x02c9, B:133:0x02d9, B:138:0x02e9, B:143:0x02fd, B:150:0x031f, B:152:0x0323, B:158:0x0337, B:163:0x034b, B:168:0x035b, B:173:0x036b, B:178:0x037b, B:183:0x038b, B:190:0x03c9, B:192:0x03cd, B:197:0x03df, B:202:0x03f2, B:207:0x0401, B:212:0x0414, B:220:0x0440, B:222:0x0444, B:227:0x046e, B:232:0x047d, B:237:0x04a2, B:239:0x04a6), top: B:442:0x00c6 }] */
    /* JADX WARN: Code duplicated, block: B:140:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:143:0x02fd A[Catch: all -> 0x00e5, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x00e5, blocks: (B:51:0x00c6, B:59:0x0107, B:61:0x010b, B:68:0x013a, B:78:0x017c, B:80:0x0180, B:123:0x0295, B:128:0x02c9, B:133:0x02d9, B:138:0x02e9, B:143:0x02fd, B:150:0x031f, B:152:0x0323, B:158:0x0337, B:163:0x034b, B:168:0x035b, B:173:0x036b, B:178:0x037b, B:183:0x038b, B:190:0x03c9, B:192:0x03cd, B:197:0x03df, B:202:0x03f2, B:207:0x0401, B:212:0x0414, B:220:0x0440, B:222:0x0444, B:227:0x046e, B:232:0x047d, B:237:0x04a2, B:239:0x04a6), top: B:442:0x00c6 }] */
    /* JADX WARN: Code duplicated, block: B:145:0x0304  */
    /* JADX WARN: Code duplicated, block: B:149:0x031d  */
    /* JADX WARN: Code duplicated, block: B:150:0x031f A[Catch: all -> 0x00e5, TRY_ENTER, TryCatch #2 {all -> 0x00e5, blocks: (B:51:0x00c6, B:59:0x0107, B:61:0x010b, B:68:0x013a, B:78:0x017c, B:80:0x0180, B:123:0x0295, B:128:0x02c9, B:133:0x02d9, B:138:0x02e9, B:143:0x02fd, B:150:0x031f, B:152:0x0323, B:158:0x0337, B:163:0x034b, B:168:0x035b, B:173:0x036b, B:178:0x037b, B:183:0x038b, B:190:0x03c9, B:192:0x03cd, B:197:0x03df, B:202:0x03f2, B:207:0x0401, B:212:0x0414, B:220:0x0440, B:222:0x0444, B:227:0x046e, B:232:0x047d, B:237:0x04a2, B:239:0x04a6), top: B:442:0x00c6 }] */
    /* JADX WARN: Code duplicated, block: B:154:0x032a  */
    /* JADX WARN: Code duplicated, block: B:158:0x0337 A[Catch: all -> 0x00e5, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x00e5, blocks: (B:51:0x00c6, B:59:0x0107, B:61:0x010b, B:68:0x013a, B:78:0x017c, B:80:0x0180, B:123:0x0295, B:128:0x02c9, B:133:0x02d9, B:138:0x02e9, B:143:0x02fd, B:150:0x031f, B:152:0x0323, B:158:0x0337, B:163:0x034b, B:168:0x035b, B:173:0x036b, B:178:0x037b, B:183:0x038b, B:190:0x03c9, B:192:0x03cd, B:197:0x03df, B:202:0x03f2, B:207:0x0401, B:212:0x0414, B:220:0x0440, B:222:0x0444, B:227:0x046e, B:232:0x047d, B:237:0x04a2, B:239:0x04a6), top: B:442:0x00c6 }] */
    /* JADX WARN: Code duplicated, block: B:160:0x0341  */
    /* JADX WARN: Code duplicated, block: B:163:0x034b A[Catch: all -> 0x00e5, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x00e5, blocks: (B:51:0x00c6, B:59:0x0107, B:61:0x010b, B:68:0x013a, B:78:0x017c, B:80:0x0180, B:123:0x0295, B:128:0x02c9, B:133:0x02d9, B:138:0x02e9, B:143:0x02fd, B:150:0x031f, B:152:0x0323, B:158:0x0337, B:163:0x034b, B:168:0x035b, B:173:0x036b, B:178:0x037b, B:183:0x038b, B:190:0x03c9, B:192:0x03cd, B:197:0x03df, B:202:0x03f2, B:207:0x0401, B:212:0x0414, B:220:0x0440, B:222:0x0444, B:227:0x046e, B:232:0x047d, B:237:0x04a2, B:239:0x04a6), top: B:442:0x00c6 }] */
    /* JADX WARN: Code duplicated, block: B:165:0x0353  */
    /* JADX WARN: Code duplicated, block: B:168:0x035b A[Catch: all -> 0x00e5, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x00e5, blocks: (B:51:0x00c6, B:59:0x0107, B:61:0x010b, B:68:0x013a, B:78:0x017c, B:80:0x0180, B:123:0x0295, B:128:0x02c9, B:133:0x02d9, B:138:0x02e9, B:143:0x02fd, B:150:0x031f, B:152:0x0323, B:158:0x0337, B:163:0x034b, B:168:0x035b, B:173:0x036b, B:178:0x037b, B:183:0x038b, B:190:0x03c9, B:192:0x03cd, B:197:0x03df, B:202:0x03f2, B:207:0x0401, B:212:0x0414, B:220:0x0440, B:222:0x0444, B:227:0x046e, B:232:0x047d, B:237:0x04a2, B:239:0x04a6), top: B:442:0x00c6 }] */
    /* JADX WARN: Code duplicated, block: B:170:0x0363  */
    /* JADX WARN: Code duplicated, block: B:173:0x036b A[Catch: all -> 0x00e5, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x00e5, blocks: (B:51:0x00c6, B:59:0x0107, B:61:0x010b, B:68:0x013a, B:78:0x017c, B:80:0x0180, B:123:0x0295, B:128:0x02c9, B:133:0x02d9, B:138:0x02e9, B:143:0x02fd, B:150:0x031f, B:152:0x0323, B:158:0x0337, B:163:0x034b, B:168:0x035b, B:173:0x036b, B:178:0x037b, B:183:0x038b, B:190:0x03c9, B:192:0x03cd, B:197:0x03df, B:202:0x03f2, B:207:0x0401, B:212:0x0414, B:220:0x0440, B:222:0x0444, B:227:0x046e, B:232:0x047d, B:237:0x04a2, B:239:0x04a6), top: B:442:0x00c6 }] */
    /* JADX WARN: Code duplicated, block: B:175:0x0373  */
    /* JADX WARN: Code duplicated, block: B:178:0x037b A[Catch: all -> 0x00e5, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x00e5, blocks: (B:51:0x00c6, B:59:0x0107, B:61:0x010b, B:68:0x013a, B:78:0x017c, B:80:0x0180, B:123:0x0295, B:128:0x02c9, B:133:0x02d9, B:138:0x02e9, B:143:0x02fd, B:150:0x031f, B:152:0x0323, B:158:0x0337, B:163:0x034b, B:168:0x035b, B:173:0x036b, B:178:0x037b, B:183:0x038b, B:190:0x03c9, B:192:0x03cd, B:197:0x03df, B:202:0x03f2, B:207:0x0401, B:212:0x0414, B:220:0x0440, B:222:0x0444, B:227:0x046e, B:232:0x047d, B:237:0x04a2, B:239:0x04a6), top: B:442:0x00c6 }] */
    /* JADX WARN: Code duplicated, block: B:180:0x0383  */
    /* JADX WARN: Code duplicated, block: B:183:0x038b A[Catch: all -> 0x00e5, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x00e5, blocks: (B:51:0x00c6, B:59:0x0107, B:61:0x010b, B:68:0x013a, B:78:0x017c, B:80:0x0180, B:123:0x0295, B:128:0x02c9, B:133:0x02d9, B:138:0x02e9, B:143:0x02fd, B:150:0x031f, B:152:0x0323, B:158:0x0337, B:163:0x034b, B:168:0x035b, B:173:0x036b, B:178:0x037b, B:183:0x038b, B:190:0x03c9, B:192:0x03cd, B:197:0x03df, B:202:0x03f2, B:207:0x0401, B:212:0x0414, B:220:0x0440, B:222:0x0444, B:227:0x046e, B:232:0x047d, B:237:0x04a2, B:239:0x04a6), top: B:442:0x00c6 }] */
    /* JADX WARN: Code duplicated, block: B:185:0x0392  */
    /* JADX WARN: Code duplicated, block: B:188:0x03c5 A[Catch: all -> 0x07ec, TRY_LEAVE, TryCatch #4 {all -> 0x07ec, blocks: (B:49:0x00c0, B:55:0x00eb, B:57:0x00f3, B:64:0x0117, B:66:0x0136, B:71:0x0144, B:73:0x014e, B:75:0x0158, B:83:0x0188, B:118:0x0288, B:121:0x028d, B:126:0x029f, B:131:0x02cf, B:136:0x02df, B:141:0x02ef, B:147:0x030e, B:155:0x032b, B:161:0x0345, B:166:0x0355, B:171:0x0365, B:176:0x0375, B:181:0x0385, B:186:0x0394, B:188:0x03c5, B:195:0x03d5, B:200:0x03ec, B:205:0x03fb, B:210:0x040e, B:216:0x0420, B:218:0x043c, B:225:0x044c, B:230:0x0477, B:235:0x0486, B:242:0x04ae, B:244:0x04b8, B:117:0x0282, B:48:0x00b9), top: B:446:0x00b9 }] */
    /* JADX WARN: Code duplicated, block: B:190:0x03c9 A[Catch: all -> 0x00e5, TRY_ENTER, TryCatch #2 {all -> 0x00e5, blocks: (B:51:0x00c6, B:59:0x0107, B:61:0x010b, B:68:0x013a, B:78:0x017c, B:80:0x0180, B:123:0x0295, B:128:0x02c9, B:133:0x02d9, B:138:0x02e9, B:143:0x02fd, B:150:0x031f, B:152:0x0323, B:158:0x0337, B:163:0x034b, B:168:0x035b, B:173:0x036b, B:178:0x037b, B:183:0x038b, B:190:0x03c9, B:192:0x03cd, B:197:0x03df, B:202:0x03f2, B:207:0x0401, B:212:0x0414, B:220:0x0440, B:222:0x0444, B:227:0x046e, B:232:0x047d, B:237:0x04a2, B:239:0x04a6), top: B:442:0x00c6 }] */
    /* JADX WARN: Code duplicated, block: B:194:0x03d4  */
    /* JADX WARN: Code duplicated, block: B:197:0x03df A[Catch: all -> 0x00e5, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x00e5, blocks: (B:51:0x00c6, B:59:0x0107, B:61:0x010b, B:68:0x013a, B:78:0x017c, B:80:0x0180, B:123:0x0295, B:128:0x02c9, B:133:0x02d9, B:138:0x02e9, B:143:0x02fd, B:150:0x031f, B:152:0x0323, B:158:0x0337, B:163:0x034b, B:168:0x035b, B:173:0x036b, B:178:0x037b, B:183:0x038b, B:190:0x03c9, B:192:0x03cd, B:197:0x03df, B:202:0x03f2, B:207:0x0401, B:212:0x0414, B:220:0x0440, B:222:0x0444, B:227:0x046e, B:232:0x047d, B:237:0x04a2, B:239:0x04a6), top: B:442:0x00c6 }] */
    /* JADX WARN: Code duplicated, block: B:199:0x03e8  */
    /* JADX WARN: Code duplicated, block: B:202:0x03f2 A[Catch: all -> 0x00e5, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x00e5, blocks: (B:51:0x00c6, B:59:0x0107, B:61:0x010b, B:68:0x013a, B:78:0x017c, B:80:0x0180, B:123:0x0295, B:128:0x02c9, B:133:0x02d9, B:138:0x02e9, B:143:0x02fd, B:150:0x031f, B:152:0x0323, B:158:0x0337, B:163:0x034b, B:168:0x035b, B:173:0x036b, B:178:0x037b, B:183:0x038b, B:190:0x03c9, B:192:0x03cd, B:197:0x03df, B:202:0x03f2, B:207:0x0401, B:212:0x0414, B:220:0x0440, B:222:0x0444, B:227:0x046e, B:232:0x047d, B:237:0x04a2, B:239:0x04a6), top: B:442:0x00c6 }] */
    /* JADX WARN: Code duplicated, block: B:204:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:207:0x0401 A[Catch: all -> 0x00e5, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x00e5, blocks: (B:51:0x00c6, B:59:0x0107, B:61:0x010b, B:68:0x013a, B:78:0x017c, B:80:0x0180, B:123:0x0295, B:128:0x02c9, B:133:0x02d9, B:138:0x02e9, B:143:0x02fd, B:150:0x031f, B:152:0x0323, B:158:0x0337, B:163:0x034b, B:168:0x035b, B:173:0x036b, B:178:0x037b, B:183:0x038b, B:190:0x03c9, B:192:0x03cd, B:197:0x03df, B:202:0x03f2, B:207:0x0401, B:212:0x0414, B:220:0x0440, B:222:0x0444, B:227:0x046e, B:232:0x047d, B:237:0x04a2, B:239:0x04a6), top: B:442:0x00c6 }] */
    /* JADX WARN: Code duplicated, block: B:209:0x040a  */
    /* JADX WARN: Code duplicated, block: B:212:0x0414 A[Catch: all -> 0x00e5, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x00e5, blocks: (B:51:0x00c6, B:59:0x0107, B:61:0x010b, B:68:0x013a, B:78:0x017c, B:80:0x0180, B:123:0x0295, B:128:0x02c9, B:133:0x02d9, B:138:0x02e9, B:143:0x02fd, B:150:0x031f, B:152:0x0323, B:158:0x0337, B:163:0x034b, B:168:0x035b, B:173:0x036b, B:178:0x037b, B:183:0x038b, B:190:0x03c9, B:192:0x03cd, B:197:0x03df, B:202:0x03f2, B:207:0x0401, B:212:0x0414, B:220:0x0440, B:222:0x0444, B:227:0x046e, B:232:0x047d, B:237:0x04a2, B:239:0x04a6), top: B:442:0x00c6 }] */
    /* JADX WARN: Code duplicated, block: B:215:0x041d  */
    /* JADX WARN: Code duplicated, block: B:218:0x043c A[Catch: all -> 0x07ec, TRY_LEAVE, TryCatch #4 {all -> 0x07ec, blocks: (B:49:0x00c0, B:55:0x00eb, B:57:0x00f3, B:64:0x0117, B:66:0x0136, B:71:0x0144, B:73:0x014e, B:75:0x0158, B:83:0x0188, B:118:0x0288, B:121:0x028d, B:126:0x029f, B:131:0x02cf, B:136:0x02df, B:141:0x02ef, B:147:0x030e, B:155:0x032b, B:161:0x0345, B:166:0x0355, B:171:0x0365, B:176:0x0375, B:181:0x0385, B:186:0x0394, B:188:0x03c5, B:195:0x03d5, B:200:0x03ec, B:205:0x03fb, B:210:0x040e, B:216:0x0420, B:218:0x043c, B:225:0x044c, B:230:0x0477, B:235:0x0486, B:242:0x04ae, B:244:0x04b8, B:117:0x0282, B:48:0x00b9), top: B:446:0x00b9 }] */
    /* JADX WARN: Code duplicated, block: B:220:0x0440 A[Catch: all -> 0x00e5, TRY_ENTER, TryCatch #2 {all -> 0x00e5, blocks: (B:51:0x00c6, B:59:0x0107, B:61:0x010b, B:68:0x013a, B:78:0x017c, B:80:0x0180, B:123:0x0295, B:128:0x02c9, B:133:0x02d9, B:138:0x02e9, B:143:0x02fd, B:150:0x031f, B:152:0x0323, B:158:0x0337, B:163:0x034b, B:168:0x035b, B:173:0x036b, B:178:0x037b, B:183:0x038b, B:190:0x03c9, B:192:0x03cd, B:197:0x03df, B:202:0x03f2, B:207:0x0401, B:212:0x0414, B:220:0x0440, B:222:0x0444, B:227:0x046e, B:232:0x047d, B:237:0x04a2, B:239:0x04a6), top: B:442:0x00c6 }] */
    /* JADX WARN: Code duplicated, block: B:224:0x044b  */
    /* JADX WARN: Code duplicated, block: B:227:0x046e A[Catch: all -> 0x00e5, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x00e5, blocks: (B:51:0x00c6, B:59:0x0107, B:61:0x010b, B:68:0x013a, B:78:0x017c, B:80:0x0180, B:123:0x0295, B:128:0x02c9, B:133:0x02d9, B:138:0x02e9, B:143:0x02fd, B:150:0x031f, B:152:0x0323, B:158:0x0337, B:163:0x034b, B:168:0x035b, B:173:0x036b, B:178:0x037b, B:183:0x038b, B:190:0x03c9, B:192:0x03cd, B:197:0x03df, B:202:0x03f2, B:207:0x0401, B:212:0x0414, B:220:0x0440, B:222:0x0444, B:227:0x046e, B:232:0x047d, B:237:0x04a2, B:239:0x04a6), top: B:442:0x00c6 }] */
    /* JADX WARN: Code duplicated, block: B:229:0x0475  */
    /* JADX WARN: Code duplicated, block: B:232:0x047d A[Catch: all -> 0x00e5, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x00e5, blocks: (B:51:0x00c6, B:59:0x0107, B:61:0x010b, B:68:0x013a, B:78:0x017c, B:80:0x0180, B:123:0x0295, B:128:0x02c9, B:133:0x02d9, B:138:0x02e9, B:143:0x02fd, B:150:0x031f, B:152:0x0323, B:158:0x0337, B:163:0x034b, B:168:0x035b, B:173:0x036b, B:178:0x037b, B:183:0x038b, B:190:0x03c9, B:192:0x03cd, B:197:0x03df, B:202:0x03f2, B:207:0x0401, B:212:0x0414, B:220:0x0440, B:222:0x0444, B:227:0x046e, B:232:0x047d, B:237:0x04a2, B:239:0x04a6), top: B:442:0x00c6 }] */
    /* JADX WARN: Code duplicated, block: B:234:0x0484  */
    /* JADX WARN: Code duplicated, block: B:237:0x04a2 A[Catch: all -> 0x00e5, TRY_ENTER, TryCatch #2 {all -> 0x00e5, blocks: (B:51:0x00c6, B:59:0x0107, B:61:0x010b, B:68:0x013a, B:78:0x017c, B:80:0x0180, B:123:0x0295, B:128:0x02c9, B:133:0x02d9, B:138:0x02e9, B:143:0x02fd, B:150:0x031f, B:152:0x0323, B:158:0x0337, B:163:0x034b, B:168:0x035b, B:173:0x036b, B:178:0x037b, B:183:0x038b, B:190:0x03c9, B:192:0x03cd, B:197:0x03df, B:202:0x03f2, B:207:0x0401, B:212:0x0414, B:220:0x0440, B:222:0x0444, B:227:0x046e, B:232:0x047d, B:237:0x04a2, B:239:0x04a6), top: B:442:0x00c6 }] */
    /* JADX WARN: Code duplicated, block: B:241:0x04ad  */
    /* JADX WARN: Code duplicated, block: B:244:0x04b8 A[Catch: all -> 0x07ec, TRY_LEAVE, TryCatch #4 {all -> 0x07ec, blocks: (B:49:0x00c0, B:55:0x00eb, B:57:0x00f3, B:64:0x0117, B:66:0x0136, B:71:0x0144, B:73:0x014e, B:75:0x0158, B:83:0x0188, B:118:0x0288, B:121:0x028d, B:126:0x029f, B:131:0x02cf, B:136:0x02df, B:141:0x02ef, B:147:0x030e, B:155:0x032b, B:161:0x0345, B:166:0x0355, B:171:0x0365, B:176:0x0375, B:181:0x0385, B:186:0x0394, B:188:0x03c5, B:195:0x03d5, B:200:0x03ec, B:205:0x03fb, B:210:0x040e, B:216:0x0420, B:218:0x043c, B:225:0x044c, B:230:0x0477, B:235:0x0486, B:242:0x04ae, B:244:0x04b8, B:117:0x0282, B:48:0x00b9), top: B:446:0x00b9 }] */
    /* JADX WARN: Code duplicated, block: B:255:0x04d2  */
    /* JADX WARN: Code duplicated, block: B:417:0x0811 A[Catch: all -> 0x075d, TryCatch #11 {all -> 0x075d, blocks: (B:385:0x0738, B:393:0x0765, B:394:0x0772, B:396:0x0775, B:397:0x0785, B:398:0x0786, B:399:0x0796, B:400:0x0797, B:401:0x07a7, B:402:0x07a8, B:403:0x07b8, B:404:0x07b9, B:405:0x07c6, B:406:0x07c7, B:407:0x07d7, B:408:0x07d8, B:409:0x07e8, B:413:0x07f1, B:414:0x0800, B:415:0x0801, B:416:0x0810, B:417:0x0811, B:418:0x0820, B:419:0x0821, B:420:0x0830, B:421:0x0831, B:422:0x0842, B:423:0x0843, B:424:0x0854, B:425:0x0855, B:426:0x0864, B:427:0x0865, B:428:0x0874, B:431:0x0879, B:432:0x0881), top: B:459:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:419:0x0821 A[Catch: all -> 0x075d, TryCatch #11 {all -> 0x075d, blocks: (B:385:0x0738, B:393:0x0765, B:394:0x0772, B:396:0x0775, B:397:0x0785, B:398:0x0786, B:399:0x0796, B:400:0x0797, B:401:0x07a7, B:402:0x07a8, B:403:0x07b8, B:404:0x07b9, B:405:0x07c6, B:406:0x07c7, B:407:0x07d7, B:408:0x07d8, B:409:0x07e8, B:413:0x07f1, B:414:0x0800, B:415:0x0801, B:416:0x0810, B:417:0x0811, B:418:0x0820, B:419:0x0821, B:420:0x0830, B:421:0x0831, B:422:0x0842, B:423:0x0843, B:424:0x0854, B:425:0x0855, B:426:0x0864, B:427:0x0865, B:428:0x0874, B:431:0x0879, B:432:0x0881), top: B:459:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:421:0x0831 A[Catch: all -> 0x075d, TryCatch #11 {all -> 0x075d, blocks: (B:385:0x0738, B:393:0x0765, B:394:0x0772, B:396:0x0775, B:397:0x0785, B:398:0x0786, B:399:0x0796, B:400:0x0797, B:401:0x07a7, B:402:0x07a8, B:403:0x07b8, B:404:0x07b9, B:405:0x07c6, B:406:0x07c7, B:407:0x07d7, B:408:0x07d8, B:409:0x07e8, B:413:0x07f1, B:414:0x0800, B:415:0x0801, B:416:0x0810, B:417:0x0811, B:418:0x0820, B:419:0x0821, B:420:0x0830, B:421:0x0831, B:422:0x0842, B:423:0x0843, B:424:0x0854, B:425:0x0855, B:426:0x0864, B:427:0x0865, B:428:0x0874, B:431:0x0879, B:432:0x0881), top: B:459:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:423:0x0843 A[Catch: all -> 0x075d, TryCatch #11 {all -> 0x075d, blocks: (B:385:0x0738, B:393:0x0765, B:394:0x0772, B:396:0x0775, B:397:0x0785, B:398:0x0786, B:399:0x0796, B:400:0x0797, B:401:0x07a7, B:402:0x07a8, B:403:0x07b8, B:404:0x07b9, B:405:0x07c6, B:406:0x07c7, B:407:0x07d7, B:408:0x07d8, B:409:0x07e8, B:413:0x07f1, B:414:0x0800, B:415:0x0801, B:416:0x0810, B:417:0x0811, B:418:0x0820, B:419:0x0821, B:420:0x0830, B:421:0x0831, B:422:0x0842, B:423:0x0843, B:424:0x0854, B:425:0x0855, B:426:0x0864, B:427:0x0865, B:428:0x0874, B:431:0x0879, B:432:0x0881), top: B:459:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:425:0x0855 A[Catch: all -> 0x075d, TryCatch #11 {all -> 0x075d, blocks: (B:385:0x0738, B:393:0x0765, B:394:0x0772, B:396:0x0775, B:397:0x0785, B:398:0x0786, B:399:0x0796, B:400:0x0797, B:401:0x07a7, B:402:0x07a8, B:403:0x07b8, B:404:0x07b9, B:405:0x07c6, B:406:0x07c7, B:407:0x07d7, B:408:0x07d8, B:409:0x07e8, B:413:0x07f1, B:414:0x0800, B:415:0x0801, B:416:0x0810, B:417:0x0811, B:418:0x0820, B:419:0x0821, B:420:0x0830, B:421:0x0831, B:422:0x0842, B:423:0x0843, B:424:0x0854, B:425:0x0855, B:426:0x0864, B:427:0x0865, B:428:0x0874, B:431:0x0879, B:432:0x0881), top: B:459:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:427:0x0865 A[Catch: all -> 0x075d, TryCatch #11 {all -> 0x075d, blocks: (B:385:0x0738, B:393:0x0765, B:394:0x0772, B:396:0x0775, B:397:0x0785, B:398:0x0786, B:399:0x0796, B:400:0x0797, B:401:0x07a7, B:402:0x07a8, B:403:0x07b8, B:404:0x07b9, B:405:0x07c6, B:406:0x07c7, B:407:0x07d7, B:408:0x07d8, B:409:0x07e8, B:413:0x07f1, B:414:0x0800, B:415:0x0801, B:416:0x0810, B:417:0x0811, B:418:0x0820, B:419:0x0821, B:420:0x0830, B:421:0x0831, B:422:0x0842, B:423:0x0843, B:424:0x0854, B:425:0x0855, B:426:0x0864, B:427:0x0865, B:428:0x0874, B:431:0x0879, B:432:0x0881), top: B:459:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:442:0x00c6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x00f3 A[Catch: all -> 0x07ec, TRY_LEAVE, TryCatch #4 {all -> 0x07ec, blocks: (B:49:0x00c0, B:55:0x00eb, B:57:0x00f3, B:64:0x0117, B:66:0x0136, B:71:0x0144, B:73:0x014e, B:75:0x0158, B:83:0x0188, B:118:0x0288, B:121:0x028d, B:126:0x029f, B:131:0x02cf, B:136:0x02df, B:141:0x02ef, B:147:0x030e, B:155:0x032b, B:161:0x0345, B:166:0x0355, B:171:0x0365, B:176:0x0375, B:181:0x0385, B:186:0x0394, B:188:0x03c5, B:195:0x03d5, B:200:0x03ec, B:205:0x03fb, B:210:0x040e, B:216:0x0420, B:218:0x043c, B:225:0x044c, B:230:0x0477, B:235:0x0486, B:242:0x04ae, B:244:0x04b8, B:117:0x0282, B:48:0x00b9), top: B:446:0x00b9 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0107 A[Catch: all -> 0x00e5, TRY_ENTER, TryCatch #2 {all -> 0x00e5, blocks: (B:51:0x00c6, B:59:0x0107, B:61:0x010b, B:68:0x013a, B:78:0x017c, B:80:0x0180, B:123:0x0295, B:128:0x02c9, B:133:0x02d9, B:138:0x02e9, B:143:0x02fd, B:150:0x031f, B:152:0x0323, B:158:0x0337, B:163:0x034b, B:168:0x035b, B:173:0x036b, B:178:0x037b, B:183:0x038b, B:190:0x03c9, B:192:0x03cd, B:197:0x03df, B:202:0x03f2, B:207:0x0401, B:212:0x0414, B:220:0x0440, B:222:0x0444, B:227:0x046e, B:232:0x047d, B:237:0x04a2, B:239:0x04a6), top: B:442:0x00c6 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x0114  */
    /* JADX WARN: Code duplicated, block: B:66:0x0136 A[Catch: all -> 0x07ec, TRY_LEAVE, TryCatch #4 {all -> 0x07ec, blocks: (B:49:0x00c0, B:55:0x00eb, B:57:0x00f3, B:64:0x0117, B:66:0x0136, B:71:0x0144, B:73:0x014e, B:75:0x0158, B:83:0x0188, B:118:0x0288, B:121:0x028d, B:126:0x029f, B:131:0x02cf, B:136:0x02df, B:141:0x02ef, B:147:0x030e, B:155:0x032b, B:161:0x0345, B:166:0x0355, B:171:0x0365, B:176:0x0375, B:181:0x0385, B:186:0x0394, B:188:0x03c5, B:195:0x03d5, B:200:0x03ec, B:205:0x03fb, B:210:0x040e, B:216:0x0420, B:218:0x043c, B:225:0x044c, B:230:0x0477, B:235:0x0486, B:242:0x04ae, B:244:0x04b8, B:117:0x0282, B:48:0x00b9), top: B:446:0x00b9 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x013a A[Catch: all -> 0x00e5, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x00e5, blocks: (B:51:0x00c6, B:59:0x0107, B:61:0x010b, B:68:0x013a, B:78:0x017c, B:80:0x0180, B:123:0x0295, B:128:0x02c9, B:133:0x02d9, B:138:0x02e9, B:143:0x02fd, B:150:0x031f, B:152:0x0323, B:158:0x0337, B:163:0x034b, B:168:0x035b, B:173:0x036b, B:178:0x037b, B:183:0x038b, B:190:0x03c9, B:192:0x03cd, B:197:0x03df, B:202:0x03f2, B:207:0x0401, B:212:0x0414, B:220:0x0440, B:222:0x0444, B:227:0x046e, B:232:0x047d, B:237:0x04a2, B:239:0x04a6), top: B:442:0x00c6 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x0143  */
    /* JADX WARN: Code duplicated, block: B:73:0x014e A[Catch: all -> 0x07ec, TryCatch #4 {all -> 0x07ec, blocks: (B:49:0x00c0, B:55:0x00eb, B:57:0x00f3, B:64:0x0117, B:66:0x0136, B:71:0x0144, B:73:0x014e, B:75:0x0158, B:83:0x0188, B:118:0x0288, B:121:0x028d, B:126:0x029f, B:131:0x02cf, B:136:0x02df, B:141:0x02ef, B:147:0x030e, B:155:0x032b, B:161:0x0345, B:166:0x0355, B:171:0x0365, B:176:0x0375, B:181:0x0385, B:186:0x0394, B:188:0x03c5, B:195:0x03d5, B:200:0x03ec, B:205:0x03fb, B:210:0x040e, B:216:0x0420, B:218:0x043c, B:225:0x044c, B:230:0x0477, B:235:0x0486, B:242:0x04ae, B:244:0x04b8, B:117:0x0282, B:48:0x00b9), top: B:446:0x00b9 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x0158 A[Catch: all -> 0x07ec, TRY_LEAVE, TryCatch #4 {all -> 0x07ec, blocks: (B:49:0x00c0, B:55:0x00eb, B:57:0x00f3, B:64:0x0117, B:66:0x0136, B:71:0x0144, B:73:0x014e, B:75:0x0158, B:83:0x0188, B:118:0x0288, B:121:0x028d, B:126:0x029f, B:131:0x02cf, B:136:0x02df, B:141:0x02ef, B:147:0x030e, B:155:0x032b, B:161:0x0345, B:166:0x0355, B:171:0x0365, B:176:0x0375, B:181:0x0385, B:186:0x0394, B:188:0x03c5, B:195:0x03d5, B:200:0x03ec, B:205:0x03fb, B:210:0x040e, B:216:0x0420, B:218:0x043c, B:225:0x044c, B:230:0x0477, B:235:0x0486, B:242:0x04ae, B:244:0x04b8, B:117:0x0282, B:48:0x00b9), top: B:446:0x00b9 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x017a  */
    /* JADX WARN: Code duplicated, block: B:78:0x017c A[Catch: all -> 0x00e5, TRY_ENTER, TryCatch #2 {all -> 0x00e5, blocks: (B:51:0x00c6, B:59:0x0107, B:61:0x010b, B:68:0x013a, B:78:0x017c, B:80:0x0180, B:123:0x0295, B:128:0x02c9, B:133:0x02d9, B:138:0x02e9, B:143:0x02fd, B:150:0x031f, B:152:0x0323, B:158:0x0337, B:163:0x034b, B:168:0x035b, B:173:0x036b, B:178:0x037b, B:183:0x038b, B:190:0x03c9, B:192:0x03cd, B:197:0x03df, B:202:0x03f2, B:207:0x0401, B:212:0x0414, B:220:0x0440, B:222:0x0444, B:227:0x046e, B:232:0x047d, B:237:0x04a2, B:239:0x04a6), top: B:442:0x00c6 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x0187  */
    /* JADX WARN: Code duplicated, block: B:86:0x01cc A[Catch: all -> 0x01e3, TryCatch #1 {all -> 0x01e3, blocks: (B:84:0x01c4, B:86:0x01cc, B:88:0x01d0), top: B:440:0x01c4 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x01d0 A[Catch: all -> 0x01e3, TRY_LEAVE, TryCatch #1 {all -> 0x01e3, blocks: (B:84:0x01c4, B:86:0x01cc, B:88:0x01d0), top: B:440:0x01c4 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x01e0  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v6 */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) throws Throwable {
        Throwable th;
        jc00 jc00Var;
        ec00 ec00Var;
        i8h i8hVar;
        jc00 jc00Var2;
        long j;
        b5i b5iVar;
        Long l;
        Object objP;
        long j2;
        i8h i8hVar2;
        Throwable thB;
        ec00.l metadata;
        long jC;
        Long lF;
        ec00.k location;
        Long lF2;
        long jG;
        Double latitude;
        double dDoubleValue;
        Double longitude;
        long jLongValue;
        ec00.k location2;
        Long lF3;
        Object objP2;
        Long lF4;
        ec00.g defaultActivityStats;
        Double rating;
        ec00.g defaultActivityStats2;
        Integer difficulty;
        ec00.u trailGeoStats;
        Double length;
        ec00.s routeType;
        String uid;
        ec00.r ratingsBreakdown;
        Long lF5;
        Integer oneStar;
        long jIntValue;
        Integer twoStar;
        long jIntValue2;
        Integer threeStar;
        long jIntValue3;
        Integer fourStar;
        long jIntValue4;
        Integer fiveStar;
        long jIntValue5;
        Double popularity;
        double dDoubleValue2;
        ec00.t trailCounts;
        Long lF6;
        long jG2;
        Integer completedCount;
        int iIntValue;
        Integer photoCount;
        int iIntValue2;
        Integer reviewCount;
        int iIntValue3;
        Integer trackCount;
        int iIntValue4;
        Long lF7;
        Boolean lowCellService;
        boolean zBooleanValue;
        Boolean hasVisitations;
        boolean zBooleanValue2;
        Long lF8;
        ec00.l metadata2;
        String created;
        int i;
        String status;
        String updated;
        Object objP3;
        za8 za8Var;
        ab8 ab8Var;
        wa8 wa8Var;
        va8 va8Var;
        ta8 ta8Var;
        ya8 ya8Var;
        ec00.i defaultPhoto;
        Long lF9;
        long jG3;
        Long id;
        Long lF10;
        String str;
        String description;
        String photoHash;
        oa8 oa8Var;
        la8 la8Var;
        na8 na8Var;
        ic00 ic00Var = this.m;
        ofy ofyVar = ic00Var.l;
        dc8 dc8Var = ic00Var.o;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.k;
        ?? r13 = 1;
        jc00 jc00Var3 = this.l;
        try {
            if (z) {
                if (!z) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j = this.j;
                i8hVar = this.i;
                ec00Var = this.h;
                try {
                    hzg.W(obj);
                    jc00Var2 = jc00Var3;
                    try {
                        objP = Unit.a;
                        ect ectVar = gct.c;
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            ect ectVar2 = gct.c;
                            objP = hzg.p(th);
                        } catch (Throwable th3) {
                            th = th3;
                            r13 = jc00Var2;
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                    jc00Var2 = jc00Var3;
                    ect ectVar3 = gct.c;
                    objP = hzg.p(th);
                    j2 = j;
                    i8hVar2 = i8hVar;
                    thB = gct.b(objP);
                    if (thB != null) {
                        try {
                            tfj.h(ofyVar.a(), "TrailPageApiModelToDatabaseContentWriter", "Skipping default map download migration for trailId=" + j2 + ".", thB, null, null, 24);
                        } catch (Throwable th5) {
                            th = th5;
                            jc00Var = jc00Var2;
                        }
                    }
                    metadata = ec00Var.getMetadata();
                    if (metadata == null) {
                        throw new IllegalStateException(c5q.E("Expiration").toString());
                    }
                    jC = hyg.c(metadata.getCreated());
                    long jC2 = hyg.c(metadata.getUpdated());
                    if (i8hVar2 != null) {
                        lF = null;
                    } else {
                        lF = null;
                    }
                    jC = dc8Var.O(new na8(c5q.G(lF), o41.f(jC), o41.f(jC2), null));
                    location = ec00Var.getLocation();
                    if (location == null) {
                        throw new IllegalStateException(c5q.E("Coordinates").toString());
                    }
                    if (i8hVar2 != null) {
                        lF2 = o41.f(i8hVar2.i.a);
                    } else {
                        lF2 = null;
                    }
                    jG = c5q.G(lF2);
                    latitude = location.getLatitude();
                    if (latitude == null) {
                        throw new IllegalStateException(c5q.D("Coordinates", "Latitude").toString());
                    }
                    dDoubleValue = latitude.doubleValue();
                    longitude = location.getLongitude();
                    if (longitude == null) {
                        throw new IllegalStateException(c5q.D("Coordinates", "Longitude").toString());
                    }
                    jLongValue = ((Number) dc8Var.N(new ma8(jG, dDoubleValue, longitude.doubleValue())).get(0)).longValue();
                    location2 = ec00Var.getLocation();
                    if (location2 == null) {
                        throw new IllegalStateException(c5q.E(HttpHeaders.Names.LOCATION).toString());
                    }
                    if (i8hVar2 != null) {
                        lF3 = null;
                    } else {
                        lF3 = null;
                    }
                    long jLongValue2 = ((Number) dc8Var.M(new la8(c5q.G(lF3), jLongValue, location2.getCityId(), location2.getCityName(), location2.getCountryId(), location2.getCountryName(), location2.getRegion(), location2.getRegionName(), location2.getPostalCode(), "", "")).get(0)).longValue();
                    try {
                        defaultPhoto = ec00Var.getDefaultPhoto();
                        try {
                            if (defaultPhoto == null) {
                                throw new IllegalStateException(c5q.E("ProfilePhoto").toString());
                            }
                            lF9 = i8hVar2 == null ? null : null;
                            jG3 = c5q.G(lF9);
                            id = defaultPhoto.getId();
                            if (id == null) {
                                throw new IllegalStateException(c5q.D("ProfilePhoto", "Canonical Photo Id").toString());
                            }
                            lF10 = o41.f(id.longValue());
                            str = defaultPhoto.getIo.ktor.http.LinkHeader.Parameters.Title java.lang.String();
                            if (str == null) {
                                throw new IllegalStateException(c5q.D("ProfilePhoto", "Title").toString());
                            }
                            description = defaultPhoto.getDescription();
                            if (description == null) {
                                throw new IllegalStateException(c5q.D("ProfilePhoto", "Description").toString());
                            }
                            photoHash = defaultPhoto.getPhotoHash();
                            if (photoHash == null) {
                                throw new IllegalStateException(c5q.D("ProfilePhoto", "Hash").toString());
                            }
                            objP2 = o41.f(((Number) ((List) khg.x0(dc8Var.a, false, true, new yb8((Object) dc8Var, (Object) new oa8[]{new oa8(jG3, lF10, str, description, photoHash)}, (byte) 1))).get(0)).longValue());
                            if (objP2 instanceof fct) {
                                objP2 = null;
                            }
                            Long l2 = (Long) objP2;
                            if (i8hVar2 != null) {
                                lF4 = o41.f(i8hVar2.a.a);
                            } else {
                                lF4 = null;
                            }
                            long jG4 = c5q.G(lF4);
                            Long lF11 = o41.f(jC);
                            Long lF12 = o41.f(ec00Var.getVerifiedMapId());
                            String name = ec00Var.getName();
                            String nameWithoutTags = ec00Var.getNameWithoutTags();
                            String overview = ec00Var.getOverview();
                            String description2 = ec00Var.getDescription();
                            String descriptionHtml = ec00Var.getDescriptionHtml();
                            defaultActivityStats = ec00Var.getDefaultActivityStats();
                            if (defaultActivityStats != null) {
                                rating = defaultActivityStats.getRating();
                            } else {
                                rating = null;
                            }
                            String strValueOf = String.valueOf(rating);
                            defaultActivityStats2 = ec00Var.getDefaultActivityStats();
                            if (defaultActivityStats2 != null) {
                                difficulty = defaultActivityStats2.getDifficulty();
                            } else {
                                difficulty = null;
                            }
                            String strValueOf2 = String.valueOf(difficulty);
                            trailGeoStats = ec00Var.getTrailGeoStats();
                            if (trailGeoStats != null) {
                                length = trailGeoStats.getLength();
                            } else {
                                length = null;
                            }
                            String strValueOf3 = String.valueOf(length);
                            String slug = ec00Var.getSlug();
                            routeType = ec00Var.getRouteType();
                            if (routeType != null) {
                                uid = routeType.getUid();
                            } else {
                                uid = null;
                            }
                            qa8 qa8Var = new qa8(jG4, j2, lF11, jLongValue, l2, lF12, null, null, name, nameWithoutTags, overview, description2, descriptionHtml, strValueOf, strValueOf2, strValueOf3, slug, uid);
                            ratingsBreakdown = ec00Var.getRatingsBreakdown();
                            if (ratingsBreakdown != null) {
                                throw new IllegalStateException(c5q.E("RatingsBreakdown").toString());
                            }
                            if (i8hVar2 != null) {
                                lF5 = null;
                            } else {
                                lF5 = null;
                            }
                            long jG5 = c5q.G(lF5);
                            oneStar = ratingsBreakdown.getOneStar();
                            if (oneStar != null) {
                                jIntValue = oneStar.intValue();
                            } else {
                                jIntValue = 0;
                            }
                            twoStar = ratingsBreakdown.getTwoStar();
                            if (twoStar != null) {
                                jIntValue2 = twoStar.intValue();
                            } else {
                                jIntValue2 = 0;
                            }
                            threeStar = ratingsBreakdown.getThreeStar();
                            if (threeStar != null) {
                                jIntValue3 = threeStar.intValue();
                            } else {
                                jIntValue3 = 0;
                            }
                            fourStar = ratingsBreakdown.getFourStar();
                            if (fourStar != null) {
                                jIntValue4 = fourStar.intValue();
                            } else {
                                jIntValue4 = 0;
                            }
                            fiveStar = ratingsBreakdown.getFiveStar();
                            if (fiveStar != null) {
                                jIntValue5 = fiveStar.intValue();
                            } else {
                                jIntValue5 = 0;
                            }
                            popularity = ec00Var.getPopularity();
                            if (popularity != null) {
                                dDoubleValue2 = popularity.doubleValue();
                            } else {
                                dDoubleValue2 = 0.0d;
                            }
                            ((Number) ((List) khg.x0(dc8Var.a, false, true, new ob8(dc8Var, new ya8[]{new ya8(dDoubleValue2, jG5, j2, jIntValue, jIntValue2, jIntValue3, jIntValue4, jIntValue5)}, (byte) 24))).get(0)).longValue();
                            trailCounts = ec00Var.getTrailCounts();
                            if (trailCounts != null) {
                                if (i8hVar2 != null) {
                                    lF6 = null;
                                } else {
                                    lF6 = null;
                                }
                                jG2 = c5q.G(lF6);
                                completedCount = trailCounts.getCompletedCount();
                                if (completedCount != null) {
                                    iIntValue = completedCount.intValue();
                                } else {
                                    iIntValue = 0;
                                }
                                photoCount = trailCounts.getPhotoCount();
                                if (photoCount != null) {
                                    iIntValue2 = photoCount.intValue();
                                } else {
                                    iIntValue2 = 0;
                                }
                                reviewCount = trailCounts.getReviewCount();
                                if (reviewCount != null) {
                                    iIntValue3 = reviewCount.intValue();
                                } else {
                                    iIntValue3 = 0;
                                }
                                trackCount = trailCounts.getTrackCount();
                                if (trackCount != null) {
                                    iIntValue4 = trackCount.intValue();
                                } else {
                                    iIntValue4 = 0;
                                }
                                if (((List) khg.x0(dc8Var.a, false, true, new ob8(dc8Var, new ta8[]{new ta8(jG2, iIntValue, iIntValue2, iIntValue3, j2, iIntValue4)}, (byte) 28))) != null) {
                                    if (i8hVar2 != null) {
                                        lF7 = null;
                                    } else {
                                        lF7 = null;
                                    }
                                    long jG6 = c5q.G(lF7);
                                    String descriptionWithoutAlerts = ec00Var.getDescriptionWithoutAlerts();
                                    String gettingThere = ec00Var.getGettingThere();
                                    String parkingFacilities = ec00Var.getParkingFacilities();
                                    String contactInfo = ec00Var.getContactInfo();
                                    String tips = ec00Var.getTips();
                                    String accessibilityPlainText = ec00Var.getAccessibilityPlainText();
                                    lowCellService = ec00Var.getLowCellService();
                                    if (lowCellService != null) {
                                        zBooleanValue = lowCellService.booleanValue();
                                    } else {
                                        zBooleanValue = false;
                                    }
                                    hasVisitations = ec00Var.getHasVisitations();
                                    if (hasVisitations != null) {
                                        zBooleanValue2 = hasVisitations.booleanValue();
                                    } else {
                                        zBooleanValue2 = false;
                                    }
                                    if (i8hVar2 != null) {
                                        lF8 = null;
                                    } else {
                                        lF8 = null;
                                    }
                                    long jG7 = c5q.G(lF8);
                                    metadata2 = ec00Var.getMetadata();
                                    if (metadata2 != null) {
                                    }
                                    throw new IllegalStateException(c5q.D("MetaData", "CreatedAt").toString());
                                }
                            }
                            throw new IllegalStateException(c5q.E("TrailCounts").toString());
                        } catch (Throwable th6) {
                            th = th6;
                            ect ectVar4 = gct.c;
                            objP2 = hzg.p(th);
                        }
                    } catch (Throwable th7) {
                        th = th7;
                        jC = jC;
                    }
                    ect ectVar5 = gct.c;
                    objP2 = hzg.p(th);
                    if (objP2 instanceof fct) {
                        objP2 = null;
                    }
                    Long l3 = (Long) objP2;
                    if (i8hVar2 != null) {
                        lF4 = o41.f(i8hVar2.a.a);
                    } else {
                        lF4 = null;
                    }
                    long jG8 = c5q.G(lF4);
                    Long lF13 = o41.f(jC);
                    Long lF14 = o41.f(ec00Var.getVerifiedMapId());
                    String name2 = ec00Var.getName();
                    String nameWithoutTags2 = ec00Var.getNameWithoutTags();
                    String overview2 = ec00Var.getOverview();
                    String description3 = ec00Var.getDescription();
                    String descriptionHtml2 = ec00Var.getDescriptionHtml();
                    defaultActivityStats = ec00Var.getDefaultActivityStats();
                    if (defaultActivityStats != null) {
                        rating = defaultActivityStats.getRating();
                    } else {
                        rating = null;
                    }
                    String strValueOf4 = String.valueOf(rating);
                    defaultActivityStats2 = ec00Var.getDefaultActivityStats();
                    if (defaultActivityStats2 != null) {
                        difficulty = defaultActivityStats2.getDifficulty();
                    } else {
                        difficulty = null;
                    }
                    String strValueOf5 = String.valueOf(difficulty);
                    trailGeoStats = ec00Var.getTrailGeoStats();
                    if (trailGeoStats != null) {
                        length = trailGeoStats.getLength();
                    } else {
                        length = null;
                    }
                    String strValueOf6 = String.valueOf(length);
                    String slug2 = ec00Var.getSlug();
                    routeType = ec00Var.getRouteType();
                    if (routeType != null) {
                        uid = routeType.getUid();
                    } else {
                        uid = null;
                    }
                    qa8 qa8Var2 = new qa8(jG8, j2, lF13, jLongValue, l3, lF14, null, null, name2, nameWithoutTags2, overview2, description3, descriptionHtml2, strValueOf4, strValueOf5, strValueOf6, slug2, uid);
                    ratingsBreakdown = ec00Var.getRatingsBreakdown();
                    if (ratingsBreakdown != null) {
                        throw new IllegalStateException(c5q.E("RatingsBreakdown").toString());
                    }
                    if (i8hVar2 != null) {
                        lF5 = null;
                    } else {
                        lF5 = null;
                    }
                    long jG9 = c5q.G(lF5);
                    oneStar = ratingsBreakdown.getOneStar();
                    if (oneStar != null) {
                        jIntValue = oneStar.intValue();
                    } else {
                        jIntValue = 0;
                    }
                    twoStar = ratingsBreakdown.getTwoStar();
                    if (twoStar != null) {
                        jIntValue2 = twoStar.intValue();
                    } else {
                        jIntValue2 = 0;
                    }
                    threeStar = ratingsBreakdown.getThreeStar();
                    if (threeStar != null) {
                        jIntValue3 = threeStar.intValue();
                    } else {
                        jIntValue3 = 0;
                    }
                    fourStar = ratingsBreakdown.getFourStar();
                    if (fourStar != null) {
                        jIntValue4 = fourStar.intValue();
                    } else {
                        jIntValue4 = 0;
                    }
                    fiveStar = ratingsBreakdown.getFiveStar();
                    if (fiveStar != null) {
                        jIntValue5 = fiveStar.intValue();
                    } else {
                        jIntValue5 = 0;
                    }
                    popularity = ec00Var.getPopularity();
                    if (popularity != null) {
                        dDoubleValue2 = popularity.doubleValue();
                    } else {
                        dDoubleValue2 = 0.0d;
                    }
                    ((Number) ((List) khg.x0(dc8Var.a, false, true, new ob8(dc8Var, new ya8[]{new ya8(dDoubleValue2, jG9, j2, jIntValue, jIntValue2, jIntValue3, jIntValue4, jIntValue5)}, (byte) 24))).get(0)).longValue();
                    trailCounts = ec00Var.getTrailCounts();
                    if (trailCounts != null) {
                        if (i8hVar2 != null) {
                            lF6 = null;
                        } else {
                            lF6 = null;
                        }
                        jG2 = c5q.G(lF6);
                        completedCount = trailCounts.getCompletedCount();
                        if (completedCount != null) {
                            iIntValue = completedCount.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        photoCount = trailCounts.getPhotoCount();
                        if (photoCount != null) {
                            iIntValue2 = photoCount.intValue();
                        } else {
                            iIntValue2 = 0;
                        }
                        reviewCount = trailCounts.getReviewCount();
                        if (reviewCount != null) {
                            iIntValue3 = reviewCount.intValue();
                        } else {
                            iIntValue3 = 0;
                        }
                        trackCount = trailCounts.getTrackCount();
                        if (trackCount != null) {
                            iIntValue4 = trackCount.intValue();
                        } else {
                            iIntValue4 = 0;
                        }
                        if (((List) khg.x0(dc8Var.a, false, true, new ob8(dc8Var, new ta8[]{new ta8(jG2, iIntValue, iIntValue2, iIntValue3, j2, iIntValue4)}, (byte) 28))) != null) {
                            if (i8hVar2 != null) {
                                lF7 = null;
                            } else {
                                lF7 = null;
                            }
                            long jG10 = c5q.G(lF7);
                            String descriptionWithoutAlerts2 = ec00Var.getDescriptionWithoutAlerts();
                            String gettingThere2 = ec00Var.getGettingThere();
                            String parkingFacilities2 = ec00Var.getParkingFacilities();
                            String contactInfo2 = ec00Var.getContactInfo();
                            String tips2 = ec00Var.getTips();
                            String accessibilityPlainText2 = ec00Var.getAccessibilityPlainText();
                            lowCellService = ec00Var.getLowCellService();
                            if (lowCellService != null) {
                                zBooleanValue = lowCellService.booleanValue();
                            } else {
                                zBooleanValue = false;
                            }
                            hasVisitations = ec00Var.getHasVisitations();
                            if (hasVisitations != null) {
                                zBooleanValue2 = hasVisitations.booleanValue();
                            } else {
                                zBooleanValue2 = false;
                            }
                            if (i8hVar2 != null) {
                                lF8 = null;
                            } else {
                                lF8 = null;
                            }
                            long jG11 = c5q.G(lF8);
                            metadata2 = ec00Var.getMetadata();
                            if (metadata2 != null) {
                            }
                            throw new IllegalStateException(c5q.D("MetaData", "CreatedAt").toString());
                        }
                    }
                    throw new IllegalStateException(c5q.E("TrailCounts").toString());
                }
                j2 = j;
                i8hVar2 = i8hVar;
                thB = gct.b(objP);
                if (thB != null) {
                    tfj.h(ofyVar.a(), "TrailPageApiModelToDatabaseContentWriter", "Skipping default map download migration for trailId=" + j2 + ".", thB, null, null, 24);
                }
                metadata = ec00Var.getMetadata();
                if (metadata == null) {
                    throw new IllegalStateException(c5q.E("Expiration").toString());
                }
                jC = hyg.c(metadata.getCreated());
                long jC3 = hyg.c(metadata.getUpdated());
                if (i8hVar2 != null || (na8Var = i8hVar2.b) == null) {
                    lF = null;
                } else {
                    lF = o41.f(na8Var.a);
                }
                jC = dc8Var.O(new na8(c5q.G(lF), o41.f(jC), o41.f(jC3), null));
                location = ec00Var.getLocation();
                if (location == null) {
                    throw new IllegalStateException(c5q.E("Coordinates").toString());
                }
                if (i8hVar2 != null) {
                    lF2 = o41.f(i8hVar2.i.a);
                } else {
                    lF2 = null;
                }
                jG = c5q.G(lF2);
                latitude = location.getLatitude();
                if (latitude == null) {
                    throw new IllegalStateException(c5q.D("Coordinates", "Latitude").toString());
                }
                dDoubleValue = latitude.doubleValue();
                longitude = location.getLongitude();
                if (longitude == null) {
                    throw new IllegalStateException(c5q.D("Coordinates", "Longitude").toString());
                }
                jLongValue = ((Number) dc8Var.N(new ma8(jG, dDoubleValue, longitude.doubleValue())).get(0)).longValue();
                location2 = ec00Var.getLocation();
                if (location2 == null) {
                    throw new IllegalStateException(c5q.E(HttpHeaders.Names.LOCATION).toString());
                }
                if (i8hVar2 != null || (la8Var = i8hVar2.j) == null) {
                    lF3 = null;
                } else {
                    lF3 = o41.f(la8Var.a);
                }
                long jLongValue3 = ((Number) dc8Var.M(new la8(c5q.G(lF3), jLongValue, location2.getCityId(), location2.getCityName(), location2.getCountryId(), location2.getCountryName(), location2.getRegion(), location2.getRegionName(), location2.getPostalCode(), "", "")).get(0)).longValue();
                defaultPhoto = ec00Var.getDefaultPhoto();
                if (defaultPhoto == null) {
                    throw new IllegalStateException(c5q.E("ProfilePhoto").toString());
                }
                if (i8hVar2 == null && (oa8Var = i8hVar2.d) != null) {
                    lF9 = o41.f(oa8Var.a);
                }
                jG3 = c5q.G(lF9);
                id = defaultPhoto.getId();
                if (id == null) {
                    throw new IllegalStateException(c5q.D("ProfilePhoto", "Canonical Photo Id").toString());
                }
                lF10 = o41.f(id.longValue());
                str = defaultPhoto.getIo.ktor.http.LinkHeader.Parameters.Title java.lang.String();
                if (str == null) {
                    throw new IllegalStateException(c5q.D("ProfilePhoto", "Title").toString());
                }
                description = defaultPhoto.getDescription();
                if (description == null) {
                    throw new IllegalStateException(c5q.D("ProfilePhoto", "Description").toString());
                }
                photoHash = defaultPhoto.getPhotoHash();
                if (photoHash == null) {
                    throw new IllegalStateException(c5q.D("ProfilePhoto", "Hash").toString());
                }
                objP2 = o41.f(((Number) ((List) khg.x0(dc8Var.a, false, true, new yb8((Object) dc8Var, (Object) new oa8[]{new oa8(jG3, lF10, str, description, photoHash)}, (byte) 1))).get(0)).longValue());
                if (objP2 instanceof fct) {
                    objP2 = null;
                }
                Long l4 = (Long) objP2;
                if (i8hVar2 != null) {
                    lF4 = o41.f(i8hVar2.a.a);
                } else {
                    lF4 = null;
                }
                long jG12 = c5q.G(lF4);
                Long lF15 = o41.f(jC);
                Long lF16 = o41.f(ec00Var.getVerifiedMapId());
                String name3 = ec00Var.getName();
                String nameWithoutTags3 = ec00Var.getNameWithoutTags();
                String overview3 = ec00Var.getOverview();
                String description4 = ec00Var.getDescription();
                String descriptionHtml3 = ec00Var.getDescriptionHtml();
                defaultActivityStats = ec00Var.getDefaultActivityStats();
                if (defaultActivityStats != null) {
                    rating = defaultActivityStats.getRating();
                } else {
                    rating = null;
                }
                String strValueOf7 = String.valueOf(rating);
                defaultActivityStats2 = ec00Var.getDefaultActivityStats();
                if (defaultActivityStats2 != null) {
                    difficulty = defaultActivityStats2.getDifficulty();
                } else {
                    difficulty = null;
                }
                String strValueOf8 = String.valueOf(difficulty);
                trailGeoStats = ec00Var.getTrailGeoStats();
                if (trailGeoStats != null) {
                    length = trailGeoStats.getLength();
                } else {
                    length = null;
                }
                String strValueOf9 = String.valueOf(length);
                String slug3 = ec00Var.getSlug();
                routeType = ec00Var.getRouteType();
                if (routeType != null) {
                    uid = routeType.getUid();
                } else {
                    uid = null;
                }
                qa8 qa8Var3 = new qa8(jG12, j2, lF15, jLongValue, l4, lF16, null, null, name3, nameWithoutTags3, overview3, description4, descriptionHtml3, strValueOf7, strValueOf8, strValueOf9, slug3, uid);
                ratingsBreakdown = ec00Var.getRatingsBreakdown();
                if (ratingsBreakdown != null) {
                    throw new IllegalStateException(c5q.E("RatingsBreakdown").toString());
                }
                if (i8hVar2 != null || (ya8Var = i8hVar2.f) == null) {
                    lF5 = null;
                } else {
                    lF5 = o41.f(ya8Var.a);
                }
                long jG13 = c5q.G(lF5);
                oneStar = ratingsBreakdown.getOneStar();
                if (oneStar != null) {
                    jIntValue = oneStar.intValue();
                } else {
                    jIntValue = 0;
                }
                twoStar = ratingsBreakdown.getTwoStar();
                if (twoStar != null) {
                    jIntValue2 = twoStar.intValue();
                } else {
                    jIntValue2 = 0;
                }
                threeStar = ratingsBreakdown.getThreeStar();
                if (threeStar != null) {
                    jIntValue3 = threeStar.intValue();
                } else {
                    jIntValue3 = 0;
                }
                fourStar = ratingsBreakdown.getFourStar();
                if (fourStar != null) {
                    jIntValue4 = fourStar.intValue();
                } else {
                    jIntValue4 = 0;
                }
                fiveStar = ratingsBreakdown.getFiveStar();
                if (fiveStar != null) {
                    jIntValue5 = fiveStar.intValue();
                } else {
                    jIntValue5 = 0;
                }
                popularity = ec00Var.getPopularity();
                if (popularity != null) {
                    dDoubleValue2 = popularity.doubleValue();
                } else {
                    dDoubleValue2 = 0.0d;
                }
                ((Number) ((List) khg.x0(dc8Var.a, false, true, new ob8(dc8Var, new ya8[]{new ya8(dDoubleValue2, jG13, j2, jIntValue, jIntValue2, jIntValue3, jIntValue4, jIntValue5)}, (byte) 24))).get(0)).longValue();
                trailCounts = ec00Var.getTrailCounts();
                if (trailCounts != null) {
                    if (i8hVar2 != null || (ta8Var = i8hVar2.k) == null) {
                        lF6 = null;
                    } else {
                        lF6 = o41.f(ta8Var.a);
                    }
                    jG2 = c5q.G(lF6);
                    completedCount = trailCounts.getCompletedCount();
                    if (completedCount != null) {
                        iIntValue = completedCount.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    photoCount = trailCounts.getPhotoCount();
                    if (photoCount != null) {
                        iIntValue2 = photoCount.intValue();
                    } else {
                        iIntValue2 = 0;
                    }
                    reviewCount = trailCounts.getReviewCount();
                    if (reviewCount != null) {
                        iIntValue3 = reviewCount.intValue();
                    } else {
                        iIntValue3 = 0;
                    }
                    trackCount = trailCounts.getTrackCount();
                    if (trackCount != null) {
                        iIntValue4 = trackCount.intValue();
                    } else {
                        iIntValue4 = 0;
                    }
                    if (((List) khg.x0(dc8Var.a, false, true, new ob8(dc8Var, new ta8[]{new ta8(jG2, iIntValue, iIntValue2, iIntValue3, j2, iIntValue4)}, (byte) 28))) != null) {
                        if (i8hVar2 != null || (va8Var = i8hVar2.l) == null) {
                            lF7 = null;
                        } else {
                            lF7 = o41.f(va8Var.a);
                        }
                        long jG14 = c5q.G(lF7);
                        String descriptionWithoutAlerts3 = ec00Var.getDescriptionWithoutAlerts();
                        String gettingThere3 = ec00Var.getGettingThere();
                        String parkingFacilities3 = ec00Var.getParkingFacilities();
                        String contactInfo3 = ec00Var.getContactInfo();
                        String tips3 = ec00Var.getTips();
                        String accessibilityPlainText3 = ec00Var.getAccessibilityPlainText();
                        lowCellService = ec00Var.getLowCellService();
                        if (lowCellService != null) {
                            zBooleanValue = lowCellService.booleanValue();
                        } else {
                            zBooleanValue = false;
                        }
                        hasVisitations = ec00Var.getHasVisitations();
                        if (hasVisitations != null) {
                            zBooleanValue2 = hasVisitations.booleanValue();
                        } else {
                            zBooleanValue2 = false;
                        }
                        if (i8hVar2 != null || (wa8Var = i8hVar2.m) == null) {
                            lF8 = null;
                        } else {
                            lF8 = o41.f(wa8Var.a);
                        }
                        long jG15 = c5q.G(lF8);
                        metadata2 = ec00Var.getMetadata();
                        if (metadata2 != null || (created = metadata2.getCreated()) == null) {
                            throw new IllegalStateException(c5q.D("MetaData", "CreatedAt").toString());
                        }
                        jc00 jc00Var4 = jc00Var2;
                        try {
                            byte b = jc00Var4.b.a;
                            if (i8hVar2 != null) {
                                try {
                                    wa8 wa8Var2 = i8hVar2.m;
                                    if (wa8Var2 != null) {
                                        i = wa8Var2.c;
                                    } else {
                                        i = 0;
                                    }
                                } catch (Throwable th8) {
                                    th = th8;
                                    jc00Var = jc00Var4;
                                }
                            } else {
                                i = 0;
                            }
                            int iA = ixr.a(b, i);
                            Boolean hideReviewSummary = ec00Var.getHideReviewSummary();
                            boolean zBooleanValue3 = hideReviewSummary != null ? hideReviewSummary.booleanValue() : false;
                            String strA = hyg.a();
                            ec00.l metadata3 = ec00Var.getMetadata();
                            if (metadata3 == null || (status = metadata3.getStatus()) == null) {
                                throw new IllegalStateException(c5q.D("MetaData", "Status").toString());
                            }
                            ec00.l metadata4 = ec00Var.getMetadata();
                            if (metadata4 == null || (updated = metadata4.getUpdated()) == null) {
                                throw new IllegalStateException(c5q.D("MetaData", "UpdatedAt").toString());
                            }
                            ec00.u trailGeoStats2 = ec00Var.getTrailGeoStats();
                            if (trailGeoStats2 != null) {
                                long jG16 = c5q.G((i8hVar2 == null || (ab8Var = i8hVar2.o) == null) ? null : o41.f(ab8Var.a));
                                ec00.u.a averageTimeToComplete = trailGeoStats2.getAverageTimeToComplete();
                                String value = averageTimeToComplete != null ? averageTimeToComplete.getValue() : null;
                                ec00.u.a averageTimeToComplete2 = trailGeoStats2.getAverageTimeToComplete();
                                String unit = averageTimeToComplete2 != null ? averageTimeToComplete2.getUnit() : null;
                                Double durationMinutes = trailGeoStats2.getDurationMinutes();
                                Double elevationGain = trailGeoStats2.getElevationGain();
                                if (elevationGain == null) {
                                    throw new IllegalStateException(c5q.D("GeoStats", "ElevationGain").toString());
                                }
                                double dDoubleValue3 = elevationGain.doubleValue();
                                Double elevationMax = trailGeoStats2.getElevationMax();
                                if (elevationMax == null) {
                                    throw new IllegalStateException(c5q.D("GeoStats", "ElevationMax").toString());
                                }
                                double dDoubleValue4 = elevationMax.doubleValue();
                                Double elevationStart = trailGeoStats2.getElevationStart();
                                if (elevationStart == null) {
                                    throw new IllegalStateException(c5q.D("GeoStats", "ElevationStart").toString());
                                }
                                double dDoubleValue5 = elevationStart.doubleValue();
                                Double length2 = trailGeoStats2.getLength();
                                if (length2 == null) {
                                    throw new IllegalStateException(c5q.D("GeoStats", "Length").toString());
                                }
                                if (((List) khg.x0(dc8Var.a, false, true, new ob8(dc8Var, new ab8[]{new ab8(jG16, j2, length2.doubleValue(), dDoubleValue5, dDoubleValue4, dDoubleValue3, durationMinutes, value, unit)}, (byte) 25))) != null) {
                                    ec00.g defaultActivityStats3 = ec00Var.getDefaultActivityStats();
                                    if (defaultActivityStats3 != null) {
                                        long jG17 = c5q.G((i8hVar2 == null || (za8Var = i8hVar2.n) == null) ? null : o41.f(za8Var.a));
                                        Integer difficulty2 = defaultActivityStats3.getDifficulty();
                                        int iIntValue5 = difficulty2 != null ? difficulty2.intValue() : 0;
                                        Integer duration = defaultActivityStats3.getDuration();
                                        double dIntValue = duration != null ? duration.intValue() : 0.0d;
                                        Integer seasonStart = defaultActivityStats3.getSeasonStart();
                                        int iIntValue6 = seasonStart != null ? seasonStart.intValue() : 0;
                                        Integer seasonEnd = defaultActivityStats3.getSeasonEnd();
                                        int iIntValue7 = seasonEnd != null ? seasonEnd.intValue() : 0;
                                        Double rating2 = defaultActivityStats3.getRating();
                                        double dDoubleValue6 = rating2 != null ? rating2.doubleValue() : 0.0d;
                                        Integer visitorUsage = defaultActivityStats3.getVisitorUsage();
                                        za8 za8Var2 = new za8(jG17, -1L, j2, dIntValue, dDoubleValue6, iIntValue5, iIntValue6, iIntValue7, visitorUsage != null ? visitorUsage.intValue() : 0);
                                        long j3 = j2;
                                        if (dc8Var.Q(za8Var2) != null) {
                                            List alerts = ec00Var.getAlerts();
                                            if (alerts != null) {
                                                dc8Var.F(j3);
                                                List<ec00.a> list = alerts;
                                                ArrayList arrayList = new ArrayList(jz4.q(10, list));
                                                for (ec00.a aVar : list) {
                                                    Integer id2 = aVar.getId();
                                                    if (id2 == null) {
                                                        throw new IllegalStateException(c5q.D("TrailAlerts", "Alert.id").toString());
                                                    }
                                                    int iIntValue8 = id2.intValue();
                                                    String str2 = aVar.getIo.ktor.http.LinkHeader.Parameters.Type java.lang.String();
                                                    if (str2 == null) {
                                                        throw new IllegalStateException(c5q.D("TrailAlerts", "Alert.type").toString());
                                                    }
                                                    Long objectId = aVar.getObjectId();
                                                    Long creatorId = aVar.getCreatorId();
                                                    String status2 = aVar.getStatus();
                                                    String str3 = status2 == null ? "" : status2;
                                                    String str4 = aVar.getIo.ktor.http.LinkHeader.Parameters.Title java.lang.String();
                                                    String str5 = str4 == null ? "" : str4;
                                                    String shortName = aVar.getShortName();
                                                    String str6 = shortName == null ? "" : shortName;
                                                    String content = aVar.getContent();
                                                    String str7 = content == null ? "" : content;
                                                    String alertType = aVar.getAlertType();
                                                    long j4 = j3;
                                                    j3 = j4;
                                                    arrayList.add(new ra8(j4, iIntValue8, str2, objectId, creatorId, str3, str5, str6, str7, alertType == null ? "" : alertType, aVar.getApplyToNewTrails(), aVar.getApplyToAreaPage(), aVar.getStartDate(), aVar.getEndDate(), aVar.getRecursAnnually(), aVar.getUpdatedAt(), aVar.getLastUpdatedBy(), aVar.getSource()));
                                                }
                                                dc8Var.P(arrayList);
                                                Unit unit2 = Unit.a;
                                            }
                                            try {
                                                ect ectVar6 = gct.c;
                                                ic00Var.S(ec00Var, j3);
                                                objP3 = Unit.a;
                                            } catch (Throwable th9) {
                                                ect ectVar7 = gct.c;
                                                objP3 = hzg.p(th9);
                                            }
                                            Throwable thB2 = gct.b(objP3);
                                            if (thB2 != null) {
                                                tfj.h(ofyVar.a(), "TrailPageApiModelToDatabaseContentWriter", "Skipping visitations write for trailId=" + j3 + " due to invalid payload.", thB2, null, null, 24);
                                            }
                                            ic00Var.Q(ec00Var, j3);
                                            ic00Var.R(ec00Var, i8hVar2, jLongValue, jLongValue3, j3);
                                            return o41.f(((Number) ((List) khg.x0(dc8Var.a, false, true, new yb8((Object) dc8Var, (Object) new qa8[]{qa8Var3}, (byte) 0))).get(0)).longValue());
                                        }
                                    }
                                    throw new IllegalStateException(c5q.E("ActivityStats").toString());
                                }
                            }
                            throw new IllegalStateException(c5q.E("GeoStats").toString());
                        } catch (Throwable th10) {
                            th = th10;
                            r13 = jc00Var4;
                            th = th;
                            jc00Var = r13;
                        }
                    }
                }
                throw new IllegalStateException(c5q.E("TrailCounts").toString());
                ect ectVar8 = gct.c;
                objP2 = hzg.p(th);
                if (objP2 instanceof fct) {
                    objP2 = null;
                }
                Long l5 = (Long) objP2;
                if (i8hVar2 != null) {
                    lF4 = o41.f(i8hVar2.a.a);
                } else {
                    lF4 = null;
                }
                long jG18 = c5q.G(lF4);
                Long lF17 = o41.f(jC);
                Long lF18 = o41.f(ec00Var.getVerifiedMapId());
                String name4 = ec00Var.getName();
                String nameWithoutTags4 = ec00Var.getNameWithoutTags();
                String overview4 = ec00Var.getOverview();
                String description5 = ec00Var.getDescription();
                String descriptionHtml4 = ec00Var.getDescriptionHtml();
                defaultActivityStats = ec00Var.getDefaultActivityStats();
                if (defaultActivityStats != null) {
                    rating = defaultActivityStats.getRating();
                } else {
                    rating = null;
                }
                String strValueOf10 = String.valueOf(rating);
                defaultActivityStats2 = ec00Var.getDefaultActivityStats();
                if (defaultActivityStats2 != null) {
                    difficulty = defaultActivityStats2.getDifficulty();
                } else {
                    difficulty = null;
                }
                String strValueOf11 = String.valueOf(difficulty);
                trailGeoStats = ec00Var.getTrailGeoStats();
                if (trailGeoStats != null) {
                    length = trailGeoStats.getLength();
                } else {
                    length = null;
                }
                String strValueOf12 = String.valueOf(length);
                String slug4 = ec00Var.getSlug();
                routeType = ec00Var.getRouteType();
                if (routeType != null) {
                    uid = routeType.getUid();
                } else {
                    uid = null;
                }
                qa8 qa8Var4 = new qa8(jG18, j2, lF17, jLongValue, l5, lF18, null, null, name4, nameWithoutTags4, overview4, description5, descriptionHtml4, strValueOf10, strValueOf11, strValueOf12, slug4, uid);
                ratingsBreakdown = ec00Var.getRatingsBreakdown();
                if (ratingsBreakdown != null) {
                    throw new IllegalStateException(c5q.E("RatingsBreakdown").toString());
                }
                if (i8hVar2 != null) {
                    lF5 = null;
                } else {
                    lF5 = null;
                }
                long jG19 = c5q.G(lF5);
                oneStar = ratingsBreakdown.getOneStar();
                if (oneStar != null) {
                    jIntValue = oneStar.intValue();
                } else {
                    jIntValue = 0;
                }
                twoStar = ratingsBreakdown.getTwoStar();
                if (twoStar != null) {
                    jIntValue2 = twoStar.intValue();
                } else {
                    jIntValue2 = 0;
                }
                threeStar = ratingsBreakdown.getThreeStar();
                if (threeStar != null) {
                    jIntValue3 = threeStar.intValue();
                } else {
                    jIntValue3 = 0;
                }
                fourStar = ratingsBreakdown.getFourStar();
                if (fourStar != null) {
                    jIntValue4 = fourStar.intValue();
                } else {
                    jIntValue4 = 0;
                }
                fiveStar = ratingsBreakdown.getFiveStar();
                if (fiveStar != null) {
                    jIntValue5 = fiveStar.intValue();
                } else {
                    jIntValue5 = 0;
                }
                popularity = ec00Var.getPopularity();
                if (popularity != null) {
                    dDoubleValue2 = popularity.doubleValue();
                } else {
                    dDoubleValue2 = 0.0d;
                }
                ((Number) ((List) khg.x0(dc8Var.a, false, true, new ob8(dc8Var, new ya8[]{new ya8(dDoubleValue2, jG19, j2, jIntValue, jIntValue2, jIntValue3, jIntValue4, jIntValue5)}, (byte) 24))).get(0)).longValue();
                trailCounts = ec00Var.getTrailCounts();
                if (trailCounts != null) {
                    if (i8hVar2 != null) {
                        lF6 = null;
                    } else {
                        lF6 = null;
                    }
                    jG2 = c5q.G(lF6);
                    completedCount = trailCounts.getCompletedCount();
                    if (completedCount != null) {
                        iIntValue = completedCount.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    photoCount = trailCounts.getPhotoCount();
                    if (photoCount != null) {
                        iIntValue2 = photoCount.intValue();
                    } else {
                        iIntValue2 = 0;
                    }
                    reviewCount = trailCounts.getReviewCount();
                    if (reviewCount != null) {
                        iIntValue3 = reviewCount.intValue();
                    } else {
                        iIntValue3 = 0;
                    }
                    trackCount = trailCounts.getTrackCount();
                    if (trackCount != null) {
                        iIntValue4 = trackCount.intValue();
                    } else {
                        iIntValue4 = 0;
                    }
                    if (((List) khg.x0(dc8Var.a, false, true, new ob8(dc8Var, new ta8[]{new ta8(jG2, iIntValue, iIntValue2, iIntValue3, j2, iIntValue4)}, (byte) 28))) != null) {
                        if (i8hVar2 != null) {
                            lF7 = null;
                        } else {
                            lF7 = null;
                        }
                        long jG110 = c5q.G(lF7);
                        String descriptionWithoutAlerts4 = ec00Var.getDescriptionWithoutAlerts();
                        String gettingThere4 = ec00Var.getGettingThere();
                        String parkingFacilities4 = ec00Var.getParkingFacilities();
                        String contactInfo4 = ec00Var.getContactInfo();
                        String tips4 = ec00Var.getTips();
                        String accessibilityPlainText4 = ec00Var.getAccessibilityPlainText();
                        lowCellService = ec00Var.getLowCellService();
                        if (lowCellService != null) {
                            zBooleanValue = lowCellService.booleanValue();
                        } else {
                            zBooleanValue = false;
                        }
                        hasVisitations = ec00Var.getHasVisitations();
                        if (hasVisitations != null) {
                            zBooleanValue2 = hasVisitations.booleanValue();
                        } else {
                            zBooleanValue2 = false;
                        }
                        if (i8hVar2 != null) {
                            lF8 = null;
                        } else {
                            lF8 = null;
                        }
                        long jG111 = c5q.G(lF8);
                        metadata2 = ec00Var.getMetadata();
                        if (metadata2 != null) {
                        }
                        throw new IllegalStateException(c5q.D("MetaData", "CreatedAt").toString());
                    }
                }
                throw new IllegalStateException(c5q.E("TrailCounts").toString());
            }
            hzg.W(obj);
            try {
                ec00Var = jc00Var3.a;
                Long canonicalId = ec00Var.getCanonicalId();
                if (canonicalId == null) {
                    throw new IllegalStateException("Canonical Trail ID is missing.");
                }
                long jLongValue4 = canonicalId.longValue();
                i8hVar = (i8h) CollectionsKt.W(0, dc8Var.L(jLongValue4));
                try {
                    ect ectVar9 = gct.c;
                    ec00.h defaultMap = ec00Var.getDefaultMap();
                    if (defaultMap != null) {
                        try {
                            Object objA = r5i.a(defaultMap);
                            if (objA instanceof fct) {
                                objA = null;
                            }
                            b40 b40Var = (b40) objA;
                            if (b40Var != null && (b5iVar = ic00Var.m) != null) {
                                o41.f(((wng) ((v78) b5iVar).G.get()).b(b40Var));
                            }
                        } catch (Throwable th11) {
                            th = th11;
                            j = jLongValue4;
                            jc00Var2 = jc00Var3;
                            ect ectVar10 = gct.c;
                            objP = hzg.p(th);
                            j2 = j;
                            i8hVar2 = i8hVar;
                            thB = gct.b(objP);
                            if (thB != null) {
                                tfj.h(ofyVar.a(), "TrailPageApiModelToDatabaseContentWriter", "Skipping default map download migration for trailId=" + j2 + ".", thB, null, null, 24);
                            }
                            metadata = ec00Var.getMetadata();
                            if (metadata == null) {
                                throw new IllegalStateException(c5q.E("Expiration").toString());
                            }
                            jC = hyg.c(metadata.getCreated());
                            long jC4 = hyg.c(metadata.getUpdated());
                            if (i8hVar2 != null) {
                                lF = null;
                            } else {
                                lF = null;
                            }
                            jC = dc8Var.O(new na8(c5q.G(lF), o41.f(jC), o41.f(jC4), null));
                            location = ec00Var.getLocation();
                            if (location == null) {
                                throw new IllegalStateException(c5q.E("Coordinates").toString());
                            }
                            if (i8hVar2 != null) {
                                lF2 = o41.f(i8hVar2.i.a);
                            } else {
                                lF2 = null;
                            }
                            jG = c5q.G(lF2);
                            latitude = location.getLatitude();
                            if (latitude == null) {
                                throw new IllegalStateException(c5q.D("Coordinates", "Latitude").toString());
                            }
                            dDoubleValue = latitude.doubleValue();
                            longitude = location.getLongitude();
                            if (longitude == null) {
                                throw new IllegalStateException(c5q.D("Coordinates", "Longitude").toString());
                            }
                            jLongValue = ((Number) dc8Var.N(new ma8(jG, dDoubleValue, longitude.doubleValue())).get(0)).longValue();
                            location2 = ec00Var.getLocation();
                            if (location2 == null) {
                                throw new IllegalStateException(c5q.E(HttpHeaders.Names.LOCATION).toString());
                            }
                            if (i8hVar2 != null) {
                                lF3 = null;
                            } else {
                                lF3 = null;
                            }
                            long jLongValue5 = ((Number) dc8Var.M(new la8(c5q.G(lF3), jLongValue, location2.getCityId(), location2.getCityName(), location2.getCountryId(), location2.getCountryName(), location2.getRegion(), location2.getRegionName(), location2.getPostalCode(), "", "")).get(0)).longValue();
                            defaultPhoto = ec00Var.getDefaultPhoto();
                            if (defaultPhoto == null) {
                                throw new IllegalStateException(c5q.E("ProfilePhoto").toString());
                            }
                            if (i8hVar2 == null) {
                            }
                            jG3 = c5q.G(lF9);
                            id = defaultPhoto.getId();
                            if (id == null) {
                                throw new IllegalStateException(c5q.D("ProfilePhoto", "Canonical Photo Id").toString());
                            }
                            lF10 = o41.f(id.longValue());
                            str = defaultPhoto.getIo.ktor.http.LinkHeader.Parameters.Title java.lang.String();
                            if (str == null) {
                                throw new IllegalStateException(c5q.D("ProfilePhoto", "Title").toString());
                            }
                            description = defaultPhoto.getDescription();
                            if (description == null) {
                                throw new IllegalStateException(c5q.D("ProfilePhoto", "Description").toString());
                            }
                            photoHash = defaultPhoto.getPhotoHash();
                            if (photoHash == null) {
                                throw new IllegalStateException(c5q.D("ProfilePhoto", "Hash").toString());
                            }
                            objP2 = o41.f(((Number) ((List) khg.x0(dc8Var.a, false, true, new yb8((Object) dc8Var, (Object) new oa8[]{new oa8(jG3, lF10, str, description, photoHash)}, (byte) 1))).get(0)).longValue());
                            if (objP2 instanceof fct) {
                                objP2 = null;
                            }
                            Long l6 = (Long) objP2;
                            if (i8hVar2 != null) {
                                lF4 = o41.f(i8hVar2.a.a);
                            } else {
                                lF4 = null;
                            }
                            long jG112 = c5q.G(lF4);
                            Long lF19 = o41.f(jC);
                            Long lF110 = o41.f(ec00Var.getVerifiedMapId());
                            String name5 = ec00Var.getName();
                            String nameWithoutTags5 = ec00Var.getNameWithoutTags();
                            String overview5 = ec00Var.getOverview();
                            String description6 = ec00Var.getDescription();
                            String descriptionHtml5 = ec00Var.getDescriptionHtml();
                            defaultActivityStats = ec00Var.getDefaultActivityStats();
                            if (defaultActivityStats != null) {
                                rating = defaultActivityStats.getRating();
                            } else {
                                rating = null;
                            }
                            String strValueOf13 = String.valueOf(rating);
                            defaultActivityStats2 = ec00Var.getDefaultActivityStats();
                            if (defaultActivityStats2 != null) {
                                difficulty = defaultActivityStats2.getDifficulty();
                            } else {
                                difficulty = null;
                            }
                            String strValueOf14 = String.valueOf(difficulty);
                            trailGeoStats = ec00Var.getTrailGeoStats();
                            if (trailGeoStats != null) {
                                length = trailGeoStats.getLength();
                            } else {
                                length = null;
                            }
                            String strValueOf15 = String.valueOf(length);
                            String slug5 = ec00Var.getSlug();
                            routeType = ec00Var.getRouteType();
                            if (routeType != null) {
                                uid = routeType.getUid();
                            } else {
                                uid = null;
                            }
                            qa8 qa8Var5 = new qa8(jG112, j2, lF19, jLongValue, l6, lF110, null, null, name5, nameWithoutTags5, overview5, description6, descriptionHtml5, strValueOf13, strValueOf14, strValueOf15, slug5, uid);
                            ratingsBreakdown = ec00Var.getRatingsBreakdown();
                            if (ratingsBreakdown != null) {
                                throw new IllegalStateException(c5q.E("RatingsBreakdown").toString());
                            }
                            if (i8hVar2 != null) {
                                lF5 = null;
                            } else {
                                lF5 = null;
                            }
                            long jG113 = c5q.G(lF5);
                            oneStar = ratingsBreakdown.getOneStar();
                            if (oneStar != null) {
                                jIntValue = oneStar.intValue();
                            } else {
                                jIntValue = 0;
                            }
                            twoStar = ratingsBreakdown.getTwoStar();
                            if (twoStar != null) {
                                jIntValue2 = twoStar.intValue();
                            } else {
                                jIntValue2 = 0;
                            }
                            threeStar = ratingsBreakdown.getThreeStar();
                            if (threeStar != null) {
                                jIntValue3 = threeStar.intValue();
                            } else {
                                jIntValue3 = 0;
                            }
                            fourStar = ratingsBreakdown.getFourStar();
                            if (fourStar != null) {
                                jIntValue4 = fourStar.intValue();
                            } else {
                                jIntValue4 = 0;
                            }
                            fiveStar = ratingsBreakdown.getFiveStar();
                            if (fiveStar != null) {
                                jIntValue5 = fiveStar.intValue();
                            } else {
                                jIntValue5 = 0;
                            }
                            popularity = ec00Var.getPopularity();
                            if (popularity != null) {
                                dDoubleValue2 = popularity.doubleValue();
                            } else {
                                dDoubleValue2 = 0.0d;
                            }
                            ((Number) ((List) khg.x0(dc8Var.a, false, true, new ob8(dc8Var, new ya8[]{new ya8(dDoubleValue2, jG113, j2, jIntValue, jIntValue2, jIntValue3, jIntValue4, jIntValue5)}, (byte) 24))).get(0)).longValue();
                            trailCounts = ec00Var.getTrailCounts();
                            if (trailCounts != null) {
                                if (i8hVar2 != null) {
                                    lF6 = null;
                                } else {
                                    lF6 = null;
                                }
                                jG2 = c5q.G(lF6);
                                completedCount = trailCounts.getCompletedCount();
                                if (completedCount != null) {
                                    iIntValue = completedCount.intValue();
                                } else {
                                    iIntValue = 0;
                                }
                                photoCount = trailCounts.getPhotoCount();
                                if (photoCount != null) {
                                    iIntValue2 = photoCount.intValue();
                                } else {
                                    iIntValue2 = 0;
                                }
                                reviewCount = trailCounts.getReviewCount();
                                if (reviewCount != null) {
                                    iIntValue3 = reviewCount.intValue();
                                } else {
                                    iIntValue3 = 0;
                                }
                                trackCount = trailCounts.getTrackCount();
                                if (trackCount != null) {
                                    iIntValue4 = trackCount.intValue();
                                } else {
                                    iIntValue4 = 0;
                                }
                                if (((List) khg.x0(dc8Var.a, false, true, new ob8(dc8Var, new ta8[]{new ta8(jG2, iIntValue, iIntValue2, iIntValue3, j2, iIntValue4)}, (byte) 28))) != null) {
                                    if (i8hVar2 != null) {
                                        lF7 = null;
                                    } else {
                                        lF7 = null;
                                    }
                                    long jG114 = c5q.G(lF7);
                                    String descriptionWithoutAlerts5 = ec00Var.getDescriptionWithoutAlerts();
                                    String gettingThere5 = ec00Var.getGettingThere();
                                    String parkingFacilities5 = ec00Var.getParkingFacilities();
                                    String contactInfo5 = ec00Var.getContactInfo();
                                    String tips5 = ec00Var.getTips();
                                    String accessibilityPlainText5 = ec00Var.getAccessibilityPlainText();
                                    lowCellService = ec00Var.getLowCellService();
                                    if (lowCellService != null) {
                                        zBooleanValue = lowCellService.booleanValue();
                                    } else {
                                        zBooleanValue = false;
                                    }
                                    hasVisitations = ec00Var.getHasVisitations();
                                    if (hasVisitations != null) {
                                        zBooleanValue2 = hasVisitations.booleanValue();
                                    } else {
                                        zBooleanValue2 = false;
                                    }
                                    if (i8hVar2 != null) {
                                        lF8 = null;
                                    } else {
                                        lF8 = null;
                                    }
                                    long jG115 = c5q.G(lF8);
                                    metadata2 = ec00Var.getMetadata();
                                    if (metadata2 != null) {
                                    }
                                    throw new IllegalStateException(c5q.D("MetaData", "CreatedAt").toString());
                                }
                            }
                            throw new IllegalStateException(c5q.E("TrailCounts").toString());
                            ect ectVar11 = gct.c;
                            objP2 = hzg.p(th);
                            if (objP2 instanceof fct) {
                                objP2 = null;
                            }
                            Long l7 = (Long) objP2;
                            if (i8hVar2 != null) {
                                lF4 = o41.f(i8hVar2.a.a);
                            } else {
                                lF4 = null;
                            }
                            long jG116 = c5q.G(lF4);
                            Long lF111 = o41.f(jC);
                            Long lF112 = o41.f(ec00Var.getVerifiedMapId());
                            String name6 = ec00Var.getName();
                            String nameWithoutTags6 = ec00Var.getNameWithoutTags();
                            String overview6 = ec00Var.getOverview();
                            String description7 = ec00Var.getDescription();
                            String descriptionHtml6 = ec00Var.getDescriptionHtml();
                            defaultActivityStats = ec00Var.getDefaultActivityStats();
                            if (defaultActivityStats != null) {
                                rating = defaultActivityStats.getRating();
                            } else {
                                rating = null;
                            }
                            String strValueOf16 = String.valueOf(rating);
                            defaultActivityStats2 = ec00Var.getDefaultActivityStats();
                            if (defaultActivityStats2 != null) {
                                difficulty = defaultActivityStats2.getDifficulty();
                            } else {
                                difficulty = null;
                            }
                            String strValueOf17 = String.valueOf(difficulty);
                            trailGeoStats = ec00Var.getTrailGeoStats();
                            if (trailGeoStats != null) {
                                length = trailGeoStats.getLength();
                            } else {
                                length = null;
                            }
                            String strValueOf18 = String.valueOf(length);
                            String slug6 = ec00Var.getSlug();
                            routeType = ec00Var.getRouteType();
                            if (routeType != null) {
                                uid = routeType.getUid();
                            } else {
                                uid = null;
                            }
                            qa8 qa8Var6 = new qa8(jG116, j2, lF111, jLongValue, l7, lF112, null, null, name6, nameWithoutTags6, overview6, description7, descriptionHtml6, strValueOf16, strValueOf17, strValueOf18, slug6, uid);
                            ratingsBreakdown = ec00Var.getRatingsBreakdown();
                            if (ratingsBreakdown != null) {
                                throw new IllegalStateException(c5q.E("RatingsBreakdown").toString());
                            }
                            if (i8hVar2 != null) {
                                lF5 = null;
                            } else {
                                lF5 = null;
                            }
                            long jG117 = c5q.G(lF5);
                            oneStar = ratingsBreakdown.getOneStar();
                            if (oneStar != null) {
                                jIntValue = oneStar.intValue();
                            } else {
                                jIntValue = 0;
                            }
                            twoStar = ratingsBreakdown.getTwoStar();
                            if (twoStar != null) {
                                jIntValue2 = twoStar.intValue();
                            } else {
                                jIntValue2 = 0;
                            }
                            threeStar = ratingsBreakdown.getThreeStar();
                            if (threeStar != null) {
                                jIntValue3 = threeStar.intValue();
                            } else {
                                jIntValue3 = 0;
                            }
                            fourStar = ratingsBreakdown.getFourStar();
                            if (fourStar != null) {
                                jIntValue4 = fourStar.intValue();
                            } else {
                                jIntValue4 = 0;
                            }
                            fiveStar = ratingsBreakdown.getFiveStar();
                            if (fiveStar != null) {
                                jIntValue5 = fiveStar.intValue();
                            } else {
                                jIntValue5 = 0;
                            }
                            popularity = ec00Var.getPopularity();
                            if (popularity != null) {
                                dDoubleValue2 = popularity.doubleValue();
                            } else {
                                dDoubleValue2 = 0.0d;
                            }
                            ((Number) ((List) khg.x0(dc8Var.a, false, true, new ob8(dc8Var, new ya8[]{new ya8(dDoubleValue2, jG117, j2, jIntValue, jIntValue2, jIntValue3, jIntValue4, jIntValue5)}, (byte) 24))).get(0)).longValue();
                            trailCounts = ec00Var.getTrailCounts();
                            if (trailCounts != null) {
                                if (i8hVar2 != null) {
                                    lF6 = null;
                                } else {
                                    lF6 = null;
                                }
                                jG2 = c5q.G(lF6);
                                completedCount = trailCounts.getCompletedCount();
                                if (completedCount != null) {
                                    iIntValue = completedCount.intValue();
                                } else {
                                    iIntValue = 0;
                                }
                                photoCount = trailCounts.getPhotoCount();
                                if (photoCount != null) {
                                    iIntValue2 = photoCount.intValue();
                                } else {
                                    iIntValue2 = 0;
                                }
                                reviewCount = trailCounts.getReviewCount();
                                if (reviewCount != null) {
                                    iIntValue3 = reviewCount.intValue();
                                } else {
                                    iIntValue3 = 0;
                                }
                                trackCount = trailCounts.getTrackCount();
                                if (trackCount != null) {
                                    iIntValue4 = trackCount.intValue();
                                } else {
                                    iIntValue4 = 0;
                                }
                                if (((List) khg.x0(dc8Var.a, false, true, new ob8(dc8Var, new ta8[]{new ta8(jG2, iIntValue, iIntValue2, iIntValue3, j2, iIntValue4)}, (byte) 28))) != null) {
                                    if (i8hVar2 != null) {
                                        lF7 = null;
                                    } else {
                                        lF7 = null;
                                    }
                                    long jG118 = c5q.G(lF7);
                                    String descriptionWithoutAlerts6 = ec00Var.getDescriptionWithoutAlerts();
                                    String gettingThere6 = ec00Var.getGettingThere();
                                    String parkingFacilities6 = ec00Var.getParkingFacilities();
                                    String contactInfo6 = ec00Var.getContactInfo();
                                    String tips6 = ec00Var.getTips();
                                    String accessibilityPlainText6 = ec00Var.getAccessibilityPlainText();
                                    lowCellService = ec00Var.getLowCellService();
                                    if (lowCellService != null) {
                                        zBooleanValue = lowCellService.booleanValue();
                                    } else {
                                        zBooleanValue = false;
                                    }
                                    hasVisitations = ec00Var.getHasVisitations();
                                    if (hasVisitations != null) {
                                        zBooleanValue2 = hasVisitations.booleanValue();
                                    } else {
                                        zBooleanValue2 = false;
                                    }
                                    if (i8hVar2 != null) {
                                        lF8 = null;
                                    } else {
                                        lF8 = null;
                                    }
                                    long jG119 = c5q.G(lF8);
                                    metadata2 = ec00Var.getMetadata();
                                    if (metadata2 != null) {
                                    }
                                    throw new IllegalStateException(c5q.D("MetaData", "CreatedAt").toString());
                                }
                            }
                            throw new IllegalStateException(c5q.E("TrailCounts").toString());
                        }
                    }
                    gb00 gb00Var = ic00Var.n;
                    r30 r30VarA = (i8hVar == null || (l = i8hVar.a.f) == null) ? null : r30.a(l.longValue());
                    jc00Var2 = jc00Var3;
                    try {
                        long verifiedMapId = ec00Var.getVerifiedMapId();
                        this.h = ec00Var;
                        this.i = i8hVar;
                        this.j = jLongValue4;
                        this.k = true;
                        if (gb00Var.a(r30VarA, verifiedMapId, this) == vo6Var) {
                            return vo6Var;
                        }
                        j = jLongValue4;
                        objP = Unit.a;
                        ect ectVar12 = gct.c;
                        j2 = j;
                        i8hVar2 = i8hVar;
                        thB = gct.b(objP);
                        if (thB != null) {
                            tfj.h(ofyVar.a(), "TrailPageApiModelToDatabaseContentWriter", "Skipping default map download migration for trailId=" + j2 + ".", thB, null, null, 24);
                        }
                        metadata = ec00Var.getMetadata();
                        if (metadata == null) {
                            throw new IllegalStateException(c5q.E("Expiration").toString());
                        }
                        jC = hyg.c(metadata.getCreated());
                        long jC5 = hyg.c(metadata.getUpdated());
                        if (i8hVar2 != null) {
                            lF = null;
                        } else {
                            lF = null;
                        }
                        jC = dc8Var.O(new na8(c5q.G(lF), o41.f(jC), o41.f(jC5), null));
                        location = ec00Var.getLocation();
                        if (location == null) {
                            throw new IllegalStateException(c5q.E("Coordinates").toString());
                        }
                        if (i8hVar2 != null) {
                            lF2 = o41.f(i8hVar2.i.a);
                        } else {
                            lF2 = null;
                        }
                        jG = c5q.G(lF2);
                        latitude = location.getLatitude();
                        if (latitude == null) {
                            throw new IllegalStateException(c5q.D("Coordinates", "Latitude").toString());
                        }
                        dDoubleValue = latitude.doubleValue();
                        longitude = location.getLongitude();
                        if (longitude == null) {
                            throw new IllegalStateException(c5q.D("Coordinates", "Longitude").toString());
                        }
                        jLongValue = ((Number) dc8Var.N(new ma8(jG, dDoubleValue, longitude.doubleValue())).get(0)).longValue();
                        location2 = ec00Var.getLocation();
                        if (location2 == null) {
                            throw new IllegalStateException(c5q.E(HttpHeaders.Names.LOCATION).toString());
                        }
                        if (i8hVar2 != null) {
                            lF3 = null;
                        } else {
                            lF3 = null;
                        }
                        long jLongValue6 = ((Number) dc8Var.M(new la8(c5q.G(lF3), jLongValue, location2.getCityId(), location2.getCityName(), location2.getCountryId(), location2.getCountryName(), location2.getRegion(), location2.getRegionName(), location2.getPostalCode(), "", "")).get(0)).longValue();
                        defaultPhoto = ec00Var.getDefaultPhoto();
                        if (defaultPhoto == null) {
                            throw new IllegalStateException(c5q.E("ProfilePhoto").toString());
                        }
                        if (i8hVar2 == null) {
                        }
                        jG3 = c5q.G(lF9);
                        id = defaultPhoto.getId();
                        if (id == null) {
                            throw new IllegalStateException(c5q.D("ProfilePhoto", "Canonical Photo Id").toString());
                        }
                        lF10 = o41.f(id.longValue());
                        str = defaultPhoto.getIo.ktor.http.LinkHeader.Parameters.Title java.lang.String();
                        if (str == null) {
                            throw new IllegalStateException(c5q.D("ProfilePhoto", "Title").toString());
                        }
                        description = defaultPhoto.getDescription();
                        if (description == null) {
                            throw new IllegalStateException(c5q.D("ProfilePhoto", "Description").toString());
                        }
                        photoHash = defaultPhoto.getPhotoHash();
                        if (photoHash == null) {
                            throw new IllegalStateException(c5q.D("ProfilePhoto", "Hash").toString());
                        }
                        objP2 = o41.f(((Number) ((List) khg.x0(dc8Var.a, false, true, new yb8((Object) dc8Var, (Object) new oa8[]{new oa8(jG3, lF10, str, description, photoHash)}, (byte) 1))).get(0)).longValue());
                        if (objP2 instanceof fct) {
                            objP2 = null;
                        }
                        Long l8 = (Long) objP2;
                        if (i8hVar2 != null) {
                            lF4 = o41.f(i8hVar2.a.a);
                        } else {
                            lF4 = null;
                        }
                        long jG1110 = c5q.G(lF4);
                        Long lF113 = o41.f(jC);
                        Long lF114 = o41.f(ec00Var.getVerifiedMapId());
                        String name7 = ec00Var.getName();
                        String nameWithoutTags7 = ec00Var.getNameWithoutTags();
                        String overview7 = ec00Var.getOverview();
                        String description8 = ec00Var.getDescription();
                        String descriptionHtml7 = ec00Var.getDescriptionHtml();
                        defaultActivityStats = ec00Var.getDefaultActivityStats();
                        if (defaultActivityStats != null) {
                            rating = defaultActivityStats.getRating();
                        } else {
                            rating = null;
                        }
                        String strValueOf19 = String.valueOf(rating);
                        defaultActivityStats2 = ec00Var.getDefaultActivityStats();
                        if (defaultActivityStats2 != null) {
                            difficulty = defaultActivityStats2.getDifficulty();
                        } else {
                            difficulty = null;
                        }
                        String strValueOf110 = String.valueOf(difficulty);
                        trailGeoStats = ec00Var.getTrailGeoStats();
                        if (trailGeoStats != null) {
                            length = trailGeoStats.getLength();
                        } else {
                            length = null;
                        }
                        String strValueOf111 = String.valueOf(length);
                        String slug7 = ec00Var.getSlug();
                        routeType = ec00Var.getRouteType();
                        if (routeType != null) {
                            uid = routeType.getUid();
                        } else {
                            uid = null;
                        }
                        qa8 qa8Var7 = new qa8(jG1110, j2, lF113, jLongValue, l8, lF114, null, null, name7, nameWithoutTags7, overview7, description8, descriptionHtml7, strValueOf19, strValueOf110, strValueOf111, slug7, uid);
                        ratingsBreakdown = ec00Var.getRatingsBreakdown();
                        if (ratingsBreakdown != null) {
                            throw new IllegalStateException(c5q.E("RatingsBreakdown").toString());
                        }
                        if (i8hVar2 != null) {
                            lF5 = null;
                        } else {
                            lF5 = null;
                        }
                        long jG1111 = c5q.G(lF5);
                        oneStar = ratingsBreakdown.getOneStar();
                        if (oneStar != null) {
                            jIntValue = oneStar.intValue();
                        } else {
                            jIntValue = 0;
                        }
                        twoStar = ratingsBreakdown.getTwoStar();
                        if (twoStar != null) {
                            jIntValue2 = twoStar.intValue();
                        } else {
                            jIntValue2 = 0;
                        }
                        threeStar = ratingsBreakdown.getThreeStar();
                        if (threeStar != null) {
                            jIntValue3 = threeStar.intValue();
                        } else {
                            jIntValue3 = 0;
                        }
                        fourStar = ratingsBreakdown.getFourStar();
                        if (fourStar != null) {
                            jIntValue4 = fourStar.intValue();
                        } else {
                            jIntValue4 = 0;
                        }
                        fiveStar = ratingsBreakdown.getFiveStar();
                        if (fiveStar != null) {
                            jIntValue5 = fiveStar.intValue();
                        } else {
                            jIntValue5 = 0;
                        }
                        popularity = ec00Var.getPopularity();
                        if (popularity != null) {
                            dDoubleValue2 = popularity.doubleValue();
                        } else {
                            dDoubleValue2 = 0.0d;
                        }
                        ((Number) ((List) khg.x0(dc8Var.a, false, true, new ob8(dc8Var, new ya8[]{new ya8(dDoubleValue2, jG1111, j2, jIntValue, jIntValue2, jIntValue3, jIntValue4, jIntValue5)}, (byte) 24))).get(0)).longValue();
                        trailCounts = ec00Var.getTrailCounts();
                        if (trailCounts != null) {
                            if (i8hVar2 != null) {
                                lF6 = null;
                            } else {
                                lF6 = null;
                            }
                            jG2 = c5q.G(lF6);
                            completedCount = trailCounts.getCompletedCount();
                            if (completedCount != null) {
                                iIntValue = completedCount.intValue();
                            } else {
                                iIntValue = 0;
                            }
                            photoCount = trailCounts.getPhotoCount();
                            if (photoCount != null) {
                                iIntValue2 = photoCount.intValue();
                            } else {
                                iIntValue2 = 0;
                            }
                            reviewCount = trailCounts.getReviewCount();
                            if (reviewCount != null) {
                                iIntValue3 = reviewCount.intValue();
                            } else {
                                iIntValue3 = 0;
                            }
                            trackCount = trailCounts.getTrackCount();
                            if (trackCount != null) {
                                iIntValue4 = trackCount.intValue();
                            } else {
                                iIntValue4 = 0;
                            }
                            if (((List) khg.x0(dc8Var.a, false, true, new ob8(dc8Var, new ta8[]{new ta8(jG2, iIntValue, iIntValue2, iIntValue3, j2, iIntValue4)}, (byte) 28))) != null) {
                                if (i8hVar2 != null) {
                                    lF7 = null;
                                } else {
                                    lF7 = null;
                                }
                                long jG1112 = c5q.G(lF7);
                                String descriptionWithoutAlerts7 = ec00Var.getDescriptionWithoutAlerts();
                                String gettingThere7 = ec00Var.getGettingThere();
                                String parkingFacilities7 = ec00Var.getParkingFacilities();
                                String contactInfo7 = ec00Var.getContactInfo();
                                String tips7 = ec00Var.getTips();
                                String accessibilityPlainText7 = ec00Var.getAccessibilityPlainText();
                                lowCellService = ec00Var.getLowCellService();
                                if (lowCellService != null) {
                                    zBooleanValue = lowCellService.booleanValue();
                                } else {
                                    zBooleanValue = false;
                                }
                                hasVisitations = ec00Var.getHasVisitations();
                                if (hasVisitations != null) {
                                    zBooleanValue2 = hasVisitations.booleanValue();
                                } else {
                                    zBooleanValue2 = false;
                                }
                                if (i8hVar2 != null) {
                                    lF8 = null;
                                } else {
                                    lF8 = null;
                                }
                                long jG1113 = c5q.G(lF8);
                                metadata2 = ec00Var.getMetadata();
                                if (metadata2 != null) {
                                }
                                throw new IllegalStateException(c5q.D("MetaData", "CreatedAt").toString());
                            }
                        }
                        throw new IllegalStateException(c5q.E("TrailCounts").toString());
                        ect ectVar13 = gct.c;
                        objP2 = hzg.p(th);
                        if (objP2 instanceof fct) {
                            objP2 = null;
                        }
                        Long l9 = (Long) objP2;
                        if (i8hVar2 != null) {
                            lF4 = o41.f(i8hVar2.a.a);
                        } else {
                            lF4 = null;
                        }
                        long jG1114 = c5q.G(lF4);
                        Long lF115 = o41.f(jC);
                        Long lF116 = o41.f(ec00Var.getVerifiedMapId());
                        String name8 = ec00Var.getName();
                        String nameWithoutTags8 = ec00Var.getNameWithoutTags();
                        String overview8 = ec00Var.getOverview();
                        String description9 = ec00Var.getDescription();
                        String descriptionHtml8 = ec00Var.getDescriptionHtml();
                        defaultActivityStats = ec00Var.getDefaultActivityStats();
                        if (defaultActivityStats != null) {
                            rating = defaultActivityStats.getRating();
                        } else {
                            rating = null;
                        }
                        String strValueOf112 = String.valueOf(rating);
                        defaultActivityStats2 = ec00Var.getDefaultActivityStats();
                        if (defaultActivityStats2 != null) {
                            difficulty = defaultActivityStats2.getDifficulty();
                        } else {
                            difficulty = null;
                        }
                        String strValueOf113 = String.valueOf(difficulty);
                        trailGeoStats = ec00Var.getTrailGeoStats();
                        if (trailGeoStats != null) {
                            length = trailGeoStats.getLength();
                        } else {
                            length = null;
                        }
                        String strValueOf114 = String.valueOf(length);
                        String slug8 = ec00Var.getSlug();
                        routeType = ec00Var.getRouteType();
                        if (routeType != null) {
                            uid = routeType.getUid();
                        } else {
                            uid = null;
                        }
                        qa8 qa8Var8 = new qa8(jG1114, j2, lF115, jLongValue, l9, lF116, null, null, name8, nameWithoutTags8, overview8, description9, descriptionHtml8, strValueOf112, strValueOf113, strValueOf114, slug8, uid);
                        ratingsBreakdown = ec00Var.getRatingsBreakdown();
                        if (ratingsBreakdown != null) {
                            throw new IllegalStateException(c5q.E("RatingsBreakdown").toString());
                        }
                        if (i8hVar2 != null) {
                            lF5 = null;
                        } else {
                            lF5 = null;
                        }
                        long jG1115 = c5q.G(lF5);
                        oneStar = ratingsBreakdown.getOneStar();
                        if (oneStar != null) {
                            jIntValue = oneStar.intValue();
                        } else {
                            jIntValue = 0;
                        }
                        twoStar = ratingsBreakdown.getTwoStar();
                        if (twoStar != null) {
                            jIntValue2 = twoStar.intValue();
                        } else {
                            jIntValue2 = 0;
                        }
                        threeStar = ratingsBreakdown.getThreeStar();
                        if (threeStar != null) {
                            jIntValue3 = threeStar.intValue();
                        } else {
                            jIntValue3 = 0;
                        }
                        fourStar = ratingsBreakdown.getFourStar();
                        if (fourStar != null) {
                            jIntValue4 = fourStar.intValue();
                        } else {
                            jIntValue4 = 0;
                        }
                        fiveStar = ratingsBreakdown.getFiveStar();
                        if (fiveStar != null) {
                            jIntValue5 = fiveStar.intValue();
                        } else {
                            jIntValue5 = 0;
                        }
                        popularity = ec00Var.getPopularity();
                        if (popularity != null) {
                            dDoubleValue2 = popularity.doubleValue();
                        } else {
                            dDoubleValue2 = 0.0d;
                        }
                        ((Number) ((List) khg.x0(dc8Var.a, false, true, new ob8(dc8Var, new ya8[]{new ya8(dDoubleValue2, jG1115, j2, jIntValue, jIntValue2, jIntValue3, jIntValue4, jIntValue5)}, (byte) 24))).get(0)).longValue();
                        trailCounts = ec00Var.getTrailCounts();
                        if (trailCounts != null) {
                            if (i8hVar2 != null) {
                                lF6 = null;
                            } else {
                                lF6 = null;
                            }
                            jG2 = c5q.G(lF6);
                            completedCount = trailCounts.getCompletedCount();
                            if (completedCount != null) {
                                iIntValue = completedCount.intValue();
                            } else {
                                iIntValue = 0;
                            }
                            photoCount = trailCounts.getPhotoCount();
                            if (photoCount != null) {
                                iIntValue2 = photoCount.intValue();
                            } else {
                                iIntValue2 = 0;
                            }
                            reviewCount = trailCounts.getReviewCount();
                            if (reviewCount != null) {
                                iIntValue3 = reviewCount.intValue();
                            } else {
                                iIntValue3 = 0;
                            }
                            trackCount = trailCounts.getTrackCount();
                            if (trackCount != null) {
                                iIntValue4 = trackCount.intValue();
                            } else {
                                iIntValue4 = 0;
                            }
                            if (((List) khg.x0(dc8Var.a, false, true, new ob8(dc8Var, new ta8[]{new ta8(jG2, iIntValue, iIntValue2, iIntValue3, j2, iIntValue4)}, (byte) 28))) != null) {
                                if (i8hVar2 != null) {
                                    lF7 = null;
                                } else {
                                    lF7 = null;
                                }
                                long jG1116 = c5q.G(lF7);
                                String descriptionWithoutAlerts8 = ec00Var.getDescriptionWithoutAlerts();
                                String gettingThere8 = ec00Var.getGettingThere();
                                String parkingFacilities8 = ec00Var.getParkingFacilities();
                                String contactInfo8 = ec00Var.getContactInfo();
                                String tips8 = ec00Var.getTips();
                                String accessibilityPlainText8 = ec00Var.getAccessibilityPlainText();
                                lowCellService = ec00Var.getLowCellService();
                                if (lowCellService != null) {
                                    zBooleanValue = lowCellService.booleanValue();
                                } else {
                                    zBooleanValue = false;
                                }
                                hasVisitations = ec00Var.getHasVisitations();
                                if (hasVisitations != null) {
                                    zBooleanValue2 = hasVisitations.booleanValue();
                                } else {
                                    zBooleanValue2 = false;
                                }
                                if (i8hVar2 != null) {
                                    lF8 = null;
                                } else {
                                    lF8 = null;
                                }
                                long jG1117 = c5q.G(lF8);
                                metadata2 = ec00Var.getMetadata();
                                if (metadata2 != null) {
                                }
                                throw new IllegalStateException(c5q.D("MetaData", "CreatedAt").toString());
                            }
                        }
                        throw new IllegalStateException(c5q.E("TrailCounts").toString());
                    } catch (Throwable th12) {
                        th = th12;
                        j = jLongValue4;
                        ect ectVar14 = gct.c;
                        objP = hzg.p(th);
                        j2 = j;
                        i8hVar2 = i8hVar;
                        thB = gct.b(objP);
                        if (thB != null) {
                            tfj.h(ofyVar.a(), "TrailPageApiModelToDatabaseContentWriter", "Skipping default map download migration for trailId=" + j2 + ".", thB, null, null, 24);
                        }
                        metadata = ec00Var.getMetadata();
                        if (metadata == null) {
                            throw new IllegalStateException(c5q.E("Expiration").toString());
                        }
                        jC = hyg.c(metadata.getCreated());
                        long jC6 = hyg.c(metadata.getUpdated());
                        if (i8hVar2 != null) {
                            lF = null;
                        } else {
                            lF = null;
                        }
                        jC = dc8Var.O(new na8(c5q.G(lF), o41.f(jC), o41.f(jC6), null));
                        location = ec00Var.getLocation();
                        if (location == null) {
                            throw new IllegalStateException(c5q.E("Coordinates").toString());
                        }
                        if (i8hVar2 != null) {
                            lF2 = o41.f(i8hVar2.i.a);
                        } else {
                            lF2 = null;
                        }
                        jG = c5q.G(lF2);
                        latitude = location.getLatitude();
                        if (latitude == null) {
                            throw new IllegalStateException(c5q.D("Coordinates", "Latitude").toString());
                        }
                        dDoubleValue = latitude.doubleValue();
                        longitude = location.getLongitude();
                        if (longitude == null) {
                            throw new IllegalStateException(c5q.D("Coordinates", "Longitude").toString());
                        }
                        jLongValue = ((Number) dc8Var.N(new ma8(jG, dDoubleValue, longitude.doubleValue())).get(0)).longValue();
                        location2 = ec00Var.getLocation();
                        if (location2 == null) {
                            throw new IllegalStateException(c5q.E(HttpHeaders.Names.LOCATION).toString());
                        }
                        if (i8hVar2 != null) {
                            lF3 = null;
                        } else {
                            lF3 = null;
                        }
                        long jLongValue7 = ((Number) dc8Var.M(new la8(c5q.G(lF3), jLongValue, location2.getCityId(), location2.getCityName(), location2.getCountryId(), location2.getCountryName(), location2.getRegion(), location2.getRegionName(), location2.getPostalCode(), "", "")).get(0)).longValue();
                        defaultPhoto = ec00Var.getDefaultPhoto();
                        if (defaultPhoto == null) {
                            throw new IllegalStateException(c5q.E("ProfilePhoto").toString());
                        }
                        if (i8hVar2 == null) {
                        }
                        jG3 = c5q.G(lF9);
                        id = defaultPhoto.getId();
                        if (id == null) {
                            throw new IllegalStateException(c5q.D("ProfilePhoto", "Canonical Photo Id").toString());
                        }
                        lF10 = o41.f(id.longValue());
                        str = defaultPhoto.getIo.ktor.http.LinkHeader.Parameters.Title java.lang.String();
                        if (str == null) {
                            throw new IllegalStateException(c5q.D("ProfilePhoto", "Title").toString());
                        }
                        description = defaultPhoto.getDescription();
                        if (description == null) {
                            throw new IllegalStateException(c5q.D("ProfilePhoto", "Description").toString());
                        }
                        photoHash = defaultPhoto.getPhotoHash();
                        if (photoHash == null) {
                            throw new IllegalStateException(c5q.D("ProfilePhoto", "Hash").toString());
                        }
                        objP2 = o41.f(((Number) ((List) khg.x0(dc8Var.a, false, true, new yb8((Object) dc8Var, (Object) new oa8[]{new oa8(jG3, lF10, str, description, photoHash)}, (byte) 1))).get(0)).longValue());
                        if (objP2 instanceof fct) {
                            objP2 = null;
                        }
                        Long l10 = (Long) objP2;
                        if (i8hVar2 != null) {
                            lF4 = o41.f(i8hVar2.a.a);
                        } else {
                            lF4 = null;
                        }
                        long jG1118 = c5q.G(lF4);
                        Long lF117 = o41.f(jC);
                        Long lF118 = o41.f(ec00Var.getVerifiedMapId());
                        String name9 = ec00Var.getName();
                        String nameWithoutTags9 = ec00Var.getNameWithoutTags();
                        String overview9 = ec00Var.getOverview();
                        String description10 = ec00Var.getDescription();
                        String descriptionHtml9 = ec00Var.getDescriptionHtml();
                        defaultActivityStats = ec00Var.getDefaultActivityStats();
                        if (defaultActivityStats != null) {
                            rating = defaultActivityStats.getRating();
                        } else {
                            rating = null;
                        }
                        String strValueOf115 = String.valueOf(rating);
                        defaultActivityStats2 = ec00Var.getDefaultActivityStats();
                        if (defaultActivityStats2 != null) {
                            difficulty = defaultActivityStats2.getDifficulty();
                        } else {
                            difficulty = null;
                        }
                        String strValueOf116 = String.valueOf(difficulty);
                        trailGeoStats = ec00Var.getTrailGeoStats();
                        if (trailGeoStats != null) {
                            length = trailGeoStats.getLength();
                        } else {
                            length = null;
                        }
                        String strValueOf117 = String.valueOf(length);
                        String slug9 = ec00Var.getSlug();
                        routeType = ec00Var.getRouteType();
                        if (routeType != null) {
                            uid = routeType.getUid();
                        } else {
                            uid = null;
                        }
                        qa8 qa8Var9 = new qa8(jG1118, j2, lF117, jLongValue, l10, lF118, null, null, name9, nameWithoutTags9, overview9, description10, descriptionHtml9, strValueOf115, strValueOf116, strValueOf117, slug9, uid);
                        ratingsBreakdown = ec00Var.getRatingsBreakdown();
                        if (ratingsBreakdown != null) {
                            throw new IllegalStateException(c5q.E("RatingsBreakdown").toString());
                        }
                        if (i8hVar2 != null) {
                            lF5 = null;
                        } else {
                            lF5 = null;
                        }
                        long jG1119 = c5q.G(lF5);
                        oneStar = ratingsBreakdown.getOneStar();
                        if (oneStar != null) {
                            jIntValue = oneStar.intValue();
                        } else {
                            jIntValue = 0;
                        }
                        twoStar = ratingsBreakdown.getTwoStar();
                        if (twoStar != null) {
                            jIntValue2 = twoStar.intValue();
                        } else {
                            jIntValue2 = 0;
                        }
                        threeStar = ratingsBreakdown.getThreeStar();
                        if (threeStar != null) {
                            jIntValue3 = threeStar.intValue();
                        } else {
                            jIntValue3 = 0;
                        }
                        fourStar = ratingsBreakdown.getFourStar();
                        if (fourStar != null) {
                            jIntValue4 = fourStar.intValue();
                        } else {
                            jIntValue4 = 0;
                        }
                        fiveStar = ratingsBreakdown.getFiveStar();
                        if (fiveStar != null) {
                            jIntValue5 = fiveStar.intValue();
                        } else {
                            jIntValue5 = 0;
                        }
                        popularity = ec00Var.getPopularity();
                        if (popularity != null) {
                            dDoubleValue2 = popularity.doubleValue();
                        } else {
                            dDoubleValue2 = 0.0d;
                        }
                        ((Number) ((List) khg.x0(dc8Var.a, false, true, new ob8(dc8Var, new ya8[]{new ya8(dDoubleValue2, jG1119, j2, jIntValue, jIntValue2, jIntValue3, jIntValue4, jIntValue5)}, (byte) 24))).get(0)).longValue();
                        trailCounts = ec00Var.getTrailCounts();
                        if (trailCounts != null) {
                            if (i8hVar2 != null) {
                                lF6 = null;
                            } else {
                                lF6 = null;
                            }
                            jG2 = c5q.G(lF6);
                            completedCount = trailCounts.getCompletedCount();
                            if (completedCount != null) {
                                iIntValue = completedCount.intValue();
                            } else {
                                iIntValue = 0;
                            }
                            photoCount = trailCounts.getPhotoCount();
                            if (photoCount != null) {
                                iIntValue2 = photoCount.intValue();
                            } else {
                                iIntValue2 = 0;
                            }
                            reviewCount = trailCounts.getReviewCount();
                            if (reviewCount != null) {
                                iIntValue3 = reviewCount.intValue();
                            } else {
                                iIntValue3 = 0;
                            }
                            trackCount = trailCounts.getTrackCount();
                            if (trackCount != null) {
                                iIntValue4 = trackCount.intValue();
                            } else {
                                iIntValue4 = 0;
                            }
                            if (((List) khg.x0(dc8Var.a, false, true, new ob8(dc8Var, new ta8[]{new ta8(jG2, iIntValue, iIntValue2, iIntValue3, j2, iIntValue4)}, (byte) 28))) != null) {
                                if (i8hVar2 != null) {
                                    lF7 = null;
                                } else {
                                    lF7 = null;
                                }
                                long jG11110 = c5q.G(lF7);
                                String descriptionWithoutAlerts9 = ec00Var.getDescriptionWithoutAlerts();
                                String gettingThere9 = ec00Var.getGettingThere();
                                String parkingFacilities9 = ec00Var.getParkingFacilities();
                                String contactInfo9 = ec00Var.getContactInfo();
                                String tips9 = ec00Var.getTips();
                                String accessibilityPlainText9 = ec00Var.getAccessibilityPlainText();
                                lowCellService = ec00Var.getLowCellService();
                                if (lowCellService != null) {
                                    zBooleanValue = lowCellService.booleanValue();
                                } else {
                                    zBooleanValue = false;
                                }
                                hasVisitations = ec00Var.getHasVisitations();
                                if (hasVisitations != null) {
                                    zBooleanValue2 = hasVisitations.booleanValue();
                                } else {
                                    zBooleanValue2 = false;
                                }
                                if (i8hVar2 != null) {
                                    lF8 = null;
                                } else {
                                    lF8 = null;
                                }
                                long jG11111 = c5q.G(lF8);
                                metadata2 = ec00Var.getMetadata();
                                if (metadata2 != null) {
                                }
                                throw new IllegalStateException(c5q.D("MetaData", "CreatedAt").toString());
                            }
                        }
                        throw new IllegalStateException(c5q.E("TrailCounts").toString());
                        ect ectVar15 = gct.c;
                        objP2 = hzg.p(th);
                        if (objP2 instanceof fct) {
                            objP2 = null;
                        }
                        Long l11 = (Long) objP2;
                        if (i8hVar2 != null) {
                            lF4 = o41.f(i8hVar2.a.a);
                        } else {
                            lF4 = null;
                        }
                        long jG11112 = c5q.G(lF4);
                        Long lF119 = o41.f(jC);
                        Long lF1110 = o41.f(ec00Var.getVerifiedMapId());
                        String name10 = ec00Var.getName();
                        String nameWithoutTags10 = ec00Var.getNameWithoutTags();
                        String overview10 = ec00Var.getOverview();
                        String description11 = ec00Var.getDescription();
                        String descriptionHtml10 = ec00Var.getDescriptionHtml();
                        defaultActivityStats = ec00Var.getDefaultActivityStats();
                        if (defaultActivityStats != null) {
                            rating = defaultActivityStats.getRating();
                        } else {
                            rating = null;
                        }
                        String strValueOf118 = String.valueOf(rating);
                        defaultActivityStats2 = ec00Var.getDefaultActivityStats();
                        if (defaultActivityStats2 != null) {
                            difficulty = defaultActivityStats2.getDifficulty();
                        } else {
                            difficulty = null;
                        }
                        String strValueOf119 = String.valueOf(difficulty);
                        trailGeoStats = ec00Var.getTrailGeoStats();
                        if (trailGeoStats != null) {
                            length = trailGeoStats.getLength();
                        } else {
                            length = null;
                        }
                        String strValueOf1110 = String.valueOf(length);
                        String slug10 = ec00Var.getSlug();
                        routeType = ec00Var.getRouteType();
                        if (routeType != null) {
                            uid = routeType.getUid();
                        } else {
                            uid = null;
                        }
                        qa8 qa8Var10 = new qa8(jG11112, j2, lF119, jLongValue, l11, lF1110, null, null, name10, nameWithoutTags10, overview10, description11, descriptionHtml10, strValueOf118, strValueOf119, strValueOf1110, slug10, uid);
                        ratingsBreakdown = ec00Var.getRatingsBreakdown();
                        if (ratingsBreakdown != null) {
                            throw new IllegalStateException(c5q.E("RatingsBreakdown").toString());
                        }
                        if (i8hVar2 != null) {
                            lF5 = null;
                        } else {
                            lF5 = null;
                        }
                        long jG11113 = c5q.G(lF5);
                        oneStar = ratingsBreakdown.getOneStar();
                        if (oneStar != null) {
                            jIntValue = oneStar.intValue();
                        } else {
                            jIntValue = 0;
                        }
                        twoStar = ratingsBreakdown.getTwoStar();
                        if (twoStar != null) {
                            jIntValue2 = twoStar.intValue();
                        } else {
                            jIntValue2 = 0;
                        }
                        threeStar = ratingsBreakdown.getThreeStar();
                        if (threeStar != null) {
                            jIntValue3 = threeStar.intValue();
                        } else {
                            jIntValue3 = 0;
                        }
                        fourStar = ratingsBreakdown.getFourStar();
                        if (fourStar != null) {
                            jIntValue4 = fourStar.intValue();
                        } else {
                            jIntValue4 = 0;
                        }
                        fiveStar = ratingsBreakdown.getFiveStar();
                        if (fiveStar != null) {
                            jIntValue5 = fiveStar.intValue();
                        } else {
                            jIntValue5 = 0;
                        }
                        popularity = ec00Var.getPopularity();
                        if (popularity != null) {
                            dDoubleValue2 = popularity.doubleValue();
                        } else {
                            dDoubleValue2 = 0.0d;
                        }
                        ((Number) ((List) khg.x0(dc8Var.a, false, true, new ob8(dc8Var, new ya8[]{new ya8(dDoubleValue2, jG11113, j2, jIntValue, jIntValue2, jIntValue3, jIntValue4, jIntValue5)}, (byte) 24))).get(0)).longValue();
                        trailCounts = ec00Var.getTrailCounts();
                        if (trailCounts != null) {
                            if (i8hVar2 != null) {
                                lF6 = null;
                            } else {
                                lF6 = null;
                            }
                            jG2 = c5q.G(lF6);
                            completedCount = trailCounts.getCompletedCount();
                            if (completedCount != null) {
                                iIntValue = completedCount.intValue();
                            } else {
                                iIntValue = 0;
                            }
                            photoCount = trailCounts.getPhotoCount();
                            if (photoCount != null) {
                                iIntValue2 = photoCount.intValue();
                            } else {
                                iIntValue2 = 0;
                            }
                            reviewCount = trailCounts.getReviewCount();
                            if (reviewCount != null) {
                                iIntValue3 = reviewCount.intValue();
                            } else {
                                iIntValue3 = 0;
                            }
                            trackCount = trailCounts.getTrackCount();
                            if (trackCount != null) {
                                iIntValue4 = trackCount.intValue();
                            } else {
                                iIntValue4 = 0;
                            }
                            if (((List) khg.x0(dc8Var.a, false, true, new ob8(dc8Var, new ta8[]{new ta8(jG2, iIntValue, iIntValue2, iIntValue3, j2, iIntValue4)}, (byte) 28))) != null) {
                                if (i8hVar2 != null) {
                                    lF7 = null;
                                } else {
                                    lF7 = null;
                                }
                                long jG11114 = c5q.G(lF7);
                                String descriptionWithoutAlerts10 = ec00Var.getDescriptionWithoutAlerts();
                                String gettingThere10 = ec00Var.getGettingThere();
                                String parkingFacilities10 = ec00Var.getParkingFacilities();
                                String contactInfo10 = ec00Var.getContactInfo();
                                String tips10 = ec00Var.getTips();
                                String accessibilityPlainText10 = ec00Var.getAccessibilityPlainText();
                                lowCellService = ec00Var.getLowCellService();
                                if (lowCellService != null) {
                                    zBooleanValue = lowCellService.booleanValue();
                                } else {
                                    zBooleanValue = false;
                                }
                                hasVisitations = ec00Var.getHasVisitations();
                                if (hasVisitations != null) {
                                    zBooleanValue2 = hasVisitations.booleanValue();
                                } else {
                                    zBooleanValue2 = false;
                                }
                                if (i8hVar2 != null) {
                                    lF8 = null;
                                } else {
                                    lF8 = null;
                                }
                                long jG11115 = c5q.G(lF8);
                                metadata2 = ec00Var.getMetadata();
                                if (metadata2 != null) {
                                }
                                throw new IllegalStateException(c5q.D("MetaData", "CreatedAt").toString());
                            }
                        }
                        throw new IllegalStateException(c5q.E("TrailCounts").toString());
                    }
                } catch (Throwable th13) {
                    th = th13;
                    jc00Var2 = jc00Var3;
                }
            } catch (Throwable th14) {
                th = th14;
                r13 = jc00Var3;
            }
            th = th;
            jc00Var = r13;
        } catch (Throwable th15) {
            th = th15;
        }
        tfj tfjVarA = ofyVar.a();
        Object canonicalId2 = jc00Var.a.getCanonicalId();
        if (canonicalId2 == null) {
            canonicalId2 = "(Remote ID is NULL)";
        }
        tfj.k(tfjVarA, "TrailPageApiModelToDatabaseContentWriter", d6e.n("Unable to write Trail with Id: ", ".", canonicalId2), th, null, null, 24);
        throw th;
    }
}
