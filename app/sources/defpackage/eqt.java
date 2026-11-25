package defpackage;

import com.mapbox.common.HttpHeaders;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class eqt implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ long c;
    public final /* synthetic */ gqt d;

    public /* synthetic */ eqt(long j, gqt gqtVar, byte b) {
        this.b = b;
        this.c = j;
        this.d = gqtVar;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:104:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:105:0x02f7 A[Catch: all -> 0x0115, TryCatch #1 {all -> 0x0115, blocks: (B:5:0x004d, B:6:0x00f7, B:8:0x00fd, B:10:0x010a, B:14:0x011a, B:16:0x0124, B:17:0x012c, B:19:0x0136, B:20:0x013e, B:22:0x0148, B:23:0x0150, B:25:0x0162, B:27:0x016f, B:28:0x0191, B:30:0x0197, B:34:0x01ae, B:38:0x01c5, B:43:0x01db, B:48:0x01ed, B:53:0x0201, B:58:0x0215, B:63:0x0249, B:68:0x0258, B:70:0x0264, B:76:0x027e, B:80:0x0290, B:85:0x02a5, B:86:0x02ad, B:88:0x02b3, B:90:0x02bb, B:92:0x02c3, B:102:0x02ed, B:106:0x0303, B:110:0x0315, B:114:0x0327, B:119:0x033c, B:120:0x0344, B:122:0x034a, B:127:0x0358, B:131:0x0369, B:135:0x0375, B:136:0x037c, B:138:0x038b, B:140:0x0399, B:142:0x03a7, B:144:0x03b5, B:146:0x03cf, B:147:0x0403, B:148:0x040a, B:149:0x040b, B:150:0x0412, B:151:0x0413, B:152:0x041a, B:153:0x041b, B:154:0x0422, B:155:0x0423, B:156:0x042a, B:134:0x0371, B:130:0x0360, B:118:0x0333, B:113:0x031f, B:109:0x030d, B:105:0x02f7, B:84:0x029c, B:79:0x0288, B:62:0x0239, B:57:0x020e, B:52:0x01fa, B:47:0x01e6, B:42:0x01d0, B:37:0x01bf, B:33:0x01a4), top: B:319:0x004d }] */
    /* JADX WARN: Code duplicated, block: B:108:0x0309  */
    /* JADX WARN: Code duplicated, block: B:109:0x030d A[Catch: all -> 0x0115, TryCatch #1 {all -> 0x0115, blocks: (B:5:0x004d, B:6:0x00f7, B:8:0x00fd, B:10:0x010a, B:14:0x011a, B:16:0x0124, B:17:0x012c, B:19:0x0136, B:20:0x013e, B:22:0x0148, B:23:0x0150, B:25:0x0162, B:27:0x016f, B:28:0x0191, B:30:0x0197, B:34:0x01ae, B:38:0x01c5, B:43:0x01db, B:48:0x01ed, B:53:0x0201, B:58:0x0215, B:63:0x0249, B:68:0x0258, B:70:0x0264, B:76:0x027e, B:80:0x0290, B:85:0x02a5, B:86:0x02ad, B:88:0x02b3, B:90:0x02bb, B:92:0x02c3, B:102:0x02ed, B:106:0x0303, B:110:0x0315, B:114:0x0327, B:119:0x033c, B:120:0x0344, B:122:0x034a, B:127:0x0358, B:131:0x0369, B:135:0x0375, B:136:0x037c, B:138:0x038b, B:140:0x0399, B:142:0x03a7, B:144:0x03b5, B:146:0x03cf, B:147:0x0403, B:148:0x040a, B:149:0x040b, B:150:0x0412, B:151:0x0413, B:152:0x041a, B:153:0x041b, B:154:0x0422, B:155:0x0423, B:156:0x042a, B:134:0x0371, B:130:0x0360, B:118:0x0333, B:113:0x031f, B:109:0x030d, B:105:0x02f7, B:84:0x029c, B:79:0x0288, B:62:0x0239, B:57:0x020e, B:52:0x01fa, B:47:0x01e6, B:42:0x01d0, B:37:0x01bf, B:33:0x01a4), top: B:319:0x004d }] */
    /* JADX WARN: Code duplicated, block: B:112:0x031b  */
    /* JADX WARN: Code duplicated, block: B:113:0x031f A[Catch: all -> 0x0115, TryCatch #1 {all -> 0x0115, blocks: (B:5:0x004d, B:6:0x00f7, B:8:0x00fd, B:10:0x010a, B:14:0x011a, B:16:0x0124, B:17:0x012c, B:19:0x0136, B:20:0x013e, B:22:0x0148, B:23:0x0150, B:25:0x0162, B:27:0x016f, B:28:0x0191, B:30:0x0197, B:34:0x01ae, B:38:0x01c5, B:43:0x01db, B:48:0x01ed, B:53:0x0201, B:58:0x0215, B:63:0x0249, B:68:0x0258, B:70:0x0264, B:76:0x027e, B:80:0x0290, B:85:0x02a5, B:86:0x02ad, B:88:0x02b3, B:90:0x02bb, B:92:0x02c3, B:102:0x02ed, B:106:0x0303, B:110:0x0315, B:114:0x0327, B:119:0x033c, B:120:0x0344, B:122:0x034a, B:127:0x0358, B:131:0x0369, B:135:0x0375, B:136:0x037c, B:138:0x038b, B:140:0x0399, B:142:0x03a7, B:144:0x03b5, B:146:0x03cf, B:147:0x0403, B:148:0x040a, B:149:0x040b, B:150:0x0412, B:151:0x0413, B:152:0x041a, B:153:0x041b, B:154:0x0422, B:155:0x0423, B:156:0x042a, B:134:0x0371, B:130:0x0360, B:118:0x0333, B:113:0x031f, B:109:0x030d, B:105:0x02f7, B:84:0x029c, B:79:0x0288, B:62:0x0239, B:57:0x020e, B:52:0x01fa, B:47:0x01e6, B:42:0x01d0, B:37:0x01bf, B:33:0x01a4), top: B:319:0x004d }] */
    /* JADX WARN: Code duplicated, block: B:116:0x032d  */
    /* JADX WARN: Code duplicated, block: B:118:0x0333 A[Catch: all -> 0x0115, TryCatch #1 {all -> 0x0115, blocks: (B:5:0x004d, B:6:0x00f7, B:8:0x00fd, B:10:0x010a, B:14:0x011a, B:16:0x0124, B:17:0x012c, B:19:0x0136, B:20:0x013e, B:22:0x0148, B:23:0x0150, B:25:0x0162, B:27:0x016f, B:28:0x0191, B:30:0x0197, B:34:0x01ae, B:38:0x01c5, B:43:0x01db, B:48:0x01ed, B:53:0x0201, B:58:0x0215, B:63:0x0249, B:68:0x0258, B:70:0x0264, B:76:0x027e, B:80:0x0290, B:85:0x02a5, B:86:0x02ad, B:88:0x02b3, B:90:0x02bb, B:92:0x02c3, B:102:0x02ed, B:106:0x0303, B:110:0x0315, B:114:0x0327, B:119:0x033c, B:120:0x0344, B:122:0x034a, B:127:0x0358, B:131:0x0369, B:135:0x0375, B:136:0x037c, B:138:0x038b, B:140:0x0399, B:142:0x03a7, B:144:0x03b5, B:146:0x03cf, B:147:0x0403, B:148:0x040a, B:149:0x040b, B:150:0x0412, B:151:0x0413, B:152:0x041a, B:153:0x041b, B:154:0x0422, B:155:0x0423, B:156:0x042a, B:134:0x0371, B:130:0x0360, B:118:0x0333, B:113:0x031f, B:109:0x030d, B:105:0x02f7, B:84:0x029c, B:79:0x0288, B:62:0x0239, B:57:0x020e, B:52:0x01fa, B:47:0x01e6, B:42:0x01d0, B:37:0x01bf, B:33:0x01a4), top: B:319:0x004d }] */
    /* JADX WARN: Code duplicated, block: B:122:0x034a A[Catch: all -> 0x0115, TryCatch #1 {all -> 0x0115, blocks: (B:5:0x004d, B:6:0x00f7, B:8:0x00fd, B:10:0x010a, B:14:0x011a, B:16:0x0124, B:17:0x012c, B:19:0x0136, B:20:0x013e, B:22:0x0148, B:23:0x0150, B:25:0x0162, B:27:0x016f, B:28:0x0191, B:30:0x0197, B:34:0x01ae, B:38:0x01c5, B:43:0x01db, B:48:0x01ed, B:53:0x0201, B:58:0x0215, B:63:0x0249, B:68:0x0258, B:70:0x0264, B:76:0x027e, B:80:0x0290, B:85:0x02a5, B:86:0x02ad, B:88:0x02b3, B:90:0x02bb, B:92:0x02c3, B:102:0x02ed, B:106:0x0303, B:110:0x0315, B:114:0x0327, B:119:0x033c, B:120:0x0344, B:122:0x034a, B:127:0x0358, B:131:0x0369, B:135:0x0375, B:136:0x037c, B:138:0x038b, B:140:0x0399, B:142:0x03a7, B:144:0x03b5, B:146:0x03cf, B:147:0x0403, B:148:0x040a, B:149:0x040b, B:150:0x0412, B:151:0x0413, B:152:0x041a, B:153:0x041b, B:154:0x0422, B:155:0x0423, B:156:0x042a, B:134:0x0371, B:130:0x0360, B:118:0x0333, B:113:0x031f, B:109:0x030d, B:105:0x02f7, B:84:0x029c, B:79:0x0288, B:62:0x0239, B:57:0x020e, B:52:0x01fa, B:47:0x01e6, B:42:0x01d0, B:37:0x01bf, B:33:0x01a4), top: B:319:0x004d }] */
    /* JADX WARN: Code duplicated, block: B:124:0x0352  */
    /* JADX WARN: Code duplicated, block: B:125:0x0353  */
    /* JADX WARN: Code duplicated, block: B:126:0x0356  */
    /* JADX WARN: Code duplicated, block: B:129:0x035e  */
    /* JADX WARN: Code duplicated, block: B:130:0x0360 A[Catch: all -> 0x0115, TryCatch #1 {all -> 0x0115, blocks: (B:5:0x004d, B:6:0x00f7, B:8:0x00fd, B:10:0x010a, B:14:0x011a, B:16:0x0124, B:17:0x012c, B:19:0x0136, B:20:0x013e, B:22:0x0148, B:23:0x0150, B:25:0x0162, B:27:0x016f, B:28:0x0191, B:30:0x0197, B:34:0x01ae, B:38:0x01c5, B:43:0x01db, B:48:0x01ed, B:53:0x0201, B:58:0x0215, B:63:0x0249, B:68:0x0258, B:70:0x0264, B:76:0x027e, B:80:0x0290, B:85:0x02a5, B:86:0x02ad, B:88:0x02b3, B:90:0x02bb, B:92:0x02c3, B:102:0x02ed, B:106:0x0303, B:110:0x0315, B:114:0x0327, B:119:0x033c, B:120:0x0344, B:122:0x034a, B:127:0x0358, B:131:0x0369, B:135:0x0375, B:136:0x037c, B:138:0x038b, B:140:0x0399, B:142:0x03a7, B:144:0x03b5, B:146:0x03cf, B:147:0x0403, B:148:0x040a, B:149:0x040b, B:150:0x0412, B:151:0x0413, B:152:0x041a, B:153:0x041b, B:154:0x0422, B:155:0x0423, B:156:0x042a, B:134:0x0371, B:130:0x0360, B:118:0x0333, B:113:0x031f, B:109:0x030d, B:105:0x02f7, B:84:0x029c, B:79:0x0288, B:62:0x0239, B:57:0x020e, B:52:0x01fa, B:47:0x01e6, B:42:0x01d0, B:37:0x01bf, B:33:0x01a4), top: B:319:0x004d }] */
    /* JADX WARN: Code duplicated, block: B:133:0x036f  */
    /* JADX WARN: Code duplicated, block: B:134:0x0371 A[Catch: all -> 0x0115, TryCatch #1 {all -> 0x0115, blocks: (B:5:0x004d, B:6:0x00f7, B:8:0x00fd, B:10:0x010a, B:14:0x011a, B:16:0x0124, B:17:0x012c, B:19:0x0136, B:20:0x013e, B:22:0x0148, B:23:0x0150, B:25:0x0162, B:27:0x016f, B:28:0x0191, B:30:0x0197, B:34:0x01ae, B:38:0x01c5, B:43:0x01db, B:48:0x01ed, B:53:0x0201, B:58:0x0215, B:63:0x0249, B:68:0x0258, B:70:0x0264, B:76:0x027e, B:80:0x0290, B:85:0x02a5, B:86:0x02ad, B:88:0x02b3, B:90:0x02bb, B:92:0x02c3, B:102:0x02ed, B:106:0x0303, B:110:0x0315, B:114:0x0327, B:119:0x033c, B:120:0x0344, B:122:0x034a, B:127:0x0358, B:131:0x0369, B:135:0x0375, B:136:0x037c, B:138:0x038b, B:140:0x0399, B:142:0x03a7, B:144:0x03b5, B:146:0x03cf, B:147:0x0403, B:148:0x040a, B:149:0x040b, B:150:0x0412, B:151:0x0413, B:152:0x041a, B:153:0x041b, B:154:0x0422, B:155:0x0423, B:156:0x042a, B:134:0x0371, B:130:0x0360, B:118:0x0333, B:113:0x031f, B:109:0x030d, B:105:0x02f7, B:84:0x029c, B:79:0x0288, B:62:0x0239, B:57:0x020e, B:52:0x01fa, B:47:0x01e6, B:42:0x01d0, B:37:0x01bf, B:33:0x01a4), top: B:319:0x004d }] */
    /* JADX WARN: Code duplicated, block: B:138:0x038b A[Catch: all -> 0x0115, TryCatch #1 {all -> 0x0115, blocks: (B:5:0x004d, B:6:0x00f7, B:8:0x00fd, B:10:0x010a, B:14:0x011a, B:16:0x0124, B:17:0x012c, B:19:0x0136, B:20:0x013e, B:22:0x0148, B:23:0x0150, B:25:0x0162, B:27:0x016f, B:28:0x0191, B:30:0x0197, B:34:0x01ae, B:38:0x01c5, B:43:0x01db, B:48:0x01ed, B:53:0x0201, B:58:0x0215, B:63:0x0249, B:68:0x0258, B:70:0x0264, B:76:0x027e, B:80:0x0290, B:85:0x02a5, B:86:0x02ad, B:88:0x02b3, B:90:0x02bb, B:92:0x02c3, B:102:0x02ed, B:106:0x0303, B:110:0x0315, B:114:0x0327, B:119:0x033c, B:120:0x0344, B:122:0x034a, B:127:0x0358, B:131:0x0369, B:135:0x0375, B:136:0x037c, B:138:0x038b, B:140:0x0399, B:142:0x03a7, B:144:0x03b5, B:146:0x03cf, B:147:0x0403, B:148:0x040a, B:149:0x040b, B:150:0x0412, B:151:0x0413, B:152:0x041a, B:153:0x041b, B:154:0x0422, B:155:0x0423, B:156:0x042a, B:134:0x0371, B:130:0x0360, B:118:0x0333, B:113:0x031f, B:109:0x030d, B:105:0x02f7, B:84:0x029c, B:79:0x0288, B:62:0x0239, B:57:0x020e, B:52:0x01fa, B:47:0x01e6, B:42:0x01d0, B:37:0x01bf, B:33:0x01a4), top: B:319:0x004d }] */
    /* JADX WARN: Code duplicated, block: B:140:0x0399 A[Catch: all -> 0x0115, TryCatch #1 {all -> 0x0115, blocks: (B:5:0x004d, B:6:0x00f7, B:8:0x00fd, B:10:0x010a, B:14:0x011a, B:16:0x0124, B:17:0x012c, B:19:0x0136, B:20:0x013e, B:22:0x0148, B:23:0x0150, B:25:0x0162, B:27:0x016f, B:28:0x0191, B:30:0x0197, B:34:0x01ae, B:38:0x01c5, B:43:0x01db, B:48:0x01ed, B:53:0x0201, B:58:0x0215, B:63:0x0249, B:68:0x0258, B:70:0x0264, B:76:0x027e, B:80:0x0290, B:85:0x02a5, B:86:0x02ad, B:88:0x02b3, B:90:0x02bb, B:92:0x02c3, B:102:0x02ed, B:106:0x0303, B:110:0x0315, B:114:0x0327, B:119:0x033c, B:120:0x0344, B:122:0x034a, B:127:0x0358, B:131:0x0369, B:135:0x0375, B:136:0x037c, B:138:0x038b, B:140:0x0399, B:142:0x03a7, B:144:0x03b5, B:146:0x03cf, B:147:0x0403, B:148:0x040a, B:149:0x040b, B:150:0x0412, B:151:0x0413, B:152:0x041a, B:153:0x041b, B:154:0x0422, B:155:0x0423, B:156:0x042a, B:134:0x0371, B:130:0x0360, B:118:0x0333, B:113:0x031f, B:109:0x030d, B:105:0x02f7, B:84:0x029c, B:79:0x0288, B:62:0x0239, B:57:0x020e, B:52:0x01fa, B:47:0x01e6, B:42:0x01d0, B:37:0x01bf, B:33:0x01a4), top: B:319:0x004d }] */
    /* JADX WARN: Code duplicated, block: B:142:0x03a7 A[Catch: all -> 0x0115, TryCatch #1 {all -> 0x0115, blocks: (B:5:0x004d, B:6:0x00f7, B:8:0x00fd, B:10:0x010a, B:14:0x011a, B:16:0x0124, B:17:0x012c, B:19:0x0136, B:20:0x013e, B:22:0x0148, B:23:0x0150, B:25:0x0162, B:27:0x016f, B:28:0x0191, B:30:0x0197, B:34:0x01ae, B:38:0x01c5, B:43:0x01db, B:48:0x01ed, B:53:0x0201, B:58:0x0215, B:63:0x0249, B:68:0x0258, B:70:0x0264, B:76:0x027e, B:80:0x0290, B:85:0x02a5, B:86:0x02ad, B:88:0x02b3, B:90:0x02bb, B:92:0x02c3, B:102:0x02ed, B:106:0x0303, B:110:0x0315, B:114:0x0327, B:119:0x033c, B:120:0x0344, B:122:0x034a, B:127:0x0358, B:131:0x0369, B:135:0x0375, B:136:0x037c, B:138:0x038b, B:140:0x0399, B:142:0x03a7, B:144:0x03b5, B:146:0x03cf, B:147:0x0403, B:148:0x040a, B:149:0x040b, B:150:0x0412, B:151:0x0413, B:152:0x041a, B:153:0x041b, B:154:0x0422, B:155:0x0423, B:156:0x042a, B:134:0x0371, B:130:0x0360, B:118:0x0333, B:113:0x031f, B:109:0x030d, B:105:0x02f7, B:84:0x029c, B:79:0x0288, B:62:0x0239, B:57:0x020e, B:52:0x01fa, B:47:0x01e6, B:42:0x01d0, B:37:0x01bf, B:33:0x01a4), top: B:319:0x004d }] */
    /* JADX WARN: Code duplicated, block: B:144:0x03b5 A[Catch: all -> 0x0115, TryCatch #1 {all -> 0x0115, blocks: (B:5:0x004d, B:6:0x00f7, B:8:0x00fd, B:10:0x010a, B:14:0x011a, B:16:0x0124, B:17:0x012c, B:19:0x0136, B:20:0x013e, B:22:0x0148, B:23:0x0150, B:25:0x0162, B:27:0x016f, B:28:0x0191, B:30:0x0197, B:34:0x01ae, B:38:0x01c5, B:43:0x01db, B:48:0x01ed, B:53:0x0201, B:58:0x0215, B:63:0x0249, B:68:0x0258, B:70:0x0264, B:76:0x027e, B:80:0x0290, B:85:0x02a5, B:86:0x02ad, B:88:0x02b3, B:90:0x02bb, B:92:0x02c3, B:102:0x02ed, B:106:0x0303, B:110:0x0315, B:114:0x0327, B:119:0x033c, B:120:0x0344, B:122:0x034a, B:127:0x0358, B:131:0x0369, B:135:0x0375, B:136:0x037c, B:138:0x038b, B:140:0x0399, B:142:0x03a7, B:144:0x03b5, B:146:0x03cf, B:147:0x0403, B:148:0x040a, B:149:0x040b, B:150:0x0412, B:151:0x0413, B:152:0x041a, B:153:0x041b, B:154:0x0422, B:155:0x0423, B:156:0x042a, B:134:0x0371, B:130:0x0360, B:118:0x0333, B:113:0x031f, B:109:0x030d, B:105:0x02f7, B:84:0x029c, B:79:0x0288, B:62:0x0239, B:57:0x020e, B:52:0x01fa, B:47:0x01e6, B:42:0x01d0, B:37:0x01bf, B:33:0x01a4), top: B:319:0x004d }] */
    /* JADX WARN: Code duplicated, block: B:146:0x03cf A[Catch: all -> 0x0115, LOOP:1: B:28:0x0191->B:146:0x03cf, LOOP_END, TryCatch #1 {all -> 0x0115, blocks: (B:5:0x004d, B:6:0x00f7, B:8:0x00fd, B:10:0x010a, B:14:0x011a, B:16:0x0124, B:17:0x012c, B:19:0x0136, B:20:0x013e, B:22:0x0148, B:23:0x0150, B:25:0x0162, B:27:0x016f, B:28:0x0191, B:30:0x0197, B:34:0x01ae, B:38:0x01c5, B:43:0x01db, B:48:0x01ed, B:53:0x0201, B:58:0x0215, B:63:0x0249, B:68:0x0258, B:70:0x0264, B:76:0x027e, B:80:0x0290, B:85:0x02a5, B:86:0x02ad, B:88:0x02b3, B:90:0x02bb, B:92:0x02c3, B:102:0x02ed, B:106:0x0303, B:110:0x0315, B:114:0x0327, B:119:0x033c, B:120:0x0344, B:122:0x034a, B:127:0x0358, B:131:0x0369, B:135:0x0375, B:136:0x037c, B:138:0x038b, B:140:0x0399, B:142:0x03a7, B:144:0x03b5, B:146:0x03cf, B:147:0x0403, B:148:0x040a, B:149:0x040b, B:150:0x0412, B:151:0x0413, B:152:0x041a, B:153:0x041b, B:154:0x0422, B:155:0x0423, B:156:0x042a, B:134:0x0371, B:130:0x0360, B:118:0x0333, B:113:0x031f, B:109:0x030d, B:105:0x02f7, B:84:0x029c, B:79:0x0288, B:62:0x0239, B:57:0x020e, B:52:0x01fa, B:47:0x01e6, B:42:0x01d0, B:37:0x01bf, B:33:0x01a4), top: B:319:0x004d }] */
    /* JADX WARN: Code duplicated, block: B:245:0x06b2 A[Catch: all -> 0x0513, TryCatch #0 {all -> 0x0513, blocks: (B:162:0x044b, B:163:0x04f5, B:165:0x04fb, B:167:0x0508, B:171:0x0518, B:173:0x0522, B:174:0x052a, B:176:0x0534, B:177:0x053c, B:179:0x0546, B:180:0x054e, B:182:0x0560, B:184:0x056d, B:185:0x058f, B:187:0x0595, B:191:0x05ac, B:195:0x05c3, B:200:0x05d9, B:205:0x05eb, B:210:0x05ff, B:215:0x0613, B:220:0x0648, B:225:0x0657, B:227:0x0663, B:233:0x067d, B:237:0x068f, B:242:0x06a4, B:243:0x06ac, B:245:0x06b2, B:247:0x06ba, B:249:0x06c2, B:259:0x06ec, B:263:0x0702, B:267:0x0714, B:271:0x0726, B:276:0x073b, B:277:0x0743, B:279:0x0749, B:284:0x0757, B:288:0x0768, B:292:0x0774, B:293:0x077b, B:295:0x078a, B:297:0x0798, B:299:0x07a6, B:301:0x07b4, B:303:0x07ce, B:304:0x0804, B:305:0x080b, B:306:0x080c, B:307:0x0813, B:308:0x0814, B:309:0x081b, B:310:0x081c, B:311:0x0823, B:312:0x0824, B:313:0x082b, B:291:0x0770, B:287:0x075f, B:275:0x0732, B:270:0x071e, B:266:0x070c, B:262:0x06f6, B:241:0x069b, B:236:0x0687, B:219:0x0638, B:214:0x060c, B:209:0x05f8, B:204:0x05e4, B:199:0x05ce, B:194:0x05bd, B:190:0x05a2), top: B:318:0x044b }] */
    /* JADX WARN: Code duplicated, block: B:247:0x06ba A[Catch: all -> 0x0513, TryCatch #0 {all -> 0x0513, blocks: (B:162:0x044b, B:163:0x04f5, B:165:0x04fb, B:167:0x0508, B:171:0x0518, B:173:0x0522, B:174:0x052a, B:176:0x0534, B:177:0x053c, B:179:0x0546, B:180:0x054e, B:182:0x0560, B:184:0x056d, B:185:0x058f, B:187:0x0595, B:191:0x05ac, B:195:0x05c3, B:200:0x05d9, B:205:0x05eb, B:210:0x05ff, B:215:0x0613, B:220:0x0648, B:225:0x0657, B:227:0x0663, B:233:0x067d, B:237:0x068f, B:242:0x06a4, B:243:0x06ac, B:245:0x06b2, B:247:0x06ba, B:249:0x06c2, B:259:0x06ec, B:263:0x0702, B:267:0x0714, B:271:0x0726, B:276:0x073b, B:277:0x0743, B:279:0x0749, B:284:0x0757, B:288:0x0768, B:292:0x0774, B:293:0x077b, B:295:0x078a, B:297:0x0798, B:299:0x07a6, B:301:0x07b4, B:303:0x07ce, B:304:0x0804, B:305:0x080b, B:306:0x080c, B:307:0x0813, B:308:0x0814, B:309:0x081b, B:310:0x081c, B:311:0x0823, B:312:0x0824, B:313:0x082b, B:291:0x0770, B:287:0x075f, B:275:0x0732, B:270:0x071e, B:266:0x070c, B:262:0x06f6, B:241:0x069b, B:236:0x0687, B:219:0x0638, B:214:0x060c, B:209:0x05f8, B:204:0x05e4, B:199:0x05ce, B:194:0x05bd, B:190:0x05a2), top: B:318:0x044b }] */
    /* JADX WARN: Code duplicated, block: B:249:0x06c2 A[Catch: all -> 0x0513, TryCatch #0 {all -> 0x0513, blocks: (B:162:0x044b, B:163:0x04f5, B:165:0x04fb, B:167:0x0508, B:171:0x0518, B:173:0x0522, B:174:0x052a, B:176:0x0534, B:177:0x053c, B:179:0x0546, B:180:0x054e, B:182:0x0560, B:184:0x056d, B:185:0x058f, B:187:0x0595, B:191:0x05ac, B:195:0x05c3, B:200:0x05d9, B:205:0x05eb, B:210:0x05ff, B:215:0x0613, B:220:0x0648, B:225:0x0657, B:227:0x0663, B:233:0x067d, B:237:0x068f, B:242:0x06a4, B:243:0x06ac, B:245:0x06b2, B:247:0x06ba, B:249:0x06c2, B:259:0x06ec, B:263:0x0702, B:267:0x0714, B:271:0x0726, B:276:0x073b, B:277:0x0743, B:279:0x0749, B:284:0x0757, B:288:0x0768, B:292:0x0774, B:293:0x077b, B:295:0x078a, B:297:0x0798, B:299:0x07a6, B:301:0x07b4, B:303:0x07ce, B:304:0x0804, B:305:0x080b, B:306:0x080c, B:307:0x0813, B:308:0x0814, B:309:0x081b, B:310:0x081c, B:311:0x0823, B:312:0x0824, B:313:0x082b, B:291:0x0770, B:287:0x075f, B:275:0x0732, B:270:0x071e, B:266:0x070c, B:262:0x06f6, B:241:0x069b, B:236:0x0687, B:219:0x0638, B:214:0x060c, B:209:0x05f8, B:204:0x05e4, B:199:0x05ce, B:194:0x05bd, B:190:0x05a2), top: B:318:0x044b }] */
    /* JADX WARN: Code duplicated, block: B:251:0x06cc  */
    /* JADX WARN: Code duplicated, block: B:252:0x06cd  */
    /* JADX WARN: Code duplicated, block: B:254:0x06dd  */
    /* JADX WARN: Code duplicated, block: B:256:0x06e2  */
    /* JADX WARN: Code duplicated, block: B:258:0x06e7  */
    /* JADX WARN: Code duplicated, block: B:261:0x06f2  */
    /* JADX WARN: Code duplicated, block: B:262:0x06f6 A[Catch: all -> 0x0513, TryCatch #0 {all -> 0x0513, blocks: (B:162:0x044b, B:163:0x04f5, B:165:0x04fb, B:167:0x0508, B:171:0x0518, B:173:0x0522, B:174:0x052a, B:176:0x0534, B:177:0x053c, B:179:0x0546, B:180:0x054e, B:182:0x0560, B:184:0x056d, B:185:0x058f, B:187:0x0595, B:191:0x05ac, B:195:0x05c3, B:200:0x05d9, B:205:0x05eb, B:210:0x05ff, B:215:0x0613, B:220:0x0648, B:225:0x0657, B:227:0x0663, B:233:0x067d, B:237:0x068f, B:242:0x06a4, B:243:0x06ac, B:245:0x06b2, B:247:0x06ba, B:249:0x06c2, B:259:0x06ec, B:263:0x0702, B:267:0x0714, B:271:0x0726, B:276:0x073b, B:277:0x0743, B:279:0x0749, B:284:0x0757, B:288:0x0768, B:292:0x0774, B:293:0x077b, B:295:0x078a, B:297:0x0798, B:299:0x07a6, B:301:0x07b4, B:303:0x07ce, B:304:0x0804, B:305:0x080b, B:306:0x080c, B:307:0x0813, B:308:0x0814, B:309:0x081b, B:310:0x081c, B:311:0x0823, B:312:0x0824, B:313:0x082b, B:291:0x0770, B:287:0x075f, B:275:0x0732, B:270:0x071e, B:266:0x070c, B:262:0x06f6, B:241:0x069b, B:236:0x0687, B:219:0x0638, B:214:0x060c, B:209:0x05f8, B:204:0x05e4, B:199:0x05ce, B:194:0x05bd, B:190:0x05a2), top: B:318:0x044b }] */
    /* JADX WARN: Code duplicated, block: B:265:0x0708  */
    /* JADX WARN: Code duplicated, block: B:266:0x070c A[Catch: all -> 0x0513, TryCatch #0 {all -> 0x0513, blocks: (B:162:0x044b, B:163:0x04f5, B:165:0x04fb, B:167:0x0508, B:171:0x0518, B:173:0x0522, B:174:0x052a, B:176:0x0534, B:177:0x053c, B:179:0x0546, B:180:0x054e, B:182:0x0560, B:184:0x056d, B:185:0x058f, B:187:0x0595, B:191:0x05ac, B:195:0x05c3, B:200:0x05d9, B:205:0x05eb, B:210:0x05ff, B:215:0x0613, B:220:0x0648, B:225:0x0657, B:227:0x0663, B:233:0x067d, B:237:0x068f, B:242:0x06a4, B:243:0x06ac, B:245:0x06b2, B:247:0x06ba, B:249:0x06c2, B:259:0x06ec, B:263:0x0702, B:267:0x0714, B:271:0x0726, B:276:0x073b, B:277:0x0743, B:279:0x0749, B:284:0x0757, B:288:0x0768, B:292:0x0774, B:293:0x077b, B:295:0x078a, B:297:0x0798, B:299:0x07a6, B:301:0x07b4, B:303:0x07ce, B:304:0x0804, B:305:0x080b, B:306:0x080c, B:307:0x0813, B:308:0x0814, B:309:0x081b, B:310:0x081c, B:311:0x0823, B:312:0x0824, B:313:0x082b, B:291:0x0770, B:287:0x075f, B:275:0x0732, B:270:0x071e, B:266:0x070c, B:262:0x06f6, B:241:0x069b, B:236:0x0687, B:219:0x0638, B:214:0x060c, B:209:0x05f8, B:204:0x05e4, B:199:0x05ce, B:194:0x05bd, B:190:0x05a2), top: B:318:0x044b }] */
    /* JADX WARN: Code duplicated, block: B:269:0x071a  */
    /* JADX WARN: Code duplicated, block: B:270:0x071e A[Catch: all -> 0x0513, TryCatch #0 {all -> 0x0513, blocks: (B:162:0x044b, B:163:0x04f5, B:165:0x04fb, B:167:0x0508, B:171:0x0518, B:173:0x0522, B:174:0x052a, B:176:0x0534, B:177:0x053c, B:179:0x0546, B:180:0x054e, B:182:0x0560, B:184:0x056d, B:185:0x058f, B:187:0x0595, B:191:0x05ac, B:195:0x05c3, B:200:0x05d9, B:205:0x05eb, B:210:0x05ff, B:215:0x0613, B:220:0x0648, B:225:0x0657, B:227:0x0663, B:233:0x067d, B:237:0x068f, B:242:0x06a4, B:243:0x06ac, B:245:0x06b2, B:247:0x06ba, B:249:0x06c2, B:259:0x06ec, B:263:0x0702, B:267:0x0714, B:271:0x0726, B:276:0x073b, B:277:0x0743, B:279:0x0749, B:284:0x0757, B:288:0x0768, B:292:0x0774, B:293:0x077b, B:295:0x078a, B:297:0x0798, B:299:0x07a6, B:301:0x07b4, B:303:0x07ce, B:304:0x0804, B:305:0x080b, B:306:0x080c, B:307:0x0813, B:308:0x0814, B:309:0x081b, B:310:0x081c, B:311:0x0823, B:312:0x0824, B:313:0x082b, B:291:0x0770, B:287:0x075f, B:275:0x0732, B:270:0x071e, B:266:0x070c, B:262:0x06f6, B:241:0x069b, B:236:0x0687, B:219:0x0638, B:214:0x060c, B:209:0x05f8, B:204:0x05e4, B:199:0x05ce, B:194:0x05bd, B:190:0x05a2), top: B:318:0x044b }] */
    /* JADX WARN: Code duplicated, block: B:273:0x072c  */
    /* JADX WARN: Code duplicated, block: B:275:0x0732 A[Catch: all -> 0x0513, TryCatch #0 {all -> 0x0513, blocks: (B:162:0x044b, B:163:0x04f5, B:165:0x04fb, B:167:0x0508, B:171:0x0518, B:173:0x0522, B:174:0x052a, B:176:0x0534, B:177:0x053c, B:179:0x0546, B:180:0x054e, B:182:0x0560, B:184:0x056d, B:185:0x058f, B:187:0x0595, B:191:0x05ac, B:195:0x05c3, B:200:0x05d9, B:205:0x05eb, B:210:0x05ff, B:215:0x0613, B:220:0x0648, B:225:0x0657, B:227:0x0663, B:233:0x067d, B:237:0x068f, B:242:0x06a4, B:243:0x06ac, B:245:0x06b2, B:247:0x06ba, B:249:0x06c2, B:259:0x06ec, B:263:0x0702, B:267:0x0714, B:271:0x0726, B:276:0x073b, B:277:0x0743, B:279:0x0749, B:284:0x0757, B:288:0x0768, B:292:0x0774, B:293:0x077b, B:295:0x078a, B:297:0x0798, B:299:0x07a6, B:301:0x07b4, B:303:0x07ce, B:304:0x0804, B:305:0x080b, B:306:0x080c, B:307:0x0813, B:308:0x0814, B:309:0x081b, B:310:0x081c, B:311:0x0823, B:312:0x0824, B:313:0x082b, B:291:0x0770, B:287:0x075f, B:275:0x0732, B:270:0x071e, B:266:0x070c, B:262:0x06f6, B:241:0x069b, B:236:0x0687, B:219:0x0638, B:214:0x060c, B:209:0x05f8, B:204:0x05e4, B:199:0x05ce, B:194:0x05bd, B:190:0x05a2), top: B:318:0x044b }] */
    /* JADX WARN: Code duplicated, block: B:279:0x0749 A[Catch: all -> 0x0513, TryCatch #0 {all -> 0x0513, blocks: (B:162:0x044b, B:163:0x04f5, B:165:0x04fb, B:167:0x0508, B:171:0x0518, B:173:0x0522, B:174:0x052a, B:176:0x0534, B:177:0x053c, B:179:0x0546, B:180:0x054e, B:182:0x0560, B:184:0x056d, B:185:0x058f, B:187:0x0595, B:191:0x05ac, B:195:0x05c3, B:200:0x05d9, B:205:0x05eb, B:210:0x05ff, B:215:0x0613, B:220:0x0648, B:225:0x0657, B:227:0x0663, B:233:0x067d, B:237:0x068f, B:242:0x06a4, B:243:0x06ac, B:245:0x06b2, B:247:0x06ba, B:249:0x06c2, B:259:0x06ec, B:263:0x0702, B:267:0x0714, B:271:0x0726, B:276:0x073b, B:277:0x0743, B:279:0x0749, B:284:0x0757, B:288:0x0768, B:292:0x0774, B:293:0x077b, B:295:0x078a, B:297:0x0798, B:299:0x07a6, B:301:0x07b4, B:303:0x07ce, B:304:0x0804, B:305:0x080b, B:306:0x080c, B:307:0x0813, B:308:0x0814, B:309:0x081b, B:310:0x081c, B:311:0x0823, B:312:0x0824, B:313:0x082b, B:291:0x0770, B:287:0x075f, B:275:0x0732, B:270:0x071e, B:266:0x070c, B:262:0x06f6, B:241:0x069b, B:236:0x0687, B:219:0x0638, B:214:0x060c, B:209:0x05f8, B:204:0x05e4, B:199:0x05ce, B:194:0x05bd, B:190:0x05a2), top: B:318:0x044b }] */
    /* JADX WARN: Code duplicated, block: B:281:0x0751  */
    /* JADX WARN: Code duplicated, block: B:282:0x0752  */
    /* JADX WARN: Code duplicated, block: B:283:0x0755  */
    /* JADX WARN: Code duplicated, block: B:286:0x075d  */
    /* JADX WARN: Code duplicated, block: B:287:0x075f A[Catch: all -> 0x0513, TryCatch #0 {all -> 0x0513, blocks: (B:162:0x044b, B:163:0x04f5, B:165:0x04fb, B:167:0x0508, B:171:0x0518, B:173:0x0522, B:174:0x052a, B:176:0x0534, B:177:0x053c, B:179:0x0546, B:180:0x054e, B:182:0x0560, B:184:0x056d, B:185:0x058f, B:187:0x0595, B:191:0x05ac, B:195:0x05c3, B:200:0x05d9, B:205:0x05eb, B:210:0x05ff, B:215:0x0613, B:220:0x0648, B:225:0x0657, B:227:0x0663, B:233:0x067d, B:237:0x068f, B:242:0x06a4, B:243:0x06ac, B:245:0x06b2, B:247:0x06ba, B:249:0x06c2, B:259:0x06ec, B:263:0x0702, B:267:0x0714, B:271:0x0726, B:276:0x073b, B:277:0x0743, B:279:0x0749, B:284:0x0757, B:288:0x0768, B:292:0x0774, B:293:0x077b, B:295:0x078a, B:297:0x0798, B:299:0x07a6, B:301:0x07b4, B:303:0x07ce, B:304:0x0804, B:305:0x080b, B:306:0x080c, B:307:0x0813, B:308:0x0814, B:309:0x081b, B:310:0x081c, B:311:0x0823, B:312:0x0824, B:313:0x082b, B:291:0x0770, B:287:0x075f, B:275:0x0732, B:270:0x071e, B:266:0x070c, B:262:0x06f6, B:241:0x069b, B:236:0x0687, B:219:0x0638, B:214:0x060c, B:209:0x05f8, B:204:0x05e4, B:199:0x05ce, B:194:0x05bd, B:190:0x05a2), top: B:318:0x044b }] */
    /* JADX WARN: Code duplicated, block: B:290:0x076e  */
    /* JADX WARN: Code duplicated, block: B:291:0x0770 A[Catch: all -> 0x0513, TryCatch #0 {all -> 0x0513, blocks: (B:162:0x044b, B:163:0x04f5, B:165:0x04fb, B:167:0x0508, B:171:0x0518, B:173:0x0522, B:174:0x052a, B:176:0x0534, B:177:0x053c, B:179:0x0546, B:180:0x054e, B:182:0x0560, B:184:0x056d, B:185:0x058f, B:187:0x0595, B:191:0x05ac, B:195:0x05c3, B:200:0x05d9, B:205:0x05eb, B:210:0x05ff, B:215:0x0613, B:220:0x0648, B:225:0x0657, B:227:0x0663, B:233:0x067d, B:237:0x068f, B:242:0x06a4, B:243:0x06ac, B:245:0x06b2, B:247:0x06ba, B:249:0x06c2, B:259:0x06ec, B:263:0x0702, B:267:0x0714, B:271:0x0726, B:276:0x073b, B:277:0x0743, B:279:0x0749, B:284:0x0757, B:288:0x0768, B:292:0x0774, B:293:0x077b, B:295:0x078a, B:297:0x0798, B:299:0x07a6, B:301:0x07b4, B:303:0x07ce, B:304:0x0804, B:305:0x080b, B:306:0x080c, B:307:0x0813, B:308:0x0814, B:309:0x081b, B:310:0x081c, B:311:0x0823, B:312:0x0824, B:313:0x082b, B:291:0x0770, B:287:0x075f, B:275:0x0732, B:270:0x071e, B:266:0x070c, B:262:0x06f6, B:241:0x069b, B:236:0x0687, B:219:0x0638, B:214:0x060c, B:209:0x05f8, B:204:0x05e4, B:199:0x05ce, B:194:0x05bd, B:190:0x05a2), top: B:318:0x044b }] */
    /* JADX WARN: Code duplicated, block: B:295:0x078a A[Catch: all -> 0x0513, TryCatch #0 {all -> 0x0513, blocks: (B:162:0x044b, B:163:0x04f5, B:165:0x04fb, B:167:0x0508, B:171:0x0518, B:173:0x0522, B:174:0x052a, B:176:0x0534, B:177:0x053c, B:179:0x0546, B:180:0x054e, B:182:0x0560, B:184:0x056d, B:185:0x058f, B:187:0x0595, B:191:0x05ac, B:195:0x05c3, B:200:0x05d9, B:205:0x05eb, B:210:0x05ff, B:215:0x0613, B:220:0x0648, B:225:0x0657, B:227:0x0663, B:233:0x067d, B:237:0x068f, B:242:0x06a4, B:243:0x06ac, B:245:0x06b2, B:247:0x06ba, B:249:0x06c2, B:259:0x06ec, B:263:0x0702, B:267:0x0714, B:271:0x0726, B:276:0x073b, B:277:0x0743, B:279:0x0749, B:284:0x0757, B:288:0x0768, B:292:0x0774, B:293:0x077b, B:295:0x078a, B:297:0x0798, B:299:0x07a6, B:301:0x07b4, B:303:0x07ce, B:304:0x0804, B:305:0x080b, B:306:0x080c, B:307:0x0813, B:308:0x0814, B:309:0x081b, B:310:0x081c, B:311:0x0823, B:312:0x0824, B:313:0x082b, B:291:0x0770, B:287:0x075f, B:275:0x0732, B:270:0x071e, B:266:0x070c, B:262:0x06f6, B:241:0x069b, B:236:0x0687, B:219:0x0638, B:214:0x060c, B:209:0x05f8, B:204:0x05e4, B:199:0x05ce, B:194:0x05bd, B:190:0x05a2), top: B:318:0x044b }] */
    /* JADX WARN: Code duplicated, block: B:297:0x0798 A[Catch: all -> 0x0513, TryCatch #0 {all -> 0x0513, blocks: (B:162:0x044b, B:163:0x04f5, B:165:0x04fb, B:167:0x0508, B:171:0x0518, B:173:0x0522, B:174:0x052a, B:176:0x0534, B:177:0x053c, B:179:0x0546, B:180:0x054e, B:182:0x0560, B:184:0x056d, B:185:0x058f, B:187:0x0595, B:191:0x05ac, B:195:0x05c3, B:200:0x05d9, B:205:0x05eb, B:210:0x05ff, B:215:0x0613, B:220:0x0648, B:225:0x0657, B:227:0x0663, B:233:0x067d, B:237:0x068f, B:242:0x06a4, B:243:0x06ac, B:245:0x06b2, B:247:0x06ba, B:249:0x06c2, B:259:0x06ec, B:263:0x0702, B:267:0x0714, B:271:0x0726, B:276:0x073b, B:277:0x0743, B:279:0x0749, B:284:0x0757, B:288:0x0768, B:292:0x0774, B:293:0x077b, B:295:0x078a, B:297:0x0798, B:299:0x07a6, B:301:0x07b4, B:303:0x07ce, B:304:0x0804, B:305:0x080b, B:306:0x080c, B:307:0x0813, B:308:0x0814, B:309:0x081b, B:310:0x081c, B:311:0x0823, B:312:0x0824, B:313:0x082b, B:291:0x0770, B:287:0x075f, B:275:0x0732, B:270:0x071e, B:266:0x070c, B:262:0x06f6, B:241:0x069b, B:236:0x0687, B:219:0x0638, B:214:0x060c, B:209:0x05f8, B:204:0x05e4, B:199:0x05ce, B:194:0x05bd, B:190:0x05a2), top: B:318:0x044b }] */
    /* JADX WARN: Code duplicated, block: B:299:0x07a6 A[Catch: all -> 0x0513, TryCatch #0 {all -> 0x0513, blocks: (B:162:0x044b, B:163:0x04f5, B:165:0x04fb, B:167:0x0508, B:171:0x0518, B:173:0x0522, B:174:0x052a, B:176:0x0534, B:177:0x053c, B:179:0x0546, B:180:0x054e, B:182:0x0560, B:184:0x056d, B:185:0x058f, B:187:0x0595, B:191:0x05ac, B:195:0x05c3, B:200:0x05d9, B:205:0x05eb, B:210:0x05ff, B:215:0x0613, B:220:0x0648, B:225:0x0657, B:227:0x0663, B:233:0x067d, B:237:0x068f, B:242:0x06a4, B:243:0x06ac, B:245:0x06b2, B:247:0x06ba, B:249:0x06c2, B:259:0x06ec, B:263:0x0702, B:267:0x0714, B:271:0x0726, B:276:0x073b, B:277:0x0743, B:279:0x0749, B:284:0x0757, B:288:0x0768, B:292:0x0774, B:293:0x077b, B:295:0x078a, B:297:0x0798, B:299:0x07a6, B:301:0x07b4, B:303:0x07ce, B:304:0x0804, B:305:0x080b, B:306:0x080c, B:307:0x0813, B:308:0x0814, B:309:0x081b, B:310:0x081c, B:311:0x0823, B:312:0x0824, B:313:0x082b, B:291:0x0770, B:287:0x075f, B:275:0x0732, B:270:0x071e, B:266:0x070c, B:262:0x06f6, B:241:0x069b, B:236:0x0687, B:219:0x0638, B:214:0x060c, B:209:0x05f8, B:204:0x05e4, B:199:0x05ce, B:194:0x05bd, B:190:0x05a2), top: B:318:0x044b }] */
    /* JADX WARN: Code duplicated, block: B:301:0x07b4 A[Catch: all -> 0x0513, TryCatch #0 {all -> 0x0513, blocks: (B:162:0x044b, B:163:0x04f5, B:165:0x04fb, B:167:0x0508, B:171:0x0518, B:173:0x0522, B:174:0x052a, B:176:0x0534, B:177:0x053c, B:179:0x0546, B:180:0x054e, B:182:0x0560, B:184:0x056d, B:185:0x058f, B:187:0x0595, B:191:0x05ac, B:195:0x05c3, B:200:0x05d9, B:205:0x05eb, B:210:0x05ff, B:215:0x0613, B:220:0x0648, B:225:0x0657, B:227:0x0663, B:233:0x067d, B:237:0x068f, B:242:0x06a4, B:243:0x06ac, B:245:0x06b2, B:247:0x06ba, B:249:0x06c2, B:259:0x06ec, B:263:0x0702, B:267:0x0714, B:271:0x0726, B:276:0x073b, B:277:0x0743, B:279:0x0749, B:284:0x0757, B:288:0x0768, B:292:0x0774, B:293:0x077b, B:295:0x078a, B:297:0x0798, B:299:0x07a6, B:301:0x07b4, B:303:0x07ce, B:304:0x0804, B:305:0x080b, B:306:0x080c, B:307:0x0813, B:308:0x0814, B:309:0x081b, B:310:0x081c, B:311:0x0823, B:312:0x0824, B:313:0x082b, B:291:0x0770, B:287:0x075f, B:275:0x0732, B:270:0x071e, B:266:0x070c, B:262:0x06f6, B:241:0x069b, B:236:0x0687, B:219:0x0638, B:214:0x060c, B:209:0x05f8, B:204:0x05e4, B:199:0x05ce, B:194:0x05bd, B:190:0x05a2), top: B:318:0x044b }] */
    /* JADX WARN: Code duplicated, block: B:303:0x07ce A[Catch: all -> 0x0513, LOOP:3: B:185:0x058f->B:303:0x07ce, LOOP_END, TryCatch #0 {all -> 0x0513, blocks: (B:162:0x044b, B:163:0x04f5, B:165:0x04fb, B:167:0x0508, B:171:0x0518, B:173:0x0522, B:174:0x052a, B:176:0x0534, B:177:0x053c, B:179:0x0546, B:180:0x054e, B:182:0x0560, B:184:0x056d, B:185:0x058f, B:187:0x0595, B:191:0x05ac, B:195:0x05c3, B:200:0x05d9, B:205:0x05eb, B:210:0x05ff, B:215:0x0613, B:220:0x0648, B:225:0x0657, B:227:0x0663, B:233:0x067d, B:237:0x068f, B:242:0x06a4, B:243:0x06ac, B:245:0x06b2, B:247:0x06ba, B:249:0x06c2, B:259:0x06ec, B:263:0x0702, B:267:0x0714, B:271:0x0726, B:276:0x073b, B:277:0x0743, B:279:0x0749, B:284:0x0757, B:288:0x0768, B:292:0x0774, B:293:0x077b, B:295:0x078a, B:297:0x0798, B:299:0x07a6, B:301:0x07b4, B:303:0x07ce, B:304:0x0804, B:305:0x080b, B:306:0x080c, B:307:0x0813, B:308:0x0814, B:309:0x081b, B:310:0x081c, B:311:0x0823, B:312:0x0824, B:313:0x082b, B:291:0x0770, B:287:0x075f, B:275:0x0732, B:270:0x071e, B:266:0x070c, B:262:0x06f6, B:241:0x069b, B:236:0x0687, B:219:0x0638, B:214:0x060c, B:209:0x05f8, B:204:0x05e4, B:199:0x05ce, B:194:0x05bd, B:190:0x05a2), top: B:318:0x044b }] */
    /* JADX WARN: Code duplicated, block: B:324:0x0423 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:325:0x041b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:326:0x0413 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:327:0x040b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:328:0x0403 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:332:0x0824 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:333:0x081c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:334:0x0814 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:335:0x080c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:336:0x0804 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x02b3 A[Catch: all -> 0x0115, TryCatch #1 {all -> 0x0115, blocks: (B:5:0x004d, B:6:0x00f7, B:8:0x00fd, B:10:0x010a, B:14:0x011a, B:16:0x0124, B:17:0x012c, B:19:0x0136, B:20:0x013e, B:22:0x0148, B:23:0x0150, B:25:0x0162, B:27:0x016f, B:28:0x0191, B:30:0x0197, B:34:0x01ae, B:38:0x01c5, B:43:0x01db, B:48:0x01ed, B:53:0x0201, B:58:0x0215, B:63:0x0249, B:68:0x0258, B:70:0x0264, B:76:0x027e, B:80:0x0290, B:85:0x02a5, B:86:0x02ad, B:88:0x02b3, B:90:0x02bb, B:92:0x02c3, B:102:0x02ed, B:106:0x0303, B:110:0x0315, B:114:0x0327, B:119:0x033c, B:120:0x0344, B:122:0x034a, B:127:0x0358, B:131:0x0369, B:135:0x0375, B:136:0x037c, B:138:0x038b, B:140:0x0399, B:142:0x03a7, B:144:0x03b5, B:146:0x03cf, B:147:0x0403, B:148:0x040a, B:149:0x040b, B:150:0x0412, B:151:0x0413, B:152:0x041a, B:153:0x041b, B:154:0x0422, B:155:0x0423, B:156:0x042a, B:134:0x0371, B:130:0x0360, B:118:0x0333, B:113:0x031f, B:109:0x030d, B:105:0x02f7, B:84:0x029c, B:79:0x0288, B:62:0x0239, B:57:0x020e, B:52:0x01fa, B:47:0x01e6, B:42:0x01d0, B:37:0x01bf, B:33:0x01a4), top: B:319:0x004d }] */
    /* JADX WARN: Code duplicated, block: B:90:0x02bb A[Catch: all -> 0x0115, TryCatch #1 {all -> 0x0115, blocks: (B:5:0x004d, B:6:0x00f7, B:8:0x00fd, B:10:0x010a, B:14:0x011a, B:16:0x0124, B:17:0x012c, B:19:0x0136, B:20:0x013e, B:22:0x0148, B:23:0x0150, B:25:0x0162, B:27:0x016f, B:28:0x0191, B:30:0x0197, B:34:0x01ae, B:38:0x01c5, B:43:0x01db, B:48:0x01ed, B:53:0x0201, B:58:0x0215, B:63:0x0249, B:68:0x0258, B:70:0x0264, B:76:0x027e, B:80:0x0290, B:85:0x02a5, B:86:0x02ad, B:88:0x02b3, B:90:0x02bb, B:92:0x02c3, B:102:0x02ed, B:106:0x0303, B:110:0x0315, B:114:0x0327, B:119:0x033c, B:120:0x0344, B:122:0x034a, B:127:0x0358, B:131:0x0369, B:135:0x0375, B:136:0x037c, B:138:0x038b, B:140:0x0399, B:142:0x03a7, B:144:0x03b5, B:146:0x03cf, B:147:0x0403, B:148:0x040a, B:149:0x040b, B:150:0x0412, B:151:0x0413, B:152:0x041a, B:153:0x041b, B:154:0x0422, B:155:0x0423, B:156:0x042a, B:134:0x0371, B:130:0x0360, B:118:0x0333, B:113:0x031f, B:109:0x030d, B:105:0x02f7, B:84:0x029c, B:79:0x0288, B:62:0x0239, B:57:0x020e, B:52:0x01fa, B:47:0x01e6, B:42:0x01d0, B:37:0x01bf, B:33:0x01a4), top: B:319:0x004d }] */
    /* JADX WARN: Code duplicated, block: B:92:0x02c3 A[Catch: all -> 0x0115, TryCatch #1 {all -> 0x0115, blocks: (B:5:0x004d, B:6:0x00f7, B:8:0x00fd, B:10:0x010a, B:14:0x011a, B:16:0x0124, B:17:0x012c, B:19:0x0136, B:20:0x013e, B:22:0x0148, B:23:0x0150, B:25:0x0162, B:27:0x016f, B:28:0x0191, B:30:0x0197, B:34:0x01ae, B:38:0x01c5, B:43:0x01db, B:48:0x01ed, B:53:0x0201, B:58:0x0215, B:63:0x0249, B:68:0x0258, B:70:0x0264, B:76:0x027e, B:80:0x0290, B:85:0x02a5, B:86:0x02ad, B:88:0x02b3, B:90:0x02bb, B:92:0x02c3, B:102:0x02ed, B:106:0x0303, B:110:0x0315, B:114:0x0327, B:119:0x033c, B:120:0x0344, B:122:0x034a, B:127:0x0358, B:131:0x0369, B:135:0x0375, B:136:0x037c, B:138:0x038b, B:140:0x0399, B:142:0x03a7, B:144:0x03b5, B:146:0x03cf, B:147:0x0403, B:148:0x040a, B:149:0x040b, B:150:0x0412, B:151:0x0413, B:152:0x041a, B:153:0x041b, B:154:0x0422, B:155:0x0423, B:156:0x042a, B:134:0x0371, B:130:0x0360, B:118:0x0333, B:113:0x031f, B:109:0x030d, B:105:0x02f7, B:84:0x029c, B:79:0x0288, B:62:0x0239, B:57:0x020e, B:52:0x01fa, B:47:0x01e6, B:42:0x01d0, B:37:0x01bf, B:33:0x01a4), top: B:319:0x004d }] */
    /* JADX WARN: Code duplicated, block: B:94:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:95:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:97:0x02de  */
    /* JADX WARN: Code duplicated, block: B:99:0x02e3  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Exception {
        int i;
        fht fhtVar;
        int i2;
        int i3;
        int i4;
        int i5;
        eht ehtVar;
        int i6;
        int i7;
        ght ghtVar;
        hht hhtVar;
        Object objC;
        List list;
        Object objC2;
        List list2;
        Object objC3;
        List list3;
        Object objC4;
        List list4;
        hqt hqtVar;
        Object objC5;
        Integer numValueOf;
        String strQ0;
        Long lValueOf;
        String strQ1;
        String strQ2;
        String strQ3;
        int i8;
        int i9;
        fht fhtVar2;
        int i10;
        int i11;
        int i12;
        int i13;
        eht ehtVar2;
        int i14;
        int i15;
        ght ghtVar2;
        hht hhtVar2;
        Object objC6;
        List list5;
        Object objC7;
        List list6;
        Object objC8;
        List list7;
        Object objC9;
        List list8;
        hqt hqtVar2;
        Object objC10;
        Integer numValueOf2;
        String strQ4;
        Long lValueOf2;
        String strQ5;
        String strQ6;
        String strQ7;
        byte b = this.b;
        gqt gqtVar = this.d;
        long j = this.c;
        switch (b) {
            case 0:
                ofu ofuVar = (ofu) obj;
                ofuVar.getClass();
                ufu ufuVarI1 = ofuVar.i1("\n            SELECT * FROM table_reviews\n            INNER JOIN table_review_sync_state ON table_reviews.local_id = table_review_sync_state.review_local_id\n            WHERE table_reviews.user_remote_id = ?\n            AND (table_review_sync_state.is_marked_for_deletion = 1 OR table_review_sync_state.is_marked_for_sync = 1)\n            ORDER BY  created_at DESC\n        ");
                try {
                    ufuVarI1.p(1, j);
                    int iG = syi.G(ufuVarI1, "local_id");
                    int iG2 = syi.G(ufuVarI1, "canonical_id");
                    int iG3 = syi.G(ufuVarI1, "canonical_trail_id");
                    int iG4 = syi.G(ufuVarI1, "created_at");
                    int iG5 = syi.G(ufuVarI1, "updated_at");
                    int iG6 = syi.G(ufuVarI1, "user_remote_id");
                    int iG7 = syi.G(ufuVarI1, "comment");
                    int iG8 = syi.G(ufuVarI1, "comment_original");
                    int iG9 = syi.G(ufuVarI1, "comment_locale");
                    int iG10 = syi.G(ufuVarI1, HttpHeaders.DATE);
                    int iG11 = syi.G(ufuVarI1, "rating");
                    int iG12 = syi.G(ufuVarI1, "difficulty");
                    int iG13 = syi.G(ufuVarI1, "is_first_review");
                    int iG14 = syi.G(ufuVarI1, "trail_name");
                    int iG15 = syi.G(ufuVarI1, "review_activity_type_name");
                    int iG16 = syi.G(ufuVarI1, "review_activity_type_uid");
                    int iG17 = syi.G(ufuVarI1, "associated_recording_remote_id");
                    int iG18 = syi.G(ufuVarI1, "associated_recording_slug");
                    int iG19 = syi.G(ufuVarI1, "associated_recording_name");
                    int iG20 = syi.G(ufuVarI1, "associated_recording_content_privacy");
                    int iG21 = syi.G(ufuVarI1, "upvote_count");
                    int iG22 = syi.G(ufuVarI1, "current_user_vote_type");
                    int i16 = iG14;
                    qjj qjjVar = new qjj((Object) null);
                    int i17 = iG13;
                    qjj qjjVar2 = new qjj((Object) null);
                    int i18 = iG12;
                    qjj qjjVar3 = new qjj((Object) null);
                    int i19 = iG11;
                    qjj qjjVar4 = new qjj((Object) null);
                    int i20 = iG10;
                    qjj qjjVar5 = new qjj((Object) null);
                    int i21 = iG9;
                    qjj qjjVar6 = new qjj((Object) null);
                    while (ufuVarI1.g1()) {
                        int i22 = iG8;
                        int i23 = iG7;
                        long j2 = ufuVarI1.getLong(iG);
                        if (!qjjVar.b(j2)) {
                            qjjVar.g(j2, new ArrayList());
                        }
                        long j3 = ufuVarI1.getLong(iG);
                        if (!qjjVar2.b(j3)) {
                            qjjVar2.g(j3, new ArrayList());
                        }
                        long j4 = ufuVarI1.getLong(iG);
                        if (!qjjVar3.b(j4)) {
                            qjjVar3.g(j4, new ArrayList());
                        }
                        long j5 = ufuVarI1.getLong(iG);
                        if (!qjjVar4.b(j5)) {
                            qjjVar4.g(j5, new ArrayList());
                        }
                        qjjVar5.g(ufuVarI1.getLong(iG), null);
                        long j6 = ufuVarI1.getLong(iG);
                        if (!qjjVar6.b(j6)) {
                            qjjVar6.g(j6, new ArrayList());
                        }
                        iG8 = i22;
                        iG7 = i23;
                    }
                    int i24 = iG8;
                    int i25 = iG7;
                    ufuVarI1.reset();
                    gqtVar.c(ofuVar, qjjVar);
                    gqtVar.b(ofuVar, qjjVar2);
                    gqtVar.d(ofuVar, qjjVar3);
                    gqtVar.e(ofuVar, qjjVar4);
                    gqtVar.f(ofuVar, qjjVar5);
                    gqtVar.a(ofuVar, qjjVar6);
                    ArrayList arrayList = new ArrayList();
                    while (ufuVarI1.g1()) {
                        long j7 = ufuVarI1.getLong(iG);
                        Long lValueOf3 = ufuVarI1.isNull(iG2) ? null : Long.valueOf(ufuVarI1.getLong(iG2));
                        long j8 = ufuVarI1.getLong(iG3);
                        String strQ8 = ufuVarI1.Q0(iG4);
                        String strQ9 = ufuVarI1.isNull(iG5) ? null : ufuVarI1.Q0(iG5);
                        Long lValueOf4 = ufuVarI1.isNull(iG6) ? null : Long.valueOf(ufuVarI1.getLong(iG6));
                        int i26 = i25;
                        String strQ10 = ufuVarI1.isNull(i26) ? null : ufuVarI1.Q0(i26);
                        int i27 = i24;
                        String strQ11 = ufuVarI1.isNull(i27) ? null : ufuVarI1.Q0(i27);
                        int i28 = iG3;
                        int i29 = i21;
                        String strQ12 = ufuVarI1.isNull(i29) ? null : ufuVarI1.Q0(i29);
                        i21 = i29;
                        int i30 = i20;
                        String strQ13 = ufuVarI1.Q0(i30);
                        i20 = i30;
                        int i31 = iG5;
                        int i32 = i19;
                        int i33 = iG4;
                        int i34 = (int) ufuVarI1.getLong(i32);
                        int i35 = i18;
                        Integer numValueOf3 = ufuVarI1.isNull(i35) ? null : Integer.valueOf((int) ufuVarI1.getLong(i35));
                        int i36 = i35;
                        int i37 = i17;
                        boolean z = ((int) ufuVarI1.getLong(i37)) != 0;
                        int i38 = i16;
                        String strQ14 = ufuVarI1.Q0(i38);
                        int i39 = iG15;
                        if (ufuVarI1.isNull(i39)) {
                            i17 = i37;
                            i = iG16;
                            if (ufuVarI1.isNull(i)) {
                                i = i;
                                i36 = i36;
                                fhtVar = null;
                            }
                            i2 = iG17;
                            if (ufuVarI1.isNull(i2)) {
                                i3 = iG18;
                                if (ufuVarI1.isNull(i3)) {
                                    i4 = iG19;
                                    if (ufuVarI1.isNull(i4)) {
                                        i39 = i39;
                                        i5 = iG20;
                                        if (ufuVarI1.isNull(i5)) {
                                            i2 = i2;
                                            i3 = i3;
                                            i4 = i4;
                                            i5 = i5;
                                            ehtVar = null;
                                        } else {
                                            if (ufuVarI1.isNull(i2)) {
                                                lValueOf = null;
                                            } else {
                                                lValueOf = Long.valueOf(ufuVarI1.getLong(i2));
                                            }
                                            if (ufuVarI1.isNull(i3)) {
                                                strQ1 = null;
                                            } else {
                                                strQ1 = ufuVarI1.Q0(i3);
                                            }
                                            if (ufuVarI1.isNull(i4)) {
                                                strQ2 = null;
                                            } else {
                                                strQ2 = ufuVarI1.Q0(i4);
                                            }
                                            if (ufuVarI1.isNull(i5)) {
                                                strQ3 = null;
                                            } else {
                                                strQ3 = ufuVarI1.Q0(i5);
                                            }
                                            ehtVar = new eht(lValueOf, strQ1, strQ2, strQ3);
                                        }
                                    } else {
                                        i39 = i39;
                                        i5 = iG20;
                                        if (ufuVarI1.isNull(i2)) {
                                            lValueOf = null;
                                        } else {
                                            lValueOf = Long.valueOf(ufuVarI1.getLong(i2));
                                        }
                                        if (ufuVarI1.isNull(i3)) {
                                            strQ1 = null;
                                        } else {
                                            strQ1 = ufuVarI1.Q0(i3);
                                        }
                                        if (ufuVarI1.isNull(i4)) {
                                            strQ2 = null;
                                        } else {
                                            strQ2 = ufuVarI1.Q0(i4);
                                        }
                                        if (ufuVarI1.isNull(i5)) {
                                            strQ3 = null;
                                        } else {
                                            strQ3 = ufuVarI1.Q0(i5);
                                        }
                                        ehtVar = new eht(lValueOf, strQ1, strQ2, strQ3);
                                    }
                                }
                                i6 = iG21;
                                if (ufuVarI1.isNull(i6)) {
                                    i7 = iG22;
                                    if (!ufuVarI1.isNull(i7)) {
                                        ghtVar = null;
                                    }
                                    hhtVar = new hht(j7, lValueOf3, j8, strQ8, strQ9, lValueOf4, strQ10, strQ11, strQ12, strQ13, i34, numValueOf3, z, strQ14, fhtVar, ehtVar, ghtVar);
                                    objC = qjjVar.c(ufuVarI1.getLong(iG));
                                    if (objC != null) {
                                        throw new IllegalStateException("Required value was null.");
                                    }
                                    list = (List) objC;
                                    objC2 = qjjVar2.c(ufuVarI1.getLong(iG));
                                    if (objC2 != null) {
                                        throw new IllegalStateException("Required value was null.");
                                    }
                                    list2 = (List) objC2;
                                    objC3 = qjjVar3.c(ufuVarI1.getLong(iG));
                                    if (objC3 != null) {
                                        throw new IllegalStateException("Required value was null.");
                                    }
                                    list3 = (List) objC3;
                                    objC4 = qjjVar4.c(ufuVarI1.getLong(iG));
                                    if (objC4 != null) {
                                        throw new IllegalStateException("Required value was null.");
                                    }
                                    list4 = (List) objC4;
                                    hqtVar = (hqt) qjjVar5.c(ufuVarI1.getLong(iG));
                                    objC5 = qjjVar6.c(ufuVarI1.getLong(iG));
                                    if (objC5 != null) {
                                        throw new IllegalStateException("Required value was null.");
                                    }
                                    arrayList.add(new h8h(hhtVar, list, list2, list3, list4, hqtVar, (List) objC5));
                                    int i40 = i;
                                    i16 = i38;
                                    iG16 = i40;
                                    iG21 = i6;
                                    iG22 = i7;
                                    iG2 = iG2;
                                    iG4 = i33;
                                    iG5 = i31;
                                    i19 = i32;
                                    iG3 = i28;
                                    i18 = i36;
                                    i25 = i26;
                                    iG15 = i39;
                                    i24 = i27;
                                    iG17 = i2;
                                    iG18 = i3;
                                    iG19 = i4;
                                    iG20 = i5;
                                } else {
                                    i7 = iG22;
                                }
                                if (ufuVarI1.isNull(i6)) {
                                    numValueOf = null;
                                } else {
                                    numValueOf = Integer.valueOf((int) ufuVarI1.getLong(i6));
                                }
                                if (ufuVarI1.isNull(i7)) {
                                    strQ0 = null;
                                } else {
                                    strQ0 = ufuVarI1.Q0(i7);
                                }
                                ghtVar = new ght(numValueOf, strQ0);
                                hhtVar = new hht(j7, lValueOf3, j8, strQ8, strQ9, lValueOf4, strQ10, strQ11, strQ12, strQ13, i34, numValueOf3, z, strQ14, fhtVar, ehtVar, ghtVar);
                                objC = qjjVar.c(ufuVarI1.getLong(iG));
                                if (objC != null) {
                                    throw new IllegalStateException("Required value was null.");
                                }
                                list = (List) objC;
                                objC2 = qjjVar2.c(ufuVarI1.getLong(iG));
                                if (objC2 != null) {
                                    throw new IllegalStateException("Required value was null.");
                                }
                                list2 = (List) objC2;
                                objC3 = qjjVar3.c(ufuVarI1.getLong(iG));
                                if (objC3 != null) {
                                    throw new IllegalStateException("Required value was null.");
                                }
                                list3 = (List) objC3;
                                objC4 = qjjVar4.c(ufuVarI1.getLong(iG));
                                if (objC4 != null) {
                                    throw new IllegalStateException("Required value was null.");
                                }
                                list4 = (List) objC4;
                                hqtVar = (hqt) qjjVar5.c(ufuVarI1.getLong(iG));
                                objC5 = qjjVar6.c(ufuVarI1.getLong(iG));
                                if (objC5 != null) {
                                    throw new IllegalStateException("Required value was null.");
                                }
                                arrayList.add(new h8h(hhtVar, list, list2, list3, list4, hqtVar, (List) objC5));
                                int i41 = i;
                                i16 = i38;
                                iG16 = i41;
                                iG21 = i6;
                                iG22 = i7;
                                iG2 = iG2;
                                iG4 = i33;
                                iG5 = i31;
                                i19 = i32;
                                iG3 = i28;
                                i18 = i36;
                                i25 = i26;
                                iG15 = i39;
                                i24 = i27;
                                iG17 = i2;
                                iG18 = i3;
                                iG19 = i4;
                                iG20 = i5;
                            } else {
                                i3 = iG18;
                            }
                            i4 = iG19;
                            i5 = iG20;
                            if (ufuVarI1.isNull(i2)) {
                                lValueOf = null;
                            } else {
                                lValueOf = Long.valueOf(ufuVarI1.getLong(i2));
                            }
                            if (ufuVarI1.isNull(i3)) {
                                strQ1 = null;
                            } else {
                                strQ1 = ufuVarI1.Q0(i3);
                            }
                            if (ufuVarI1.isNull(i4)) {
                                strQ2 = null;
                            } else {
                                strQ2 = ufuVarI1.Q0(i4);
                            }
                            if (ufuVarI1.isNull(i5)) {
                                strQ3 = null;
                            } else {
                                strQ3 = ufuVarI1.Q0(i5);
                            }
                            ehtVar = new eht(lValueOf, strQ1, strQ2, strQ3);
                            i6 = iG21;
                            if (ufuVarI1.isNull(i6)) {
                                i7 = iG22;
                                if (!ufuVarI1.isNull(i7)) {
                                    ghtVar = null;
                                }
                                hhtVar = new hht(j7, lValueOf3, j8, strQ8, strQ9, lValueOf4, strQ10, strQ11, strQ12, strQ13, i34, numValueOf3, z, strQ14, fhtVar, ehtVar, ghtVar);
                                objC = qjjVar.c(ufuVarI1.getLong(iG));
                                if (objC != null) {
                                    throw new IllegalStateException("Required value was null.");
                                }
                                list = (List) objC;
                                objC2 = qjjVar2.c(ufuVarI1.getLong(iG));
                                if (objC2 != null) {
                                    throw new IllegalStateException("Required value was null.");
                                }
                                list2 = (List) objC2;
                                objC3 = qjjVar3.c(ufuVarI1.getLong(iG));
                                if (objC3 != null) {
                                    throw new IllegalStateException("Required value was null.");
                                }
                                list3 = (List) objC3;
                                objC4 = qjjVar4.c(ufuVarI1.getLong(iG));
                                if (objC4 != null) {
                                    throw new IllegalStateException("Required value was null.");
                                }
                                list4 = (List) objC4;
                                hqtVar = (hqt) qjjVar5.c(ufuVarI1.getLong(iG));
                                objC5 = qjjVar6.c(ufuVarI1.getLong(iG));
                                if (objC5 != null) {
                                    throw new IllegalStateException("Required value was null.");
                                }
                                arrayList.add(new h8h(hhtVar, list, list2, list3, list4, hqtVar, (List) objC5));
                                int i42 = i;
                                i16 = i38;
                                iG16 = i42;
                                iG21 = i6;
                                iG22 = i7;
                                iG2 = iG2;
                                iG4 = i33;
                                iG5 = i31;
                                i19 = i32;
                                iG3 = i28;
                                i18 = i36;
                                i25 = i26;
                                iG15 = i39;
                                i24 = i27;
                                iG17 = i2;
                                iG18 = i3;
                                iG19 = i4;
                                iG20 = i5;
                            } else {
                                i7 = iG22;
                            }
                            if (ufuVarI1.isNull(i6)) {
                                numValueOf = null;
                            } else {
                                numValueOf = Integer.valueOf((int) ufuVarI1.getLong(i6));
                            }
                            if (ufuVarI1.isNull(i7)) {
                                strQ0 = null;
                            } else {
                                strQ0 = ufuVarI1.Q0(i7);
                            }
                            ghtVar = new ght(numValueOf, strQ0);
                            hhtVar = new hht(j7, lValueOf3, j8, strQ8, strQ9, lValueOf4, strQ10, strQ11, strQ12, strQ13, i34, numValueOf3, z, strQ14, fhtVar, ehtVar, ghtVar);
                            objC = qjjVar.c(ufuVarI1.getLong(iG));
                            if (objC != null) {
                                throw new IllegalStateException("Required value was null.");
                            }
                            list = (List) objC;
                            objC2 = qjjVar2.c(ufuVarI1.getLong(iG));
                            if (objC2 != null) {
                                throw new IllegalStateException("Required value was null.");
                            }
                            list2 = (List) objC2;
                            objC3 = qjjVar3.c(ufuVarI1.getLong(iG));
                            if (objC3 != null) {
                                throw new IllegalStateException("Required value was null.");
                            }
                            list3 = (List) objC3;
                            objC4 = qjjVar4.c(ufuVarI1.getLong(iG));
                            if (objC4 != null) {
                                throw new IllegalStateException("Required value was null.");
                            }
                            list4 = (List) objC4;
                            hqtVar = (hqt) qjjVar5.c(ufuVarI1.getLong(iG));
                            objC5 = qjjVar6.c(ufuVarI1.getLong(iG));
                            if (objC5 != null) {
                                throw new IllegalStateException("Required value was null.");
                            }
                            arrayList.add(new h8h(hhtVar, list, list2, list3, list4, hqtVar, (List) objC5));
                            int i43 = i;
                            i16 = i38;
                            iG16 = i43;
                            iG21 = i6;
                            iG22 = i7;
                            iG2 = iG2;
                            iG4 = i33;
                            iG5 = i31;
                            i19 = i32;
                            iG3 = i28;
                            i18 = i36;
                            i25 = i26;
                            iG15 = i39;
                            i24 = i27;
                            iG17 = i2;
                            iG18 = i3;
                            iG19 = i4;
                            iG20 = i5;
                        } else {
                            i17 = i37;
                            i = iG16;
                        }
                        fhtVar = new fht(ufuVarI1.isNull(i39) ? null : ufuVarI1.Q0(i39), ufuVarI1.isNull(i) ? null : ufuVarI1.Q0(i));
                        i2 = iG17;
                        if (ufuVarI1.isNull(i2)) {
                            i3 = iG18;
                            if (ufuVarI1.isNull(i3)) {
                                i4 = iG19;
                                if (ufuVarI1.isNull(i4)) {
                                    i39 = i39;
                                    i5 = iG20;
                                    if (ufuVarI1.isNull(i5)) {
                                        if (ufuVarI1.isNull(i2)) {
                                            lValueOf = null;
                                        } else {
                                            lValueOf = Long.valueOf(ufuVarI1.getLong(i2));
                                        }
                                        if (ufuVarI1.isNull(i3)) {
                                            strQ1 = null;
                                        } else {
                                            strQ1 = ufuVarI1.Q0(i3);
                                        }
                                        if (ufuVarI1.isNull(i4)) {
                                            strQ2 = null;
                                        } else {
                                            strQ2 = ufuVarI1.Q0(i4);
                                        }
                                        if (ufuVarI1.isNull(i5)) {
                                            strQ3 = null;
                                        } else {
                                            strQ3 = ufuVarI1.Q0(i5);
                                        }
                                        ehtVar = new eht(lValueOf, strQ1, strQ2, strQ3);
                                    } else {
                                        i2 = i2;
                                        i3 = i3;
                                        i4 = i4;
                                        i5 = i5;
                                        ehtVar = null;
                                    }
                                } else {
                                    i39 = i39;
                                    i5 = iG20;
                                    if (ufuVarI1.isNull(i2)) {
                                        lValueOf = null;
                                    } else {
                                        lValueOf = Long.valueOf(ufuVarI1.getLong(i2));
                                    }
                                    if (ufuVarI1.isNull(i3)) {
                                        strQ1 = null;
                                    } else {
                                        strQ1 = ufuVarI1.Q0(i3);
                                    }
                                    if (ufuVarI1.isNull(i4)) {
                                        strQ2 = null;
                                    } else {
                                        strQ2 = ufuVarI1.Q0(i4);
                                    }
                                    if (ufuVarI1.isNull(i5)) {
                                        strQ3 = null;
                                    } else {
                                        strQ3 = ufuVarI1.Q0(i5);
                                    }
                                    ehtVar = new eht(lValueOf, strQ1, strQ2, strQ3);
                                }
                            }
                            i6 = iG21;
                            if (ufuVarI1.isNull(i6)) {
                                i7 = iG22;
                                if (!ufuVarI1.isNull(i7)) {
                                    ghtVar = null;
                                }
                                hhtVar = new hht(j7, lValueOf3, j8, strQ8, strQ9, lValueOf4, strQ10, strQ11, strQ12, strQ13, i34, numValueOf3, z, strQ14, fhtVar, ehtVar, ghtVar);
                                objC = qjjVar.c(ufuVarI1.getLong(iG));
                                if (objC != null) {
                                    throw new IllegalStateException("Required value was null.");
                                }
                                list = (List) objC;
                                objC2 = qjjVar2.c(ufuVarI1.getLong(iG));
                                if (objC2 != null) {
                                    throw new IllegalStateException("Required value was null.");
                                }
                                list2 = (List) objC2;
                                objC3 = qjjVar3.c(ufuVarI1.getLong(iG));
                                if (objC3 != null) {
                                    throw new IllegalStateException("Required value was null.");
                                }
                                list3 = (List) objC3;
                                objC4 = qjjVar4.c(ufuVarI1.getLong(iG));
                                if (objC4 != null) {
                                    throw new IllegalStateException("Required value was null.");
                                }
                                list4 = (List) objC4;
                                hqtVar = (hqt) qjjVar5.c(ufuVarI1.getLong(iG));
                                objC5 = qjjVar6.c(ufuVarI1.getLong(iG));
                                if (objC5 != null) {
                                    throw new IllegalStateException("Required value was null.");
                                }
                                arrayList.add(new h8h(hhtVar, list, list2, list3, list4, hqtVar, (List) objC5));
                                int i44 = i;
                                i16 = i38;
                                iG16 = i44;
                                iG21 = i6;
                                iG22 = i7;
                                iG2 = iG2;
                                iG4 = i33;
                                iG5 = i31;
                                i19 = i32;
                                iG3 = i28;
                                i18 = i36;
                                i25 = i26;
                                iG15 = i39;
                                i24 = i27;
                                iG17 = i2;
                                iG18 = i3;
                                iG19 = i4;
                                iG20 = i5;
                            } else {
                                i7 = iG22;
                            }
                            if (ufuVarI1.isNull(i6)) {
                                numValueOf = null;
                            } else {
                                numValueOf = Integer.valueOf((int) ufuVarI1.getLong(i6));
                            }
                            if (ufuVarI1.isNull(i7)) {
                                strQ0 = null;
                            } else {
                                strQ0 = ufuVarI1.Q0(i7);
                            }
                            ghtVar = new ght(numValueOf, strQ0);
                            hhtVar = new hht(j7, lValueOf3, j8, strQ8, strQ9, lValueOf4, strQ10, strQ11, strQ12, strQ13, i34, numValueOf3, z, strQ14, fhtVar, ehtVar, ghtVar);
                            objC = qjjVar.c(ufuVarI1.getLong(iG));
                            if (objC != null) {
                                throw new IllegalStateException("Required value was null.");
                            }
                            list = (List) objC;
                            objC2 = qjjVar2.c(ufuVarI1.getLong(iG));
                            if (objC2 != null) {
                                throw new IllegalStateException("Required value was null.");
                            }
                            list2 = (List) objC2;
                            objC3 = qjjVar3.c(ufuVarI1.getLong(iG));
                            if (objC3 != null) {
                                throw new IllegalStateException("Required value was null.");
                            }
                            list3 = (List) objC3;
                            objC4 = qjjVar4.c(ufuVarI1.getLong(iG));
                            if (objC4 != null) {
                                throw new IllegalStateException("Required value was null.");
                            }
                            list4 = (List) objC4;
                            hqtVar = (hqt) qjjVar5.c(ufuVarI1.getLong(iG));
                            objC5 = qjjVar6.c(ufuVarI1.getLong(iG));
                            if (objC5 != null) {
                                throw new IllegalStateException("Required value was null.");
                            }
                            arrayList.add(new h8h(hhtVar, list, list2, list3, list4, hqtVar, (List) objC5));
                            int i45 = i;
                            i16 = i38;
                            iG16 = i45;
                            iG21 = i6;
                            iG22 = i7;
                            iG2 = iG2;
                            iG4 = i33;
                            iG5 = i31;
                            i19 = i32;
                            iG3 = i28;
                            i18 = i36;
                            i25 = i26;
                            iG15 = i39;
                            i24 = i27;
                            iG17 = i2;
                            iG18 = i3;
                            iG19 = i4;
                            iG20 = i5;
                        } else {
                            i3 = iG18;
                        }
                        i4 = iG19;
                        i5 = iG20;
                        if (ufuVarI1.isNull(i2)) {
                            lValueOf = null;
                        } else {
                            lValueOf = Long.valueOf(ufuVarI1.getLong(i2));
                        }
                        if (ufuVarI1.isNull(i3)) {
                            strQ1 = null;
                        } else {
                            strQ1 = ufuVarI1.Q0(i3);
                        }
                        if (ufuVarI1.isNull(i4)) {
                            strQ2 = null;
                        } else {
                            strQ2 = ufuVarI1.Q0(i4);
                        }
                        if (ufuVarI1.isNull(i5)) {
                            strQ3 = null;
                        } else {
                            strQ3 = ufuVarI1.Q0(i5);
                        }
                        ehtVar = new eht(lValueOf, strQ1, strQ2, strQ3);
                        i6 = iG21;
                        if (ufuVarI1.isNull(i6)) {
                            i7 = iG22;
                            if (!ufuVarI1.isNull(i7)) {
                                ghtVar = null;
                            }
                            hhtVar = new hht(j7, lValueOf3, j8, strQ8, strQ9, lValueOf4, strQ10, strQ11, strQ12, strQ13, i34, numValueOf3, z, strQ14, fhtVar, ehtVar, ghtVar);
                            objC = qjjVar.c(ufuVarI1.getLong(iG));
                            if (objC != null) {
                                throw new IllegalStateException("Required value was null.");
                            }
                            list = (List) objC;
                            objC2 = qjjVar2.c(ufuVarI1.getLong(iG));
                            if (objC2 != null) {
                                throw new IllegalStateException("Required value was null.");
                            }
                            list2 = (List) objC2;
                            objC3 = qjjVar3.c(ufuVarI1.getLong(iG));
                            if (objC3 != null) {
                                throw new IllegalStateException("Required value was null.");
                            }
                            list3 = (List) objC3;
                            objC4 = qjjVar4.c(ufuVarI1.getLong(iG));
                            if (objC4 != null) {
                                throw new IllegalStateException("Required value was null.");
                            }
                            list4 = (List) objC4;
                            hqtVar = (hqt) qjjVar5.c(ufuVarI1.getLong(iG));
                            objC5 = qjjVar6.c(ufuVarI1.getLong(iG));
                            if (objC5 != null) {
                                throw new IllegalStateException("Required value was null.");
                            }
                            arrayList.add(new h8h(hhtVar, list, list2, list3, list4, hqtVar, (List) objC5));
                            int i46 = i;
                            i16 = i38;
                            iG16 = i46;
                            iG21 = i6;
                            iG22 = i7;
                            iG2 = iG2;
                            iG4 = i33;
                            iG5 = i31;
                            i19 = i32;
                            iG3 = i28;
                            i18 = i36;
                            i25 = i26;
                            iG15 = i39;
                            i24 = i27;
                            iG17 = i2;
                            iG18 = i3;
                            iG19 = i4;
                            iG20 = i5;
                        } else {
                            i7 = iG22;
                        }
                        if (ufuVarI1.isNull(i6)) {
                            numValueOf = null;
                        } else {
                            numValueOf = Integer.valueOf((int) ufuVarI1.getLong(i6));
                        }
                        if (ufuVarI1.isNull(i7)) {
                            strQ0 = null;
                        } else {
                            strQ0 = ufuVarI1.Q0(i7);
                        }
                        ghtVar = new ght(numValueOf, strQ0);
                        hhtVar = new hht(j7, lValueOf3, j8, strQ8, strQ9, lValueOf4, strQ10, strQ11, strQ12, strQ13, i34, numValueOf3, z, strQ14, fhtVar, ehtVar, ghtVar);
                        objC = qjjVar.c(ufuVarI1.getLong(iG));
                        if (objC != null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        list = (List) objC;
                        objC2 = qjjVar2.c(ufuVarI1.getLong(iG));
                        if (objC2 != null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        list2 = (List) objC2;
                        objC3 = qjjVar3.c(ufuVarI1.getLong(iG));
                        if (objC3 != null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        list3 = (List) objC3;
                        objC4 = qjjVar4.c(ufuVarI1.getLong(iG));
                        if (objC4 != null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        list4 = (List) objC4;
                        hqtVar = (hqt) qjjVar5.c(ufuVarI1.getLong(iG));
                        objC5 = qjjVar6.c(ufuVarI1.getLong(iG));
                        if (objC5 != null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        arrayList.add(new h8h(hhtVar, list, list2, list3, list4, hqtVar, (List) objC5));
                        int i47 = i;
                        i16 = i38;
                        iG16 = i47;
                        iG21 = i6;
                        iG22 = i7;
                        iG2 = iG2;
                        iG4 = i33;
                        iG5 = i31;
                        i19 = i32;
                        iG3 = i28;
                        i18 = i36;
                        i25 = i26;
                        iG15 = i39;
                        i24 = i27;
                        iG17 = i2;
                        iG18 = i3;
                        iG19 = i4;
                        iG20 = i5;
                    }
                    ufuVarI1.close();
                    return arrayList;
                } catch (Throwable th) {
                    ufuVarI1.close();
                    throw th;
                }
            default:
                ofu ofuVar2 = (ofu) obj;
                ofuVar2.getClass();
                ufu ufuVarI2 = ofuVar2.i1("\n            SELECT * FROM table_reviews\n            INNER JOIN table_review_sync_state ON table_reviews.local_id = table_review_sync_state.review_local_id\n            WHERE table_reviews.canonical_trail_id = ?\n            AND (table_review_sync_state.is_marked_for_deletion = 1)\n            ORDER BY  created_at DESC\n        ");
                try {
                    ufuVarI2.p(1, j);
                    int iG23 = syi.G(ufuVarI2, "local_id");
                    int iG24 = syi.G(ufuVarI2, "canonical_id");
                    int iG25 = syi.G(ufuVarI2, "canonical_trail_id");
                    int iG26 = syi.G(ufuVarI2, "created_at");
                    int iG27 = syi.G(ufuVarI2, "updated_at");
                    int iG28 = syi.G(ufuVarI2, "user_remote_id");
                    int iG29 = syi.G(ufuVarI2, "comment");
                    int iG30 = syi.G(ufuVarI2, "comment_original");
                    int iG31 = syi.G(ufuVarI2, "comment_locale");
                    int iG32 = syi.G(ufuVarI2, HttpHeaders.DATE);
                    int iG33 = syi.G(ufuVarI2, "rating");
                    int iG34 = syi.G(ufuVarI2, "difficulty");
                    int iG35 = syi.G(ufuVarI2, "is_first_review");
                    int iG36 = syi.G(ufuVarI2, "trail_name");
                    int iG37 = syi.G(ufuVarI2, "review_activity_type_name");
                    int iG38 = syi.G(ufuVarI2, "review_activity_type_uid");
                    int iG39 = syi.G(ufuVarI2, "associated_recording_remote_id");
                    int iG40 = syi.G(ufuVarI2, "associated_recording_slug");
                    int iG41 = syi.G(ufuVarI2, "associated_recording_name");
                    int iG42 = syi.G(ufuVarI2, "associated_recording_content_privacy");
                    int iG43 = syi.G(ufuVarI2, "upvote_count");
                    int iG44 = syi.G(ufuVarI2, "current_user_vote_type");
                    int i48 = iG36;
                    qjj qjjVar7 = new qjj((Object) null);
                    int i49 = iG35;
                    qjj qjjVar8 = new qjj((Object) null);
                    int i50 = iG34;
                    qjj qjjVar9 = new qjj((Object) null);
                    int i51 = iG33;
                    qjj qjjVar10 = new qjj((Object) null);
                    int i52 = iG32;
                    qjj qjjVar11 = new qjj((Object) null);
                    int i53 = iG31;
                    qjj qjjVar12 = new qjj((Object) null);
                    while (ufuVarI2.g1()) {
                        int i54 = iG30;
                        int i55 = iG29;
                        long j9 = ufuVarI2.getLong(iG23);
                        if (!qjjVar7.b(j9)) {
                            qjjVar7.g(j9, new ArrayList());
                        }
                        long j10 = ufuVarI2.getLong(iG23);
                        if (!qjjVar8.b(j10)) {
                            qjjVar8.g(j10, new ArrayList());
                        }
                        long j11 = ufuVarI2.getLong(iG23);
                        if (!qjjVar9.b(j11)) {
                            qjjVar9.g(j11, new ArrayList());
                        }
                        long j12 = ufuVarI2.getLong(iG23);
                        if (!qjjVar10.b(j12)) {
                            qjjVar10.g(j12, new ArrayList());
                        }
                        qjjVar11.g(ufuVarI2.getLong(iG23), null);
                        long j13 = ufuVarI2.getLong(iG23);
                        if (!qjjVar12.b(j13)) {
                            qjjVar12.g(j13, new ArrayList());
                        }
                        iG30 = i54;
                        iG29 = i55;
                    }
                    int i56 = iG30;
                    int i57 = iG29;
                    ufuVarI2.reset();
                    gqtVar.c(ofuVar2, qjjVar7);
                    gqtVar.b(ofuVar2, qjjVar8);
                    gqtVar.d(ofuVar2, qjjVar9);
                    gqtVar.e(ofuVar2, qjjVar10);
                    gqtVar.f(ofuVar2, qjjVar11);
                    gqtVar.a(ofuVar2, qjjVar12);
                    ArrayList arrayList2 = new ArrayList();
                    while (ufuVarI2.g1()) {
                        long j14 = ufuVarI2.getLong(iG23);
                        Long lValueOf5 = ufuVarI2.isNull(iG24) ? null : Long.valueOf(ufuVarI2.getLong(iG24));
                        long j15 = ufuVarI2.getLong(iG25);
                        String strQ15 = ufuVarI2.Q0(iG26);
                        String strQ16 = ufuVarI2.isNull(iG27) ? null : ufuVarI2.Q0(iG27);
                        Long lValueOf6 = ufuVarI2.isNull(iG28) ? null : Long.valueOf(ufuVarI2.getLong(iG28));
                        int i58 = i57;
                        String strQ17 = ufuVarI2.isNull(i58) ? null : ufuVarI2.Q0(i58);
                        int i59 = i56;
                        String strQ18 = ufuVarI2.isNull(i59) ? null : ufuVarI2.Q0(i59);
                        int i60 = iG24;
                        int i61 = i53;
                        String strQ19 = ufuVarI2.isNull(i61) ? null : ufuVarI2.Q0(i61);
                        i53 = i61;
                        int i62 = i52;
                        String strQ20 = ufuVarI2.Q0(i62);
                        i52 = i62;
                        int i63 = iG25;
                        int i64 = i51;
                        int i65 = iG26;
                        int i66 = (int) ufuVarI2.getLong(i64);
                        int i67 = i50;
                        Integer numValueOf4 = ufuVarI2.isNull(i67) ? null : Integer.valueOf((int) ufuVarI2.getLong(i67));
                        int i68 = i49;
                        boolean z2 = ((int) ufuVarI2.getLong(i68)) != 0;
                        int i69 = i48;
                        String strQ21 = ufuVarI2.Q0(i69);
                        iG37 = iG37;
                        if (ufuVarI2.isNull(iG37)) {
                            i8 = i68;
                            i9 = iG38;
                            if (ufuVarI2.isNull(i9)) {
                                i9 = i9;
                                i69 = i69;
                                fhtVar2 = null;
                            }
                            i10 = iG39;
                            if (ufuVarI2.isNull(i10)) {
                                i11 = iG40;
                                if (ufuVarI2.isNull(i11)) {
                                    i12 = iG41;
                                    if (ufuVarI2.isNull(i12)) {
                                        iG27 = iG27;
                                        i13 = iG42;
                                        if (ufuVarI2.isNull(i13)) {
                                            i10 = i10;
                                            i11 = i11;
                                            i12 = i12;
                                            i13 = i13;
                                            ehtVar2 = null;
                                        } else {
                                            if (ufuVarI2.isNull(i10)) {
                                                lValueOf2 = null;
                                            } else {
                                                lValueOf2 = Long.valueOf(ufuVarI2.getLong(i10));
                                            }
                                            if (ufuVarI2.isNull(i11)) {
                                                strQ5 = null;
                                            } else {
                                                strQ5 = ufuVarI2.Q0(i11);
                                            }
                                            if (ufuVarI2.isNull(i12)) {
                                                strQ6 = null;
                                            } else {
                                                strQ6 = ufuVarI2.Q0(i12);
                                            }
                                            if (ufuVarI2.isNull(i13)) {
                                                strQ7 = null;
                                            } else {
                                                strQ7 = ufuVarI2.Q0(i13);
                                            }
                                            ehtVar2 = new eht(lValueOf2, strQ5, strQ6, strQ7);
                                        }
                                    } else {
                                        iG27 = iG27;
                                        i13 = iG42;
                                        if (ufuVarI2.isNull(i10)) {
                                            lValueOf2 = null;
                                        } else {
                                            lValueOf2 = Long.valueOf(ufuVarI2.getLong(i10));
                                        }
                                        if (ufuVarI2.isNull(i11)) {
                                            strQ5 = null;
                                        } else {
                                            strQ5 = ufuVarI2.Q0(i11);
                                        }
                                        if (ufuVarI2.isNull(i12)) {
                                            strQ6 = null;
                                        } else {
                                            strQ6 = ufuVarI2.Q0(i12);
                                        }
                                        if (ufuVarI2.isNull(i13)) {
                                            strQ7 = null;
                                        } else {
                                            strQ7 = ufuVarI2.Q0(i13);
                                        }
                                        ehtVar2 = new eht(lValueOf2, strQ5, strQ6, strQ7);
                                    }
                                }
                                i14 = iG43;
                                if (ufuVarI2.isNull(i14)) {
                                    i15 = iG44;
                                    if (!ufuVarI2.isNull(i15)) {
                                        ghtVar2 = null;
                                    }
                                    hhtVar2 = new hht(j14, lValueOf5, j15, strQ15, strQ16, lValueOf6, strQ17, strQ18, strQ19, strQ20, i66, numValueOf4, z2, strQ21, fhtVar2, ehtVar2, ghtVar2);
                                    objC6 = qjjVar7.c(ufuVarI2.getLong(iG23));
                                    if (objC6 != null) {
                                        throw new IllegalStateException("Required value was null.");
                                    }
                                    list5 = (List) objC6;
                                    objC7 = qjjVar8.c(ufuVarI2.getLong(iG23));
                                    if (objC7 != null) {
                                        throw new IllegalStateException("Required value was null.");
                                    }
                                    list6 = (List) objC7;
                                    objC8 = qjjVar9.c(ufuVarI2.getLong(iG23));
                                    if (objC8 != null) {
                                        throw new IllegalStateException("Required value was null.");
                                    }
                                    list7 = (List) objC8;
                                    objC9 = qjjVar10.c(ufuVarI2.getLong(iG23));
                                    if (objC9 != null) {
                                        throw new IllegalStateException("Required value was null.");
                                    }
                                    list8 = (List) objC9;
                                    hqtVar2 = (hqt) qjjVar11.c(ufuVarI2.getLong(iG23));
                                    objC10 = qjjVar12.c(ufuVarI2.getLong(iG23));
                                    if (objC10 != null) {
                                        throw new IllegalStateException("Required value was null.");
                                    }
                                    arrayList2.add(new h8h(hhtVar2, list5, list6, list7, list8, hqtVar2, (List) objC10));
                                    iG43 = i14;
                                    iG44 = i15;
                                    iG27 = iG27;
                                    iG25 = i63;
                                    iG26 = i65;
                                    iG38 = i9;
                                    iG24 = i60;
                                    i57 = i58;
                                    i51 = i64;
                                    i50 = i67;
                                    i49 = i8;
                                    i48 = i69;
                                    i56 = i59;
                                    iG39 = i10;
                                    iG40 = i11;
                                    iG41 = i12;
                                    iG42 = i13;
                                } else {
                                    i15 = iG44;
                                }
                                if (ufuVarI2.isNull(i14)) {
                                    numValueOf2 = null;
                                } else {
                                    numValueOf2 = Integer.valueOf((int) ufuVarI2.getLong(i14));
                                }
                                if (ufuVarI2.isNull(i15)) {
                                    strQ4 = null;
                                } else {
                                    strQ4 = ufuVarI2.Q0(i15);
                                }
                                ghtVar2 = new ght(numValueOf2, strQ4);
                                hhtVar2 = new hht(j14, lValueOf5, j15, strQ15, strQ16, lValueOf6, strQ17, strQ18, strQ19, strQ20, i66, numValueOf4, z2, strQ21, fhtVar2, ehtVar2, ghtVar2);
                                objC6 = qjjVar7.c(ufuVarI2.getLong(iG23));
                                if (objC6 != null) {
                                    throw new IllegalStateException("Required value was null.");
                                }
                                list5 = (List) objC6;
                                objC7 = qjjVar8.c(ufuVarI2.getLong(iG23));
                                if (objC7 != null) {
                                    throw new IllegalStateException("Required value was null.");
                                }
                                list6 = (List) objC7;
                                objC8 = qjjVar9.c(ufuVarI2.getLong(iG23));
                                if (objC8 != null) {
                                    throw new IllegalStateException("Required value was null.");
                                }
                                list7 = (List) objC8;
                                objC9 = qjjVar10.c(ufuVarI2.getLong(iG23));
                                if (objC9 != null) {
                                    throw new IllegalStateException("Required value was null.");
                                }
                                list8 = (List) objC9;
                                hqtVar2 = (hqt) qjjVar11.c(ufuVarI2.getLong(iG23));
                                objC10 = qjjVar12.c(ufuVarI2.getLong(iG23));
                                if (objC10 != null) {
                                    throw new IllegalStateException("Required value was null.");
                                }
                                arrayList2.add(new h8h(hhtVar2, list5, list6, list7, list8, hqtVar2, (List) objC10));
                                iG43 = i14;
                                iG44 = i15;
                                iG27 = iG27;
                                iG25 = i63;
                                iG26 = i65;
                                iG38 = i9;
                                iG24 = i60;
                                i57 = i58;
                                i51 = i64;
                                i50 = i67;
                                i49 = i8;
                                i48 = i69;
                                i56 = i59;
                                iG39 = i10;
                                iG40 = i11;
                                iG41 = i12;
                                iG42 = i13;
                            } else {
                                i11 = iG40;
                            }
                            i12 = iG41;
                            i13 = iG42;
                            if (ufuVarI2.isNull(i10)) {
                                lValueOf2 = null;
                            } else {
                                lValueOf2 = Long.valueOf(ufuVarI2.getLong(i10));
                            }
                            if (ufuVarI2.isNull(i11)) {
                                strQ5 = null;
                            } else {
                                strQ5 = ufuVarI2.Q0(i11);
                            }
                            if (ufuVarI2.isNull(i12)) {
                                strQ6 = null;
                            } else {
                                strQ6 = ufuVarI2.Q0(i12);
                            }
                            if (ufuVarI2.isNull(i13)) {
                                strQ7 = null;
                            } else {
                                strQ7 = ufuVarI2.Q0(i13);
                            }
                            ehtVar2 = new eht(lValueOf2, strQ5, strQ6, strQ7);
                            i14 = iG43;
                            if (ufuVarI2.isNull(i14)) {
                                i15 = iG44;
                                if (!ufuVarI2.isNull(i15)) {
                                    ghtVar2 = null;
                                }
                                hhtVar2 = new hht(j14, lValueOf5, j15, strQ15, strQ16, lValueOf6, strQ17, strQ18, strQ19, strQ20, i66, numValueOf4, z2, strQ21, fhtVar2, ehtVar2, ghtVar2);
                                objC6 = qjjVar7.c(ufuVarI2.getLong(iG23));
                                if (objC6 != null) {
                                    throw new IllegalStateException("Required value was null.");
                                }
                                list5 = (List) objC6;
                                objC7 = qjjVar8.c(ufuVarI2.getLong(iG23));
                                if (objC7 != null) {
                                    throw new IllegalStateException("Required value was null.");
                                }
                                list6 = (List) objC7;
                                objC8 = qjjVar9.c(ufuVarI2.getLong(iG23));
                                if (objC8 != null) {
                                    throw new IllegalStateException("Required value was null.");
                                }
                                list7 = (List) objC8;
                                objC9 = qjjVar10.c(ufuVarI2.getLong(iG23));
                                if (objC9 != null) {
                                    throw new IllegalStateException("Required value was null.");
                                }
                                list8 = (List) objC9;
                                hqtVar2 = (hqt) qjjVar11.c(ufuVarI2.getLong(iG23));
                                objC10 = qjjVar12.c(ufuVarI2.getLong(iG23));
                                if (objC10 != null) {
                                    throw new IllegalStateException("Required value was null.");
                                }
                                arrayList2.add(new h8h(hhtVar2, list5, list6, list7, list8, hqtVar2, (List) objC10));
                                iG43 = i14;
                                iG44 = i15;
                                iG27 = iG27;
                                iG25 = i63;
                                iG26 = i65;
                                iG38 = i9;
                                iG24 = i60;
                                i57 = i58;
                                i51 = i64;
                                i50 = i67;
                                i49 = i8;
                                i48 = i69;
                                i56 = i59;
                                iG39 = i10;
                                iG40 = i11;
                                iG41 = i12;
                                iG42 = i13;
                            } else {
                                i15 = iG44;
                            }
                            if (ufuVarI2.isNull(i14)) {
                                numValueOf2 = null;
                            } else {
                                numValueOf2 = Integer.valueOf((int) ufuVarI2.getLong(i14));
                            }
                            if (ufuVarI2.isNull(i15)) {
                                strQ4 = null;
                            } else {
                                strQ4 = ufuVarI2.Q0(i15);
                            }
                            ghtVar2 = new ght(numValueOf2, strQ4);
                            hhtVar2 = new hht(j14, lValueOf5, j15, strQ15, strQ16, lValueOf6, strQ17, strQ18, strQ19, strQ20, i66, numValueOf4, z2, strQ21, fhtVar2, ehtVar2, ghtVar2);
                            objC6 = qjjVar7.c(ufuVarI2.getLong(iG23));
                            if (objC6 != null) {
                                throw new IllegalStateException("Required value was null.");
                            }
                            list5 = (List) objC6;
                            objC7 = qjjVar8.c(ufuVarI2.getLong(iG23));
                            if (objC7 != null) {
                                throw new IllegalStateException("Required value was null.");
                            }
                            list6 = (List) objC7;
                            objC8 = qjjVar9.c(ufuVarI2.getLong(iG23));
                            if (objC8 != null) {
                                throw new IllegalStateException("Required value was null.");
                            }
                            list7 = (List) objC8;
                            objC9 = qjjVar10.c(ufuVarI2.getLong(iG23));
                            if (objC9 != null) {
                                throw new IllegalStateException("Required value was null.");
                            }
                            list8 = (List) objC9;
                            hqtVar2 = (hqt) qjjVar11.c(ufuVarI2.getLong(iG23));
                            objC10 = qjjVar12.c(ufuVarI2.getLong(iG23));
                            if (objC10 != null) {
                                throw new IllegalStateException("Required value was null.");
                            }
                            arrayList2.add(new h8h(hhtVar2, list5, list6, list7, list8, hqtVar2, (List) objC10));
                            iG43 = i14;
                            iG44 = i15;
                            iG27 = iG27;
                            iG25 = i63;
                            iG26 = i65;
                            iG38 = i9;
                            iG24 = i60;
                            i57 = i58;
                            i51 = i64;
                            i50 = i67;
                            i49 = i8;
                            i48 = i69;
                            i56 = i59;
                            iG39 = i10;
                            iG40 = i11;
                            iG41 = i12;
                            iG42 = i13;
                        } else {
                            i8 = i68;
                            i9 = iG38;
                        }
                        fhtVar2 = new fht(ufuVarI2.isNull(iG37) ? null : ufuVarI2.Q0(iG37), ufuVarI2.isNull(i9) ? null : ufuVarI2.Q0(i9));
                        i10 = iG39;
                        if (ufuVarI2.isNull(i10)) {
                            i11 = iG40;
                            if (ufuVarI2.isNull(i11)) {
                                i12 = iG41;
                                if (ufuVarI2.isNull(i12)) {
                                    iG27 = iG27;
                                    i13 = iG42;
                                    if (ufuVarI2.isNull(i13)) {
                                        if (ufuVarI2.isNull(i10)) {
                                            lValueOf2 = null;
                                        } else {
                                            lValueOf2 = Long.valueOf(ufuVarI2.getLong(i10));
                                        }
                                        if (ufuVarI2.isNull(i11)) {
                                            strQ5 = null;
                                        } else {
                                            strQ5 = ufuVarI2.Q0(i11);
                                        }
                                        if (ufuVarI2.isNull(i12)) {
                                            strQ6 = null;
                                        } else {
                                            strQ6 = ufuVarI2.Q0(i12);
                                        }
                                        if (ufuVarI2.isNull(i13)) {
                                            strQ7 = null;
                                        } else {
                                            strQ7 = ufuVarI2.Q0(i13);
                                        }
                                        ehtVar2 = new eht(lValueOf2, strQ5, strQ6, strQ7);
                                    } else {
                                        i10 = i10;
                                        i11 = i11;
                                        i12 = i12;
                                        i13 = i13;
                                        ehtVar2 = null;
                                    }
                                } else {
                                    iG27 = iG27;
                                    i13 = iG42;
                                    if (ufuVarI2.isNull(i10)) {
                                        lValueOf2 = null;
                                    } else {
                                        lValueOf2 = Long.valueOf(ufuVarI2.getLong(i10));
                                    }
                                    if (ufuVarI2.isNull(i11)) {
                                        strQ5 = null;
                                    } else {
                                        strQ5 = ufuVarI2.Q0(i11);
                                    }
                                    if (ufuVarI2.isNull(i12)) {
                                        strQ6 = null;
                                    } else {
                                        strQ6 = ufuVarI2.Q0(i12);
                                    }
                                    if (ufuVarI2.isNull(i13)) {
                                        strQ7 = null;
                                    } else {
                                        strQ7 = ufuVarI2.Q0(i13);
                                    }
                                    ehtVar2 = new eht(lValueOf2, strQ5, strQ6, strQ7);
                                }
                            }
                            i14 = iG43;
                            if (ufuVarI2.isNull(i14)) {
                                i15 = iG44;
                                if (!ufuVarI2.isNull(i15)) {
                                    ghtVar2 = null;
                                }
                                hhtVar2 = new hht(j14, lValueOf5, j15, strQ15, strQ16, lValueOf6, strQ17, strQ18, strQ19, strQ20, i66, numValueOf4, z2, strQ21, fhtVar2, ehtVar2, ghtVar2);
                                objC6 = qjjVar7.c(ufuVarI2.getLong(iG23));
                                if (objC6 != null) {
                                    throw new IllegalStateException("Required value was null.");
                                }
                                list5 = (List) objC6;
                                objC7 = qjjVar8.c(ufuVarI2.getLong(iG23));
                                if (objC7 != null) {
                                    throw new IllegalStateException("Required value was null.");
                                }
                                list6 = (List) objC7;
                                objC8 = qjjVar9.c(ufuVarI2.getLong(iG23));
                                if (objC8 != null) {
                                    throw new IllegalStateException("Required value was null.");
                                }
                                list7 = (List) objC8;
                                objC9 = qjjVar10.c(ufuVarI2.getLong(iG23));
                                if (objC9 != null) {
                                    throw new IllegalStateException("Required value was null.");
                                }
                                list8 = (List) objC9;
                                hqtVar2 = (hqt) qjjVar11.c(ufuVarI2.getLong(iG23));
                                objC10 = qjjVar12.c(ufuVarI2.getLong(iG23));
                                if (objC10 != null) {
                                    throw new IllegalStateException("Required value was null.");
                                }
                                arrayList2.add(new h8h(hhtVar2, list5, list6, list7, list8, hqtVar2, (List) objC10));
                                iG43 = i14;
                                iG44 = i15;
                                iG27 = iG27;
                                iG25 = i63;
                                iG26 = i65;
                                iG38 = i9;
                                iG24 = i60;
                                i57 = i58;
                                i51 = i64;
                                i50 = i67;
                                i49 = i8;
                                i48 = i69;
                                i56 = i59;
                                iG39 = i10;
                                iG40 = i11;
                                iG41 = i12;
                                iG42 = i13;
                            } else {
                                i15 = iG44;
                            }
                            if (ufuVarI2.isNull(i14)) {
                                numValueOf2 = null;
                            } else {
                                numValueOf2 = Integer.valueOf((int) ufuVarI2.getLong(i14));
                            }
                            if (ufuVarI2.isNull(i15)) {
                                strQ4 = null;
                            } else {
                                strQ4 = ufuVarI2.Q0(i15);
                            }
                            ghtVar2 = new ght(numValueOf2, strQ4);
                            hhtVar2 = new hht(j14, lValueOf5, j15, strQ15, strQ16, lValueOf6, strQ17, strQ18, strQ19, strQ20, i66, numValueOf4, z2, strQ21, fhtVar2, ehtVar2, ghtVar2);
                            objC6 = qjjVar7.c(ufuVarI2.getLong(iG23));
                            if (objC6 != null) {
                                throw new IllegalStateException("Required value was null.");
                            }
                            list5 = (List) objC6;
                            objC7 = qjjVar8.c(ufuVarI2.getLong(iG23));
                            if (objC7 != null) {
                                throw new IllegalStateException("Required value was null.");
                            }
                            list6 = (List) objC7;
                            objC8 = qjjVar9.c(ufuVarI2.getLong(iG23));
                            if (objC8 != null) {
                                throw new IllegalStateException("Required value was null.");
                            }
                            list7 = (List) objC8;
                            objC9 = qjjVar10.c(ufuVarI2.getLong(iG23));
                            if (objC9 != null) {
                                throw new IllegalStateException("Required value was null.");
                            }
                            list8 = (List) objC9;
                            hqtVar2 = (hqt) qjjVar11.c(ufuVarI2.getLong(iG23));
                            objC10 = qjjVar12.c(ufuVarI2.getLong(iG23));
                            if (objC10 != null) {
                                throw new IllegalStateException("Required value was null.");
                            }
                            arrayList2.add(new h8h(hhtVar2, list5, list6, list7, list8, hqtVar2, (List) objC10));
                            iG43 = i14;
                            iG44 = i15;
                            iG27 = iG27;
                            iG25 = i63;
                            iG26 = i65;
                            iG38 = i9;
                            iG24 = i60;
                            i57 = i58;
                            i51 = i64;
                            i50 = i67;
                            i49 = i8;
                            i48 = i69;
                            i56 = i59;
                            iG39 = i10;
                            iG40 = i11;
                            iG41 = i12;
                            iG42 = i13;
                        } else {
                            i11 = iG40;
                        }
                        i12 = iG41;
                        i13 = iG42;
                        if (ufuVarI2.isNull(i10)) {
                            lValueOf2 = null;
                        } else {
                            lValueOf2 = Long.valueOf(ufuVarI2.getLong(i10));
                        }
                        if (ufuVarI2.isNull(i11)) {
                            strQ5 = null;
                        } else {
                            strQ5 = ufuVarI2.Q0(i11);
                        }
                        if (ufuVarI2.isNull(i12)) {
                            strQ6 = null;
                        } else {
                            strQ6 = ufuVarI2.Q0(i12);
                        }
                        if (ufuVarI2.isNull(i13)) {
                            strQ7 = null;
                        } else {
                            strQ7 = ufuVarI2.Q0(i13);
                        }
                        ehtVar2 = new eht(lValueOf2, strQ5, strQ6, strQ7);
                        i14 = iG43;
                        if (ufuVarI2.isNull(i14)) {
                            i15 = iG44;
                            if (!ufuVarI2.isNull(i15)) {
                                ghtVar2 = null;
                            }
                            hhtVar2 = new hht(j14, lValueOf5, j15, strQ15, strQ16, lValueOf6, strQ17, strQ18, strQ19, strQ20, i66, numValueOf4, z2, strQ21, fhtVar2, ehtVar2, ghtVar2);
                            objC6 = qjjVar7.c(ufuVarI2.getLong(iG23));
                            if (objC6 != null) {
                                throw new IllegalStateException("Required value was null.");
                            }
                            list5 = (List) objC6;
                            objC7 = qjjVar8.c(ufuVarI2.getLong(iG23));
                            if (objC7 != null) {
                                throw new IllegalStateException("Required value was null.");
                            }
                            list6 = (List) objC7;
                            objC8 = qjjVar9.c(ufuVarI2.getLong(iG23));
                            if (objC8 != null) {
                                throw new IllegalStateException("Required value was null.");
                            }
                            list7 = (List) objC8;
                            objC9 = qjjVar10.c(ufuVarI2.getLong(iG23));
                            if (objC9 != null) {
                                throw new IllegalStateException("Required value was null.");
                            }
                            list8 = (List) objC9;
                            hqtVar2 = (hqt) qjjVar11.c(ufuVarI2.getLong(iG23));
                            objC10 = qjjVar12.c(ufuVarI2.getLong(iG23));
                            if (objC10 != null) {
                                throw new IllegalStateException("Required value was null.");
                            }
                            arrayList2.add(new h8h(hhtVar2, list5, list6, list7, list8, hqtVar2, (List) objC10));
                            iG43 = i14;
                            iG44 = i15;
                            iG27 = iG27;
                            iG25 = i63;
                            iG26 = i65;
                            iG38 = i9;
                            iG24 = i60;
                            i57 = i58;
                            i51 = i64;
                            i50 = i67;
                            i49 = i8;
                            i48 = i69;
                            i56 = i59;
                            iG39 = i10;
                            iG40 = i11;
                            iG41 = i12;
                            iG42 = i13;
                        } else {
                            i15 = iG44;
                        }
                        if (ufuVarI2.isNull(i14)) {
                            numValueOf2 = null;
                        } else {
                            numValueOf2 = Integer.valueOf((int) ufuVarI2.getLong(i14));
                        }
                        if (ufuVarI2.isNull(i15)) {
                            strQ4 = null;
                        } else {
                            strQ4 = ufuVarI2.Q0(i15);
                        }
                        ghtVar2 = new ght(numValueOf2, strQ4);
                        hhtVar2 = new hht(j14, lValueOf5, j15, strQ15, strQ16, lValueOf6, strQ17, strQ18, strQ19, strQ20, i66, numValueOf4, z2, strQ21, fhtVar2, ehtVar2, ghtVar2);
                        objC6 = qjjVar7.c(ufuVarI2.getLong(iG23));
                        if (objC6 != null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        list5 = (List) objC6;
                        objC7 = qjjVar8.c(ufuVarI2.getLong(iG23));
                        if (objC7 != null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        list6 = (List) objC7;
                        objC8 = qjjVar9.c(ufuVarI2.getLong(iG23));
                        if (objC8 != null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        list7 = (List) objC8;
                        objC9 = qjjVar10.c(ufuVarI2.getLong(iG23));
                        if (objC9 != null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        list8 = (List) objC9;
                        hqtVar2 = (hqt) qjjVar11.c(ufuVarI2.getLong(iG23));
                        objC10 = qjjVar12.c(ufuVarI2.getLong(iG23));
                        if (objC10 != null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        arrayList2.add(new h8h(hhtVar2, list5, list6, list7, list8, hqtVar2, (List) objC10));
                        iG43 = i14;
                        iG44 = i15;
                        iG27 = iG27;
                        iG25 = i63;
                        iG26 = i65;
                        iG38 = i9;
                        iG24 = i60;
                        i57 = i58;
                        i51 = i64;
                        i50 = i67;
                        i49 = i8;
                        i48 = i69;
                        i56 = i59;
                        iG39 = i10;
                        iG40 = i11;
                        iG41 = i12;
                        iG42 = i13;
                    }
                    ufuVarI2.close();
                    return arrayList2;
                } catch (Throwable th2) {
                    ufuVarI2.close();
                    throw th2;
                }
        }
    }
}
