package defpackage;

import com.alltrails.alltrails.ui.recordingshare.RecordingShareFragment;
import com.mapbox.common.HttpHeaders;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ua5 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ua5(long j, RecordingShareFragment recordingShareFragment, long j2) {
        this.b = (byte) 1;
        this.c = j;
        this.e = recordingShareFragment;
        this.d = j2;
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0329 A[Catch: all -> 0x018a, TryCatch #1 {all -> 0x018a, blocks: (B:22:0x00b6, B:23:0x016c, B:25:0x0172, B:27:0x017f, B:31:0x018f, B:33:0x0199, B:34:0x01a1, B:36:0x01ab, B:37:0x01b3, B:39:0x01bd, B:40:0x01c5, B:42:0x01d7, B:44:0x01e4, B:45:0x0204, B:47:0x020a, B:51:0x0221, B:56:0x023b, B:61:0x0251, B:66:0x0263, B:71:0x0277, B:76:0x028b, B:81:0x02bf, B:86:0x02ce, B:88:0x02da, B:94:0x02f4, B:98:0x0306, B:103:0x031b, B:104:0x0323, B:106:0x0329, B:108:0x0331, B:110:0x0339, B:120:0x0363, B:124:0x0379, B:128:0x038b, B:132:0x039d, B:137:0x03b2, B:138:0x03ba, B:140:0x03c0, B:145:0x03ce, B:149:0x03df, B:153:0x03eb, B:154:0x03f2, B:156:0x0401, B:158:0x040f, B:160:0x041d, B:162:0x042b, B:164:0x0445, B:165:0x047b, B:166:0x0482, B:167:0x0483, B:168:0x048a, B:169:0x048b, B:170:0x0492, B:171:0x0493, B:172:0x049a, B:173:0x049b, B:174:0x04a2, B:152:0x03e7, B:148:0x03d6, B:136:0x03a9, B:131:0x0395, B:127:0x0383, B:123:0x036d, B:102:0x0312, B:97:0x02fe, B:80:0x02af, B:75:0x0284, B:70:0x0270, B:65:0x025c, B:60:0x0246, B:55:0x0234, B:50:0x0217), top: B:342:0x00b6 }] */
    /* JADX WARN: Code duplicated, block: B:108:0x0331 A[Catch: all -> 0x018a, TryCatch #1 {all -> 0x018a, blocks: (B:22:0x00b6, B:23:0x016c, B:25:0x0172, B:27:0x017f, B:31:0x018f, B:33:0x0199, B:34:0x01a1, B:36:0x01ab, B:37:0x01b3, B:39:0x01bd, B:40:0x01c5, B:42:0x01d7, B:44:0x01e4, B:45:0x0204, B:47:0x020a, B:51:0x0221, B:56:0x023b, B:61:0x0251, B:66:0x0263, B:71:0x0277, B:76:0x028b, B:81:0x02bf, B:86:0x02ce, B:88:0x02da, B:94:0x02f4, B:98:0x0306, B:103:0x031b, B:104:0x0323, B:106:0x0329, B:108:0x0331, B:110:0x0339, B:120:0x0363, B:124:0x0379, B:128:0x038b, B:132:0x039d, B:137:0x03b2, B:138:0x03ba, B:140:0x03c0, B:145:0x03ce, B:149:0x03df, B:153:0x03eb, B:154:0x03f2, B:156:0x0401, B:158:0x040f, B:160:0x041d, B:162:0x042b, B:164:0x0445, B:165:0x047b, B:166:0x0482, B:167:0x0483, B:168:0x048a, B:169:0x048b, B:170:0x0492, B:171:0x0493, B:172:0x049a, B:173:0x049b, B:174:0x04a2, B:152:0x03e7, B:148:0x03d6, B:136:0x03a9, B:131:0x0395, B:127:0x0383, B:123:0x036d, B:102:0x0312, B:97:0x02fe, B:80:0x02af, B:75:0x0284, B:70:0x0270, B:65:0x025c, B:60:0x0246, B:55:0x0234, B:50:0x0217), top: B:342:0x00b6 }] */
    /* JADX WARN: Code duplicated, block: B:110:0x0339 A[Catch: all -> 0x018a, TryCatch #1 {all -> 0x018a, blocks: (B:22:0x00b6, B:23:0x016c, B:25:0x0172, B:27:0x017f, B:31:0x018f, B:33:0x0199, B:34:0x01a1, B:36:0x01ab, B:37:0x01b3, B:39:0x01bd, B:40:0x01c5, B:42:0x01d7, B:44:0x01e4, B:45:0x0204, B:47:0x020a, B:51:0x0221, B:56:0x023b, B:61:0x0251, B:66:0x0263, B:71:0x0277, B:76:0x028b, B:81:0x02bf, B:86:0x02ce, B:88:0x02da, B:94:0x02f4, B:98:0x0306, B:103:0x031b, B:104:0x0323, B:106:0x0329, B:108:0x0331, B:110:0x0339, B:120:0x0363, B:124:0x0379, B:128:0x038b, B:132:0x039d, B:137:0x03b2, B:138:0x03ba, B:140:0x03c0, B:145:0x03ce, B:149:0x03df, B:153:0x03eb, B:154:0x03f2, B:156:0x0401, B:158:0x040f, B:160:0x041d, B:162:0x042b, B:164:0x0445, B:165:0x047b, B:166:0x0482, B:167:0x0483, B:168:0x048a, B:169:0x048b, B:170:0x0492, B:171:0x0493, B:172:0x049a, B:173:0x049b, B:174:0x04a2, B:152:0x03e7, B:148:0x03d6, B:136:0x03a9, B:131:0x0395, B:127:0x0383, B:123:0x036d, B:102:0x0312, B:97:0x02fe, B:80:0x02af, B:75:0x0284, B:70:0x0270, B:65:0x025c, B:60:0x0246, B:55:0x0234, B:50:0x0217), top: B:342:0x00b6 }] */
    /* JADX WARN: Code duplicated, block: B:112:0x0343  */
    /* JADX WARN: Code duplicated, block: B:113:0x0344  */
    /* JADX WARN: Code duplicated, block: B:115:0x0354  */
    /* JADX WARN: Code duplicated, block: B:117:0x0359  */
    /* JADX WARN: Code duplicated, block: B:119:0x035e  */
    /* JADX WARN: Code duplicated, block: B:122:0x0369  */
    /* JADX WARN: Code duplicated, block: B:123:0x036d A[Catch: all -> 0x018a, TryCatch #1 {all -> 0x018a, blocks: (B:22:0x00b6, B:23:0x016c, B:25:0x0172, B:27:0x017f, B:31:0x018f, B:33:0x0199, B:34:0x01a1, B:36:0x01ab, B:37:0x01b3, B:39:0x01bd, B:40:0x01c5, B:42:0x01d7, B:44:0x01e4, B:45:0x0204, B:47:0x020a, B:51:0x0221, B:56:0x023b, B:61:0x0251, B:66:0x0263, B:71:0x0277, B:76:0x028b, B:81:0x02bf, B:86:0x02ce, B:88:0x02da, B:94:0x02f4, B:98:0x0306, B:103:0x031b, B:104:0x0323, B:106:0x0329, B:108:0x0331, B:110:0x0339, B:120:0x0363, B:124:0x0379, B:128:0x038b, B:132:0x039d, B:137:0x03b2, B:138:0x03ba, B:140:0x03c0, B:145:0x03ce, B:149:0x03df, B:153:0x03eb, B:154:0x03f2, B:156:0x0401, B:158:0x040f, B:160:0x041d, B:162:0x042b, B:164:0x0445, B:165:0x047b, B:166:0x0482, B:167:0x0483, B:168:0x048a, B:169:0x048b, B:170:0x0492, B:171:0x0493, B:172:0x049a, B:173:0x049b, B:174:0x04a2, B:152:0x03e7, B:148:0x03d6, B:136:0x03a9, B:131:0x0395, B:127:0x0383, B:123:0x036d, B:102:0x0312, B:97:0x02fe, B:80:0x02af, B:75:0x0284, B:70:0x0270, B:65:0x025c, B:60:0x0246, B:55:0x0234, B:50:0x0217), top: B:342:0x00b6 }] */
    /* JADX WARN: Code duplicated, block: B:126:0x037f  */
    /* JADX WARN: Code duplicated, block: B:127:0x0383 A[Catch: all -> 0x018a, TryCatch #1 {all -> 0x018a, blocks: (B:22:0x00b6, B:23:0x016c, B:25:0x0172, B:27:0x017f, B:31:0x018f, B:33:0x0199, B:34:0x01a1, B:36:0x01ab, B:37:0x01b3, B:39:0x01bd, B:40:0x01c5, B:42:0x01d7, B:44:0x01e4, B:45:0x0204, B:47:0x020a, B:51:0x0221, B:56:0x023b, B:61:0x0251, B:66:0x0263, B:71:0x0277, B:76:0x028b, B:81:0x02bf, B:86:0x02ce, B:88:0x02da, B:94:0x02f4, B:98:0x0306, B:103:0x031b, B:104:0x0323, B:106:0x0329, B:108:0x0331, B:110:0x0339, B:120:0x0363, B:124:0x0379, B:128:0x038b, B:132:0x039d, B:137:0x03b2, B:138:0x03ba, B:140:0x03c0, B:145:0x03ce, B:149:0x03df, B:153:0x03eb, B:154:0x03f2, B:156:0x0401, B:158:0x040f, B:160:0x041d, B:162:0x042b, B:164:0x0445, B:165:0x047b, B:166:0x0482, B:167:0x0483, B:168:0x048a, B:169:0x048b, B:170:0x0492, B:171:0x0493, B:172:0x049a, B:173:0x049b, B:174:0x04a2, B:152:0x03e7, B:148:0x03d6, B:136:0x03a9, B:131:0x0395, B:127:0x0383, B:123:0x036d, B:102:0x0312, B:97:0x02fe, B:80:0x02af, B:75:0x0284, B:70:0x0270, B:65:0x025c, B:60:0x0246, B:55:0x0234, B:50:0x0217), top: B:342:0x00b6 }] */
    /* JADX WARN: Code duplicated, block: B:130:0x0391  */
    /* JADX WARN: Code duplicated, block: B:131:0x0395 A[Catch: all -> 0x018a, TryCatch #1 {all -> 0x018a, blocks: (B:22:0x00b6, B:23:0x016c, B:25:0x0172, B:27:0x017f, B:31:0x018f, B:33:0x0199, B:34:0x01a1, B:36:0x01ab, B:37:0x01b3, B:39:0x01bd, B:40:0x01c5, B:42:0x01d7, B:44:0x01e4, B:45:0x0204, B:47:0x020a, B:51:0x0221, B:56:0x023b, B:61:0x0251, B:66:0x0263, B:71:0x0277, B:76:0x028b, B:81:0x02bf, B:86:0x02ce, B:88:0x02da, B:94:0x02f4, B:98:0x0306, B:103:0x031b, B:104:0x0323, B:106:0x0329, B:108:0x0331, B:110:0x0339, B:120:0x0363, B:124:0x0379, B:128:0x038b, B:132:0x039d, B:137:0x03b2, B:138:0x03ba, B:140:0x03c0, B:145:0x03ce, B:149:0x03df, B:153:0x03eb, B:154:0x03f2, B:156:0x0401, B:158:0x040f, B:160:0x041d, B:162:0x042b, B:164:0x0445, B:165:0x047b, B:166:0x0482, B:167:0x0483, B:168:0x048a, B:169:0x048b, B:170:0x0492, B:171:0x0493, B:172:0x049a, B:173:0x049b, B:174:0x04a2, B:152:0x03e7, B:148:0x03d6, B:136:0x03a9, B:131:0x0395, B:127:0x0383, B:123:0x036d, B:102:0x0312, B:97:0x02fe, B:80:0x02af, B:75:0x0284, B:70:0x0270, B:65:0x025c, B:60:0x0246, B:55:0x0234, B:50:0x0217), top: B:342:0x00b6 }] */
    /* JADX WARN: Code duplicated, block: B:134:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:136:0x03a9 A[Catch: all -> 0x018a, TryCatch #1 {all -> 0x018a, blocks: (B:22:0x00b6, B:23:0x016c, B:25:0x0172, B:27:0x017f, B:31:0x018f, B:33:0x0199, B:34:0x01a1, B:36:0x01ab, B:37:0x01b3, B:39:0x01bd, B:40:0x01c5, B:42:0x01d7, B:44:0x01e4, B:45:0x0204, B:47:0x020a, B:51:0x0221, B:56:0x023b, B:61:0x0251, B:66:0x0263, B:71:0x0277, B:76:0x028b, B:81:0x02bf, B:86:0x02ce, B:88:0x02da, B:94:0x02f4, B:98:0x0306, B:103:0x031b, B:104:0x0323, B:106:0x0329, B:108:0x0331, B:110:0x0339, B:120:0x0363, B:124:0x0379, B:128:0x038b, B:132:0x039d, B:137:0x03b2, B:138:0x03ba, B:140:0x03c0, B:145:0x03ce, B:149:0x03df, B:153:0x03eb, B:154:0x03f2, B:156:0x0401, B:158:0x040f, B:160:0x041d, B:162:0x042b, B:164:0x0445, B:165:0x047b, B:166:0x0482, B:167:0x0483, B:168:0x048a, B:169:0x048b, B:170:0x0492, B:171:0x0493, B:172:0x049a, B:173:0x049b, B:174:0x04a2, B:152:0x03e7, B:148:0x03d6, B:136:0x03a9, B:131:0x0395, B:127:0x0383, B:123:0x036d, B:102:0x0312, B:97:0x02fe, B:80:0x02af, B:75:0x0284, B:70:0x0270, B:65:0x025c, B:60:0x0246, B:55:0x0234, B:50:0x0217), top: B:342:0x00b6 }] */
    /* JADX WARN: Code duplicated, block: B:140:0x03c0 A[Catch: all -> 0x018a, TryCatch #1 {all -> 0x018a, blocks: (B:22:0x00b6, B:23:0x016c, B:25:0x0172, B:27:0x017f, B:31:0x018f, B:33:0x0199, B:34:0x01a1, B:36:0x01ab, B:37:0x01b3, B:39:0x01bd, B:40:0x01c5, B:42:0x01d7, B:44:0x01e4, B:45:0x0204, B:47:0x020a, B:51:0x0221, B:56:0x023b, B:61:0x0251, B:66:0x0263, B:71:0x0277, B:76:0x028b, B:81:0x02bf, B:86:0x02ce, B:88:0x02da, B:94:0x02f4, B:98:0x0306, B:103:0x031b, B:104:0x0323, B:106:0x0329, B:108:0x0331, B:110:0x0339, B:120:0x0363, B:124:0x0379, B:128:0x038b, B:132:0x039d, B:137:0x03b2, B:138:0x03ba, B:140:0x03c0, B:145:0x03ce, B:149:0x03df, B:153:0x03eb, B:154:0x03f2, B:156:0x0401, B:158:0x040f, B:160:0x041d, B:162:0x042b, B:164:0x0445, B:165:0x047b, B:166:0x0482, B:167:0x0483, B:168:0x048a, B:169:0x048b, B:170:0x0492, B:171:0x0493, B:172:0x049a, B:173:0x049b, B:174:0x04a2, B:152:0x03e7, B:148:0x03d6, B:136:0x03a9, B:131:0x0395, B:127:0x0383, B:123:0x036d, B:102:0x0312, B:97:0x02fe, B:80:0x02af, B:75:0x0284, B:70:0x0270, B:65:0x025c, B:60:0x0246, B:55:0x0234, B:50:0x0217), top: B:342:0x00b6 }] */
    /* JADX WARN: Code duplicated, block: B:142:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:143:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:144:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:147:0x03d4  */
    /* JADX WARN: Code duplicated, block: B:148:0x03d6 A[Catch: all -> 0x018a, TryCatch #1 {all -> 0x018a, blocks: (B:22:0x00b6, B:23:0x016c, B:25:0x0172, B:27:0x017f, B:31:0x018f, B:33:0x0199, B:34:0x01a1, B:36:0x01ab, B:37:0x01b3, B:39:0x01bd, B:40:0x01c5, B:42:0x01d7, B:44:0x01e4, B:45:0x0204, B:47:0x020a, B:51:0x0221, B:56:0x023b, B:61:0x0251, B:66:0x0263, B:71:0x0277, B:76:0x028b, B:81:0x02bf, B:86:0x02ce, B:88:0x02da, B:94:0x02f4, B:98:0x0306, B:103:0x031b, B:104:0x0323, B:106:0x0329, B:108:0x0331, B:110:0x0339, B:120:0x0363, B:124:0x0379, B:128:0x038b, B:132:0x039d, B:137:0x03b2, B:138:0x03ba, B:140:0x03c0, B:145:0x03ce, B:149:0x03df, B:153:0x03eb, B:154:0x03f2, B:156:0x0401, B:158:0x040f, B:160:0x041d, B:162:0x042b, B:164:0x0445, B:165:0x047b, B:166:0x0482, B:167:0x0483, B:168:0x048a, B:169:0x048b, B:170:0x0492, B:171:0x0493, B:172:0x049a, B:173:0x049b, B:174:0x04a2, B:152:0x03e7, B:148:0x03d6, B:136:0x03a9, B:131:0x0395, B:127:0x0383, B:123:0x036d, B:102:0x0312, B:97:0x02fe, B:80:0x02af, B:75:0x0284, B:70:0x0270, B:65:0x025c, B:60:0x0246, B:55:0x0234, B:50:0x0217), top: B:342:0x00b6 }] */
    /* JADX WARN: Code duplicated, block: B:151:0x03e5  */
    /* JADX WARN: Code duplicated, block: B:152:0x03e7 A[Catch: all -> 0x018a, TryCatch #1 {all -> 0x018a, blocks: (B:22:0x00b6, B:23:0x016c, B:25:0x0172, B:27:0x017f, B:31:0x018f, B:33:0x0199, B:34:0x01a1, B:36:0x01ab, B:37:0x01b3, B:39:0x01bd, B:40:0x01c5, B:42:0x01d7, B:44:0x01e4, B:45:0x0204, B:47:0x020a, B:51:0x0221, B:56:0x023b, B:61:0x0251, B:66:0x0263, B:71:0x0277, B:76:0x028b, B:81:0x02bf, B:86:0x02ce, B:88:0x02da, B:94:0x02f4, B:98:0x0306, B:103:0x031b, B:104:0x0323, B:106:0x0329, B:108:0x0331, B:110:0x0339, B:120:0x0363, B:124:0x0379, B:128:0x038b, B:132:0x039d, B:137:0x03b2, B:138:0x03ba, B:140:0x03c0, B:145:0x03ce, B:149:0x03df, B:153:0x03eb, B:154:0x03f2, B:156:0x0401, B:158:0x040f, B:160:0x041d, B:162:0x042b, B:164:0x0445, B:165:0x047b, B:166:0x0482, B:167:0x0483, B:168:0x048a, B:169:0x048b, B:170:0x0492, B:171:0x0493, B:172:0x049a, B:173:0x049b, B:174:0x04a2, B:152:0x03e7, B:148:0x03d6, B:136:0x03a9, B:131:0x0395, B:127:0x0383, B:123:0x036d, B:102:0x0312, B:97:0x02fe, B:80:0x02af, B:75:0x0284, B:70:0x0270, B:65:0x025c, B:60:0x0246, B:55:0x0234, B:50:0x0217), top: B:342:0x00b6 }] */
    /* JADX WARN: Code duplicated, block: B:156:0x0401 A[Catch: all -> 0x018a, TryCatch #1 {all -> 0x018a, blocks: (B:22:0x00b6, B:23:0x016c, B:25:0x0172, B:27:0x017f, B:31:0x018f, B:33:0x0199, B:34:0x01a1, B:36:0x01ab, B:37:0x01b3, B:39:0x01bd, B:40:0x01c5, B:42:0x01d7, B:44:0x01e4, B:45:0x0204, B:47:0x020a, B:51:0x0221, B:56:0x023b, B:61:0x0251, B:66:0x0263, B:71:0x0277, B:76:0x028b, B:81:0x02bf, B:86:0x02ce, B:88:0x02da, B:94:0x02f4, B:98:0x0306, B:103:0x031b, B:104:0x0323, B:106:0x0329, B:108:0x0331, B:110:0x0339, B:120:0x0363, B:124:0x0379, B:128:0x038b, B:132:0x039d, B:137:0x03b2, B:138:0x03ba, B:140:0x03c0, B:145:0x03ce, B:149:0x03df, B:153:0x03eb, B:154:0x03f2, B:156:0x0401, B:158:0x040f, B:160:0x041d, B:162:0x042b, B:164:0x0445, B:165:0x047b, B:166:0x0482, B:167:0x0483, B:168:0x048a, B:169:0x048b, B:170:0x0492, B:171:0x0493, B:172:0x049a, B:173:0x049b, B:174:0x04a2, B:152:0x03e7, B:148:0x03d6, B:136:0x03a9, B:131:0x0395, B:127:0x0383, B:123:0x036d, B:102:0x0312, B:97:0x02fe, B:80:0x02af, B:75:0x0284, B:70:0x0270, B:65:0x025c, B:60:0x0246, B:55:0x0234, B:50:0x0217), top: B:342:0x00b6 }] */
    /* JADX WARN: Code duplicated, block: B:158:0x040f A[Catch: all -> 0x018a, TryCatch #1 {all -> 0x018a, blocks: (B:22:0x00b6, B:23:0x016c, B:25:0x0172, B:27:0x017f, B:31:0x018f, B:33:0x0199, B:34:0x01a1, B:36:0x01ab, B:37:0x01b3, B:39:0x01bd, B:40:0x01c5, B:42:0x01d7, B:44:0x01e4, B:45:0x0204, B:47:0x020a, B:51:0x0221, B:56:0x023b, B:61:0x0251, B:66:0x0263, B:71:0x0277, B:76:0x028b, B:81:0x02bf, B:86:0x02ce, B:88:0x02da, B:94:0x02f4, B:98:0x0306, B:103:0x031b, B:104:0x0323, B:106:0x0329, B:108:0x0331, B:110:0x0339, B:120:0x0363, B:124:0x0379, B:128:0x038b, B:132:0x039d, B:137:0x03b2, B:138:0x03ba, B:140:0x03c0, B:145:0x03ce, B:149:0x03df, B:153:0x03eb, B:154:0x03f2, B:156:0x0401, B:158:0x040f, B:160:0x041d, B:162:0x042b, B:164:0x0445, B:165:0x047b, B:166:0x0482, B:167:0x0483, B:168:0x048a, B:169:0x048b, B:170:0x0492, B:171:0x0493, B:172:0x049a, B:173:0x049b, B:174:0x04a2, B:152:0x03e7, B:148:0x03d6, B:136:0x03a9, B:131:0x0395, B:127:0x0383, B:123:0x036d, B:102:0x0312, B:97:0x02fe, B:80:0x02af, B:75:0x0284, B:70:0x0270, B:65:0x025c, B:60:0x0246, B:55:0x0234, B:50:0x0217), top: B:342:0x00b6 }] */
    /* JADX WARN: Code duplicated, block: B:160:0x041d A[Catch: all -> 0x018a, TryCatch #1 {all -> 0x018a, blocks: (B:22:0x00b6, B:23:0x016c, B:25:0x0172, B:27:0x017f, B:31:0x018f, B:33:0x0199, B:34:0x01a1, B:36:0x01ab, B:37:0x01b3, B:39:0x01bd, B:40:0x01c5, B:42:0x01d7, B:44:0x01e4, B:45:0x0204, B:47:0x020a, B:51:0x0221, B:56:0x023b, B:61:0x0251, B:66:0x0263, B:71:0x0277, B:76:0x028b, B:81:0x02bf, B:86:0x02ce, B:88:0x02da, B:94:0x02f4, B:98:0x0306, B:103:0x031b, B:104:0x0323, B:106:0x0329, B:108:0x0331, B:110:0x0339, B:120:0x0363, B:124:0x0379, B:128:0x038b, B:132:0x039d, B:137:0x03b2, B:138:0x03ba, B:140:0x03c0, B:145:0x03ce, B:149:0x03df, B:153:0x03eb, B:154:0x03f2, B:156:0x0401, B:158:0x040f, B:160:0x041d, B:162:0x042b, B:164:0x0445, B:165:0x047b, B:166:0x0482, B:167:0x0483, B:168:0x048a, B:169:0x048b, B:170:0x0492, B:171:0x0493, B:172:0x049a, B:173:0x049b, B:174:0x04a2, B:152:0x03e7, B:148:0x03d6, B:136:0x03a9, B:131:0x0395, B:127:0x0383, B:123:0x036d, B:102:0x0312, B:97:0x02fe, B:80:0x02af, B:75:0x0284, B:70:0x0270, B:65:0x025c, B:60:0x0246, B:55:0x0234, B:50:0x0217), top: B:342:0x00b6 }] */
    /* JADX WARN: Code duplicated, block: B:162:0x042b A[Catch: all -> 0x018a, TryCatch #1 {all -> 0x018a, blocks: (B:22:0x00b6, B:23:0x016c, B:25:0x0172, B:27:0x017f, B:31:0x018f, B:33:0x0199, B:34:0x01a1, B:36:0x01ab, B:37:0x01b3, B:39:0x01bd, B:40:0x01c5, B:42:0x01d7, B:44:0x01e4, B:45:0x0204, B:47:0x020a, B:51:0x0221, B:56:0x023b, B:61:0x0251, B:66:0x0263, B:71:0x0277, B:76:0x028b, B:81:0x02bf, B:86:0x02ce, B:88:0x02da, B:94:0x02f4, B:98:0x0306, B:103:0x031b, B:104:0x0323, B:106:0x0329, B:108:0x0331, B:110:0x0339, B:120:0x0363, B:124:0x0379, B:128:0x038b, B:132:0x039d, B:137:0x03b2, B:138:0x03ba, B:140:0x03c0, B:145:0x03ce, B:149:0x03df, B:153:0x03eb, B:154:0x03f2, B:156:0x0401, B:158:0x040f, B:160:0x041d, B:162:0x042b, B:164:0x0445, B:165:0x047b, B:166:0x0482, B:167:0x0483, B:168:0x048a, B:169:0x048b, B:170:0x0492, B:171:0x0493, B:172:0x049a, B:173:0x049b, B:174:0x04a2, B:152:0x03e7, B:148:0x03d6, B:136:0x03a9, B:131:0x0395, B:127:0x0383, B:123:0x036d, B:102:0x0312, B:97:0x02fe, B:80:0x02af, B:75:0x0284, B:70:0x0270, B:65:0x025c, B:60:0x0246, B:55:0x0234, B:50:0x0217), top: B:342:0x00b6 }] */
    /* JADX WARN: Code duplicated, block: B:164:0x0445 A[Catch: all -> 0x018a, LOOP:1: B:45:0x0204->B:164:0x0445, LOOP_END, TryCatch #1 {all -> 0x018a, blocks: (B:22:0x00b6, B:23:0x016c, B:25:0x0172, B:27:0x017f, B:31:0x018f, B:33:0x0199, B:34:0x01a1, B:36:0x01ab, B:37:0x01b3, B:39:0x01bd, B:40:0x01c5, B:42:0x01d7, B:44:0x01e4, B:45:0x0204, B:47:0x020a, B:51:0x0221, B:56:0x023b, B:61:0x0251, B:66:0x0263, B:71:0x0277, B:76:0x028b, B:81:0x02bf, B:86:0x02ce, B:88:0x02da, B:94:0x02f4, B:98:0x0306, B:103:0x031b, B:104:0x0323, B:106:0x0329, B:108:0x0331, B:110:0x0339, B:120:0x0363, B:124:0x0379, B:128:0x038b, B:132:0x039d, B:137:0x03b2, B:138:0x03ba, B:140:0x03c0, B:145:0x03ce, B:149:0x03df, B:153:0x03eb, B:154:0x03f2, B:156:0x0401, B:158:0x040f, B:160:0x041d, B:162:0x042b, B:164:0x0445, B:165:0x047b, B:166:0x0482, B:167:0x0483, B:168:0x048a, B:169:0x048b, B:170:0x0492, B:171:0x0493, B:172:0x049a, B:173:0x049b, B:174:0x04a2, B:152:0x03e7, B:148:0x03d6, B:136:0x03a9, B:131:0x0395, B:127:0x0383, B:123:0x036d, B:102:0x0312, B:97:0x02fe, B:80:0x02af, B:75:0x0284, B:70:0x0270, B:65:0x025c, B:60:0x0246, B:55:0x0234, B:50:0x0217), top: B:342:0x00b6 }] */
    /* JADX WARN: Code duplicated, block: B:268:0x0796 A[Catch: all -> 0x05f8, TryCatch #0 {all -> 0x05f8, blocks: (B:185:0x0528, B:186:0x05da, B:188:0x05e0, B:190:0x05ed, B:194:0x05fd, B:196:0x0607, B:197:0x060f, B:199:0x0619, B:200:0x0621, B:202:0x062b, B:203:0x0633, B:205:0x0645, B:207:0x0652, B:208:0x0674, B:210:0x067a, B:214:0x0691, B:218:0x06a8, B:223:0x06be, B:228:0x06d0, B:233:0x06e4, B:238:0x06f8, B:243:0x072c, B:248:0x073b, B:250:0x0747, B:256:0x0761, B:260:0x0773, B:265:0x0788, B:266:0x0790, B:268:0x0796, B:270:0x079e, B:272:0x07a6, B:282:0x07d0, B:286:0x07e6, B:290:0x07f8, B:294:0x080a, B:299:0x081f, B:300:0x0827, B:302:0x082d, B:307:0x083b, B:311:0x084c, B:315:0x0858, B:316:0x085f, B:318:0x086e, B:320:0x087c, B:322:0x088a, B:324:0x0898, B:326:0x08b2, B:327:0x08e6, B:328:0x08ed, B:329:0x08ee, B:330:0x08f5, B:331:0x08f6, B:332:0x08fd, B:333:0x08fe, B:334:0x0905, B:335:0x0906, B:336:0x090d, B:314:0x0854, B:310:0x0843, B:298:0x0816, B:293:0x0802, B:289:0x07f0, B:285:0x07da, B:264:0x077f, B:259:0x076b, B:242:0x071c, B:237:0x06f1, B:232:0x06dd, B:227:0x06c9, B:222:0x06b3, B:217:0x06a2, B:213:0x0687), top: B:341:0x0528 }] */
    /* JADX WARN: Code duplicated, block: B:270:0x079e A[Catch: all -> 0x05f8, TryCatch #0 {all -> 0x05f8, blocks: (B:185:0x0528, B:186:0x05da, B:188:0x05e0, B:190:0x05ed, B:194:0x05fd, B:196:0x0607, B:197:0x060f, B:199:0x0619, B:200:0x0621, B:202:0x062b, B:203:0x0633, B:205:0x0645, B:207:0x0652, B:208:0x0674, B:210:0x067a, B:214:0x0691, B:218:0x06a8, B:223:0x06be, B:228:0x06d0, B:233:0x06e4, B:238:0x06f8, B:243:0x072c, B:248:0x073b, B:250:0x0747, B:256:0x0761, B:260:0x0773, B:265:0x0788, B:266:0x0790, B:268:0x0796, B:270:0x079e, B:272:0x07a6, B:282:0x07d0, B:286:0x07e6, B:290:0x07f8, B:294:0x080a, B:299:0x081f, B:300:0x0827, B:302:0x082d, B:307:0x083b, B:311:0x084c, B:315:0x0858, B:316:0x085f, B:318:0x086e, B:320:0x087c, B:322:0x088a, B:324:0x0898, B:326:0x08b2, B:327:0x08e6, B:328:0x08ed, B:329:0x08ee, B:330:0x08f5, B:331:0x08f6, B:332:0x08fd, B:333:0x08fe, B:334:0x0905, B:335:0x0906, B:336:0x090d, B:314:0x0854, B:310:0x0843, B:298:0x0816, B:293:0x0802, B:289:0x07f0, B:285:0x07da, B:264:0x077f, B:259:0x076b, B:242:0x071c, B:237:0x06f1, B:232:0x06dd, B:227:0x06c9, B:222:0x06b3, B:217:0x06a2, B:213:0x0687), top: B:341:0x0528 }] */
    /* JADX WARN: Code duplicated, block: B:272:0x07a6 A[Catch: all -> 0x05f8, TryCatch #0 {all -> 0x05f8, blocks: (B:185:0x0528, B:186:0x05da, B:188:0x05e0, B:190:0x05ed, B:194:0x05fd, B:196:0x0607, B:197:0x060f, B:199:0x0619, B:200:0x0621, B:202:0x062b, B:203:0x0633, B:205:0x0645, B:207:0x0652, B:208:0x0674, B:210:0x067a, B:214:0x0691, B:218:0x06a8, B:223:0x06be, B:228:0x06d0, B:233:0x06e4, B:238:0x06f8, B:243:0x072c, B:248:0x073b, B:250:0x0747, B:256:0x0761, B:260:0x0773, B:265:0x0788, B:266:0x0790, B:268:0x0796, B:270:0x079e, B:272:0x07a6, B:282:0x07d0, B:286:0x07e6, B:290:0x07f8, B:294:0x080a, B:299:0x081f, B:300:0x0827, B:302:0x082d, B:307:0x083b, B:311:0x084c, B:315:0x0858, B:316:0x085f, B:318:0x086e, B:320:0x087c, B:322:0x088a, B:324:0x0898, B:326:0x08b2, B:327:0x08e6, B:328:0x08ed, B:329:0x08ee, B:330:0x08f5, B:331:0x08f6, B:332:0x08fd, B:333:0x08fe, B:334:0x0905, B:335:0x0906, B:336:0x090d, B:314:0x0854, B:310:0x0843, B:298:0x0816, B:293:0x0802, B:289:0x07f0, B:285:0x07da, B:264:0x077f, B:259:0x076b, B:242:0x071c, B:237:0x06f1, B:232:0x06dd, B:227:0x06c9, B:222:0x06b3, B:217:0x06a2, B:213:0x0687), top: B:341:0x0528 }] */
    /* JADX WARN: Code duplicated, block: B:274:0x07b0  */
    /* JADX WARN: Code duplicated, block: B:275:0x07b1  */
    /* JADX WARN: Code duplicated, block: B:277:0x07c1  */
    /* JADX WARN: Code duplicated, block: B:279:0x07c6  */
    /* JADX WARN: Code duplicated, block: B:281:0x07cb  */
    /* JADX WARN: Code duplicated, block: B:284:0x07d6  */
    /* JADX WARN: Code duplicated, block: B:285:0x07da A[Catch: all -> 0x05f8, TryCatch #0 {all -> 0x05f8, blocks: (B:185:0x0528, B:186:0x05da, B:188:0x05e0, B:190:0x05ed, B:194:0x05fd, B:196:0x0607, B:197:0x060f, B:199:0x0619, B:200:0x0621, B:202:0x062b, B:203:0x0633, B:205:0x0645, B:207:0x0652, B:208:0x0674, B:210:0x067a, B:214:0x0691, B:218:0x06a8, B:223:0x06be, B:228:0x06d0, B:233:0x06e4, B:238:0x06f8, B:243:0x072c, B:248:0x073b, B:250:0x0747, B:256:0x0761, B:260:0x0773, B:265:0x0788, B:266:0x0790, B:268:0x0796, B:270:0x079e, B:272:0x07a6, B:282:0x07d0, B:286:0x07e6, B:290:0x07f8, B:294:0x080a, B:299:0x081f, B:300:0x0827, B:302:0x082d, B:307:0x083b, B:311:0x084c, B:315:0x0858, B:316:0x085f, B:318:0x086e, B:320:0x087c, B:322:0x088a, B:324:0x0898, B:326:0x08b2, B:327:0x08e6, B:328:0x08ed, B:329:0x08ee, B:330:0x08f5, B:331:0x08f6, B:332:0x08fd, B:333:0x08fe, B:334:0x0905, B:335:0x0906, B:336:0x090d, B:314:0x0854, B:310:0x0843, B:298:0x0816, B:293:0x0802, B:289:0x07f0, B:285:0x07da, B:264:0x077f, B:259:0x076b, B:242:0x071c, B:237:0x06f1, B:232:0x06dd, B:227:0x06c9, B:222:0x06b3, B:217:0x06a2, B:213:0x0687), top: B:341:0x0528 }] */
    /* JADX WARN: Code duplicated, block: B:288:0x07ec  */
    /* JADX WARN: Code duplicated, block: B:289:0x07f0 A[Catch: all -> 0x05f8, TryCatch #0 {all -> 0x05f8, blocks: (B:185:0x0528, B:186:0x05da, B:188:0x05e0, B:190:0x05ed, B:194:0x05fd, B:196:0x0607, B:197:0x060f, B:199:0x0619, B:200:0x0621, B:202:0x062b, B:203:0x0633, B:205:0x0645, B:207:0x0652, B:208:0x0674, B:210:0x067a, B:214:0x0691, B:218:0x06a8, B:223:0x06be, B:228:0x06d0, B:233:0x06e4, B:238:0x06f8, B:243:0x072c, B:248:0x073b, B:250:0x0747, B:256:0x0761, B:260:0x0773, B:265:0x0788, B:266:0x0790, B:268:0x0796, B:270:0x079e, B:272:0x07a6, B:282:0x07d0, B:286:0x07e6, B:290:0x07f8, B:294:0x080a, B:299:0x081f, B:300:0x0827, B:302:0x082d, B:307:0x083b, B:311:0x084c, B:315:0x0858, B:316:0x085f, B:318:0x086e, B:320:0x087c, B:322:0x088a, B:324:0x0898, B:326:0x08b2, B:327:0x08e6, B:328:0x08ed, B:329:0x08ee, B:330:0x08f5, B:331:0x08f6, B:332:0x08fd, B:333:0x08fe, B:334:0x0905, B:335:0x0906, B:336:0x090d, B:314:0x0854, B:310:0x0843, B:298:0x0816, B:293:0x0802, B:289:0x07f0, B:285:0x07da, B:264:0x077f, B:259:0x076b, B:242:0x071c, B:237:0x06f1, B:232:0x06dd, B:227:0x06c9, B:222:0x06b3, B:217:0x06a2, B:213:0x0687), top: B:341:0x0528 }] */
    /* JADX WARN: Code duplicated, block: B:292:0x07fe  */
    /* JADX WARN: Code duplicated, block: B:293:0x0802 A[Catch: all -> 0x05f8, TryCatch #0 {all -> 0x05f8, blocks: (B:185:0x0528, B:186:0x05da, B:188:0x05e0, B:190:0x05ed, B:194:0x05fd, B:196:0x0607, B:197:0x060f, B:199:0x0619, B:200:0x0621, B:202:0x062b, B:203:0x0633, B:205:0x0645, B:207:0x0652, B:208:0x0674, B:210:0x067a, B:214:0x0691, B:218:0x06a8, B:223:0x06be, B:228:0x06d0, B:233:0x06e4, B:238:0x06f8, B:243:0x072c, B:248:0x073b, B:250:0x0747, B:256:0x0761, B:260:0x0773, B:265:0x0788, B:266:0x0790, B:268:0x0796, B:270:0x079e, B:272:0x07a6, B:282:0x07d0, B:286:0x07e6, B:290:0x07f8, B:294:0x080a, B:299:0x081f, B:300:0x0827, B:302:0x082d, B:307:0x083b, B:311:0x084c, B:315:0x0858, B:316:0x085f, B:318:0x086e, B:320:0x087c, B:322:0x088a, B:324:0x0898, B:326:0x08b2, B:327:0x08e6, B:328:0x08ed, B:329:0x08ee, B:330:0x08f5, B:331:0x08f6, B:332:0x08fd, B:333:0x08fe, B:334:0x0905, B:335:0x0906, B:336:0x090d, B:314:0x0854, B:310:0x0843, B:298:0x0816, B:293:0x0802, B:289:0x07f0, B:285:0x07da, B:264:0x077f, B:259:0x076b, B:242:0x071c, B:237:0x06f1, B:232:0x06dd, B:227:0x06c9, B:222:0x06b3, B:217:0x06a2, B:213:0x0687), top: B:341:0x0528 }] */
    /* JADX WARN: Code duplicated, block: B:296:0x0810  */
    /* JADX WARN: Code duplicated, block: B:298:0x0816 A[Catch: all -> 0x05f8, TryCatch #0 {all -> 0x05f8, blocks: (B:185:0x0528, B:186:0x05da, B:188:0x05e0, B:190:0x05ed, B:194:0x05fd, B:196:0x0607, B:197:0x060f, B:199:0x0619, B:200:0x0621, B:202:0x062b, B:203:0x0633, B:205:0x0645, B:207:0x0652, B:208:0x0674, B:210:0x067a, B:214:0x0691, B:218:0x06a8, B:223:0x06be, B:228:0x06d0, B:233:0x06e4, B:238:0x06f8, B:243:0x072c, B:248:0x073b, B:250:0x0747, B:256:0x0761, B:260:0x0773, B:265:0x0788, B:266:0x0790, B:268:0x0796, B:270:0x079e, B:272:0x07a6, B:282:0x07d0, B:286:0x07e6, B:290:0x07f8, B:294:0x080a, B:299:0x081f, B:300:0x0827, B:302:0x082d, B:307:0x083b, B:311:0x084c, B:315:0x0858, B:316:0x085f, B:318:0x086e, B:320:0x087c, B:322:0x088a, B:324:0x0898, B:326:0x08b2, B:327:0x08e6, B:328:0x08ed, B:329:0x08ee, B:330:0x08f5, B:331:0x08f6, B:332:0x08fd, B:333:0x08fe, B:334:0x0905, B:335:0x0906, B:336:0x090d, B:314:0x0854, B:310:0x0843, B:298:0x0816, B:293:0x0802, B:289:0x07f0, B:285:0x07da, B:264:0x077f, B:259:0x076b, B:242:0x071c, B:237:0x06f1, B:232:0x06dd, B:227:0x06c9, B:222:0x06b3, B:217:0x06a2, B:213:0x0687), top: B:341:0x0528 }] */
    /* JADX WARN: Code duplicated, block: B:302:0x082d A[Catch: all -> 0x05f8, TryCatch #0 {all -> 0x05f8, blocks: (B:185:0x0528, B:186:0x05da, B:188:0x05e0, B:190:0x05ed, B:194:0x05fd, B:196:0x0607, B:197:0x060f, B:199:0x0619, B:200:0x0621, B:202:0x062b, B:203:0x0633, B:205:0x0645, B:207:0x0652, B:208:0x0674, B:210:0x067a, B:214:0x0691, B:218:0x06a8, B:223:0x06be, B:228:0x06d0, B:233:0x06e4, B:238:0x06f8, B:243:0x072c, B:248:0x073b, B:250:0x0747, B:256:0x0761, B:260:0x0773, B:265:0x0788, B:266:0x0790, B:268:0x0796, B:270:0x079e, B:272:0x07a6, B:282:0x07d0, B:286:0x07e6, B:290:0x07f8, B:294:0x080a, B:299:0x081f, B:300:0x0827, B:302:0x082d, B:307:0x083b, B:311:0x084c, B:315:0x0858, B:316:0x085f, B:318:0x086e, B:320:0x087c, B:322:0x088a, B:324:0x0898, B:326:0x08b2, B:327:0x08e6, B:328:0x08ed, B:329:0x08ee, B:330:0x08f5, B:331:0x08f6, B:332:0x08fd, B:333:0x08fe, B:334:0x0905, B:335:0x0906, B:336:0x090d, B:314:0x0854, B:310:0x0843, B:298:0x0816, B:293:0x0802, B:289:0x07f0, B:285:0x07da, B:264:0x077f, B:259:0x076b, B:242:0x071c, B:237:0x06f1, B:232:0x06dd, B:227:0x06c9, B:222:0x06b3, B:217:0x06a2, B:213:0x0687), top: B:341:0x0528 }] */
    /* JADX WARN: Code duplicated, block: B:304:0x0835  */
    /* JADX WARN: Code duplicated, block: B:305:0x0836  */
    /* JADX WARN: Code duplicated, block: B:306:0x0839  */
    /* JADX WARN: Code duplicated, block: B:309:0x0841  */
    /* JADX WARN: Code duplicated, block: B:310:0x0843 A[Catch: all -> 0x05f8, TryCatch #0 {all -> 0x05f8, blocks: (B:185:0x0528, B:186:0x05da, B:188:0x05e0, B:190:0x05ed, B:194:0x05fd, B:196:0x0607, B:197:0x060f, B:199:0x0619, B:200:0x0621, B:202:0x062b, B:203:0x0633, B:205:0x0645, B:207:0x0652, B:208:0x0674, B:210:0x067a, B:214:0x0691, B:218:0x06a8, B:223:0x06be, B:228:0x06d0, B:233:0x06e4, B:238:0x06f8, B:243:0x072c, B:248:0x073b, B:250:0x0747, B:256:0x0761, B:260:0x0773, B:265:0x0788, B:266:0x0790, B:268:0x0796, B:270:0x079e, B:272:0x07a6, B:282:0x07d0, B:286:0x07e6, B:290:0x07f8, B:294:0x080a, B:299:0x081f, B:300:0x0827, B:302:0x082d, B:307:0x083b, B:311:0x084c, B:315:0x0858, B:316:0x085f, B:318:0x086e, B:320:0x087c, B:322:0x088a, B:324:0x0898, B:326:0x08b2, B:327:0x08e6, B:328:0x08ed, B:329:0x08ee, B:330:0x08f5, B:331:0x08f6, B:332:0x08fd, B:333:0x08fe, B:334:0x0905, B:335:0x0906, B:336:0x090d, B:314:0x0854, B:310:0x0843, B:298:0x0816, B:293:0x0802, B:289:0x07f0, B:285:0x07da, B:264:0x077f, B:259:0x076b, B:242:0x071c, B:237:0x06f1, B:232:0x06dd, B:227:0x06c9, B:222:0x06b3, B:217:0x06a2, B:213:0x0687), top: B:341:0x0528 }] */
    /* JADX WARN: Code duplicated, block: B:313:0x0852  */
    /* JADX WARN: Code duplicated, block: B:314:0x0854 A[Catch: all -> 0x05f8, TryCatch #0 {all -> 0x05f8, blocks: (B:185:0x0528, B:186:0x05da, B:188:0x05e0, B:190:0x05ed, B:194:0x05fd, B:196:0x0607, B:197:0x060f, B:199:0x0619, B:200:0x0621, B:202:0x062b, B:203:0x0633, B:205:0x0645, B:207:0x0652, B:208:0x0674, B:210:0x067a, B:214:0x0691, B:218:0x06a8, B:223:0x06be, B:228:0x06d0, B:233:0x06e4, B:238:0x06f8, B:243:0x072c, B:248:0x073b, B:250:0x0747, B:256:0x0761, B:260:0x0773, B:265:0x0788, B:266:0x0790, B:268:0x0796, B:270:0x079e, B:272:0x07a6, B:282:0x07d0, B:286:0x07e6, B:290:0x07f8, B:294:0x080a, B:299:0x081f, B:300:0x0827, B:302:0x082d, B:307:0x083b, B:311:0x084c, B:315:0x0858, B:316:0x085f, B:318:0x086e, B:320:0x087c, B:322:0x088a, B:324:0x0898, B:326:0x08b2, B:327:0x08e6, B:328:0x08ed, B:329:0x08ee, B:330:0x08f5, B:331:0x08f6, B:332:0x08fd, B:333:0x08fe, B:334:0x0905, B:335:0x0906, B:336:0x090d, B:314:0x0854, B:310:0x0843, B:298:0x0816, B:293:0x0802, B:289:0x07f0, B:285:0x07da, B:264:0x077f, B:259:0x076b, B:242:0x071c, B:237:0x06f1, B:232:0x06dd, B:227:0x06c9, B:222:0x06b3, B:217:0x06a2, B:213:0x0687), top: B:341:0x0528 }] */
    /* JADX WARN: Code duplicated, block: B:318:0x086e A[Catch: all -> 0x05f8, TryCatch #0 {all -> 0x05f8, blocks: (B:185:0x0528, B:186:0x05da, B:188:0x05e0, B:190:0x05ed, B:194:0x05fd, B:196:0x0607, B:197:0x060f, B:199:0x0619, B:200:0x0621, B:202:0x062b, B:203:0x0633, B:205:0x0645, B:207:0x0652, B:208:0x0674, B:210:0x067a, B:214:0x0691, B:218:0x06a8, B:223:0x06be, B:228:0x06d0, B:233:0x06e4, B:238:0x06f8, B:243:0x072c, B:248:0x073b, B:250:0x0747, B:256:0x0761, B:260:0x0773, B:265:0x0788, B:266:0x0790, B:268:0x0796, B:270:0x079e, B:272:0x07a6, B:282:0x07d0, B:286:0x07e6, B:290:0x07f8, B:294:0x080a, B:299:0x081f, B:300:0x0827, B:302:0x082d, B:307:0x083b, B:311:0x084c, B:315:0x0858, B:316:0x085f, B:318:0x086e, B:320:0x087c, B:322:0x088a, B:324:0x0898, B:326:0x08b2, B:327:0x08e6, B:328:0x08ed, B:329:0x08ee, B:330:0x08f5, B:331:0x08f6, B:332:0x08fd, B:333:0x08fe, B:334:0x0905, B:335:0x0906, B:336:0x090d, B:314:0x0854, B:310:0x0843, B:298:0x0816, B:293:0x0802, B:289:0x07f0, B:285:0x07da, B:264:0x077f, B:259:0x076b, B:242:0x071c, B:237:0x06f1, B:232:0x06dd, B:227:0x06c9, B:222:0x06b3, B:217:0x06a2, B:213:0x0687), top: B:341:0x0528 }] */
    /* JADX WARN: Code duplicated, block: B:320:0x087c A[Catch: all -> 0x05f8, TryCatch #0 {all -> 0x05f8, blocks: (B:185:0x0528, B:186:0x05da, B:188:0x05e0, B:190:0x05ed, B:194:0x05fd, B:196:0x0607, B:197:0x060f, B:199:0x0619, B:200:0x0621, B:202:0x062b, B:203:0x0633, B:205:0x0645, B:207:0x0652, B:208:0x0674, B:210:0x067a, B:214:0x0691, B:218:0x06a8, B:223:0x06be, B:228:0x06d0, B:233:0x06e4, B:238:0x06f8, B:243:0x072c, B:248:0x073b, B:250:0x0747, B:256:0x0761, B:260:0x0773, B:265:0x0788, B:266:0x0790, B:268:0x0796, B:270:0x079e, B:272:0x07a6, B:282:0x07d0, B:286:0x07e6, B:290:0x07f8, B:294:0x080a, B:299:0x081f, B:300:0x0827, B:302:0x082d, B:307:0x083b, B:311:0x084c, B:315:0x0858, B:316:0x085f, B:318:0x086e, B:320:0x087c, B:322:0x088a, B:324:0x0898, B:326:0x08b2, B:327:0x08e6, B:328:0x08ed, B:329:0x08ee, B:330:0x08f5, B:331:0x08f6, B:332:0x08fd, B:333:0x08fe, B:334:0x0905, B:335:0x0906, B:336:0x090d, B:314:0x0854, B:310:0x0843, B:298:0x0816, B:293:0x0802, B:289:0x07f0, B:285:0x07da, B:264:0x077f, B:259:0x076b, B:242:0x071c, B:237:0x06f1, B:232:0x06dd, B:227:0x06c9, B:222:0x06b3, B:217:0x06a2, B:213:0x0687), top: B:341:0x0528 }] */
    /* JADX WARN: Code duplicated, block: B:322:0x088a A[Catch: all -> 0x05f8, TryCatch #0 {all -> 0x05f8, blocks: (B:185:0x0528, B:186:0x05da, B:188:0x05e0, B:190:0x05ed, B:194:0x05fd, B:196:0x0607, B:197:0x060f, B:199:0x0619, B:200:0x0621, B:202:0x062b, B:203:0x0633, B:205:0x0645, B:207:0x0652, B:208:0x0674, B:210:0x067a, B:214:0x0691, B:218:0x06a8, B:223:0x06be, B:228:0x06d0, B:233:0x06e4, B:238:0x06f8, B:243:0x072c, B:248:0x073b, B:250:0x0747, B:256:0x0761, B:260:0x0773, B:265:0x0788, B:266:0x0790, B:268:0x0796, B:270:0x079e, B:272:0x07a6, B:282:0x07d0, B:286:0x07e6, B:290:0x07f8, B:294:0x080a, B:299:0x081f, B:300:0x0827, B:302:0x082d, B:307:0x083b, B:311:0x084c, B:315:0x0858, B:316:0x085f, B:318:0x086e, B:320:0x087c, B:322:0x088a, B:324:0x0898, B:326:0x08b2, B:327:0x08e6, B:328:0x08ed, B:329:0x08ee, B:330:0x08f5, B:331:0x08f6, B:332:0x08fd, B:333:0x08fe, B:334:0x0905, B:335:0x0906, B:336:0x090d, B:314:0x0854, B:310:0x0843, B:298:0x0816, B:293:0x0802, B:289:0x07f0, B:285:0x07da, B:264:0x077f, B:259:0x076b, B:242:0x071c, B:237:0x06f1, B:232:0x06dd, B:227:0x06c9, B:222:0x06b3, B:217:0x06a2, B:213:0x0687), top: B:341:0x0528 }] */
    /* JADX WARN: Code duplicated, block: B:324:0x0898 A[Catch: all -> 0x05f8, TryCatch #0 {all -> 0x05f8, blocks: (B:185:0x0528, B:186:0x05da, B:188:0x05e0, B:190:0x05ed, B:194:0x05fd, B:196:0x0607, B:197:0x060f, B:199:0x0619, B:200:0x0621, B:202:0x062b, B:203:0x0633, B:205:0x0645, B:207:0x0652, B:208:0x0674, B:210:0x067a, B:214:0x0691, B:218:0x06a8, B:223:0x06be, B:228:0x06d0, B:233:0x06e4, B:238:0x06f8, B:243:0x072c, B:248:0x073b, B:250:0x0747, B:256:0x0761, B:260:0x0773, B:265:0x0788, B:266:0x0790, B:268:0x0796, B:270:0x079e, B:272:0x07a6, B:282:0x07d0, B:286:0x07e6, B:290:0x07f8, B:294:0x080a, B:299:0x081f, B:300:0x0827, B:302:0x082d, B:307:0x083b, B:311:0x084c, B:315:0x0858, B:316:0x085f, B:318:0x086e, B:320:0x087c, B:322:0x088a, B:324:0x0898, B:326:0x08b2, B:327:0x08e6, B:328:0x08ed, B:329:0x08ee, B:330:0x08f5, B:331:0x08f6, B:332:0x08fd, B:333:0x08fe, B:334:0x0905, B:335:0x0906, B:336:0x090d, B:314:0x0854, B:310:0x0843, B:298:0x0816, B:293:0x0802, B:289:0x07f0, B:285:0x07da, B:264:0x077f, B:259:0x076b, B:242:0x071c, B:237:0x06f1, B:232:0x06dd, B:227:0x06c9, B:222:0x06b3, B:217:0x06a2, B:213:0x0687), top: B:341:0x0528 }] */
    /* JADX WARN: Code duplicated, block: B:326:0x08b2 A[Catch: all -> 0x05f8, LOOP:3: B:208:0x0674->B:326:0x08b2, LOOP_END, TryCatch #0 {all -> 0x05f8, blocks: (B:185:0x0528, B:186:0x05da, B:188:0x05e0, B:190:0x05ed, B:194:0x05fd, B:196:0x0607, B:197:0x060f, B:199:0x0619, B:200:0x0621, B:202:0x062b, B:203:0x0633, B:205:0x0645, B:207:0x0652, B:208:0x0674, B:210:0x067a, B:214:0x0691, B:218:0x06a8, B:223:0x06be, B:228:0x06d0, B:233:0x06e4, B:238:0x06f8, B:243:0x072c, B:248:0x073b, B:250:0x0747, B:256:0x0761, B:260:0x0773, B:265:0x0788, B:266:0x0790, B:268:0x0796, B:270:0x079e, B:272:0x07a6, B:282:0x07d0, B:286:0x07e6, B:290:0x07f8, B:294:0x080a, B:299:0x081f, B:300:0x0827, B:302:0x082d, B:307:0x083b, B:311:0x084c, B:315:0x0858, B:316:0x085f, B:318:0x086e, B:320:0x087c, B:322:0x088a, B:324:0x0898, B:326:0x08b2, B:327:0x08e6, B:328:0x08ed, B:329:0x08ee, B:330:0x08f5, B:331:0x08f6, B:332:0x08fd, B:333:0x08fe, B:334:0x0905, B:335:0x0906, B:336:0x090d, B:314:0x0854, B:310:0x0843, B:298:0x0816, B:293:0x0802, B:289:0x07f0, B:285:0x07da, B:264:0x077f, B:259:0x076b, B:242:0x071c, B:237:0x06f1, B:232:0x06dd, B:227:0x06c9, B:222:0x06b3, B:217:0x06a2, B:213:0x0687), top: B:341:0x0528 }] */
    /* JADX WARN: Code duplicated, block: B:349:0x049b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:350:0x0493 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:351:0x048b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:352:0x0483 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:353:0x047b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:357:0x0906 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:358:0x08fe A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:359:0x08f6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:360:0x08ee A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:361:0x08e6 A[SYNTHETIC] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i;
        int i2;
        fht fhtVar;
        int i3;
        int i4;
        int i5;
        int i6;
        eht ehtVar;
        int i7;
        int i8;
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
        int i9;
        int i10;
        fht fhtVar2;
        int i11;
        int i12;
        int i13;
        int i14;
        eht ehtVar2;
        int i15;
        int i16;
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
        long j = this.d;
        long j2 = this.c;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                ab5 ab5Var = (ab5) obj2;
                ofu ofuVar = (ofu) obj;
                ofuVar.getClass();
                ufu ufuVarI1 = ofuVar.i1("\n                SELECT * FROM table_reviews\n                WHERE user_remote_id = ? AND canonical_trail_id = ?\n                ORDER BY  created_at DESC\n            ");
                try {
                    ufuVarI1.p(1, j2);
                    ufuVarI1.p(2, j);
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
                    int i17 = iG14;
                    qjj qjjVar = new qjj((Object) null);
                    int i18 = iG13;
                    qjj qjjVar2 = new qjj((Object) null);
                    int i19 = iG12;
                    qjj qjjVar3 = new qjj((Object) null);
                    int i20 = iG11;
                    qjj qjjVar4 = new qjj((Object) null);
                    int i21 = iG10;
                    qjj qjjVar5 = new qjj((Object) null);
                    int i22 = iG9;
                    qjj qjjVar6 = new qjj((Object) null);
                    while (ufuVarI1.g1()) {
                        int i23 = iG8;
                        int i24 = iG7;
                        long j3 = ufuVarI1.getLong(iG);
                        if (!qjjVar.b(j3)) {
                            qjjVar.g(j3, new ArrayList());
                        }
                        long j4 = ufuVarI1.getLong(iG);
                        if (!qjjVar2.b(j4)) {
                            qjjVar2.g(j4, new ArrayList());
                        }
                        long j5 = ufuVarI1.getLong(iG);
                        if (!qjjVar3.b(j5)) {
                            qjjVar3.g(j5, new ArrayList());
                        }
                        long j6 = ufuVarI1.getLong(iG);
                        if (!qjjVar4.b(j6)) {
                            qjjVar4.g(j6, new ArrayList());
                        }
                        qjjVar5.g(ufuVarI1.getLong(iG), null);
                        long j7 = ufuVarI1.getLong(iG);
                        if (!qjjVar6.b(j7)) {
                            qjjVar6.g(j7, new ArrayList());
                        }
                        iG8 = i23;
                        iG7 = i24;
                    }
                    int i25 = iG8;
                    int i26 = iG7;
                    ufuVarI1.reset();
                    ab5Var.o(ofuVar, qjjVar);
                    ab5Var.n(ofuVar, qjjVar2);
                    ab5Var.p(ofuVar, qjjVar3);
                    ab5Var.q(ofuVar, qjjVar4);
                    ab5Var.r(ofuVar, qjjVar5);
                    ab5Var.m(ofuVar, qjjVar6);
                    ArrayList arrayList = new ArrayList();
                    while (ufuVarI1.g1()) {
                        long j8 = ufuVarI1.getLong(iG);
                        Long lValueOf3 = ufuVarI1.isNull(iG2) ? null : Long.valueOf(ufuVarI1.getLong(iG2));
                        long j9 = ufuVarI1.getLong(iG3);
                        String strQ8 = ufuVarI1.Q0(iG4);
                        String strQ9 = ufuVarI1.isNull(iG5) ? null : ufuVarI1.Q0(iG5);
                        Long lValueOf4 = ufuVarI1.isNull(iG6) ? null : Long.valueOf(ufuVarI1.getLong(iG6));
                        int i27 = i26;
                        String strQ10 = ufuVarI1.isNull(i27) ? null : ufuVarI1.Q0(i27);
                        int i28 = i25;
                        String strQ11 = ufuVarI1.isNull(i28) ? null : ufuVarI1.Q0(i28);
                        int i29 = iG2;
                        int i30 = i22;
                        String strQ12 = ufuVarI1.isNull(i30) ? null : ufuVarI1.Q0(i30);
                        i22 = i30;
                        int i31 = i21;
                        String strQ13 = ufuVarI1.Q0(i31);
                        i21 = i31;
                        int i32 = iG3;
                        int i33 = i20;
                        int i34 = iG4;
                        int i35 = (int) ufuVarI1.getLong(i33);
                        int i36 = i19;
                        Integer numValueOf3 = ufuVarI1.isNull(i36) ? null : Integer.valueOf((int) ufuVarI1.getLong(i36));
                        int i37 = i18;
                        boolean z = ((int) ufuVarI1.getLong(i37)) != 0;
                        i17 = i17;
                        String strQ14 = ufuVarI1.Q0(i17);
                        int i38 = iG15;
                        if (ufuVarI1.isNull(i38)) {
                            i = i37;
                            i2 = iG16;
                            if (ufuVarI1.isNull(i2)) {
                                i2 = i2;
                                i17 = i17;
                                fhtVar = null;
                            }
                            i3 = iG17;
                            if (ufuVarI1.isNull(i3)) {
                                i4 = iG18;
                                if (ufuVarI1.isNull(i4)) {
                                    i5 = iG19;
                                    if (ufuVarI1.isNull(i5)) {
                                        i28 = i28;
                                        i6 = iG20;
                                        if (ufuVarI1.isNull(i6)) {
                                            i3 = i3;
                                            i4 = i4;
                                            i5 = i5;
                                            i6 = i6;
                                            ehtVar = null;
                                        } else {
                                            if (ufuVarI1.isNull(i3)) {
                                                lValueOf = null;
                                            } else {
                                                lValueOf = Long.valueOf(ufuVarI1.getLong(i3));
                                            }
                                            if (ufuVarI1.isNull(i4)) {
                                                strQ1 = null;
                                            } else {
                                                strQ1 = ufuVarI1.Q0(i4);
                                            }
                                            if (ufuVarI1.isNull(i5)) {
                                                strQ2 = null;
                                            } else {
                                                strQ2 = ufuVarI1.Q0(i5);
                                            }
                                            if (ufuVarI1.isNull(i6)) {
                                                strQ3 = null;
                                            } else {
                                                strQ3 = ufuVarI1.Q0(i6);
                                            }
                                            ehtVar = new eht(lValueOf, strQ1, strQ2, strQ3);
                                        }
                                    } else {
                                        i28 = i28;
                                        i6 = iG20;
                                        if (ufuVarI1.isNull(i3)) {
                                            lValueOf = null;
                                        } else {
                                            lValueOf = Long.valueOf(ufuVarI1.getLong(i3));
                                        }
                                        if (ufuVarI1.isNull(i4)) {
                                            strQ1 = null;
                                        } else {
                                            strQ1 = ufuVarI1.Q0(i4);
                                        }
                                        if (ufuVarI1.isNull(i5)) {
                                            strQ2 = null;
                                        } else {
                                            strQ2 = ufuVarI1.Q0(i5);
                                        }
                                        if (ufuVarI1.isNull(i6)) {
                                            strQ3 = null;
                                        } else {
                                            strQ3 = ufuVarI1.Q0(i6);
                                        }
                                        ehtVar = new eht(lValueOf, strQ1, strQ2, strQ3);
                                    }
                                }
                                i7 = iG21;
                                if (ufuVarI1.isNull(i7)) {
                                    i8 = iG22;
                                    if (!ufuVarI1.isNull(i8)) {
                                        ghtVar = null;
                                    }
                                    hhtVar = new hht(j8, lValueOf3, j9, strQ8, strQ9, lValueOf4, strQ10, strQ11, strQ12, strQ13, i35, numValueOf3, z, strQ14, fhtVar, ehtVar, ghtVar);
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
                                    iG21 = i7;
                                    iG22 = i8;
                                    iG6 = iG6;
                                    iG18 = i4;
                                    iG4 = i34;
                                    iG20 = i6;
                                    iG2 = i29;
                                    iG3 = i32;
                                    i20 = i33;
                                    i19 = i36;
                                    i18 = i;
                                    iG15 = i38;
                                    iG16 = i2;
                                    i25 = i28;
                                    iG17 = i3;
                                    iG19 = i5;
                                    i26 = i27;
                                } else {
                                    i8 = iG22;
                                }
                                if (ufuVarI1.isNull(i7)) {
                                    numValueOf = null;
                                } else {
                                    numValueOf = Integer.valueOf((int) ufuVarI1.getLong(i7));
                                }
                                if (ufuVarI1.isNull(i8)) {
                                    strQ0 = null;
                                } else {
                                    strQ0 = ufuVarI1.Q0(i8);
                                }
                                ghtVar = new ght(numValueOf, strQ0);
                                hhtVar = new hht(j8, lValueOf3, j9, strQ8, strQ9, lValueOf4, strQ10, strQ11, strQ12, strQ13, i35, numValueOf3, z, strQ14, fhtVar, ehtVar, ghtVar);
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
                                iG21 = i7;
                                iG22 = i8;
                                iG6 = iG6;
                                iG18 = i4;
                                iG4 = i34;
                                iG20 = i6;
                                iG2 = i29;
                                iG3 = i32;
                                i20 = i33;
                                i19 = i36;
                                i18 = i;
                                iG15 = i38;
                                iG16 = i2;
                                i25 = i28;
                                iG17 = i3;
                                iG19 = i5;
                                i26 = i27;
                            } else {
                                i4 = iG18;
                            }
                            i5 = iG19;
                            i6 = iG20;
                            if (ufuVarI1.isNull(i3)) {
                                lValueOf = null;
                            } else {
                                lValueOf = Long.valueOf(ufuVarI1.getLong(i3));
                            }
                            if (ufuVarI1.isNull(i4)) {
                                strQ1 = null;
                            } else {
                                strQ1 = ufuVarI1.Q0(i4);
                            }
                            if (ufuVarI1.isNull(i5)) {
                                strQ2 = null;
                            } else {
                                strQ2 = ufuVarI1.Q0(i5);
                            }
                            if (ufuVarI1.isNull(i6)) {
                                strQ3 = null;
                            } else {
                                strQ3 = ufuVarI1.Q0(i6);
                            }
                            ehtVar = new eht(lValueOf, strQ1, strQ2, strQ3);
                            i7 = iG21;
                            if (ufuVarI1.isNull(i7)) {
                                i8 = iG22;
                                if (!ufuVarI1.isNull(i8)) {
                                    ghtVar = null;
                                }
                                hhtVar = new hht(j8, lValueOf3, j9, strQ8, strQ9, lValueOf4, strQ10, strQ11, strQ12, strQ13, i35, numValueOf3, z, strQ14, fhtVar, ehtVar, ghtVar);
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
                                iG21 = i7;
                                iG22 = i8;
                                iG6 = iG6;
                                iG18 = i4;
                                iG4 = i34;
                                iG20 = i6;
                                iG2 = i29;
                                iG3 = i32;
                                i20 = i33;
                                i19 = i36;
                                i18 = i;
                                iG15 = i38;
                                iG16 = i2;
                                i25 = i28;
                                iG17 = i3;
                                iG19 = i5;
                                i26 = i27;
                            } else {
                                i8 = iG22;
                            }
                            if (ufuVarI1.isNull(i7)) {
                                numValueOf = null;
                            } else {
                                numValueOf = Integer.valueOf((int) ufuVarI1.getLong(i7));
                            }
                            if (ufuVarI1.isNull(i8)) {
                                strQ0 = null;
                            } else {
                                strQ0 = ufuVarI1.Q0(i8);
                            }
                            ghtVar = new ght(numValueOf, strQ0);
                            hhtVar = new hht(j8, lValueOf3, j9, strQ8, strQ9, lValueOf4, strQ10, strQ11, strQ12, strQ13, i35, numValueOf3, z, strQ14, fhtVar, ehtVar, ghtVar);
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
                            iG21 = i7;
                            iG22 = i8;
                            iG6 = iG6;
                            iG18 = i4;
                            iG4 = i34;
                            iG20 = i6;
                            iG2 = i29;
                            iG3 = i32;
                            i20 = i33;
                            i19 = i36;
                            i18 = i;
                            iG15 = i38;
                            iG16 = i2;
                            i25 = i28;
                            iG17 = i3;
                            iG19 = i5;
                            i26 = i27;
                        } else {
                            i = i37;
                            i2 = iG16;
                        }
                        fhtVar = new fht(ufuVarI1.isNull(i38) ? null : ufuVarI1.Q0(i38), ufuVarI1.isNull(i2) ? null : ufuVarI1.Q0(i2));
                        i3 = iG17;
                        if (ufuVarI1.isNull(i3)) {
                            i4 = iG18;
                            if (ufuVarI1.isNull(i4)) {
                                i5 = iG19;
                                if (ufuVarI1.isNull(i5)) {
                                    i28 = i28;
                                    i6 = iG20;
                                    if (ufuVarI1.isNull(i6)) {
                                        if (ufuVarI1.isNull(i3)) {
                                            lValueOf = null;
                                        } else {
                                            lValueOf = Long.valueOf(ufuVarI1.getLong(i3));
                                        }
                                        if (ufuVarI1.isNull(i4)) {
                                            strQ1 = null;
                                        } else {
                                            strQ1 = ufuVarI1.Q0(i4);
                                        }
                                        if (ufuVarI1.isNull(i5)) {
                                            strQ2 = null;
                                        } else {
                                            strQ2 = ufuVarI1.Q0(i5);
                                        }
                                        if (ufuVarI1.isNull(i6)) {
                                            strQ3 = null;
                                        } else {
                                            strQ3 = ufuVarI1.Q0(i6);
                                        }
                                        ehtVar = new eht(lValueOf, strQ1, strQ2, strQ3);
                                    } else {
                                        i3 = i3;
                                        i4 = i4;
                                        i5 = i5;
                                        i6 = i6;
                                        ehtVar = null;
                                    }
                                } else {
                                    i28 = i28;
                                    i6 = iG20;
                                    if (ufuVarI1.isNull(i3)) {
                                        lValueOf = null;
                                    } else {
                                        lValueOf = Long.valueOf(ufuVarI1.getLong(i3));
                                    }
                                    if (ufuVarI1.isNull(i4)) {
                                        strQ1 = null;
                                    } else {
                                        strQ1 = ufuVarI1.Q0(i4);
                                    }
                                    if (ufuVarI1.isNull(i5)) {
                                        strQ2 = null;
                                    } else {
                                        strQ2 = ufuVarI1.Q0(i5);
                                    }
                                    if (ufuVarI1.isNull(i6)) {
                                        strQ3 = null;
                                    } else {
                                        strQ3 = ufuVarI1.Q0(i6);
                                    }
                                    ehtVar = new eht(lValueOf, strQ1, strQ2, strQ3);
                                }
                            }
                            i7 = iG21;
                            if (ufuVarI1.isNull(i7)) {
                                i8 = iG22;
                                if (!ufuVarI1.isNull(i8)) {
                                    ghtVar = null;
                                }
                                hhtVar = new hht(j8, lValueOf3, j9, strQ8, strQ9, lValueOf4, strQ10, strQ11, strQ12, strQ13, i35, numValueOf3, z, strQ14, fhtVar, ehtVar, ghtVar);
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
                                iG21 = i7;
                                iG22 = i8;
                                iG6 = iG6;
                                iG18 = i4;
                                iG4 = i34;
                                iG20 = i6;
                                iG2 = i29;
                                iG3 = i32;
                                i20 = i33;
                                i19 = i36;
                                i18 = i;
                                iG15 = i38;
                                iG16 = i2;
                                i25 = i28;
                                iG17 = i3;
                                iG19 = i5;
                                i26 = i27;
                            } else {
                                i8 = iG22;
                            }
                            if (ufuVarI1.isNull(i7)) {
                                numValueOf = null;
                            } else {
                                numValueOf = Integer.valueOf((int) ufuVarI1.getLong(i7));
                            }
                            if (ufuVarI1.isNull(i8)) {
                                strQ0 = null;
                            } else {
                                strQ0 = ufuVarI1.Q0(i8);
                            }
                            ghtVar = new ght(numValueOf, strQ0);
                            hhtVar = new hht(j8, lValueOf3, j9, strQ8, strQ9, lValueOf4, strQ10, strQ11, strQ12, strQ13, i35, numValueOf3, z, strQ14, fhtVar, ehtVar, ghtVar);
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
                            iG21 = i7;
                            iG22 = i8;
                            iG6 = iG6;
                            iG18 = i4;
                            iG4 = i34;
                            iG20 = i6;
                            iG2 = i29;
                            iG3 = i32;
                            i20 = i33;
                            i19 = i36;
                            i18 = i;
                            iG15 = i38;
                            iG16 = i2;
                            i25 = i28;
                            iG17 = i3;
                            iG19 = i5;
                            i26 = i27;
                        } else {
                            i4 = iG18;
                        }
                        i5 = iG19;
                        i6 = iG20;
                        if (ufuVarI1.isNull(i3)) {
                            lValueOf = null;
                        } else {
                            lValueOf = Long.valueOf(ufuVarI1.getLong(i3));
                        }
                        if (ufuVarI1.isNull(i4)) {
                            strQ1 = null;
                        } else {
                            strQ1 = ufuVarI1.Q0(i4);
                        }
                        if (ufuVarI1.isNull(i5)) {
                            strQ2 = null;
                        } else {
                            strQ2 = ufuVarI1.Q0(i5);
                        }
                        if (ufuVarI1.isNull(i6)) {
                            strQ3 = null;
                        } else {
                            strQ3 = ufuVarI1.Q0(i6);
                        }
                        ehtVar = new eht(lValueOf, strQ1, strQ2, strQ3);
                        i7 = iG21;
                        if (ufuVarI1.isNull(i7)) {
                            i8 = iG22;
                            if (!ufuVarI1.isNull(i8)) {
                                ghtVar = null;
                            }
                            hhtVar = new hht(j8, lValueOf3, j9, strQ8, strQ9, lValueOf4, strQ10, strQ11, strQ12, strQ13, i35, numValueOf3, z, strQ14, fhtVar, ehtVar, ghtVar);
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
                            iG21 = i7;
                            iG22 = i8;
                            iG6 = iG6;
                            iG18 = i4;
                            iG4 = i34;
                            iG20 = i6;
                            iG2 = i29;
                            iG3 = i32;
                            i20 = i33;
                            i19 = i36;
                            i18 = i;
                            iG15 = i38;
                            iG16 = i2;
                            i25 = i28;
                            iG17 = i3;
                            iG19 = i5;
                            i26 = i27;
                        } else {
                            i8 = iG22;
                        }
                        if (ufuVarI1.isNull(i7)) {
                            numValueOf = null;
                        } else {
                            numValueOf = Integer.valueOf((int) ufuVarI1.getLong(i7));
                        }
                        if (ufuVarI1.isNull(i8)) {
                            strQ0 = null;
                        } else {
                            strQ0 = ufuVarI1.Q0(i8);
                        }
                        ghtVar = new ght(numValueOf, strQ0);
                        hhtVar = new hht(j8, lValueOf3, j9, strQ8, strQ9, lValueOf4, strQ10, strQ11, strQ12, strQ13, i35, numValueOf3, z, strQ14, fhtVar, ehtVar, ghtVar);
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
                        iG21 = i7;
                        iG22 = i8;
                        iG6 = iG6;
                        iG18 = i4;
                        iG4 = i34;
                        iG20 = i6;
                        iG2 = i29;
                        iG3 = i32;
                        i20 = i33;
                        i19 = i36;
                        i18 = i;
                        iG15 = i38;
                        iG16 = i2;
                        i25 = i28;
                        iG17 = i3;
                        iG19 = i5;
                        i26 = i27;
                    }
                    ufuVarI1.close();
                    return arrayList;
                } catch (Throwable th) {
                    ufuVarI1.close();
                    throw th;
                }
            case 1:
                RecordingShareFragment recordingShareFragment = (RecordingShareFragment) obj2;
                ((Boolean) obj).getClass();
                return !hzg.J(Long.valueOf(j2)) ? new bfw(new bfw(new bfw(((qgn) recordingShareFragment.v.getValue()).A(), new g9s(new f9s(j, (byte) 4), (byte) 27), (byte) 1), new g9s(new xhs(recordingShareFragment, (byte) 16), (byte) 28), (byte) 0), new g9s(new ais((byte) 5), (byte) 29), (byte) 1) : ddw.f(Long.valueOf(j2));
            case 2:
                dht dhtVar = (dht) obj2;
                ofu ofuVar2 = (ofu) obj;
                ofuVar2.getClass();
                ufu ufuVarI2 = ofuVar2.i1("\n                SELECT * FROM table_reviews\n                WHERE user_remote_id = ? AND canonical_trail_id = ?\n                ORDER BY  created_at DESC\n            ");
                try {
                    ufuVarI2.p(1, j2);
                    ufuVarI2.p(2, j);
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
                    int i39 = iG35;
                    qjj qjjVar7 = new qjj((Object) null);
                    int i40 = iG34;
                    qjj qjjVar8 = new qjj((Object) null);
                    int i41 = iG33;
                    qjj qjjVar9 = new qjj((Object) null);
                    int i42 = iG32;
                    qjj qjjVar10 = new qjj((Object) null);
                    int i43 = iG31;
                    qjj qjjVar11 = new qjj((Object) null);
                    int i44 = iG30;
                    qjj qjjVar12 = new qjj((Object) null);
                    while (ufuVarI2.g1()) {
                        int i45 = iG29;
                        int i46 = iG28;
                        long j10 = ufuVarI2.getLong(iG23);
                        if (!qjjVar7.b(j10)) {
                            qjjVar7.g(j10, new ArrayList());
                        }
                        long j11 = ufuVarI2.getLong(iG23);
                        if (!qjjVar8.b(j11)) {
                            qjjVar8.g(j11, new ArrayList());
                        }
                        long j12 = ufuVarI2.getLong(iG23);
                        if (!qjjVar9.b(j12)) {
                            qjjVar9.g(j12, new ArrayList());
                        }
                        long j13 = ufuVarI2.getLong(iG23);
                        if (!qjjVar10.b(j13)) {
                            qjjVar10.g(j13, new ArrayList());
                        }
                        qjjVar11.g(ufuVarI2.getLong(iG23), null);
                        long j14 = ufuVarI2.getLong(iG23);
                        if (!qjjVar12.b(j14)) {
                            qjjVar12.g(j14, new ArrayList());
                        }
                        iG29 = i45;
                        iG28 = i46;
                    }
                    int i47 = iG29;
                    int i48 = iG28;
                    ufuVarI2.reset();
                    dhtVar.o(ofuVar2, qjjVar7);
                    dhtVar.n(ofuVar2, qjjVar8);
                    dhtVar.p(ofuVar2, qjjVar9);
                    dhtVar.q(ofuVar2, qjjVar10);
                    dhtVar.r(ofuVar2, qjjVar11);
                    dhtVar.m(ofuVar2, qjjVar12);
                    ArrayList arrayList2 = new ArrayList();
                    while (ufuVarI2.g1()) {
                        long j15 = ufuVarI2.getLong(iG23);
                        Long lValueOf5 = ufuVarI2.isNull(iG24) ? null : Long.valueOf(ufuVarI2.getLong(iG24));
                        long j16 = ufuVarI2.getLong(iG25);
                        String strQ15 = ufuVarI2.Q0(iG26);
                        String strQ16 = ufuVarI2.isNull(iG27) ? null : ufuVarI2.Q0(iG27);
                        int i49 = i48;
                        Long lValueOf6 = ufuVarI2.isNull(i49) ? null : Long.valueOf(ufuVarI2.getLong(i49));
                        int i50 = i47;
                        String strQ17 = ufuVarI2.isNull(i50) ? null : ufuVarI2.Q0(i50);
                        int i51 = i44;
                        String strQ18 = ufuVarI2.isNull(i51) ? null : ufuVarI2.Q0(i51);
                        int i52 = iG24;
                        int i53 = i43;
                        String strQ19 = ufuVarI2.isNull(i53) ? null : ufuVarI2.Q0(i53);
                        i43 = i53;
                        int i54 = i42;
                        String strQ20 = ufuVarI2.Q0(i54);
                        i42 = i54;
                        int i55 = iG26;
                        int i56 = i41;
                        int i57 = iG25;
                        int i58 = (int) ufuVarI2.getLong(i56);
                        int i59 = i40;
                        Integer numValueOf4 = ufuVarI2.isNull(i59) ? null : Integer.valueOf((int) ufuVarI2.getLong(i59));
                        int i60 = i39;
                        boolean z2 = ((int) ufuVarI2.getLong(i60)) != 0;
                        iG36 = iG36;
                        String strQ21 = ufuVarI2.Q0(iG36);
                        int i61 = iG37;
                        if (ufuVarI2.isNull(i61)) {
                            i9 = i60;
                            i10 = iG38;
                            if (ufuVarI2.isNull(i10)) {
                                i10 = i10;
                                iG36 = iG36;
                                fhtVar2 = null;
                            }
                            i11 = iG39;
                            if (ufuVarI2.isNull(i11)) {
                                i12 = iG40;
                                if (ufuVarI2.isNull(i12)) {
                                    i13 = iG41;
                                    if (ufuVarI2.isNull(i13)) {
                                        iG27 = iG27;
                                        i14 = iG42;
                                        if (ufuVarI2.isNull(i14)) {
                                            i11 = i11;
                                            i12 = i12;
                                            i13 = i13;
                                            i14 = i14;
                                            ehtVar2 = null;
                                        } else {
                                            if (ufuVarI2.isNull(i11)) {
                                                lValueOf2 = null;
                                            } else {
                                                lValueOf2 = Long.valueOf(ufuVarI2.getLong(i11));
                                            }
                                            if (ufuVarI2.isNull(i12)) {
                                                strQ5 = null;
                                            } else {
                                                strQ5 = ufuVarI2.Q0(i12);
                                            }
                                            if (ufuVarI2.isNull(i13)) {
                                                strQ6 = null;
                                            } else {
                                                strQ6 = ufuVarI2.Q0(i13);
                                            }
                                            if (ufuVarI2.isNull(i14)) {
                                                strQ7 = null;
                                            } else {
                                                strQ7 = ufuVarI2.Q0(i14);
                                            }
                                            ehtVar2 = new eht(lValueOf2, strQ5, strQ6, strQ7);
                                        }
                                    } else {
                                        iG27 = iG27;
                                        i14 = iG42;
                                        if (ufuVarI2.isNull(i11)) {
                                            lValueOf2 = null;
                                        } else {
                                            lValueOf2 = Long.valueOf(ufuVarI2.getLong(i11));
                                        }
                                        if (ufuVarI2.isNull(i12)) {
                                            strQ5 = null;
                                        } else {
                                            strQ5 = ufuVarI2.Q0(i12);
                                        }
                                        if (ufuVarI2.isNull(i13)) {
                                            strQ6 = null;
                                        } else {
                                            strQ6 = ufuVarI2.Q0(i13);
                                        }
                                        if (ufuVarI2.isNull(i14)) {
                                            strQ7 = null;
                                        } else {
                                            strQ7 = ufuVarI2.Q0(i14);
                                        }
                                        ehtVar2 = new eht(lValueOf2, strQ5, strQ6, strQ7);
                                    }
                                }
                                i15 = iG43;
                                if (ufuVarI2.isNull(i15)) {
                                    i16 = iG44;
                                    if (!ufuVarI2.isNull(i16)) {
                                        ghtVar2 = null;
                                    }
                                    hhtVar2 = new hht(j15, lValueOf5, j16, strQ15, strQ16, lValueOf6, strQ17, strQ18, strQ19, strQ20, i58, numValueOf4, z2, strQ21, fhtVar2, ehtVar2, ghtVar2);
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
                                    iG43 = i15;
                                    iG44 = i16;
                                    iG27 = iG27;
                                    iG39 = i11;
                                    iG25 = i57;
                                    iG26 = i55;
                                    iG41 = i13;
                                    iG24 = i52;
                                    i48 = i49;
                                    i44 = i51;
                                    i41 = i56;
                                    i40 = i59;
                                    i39 = i9;
                                    iG37 = i61;
                                    iG38 = i10;
                                    i47 = i50;
                                    iG40 = i12;
                                    iG42 = i14;
                                } else {
                                    i16 = iG44;
                                }
                                if (ufuVarI2.isNull(i15)) {
                                    numValueOf2 = null;
                                } else {
                                    numValueOf2 = Integer.valueOf((int) ufuVarI2.getLong(i15));
                                }
                                if (ufuVarI2.isNull(i16)) {
                                    strQ4 = null;
                                } else {
                                    strQ4 = ufuVarI2.Q0(i16);
                                }
                                ghtVar2 = new ght(numValueOf2, strQ4);
                                hhtVar2 = new hht(j15, lValueOf5, j16, strQ15, strQ16, lValueOf6, strQ17, strQ18, strQ19, strQ20, i58, numValueOf4, z2, strQ21, fhtVar2, ehtVar2, ghtVar2);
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
                                iG43 = i15;
                                iG44 = i16;
                                iG27 = iG27;
                                iG39 = i11;
                                iG25 = i57;
                                iG26 = i55;
                                iG41 = i13;
                                iG24 = i52;
                                i48 = i49;
                                i44 = i51;
                                i41 = i56;
                                i40 = i59;
                                i39 = i9;
                                iG37 = i61;
                                iG38 = i10;
                                i47 = i50;
                                iG40 = i12;
                                iG42 = i14;
                            } else {
                                i12 = iG40;
                            }
                            i13 = iG41;
                            i14 = iG42;
                            if (ufuVarI2.isNull(i11)) {
                                lValueOf2 = null;
                            } else {
                                lValueOf2 = Long.valueOf(ufuVarI2.getLong(i11));
                            }
                            if (ufuVarI2.isNull(i12)) {
                                strQ5 = null;
                            } else {
                                strQ5 = ufuVarI2.Q0(i12);
                            }
                            if (ufuVarI2.isNull(i13)) {
                                strQ6 = null;
                            } else {
                                strQ6 = ufuVarI2.Q0(i13);
                            }
                            if (ufuVarI2.isNull(i14)) {
                                strQ7 = null;
                            } else {
                                strQ7 = ufuVarI2.Q0(i14);
                            }
                            ehtVar2 = new eht(lValueOf2, strQ5, strQ6, strQ7);
                            i15 = iG43;
                            if (ufuVarI2.isNull(i15)) {
                                i16 = iG44;
                                if (!ufuVarI2.isNull(i16)) {
                                    ghtVar2 = null;
                                }
                                hhtVar2 = new hht(j15, lValueOf5, j16, strQ15, strQ16, lValueOf6, strQ17, strQ18, strQ19, strQ20, i58, numValueOf4, z2, strQ21, fhtVar2, ehtVar2, ghtVar2);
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
                                iG43 = i15;
                                iG44 = i16;
                                iG27 = iG27;
                                iG39 = i11;
                                iG25 = i57;
                                iG26 = i55;
                                iG41 = i13;
                                iG24 = i52;
                                i48 = i49;
                                i44 = i51;
                                i41 = i56;
                                i40 = i59;
                                i39 = i9;
                                iG37 = i61;
                                iG38 = i10;
                                i47 = i50;
                                iG40 = i12;
                                iG42 = i14;
                            } else {
                                i16 = iG44;
                            }
                            if (ufuVarI2.isNull(i15)) {
                                numValueOf2 = null;
                            } else {
                                numValueOf2 = Integer.valueOf((int) ufuVarI2.getLong(i15));
                            }
                            if (ufuVarI2.isNull(i16)) {
                                strQ4 = null;
                            } else {
                                strQ4 = ufuVarI2.Q0(i16);
                            }
                            ghtVar2 = new ght(numValueOf2, strQ4);
                            hhtVar2 = new hht(j15, lValueOf5, j16, strQ15, strQ16, lValueOf6, strQ17, strQ18, strQ19, strQ20, i58, numValueOf4, z2, strQ21, fhtVar2, ehtVar2, ghtVar2);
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
                            iG43 = i15;
                            iG44 = i16;
                            iG27 = iG27;
                            iG39 = i11;
                            iG25 = i57;
                            iG26 = i55;
                            iG41 = i13;
                            iG24 = i52;
                            i48 = i49;
                            i44 = i51;
                            i41 = i56;
                            i40 = i59;
                            i39 = i9;
                            iG37 = i61;
                            iG38 = i10;
                            i47 = i50;
                            iG40 = i12;
                            iG42 = i14;
                        } else {
                            i9 = i60;
                            i10 = iG38;
                        }
                        fhtVar2 = new fht(ufuVarI2.isNull(i61) ? null : ufuVarI2.Q0(i61), ufuVarI2.isNull(i10) ? null : ufuVarI2.Q0(i10));
                        i11 = iG39;
                        if (ufuVarI2.isNull(i11)) {
                            i12 = iG40;
                            if (ufuVarI2.isNull(i12)) {
                                i13 = iG41;
                                if (ufuVarI2.isNull(i13)) {
                                    iG27 = iG27;
                                    i14 = iG42;
                                    if (ufuVarI2.isNull(i14)) {
                                        if (ufuVarI2.isNull(i11)) {
                                            lValueOf2 = null;
                                        } else {
                                            lValueOf2 = Long.valueOf(ufuVarI2.getLong(i11));
                                        }
                                        if (ufuVarI2.isNull(i12)) {
                                            strQ5 = null;
                                        } else {
                                            strQ5 = ufuVarI2.Q0(i12);
                                        }
                                        if (ufuVarI2.isNull(i13)) {
                                            strQ6 = null;
                                        } else {
                                            strQ6 = ufuVarI2.Q0(i13);
                                        }
                                        if (ufuVarI2.isNull(i14)) {
                                            strQ7 = null;
                                        } else {
                                            strQ7 = ufuVarI2.Q0(i14);
                                        }
                                        ehtVar2 = new eht(lValueOf2, strQ5, strQ6, strQ7);
                                    } else {
                                        i11 = i11;
                                        i12 = i12;
                                        i13 = i13;
                                        i14 = i14;
                                        ehtVar2 = null;
                                    }
                                } else {
                                    iG27 = iG27;
                                    i14 = iG42;
                                    if (ufuVarI2.isNull(i11)) {
                                        lValueOf2 = null;
                                    } else {
                                        lValueOf2 = Long.valueOf(ufuVarI2.getLong(i11));
                                    }
                                    if (ufuVarI2.isNull(i12)) {
                                        strQ5 = null;
                                    } else {
                                        strQ5 = ufuVarI2.Q0(i12);
                                    }
                                    if (ufuVarI2.isNull(i13)) {
                                        strQ6 = null;
                                    } else {
                                        strQ6 = ufuVarI2.Q0(i13);
                                    }
                                    if (ufuVarI2.isNull(i14)) {
                                        strQ7 = null;
                                    } else {
                                        strQ7 = ufuVarI2.Q0(i14);
                                    }
                                    ehtVar2 = new eht(lValueOf2, strQ5, strQ6, strQ7);
                                }
                            }
                            i15 = iG43;
                            if (ufuVarI2.isNull(i15)) {
                                i16 = iG44;
                                if (!ufuVarI2.isNull(i16)) {
                                    ghtVar2 = null;
                                }
                                hhtVar2 = new hht(j15, lValueOf5, j16, strQ15, strQ16, lValueOf6, strQ17, strQ18, strQ19, strQ20, i58, numValueOf4, z2, strQ21, fhtVar2, ehtVar2, ghtVar2);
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
                                iG43 = i15;
                                iG44 = i16;
                                iG27 = iG27;
                                iG39 = i11;
                                iG25 = i57;
                                iG26 = i55;
                                iG41 = i13;
                                iG24 = i52;
                                i48 = i49;
                                i44 = i51;
                                i41 = i56;
                                i40 = i59;
                                i39 = i9;
                                iG37 = i61;
                                iG38 = i10;
                                i47 = i50;
                                iG40 = i12;
                                iG42 = i14;
                            } else {
                                i16 = iG44;
                            }
                            if (ufuVarI2.isNull(i15)) {
                                numValueOf2 = null;
                            } else {
                                numValueOf2 = Integer.valueOf((int) ufuVarI2.getLong(i15));
                            }
                            if (ufuVarI2.isNull(i16)) {
                                strQ4 = null;
                            } else {
                                strQ4 = ufuVarI2.Q0(i16);
                            }
                            ghtVar2 = new ght(numValueOf2, strQ4);
                            hhtVar2 = new hht(j15, lValueOf5, j16, strQ15, strQ16, lValueOf6, strQ17, strQ18, strQ19, strQ20, i58, numValueOf4, z2, strQ21, fhtVar2, ehtVar2, ghtVar2);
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
                            iG43 = i15;
                            iG44 = i16;
                            iG27 = iG27;
                            iG39 = i11;
                            iG25 = i57;
                            iG26 = i55;
                            iG41 = i13;
                            iG24 = i52;
                            i48 = i49;
                            i44 = i51;
                            i41 = i56;
                            i40 = i59;
                            i39 = i9;
                            iG37 = i61;
                            iG38 = i10;
                            i47 = i50;
                            iG40 = i12;
                            iG42 = i14;
                        } else {
                            i12 = iG40;
                        }
                        i13 = iG41;
                        i14 = iG42;
                        if (ufuVarI2.isNull(i11)) {
                            lValueOf2 = null;
                        } else {
                            lValueOf2 = Long.valueOf(ufuVarI2.getLong(i11));
                        }
                        if (ufuVarI2.isNull(i12)) {
                            strQ5 = null;
                        } else {
                            strQ5 = ufuVarI2.Q0(i12);
                        }
                        if (ufuVarI2.isNull(i13)) {
                            strQ6 = null;
                        } else {
                            strQ6 = ufuVarI2.Q0(i13);
                        }
                        if (ufuVarI2.isNull(i14)) {
                            strQ7 = null;
                        } else {
                            strQ7 = ufuVarI2.Q0(i14);
                        }
                        ehtVar2 = new eht(lValueOf2, strQ5, strQ6, strQ7);
                        i15 = iG43;
                        if (ufuVarI2.isNull(i15)) {
                            i16 = iG44;
                            if (!ufuVarI2.isNull(i16)) {
                                ghtVar2 = null;
                            }
                            hhtVar2 = new hht(j15, lValueOf5, j16, strQ15, strQ16, lValueOf6, strQ17, strQ18, strQ19, strQ20, i58, numValueOf4, z2, strQ21, fhtVar2, ehtVar2, ghtVar2);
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
                            iG43 = i15;
                            iG44 = i16;
                            iG27 = iG27;
                            iG39 = i11;
                            iG25 = i57;
                            iG26 = i55;
                            iG41 = i13;
                            iG24 = i52;
                            i48 = i49;
                            i44 = i51;
                            i41 = i56;
                            i40 = i59;
                            i39 = i9;
                            iG37 = i61;
                            iG38 = i10;
                            i47 = i50;
                            iG40 = i12;
                            iG42 = i14;
                        } else {
                            i16 = iG44;
                        }
                        if (ufuVarI2.isNull(i15)) {
                            numValueOf2 = null;
                        } else {
                            numValueOf2 = Integer.valueOf((int) ufuVarI2.getLong(i15));
                        }
                        if (ufuVarI2.isNull(i16)) {
                            strQ4 = null;
                        } else {
                            strQ4 = ufuVarI2.Q0(i16);
                        }
                        ghtVar2 = new ght(numValueOf2, strQ4);
                        hhtVar2 = new hht(j15, lValueOf5, j16, strQ15, strQ16, lValueOf6, strQ17, strQ18, strQ19, strQ20, i58, numValueOf4, z2, strQ21, fhtVar2, ehtVar2, ghtVar2);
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
                        iG43 = i15;
                        iG44 = i16;
                        iG27 = iG27;
                        iG39 = i11;
                        iG25 = i57;
                        iG26 = i55;
                        iG41 = i13;
                        iG24 = i52;
                        i48 = i49;
                        i44 = i51;
                        i41 = i56;
                        i40 = i59;
                        i39 = i9;
                        iG37 = i61;
                        iG38 = i10;
                        i47 = i50;
                        iG40 = i12;
                        iG42 = i14;
                    }
                    ufuVarI2.close();
                    return arrayList2;
                } catch (Throwable th2) {
                    ufuVarI2.close();
                    throw th2;
                }
            case 3:
                Throwable th3 = (Throwable) obj;
                th3.getClass();
                ((kqt) obj2).p.getClass();
                mqt.g.getClass();
                String str = lqt.b;
                StringBuilder sbP = fbu.p(j2, "Error syncing reviews user ", " timestamp ");
                sbP.append(j);
                String string = sbP.toString();
                str.getClass();
                if (cn3.r0(th3)) {
                    y.b(str, string, th3);
                }
                return whn.b;
            default:
                Integer num = (Integer) obj2;
                ofu ofuVar3 = (ofu) obj;
                ofuVar3.getClass();
                ufu ufuVarI3 = ofuVar3.i1("UPDATE userlists SET sort_order = ?, isMarkedForSync = 1 WHERE _id = ? AND user_id = ?");
                try {
                    if (num == null) {
                        ufuVarI3.t(1);
                    } else {
                        ufuVarI3.p(1, num.intValue());
                    }
                    ufuVarI3.p(2, j2);
                    ufuVarI3.p(3, j);
                    ufuVarI3.g1();
                    int iZ = swi.z(ofuVar3);
                    ufuVarI3.close();
                    return Integer.valueOf(iZ);
                } catch (Throwable th4) {
                    ufuVarI3.close();
                    throw th4;
                }
        }
    }

    public /* synthetic */ ua5(long j, long j2, Object obj, byte b) {
        this.b = b;
        this.c = j;
        this.d = j2;
        this.e = obj;
    }

    public /* synthetic */ ua5(Object obj, long j, long j2, byte b) {
        this.b = b;
        this.e = obj;
        this.c = j;
        this.d = j2;
    }
}
