package defpackage;

import com.mapbox.common.HttpHeaders;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class sa5 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ long c;
    public final /* synthetic */ ab5 d;

    public /* synthetic */ sa5(long j, ab5 ab5Var, byte b) {
        this.b = b;
        this.c = j;
        this.d = ab5Var;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:101:0x02ee A[Catch: all -> 0x00f7, TryCatch #0 {all -> 0x00f7, blocks: (B:3:0x0014, B:4:0x00da, B:6:0x00e0, B:8:0x00ee, B:11:0x00fa, B:13:0x0104, B:14:0x010c, B:16:0x0116, B:17:0x011e, B:19:0x0128, B:20:0x0130, B:22:0x0142, B:24:0x0155, B:25:0x0173, B:27:0x0179, B:31:0x0190, B:36:0x01ac, B:41:0x01c2, B:46:0x01d4, B:50:0x01ef, B:54:0x020a, B:59:0x023f, B:64:0x024f, B:66:0x025b, B:72:0x0275, B:76:0x0287, B:81:0x029c, B:82:0x02a4, B:84:0x02aa, B:86:0x02b2, B:88:0x02ba, B:98:0x02e4, B:102:0x02fa, B:106:0x030c, B:110:0x031e, B:115:0x0333, B:116:0x033b, B:118:0x0341, B:123:0x034f, B:127:0x0360, B:131:0x036c, B:132:0x0373, B:135:0x0384, B:137:0x0396, B:139:0x03a4, B:141:0x03b2, B:143:0x03cc, B:144:0x03fc, B:145:0x0401, B:146:0x0402, B:147:0x0407, B:148:0x0408, B:149:0x040d, B:150:0x040e, B:151:0x0413, B:152:0x0414, B:153:0x0419, B:130:0x0368, B:126:0x0357, B:114:0x032a, B:109:0x0316, B:105:0x0304, B:101:0x02ee, B:80:0x0293, B:75:0x027f, B:58:0x022f, B:53:0x01fe, B:49:0x01e3, B:45:0x01cd, B:40:0x01b7, B:35:0x01a5, B:30:0x0186), top: B:158:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:104:0x0300  */
    /* JADX WARN: Code duplicated, block: B:105:0x0304 A[Catch: all -> 0x00f7, TryCatch #0 {all -> 0x00f7, blocks: (B:3:0x0014, B:4:0x00da, B:6:0x00e0, B:8:0x00ee, B:11:0x00fa, B:13:0x0104, B:14:0x010c, B:16:0x0116, B:17:0x011e, B:19:0x0128, B:20:0x0130, B:22:0x0142, B:24:0x0155, B:25:0x0173, B:27:0x0179, B:31:0x0190, B:36:0x01ac, B:41:0x01c2, B:46:0x01d4, B:50:0x01ef, B:54:0x020a, B:59:0x023f, B:64:0x024f, B:66:0x025b, B:72:0x0275, B:76:0x0287, B:81:0x029c, B:82:0x02a4, B:84:0x02aa, B:86:0x02b2, B:88:0x02ba, B:98:0x02e4, B:102:0x02fa, B:106:0x030c, B:110:0x031e, B:115:0x0333, B:116:0x033b, B:118:0x0341, B:123:0x034f, B:127:0x0360, B:131:0x036c, B:132:0x0373, B:135:0x0384, B:137:0x0396, B:139:0x03a4, B:141:0x03b2, B:143:0x03cc, B:144:0x03fc, B:145:0x0401, B:146:0x0402, B:147:0x0407, B:148:0x0408, B:149:0x040d, B:150:0x040e, B:151:0x0413, B:152:0x0414, B:153:0x0419, B:130:0x0368, B:126:0x0357, B:114:0x032a, B:109:0x0316, B:105:0x0304, B:101:0x02ee, B:80:0x0293, B:75:0x027f, B:58:0x022f, B:53:0x01fe, B:49:0x01e3, B:45:0x01cd, B:40:0x01b7, B:35:0x01a5, B:30:0x0186), top: B:158:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:108:0x0312  */
    /* JADX WARN: Code duplicated, block: B:109:0x0316 A[Catch: all -> 0x00f7, TryCatch #0 {all -> 0x00f7, blocks: (B:3:0x0014, B:4:0x00da, B:6:0x00e0, B:8:0x00ee, B:11:0x00fa, B:13:0x0104, B:14:0x010c, B:16:0x0116, B:17:0x011e, B:19:0x0128, B:20:0x0130, B:22:0x0142, B:24:0x0155, B:25:0x0173, B:27:0x0179, B:31:0x0190, B:36:0x01ac, B:41:0x01c2, B:46:0x01d4, B:50:0x01ef, B:54:0x020a, B:59:0x023f, B:64:0x024f, B:66:0x025b, B:72:0x0275, B:76:0x0287, B:81:0x029c, B:82:0x02a4, B:84:0x02aa, B:86:0x02b2, B:88:0x02ba, B:98:0x02e4, B:102:0x02fa, B:106:0x030c, B:110:0x031e, B:115:0x0333, B:116:0x033b, B:118:0x0341, B:123:0x034f, B:127:0x0360, B:131:0x036c, B:132:0x0373, B:135:0x0384, B:137:0x0396, B:139:0x03a4, B:141:0x03b2, B:143:0x03cc, B:144:0x03fc, B:145:0x0401, B:146:0x0402, B:147:0x0407, B:148:0x0408, B:149:0x040d, B:150:0x040e, B:151:0x0413, B:152:0x0414, B:153:0x0419, B:130:0x0368, B:126:0x0357, B:114:0x032a, B:109:0x0316, B:105:0x0304, B:101:0x02ee, B:80:0x0293, B:75:0x027f, B:58:0x022f, B:53:0x01fe, B:49:0x01e3, B:45:0x01cd, B:40:0x01b7, B:35:0x01a5, B:30:0x0186), top: B:158:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:112:0x0324  */
    /* JADX WARN: Code duplicated, block: B:114:0x032a A[Catch: all -> 0x00f7, TryCatch #0 {all -> 0x00f7, blocks: (B:3:0x0014, B:4:0x00da, B:6:0x00e0, B:8:0x00ee, B:11:0x00fa, B:13:0x0104, B:14:0x010c, B:16:0x0116, B:17:0x011e, B:19:0x0128, B:20:0x0130, B:22:0x0142, B:24:0x0155, B:25:0x0173, B:27:0x0179, B:31:0x0190, B:36:0x01ac, B:41:0x01c2, B:46:0x01d4, B:50:0x01ef, B:54:0x020a, B:59:0x023f, B:64:0x024f, B:66:0x025b, B:72:0x0275, B:76:0x0287, B:81:0x029c, B:82:0x02a4, B:84:0x02aa, B:86:0x02b2, B:88:0x02ba, B:98:0x02e4, B:102:0x02fa, B:106:0x030c, B:110:0x031e, B:115:0x0333, B:116:0x033b, B:118:0x0341, B:123:0x034f, B:127:0x0360, B:131:0x036c, B:132:0x0373, B:135:0x0384, B:137:0x0396, B:139:0x03a4, B:141:0x03b2, B:143:0x03cc, B:144:0x03fc, B:145:0x0401, B:146:0x0402, B:147:0x0407, B:148:0x0408, B:149:0x040d, B:150:0x040e, B:151:0x0413, B:152:0x0414, B:153:0x0419, B:130:0x0368, B:126:0x0357, B:114:0x032a, B:109:0x0316, B:105:0x0304, B:101:0x02ee, B:80:0x0293, B:75:0x027f, B:58:0x022f, B:53:0x01fe, B:49:0x01e3, B:45:0x01cd, B:40:0x01b7, B:35:0x01a5, B:30:0x0186), top: B:158:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:118:0x0341 A[Catch: all -> 0x00f7, TryCatch #0 {all -> 0x00f7, blocks: (B:3:0x0014, B:4:0x00da, B:6:0x00e0, B:8:0x00ee, B:11:0x00fa, B:13:0x0104, B:14:0x010c, B:16:0x0116, B:17:0x011e, B:19:0x0128, B:20:0x0130, B:22:0x0142, B:24:0x0155, B:25:0x0173, B:27:0x0179, B:31:0x0190, B:36:0x01ac, B:41:0x01c2, B:46:0x01d4, B:50:0x01ef, B:54:0x020a, B:59:0x023f, B:64:0x024f, B:66:0x025b, B:72:0x0275, B:76:0x0287, B:81:0x029c, B:82:0x02a4, B:84:0x02aa, B:86:0x02b2, B:88:0x02ba, B:98:0x02e4, B:102:0x02fa, B:106:0x030c, B:110:0x031e, B:115:0x0333, B:116:0x033b, B:118:0x0341, B:123:0x034f, B:127:0x0360, B:131:0x036c, B:132:0x0373, B:135:0x0384, B:137:0x0396, B:139:0x03a4, B:141:0x03b2, B:143:0x03cc, B:144:0x03fc, B:145:0x0401, B:146:0x0402, B:147:0x0407, B:148:0x0408, B:149:0x040d, B:150:0x040e, B:151:0x0413, B:152:0x0414, B:153:0x0419, B:130:0x0368, B:126:0x0357, B:114:0x032a, B:109:0x0316, B:105:0x0304, B:101:0x02ee, B:80:0x0293, B:75:0x027f, B:58:0x022f, B:53:0x01fe, B:49:0x01e3, B:45:0x01cd, B:40:0x01b7, B:35:0x01a5, B:30:0x0186), top: B:158:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:120:0x0349  */
    /* JADX WARN: Code duplicated, block: B:121:0x034a  */
    /* JADX WARN: Code duplicated, block: B:122:0x034d  */
    /* JADX WARN: Code duplicated, block: B:125:0x0355  */
    /* JADX WARN: Code duplicated, block: B:126:0x0357 A[Catch: all -> 0x00f7, TryCatch #0 {all -> 0x00f7, blocks: (B:3:0x0014, B:4:0x00da, B:6:0x00e0, B:8:0x00ee, B:11:0x00fa, B:13:0x0104, B:14:0x010c, B:16:0x0116, B:17:0x011e, B:19:0x0128, B:20:0x0130, B:22:0x0142, B:24:0x0155, B:25:0x0173, B:27:0x0179, B:31:0x0190, B:36:0x01ac, B:41:0x01c2, B:46:0x01d4, B:50:0x01ef, B:54:0x020a, B:59:0x023f, B:64:0x024f, B:66:0x025b, B:72:0x0275, B:76:0x0287, B:81:0x029c, B:82:0x02a4, B:84:0x02aa, B:86:0x02b2, B:88:0x02ba, B:98:0x02e4, B:102:0x02fa, B:106:0x030c, B:110:0x031e, B:115:0x0333, B:116:0x033b, B:118:0x0341, B:123:0x034f, B:127:0x0360, B:131:0x036c, B:132:0x0373, B:135:0x0384, B:137:0x0396, B:139:0x03a4, B:141:0x03b2, B:143:0x03cc, B:144:0x03fc, B:145:0x0401, B:146:0x0402, B:147:0x0407, B:148:0x0408, B:149:0x040d, B:150:0x040e, B:151:0x0413, B:152:0x0414, B:153:0x0419, B:130:0x0368, B:126:0x0357, B:114:0x032a, B:109:0x0316, B:105:0x0304, B:101:0x02ee, B:80:0x0293, B:75:0x027f, B:58:0x022f, B:53:0x01fe, B:49:0x01e3, B:45:0x01cd, B:40:0x01b7, B:35:0x01a5, B:30:0x0186), top: B:158:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:129:0x0366  */
    /* JADX WARN: Code duplicated, block: B:130:0x0368 A[Catch: all -> 0x00f7, TryCatch #0 {all -> 0x00f7, blocks: (B:3:0x0014, B:4:0x00da, B:6:0x00e0, B:8:0x00ee, B:11:0x00fa, B:13:0x0104, B:14:0x010c, B:16:0x0116, B:17:0x011e, B:19:0x0128, B:20:0x0130, B:22:0x0142, B:24:0x0155, B:25:0x0173, B:27:0x0179, B:31:0x0190, B:36:0x01ac, B:41:0x01c2, B:46:0x01d4, B:50:0x01ef, B:54:0x020a, B:59:0x023f, B:64:0x024f, B:66:0x025b, B:72:0x0275, B:76:0x0287, B:81:0x029c, B:82:0x02a4, B:84:0x02aa, B:86:0x02b2, B:88:0x02ba, B:98:0x02e4, B:102:0x02fa, B:106:0x030c, B:110:0x031e, B:115:0x0333, B:116:0x033b, B:118:0x0341, B:123:0x034f, B:127:0x0360, B:131:0x036c, B:132:0x0373, B:135:0x0384, B:137:0x0396, B:139:0x03a4, B:141:0x03b2, B:143:0x03cc, B:144:0x03fc, B:145:0x0401, B:146:0x0402, B:147:0x0407, B:148:0x0408, B:149:0x040d, B:150:0x040e, B:151:0x0413, B:152:0x0414, B:153:0x0419, B:130:0x0368, B:126:0x0357, B:114:0x032a, B:109:0x0316, B:105:0x0304, B:101:0x02ee, B:80:0x0293, B:75:0x027f, B:58:0x022f, B:53:0x01fe, B:49:0x01e3, B:45:0x01cd, B:40:0x01b7, B:35:0x01a5, B:30:0x0186), top: B:158:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:135:0x0384 A[Catch: all -> 0x00f7, TRY_ENTER, TryCatch #0 {all -> 0x00f7, blocks: (B:3:0x0014, B:4:0x00da, B:6:0x00e0, B:8:0x00ee, B:11:0x00fa, B:13:0x0104, B:14:0x010c, B:16:0x0116, B:17:0x011e, B:19:0x0128, B:20:0x0130, B:22:0x0142, B:24:0x0155, B:25:0x0173, B:27:0x0179, B:31:0x0190, B:36:0x01ac, B:41:0x01c2, B:46:0x01d4, B:50:0x01ef, B:54:0x020a, B:59:0x023f, B:64:0x024f, B:66:0x025b, B:72:0x0275, B:76:0x0287, B:81:0x029c, B:82:0x02a4, B:84:0x02aa, B:86:0x02b2, B:88:0x02ba, B:98:0x02e4, B:102:0x02fa, B:106:0x030c, B:110:0x031e, B:115:0x0333, B:116:0x033b, B:118:0x0341, B:123:0x034f, B:127:0x0360, B:131:0x036c, B:132:0x0373, B:135:0x0384, B:137:0x0396, B:139:0x03a4, B:141:0x03b2, B:143:0x03cc, B:144:0x03fc, B:145:0x0401, B:146:0x0402, B:147:0x0407, B:148:0x0408, B:149:0x040d, B:150:0x040e, B:151:0x0413, B:152:0x0414, B:153:0x0419, B:130:0x0368, B:126:0x0357, B:114:0x032a, B:109:0x0316, B:105:0x0304, B:101:0x02ee, B:80:0x0293, B:75:0x027f, B:58:0x022f, B:53:0x01fe, B:49:0x01e3, B:45:0x01cd, B:40:0x01b7, B:35:0x01a5, B:30:0x0186), top: B:158:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:137:0x0396 A[Catch: all -> 0x00f7, TryCatch #0 {all -> 0x00f7, blocks: (B:3:0x0014, B:4:0x00da, B:6:0x00e0, B:8:0x00ee, B:11:0x00fa, B:13:0x0104, B:14:0x010c, B:16:0x0116, B:17:0x011e, B:19:0x0128, B:20:0x0130, B:22:0x0142, B:24:0x0155, B:25:0x0173, B:27:0x0179, B:31:0x0190, B:36:0x01ac, B:41:0x01c2, B:46:0x01d4, B:50:0x01ef, B:54:0x020a, B:59:0x023f, B:64:0x024f, B:66:0x025b, B:72:0x0275, B:76:0x0287, B:81:0x029c, B:82:0x02a4, B:84:0x02aa, B:86:0x02b2, B:88:0x02ba, B:98:0x02e4, B:102:0x02fa, B:106:0x030c, B:110:0x031e, B:115:0x0333, B:116:0x033b, B:118:0x0341, B:123:0x034f, B:127:0x0360, B:131:0x036c, B:132:0x0373, B:135:0x0384, B:137:0x0396, B:139:0x03a4, B:141:0x03b2, B:143:0x03cc, B:144:0x03fc, B:145:0x0401, B:146:0x0402, B:147:0x0407, B:148:0x0408, B:149:0x040d, B:150:0x040e, B:151:0x0413, B:152:0x0414, B:153:0x0419, B:130:0x0368, B:126:0x0357, B:114:0x032a, B:109:0x0316, B:105:0x0304, B:101:0x02ee, B:80:0x0293, B:75:0x027f, B:58:0x022f, B:53:0x01fe, B:49:0x01e3, B:45:0x01cd, B:40:0x01b7, B:35:0x01a5, B:30:0x0186), top: B:158:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:139:0x03a4 A[Catch: all -> 0x00f7, TryCatch #0 {all -> 0x00f7, blocks: (B:3:0x0014, B:4:0x00da, B:6:0x00e0, B:8:0x00ee, B:11:0x00fa, B:13:0x0104, B:14:0x010c, B:16:0x0116, B:17:0x011e, B:19:0x0128, B:20:0x0130, B:22:0x0142, B:24:0x0155, B:25:0x0173, B:27:0x0179, B:31:0x0190, B:36:0x01ac, B:41:0x01c2, B:46:0x01d4, B:50:0x01ef, B:54:0x020a, B:59:0x023f, B:64:0x024f, B:66:0x025b, B:72:0x0275, B:76:0x0287, B:81:0x029c, B:82:0x02a4, B:84:0x02aa, B:86:0x02b2, B:88:0x02ba, B:98:0x02e4, B:102:0x02fa, B:106:0x030c, B:110:0x031e, B:115:0x0333, B:116:0x033b, B:118:0x0341, B:123:0x034f, B:127:0x0360, B:131:0x036c, B:132:0x0373, B:135:0x0384, B:137:0x0396, B:139:0x03a4, B:141:0x03b2, B:143:0x03cc, B:144:0x03fc, B:145:0x0401, B:146:0x0402, B:147:0x0407, B:148:0x0408, B:149:0x040d, B:150:0x040e, B:151:0x0413, B:152:0x0414, B:153:0x0419, B:130:0x0368, B:126:0x0357, B:114:0x032a, B:109:0x0316, B:105:0x0304, B:101:0x02ee, B:80:0x0293, B:75:0x027f, B:58:0x022f, B:53:0x01fe, B:49:0x01e3, B:45:0x01cd, B:40:0x01b7, B:35:0x01a5, B:30:0x0186), top: B:158:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:141:0x03b2 A[Catch: all -> 0x00f7, TryCatch #0 {all -> 0x00f7, blocks: (B:3:0x0014, B:4:0x00da, B:6:0x00e0, B:8:0x00ee, B:11:0x00fa, B:13:0x0104, B:14:0x010c, B:16:0x0116, B:17:0x011e, B:19:0x0128, B:20:0x0130, B:22:0x0142, B:24:0x0155, B:25:0x0173, B:27:0x0179, B:31:0x0190, B:36:0x01ac, B:41:0x01c2, B:46:0x01d4, B:50:0x01ef, B:54:0x020a, B:59:0x023f, B:64:0x024f, B:66:0x025b, B:72:0x0275, B:76:0x0287, B:81:0x029c, B:82:0x02a4, B:84:0x02aa, B:86:0x02b2, B:88:0x02ba, B:98:0x02e4, B:102:0x02fa, B:106:0x030c, B:110:0x031e, B:115:0x0333, B:116:0x033b, B:118:0x0341, B:123:0x034f, B:127:0x0360, B:131:0x036c, B:132:0x0373, B:135:0x0384, B:137:0x0396, B:139:0x03a4, B:141:0x03b2, B:143:0x03cc, B:144:0x03fc, B:145:0x0401, B:146:0x0402, B:147:0x0407, B:148:0x0408, B:149:0x040d, B:150:0x040e, B:151:0x0413, B:152:0x0414, B:153:0x0419, B:130:0x0368, B:126:0x0357, B:114:0x032a, B:109:0x0316, B:105:0x0304, B:101:0x02ee, B:80:0x0293, B:75:0x027f, B:58:0x022f, B:53:0x01fe, B:49:0x01e3, B:45:0x01cd, B:40:0x01b7, B:35:0x01a5, B:30:0x0186), top: B:158:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:143:0x03cc A[Catch: all -> 0x00f7, LOOP:1: B:25:0x0173->B:143:0x03cc, LOOP_END, TryCatch #0 {all -> 0x00f7, blocks: (B:3:0x0014, B:4:0x00da, B:6:0x00e0, B:8:0x00ee, B:11:0x00fa, B:13:0x0104, B:14:0x010c, B:16:0x0116, B:17:0x011e, B:19:0x0128, B:20:0x0130, B:22:0x0142, B:24:0x0155, B:25:0x0173, B:27:0x0179, B:31:0x0190, B:36:0x01ac, B:41:0x01c2, B:46:0x01d4, B:50:0x01ef, B:54:0x020a, B:59:0x023f, B:64:0x024f, B:66:0x025b, B:72:0x0275, B:76:0x0287, B:81:0x029c, B:82:0x02a4, B:84:0x02aa, B:86:0x02b2, B:88:0x02ba, B:98:0x02e4, B:102:0x02fa, B:106:0x030c, B:110:0x031e, B:115:0x0333, B:116:0x033b, B:118:0x0341, B:123:0x034f, B:127:0x0360, B:131:0x036c, B:132:0x0373, B:135:0x0384, B:137:0x0396, B:139:0x03a4, B:141:0x03b2, B:143:0x03cc, B:144:0x03fc, B:145:0x0401, B:146:0x0402, B:147:0x0407, B:148:0x0408, B:149:0x040d, B:150:0x040e, B:151:0x0413, B:152:0x0414, B:153:0x0419, B:130:0x0368, B:126:0x0357, B:114:0x032a, B:109:0x0316, B:105:0x0304, B:101:0x02ee, B:80:0x0293, B:75:0x027f, B:58:0x022f, B:53:0x01fe, B:49:0x01e3, B:45:0x01cd, B:40:0x01b7, B:35:0x01a5, B:30:0x0186), top: B:158:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:166:0x0414 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:167:0x040e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:168:0x0408 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:169:0x0402 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:170:0x03fc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x02aa A[Catch: all -> 0x00f7, TryCatch #0 {all -> 0x00f7, blocks: (B:3:0x0014, B:4:0x00da, B:6:0x00e0, B:8:0x00ee, B:11:0x00fa, B:13:0x0104, B:14:0x010c, B:16:0x0116, B:17:0x011e, B:19:0x0128, B:20:0x0130, B:22:0x0142, B:24:0x0155, B:25:0x0173, B:27:0x0179, B:31:0x0190, B:36:0x01ac, B:41:0x01c2, B:46:0x01d4, B:50:0x01ef, B:54:0x020a, B:59:0x023f, B:64:0x024f, B:66:0x025b, B:72:0x0275, B:76:0x0287, B:81:0x029c, B:82:0x02a4, B:84:0x02aa, B:86:0x02b2, B:88:0x02ba, B:98:0x02e4, B:102:0x02fa, B:106:0x030c, B:110:0x031e, B:115:0x0333, B:116:0x033b, B:118:0x0341, B:123:0x034f, B:127:0x0360, B:131:0x036c, B:132:0x0373, B:135:0x0384, B:137:0x0396, B:139:0x03a4, B:141:0x03b2, B:143:0x03cc, B:144:0x03fc, B:145:0x0401, B:146:0x0402, B:147:0x0407, B:148:0x0408, B:149:0x040d, B:150:0x040e, B:151:0x0413, B:152:0x0414, B:153:0x0419, B:130:0x0368, B:126:0x0357, B:114:0x032a, B:109:0x0316, B:105:0x0304, B:101:0x02ee, B:80:0x0293, B:75:0x027f, B:58:0x022f, B:53:0x01fe, B:49:0x01e3, B:45:0x01cd, B:40:0x01b7, B:35:0x01a5, B:30:0x0186), top: B:158:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x02b2 A[Catch: all -> 0x00f7, TryCatch #0 {all -> 0x00f7, blocks: (B:3:0x0014, B:4:0x00da, B:6:0x00e0, B:8:0x00ee, B:11:0x00fa, B:13:0x0104, B:14:0x010c, B:16:0x0116, B:17:0x011e, B:19:0x0128, B:20:0x0130, B:22:0x0142, B:24:0x0155, B:25:0x0173, B:27:0x0179, B:31:0x0190, B:36:0x01ac, B:41:0x01c2, B:46:0x01d4, B:50:0x01ef, B:54:0x020a, B:59:0x023f, B:64:0x024f, B:66:0x025b, B:72:0x0275, B:76:0x0287, B:81:0x029c, B:82:0x02a4, B:84:0x02aa, B:86:0x02b2, B:88:0x02ba, B:98:0x02e4, B:102:0x02fa, B:106:0x030c, B:110:0x031e, B:115:0x0333, B:116:0x033b, B:118:0x0341, B:123:0x034f, B:127:0x0360, B:131:0x036c, B:132:0x0373, B:135:0x0384, B:137:0x0396, B:139:0x03a4, B:141:0x03b2, B:143:0x03cc, B:144:0x03fc, B:145:0x0401, B:146:0x0402, B:147:0x0407, B:148:0x0408, B:149:0x040d, B:150:0x040e, B:151:0x0413, B:152:0x0414, B:153:0x0419, B:130:0x0368, B:126:0x0357, B:114:0x032a, B:109:0x0316, B:105:0x0304, B:101:0x02ee, B:80:0x0293, B:75:0x027f, B:58:0x022f, B:53:0x01fe, B:49:0x01e3, B:45:0x01cd, B:40:0x01b7, B:35:0x01a5, B:30:0x0186), top: B:158:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x02ba A[Catch: all -> 0x00f7, TryCatch #0 {all -> 0x00f7, blocks: (B:3:0x0014, B:4:0x00da, B:6:0x00e0, B:8:0x00ee, B:11:0x00fa, B:13:0x0104, B:14:0x010c, B:16:0x0116, B:17:0x011e, B:19:0x0128, B:20:0x0130, B:22:0x0142, B:24:0x0155, B:25:0x0173, B:27:0x0179, B:31:0x0190, B:36:0x01ac, B:41:0x01c2, B:46:0x01d4, B:50:0x01ef, B:54:0x020a, B:59:0x023f, B:64:0x024f, B:66:0x025b, B:72:0x0275, B:76:0x0287, B:81:0x029c, B:82:0x02a4, B:84:0x02aa, B:86:0x02b2, B:88:0x02ba, B:98:0x02e4, B:102:0x02fa, B:106:0x030c, B:110:0x031e, B:115:0x0333, B:116:0x033b, B:118:0x0341, B:123:0x034f, B:127:0x0360, B:131:0x036c, B:132:0x0373, B:135:0x0384, B:137:0x0396, B:139:0x03a4, B:141:0x03b2, B:143:0x03cc, B:144:0x03fc, B:145:0x0401, B:146:0x0402, B:147:0x0407, B:148:0x0408, B:149:0x040d, B:150:0x040e, B:151:0x0413, B:152:0x0414, B:153:0x0419, B:130:0x0368, B:126:0x0357, B:114:0x032a, B:109:0x0316, B:105:0x0304, B:101:0x02ee, B:80:0x0293, B:75:0x027f, B:58:0x022f, B:53:0x01fe, B:49:0x01e3, B:45:0x01cd, B:40:0x01b7, B:35:0x01a5, B:30:0x0186), top: B:158:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:91:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:93:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:95:0x02da  */
    /* JADX WARN: Code duplicated, block: B:97:0x02df  */
    private final Object a(Object obj) throws Exception {
        int i;
        String strQ0;
        int i2;
        String str;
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
        String strQ1;
        Long lValueOf;
        String strQ2;
        String strQ3;
        String strQ4;
        long j = this.c;
        ab5 ab5Var = this.d;
        ofu ofuVar = (ofu) obj;
        ofuVar.getClass();
        ufu ufuVarI1 = ofuVar.i1("\n                SELECT * FROM table_reviews\n                WHERE user_remote_id = ?\n                ORDER BY  created_at DESC\n            ");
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
            int i9 = iG12;
            qjj qjjVar = new qjj((Object) null);
            int i10 = iG11;
            qjj qjjVar2 = new qjj((Object) null);
            int i11 = iG10;
            qjj qjjVar3 = new qjj((Object) null);
            int i12 = iG9;
            qjj qjjVar4 = new qjj((Object) null);
            int i13 = iG8;
            qjj qjjVar5 = new qjj((Object) null);
            int i14 = iG7;
            qjj qjjVar6 = new qjj((Object) null);
            while (ufuVarI1.g1()) {
                iG5 = iG5;
                iG6 = iG6;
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
            }
            int i15 = iG5;
            int i16 = iG6;
            ufuVarI1.reset();
            ab5Var.o(ofuVar, qjjVar);
            ab5Var.n(ofuVar, qjjVar2);
            ab5Var.p(ofuVar, qjjVar3);
            ab5Var.q(ofuVar, qjjVar4);
            ab5Var.r(ofuVar, qjjVar5);
            ab5Var.m(ofuVar, qjjVar6);
            ArrayList arrayList = new ArrayList();
            while (ufuVarI1.g1()) {
                long j7 = ufuVarI1.getLong(iG);
                Long lValueOf2 = ufuVarI1.isNull(iG2) ? null : Long.valueOf(ufuVarI1.getLong(iG2));
                long j8 = ufuVarI1.getLong(iG3);
                String strQ5 = ufuVarI1.Q0(iG4);
                i15 = i15;
                String strQ6 = ufuVarI1.isNull(i15) ? null : ufuVarI1.Q0(i15);
                int i17 = i16;
                Long lValueOf3 = ufuVarI1.isNull(i17) ? null : Long.valueOf(ufuVarI1.getLong(i17));
                int i18 = i14;
                String strQ7 = ufuVarI1.isNull(i18) ? null : ufuVarI1.Q0(i18);
                int i19 = i13;
                if (ufuVarI1.isNull(i19)) {
                    i = i12;
                    strQ0 = null;
                } else {
                    i = i12;
                    strQ0 = ufuVarI1.Q0(i19);
                }
                if (ufuVarI1.isNull(i)) {
                    i2 = i11;
                    str = null;
                } else {
                    String strQ8 = ufuVarI1.Q0(i);
                    i2 = i11;
                    str = strQ8;
                }
                String strQ9 = ufuVarI1.Q0(i2);
                int i20 = i2;
                int i21 = iG4;
                int i22 = i10;
                int i23 = iG3;
                int i24 = (int) ufuVarI1.getLong(i22);
                int i25 = i9;
                Integer numValueOf2 = ufuVarI1.isNull(i25) ? null : Integer.valueOf((int) ufuVarI1.getLong(i25));
                int i26 = i25;
                int i27 = iG13;
                boolean z = ((int) ufuVarI1.getLong(i27)) != 0;
                iG14 = iG14;
                String strQ10 = ufuVarI1.Q0(iG14);
                int i28 = iG15;
                if (ufuVarI1.isNull(i28)) {
                    iG13 = i27;
                    iG16 = iG16;
                    if (ufuVarI1.isNull(iG16)) {
                        iG16 = iG16;
                        i26 = i26;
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
                                        strQ2 = null;
                                    } else {
                                        strQ2 = ufuVarI1.Q0(i4);
                                    }
                                    if (ufuVarI1.isNull(i5)) {
                                        strQ3 = null;
                                    } else {
                                        strQ3 = ufuVarI1.Q0(i5);
                                    }
                                    if (ufuVarI1.isNull(i6)) {
                                        strQ4 = null;
                                    } else {
                                        strQ4 = ufuVarI1.Q0(i6);
                                    }
                                    ehtVar = new eht(lValueOf, strQ2, strQ3, strQ4);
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
                                    strQ2 = null;
                                } else {
                                    strQ2 = ufuVarI1.Q0(i4);
                                }
                                if (ufuVarI1.isNull(i5)) {
                                    strQ3 = null;
                                } else {
                                    strQ3 = ufuVarI1.Q0(i5);
                                }
                                if (ufuVarI1.isNull(i6)) {
                                    strQ4 = null;
                                } else {
                                    strQ4 = ufuVarI1.Q0(i6);
                                }
                                ehtVar = new eht(lValueOf, strQ2, strQ3, strQ4);
                            }
                        }
                        i7 = iG21;
                        if (ufuVarI1.isNull(i7)) {
                            i8 = iG22;
                            if (!ufuVarI1.isNull(i8)) {
                                ghtVar = null;
                            }
                            hhtVar = new hht(j7, lValueOf2, j8, strQ5, strQ6, lValueOf3, strQ7, strQ0, str, strQ9, i24, numValueOf2, z, strQ10, fhtVar, ehtVar, ghtVar);
                            objC = qjjVar.c(ufuVarI1.getLong(iG));
                            if (objC != null) {
                                throw new IllegalStateException("Required value was null.");
                            }
                            list = (List) objC;
                            iG21 = i7;
                            iG22 = i8;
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
                            iG3 = i23;
                            iG2 = iG2;
                            iG4 = i21;
                            i14 = i18;
                            i10 = i22;
                            i12 = i;
                            i11 = i20;
                            i13 = i19;
                            i9 = i26;
                            iG15 = i28;
                            iG17 = i3;
                            iG19 = i5;
                            i16 = i17;
                            iG18 = i4;
                            iG20 = i6;
                        } else {
                            i8 = iG22;
                        }
                        if (ufuVarI1.isNull(i7)) {
                            numValueOf = null;
                        } else {
                            numValueOf = Integer.valueOf((int) ufuVarI1.getLong(i7));
                        }
                        if (ufuVarI1.isNull(i8)) {
                            strQ1 = null;
                        } else {
                            strQ1 = ufuVarI1.Q0(i8);
                        }
                        ghtVar = new ght(numValueOf, strQ1);
                        hhtVar = new hht(j7, lValueOf2, j8, strQ5, strQ6, lValueOf3, strQ7, strQ0, str, strQ9, i24, numValueOf2, z, strQ10, fhtVar, ehtVar, ghtVar);
                        objC = qjjVar.c(ufuVarI1.getLong(iG));
                        if (objC != null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        list = (List) objC;
                        iG21 = i7;
                        iG22 = i8;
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
                        iG3 = i23;
                        iG2 = iG2;
                        iG4 = i21;
                        i14 = i18;
                        i10 = i22;
                        i12 = i;
                        i11 = i20;
                        i13 = i19;
                        i9 = i26;
                        iG15 = i28;
                        iG17 = i3;
                        iG19 = i5;
                        i16 = i17;
                        iG18 = i4;
                        iG20 = i6;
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
                        strQ2 = null;
                    } else {
                        strQ2 = ufuVarI1.Q0(i4);
                    }
                    if (ufuVarI1.isNull(i5)) {
                        strQ3 = null;
                    } else {
                        strQ3 = ufuVarI1.Q0(i5);
                    }
                    if (ufuVarI1.isNull(i6)) {
                        strQ4 = null;
                    } else {
                        strQ4 = ufuVarI1.Q0(i6);
                    }
                    ehtVar = new eht(lValueOf, strQ2, strQ3, strQ4);
                    i7 = iG21;
                    if (ufuVarI1.isNull(i7)) {
                        i8 = iG22;
                        if (!ufuVarI1.isNull(i8)) {
                            ghtVar = null;
                        }
                        hhtVar = new hht(j7, lValueOf2, j8, strQ5, strQ6, lValueOf3, strQ7, strQ0, str, strQ9, i24, numValueOf2, z, strQ10, fhtVar, ehtVar, ghtVar);
                        objC = qjjVar.c(ufuVarI1.getLong(iG));
                        if (objC != null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        list = (List) objC;
                        iG21 = i7;
                        iG22 = i8;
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
                        iG3 = i23;
                        iG2 = iG2;
                        iG4 = i21;
                        i14 = i18;
                        i10 = i22;
                        i12 = i;
                        i11 = i20;
                        i13 = i19;
                        i9 = i26;
                        iG15 = i28;
                        iG17 = i3;
                        iG19 = i5;
                        i16 = i17;
                        iG18 = i4;
                        iG20 = i6;
                    } else {
                        i8 = iG22;
                    }
                    if (ufuVarI1.isNull(i7)) {
                        numValueOf = null;
                    } else {
                        numValueOf = Integer.valueOf((int) ufuVarI1.getLong(i7));
                    }
                    if (ufuVarI1.isNull(i8)) {
                        strQ1 = null;
                    } else {
                        strQ1 = ufuVarI1.Q0(i8);
                    }
                    ghtVar = new ght(numValueOf, strQ1);
                    hhtVar = new hht(j7, lValueOf2, j8, strQ5, strQ6, lValueOf3, strQ7, strQ0, str, strQ9, i24, numValueOf2, z, strQ10, fhtVar, ehtVar, ghtVar);
                    objC = qjjVar.c(ufuVarI1.getLong(iG));
                    if (objC != null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    list = (List) objC;
                    iG21 = i7;
                    iG22 = i8;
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
                    iG3 = i23;
                    iG2 = iG2;
                    iG4 = i21;
                    i14 = i18;
                    i10 = i22;
                    i12 = i;
                    i11 = i20;
                    i13 = i19;
                    i9 = i26;
                    iG15 = i28;
                    iG17 = i3;
                    iG19 = i5;
                    i16 = i17;
                    iG18 = i4;
                    iG20 = i6;
                } else {
                    iG13 = i27;
                    iG16 = iG16;
                }
                fhtVar = new fht(ufuVarI1.isNull(i28) ? null : ufuVarI1.Q0(i28), ufuVarI1.isNull(iG16) ? null : ufuVarI1.Q0(iG16));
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
                                    strQ2 = null;
                                } else {
                                    strQ2 = ufuVarI1.Q0(i4);
                                }
                                if (ufuVarI1.isNull(i5)) {
                                    strQ3 = null;
                                } else {
                                    strQ3 = ufuVarI1.Q0(i5);
                                }
                                if (ufuVarI1.isNull(i6)) {
                                    strQ4 = null;
                                } else {
                                    strQ4 = ufuVarI1.Q0(i6);
                                }
                                ehtVar = new eht(lValueOf, strQ2, strQ3, strQ4);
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
                                strQ2 = null;
                            } else {
                                strQ2 = ufuVarI1.Q0(i4);
                            }
                            if (ufuVarI1.isNull(i5)) {
                                strQ3 = null;
                            } else {
                                strQ3 = ufuVarI1.Q0(i5);
                            }
                            if (ufuVarI1.isNull(i6)) {
                                strQ4 = null;
                            } else {
                                strQ4 = ufuVarI1.Q0(i6);
                            }
                            ehtVar = new eht(lValueOf, strQ2, strQ3, strQ4);
                        }
                    }
                    i7 = iG21;
                    if (ufuVarI1.isNull(i7)) {
                        i8 = iG22;
                        if (!ufuVarI1.isNull(i8)) {
                            ghtVar = null;
                        }
                        hhtVar = new hht(j7, lValueOf2, j8, strQ5, strQ6, lValueOf3, strQ7, strQ0, str, strQ9, i24, numValueOf2, z, strQ10, fhtVar, ehtVar, ghtVar);
                        objC = qjjVar.c(ufuVarI1.getLong(iG));
                        if (objC != null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        list = (List) objC;
                        iG21 = i7;
                        iG22 = i8;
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
                        iG3 = i23;
                        iG2 = iG2;
                        iG4 = i21;
                        i14 = i18;
                        i10 = i22;
                        i12 = i;
                        i11 = i20;
                        i13 = i19;
                        i9 = i26;
                        iG15 = i28;
                        iG17 = i3;
                        iG19 = i5;
                        i16 = i17;
                        iG18 = i4;
                        iG20 = i6;
                    } else {
                        i8 = iG22;
                    }
                    if (ufuVarI1.isNull(i7)) {
                        numValueOf = null;
                    } else {
                        numValueOf = Integer.valueOf((int) ufuVarI1.getLong(i7));
                    }
                    if (ufuVarI1.isNull(i8)) {
                        strQ1 = null;
                    } else {
                        strQ1 = ufuVarI1.Q0(i8);
                    }
                    ghtVar = new ght(numValueOf, strQ1);
                    hhtVar = new hht(j7, lValueOf2, j8, strQ5, strQ6, lValueOf3, strQ7, strQ0, str, strQ9, i24, numValueOf2, z, strQ10, fhtVar, ehtVar, ghtVar);
                    objC = qjjVar.c(ufuVarI1.getLong(iG));
                    if (objC != null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    list = (List) objC;
                    iG21 = i7;
                    iG22 = i8;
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
                    iG3 = i23;
                    iG2 = iG2;
                    iG4 = i21;
                    i14 = i18;
                    i10 = i22;
                    i12 = i;
                    i11 = i20;
                    i13 = i19;
                    i9 = i26;
                    iG15 = i28;
                    iG17 = i3;
                    iG19 = i5;
                    i16 = i17;
                    iG18 = i4;
                    iG20 = i6;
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
                    strQ2 = null;
                } else {
                    strQ2 = ufuVarI1.Q0(i4);
                }
                if (ufuVarI1.isNull(i5)) {
                    strQ3 = null;
                } else {
                    strQ3 = ufuVarI1.Q0(i5);
                }
                if (ufuVarI1.isNull(i6)) {
                    strQ4 = null;
                } else {
                    strQ4 = ufuVarI1.Q0(i6);
                }
                ehtVar = new eht(lValueOf, strQ2, strQ3, strQ4);
                i7 = iG21;
                if (ufuVarI1.isNull(i7)) {
                    i8 = iG22;
                    if (!ufuVarI1.isNull(i8)) {
                        ghtVar = null;
                    }
                    hhtVar = new hht(j7, lValueOf2, j8, strQ5, strQ6, lValueOf3, strQ7, strQ0, str, strQ9, i24, numValueOf2, z, strQ10, fhtVar, ehtVar, ghtVar);
                    objC = qjjVar.c(ufuVarI1.getLong(iG));
                    if (objC != null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    list = (List) objC;
                    iG21 = i7;
                    iG22 = i8;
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
                    iG3 = i23;
                    iG2 = iG2;
                    iG4 = i21;
                    i14 = i18;
                    i10 = i22;
                    i12 = i;
                    i11 = i20;
                    i13 = i19;
                    i9 = i26;
                    iG15 = i28;
                    iG17 = i3;
                    iG19 = i5;
                    i16 = i17;
                    iG18 = i4;
                    iG20 = i6;
                } else {
                    i8 = iG22;
                }
                if (ufuVarI1.isNull(i7)) {
                    numValueOf = null;
                } else {
                    numValueOf = Integer.valueOf((int) ufuVarI1.getLong(i7));
                }
                if (ufuVarI1.isNull(i8)) {
                    strQ1 = null;
                } else {
                    strQ1 = ufuVarI1.Q0(i8);
                }
                ghtVar = new ght(numValueOf, strQ1);
                hhtVar = new hht(j7, lValueOf2, j8, strQ5, strQ6, lValueOf3, strQ7, strQ0, str, strQ9, i24, numValueOf2, z, strQ10, fhtVar, ehtVar, ghtVar);
                objC = qjjVar.c(ufuVarI1.getLong(iG));
                if (objC != null) {
                    throw new IllegalStateException("Required value was null.");
                }
                list = (List) objC;
                iG21 = i7;
                iG22 = i8;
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
                iG3 = i23;
                iG2 = iG2;
                iG4 = i21;
                i14 = i18;
                i10 = i22;
                i12 = i;
                i11 = i20;
                i13 = i19;
                i9 = i26;
                iG15 = i28;
                iG17 = i3;
                iG19 = i5;
                i16 = i17;
                iG18 = i4;
                iG20 = i6;
            }
            ufuVarI1.close();
            return arrayList;
        } catch (Throwable th) {
            ufuVarI1.close();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:103:0x02a8 A[Catch: all -> 0x00f7, TryCatch #0 {all -> 0x00f7, blocks: (B:3:0x0014, B:4:0x00da, B:6:0x00e0, B:8:0x00ee, B:11:0x00fa, B:13:0x0104, B:14:0x010c, B:16:0x0116, B:17:0x011e, B:19:0x0128, B:20:0x0130, B:22:0x0142, B:24:0x0155, B:26:0x0174, B:30:0x018b, B:35:0x01a7, B:40:0x01bd, B:45:0x01cf, B:50:0x01e1, B:55:0x01f3, B:60:0x0217, B:65:0x0227, B:67:0x0233, B:73:0x0243, B:77:0x024f, B:81:0x025b, B:82:0x0263, B:84:0x0269, B:86:0x0271, B:88:0x0279, B:96:0x0290, B:100:0x02a0, B:104:0x02ac, B:108:0x02b8, B:112:0x02c4, B:113:0x02cc, B:115:0x02d2, B:120:0x02e0, B:124:0x02f1, B:128:0x02fd, B:129:0x0304, B:132:0x031b, B:134:0x0329, B:136:0x0337, B:138:0x0345, B:140:0x035f, B:141:0x0369, B:142:0x036e, B:143:0x036f, B:144:0x0374, B:145:0x0375, B:146:0x037a, B:147:0x037b, B:148:0x0380, B:149:0x0381, B:150:0x0386, B:127:0x02f9, B:123:0x02e8, B:111:0x02c0, B:107:0x02b4, B:103:0x02a8, B:99:0x0298, B:80:0x0257, B:76:0x024b, B:59:0x020b, B:54:0x01ec, B:49:0x01da, B:44:0x01c8, B:39:0x01b2, B:34:0x01a0, B:29:0x0181), top: B:156:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:106:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:107:0x02b4 A[Catch: all -> 0x00f7, TryCatch #0 {all -> 0x00f7, blocks: (B:3:0x0014, B:4:0x00da, B:6:0x00e0, B:8:0x00ee, B:11:0x00fa, B:13:0x0104, B:14:0x010c, B:16:0x0116, B:17:0x011e, B:19:0x0128, B:20:0x0130, B:22:0x0142, B:24:0x0155, B:26:0x0174, B:30:0x018b, B:35:0x01a7, B:40:0x01bd, B:45:0x01cf, B:50:0x01e1, B:55:0x01f3, B:60:0x0217, B:65:0x0227, B:67:0x0233, B:73:0x0243, B:77:0x024f, B:81:0x025b, B:82:0x0263, B:84:0x0269, B:86:0x0271, B:88:0x0279, B:96:0x0290, B:100:0x02a0, B:104:0x02ac, B:108:0x02b8, B:112:0x02c4, B:113:0x02cc, B:115:0x02d2, B:120:0x02e0, B:124:0x02f1, B:128:0x02fd, B:129:0x0304, B:132:0x031b, B:134:0x0329, B:136:0x0337, B:138:0x0345, B:140:0x035f, B:141:0x0369, B:142:0x036e, B:143:0x036f, B:144:0x0374, B:145:0x0375, B:146:0x037a, B:147:0x037b, B:148:0x0380, B:149:0x0381, B:150:0x0386, B:127:0x02f9, B:123:0x02e8, B:111:0x02c0, B:107:0x02b4, B:103:0x02a8, B:99:0x0298, B:80:0x0257, B:76:0x024b, B:59:0x020b, B:54:0x01ec, B:49:0x01da, B:44:0x01c8, B:39:0x01b2, B:34:0x01a0, B:29:0x0181), top: B:156:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:110:0x02be  */
    /* JADX WARN: Code duplicated, block: B:111:0x02c0 A[Catch: all -> 0x00f7, TryCatch #0 {all -> 0x00f7, blocks: (B:3:0x0014, B:4:0x00da, B:6:0x00e0, B:8:0x00ee, B:11:0x00fa, B:13:0x0104, B:14:0x010c, B:16:0x0116, B:17:0x011e, B:19:0x0128, B:20:0x0130, B:22:0x0142, B:24:0x0155, B:26:0x0174, B:30:0x018b, B:35:0x01a7, B:40:0x01bd, B:45:0x01cf, B:50:0x01e1, B:55:0x01f3, B:60:0x0217, B:65:0x0227, B:67:0x0233, B:73:0x0243, B:77:0x024f, B:81:0x025b, B:82:0x0263, B:84:0x0269, B:86:0x0271, B:88:0x0279, B:96:0x0290, B:100:0x02a0, B:104:0x02ac, B:108:0x02b8, B:112:0x02c4, B:113:0x02cc, B:115:0x02d2, B:120:0x02e0, B:124:0x02f1, B:128:0x02fd, B:129:0x0304, B:132:0x031b, B:134:0x0329, B:136:0x0337, B:138:0x0345, B:140:0x035f, B:141:0x0369, B:142:0x036e, B:143:0x036f, B:144:0x0374, B:145:0x0375, B:146:0x037a, B:147:0x037b, B:148:0x0380, B:149:0x0381, B:150:0x0386, B:127:0x02f9, B:123:0x02e8, B:111:0x02c0, B:107:0x02b4, B:103:0x02a8, B:99:0x0298, B:80:0x0257, B:76:0x024b, B:59:0x020b, B:54:0x01ec, B:49:0x01da, B:44:0x01c8, B:39:0x01b2, B:34:0x01a0, B:29:0x0181), top: B:156:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:115:0x02d2 A[Catch: all -> 0x00f7, TryCatch #0 {all -> 0x00f7, blocks: (B:3:0x0014, B:4:0x00da, B:6:0x00e0, B:8:0x00ee, B:11:0x00fa, B:13:0x0104, B:14:0x010c, B:16:0x0116, B:17:0x011e, B:19:0x0128, B:20:0x0130, B:22:0x0142, B:24:0x0155, B:26:0x0174, B:30:0x018b, B:35:0x01a7, B:40:0x01bd, B:45:0x01cf, B:50:0x01e1, B:55:0x01f3, B:60:0x0217, B:65:0x0227, B:67:0x0233, B:73:0x0243, B:77:0x024f, B:81:0x025b, B:82:0x0263, B:84:0x0269, B:86:0x0271, B:88:0x0279, B:96:0x0290, B:100:0x02a0, B:104:0x02ac, B:108:0x02b8, B:112:0x02c4, B:113:0x02cc, B:115:0x02d2, B:120:0x02e0, B:124:0x02f1, B:128:0x02fd, B:129:0x0304, B:132:0x031b, B:134:0x0329, B:136:0x0337, B:138:0x0345, B:140:0x035f, B:141:0x0369, B:142:0x036e, B:143:0x036f, B:144:0x0374, B:145:0x0375, B:146:0x037a, B:147:0x037b, B:148:0x0380, B:149:0x0381, B:150:0x0386, B:127:0x02f9, B:123:0x02e8, B:111:0x02c0, B:107:0x02b4, B:103:0x02a8, B:99:0x0298, B:80:0x0257, B:76:0x024b, B:59:0x020b, B:54:0x01ec, B:49:0x01da, B:44:0x01c8, B:39:0x01b2, B:34:0x01a0, B:29:0x0181), top: B:156:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:117:0x02da  */
    /* JADX WARN: Code duplicated, block: B:118:0x02db  */
    /* JADX WARN: Code duplicated, block: B:119:0x02de  */
    /* JADX WARN: Code duplicated, block: B:122:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:123:0x02e8 A[Catch: all -> 0x00f7, TryCatch #0 {all -> 0x00f7, blocks: (B:3:0x0014, B:4:0x00da, B:6:0x00e0, B:8:0x00ee, B:11:0x00fa, B:13:0x0104, B:14:0x010c, B:16:0x0116, B:17:0x011e, B:19:0x0128, B:20:0x0130, B:22:0x0142, B:24:0x0155, B:26:0x0174, B:30:0x018b, B:35:0x01a7, B:40:0x01bd, B:45:0x01cf, B:50:0x01e1, B:55:0x01f3, B:60:0x0217, B:65:0x0227, B:67:0x0233, B:73:0x0243, B:77:0x024f, B:81:0x025b, B:82:0x0263, B:84:0x0269, B:86:0x0271, B:88:0x0279, B:96:0x0290, B:100:0x02a0, B:104:0x02ac, B:108:0x02b8, B:112:0x02c4, B:113:0x02cc, B:115:0x02d2, B:120:0x02e0, B:124:0x02f1, B:128:0x02fd, B:129:0x0304, B:132:0x031b, B:134:0x0329, B:136:0x0337, B:138:0x0345, B:140:0x035f, B:141:0x0369, B:142:0x036e, B:143:0x036f, B:144:0x0374, B:145:0x0375, B:146:0x037a, B:147:0x037b, B:148:0x0380, B:149:0x0381, B:150:0x0386, B:127:0x02f9, B:123:0x02e8, B:111:0x02c0, B:107:0x02b4, B:103:0x02a8, B:99:0x0298, B:80:0x0257, B:76:0x024b, B:59:0x020b, B:54:0x01ec, B:49:0x01da, B:44:0x01c8, B:39:0x01b2, B:34:0x01a0, B:29:0x0181), top: B:156:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:126:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:127:0x02f9 A[Catch: all -> 0x00f7, TryCatch #0 {all -> 0x00f7, blocks: (B:3:0x0014, B:4:0x00da, B:6:0x00e0, B:8:0x00ee, B:11:0x00fa, B:13:0x0104, B:14:0x010c, B:16:0x0116, B:17:0x011e, B:19:0x0128, B:20:0x0130, B:22:0x0142, B:24:0x0155, B:26:0x0174, B:30:0x018b, B:35:0x01a7, B:40:0x01bd, B:45:0x01cf, B:50:0x01e1, B:55:0x01f3, B:60:0x0217, B:65:0x0227, B:67:0x0233, B:73:0x0243, B:77:0x024f, B:81:0x025b, B:82:0x0263, B:84:0x0269, B:86:0x0271, B:88:0x0279, B:96:0x0290, B:100:0x02a0, B:104:0x02ac, B:108:0x02b8, B:112:0x02c4, B:113:0x02cc, B:115:0x02d2, B:120:0x02e0, B:124:0x02f1, B:128:0x02fd, B:129:0x0304, B:132:0x031b, B:134:0x0329, B:136:0x0337, B:138:0x0345, B:140:0x035f, B:141:0x0369, B:142:0x036e, B:143:0x036f, B:144:0x0374, B:145:0x0375, B:146:0x037a, B:147:0x037b, B:148:0x0380, B:149:0x0381, B:150:0x0386, B:127:0x02f9, B:123:0x02e8, B:111:0x02c0, B:107:0x02b4, B:103:0x02a8, B:99:0x0298, B:80:0x0257, B:76:0x024b, B:59:0x020b, B:54:0x01ec, B:49:0x01da, B:44:0x01c8, B:39:0x01b2, B:34:0x01a0, B:29:0x0181), top: B:156:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:132:0x031b A[Catch: all -> 0x00f7, TRY_ENTER, TryCatch #0 {all -> 0x00f7, blocks: (B:3:0x0014, B:4:0x00da, B:6:0x00e0, B:8:0x00ee, B:11:0x00fa, B:13:0x0104, B:14:0x010c, B:16:0x0116, B:17:0x011e, B:19:0x0128, B:20:0x0130, B:22:0x0142, B:24:0x0155, B:26:0x0174, B:30:0x018b, B:35:0x01a7, B:40:0x01bd, B:45:0x01cf, B:50:0x01e1, B:55:0x01f3, B:60:0x0217, B:65:0x0227, B:67:0x0233, B:73:0x0243, B:77:0x024f, B:81:0x025b, B:82:0x0263, B:84:0x0269, B:86:0x0271, B:88:0x0279, B:96:0x0290, B:100:0x02a0, B:104:0x02ac, B:108:0x02b8, B:112:0x02c4, B:113:0x02cc, B:115:0x02d2, B:120:0x02e0, B:124:0x02f1, B:128:0x02fd, B:129:0x0304, B:132:0x031b, B:134:0x0329, B:136:0x0337, B:138:0x0345, B:140:0x035f, B:141:0x0369, B:142:0x036e, B:143:0x036f, B:144:0x0374, B:145:0x0375, B:146:0x037a, B:147:0x037b, B:148:0x0380, B:149:0x0381, B:150:0x0386, B:127:0x02f9, B:123:0x02e8, B:111:0x02c0, B:107:0x02b4, B:103:0x02a8, B:99:0x0298, B:80:0x0257, B:76:0x024b, B:59:0x020b, B:54:0x01ec, B:49:0x01da, B:44:0x01c8, B:39:0x01b2, B:34:0x01a0, B:29:0x0181), top: B:156:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:134:0x0329 A[Catch: all -> 0x00f7, TryCatch #0 {all -> 0x00f7, blocks: (B:3:0x0014, B:4:0x00da, B:6:0x00e0, B:8:0x00ee, B:11:0x00fa, B:13:0x0104, B:14:0x010c, B:16:0x0116, B:17:0x011e, B:19:0x0128, B:20:0x0130, B:22:0x0142, B:24:0x0155, B:26:0x0174, B:30:0x018b, B:35:0x01a7, B:40:0x01bd, B:45:0x01cf, B:50:0x01e1, B:55:0x01f3, B:60:0x0217, B:65:0x0227, B:67:0x0233, B:73:0x0243, B:77:0x024f, B:81:0x025b, B:82:0x0263, B:84:0x0269, B:86:0x0271, B:88:0x0279, B:96:0x0290, B:100:0x02a0, B:104:0x02ac, B:108:0x02b8, B:112:0x02c4, B:113:0x02cc, B:115:0x02d2, B:120:0x02e0, B:124:0x02f1, B:128:0x02fd, B:129:0x0304, B:132:0x031b, B:134:0x0329, B:136:0x0337, B:138:0x0345, B:140:0x035f, B:141:0x0369, B:142:0x036e, B:143:0x036f, B:144:0x0374, B:145:0x0375, B:146:0x037a, B:147:0x037b, B:148:0x0380, B:149:0x0381, B:150:0x0386, B:127:0x02f9, B:123:0x02e8, B:111:0x02c0, B:107:0x02b4, B:103:0x02a8, B:99:0x0298, B:80:0x0257, B:76:0x024b, B:59:0x020b, B:54:0x01ec, B:49:0x01da, B:44:0x01c8, B:39:0x01b2, B:34:0x01a0, B:29:0x0181), top: B:156:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:136:0x0337 A[Catch: all -> 0x00f7, TryCatch #0 {all -> 0x00f7, blocks: (B:3:0x0014, B:4:0x00da, B:6:0x00e0, B:8:0x00ee, B:11:0x00fa, B:13:0x0104, B:14:0x010c, B:16:0x0116, B:17:0x011e, B:19:0x0128, B:20:0x0130, B:22:0x0142, B:24:0x0155, B:26:0x0174, B:30:0x018b, B:35:0x01a7, B:40:0x01bd, B:45:0x01cf, B:50:0x01e1, B:55:0x01f3, B:60:0x0217, B:65:0x0227, B:67:0x0233, B:73:0x0243, B:77:0x024f, B:81:0x025b, B:82:0x0263, B:84:0x0269, B:86:0x0271, B:88:0x0279, B:96:0x0290, B:100:0x02a0, B:104:0x02ac, B:108:0x02b8, B:112:0x02c4, B:113:0x02cc, B:115:0x02d2, B:120:0x02e0, B:124:0x02f1, B:128:0x02fd, B:129:0x0304, B:132:0x031b, B:134:0x0329, B:136:0x0337, B:138:0x0345, B:140:0x035f, B:141:0x0369, B:142:0x036e, B:143:0x036f, B:144:0x0374, B:145:0x0375, B:146:0x037a, B:147:0x037b, B:148:0x0380, B:149:0x0381, B:150:0x0386, B:127:0x02f9, B:123:0x02e8, B:111:0x02c0, B:107:0x02b4, B:103:0x02a8, B:99:0x0298, B:80:0x0257, B:76:0x024b, B:59:0x020b, B:54:0x01ec, B:49:0x01da, B:44:0x01c8, B:39:0x01b2, B:34:0x01a0, B:29:0x0181), top: B:156:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:138:0x0345 A[Catch: all -> 0x00f7, TryCatch #0 {all -> 0x00f7, blocks: (B:3:0x0014, B:4:0x00da, B:6:0x00e0, B:8:0x00ee, B:11:0x00fa, B:13:0x0104, B:14:0x010c, B:16:0x0116, B:17:0x011e, B:19:0x0128, B:20:0x0130, B:22:0x0142, B:24:0x0155, B:26:0x0174, B:30:0x018b, B:35:0x01a7, B:40:0x01bd, B:45:0x01cf, B:50:0x01e1, B:55:0x01f3, B:60:0x0217, B:65:0x0227, B:67:0x0233, B:73:0x0243, B:77:0x024f, B:81:0x025b, B:82:0x0263, B:84:0x0269, B:86:0x0271, B:88:0x0279, B:96:0x0290, B:100:0x02a0, B:104:0x02ac, B:108:0x02b8, B:112:0x02c4, B:113:0x02cc, B:115:0x02d2, B:120:0x02e0, B:124:0x02f1, B:128:0x02fd, B:129:0x0304, B:132:0x031b, B:134:0x0329, B:136:0x0337, B:138:0x0345, B:140:0x035f, B:141:0x0369, B:142:0x036e, B:143:0x036f, B:144:0x0374, B:145:0x0375, B:146:0x037a, B:147:0x037b, B:148:0x0380, B:149:0x0381, B:150:0x0386, B:127:0x02f9, B:123:0x02e8, B:111:0x02c0, B:107:0x02b4, B:103:0x02a8, B:99:0x0298, B:80:0x0257, B:76:0x024b, B:59:0x020b, B:54:0x01ec, B:49:0x01da, B:44:0x01c8, B:39:0x01b2, B:34:0x01a0, B:29:0x0181), top: B:156:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:140:0x035f A[Catch: all -> 0x00f7, TryCatch #0 {all -> 0x00f7, blocks: (B:3:0x0014, B:4:0x00da, B:6:0x00e0, B:8:0x00ee, B:11:0x00fa, B:13:0x0104, B:14:0x010c, B:16:0x0116, B:17:0x011e, B:19:0x0128, B:20:0x0130, B:22:0x0142, B:24:0x0155, B:26:0x0174, B:30:0x018b, B:35:0x01a7, B:40:0x01bd, B:45:0x01cf, B:50:0x01e1, B:55:0x01f3, B:60:0x0217, B:65:0x0227, B:67:0x0233, B:73:0x0243, B:77:0x024f, B:81:0x025b, B:82:0x0263, B:84:0x0269, B:86:0x0271, B:88:0x0279, B:96:0x0290, B:100:0x02a0, B:104:0x02ac, B:108:0x02b8, B:112:0x02c4, B:113:0x02cc, B:115:0x02d2, B:120:0x02e0, B:124:0x02f1, B:128:0x02fd, B:129:0x0304, B:132:0x031b, B:134:0x0329, B:136:0x0337, B:138:0x0345, B:140:0x035f, B:141:0x0369, B:142:0x036e, B:143:0x036f, B:144:0x0374, B:145:0x0375, B:146:0x037a, B:147:0x037b, B:148:0x0380, B:149:0x0381, B:150:0x0386, B:127:0x02f9, B:123:0x02e8, B:111:0x02c0, B:107:0x02b4, B:103:0x02a8, B:99:0x0298, B:80:0x0257, B:76:0x024b, B:59:0x020b, B:54:0x01ec, B:49:0x01da, B:44:0x01c8, B:39:0x01b2, B:34:0x01a0, B:29:0x0181), top: B:156:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:141:0x0369 A[Catch: all -> 0x00f7, TryCatch #0 {all -> 0x00f7, blocks: (B:3:0x0014, B:4:0x00da, B:6:0x00e0, B:8:0x00ee, B:11:0x00fa, B:13:0x0104, B:14:0x010c, B:16:0x0116, B:17:0x011e, B:19:0x0128, B:20:0x0130, B:22:0x0142, B:24:0x0155, B:26:0x0174, B:30:0x018b, B:35:0x01a7, B:40:0x01bd, B:45:0x01cf, B:50:0x01e1, B:55:0x01f3, B:60:0x0217, B:65:0x0227, B:67:0x0233, B:73:0x0243, B:77:0x024f, B:81:0x025b, B:82:0x0263, B:84:0x0269, B:86:0x0271, B:88:0x0279, B:96:0x0290, B:100:0x02a0, B:104:0x02ac, B:108:0x02b8, B:112:0x02c4, B:113:0x02cc, B:115:0x02d2, B:120:0x02e0, B:124:0x02f1, B:128:0x02fd, B:129:0x0304, B:132:0x031b, B:134:0x0329, B:136:0x0337, B:138:0x0345, B:140:0x035f, B:141:0x0369, B:142:0x036e, B:143:0x036f, B:144:0x0374, B:145:0x0375, B:146:0x037a, B:147:0x037b, B:148:0x0380, B:149:0x0381, B:150:0x0386, B:127:0x02f9, B:123:0x02e8, B:111:0x02c0, B:107:0x02b4, B:103:0x02a8, B:99:0x0298, B:80:0x0257, B:76:0x024b, B:59:0x020b, B:54:0x01ec, B:49:0x01da, B:44:0x01c8, B:39:0x01b2, B:34:0x01a0, B:29:0x0181), top: B:156:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:143:0x036f A[Catch: all -> 0x00f7, TryCatch #0 {all -> 0x00f7, blocks: (B:3:0x0014, B:4:0x00da, B:6:0x00e0, B:8:0x00ee, B:11:0x00fa, B:13:0x0104, B:14:0x010c, B:16:0x0116, B:17:0x011e, B:19:0x0128, B:20:0x0130, B:22:0x0142, B:24:0x0155, B:26:0x0174, B:30:0x018b, B:35:0x01a7, B:40:0x01bd, B:45:0x01cf, B:50:0x01e1, B:55:0x01f3, B:60:0x0217, B:65:0x0227, B:67:0x0233, B:73:0x0243, B:77:0x024f, B:81:0x025b, B:82:0x0263, B:84:0x0269, B:86:0x0271, B:88:0x0279, B:96:0x0290, B:100:0x02a0, B:104:0x02ac, B:108:0x02b8, B:112:0x02c4, B:113:0x02cc, B:115:0x02d2, B:120:0x02e0, B:124:0x02f1, B:128:0x02fd, B:129:0x0304, B:132:0x031b, B:134:0x0329, B:136:0x0337, B:138:0x0345, B:140:0x035f, B:141:0x0369, B:142:0x036e, B:143:0x036f, B:144:0x0374, B:145:0x0375, B:146:0x037a, B:147:0x037b, B:148:0x0380, B:149:0x0381, B:150:0x0386, B:127:0x02f9, B:123:0x02e8, B:111:0x02c0, B:107:0x02b4, B:103:0x02a8, B:99:0x0298, B:80:0x0257, B:76:0x024b, B:59:0x020b, B:54:0x01ec, B:49:0x01da, B:44:0x01c8, B:39:0x01b2, B:34:0x01a0, B:29:0x0181), top: B:156:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:145:0x0375 A[Catch: all -> 0x00f7, TryCatch #0 {all -> 0x00f7, blocks: (B:3:0x0014, B:4:0x00da, B:6:0x00e0, B:8:0x00ee, B:11:0x00fa, B:13:0x0104, B:14:0x010c, B:16:0x0116, B:17:0x011e, B:19:0x0128, B:20:0x0130, B:22:0x0142, B:24:0x0155, B:26:0x0174, B:30:0x018b, B:35:0x01a7, B:40:0x01bd, B:45:0x01cf, B:50:0x01e1, B:55:0x01f3, B:60:0x0217, B:65:0x0227, B:67:0x0233, B:73:0x0243, B:77:0x024f, B:81:0x025b, B:82:0x0263, B:84:0x0269, B:86:0x0271, B:88:0x0279, B:96:0x0290, B:100:0x02a0, B:104:0x02ac, B:108:0x02b8, B:112:0x02c4, B:113:0x02cc, B:115:0x02d2, B:120:0x02e0, B:124:0x02f1, B:128:0x02fd, B:129:0x0304, B:132:0x031b, B:134:0x0329, B:136:0x0337, B:138:0x0345, B:140:0x035f, B:141:0x0369, B:142:0x036e, B:143:0x036f, B:144:0x0374, B:145:0x0375, B:146:0x037a, B:147:0x037b, B:148:0x0380, B:149:0x0381, B:150:0x0386, B:127:0x02f9, B:123:0x02e8, B:111:0x02c0, B:107:0x02b4, B:103:0x02a8, B:99:0x0298, B:80:0x0257, B:76:0x024b, B:59:0x020b, B:54:0x01ec, B:49:0x01da, B:44:0x01c8, B:39:0x01b2, B:34:0x01a0, B:29:0x0181), top: B:156:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:147:0x037b A[Catch: all -> 0x00f7, TryCatch #0 {all -> 0x00f7, blocks: (B:3:0x0014, B:4:0x00da, B:6:0x00e0, B:8:0x00ee, B:11:0x00fa, B:13:0x0104, B:14:0x010c, B:16:0x0116, B:17:0x011e, B:19:0x0128, B:20:0x0130, B:22:0x0142, B:24:0x0155, B:26:0x0174, B:30:0x018b, B:35:0x01a7, B:40:0x01bd, B:45:0x01cf, B:50:0x01e1, B:55:0x01f3, B:60:0x0217, B:65:0x0227, B:67:0x0233, B:73:0x0243, B:77:0x024f, B:81:0x025b, B:82:0x0263, B:84:0x0269, B:86:0x0271, B:88:0x0279, B:96:0x0290, B:100:0x02a0, B:104:0x02ac, B:108:0x02b8, B:112:0x02c4, B:113:0x02cc, B:115:0x02d2, B:120:0x02e0, B:124:0x02f1, B:128:0x02fd, B:129:0x0304, B:132:0x031b, B:134:0x0329, B:136:0x0337, B:138:0x0345, B:140:0x035f, B:141:0x0369, B:142:0x036e, B:143:0x036f, B:144:0x0374, B:145:0x0375, B:146:0x037a, B:147:0x037b, B:148:0x0380, B:149:0x0381, B:150:0x0386, B:127:0x02f9, B:123:0x02e8, B:111:0x02c0, B:107:0x02b4, B:103:0x02a8, B:99:0x0298, B:80:0x0257, B:76:0x024b, B:59:0x020b, B:54:0x01ec, B:49:0x01da, B:44:0x01c8, B:39:0x01b2, B:34:0x01a0, B:29:0x0181), top: B:156:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:149:0x0381 A[Catch: all -> 0x00f7, TryCatch #0 {all -> 0x00f7, blocks: (B:3:0x0014, B:4:0x00da, B:6:0x00e0, B:8:0x00ee, B:11:0x00fa, B:13:0x0104, B:14:0x010c, B:16:0x0116, B:17:0x011e, B:19:0x0128, B:20:0x0130, B:22:0x0142, B:24:0x0155, B:26:0x0174, B:30:0x018b, B:35:0x01a7, B:40:0x01bd, B:45:0x01cf, B:50:0x01e1, B:55:0x01f3, B:60:0x0217, B:65:0x0227, B:67:0x0233, B:73:0x0243, B:77:0x024f, B:81:0x025b, B:82:0x0263, B:84:0x0269, B:86:0x0271, B:88:0x0279, B:96:0x0290, B:100:0x02a0, B:104:0x02ac, B:108:0x02b8, B:112:0x02c4, B:113:0x02cc, B:115:0x02d2, B:120:0x02e0, B:124:0x02f1, B:128:0x02fd, B:129:0x0304, B:132:0x031b, B:134:0x0329, B:136:0x0337, B:138:0x0345, B:140:0x035f, B:141:0x0369, B:142:0x036e, B:143:0x036f, B:144:0x0374, B:145:0x0375, B:146:0x037a, B:147:0x037b, B:148:0x0380, B:149:0x0381, B:150:0x0386, B:127:0x02f9, B:123:0x02e8, B:111:0x02c0, B:107:0x02b4, B:103:0x02a8, B:99:0x0298, B:80:0x0257, B:76:0x024b, B:59:0x020b, B:54:0x01ec, B:49:0x01da, B:44:0x01c8, B:39:0x01b2, B:34:0x01a0, B:29:0x0181), top: B:156:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x0269 A[Catch: all -> 0x00f7, TryCatch #0 {all -> 0x00f7, blocks: (B:3:0x0014, B:4:0x00da, B:6:0x00e0, B:8:0x00ee, B:11:0x00fa, B:13:0x0104, B:14:0x010c, B:16:0x0116, B:17:0x011e, B:19:0x0128, B:20:0x0130, B:22:0x0142, B:24:0x0155, B:26:0x0174, B:30:0x018b, B:35:0x01a7, B:40:0x01bd, B:45:0x01cf, B:50:0x01e1, B:55:0x01f3, B:60:0x0217, B:65:0x0227, B:67:0x0233, B:73:0x0243, B:77:0x024f, B:81:0x025b, B:82:0x0263, B:84:0x0269, B:86:0x0271, B:88:0x0279, B:96:0x0290, B:100:0x02a0, B:104:0x02ac, B:108:0x02b8, B:112:0x02c4, B:113:0x02cc, B:115:0x02d2, B:120:0x02e0, B:124:0x02f1, B:128:0x02fd, B:129:0x0304, B:132:0x031b, B:134:0x0329, B:136:0x0337, B:138:0x0345, B:140:0x035f, B:141:0x0369, B:142:0x036e, B:143:0x036f, B:144:0x0374, B:145:0x0375, B:146:0x037a, B:147:0x037b, B:148:0x0380, B:149:0x0381, B:150:0x0386, B:127:0x02f9, B:123:0x02e8, B:111:0x02c0, B:107:0x02b4, B:103:0x02a8, B:99:0x0298, B:80:0x0257, B:76:0x024b, B:59:0x020b, B:54:0x01ec, B:49:0x01da, B:44:0x01c8, B:39:0x01b2, B:34:0x01a0, B:29:0x0181), top: B:156:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x0271 A[Catch: all -> 0x00f7, TryCatch #0 {all -> 0x00f7, blocks: (B:3:0x0014, B:4:0x00da, B:6:0x00e0, B:8:0x00ee, B:11:0x00fa, B:13:0x0104, B:14:0x010c, B:16:0x0116, B:17:0x011e, B:19:0x0128, B:20:0x0130, B:22:0x0142, B:24:0x0155, B:26:0x0174, B:30:0x018b, B:35:0x01a7, B:40:0x01bd, B:45:0x01cf, B:50:0x01e1, B:55:0x01f3, B:60:0x0217, B:65:0x0227, B:67:0x0233, B:73:0x0243, B:77:0x024f, B:81:0x025b, B:82:0x0263, B:84:0x0269, B:86:0x0271, B:88:0x0279, B:96:0x0290, B:100:0x02a0, B:104:0x02ac, B:108:0x02b8, B:112:0x02c4, B:113:0x02cc, B:115:0x02d2, B:120:0x02e0, B:124:0x02f1, B:128:0x02fd, B:129:0x0304, B:132:0x031b, B:134:0x0329, B:136:0x0337, B:138:0x0345, B:140:0x035f, B:141:0x0369, B:142:0x036e, B:143:0x036f, B:144:0x0374, B:145:0x0375, B:146:0x037a, B:147:0x037b, B:148:0x0380, B:149:0x0381, B:150:0x0386, B:127:0x02f9, B:123:0x02e8, B:111:0x02c0, B:107:0x02b4, B:103:0x02a8, B:99:0x0298, B:80:0x0257, B:76:0x024b, B:59:0x020b, B:54:0x01ec, B:49:0x01da, B:44:0x01c8, B:39:0x01b2, B:34:0x01a0, B:29:0x0181), top: B:156:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x0279 A[Catch: all -> 0x00f7, TryCatch #0 {all -> 0x00f7, blocks: (B:3:0x0014, B:4:0x00da, B:6:0x00e0, B:8:0x00ee, B:11:0x00fa, B:13:0x0104, B:14:0x010c, B:16:0x0116, B:17:0x011e, B:19:0x0128, B:20:0x0130, B:22:0x0142, B:24:0x0155, B:26:0x0174, B:30:0x018b, B:35:0x01a7, B:40:0x01bd, B:45:0x01cf, B:50:0x01e1, B:55:0x01f3, B:60:0x0217, B:65:0x0227, B:67:0x0233, B:73:0x0243, B:77:0x024f, B:81:0x025b, B:82:0x0263, B:84:0x0269, B:86:0x0271, B:88:0x0279, B:96:0x0290, B:100:0x02a0, B:104:0x02ac, B:108:0x02b8, B:112:0x02c4, B:113:0x02cc, B:115:0x02d2, B:120:0x02e0, B:124:0x02f1, B:128:0x02fd, B:129:0x0304, B:132:0x031b, B:134:0x0329, B:136:0x0337, B:138:0x0345, B:140:0x035f, B:141:0x0369, B:142:0x036e, B:143:0x036f, B:144:0x0374, B:145:0x0375, B:146:0x037a, B:147:0x037b, B:148:0x0380, B:149:0x0381, B:150:0x0386, B:127:0x02f9, B:123:0x02e8, B:111:0x02c0, B:107:0x02b4, B:103:0x02a8, B:99:0x0298, B:80:0x0257, B:76:0x024b, B:59:0x020b, B:54:0x01ec, B:49:0x01da, B:44:0x01c8, B:39:0x01b2, B:34:0x01a0, B:29:0x0181), top: B:156:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x0281  */
    /* JADX WARN: Code duplicated, block: B:91:0x0282  */
    /* JADX WARN: Code duplicated, block: B:95:0x028d  */
    /* JADX WARN: Code duplicated, block: B:98:0x0296  */
    /* JADX WARN: Code duplicated, block: B:99:0x0298 A[Catch: all -> 0x00f7, TryCatch #0 {all -> 0x00f7, blocks: (B:3:0x0014, B:4:0x00da, B:6:0x00e0, B:8:0x00ee, B:11:0x00fa, B:13:0x0104, B:14:0x010c, B:16:0x0116, B:17:0x011e, B:19:0x0128, B:20:0x0130, B:22:0x0142, B:24:0x0155, B:26:0x0174, B:30:0x018b, B:35:0x01a7, B:40:0x01bd, B:45:0x01cf, B:50:0x01e1, B:55:0x01f3, B:60:0x0217, B:65:0x0227, B:67:0x0233, B:73:0x0243, B:77:0x024f, B:81:0x025b, B:82:0x0263, B:84:0x0269, B:86:0x0271, B:88:0x0279, B:96:0x0290, B:100:0x02a0, B:104:0x02ac, B:108:0x02b8, B:112:0x02c4, B:113:0x02cc, B:115:0x02d2, B:120:0x02e0, B:124:0x02f1, B:128:0x02fd, B:129:0x0304, B:132:0x031b, B:134:0x0329, B:136:0x0337, B:138:0x0345, B:140:0x035f, B:141:0x0369, B:142:0x036e, B:143:0x036f, B:144:0x0374, B:145:0x0375, B:146:0x037a, B:147:0x037b, B:148:0x0380, B:149:0x0381, B:150:0x0386, B:127:0x02f9, B:123:0x02e8, B:111:0x02c0, B:107:0x02b4, B:103:0x02a8, B:99:0x0298, B:80:0x0257, B:76:0x024b, B:59:0x020b, B:54:0x01ec, B:49:0x01da, B:44:0x01c8, B:39:0x01b2, B:34:0x01a0, B:29:0x0181), top: B:156:0x0014 }] */
    private final Object b(Object obj) throws Exception {
        h8h h8hVar;
        int i;
        fht fhtVar;
        int i2;
        int i3;
        int i4;
        eht ehtVar;
        int i5;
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
        long j = this.c;
        ab5 ab5Var = this.d;
        ofu ofuVar = (ofu) obj;
        ofuVar.getClass();
        ufu ufuVarI1 = ofuVar.i1("SELECT * FROM table_reviews WHERE canonical_id = ? ");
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
            qjj qjjVar = new qjj((Object) null);
            qjj qjjVar2 = new qjj((Object) null);
            qjj qjjVar3 = new qjj((Object) null);
            qjj qjjVar4 = new qjj((Object) null);
            qjj qjjVar5 = new qjj((Object) null);
            qjj qjjVar6 = new qjj((Object) null);
            while (ufuVarI1.g1()) {
                iG5 = iG5;
                iG6 = iG6;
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
            }
            int i6 = iG5;
            int i7 = iG6;
            ufuVarI1.reset();
            ab5Var.o(ofuVar, qjjVar);
            ab5Var.n(ofuVar, qjjVar2);
            ab5Var.p(ofuVar, qjjVar3);
            ab5Var.q(ofuVar, qjjVar4);
            ab5Var.r(ofuVar, qjjVar5);
            ab5Var.m(ofuVar, qjjVar6);
            if (ufuVarI1.g1()) {
                long j7 = ufuVarI1.getLong(iG);
                Long lValueOf2 = ufuVarI1.isNull(iG2) ? null : Long.valueOf(ufuVarI1.getLong(iG2));
                long j8 = ufuVarI1.getLong(iG3);
                String strQ4 = ufuVarI1.Q0(iG4);
                String strQ5 = ufuVarI1.isNull(i6) ? null : ufuVarI1.Q0(i6);
                Long lValueOf3 = ufuVarI1.isNull(i7) ? null : Long.valueOf(ufuVarI1.getLong(i7));
                String strQ6 = ufuVarI1.isNull(iG7) ? null : ufuVarI1.Q0(iG7);
                String strQ7 = ufuVarI1.isNull(iG8) ? null : ufuVarI1.Q0(iG8);
                String strQ8 = ufuVarI1.isNull(iG9) ? null : ufuVarI1.Q0(iG9);
                String strQ9 = ufuVarI1.Q0(iG10);
                int i8 = (int) ufuVarI1.getLong(iG11);
                Integer numValueOf2 = ufuVarI1.isNull(iG12) ? null : Integer.valueOf((int) ufuVarI1.getLong(iG12));
                boolean z = ((int) ufuVarI1.getLong(iG13)) != 0;
                String strQ10 = ufuVarI1.Q0(iG14);
                if (ufuVarI1.isNull(iG15)) {
                    i = iG16;
                    if (ufuVarI1.isNull(i)) {
                        fhtVar = null;
                    }
                    if (ufuVarI1.isNull(iG17)) {
                        i2 = iG18;
                        if (ufuVarI1.isNull(i2)) {
                            i3 = iG19;
                            if (ufuVarI1.isNull(i3)) {
                                i4 = iG20;
                                if (!ufuVarI1.isNull(i4)) {
                                    ehtVar = null;
                                }
                                if (ufuVarI1.isNull(iG21)) {
                                    i5 = iG22;
                                    if (!ufuVarI1.isNull(i5)) {
                                        ghtVar = null;
                                    }
                                    hhtVar = new hht(j7, lValueOf2, j8, strQ4, strQ5, lValueOf3, strQ6, strQ7, strQ8, strQ9, i8, numValueOf2, z, strQ10, fhtVar, ehtVar, ghtVar);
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
                                    h8hVar = new h8h(hhtVar, list, list2, list3, list4, hqtVar, (List) objC5);
                                } else {
                                    i5 = iG22;
                                }
                                if (ufuVarI1.isNull(iG21)) {
                                    numValueOf = null;
                                } else {
                                    numValueOf = Integer.valueOf((int) ufuVarI1.getLong(iG21));
                                }
                                if (ufuVarI1.isNull(i5)) {
                                    strQ0 = null;
                                } else {
                                    strQ0 = ufuVarI1.Q0(i5);
                                }
                                ghtVar = new ght(numValueOf, strQ0);
                                hhtVar = new hht(j7, lValueOf2, j8, strQ4, strQ5, lValueOf3, strQ6, strQ7, strQ8, strQ9, i8, numValueOf2, z, strQ10, fhtVar, ehtVar, ghtVar);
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
                                h8hVar = new h8h(hhtVar, list, list2, list3, list4, hqtVar, (List) objC5);
                            }
                            if (ufuVarI1.isNull(iG17)) {
                                lValueOf = null;
                            } else {
                                lValueOf = Long.valueOf(ufuVarI1.getLong(iG17));
                            }
                            if (ufuVarI1.isNull(i2)) {
                                strQ1 = null;
                            } else {
                                strQ1 = ufuVarI1.Q0(i2);
                            }
                            if (ufuVarI1.isNull(i3)) {
                                strQ2 = null;
                            } else {
                                strQ2 = ufuVarI1.Q0(i3);
                            }
                            if (ufuVarI1.isNull(i4)) {
                                strQ3 = null;
                            } else {
                                strQ3 = ufuVarI1.Q0(i4);
                            }
                            ehtVar = new eht(lValueOf, strQ1, strQ2, strQ3);
                            if (ufuVarI1.isNull(iG21)) {
                                i5 = iG22;
                                if (!ufuVarI1.isNull(i5)) {
                                    ghtVar = null;
                                }
                                hhtVar = new hht(j7, lValueOf2, j8, strQ4, strQ5, lValueOf3, strQ6, strQ7, strQ8, strQ9, i8, numValueOf2, z, strQ10, fhtVar, ehtVar, ghtVar);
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
                                h8hVar = new h8h(hhtVar, list, list2, list3, list4, hqtVar, (List) objC5);
                            } else {
                                i5 = iG22;
                            }
                            if (ufuVarI1.isNull(iG21)) {
                                numValueOf = null;
                            } else {
                                numValueOf = Integer.valueOf((int) ufuVarI1.getLong(iG21));
                            }
                            if (ufuVarI1.isNull(i5)) {
                                strQ0 = null;
                            } else {
                                strQ0 = ufuVarI1.Q0(i5);
                            }
                            ghtVar = new ght(numValueOf, strQ0);
                            hhtVar = new hht(j7, lValueOf2, j8, strQ4, strQ5, lValueOf3, strQ6, strQ7, strQ8, strQ9, i8, numValueOf2, z, strQ10, fhtVar, ehtVar, ghtVar);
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
                            h8hVar = new h8h(hhtVar, list, list2, list3, list4, hqtVar, (List) objC5);
                        }
                        i4 = iG20;
                        if (ufuVarI1.isNull(iG17)) {
                            lValueOf = null;
                        } else {
                            lValueOf = Long.valueOf(ufuVarI1.getLong(iG17));
                        }
                        if (ufuVarI1.isNull(i2)) {
                            strQ1 = null;
                        } else {
                            strQ1 = ufuVarI1.Q0(i2);
                        }
                        if (ufuVarI1.isNull(i3)) {
                            strQ2 = null;
                        } else {
                            strQ2 = ufuVarI1.Q0(i3);
                        }
                        if (ufuVarI1.isNull(i4)) {
                            strQ3 = null;
                        } else {
                            strQ3 = ufuVarI1.Q0(i4);
                        }
                        ehtVar = new eht(lValueOf, strQ1, strQ2, strQ3);
                        if (ufuVarI1.isNull(iG21)) {
                            i5 = iG22;
                            if (!ufuVarI1.isNull(i5)) {
                                ghtVar = null;
                            }
                            hhtVar = new hht(j7, lValueOf2, j8, strQ4, strQ5, lValueOf3, strQ6, strQ7, strQ8, strQ9, i8, numValueOf2, z, strQ10, fhtVar, ehtVar, ghtVar);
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
                            h8hVar = new h8h(hhtVar, list, list2, list3, list4, hqtVar, (List) objC5);
                        } else {
                            i5 = iG22;
                        }
                        if (ufuVarI1.isNull(iG21)) {
                            numValueOf = null;
                        } else {
                            numValueOf = Integer.valueOf((int) ufuVarI1.getLong(iG21));
                        }
                        if (ufuVarI1.isNull(i5)) {
                            strQ0 = null;
                        } else {
                            strQ0 = ufuVarI1.Q0(i5);
                        }
                        ghtVar = new ght(numValueOf, strQ0);
                        hhtVar = new hht(j7, lValueOf2, j8, strQ4, strQ5, lValueOf3, strQ6, strQ7, strQ8, strQ9, i8, numValueOf2, z, strQ10, fhtVar, ehtVar, ghtVar);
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
                        h8hVar = new h8h(hhtVar, list, list2, list3, list4, hqtVar, (List) objC5);
                    } else {
                        i2 = iG18;
                    }
                    i3 = iG19;
                    i4 = iG20;
                    if (ufuVarI1.isNull(iG17)) {
                        lValueOf = null;
                    } else {
                        lValueOf = Long.valueOf(ufuVarI1.getLong(iG17));
                    }
                    if (ufuVarI1.isNull(i2)) {
                        strQ1 = null;
                    } else {
                        strQ1 = ufuVarI1.Q0(i2);
                    }
                    if (ufuVarI1.isNull(i3)) {
                        strQ2 = null;
                    } else {
                        strQ2 = ufuVarI1.Q0(i3);
                    }
                    if (ufuVarI1.isNull(i4)) {
                        strQ3 = null;
                    } else {
                        strQ3 = ufuVarI1.Q0(i4);
                    }
                    ehtVar = new eht(lValueOf, strQ1, strQ2, strQ3);
                    if (ufuVarI1.isNull(iG21)) {
                        i5 = iG22;
                        if (!ufuVarI1.isNull(i5)) {
                            ghtVar = null;
                        }
                        hhtVar = new hht(j7, lValueOf2, j8, strQ4, strQ5, lValueOf3, strQ6, strQ7, strQ8, strQ9, i8, numValueOf2, z, strQ10, fhtVar, ehtVar, ghtVar);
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
                        h8hVar = new h8h(hhtVar, list, list2, list3, list4, hqtVar, (List) objC5);
                    } else {
                        i5 = iG22;
                    }
                    if (ufuVarI1.isNull(iG21)) {
                        numValueOf = null;
                    } else {
                        numValueOf = Integer.valueOf((int) ufuVarI1.getLong(iG21));
                    }
                    if (ufuVarI1.isNull(i5)) {
                        strQ0 = null;
                    } else {
                        strQ0 = ufuVarI1.Q0(i5);
                    }
                    ghtVar = new ght(numValueOf, strQ0);
                    hhtVar = new hht(j7, lValueOf2, j8, strQ4, strQ5, lValueOf3, strQ6, strQ7, strQ8, strQ9, i8, numValueOf2, z, strQ10, fhtVar, ehtVar, ghtVar);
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
                    h8hVar = new h8h(hhtVar, list, list2, list3, list4, hqtVar, (List) objC5);
                } else {
                    i = iG16;
                }
                fhtVar = new fht(ufuVarI1.isNull(iG15) ? null : ufuVarI1.Q0(iG15), ufuVarI1.isNull(i) ? null : ufuVarI1.Q0(i));
                if (ufuVarI1.isNull(iG17)) {
                    i2 = iG18;
                    if (ufuVarI1.isNull(i2)) {
                        i3 = iG19;
                        if (ufuVarI1.isNull(i3)) {
                            i4 = iG20;
                            if (!ufuVarI1.isNull(i4)) {
                                ehtVar = null;
                            }
                            if (ufuVarI1.isNull(iG21)) {
                                i5 = iG22;
                                if (!ufuVarI1.isNull(i5)) {
                                    ghtVar = null;
                                }
                                hhtVar = new hht(j7, lValueOf2, j8, strQ4, strQ5, lValueOf3, strQ6, strQ7, strQ8, strQ9, i8, numValueOf2, z, strQ10, fhtVar, ehtVar, ghtVar);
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
                                h8hVar = new h8h(hhtVar, list, list2, list3, list4, hqtVar, (List) objC5);
                            } else {
                                i5 = iG22;
                            }
                            if (ufuVarI1.isNull(iG21)) {
                                numValueOf = null;
                            } else {
                                numValueOf = Integer.valueOf((int) ufuVarI1.getLong(iG21));
                            }
                            if (ufuVarI1.isNull(i5)) {
                                strQ0 = null;
                            } else {
                                strQ0 = ufuVarI1.Q0(i5);
                            }
                            ghtVar = new ght(numValueOf, strQ0);
                            hhtVar = new hht(j7, lValueOf2, j8, strQ4, strQ5, lValueOf3, strQ6, strQ7, strQ8, strQ9, i8, numValueOf2, z, strQ10, fhtVar, ehtVar, ghtVar);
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
                            h8hVar = new h8h(hhtVar, list, list2, list3, list4, hqtVar, (List) objC5);
                        }
                        if (ufuVarI1.isNull(iG17)) {
                            lValueOf = null;
                        } else {
                            lValueOf = Long.valueOf(ufuVarI1.getLong(iG17));
                        }
                        if (ufuVarI1.isNull(i2)) {
                            strQ1 = null;
                        } else {
                            strQ1 = ufuVarI1.Q0(i2);
                        }
                        if (ufuVarI1.isNull(i3)) {
                            strQ2 = null;
                        } else {
                            strQ2 = ufuVarI1.Q0(i3);
                        }
                        if (ufuVarI1.isNull(i4)) {
                            strQ3 = null;
                        } else {
                            strQ3 = ufuVarI1.Q0(i4);
                        }
                        ehtVar = new eht(lValueOf, strQ1, strQ2, strQ3);
                        if (ufuVarI1.isNull(iG21)) {
                            i5 = iG22;
                            if (!ufuVarI1.isNull(i5)) {
                                ghtVar = null;
                            }
                            hhtVar = new hht(j7, lValueOf2, j8, strQ4, strQ5, lValueOf3, strQ6, strQ7, strQ8, strQ9, i8, numValueOf2, z, strQ10, fhtVar, ehtVar, ghtVar);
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
                            h8hVar = new h8h(hhtVar, list, list2, list3, list4, hqtVar, (List) objC5);
                        } else {
                            i5 = iG22;
                        }
                        if (ufuVarI1.isNull(iG21)) {
                            numValueOf = null;
                        } else {
                            numValueOf = Integer.valueOf((int) ufuVarI1.getLong(iG21));
                        }
                        if (ufuVarI1.isNull(i5)) {
                            strQ0 = null;
                        } else {
                            strQ0 = ufuVarI1.Q0(i5);
                        }
                        ghtVar = new ght(numValueOf, strQ0);
                        hhtVar = new hht(j7, lValueOf2, j8, strQ4, strQ5, lValueOf3, strQ6, strQ7, strQ8, strQ9, i8, numValueOf2, z, strQ10, fhtVar, ehtVar, ghtVar);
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
                        h8hVar = new h8h(hhtVar, list, list2, list3, list4, hqtVar, (List) objC5);
                    }
                    i4 = iG20;
                    if (ufuVarI1.isNull(iG17)) {
                        lValueOf = null;
                    } else {
                        lValueOf = Long.valueOf(ufuVarI1.getLong(iG17));
                    }
                    if (ufuVarI1.isNull(i2)) {
                        strQ1 = null;
                    } else {
                        strQ1 = ufuVarI1.Q0(i2);
                    }
                    if (ufuVarI1.isNull(i3)) {
                        strQ2 = null;
                    } else {
                        strQ2 = ufuVarI1.Q0(i3);
                    }
                    if (ufuVarI1.isNull(i4)) {
                        strQ3 = null;
                    } else {
                        strQ3 = ufuVarI1.Q0(i4);
                    }
                    ehtVar = new eht(lValueOf, strQ1, strQ2, strQ3);
                    if (ufuVarI1.isNull(iG21)) {
                        i5 = iG22;
                        if (!ufuVarI1.isNull(i5)) {
                            ghtVar = null;
                        }
                        hhtVar = new hht(j7, lValueOf2, j8, strQ4, strQ5, lValueOf3, strQ6, strQ7, strQ8, strQ9, i8, numValueOf2, z, strQ10, fhtVar, ehtVar, ghtVar);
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
                        h8hVar = new h8h(hhtVar, list, list2, list3, list4, hqtVar, (List) objC5);
                    } else {
                        i5 = iG22;
                    }
                    if (ufuVarI1.isNull(iG21)) {
                        numValueOf = null;
                    } else {
                        numValueOf = Integer.valueOf((int) ufuVarI1.getLong(iG21));
                    }
                    if (ufuVarI1.isNull(i5)) {
                        strQ0 = null;
                    } else {
                        strQ0 = ufuVarI1.Q0(i5);
                    }
                    ghtVar = new ght(numValueOf, strQ0);
                    hhtVar = new hht(j7, lValueOf2, j8, strQ4, strQ5, lValueOf3, strQ6, strQ7, strQ8, strQ9, i8, numValueOf2, z, strQ10, fhtVar, ehtVar, ghtVar);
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
                    h8hVar = new h8h(hhtVar, list, list2, list3, list4, hqtVar, (List) objC5);
                } else {
                    i2 = iG18;
                }
                i3 = iG19;
                i4 = iG20;
                if (ufuVarI1.isNull(iG17)) {
                    lValueOf = null;
                } else {
                    lValueOf = Long.valueOf(ufuVarI1.getLong(iG17));
                }
                if (ufuVarI1.isNull(i2)) {
                    strQ1 = null;
                } else {
                    strQ1 = ufuVarI1.Q0(i2);
                }
                if (ufuVarI1.isNull(i3)) {
                    strQ2 = null;
                } else {
                    strQ2 = ufuVarI1.Q0(i3);
                }
                if (ufuVarI1.isNull(i4)) {
                    strQ3 = null;
                } else {
                    strQ3 = ufuVarI1.Q0(i4);
                }
                ehtVar = new eht(lValueOf, strQ1, strQ2, strQ3);
                if (ufuVarI1.isNull(iG21)) {
                    i5 = iG22;
                    if (!ufuVarI1.isNull(i5)) {
                        ghtVar = null;
                    }
                    hhtVar = new hht(j7, lValueOf2, j8, strQ4, strQ5, lValueOf3, strQ6, strQ7, strQ8, strQ9, i8, numValueOf2, z, strQ10, fhtVar, ehtVar, ghtVar);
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
                    h8hVar = new h8h(hhtVar, list, list2, list3, list4, hqtVar, (List) objC5);
                } else {
                    i5 = iG22;
                }
                if (ufuVarI1.isNull(iG21)) {
                    numValueOf = null;
                } else {
                    numValueOf = Integer.valueOf((int) ufuVarI1.getLong(iG21));
                }
                if (ufuVarI1.isNull(i5)) {
                    strQ0 = null;
                } else {
                    strQ0 = ufuVarI1.Q0(i5);
                }
                ghtVar = new ght(numValueOf, strQ0);
                hhtVar = new hht(j7, lValueOf2, j8, strQ4, strQ5, lValueOf3, strQ6, strQ7, strQ8, strQ9, i8, numValueOf2, z, strQ10, fhtVar, ehtVar, ghtVar);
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
                h8hVar = new h8h(hhtVar, list, list2, list3, list4, hqtVar, (List) objC5);
            } else {
                h8hVar = null;
            }
            ufuVarI1.close();
            return h8hVar;
        } catch (Throwable th) {
            ufuVarI1.close();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:101:0x02b0 A[Catch: all -> 0x0115, TryCatch #1 {all -> 0x0115, blocks: (B:5:0x004d, B:6:0x00f7, B:8:0x00fd, B:10:0x010a, B:14:0x011a, B:16:0x0124, B:17:0x012c, B:19:0x0136, B:20:0x013e, B:22:0x0148, B:23:0x0150, B:25:0x0162, B:27:0x016f, B:29:0x0192, B:33:0x01a9, B:37:0x01c0, B:42:0x01d6, B:47:0x01e8, B:52:0x01fa, B:57:0x020c, B:62:0x0230, B:67:0x023f, B:69:0x024b, B:75:0x025b, B:79:0x0267, B:83:0x0273, B:84:0x027b, B:86:0x0281, B:88:0x0289, B:90:0x0291, B:98:0x02a8, B:102:0x02b8, B:106:0x02c4, B:110:0x02d0, B:114:0x02dc, B:115:0x02e4, B:117:0x02ea, B:122:0x02f8, B:126:0x0309, B:130:0x0315, B:131:0x031c, B:133:0x032d, B:135:0x033b, B:137:0x0349, B:139:0x0357, B:141:0x0371, B:142:0x037f, B:143:0x0386, B:144:0x0387, B:145:0x038e, B:146:0x038f, B:147:0x0396, B:148:0x0397, B:149:0x039e, B:150:0x039f, B:151:0x03a6, B:129:0x0311, B:125:0x0300, B:113:0x02d8, B:109:0x02cc, B:105:0x02c0, B:101:0x02b0, B:82:0x026f, B:78:0x0263, B:61:0x0224, B:56:0x0205, B:51:0x01f3, B:46:0x01e1, B:41:0x01cb, B:36:0x01ba, B:32:0x019f), top: B:319:0x004d }] */
    /* JADX WARN: Code duplicated, block: B:104:0x02be  */
    /* JADX WARN: Code duplicated, block: B:105:0x02c0 A[Catch: all -> 0x0115, TryCatch #1 {all -> 0x0115, blocks: (B:5:0x004d, B:6:0x00f7, B:8:0x00fd, B:10:0x010a, B:14:0x011a, B:16:0x0124, B:17:0x012c, B:19:0x0136, B:20:0x013e, B:22:0x0148, B:23:0x0150, B:25:0x0162, B:27:0x016f, B:29:0x0192, B:33:0x01a9, B:37:0x01c0, B:42:0x01d6, B:47:0x01e8, B:52:0x01fa, B:57:0x020c, B:62:0x0230, B:67:0x023f, B:69:0x024b, B:75:0x025b, B:79:0x0267, B:83:0x0273, B:84:0x027b, B:86:0x0281, B:88:0x0289, B:90:0x0291, B:98:0x02a8, B:102:0x02b8, B:106:0x02c4, B:110:0x02d0, B:114:0x02dc, B:115:0x02e4, B:117:0x02ea, B:122:0x02f8, B:126:0x0309, B:130:0x0315, B:131:0x031c, B:133:0x032d, B:135:0x033b, B:137:0x0349, B:139:0x0357, B:141:0x0371, B:142:0x037f, B:143:0x0386, B:144:0x0387, B:145:0x038e, B:146:0x038f, B:147:0x0396, B:148:0x0397, B:149:0x039e, B:150:0x039f, B:151:0x03a6, B:129:0x0311, B:125:0x0300, B:113:0x02d8, B:109:0x02cc, B:105:0x02c0, B:101:0x02b0, B:82:0x026f, B:78:0x0263, B:61:0x0224, B:56:0x0205, B:51:0x01f3, B:46:0x01e1, B:41:0x01cb, B:36:0x01ba, B:32:0x019f), top: B:319:0x004d }] */
    /* JADX WARN: Code duplicated, block: B:108:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:109:0x02cc A[Catch: all -> 0x0115, TryCatch #1 {all -> 0x0115, blocks: (B:5:0x004d, B:6:0x00f7, B:8:0x00fd, B:10:0x010a, B:14:0x011a, B:16:0x0124, B:17:0x012c, B:19:0x0136, B:20:0x013e, B:22:0x0148, B:23:0x0150, B:25:0x0162, B:27:0x016f, B:29:0x0192, B:33:0x01a9, B:37:0x01c0, B:42:0x01d6, B:47:0x01e8, B:52:0x01fa, B:57:0x020c, B:62:0x0230, B:67:0x023f, B:69:0x024b, B:75:0x025b, B:79:0x0267, B:83:0x0273, B:84:0x027b, B:86:0x0281, B:88:0x0289, B:90:0x0291, B:98:0x02a8, B:102:0x02b8, B:106:0x02c4, B:110:0x02d0, B:114:0x02dc, B:115:0x02e4, B:117:0x02ea, B:122:0x02f8, B:126:0x0309, B:130:0x0315, B:131:0x031c, B:133:0x032d, B:135:0x033b, B:137:0x0349, B:139:0x0357, B:141:0x0371, B:142:0x037f, B:143:0x0386, B:144:0x0387, B:145:0x038e, B:146:0x038f, B:147:0x0396, B:148:0x0397, B:149:0x039e, B:150:0x039f, B:151:0x03a6, B:129:0x0311, B:125:0x0300, B:113:0x02d8, B:109:0x02cc, B:105:0x02c0, B:101:0x02b0, B:82:0x026f, B:78:0x0263, B:61:0x0224, B:56:0x0205, B:51:0x01f3, B:46:0x01e1, B:41:0x01cb, B:36:0x01ba, B:32:0x019f), top: B:319:0x004d }] */
    /* JADX WARN: Code duplicated, block: B:112:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:113:0x02d8 A[Catch: all -> 0x0115, TryCatch #1 {all -> 0x0115, blocks: (B:5:0x004d, B:6:0x00f7, B:8:0x00fd, B:10:0x010a, B:14:0x011a, B:16:0x0124, B:17:0x012c, B:19:0x0136, B:20:0x013e, B:22:0x0148, B:23:0x0150, B:25:0x0162, B:27:0x016f, B:29:0x0192, B:33:0x01a9, B:37:0x01c0, B:42:0x01d6, B:47:0x01e8, B:52:0x01fa, B:57:0x020c, B:62:0x0230, B:67:0x023f, B:69:0x024b, B:75:0x025b, B:79:0x0267, B:83:0x0273, B:84:0x027b, B:86:0x0281, B:88:0x0289, B:90:0x0291, B:98:0x02a8, B:102:0x02b8, B:106:0x02c4, B:110:0x02d0, B:114:0x02dc, B:115:0x02e4, B:117:0x02ea, B:122:0x02f8, B:126:0x0309, B:130:0x0315, B:131:0x031c, B:133:0x032d, B:135:0x033b, B:137:0x0349, B:139:0x0357, B:141:0x0371, B:142:0x037f, B:143:0x0386, B:144:0x0387, B:145:0x038e, B:146:0x038f, B:147:0x0396, B:148:0x0397, B:149:0x039e, B:150:0x039f, B:151:0x03a6, B:129:0x0311, B:125:0x0300, B:113:0x02d8, B:109:0x02cc, B:105:0x02c0, B:101:0x02b0, B:82:0x026f, B:78:0x0263, B:61:0x0224, B:56:0x0205, B:51:0x01f3, B:46:0x01e1, B:41:0x01cb, B:36:0x01ba, B:32:0x019f), top: B:319:0x004d }] */
    /* JADX WARN: Code duplicated, block: B:117:0x02ea A[Catch: all -> 0x0115, TryCatch #1 {all -> 0x0115, blocks: (B:5:0x004d, B:6:0x00f7, B:8:0x00fd, B:10:0x010a, B:14:0x011a, B:16:0x0124, B:17:0x012c, B:19:0x0136, B:20:0x013e, B:22:0x0148, B:23:0x0150, B:25:0x0162, B:27:0x016f, B:29:0x0192, B:33:0x01a9, B:37:0x01c0, B:42:0x01d6, B:47:0x01e8, B:52:0x01fa, B:57:0x020c, B:62:0x0230, B:67:0x023f, B:69:0x024b, B:75:0x025b, B:79:0x0267, B:83:0x0273, B:84:0x027b, B:86:0x0281, B:88:0x0289, B:90:0x0291, B:98:0x02a8, B:102:0x02b8, B:106:0x02c4, B:110:0x02d0, B:114:0x02dc, B:115:0x02e4, B:117:0x02ea, B:122:0x02f8, B:126:0x0309, B:130:0x0315, B:131:0x031c, B:133:0x032d, B:135:0x033b, B:137:0x0349, B:139:0x0357, B:141:0x0371, B:142:0x037f, B:143:0x0386, B:144:0x0387, B:145:0x038e, B:146:0x038f, B:147:0x0396, B:148:0x0397, B:149:0x039e, B:150:0x039f, B:151:0x03a6, B:129:0x0311, B:125:0x0300, B:113:0x02d8, B:109:0x02cc, B:105:0x02c0, B:101:0x02b0, B:82:0x026f, B:78:0x0263, B:61:0x0224, B:56:0x0205, B:51:0x01f3, B:46:0x01e1, B:41:0x01cb, B:36:0x01ba, B:32:0x019f), top: B:319:0x004d }] */
    /* JADX WARN: Code duplicated, block: B:119:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:120:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:121:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:124:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:125:0x0300 A[Catch: all -> 0x0115, TryCatch #1 {all -> 0x0115, blocks: (B:5:0x004d, B:6:0x00f7, B:8:0x00fd, B:10:0x010a, B:14:0x011a, B:16:0x0124, B:17:0x012c, B:19:0x0136, B:20:0x013e, B:22:0x0148, B:23:0x0150, B:25:0x0162, B:27:0x016f, B:29:0x0192, B:33:0x01a9, B:37:0x01c0, B:42:0x01d6, B:47:0x01e8, B:52:0x01fa, B:57:0x020c, B:62:0x0230, B:67:0x023f, B:69:0x024b, B:75:0x025b, B:79:0x0267, B:83:0x0273, B:84:0x027b, B:86:0x0281, B:88:0x0289, B:90:0x0291, B:98:0x02a8, B:102:0x02b8, B:106:0x02c4, B:110:0x02d0, B:114:0x02dc, B:115:0x02e4, B:117:0x02ea, B:122:0x02f8, B:126:0x0309, B:130:0x0315, B:131:0x031c, B:133:0x032d, B:135:0x033b, B:137:0x0349, B:139:0x0357, B:141:0x0371, B:142:0x037f, B:143:0x0386, B:144:0x0387, B:145:0x038e, B:146:0x038f, B:147:0x0396, B:148:0x0397, B:149:0x039e, B:150:0x039f, B:151:0x03a6, B:129:0x0311, B:125:0x0300, B:113:0x02d8, B:109:0x02cc, B:105:0x02c0, B:101:0x02b0, B:82:0x026f, B:78:0x0263, B:61:0x0224, B:56:0x0205, B:51:0x01f3, B:46:0x01e1, B:41:0x01cb, B:36:0x01ba, B:32:0x019f), top: B:319:0x004d }] */
    /* JADX WARN: Code duplicated, block: B:128:0x030f  */
    /* JADX WARN: Code duplicated, block: B:129:0x0311 A[Catch: all -> 0x0115, TryCatch #1 {all -> 0x0115, blocks: (B:5:0x004d, B:6:0x00f7, B:8:0x00fd, B:10:0x010a, B:14:0x011a, B:16:0x0124, B:17:0x012c, B:19:0x0136, B:20:0x013e, B:22:0x0148, B:23:0x0150, B:25:0x0162, B:27:0x016f, B:29:0x0192, B:33:0x01a9, B:37:0x01c0, B:42:0x01d6, B:47:0x01e8, B:52:0x01fa, B:57:0x020c, B:62:0x0230, B:67:0x023f, B:69:0x024b, B:75:0x025b, B:79:0x0267, B:83:0x0273, B:84:0x027b, B:86:0x0281, B:88:0x0289, B:90:0x0291, B:98:0x02a8, B:102:0x02b8, B:106:0x02c4, B:110:0x02d0, B:114:0x02dc, B:115:0x02e4, B:117:0x02ea, B:122:0x02f8, B:126:0x0309, B:130:0x0315, B:131:0x031c, B:133:0x032d, B:135:0x033b, B:137:0x0349, B:139:0x0357, B:141:0x0371, B:142:0x037f, B:143:0x0386, B:144:0x0387, B:145:0x038e, B:146:0x038f, B:147:0x0396, B:148:0x0397, B:149:0x039e, B:150:0x039f, B:151:0x03a6, B:129:0x0311, B:125:0x0300, B:113:0x02d8, B:109:0x02cc, B:105:0x02c0, B:101:0x02b0, B:82:0x026f, B:78:0x0263, B:61:0x0224, B:56:0x0205, B:51:0x01f3, B:46:0x01e1, B:41:0x01cb, B:36:0x01ba, B:32:0x019f), top: B:319:0x004d }] */
    /* JADX WARN: Code duplicated, block: B:133:0x032d A[Catch: all -> 0x0115, TryCatch #1 {all -> 0x0115, blocks: (B:5:0x004d, B:6:0x00f7, B:8:0x00fd, B:10:0x010a, B:14:0x011a, B:16:0x0124, B:17:0x012c, B:19:0x0136, B:20:0x013e, B:22:0x0148, B:23:0x0150, B:25:0x0162, B:27:0x016f, B:29:0x0192, B:33:0x01a9, B:37:0x01c0, B:42:0x01d6, B:47:0x01e8, B:52:0x01fa, B:57:0x020c, B:62:0x0230, B:67:0x023f, B:69:0x024b, B:75:0x025b, B:79:0x0267, B:83:0x0273, B:84:0x027b, B:86:0x0281, B:88:0x0289, B:90:0x0291, B:98:0x02a8, B:102:0x02b8, B:106:0x02c4, B:110:0x02d0, B:114:0x02dc, B:115:0x02e4, B:117:0x02ea, B:122:0x02f8, B:126:0x0309, B:130:0x0315, B:131:0x031c, B:133:0x032d, B:135:0x033b, B:137:0x0349, B:139:0x0357, B:141:0x0371, B:142:0x037f, B:143:0x0386, B:144:0x0387, B:145:0x038e, B:146:0x038f, B:147:0x0396, B:148:0x0397, B:149:0x039e, B:150:0x039f, B:151:0x03a6, B:129:0x0311, B:125:0x0300, B:113:0x02d8, B:109:0x02cc, B:105:0x02c0, B:101:0x02b0, B:82:0x026f, B:78:0x0263, B:61:0x0224, B:56:0x0205, B:51:0x01f3, B:46:0x01e1, B:41:0x01cb, B:36:0x01ba, B:32:0x019f), top: B:319:0x004d }] */
    /* JADX WARN: Code duplicated, block: B:135:0x033b A[Catch: all -> 0x0115, TryCatch #1 {all -> 0x0115, blocks: (B:5:0x004d, B:6:0x00f7, B:8:0x00fd, B:10:0x010a, B:14:0x011a, B:16:0x0124, B:17:0x012c, B:19:0x0136, B:20:0x013e, B:22:0x0148, B:23:0x0150, B:25:0x0162, B:27:0x016f, B:29:0x0192, B:33:0x01a9, B:37:0x01c0, B:42:0x01d6, B:47:0x01e8, B:52:0x01fa, B:57:0x020c, B:62:0x0230, B:67:0x023f, B:69:0x024b, B:75:0x025b, B:79:0x0267, B:83:0x0273, B:84:0x027b, B:86:0x0281, B:88:0x0289, B:90:0x0291, B:98:0x02a8, B:102:0x02b8, B:106:0x02c4, B:110:0x02d0, B:114:0x02dc, B:115:0x02e4, B:117:0x02ea, B:122:0x02f8, B:126:0x0309, B:130:0x0315, B:131:0x031c, B:133:0x032d, B:135:0x033b, B:137:0x0349, B:139:0x0357, B:141:0x0371, B:142:0x037f, B:143:0x0386, B:144:0x0387, B:145:0x038e, B:146:0x038f, B:147:0x0396, B:148:0x0397, B:149:0x039e, B:150:0x039f, B:151:0x03a6, B:129:0x0311, B:125:0x0300, B:113:0x02d8, B:109:0x02cc, B:105:0x02c0, B:101:0x02b0, B:82:0x026f, B:78:0x0263, B:61:0x0224, B:56:0x0205, B:51:0x01f3, B:46:0x01e1, B:41:0x01cb, B:36:0x01ba, B:32:0x019f), top: B:319:0x004d }] */
    /* JADX WARN: Code duplicated, block: B:137:0x0349 A[Catch: all -> 0x0115, TryCatch #1 {all -> 0x0115, blocks: (B:5:0x004d, B:6:0x00f7, B:8:0x00fd, B:10:0x010a, B:14:0x011a, B:16:0x0124, B:17:0x012c, B:19:0x0136, B:20:0x013e, B:22:0x0148, B:23:0x0150, B:25:0x0162, B:27:0x016f, B:29:0x0192, B:33:0x01a9, B:37:0x01c0, B:42:0x01d6, B:47:0x01e8, B:52:0x01fa, B:57:0x020c, B:62:0x0230, B:67:0x023f, B:69:0x024b, B:75:0x025b, B:79:0x0267, B:83:0x0273, B:84:0x027b, B:86:0x0281, B:88:0x0289, B:90:0x0291, B:98:0x02a8, B:102:0x02b8, B:106:0x02c4, B:110:0x02d0, B:114:0x02dc, B:115:0x02e4, B:117:0x02ea, B:122:0x02f8, B:126:0x0309, B:130:0x0315, B:131:0x031c, B:133:0x032d, B:135:0x033b, B:137:0x0349, B:139:0x0357, B:141:0x0371, B:142:0x037f, B:143:0x0386, B:144:0x0387, B:145:0x038e, B:146:0x038f, B:147:0x0396, B:148:0x0397, B:149:0x039e, B:150:0x039f, B:151:0x03a6, B:129:0x0311, B:125:0x0300, B:113:0x02d8, B:109:0x02cc, B:105:0x02c0, B:101:0x02b0, B:82:0x026f, B:78:0x0263, B:61:0x0224, B:56:0x0205, B:51:0x01f3, B:46:0x01e1, B:41:0x01cb, B:36:0x01ba, B:32:0x019f), top: B:319:0x004d }] */
    /* JADX WARN: Code duplicated, block: B:139:0x0357 A[Catch: all -> 0x0115, TryCatch #1 {all -> 0x0115, blocks: (B:5:0x004d, B:6:0x00f7, B:8:0x00fd, B:10:0x010a, B:14:0x011a, B:16:0x0124, B:17:0x012c, B:19:0x0136, B:20:0x013e, B:22:0x0148, B:23:0x0150, B:25:0x0162, B:27:0x016f, B:29:0x0192, B:33:0x01a9, B:37:0x01c0, B:42:0x01d6, B:47:0x01e8, B:52:0x01fa, B:57:0x020c, B:62:0x0230, B:67:0x023f, B:69:0x024b, B:75:0x025b, B:79:0x0267, B:83:0x0273, B:84:0x027b, B:86:0x0281, B:88:0x0289, B:90:0x0291, B:98:0x02a8, B:102:0x02b8, B:106:0x02c4, B:110:0x02d0, B:114:0x02dc, B:115:0x02e4, B:117:0x02ea, B:122:0x02f8, B:126:0x0309, B:130:0x0315, B:131:0x031c, B:133:0x032d, B:135:0x033b, B:137:0x0349, B:139:0x0357, B:141:0x0371, B:142:0x037f, B:143:0x0386, B:144:0x0387, B:145:0x038e, B:146:0x038f, B:147:0x0396, B:148:0x0397, B:149:0x039e, B:150:0x039f, B:151:0x03a6, B:129:0x0311, B:125:0x0300, B:113:0x02d8, B:109:0x02cc, B:105:0x02c0, B:101:0x02b0, B:82:0x026f, B:78:0x0263, B:61:0x0224, B:56:0x0205, B:51:0x01f3, B:46:0x01e1, B:41:0x01cb, B:36:0x01ba, B:32:0x019f), top: B:319:0x004d }] */
    /* JADX WARN: Code duplicated, block: B:141:0x0371 A[Catch: all -> 0x0115, TryCatch #1 {all -> 0x0115, blocks: (B:5:0x004d, B:6:0x00f7, B:8:0x00fd, B:10:0x010a, B:14:0x011a, B:16:0x0124, B:17:0x012c, B:19:0x0136, B:20:0x013e, B:22:0x0148, B:23:0x0150, B:25:0x0162, B:27:0x016f, B:29:0x0192, B:33:0x01a9, B:37:0x01c0, B:42:0x01d6, B:47:0x01e8, B:52:0x01fa, B:57:0x020c, B:62:0x0230, B:67:0x023f, B:69:0x024b, B:75:0x025b, B:79:0x0267, B:83:0x0273, B:84:0x027b, B:86:0x0281, B:88:0x0289, B:90:0x0291, B:98:0x02a8, B:102:0x02b8, B:106:0x02c4, B:110:0x02d0, B:114:0x02dc, B:115:0x02e4, B:117:0x02ea, B:122:0x02f8, B:126:0x0309, B:130:0x0315, B:131:0x031c, B:133:0x032d, B:135:0x033b, B:137:0x0349, B:139:0x0357, B:141:0x0371, B:142:0x037f, B:143:0x0386, B:144:0x0387, B:145:0x038e, B:146:0x038f, B:147:0x0396, B:148:0x0397, B:149:0x039e, B:150:0x039f, B:151:0x03a6, B:129:0x0311, B:125:0x0300, B:113:0x02d8, B:109:0x02cc, B:105:0x02c0, B:101:0x02b0, B:82:0x026f, B:78:0x0263, B:61:0x0224, B:56:0x0205, B:51:0x01f3, B:46:0x01e1, B:41:0x01cb, B:36:0x01ba, B:32:0x019f), top: B:319:0x004d }] */
    /* JADX WARN: Code duplicated, block: B:142:0x037f A[Catch: all -> 0x0115, TryCatch #1 {all -> 0x0115, blocks: (B:5:0x004d, B:6:0x00f7, B:8:0x00fd, B:10:0x010a, B:14:0x011a, B:16:0x0124, B:17:0x012c, B:19:0x0136, B:20:0x013e, B:22:0x0148, B:23:0x0150, B:25:0x0162, B:27:0x016f, B:29:0x0192, B:33:0x01a9, B:37:0x01c0, B:42:0x01d6, B:47:0x01e8, B:52:0x01fa, B:57:0x020c, B:62:0x0230, B:67:0x023f, B:69:0x024b, B:75:0x025b, B:79:0x0267, B:83:0x0273, B:84:0x027b, B:86:0x0281, B:88:0x0289, B:90:0x0291, B:98:0x02a8, B:102:0x02b8, B:106:0x02c4, B:110:0x02d0, B:114:0x02dc, B:115:0x02e4, B:117:0x02ea, B:122:0x02f8, B:126:0x0309, B:130:0x0315, B:131:0x031c, B:133:0x032d, B:135:0x033b, B:137:0x0349, B:139:0x0357, B:141:0x0371, B:142:0x037f, B:143:0x0386, B:144:0x0387, B:145:0x038e, B:146:0x038f, B:147:0x0396, B:148:0x0397, B:149:0x039e, B:150:0x039f, B:151:0x03a6, B:129:0x0311, B:125:0x0300, B:113:0x02d8, B:109:0x02cc, B:105:0x02c0, B:101:0x02b0, B:82:0x026f, B:78:0x0263, B:61:0x0224, B:56:0x0205, B:51:0x01f3, B:46:0x01e1, B:41:0x01cb, B:36:0x01ba, B:32:0x019f), top: B:319:0x004d }] */
    /* JADX WARN: Code duplicated, block: B:144:0x0387 A[Catch: all -> 0x0115, TryCatch #1 {all -> 0x0115, blocks: (B:5:0x004d, B:6:0x00f7, B:8:0x00fd, B:10:0x010a, B:14:0x011a, B:16:0x0124, B:17:0x012c, B:19:0x0136, B:20:0x013e, B:22:0x0148, B:23:0x0150, B:25:0x0162, B:27:0x016f, B:29:0x0192, B:33:0x01a9, B:37:0x01c0, B:42:0x01d6, B:47:0x01e8, B:52:0x01fa, B:57:0x020c, B:62:0x0230, B:67:0x023f, B:69:0x024b, B:75:0x025b, B:79:0x0267, B:83:0x0273, B:84:0x027b, B:86:0x0281, B:88:0x0289, B:90:0x0291, B:98:0x02a8, B:102:0x02b8, B:106:0x02c4, B:110:0x02d0, B:114:0x02dc, B:115:0x02e4, B:117:0x02ea, B:122:0x02f8, B:126:0x0309, B:130:0x0315, B:131:0x031c, B:133:0x032d, B:135:0x033b, B:137:0x0349, B:139:0x0357, B:141:0x0371, B:142:0x037f, B:143:0x0386, B:144:0x0387, B:145:0x038e, B:146:0x038f, B:147:0x0396, B:148:0x0397, B:149:0x039e, B:150:0x039f, B:151:0x03a6, B:129:0x0311, B:125:0x0300, B:113:0x02d8, B:109:0x02cc, B:105:0x02c0, B:101:0x02b0, B:82:0x026f, B:78:0x0263, B:61:0x0224, B:56:0x0205, B:51:0x01f3, B:46:0x01e1, B:41:0x01cb, B:36:0x01ba, B:32:0x019f), top: B:319:0x004d }] */
    /* JADX WARN: Code duplicated, block: B:146:0x038f A[Catch: all -> 0x0115, TryCatch #1 {all -> 0x0115, blocks: (B:5:0x004d, B:6:0x00f7, B:8:0x00fd, B:10:0x010a, B:14:0x011a, B:16:0x0124, B:17:0x012c, B:19:0x0136, B:20:0x013e, B:22:0x0148, B:23:0x0150, B:25:0x0162, B:27:0x016f, B:29:0x0192, B:33:0x01a9, B:37:0x01c0, B:42:0x01d6, B:47:0x01e8, B:52:0x01fa, B:57:0x020c, B:62:0x0230, B:67:0x023f, B:69:0x024b, B:75:0x025b, B:79:0x0267, B:83:0x0273, B:84:0x027b, B:86:0x0281, B:88:0x0289, B:90:0x0291, B:98:0x02a8, B:102:0x02b8, B:106:0x02c4, B:110:0x02d0, B:114:0x02dc, B:115:0x02e4, B:117:0x02ea, B:122:0x02f8, B:126:0x0309, B:130:0x0315, B:131:0x031c, B:133:0x032d, B:135:0x033b, B:137:0x0349, B:139:0x0357, B:141:0x0371, B:142:0x037f, B:143:0x0386, B:144:0x0387, B:145:0x038e, B:146:0x038f, B:147:0x0396, B:148:0x0397, B:149:0x039e, B:150:0x039f, B:151:0x03a6, B:129:0x0311, B:125:0x0300, B:113:0x02d8, B:109:0x02cc, B:105:0x02c0, B:101:0x02b0, B:82:0x026f, B:78:0x0263, B:61:0x0224, B:56:0x0205, B:51:0x01f3, B:46:0x01e1, B:41:0x01cb, B:36:0x01ba, B:32:0x019f), top: B:319:0x004d }] */
    /* JADX WARN: Code duplicated, block: B:148:0x0397 A[Catch: all -> 0x0115, TryCatch #1 {all -> 0x0115, blocks: (B:5:0x004d, B:6:0x00f7, B:8:0x00fd, B:10:0x010a, B:14:0x011a, B:16:0x0124, B:17:0x012c, B:19:0x0136, B:20:0x013e, B:22:0x0148, B:23:0x0150, B:25:0x0162, B:27:0x016f, B:29:0x0192, B:33:0x01a9, B:37:0x01c0, B:42:0x01d6, B:47:0x01e8, B:52:0x01fa, B:57:0x020c, B:62:0x0230, B:67:0x023f, B:69:0x024b, B:75:0x025b, B:79:0x0267, B:83:0x0273, B:84:0x027b, B:86:0x0281, B:88:0x0289, B:90:0x0291, B:98:0x02a8, B:102:0x02b8, B:106:0x02c4, B:110:0x02d0, B:114:0x02dc, B:115:0x02e4, B:117:0x02ea, B:122:0x02f8, B:126:0x0309, B:130:0x0315, B:131:0x031c, B:133:0x032d, B:135:0x033b, B:137:0x0349, B:139:0x0357, B:141:0x0371, B:142:0x037f, B:143:0x0386, B:144:0x0387, B:145:0x038e, B:146:0x038f, B:147:0x0396, B:148:0x0397, B:149:0x039e, B:150:0x039f, B:151:0x03a6, B:129:0x0311, B:125:0x0300, B:113:0x02d8, B:109:0x02cc, B:105:0x02c0, B:101:0x02b0, B:82:0x026f, B:78:0x0263, B:61:0x0224, B:56:0x0205, B:51:0x01f3, B:46:0x01e1, B:41:0x01cb, B:36:0x01ba, B:32:0x019f), top: B:319:0x004d }] */
    /* JADX WARN: Code duplicated, block: B:150:0x039f A[Catch: all -> 0x0115, TryCatch #1 {all -> 0x0115, blocks: (B:5:0x004d, B:6:0x00f7, B:8:0x00fd, B:10:0x010a, B:14:0x011a, B:16:0x0124, B:17:0x012c, B:19:0x0136, B:20:0x013e, B:22:0x0148, B:23:0x0150, B:25:0x0162, B:27:0x016f, B:29:0x0192, B:33:0x01a9, B:37:0x01c0, B:42:0x01d6, B:47:0x01e8, B:52:0x01fa, B:57:0x020c, B:62:0x0230, B:67:0x023f, B:69:0x024b, B:75:0x025b, B:79:0x0267, B:83:0x0273, B:84:0x027b, B:86:0x0281, B:88:0x0289, B:90:0x0291, B:98:0x02a8, B:102:0x02b8, B:106:0x02c4, B:110:0x02d0, B:114:0x02dc, B:115:0x02e4, B:117:0x02ea, B:122:0x02f8, B:126:0x0309, B:130:0x0315, B:131:0x031c, B:133:0x032d, B:135:0x033b, B:137:0x0349, B:139:0x0357, B:141:0x0371, B:142:0x037f, B:143:0x0386, B:144:0x0387, B:145:0x038e, B:146:0x038f, B:147:0x0396, B:148:0x0397, B:149:0x039e, B:150:0x039f, B:151:0x03a6, B:129:0x0311, B:125:0x0300, B:113:0x02d8, B:109:0x02cc, B:105:0x02c0, B:101:0x02b0, B:82:0x026f, B:78:0x0263, B:61:0x0224, B:56:0x0205, B:51:0x01f3, B:46:0x01e1, B:41:0x01cb, B:36:0x01ba, B:32:0x019f), top: B:319:0x004d }] */
    /* JADX WARN: Code duplicated, block: B:245:0x0640 A[Catch: all -> 0x04a1, TryCatch #0 {all -> 0x04a1, blocks: (B:162:0x03d2, B:163:0x0483, B:165:0x0489, B:167:0x0496, B:171:0x04a6, B:173:0x04b0, B:174:0x04b8, B:176:0x04c2, B:177:0x04ca, B:179:0x04d4, B:180:0x04dc, B:182:0x04ee, B:184:0x04fb, B:185:0x051d, B:187:0x0523, B:191:0x053a, B:195:0x0551, B:200:0x0567, B:205:0x0579, B:210:0x058d, B:215:0x05a1, B:220:0x05d6, B:225:0x05e5, B:227:0x05f1, B:233:0x060b, B:237:0x061d, B:242:0x0632, B:243:0x063a, B:245:0x0640, B:247:0x0648, B:249:0x0650, B:259:0x067a, B:263:0x0690, B:267:0x06a2, B:271:0x06b4, B:276:0x06c9, B:277:0x06d1, B:279:0x06d7, B:284:0x06e5, B:288:0x06f6, B:292:0x0702, B:293:0x0709, B:295:0x0718, B:297:0x0726, B:299:0x0734, B:301:0x0742, B:303:0x075c, B:304:0x0792, B:305:0x0799, B:306:0x079a, B:307:0x07a1, B:308:0x07a2, B:309:0x07a9, B:310:0x07aa, B:311:0x07b1, B:312:0x07b2, B:313:0x07b9, B:291:0x06fe, B:287:0x06ed, B:275:0x06c0, B:270:0x06ac, B:266:0x069a, B:262:0x0684, B:241:0x0629, B:236:0x0615, B:219:0x05c6, B:214:0x059a, B:209:0x0586, B:204:0x0572, B:199:0x055c, B:194:0x054b, B:190:0x0530), top: B:318:0x03d2 }] */
    /* JADX WARN: Code duplicated, block: B:247:0x0648 A[Catch: all -> 0x04a1, TryCatch #0 {all -> 0x04a1, blocks: (B:162:0x03d2, B:163:0x0483, B:165:0x0489, B:167:0x0496, B:171:0x04a6, B:173:0x04b0, B:174:0x04b8, B:176:0x04c2, B:177:0x04ca, B:179:0x04d4, B:180:0x04dc, B:182:0x04ee, B:184:0x04fb, B:185:0x051d, B:187:0x0523, B:191:0x053a, B:195:0x0551, B:200:0x0567, B:205:0x0579, B:210:0x058d, B:215:0x05a1, B:220:0x05d6, B:225:0x05e5, B:227:0x05f1, B:233:0x060b, B:237:0x061d, B:242:0x0632, B:243:0x063a, B:245:0x0640, B:247:0x0648, B:249:0x0650, B:259:0x067a, B:263:0x0690, B:267:0x06a2, B:271:0x06b4, B:276:0x06c9, B:277:0x06d1, B:279:0x06d7, B:284:0x06e5, B:288:0x06f6, B:292:0x0702, B:293:0x0709, B:295:0x0718, B:297:0x0726, B:299:0x0734, B:301:0x0742, B:303:0x075c, B:304:0x0792, B:305:0x0799, B:306:0x079a, B:307:0x07a1, B:308:0x07a2, B:309:0x07a9, B:310:0x07aa, B:311:0x07b1, B:312:0x07b2, B:313:0x07b9, B:291:0x06fe, B:287:0x06ed, B:275:0x06c0, B:270:0x06ac, B:266:0x069a, B:262:0x0684, B:241:0x0629, B:236:0x0615, B:219:0x05c6, B:214:0x059a, B:209:0x0586, B:204:0x0572, B:199:0x055c, B:194:0x054b, B:190:0x0530), top: B:318:0x03d2 }] */
    /* JADX WARN: Code duplicated, block: B:249:0x0650 A[Catch: all -> 0x04a1, TryCatch #0 {all -> 0x04a1, blocks: (B:162:0x03d2, B:163:0x0483, B:165:0x0489, B:167:0x0496, B:171:0x04a6, B:173:0x04b0, B:174:0x04b8, B:176:0x04c2, B:177:0x04ca, B:179:0x04d4, B:180:0x04dc, B:182:0x04ee, B:184:0x04fb, B:185:0x051d, B:187:0x0523, B:191:0x053a, B:195:0x0551, B:200:0x0567, B:205:0x0579, B:210:0x058d, B:215:0x05a1, B:220:0x05d6, B:225:0x05e5, B:227:0x05f1, B:233:0x060b, B:237:0x061d, B:242:0x0632, B:243:0x063a, B:245:0x0640, B:247:0x0648, B:249:0x0650, B:259:0x067a, B:263:0x0690, B:267:0x06a2, B:271:0x06b4, B:276:0x06c9, B:277:0x06d1, B:279:0x06d7, B:284:0x06e5, B:288:0x06f6, B:292:0x0702, B:293:0x0709, B:295:0x0718, B:297:0x0726, B:299:0x0734, B:301:0x0742, B:303:0x075c, B:304:0x0792, B:305:0x0799, B:306:0x079a, B:307:0x07a1, B:308:0x07a2, B:309:0x07a9, B:310:0x07aa, B:311:0x07b1, B:312:0x07b2, B:313:0x07b9, B:291:0x06fe, B:287:0x06ed, B:275:0x06c0, B:270:0x06ac, B:266:0x069a, B:262:0x0684, B:241:0x0629, B:236:0x0615, B:219:0x05c6, B:214:0x059a, B:209:0x0586, B:204:0x0572, B:199:0x055c, B:194:0x054b, B:190:0x0530), top: B:318:0x03d2 }] */
    /* JADX WARN: Code duplicated, block: B:251:0x065a  */
    /* JADX WARN: Code duplicated, block: B:252:0x065b  */
    /* JADX WARN: Code duplicated, block: B:254:0x066b  */
    /* JADX WARN: Code duplicated, block: B:256:0x0670  */
    /* JADX WARN: Code duplicated, block: B:258:0x0675  */
    /* JADX WARN: Code duplicated, block: B:261:0x0680  */
    /* JADX WARN: Code duplicated, block: B:262:0x0684 A[Catch: all -> 0x04a1, TryCatch #0 {all -> 0x04a1, blocks: (B:162:0x03d2, B:163:0x0483, B:165:0x0489, B:167:0x0496, B:171:0x04a6, B:173:0x04b0, B:174:0x04b8, B:176:0x04c2, B:177:0x04ca, B:179:0x04d4, B:180:0x04dc, B:182:0x04ee, B:184:0x04fb, B:185:0x051d, B:187:0x0523, B:191:0x053a, B:195:0x0551, B:200:0x0567, B:205:0x0579, B:210:0x058d, B:215:0x05a1, B:220:0x05d6, B:225:0x05e5, B:227:0x05f1, B:233:0x060b, B:237:0x061d, B:242:0x0632, B:243:0x063a, B:245:0x0640, B:247:0x0648, B:249:0x0650, B:259:0x067a, B:263:0x0690, B:267:0x06a2, B:271:0x06b4, B:276:0x06c9, B:277:0x06d1, B:279:0x06d7, B:284:0x06e5, B:288:0x06f6, B:292:0x0702, B:293:0x0709, B:295:0x0718, B:297:0x0726, B:299:0x0734, B:301:0x0742, B:303:0x075c, B:304:0x0792, B:305:0x0799, B:306:0x079a, B:307:0x07a1, B:308:0x07a2, B:309:0x07a9, B:310:0x07aa, B:311:0x07b1, B:312:0x07b2, B:313:0x07b9, B:291:0x06fe, B:287:0x06ed, B:275:0x06c0, B:270:0x06ac, B:266:0x069a, B:262:0x0684, B:241:0x0629, B:236:0x0615, B:219:0x05c6, B:214:0x059a, B:209:0x0586, B:204:0x0572, B:199:0x055c, B:194:0x054b, B:190:0x0530), top: B:318:0x03d2 }] */
    /* JADX WARN: Code duplicated, block: B:265:0x0696  */
    /* JADX WARN: Code duplicated, block: B:266:0x069a A[Catch: all -> 0x04a1, TryCatch #0 {all -> 0x04a1, blocks: (B:162:0x03d2, B:163:0x0483, B:165:0x0489, B:167:0x0496, B:171:0x04a6, B:173:0x04b0, B:174:0x04b8, B:176:0x04c2, B:177:0x04ca, B:179:0x04d4, B:180:0x04dc, B:182:0x04ee, B:184:0x04fb, B:185:0x051d, B:187:0x0523, B:191:0x053a, B:195:0x0551, B:200:0x0567, B:205:0x0579, B:210:0x058d, B:215:0x05a1, B:220:0x05d6, B:225:0x05e5, B:227:0x05f1, B:233:0x060b, B:237:0x061d, B:242:0x0632, B:243:0x063a, B:245:0x0640, B:247:0x0648, B:249:0x0650, B:259:0x067a, B:263:0x0690, B:267:0x06a2, B:271:0x06b4, B:276:0x06c9, B:277:0x06d1, B:279:0x06d7, B:284:0x06e5, B:288:0x06f6, B:292:0x0702, B:293:0x0709, B:295:0x0718, B:297:0x0726, B:299:0x0734, B:301:0x0742, B:303:0x075c, B:304:0x0792, B:305:0x0799, B:306:0x079a, B:307:0x07a1, B:308:0x07a2, B:309:0x07a9, B:310:0x07aa, B:311:0x07b1, B:312:0x07b2, B:313:0x07b9, B:291:0x06fe, B:287:0x06ed, B:275:0x06c0, B:270:0x06ac, B:266:0x069a, B:262:0x0684, B:241:0x0629, B:236:0x0615, B:219:0x05c6, B:214:0x059a, B:209:0x0586, B:204:0x0572, B:199:0x055c, B:194:0x054b, B:190:0x0530), top: B:318:0x03d2 }] */
    /* JADX WARN: Code duplicated, block: B:269:0x06a8  */
    /* JADX WARN: Code duplicated, block: B:270:0x06ac A[Catch: all -> 0x04a1, TryCatch #0 {all -> 0x04a1, blocks: (B:162:0x03d2, B:163:0x0483, B:165:0x0489, B:167:0x0496, B:171:0x04a6, B:173:0x04b0, B:174:0x04b8, B:176:0x04c2, B:177:0x04ca, B:179:0x04d4, B:180:0x04dc, B:182:0x04ee, B:184:0x04fb, B:185:0x051d, B:187:0x0523, B:191:0x053a, B:195:0x0551, B:200:0x0567, B:205:0x0579, B:210:0x058d, B:215:0x05a1, B:220:0x05d6, B:225:0x05e5, B:227:0x05f1, B:233:0x060b, B:237:0x061d, B:242:0x0632, B:243:0x063a, B:245:0x0640, B:247:0x0648, B:249:0x0650, B:259:0x067a, B:263:0x0690, B:267:0x06a2, B:271:0x06b4, B:276:0x06c9, B:277:0x06d1, B:279:0x06d7, B:284:0x06e5, B:288:0x06f6, B:292:0x0702, B:293:0x0709, B:295:0x0718, B:297:0x0726, B:299:0x0734, B:301:0x0742, B:303:0x075c, B:304:0x0792, B:305:0x0799, B:306:0x079a, B:307:0x07a1, B:308:0x07a2, B:309:0x07a9, B:310:0x07aa, B:311:0x07b1, B:312:0x07b2, B:313:0x07b9, B:291:0x06fe, B:287:0x06ed, B:275:0x06c0, B:270:0x06ac, B:266:0x069a, B:262:0x0684, B:241:0x0629, B:236:0x0615, B:219:0x05c6, B:214:0x059a, B:209:0x0586, B:204:0x0572, B:199:0x055c, B:194:0x054b, B:190:0x0530), top: B:318:0x03d2 }] */
    /* JADX WARN: Code duplicated, block: B:273:0x06ba  */
    /* JADX WARN: Code duplicated, block: B:275:0x06c0 A[Catch: all -> 0x04a1, TryCatch #0 {all -> 0x04a1, blocks: (B:162:0x03d2, B:163:0x0483, B:165:0x0489, B:167:0x0496, B:171:0x04a6, B:173:0x04b0, B:174:0x04b8, B:176:0x04c2, B:177:0x04ca, B:179:0x04d4, B:180:0x04dc, B:182:0x04ee, B:184:0x04fb, B:185:0x051d, B:187:0x0523, B:191:0x053a, B:195:0x0551, B:200:0x0567, B:205:0x0579, B:210:0x058d, B:215:0x05a1, B:220:0x05d6, B:225:0x05e5, B:227:0x05f1, B:233:0x060b, B:237:0x061d, B:242:0x0632, B:243:0x063a, B:245:0x0640, B:247:0x0648, B:249:0x0650, B:259:0x067a, B:263:0x0690, B:267:0x06a2, B:271:0x06b4, B:276:0x06c9, B:277:0x06d1, B:279:0x06d7, B:284:0x06e5, B:288:0x06f6, B:292:0x0702, B:293:0x0709, B:295:0x0718, B:297:0x0726, B:299:0x0734, B:301:0x0742, B:303:0x075c, B:304:0x0792, B:305:0x0799, B:306:0x079a, B:307:0x07a1, B:308:0x07a2, B:309:0x07a9, B:310:0x07aa, B:311:0x07b1, B:312:0x07b2, B:313:0x07b9, B:291:0x06fe, B:287:0x06ed, B:275:0x06c0, B:270:0x06ac, B:266:0x069a, B:262:0x0684, B:241:0x0629, B:236:0x0615, B:219:0x05c6, B:214:0x059a, B:209:0x0586, B:204:0x0572, B:199:0x055c, B:194:0x054b, B:190:0x0530), top: B:318:0x03d2 }] */
    /* JADX WARN: Code duplicated, block: B:279:0x06d7 A[Catch: all -> 0x04a1, TryCatch #0 {all -> 0x04a1, blocks: (B:162:0x03d2, B:163:0x0483, B:165:0x0489, B:167:0x0496, B:171:0x04a6, B:173:0x04b0, B:174:0x04b8, B:176:0x04c2, B:177:0x04ca, B:179:0x04d4, B:180:0x04dc, B:182:0x04ee, B:184:0x04fb, B:185:0x051d, B:187:0x0523, B:191:0x053a, B:195:0x0551, B:200:0x0567, B:205:0x0579, B:210:0x058d, B:215:0x05a1, B:220:0x05d6, B:225:0x05e5, B:227:0x05f1, B:233:0x060b, B:237:0x061d, B:242:0x0632, B:243:0x063a, B:245:0x0640, B:247:0x0648, B:249:0x0650, B:259:0x067a, B:263:0x0690, B:267:0x06a2, B:271:0x06b4, B:276:0x06c9, B:277:0x06d1, B:279:0x06d7, B:284:0x06e5, B:288:0x06f6, B:292:0x0702, B:293:0x0709, B:295:0x0718, B:297:0x0726, B:299:0x0734, B:301:0x0742, B:303:0x075c, B:304:0x0792, B:305:0x0799, B:306:0x079a, B:307:0x07a1, B:308:0x07a2, B:309:0x07a9, B:310:0x07aa, B:311:0x07b1, B:312:0x07b2, B:313:0x07b9, B:291:0x06fe, B:287:0x06ed, B:275:0x06c0, B:270:0x06ac, B:266:0x069a, B:262:0x0684, B:241:0x0629, B:236:0x0615, B:219:0x05c6, B:214:0x059a, B:209:0x0586, B:204:0x0572, B:199:0x055c, B:194:0x054b, B:190:0x0530), top: B:318:0x03d2 }] */
    /* JADX WARN: Code duplicated, block: B:281:0x06df  */
    /* JADX WARN: Code duplicated, block: B:282:0x06e0  */
    /* JADX WARN: Code duplicated, block: B:283:0x06e3  */
    /* JADX WARN: Code duplicated, block: B:286:0x06eb  */
    /* JADX WARN: Code duplicated, block: B:287:0x06ed A[Catch: all -> 0x04a1, TryCatch #0 {all -> 0x04a1, blocks: (B:162:0x03d2, B:163:0x0483, B:165:0x0489, B:167:0x0496, B:171:0x04a6, B:173:0x04b0, B:174:0x04b8, B:176:0x04c2, B:177:0x04ca, B:179:0x04d4, B:180:0x04dc, B:182:0x04ee, B:184:0x04fb, B:185:0x051d, B:187:0x0523, B:191:0x053a, B:195:0x0551, B:200:0x0567, B:205:0x0579, B:210:0x058d, B:215:0x05a1, B:220:0x05d6, B:225:0x05e5, B:227:0x05f1, B:233:0x060b, B:237:0x061d, B:242:0x0632, B:243:0x063a, B:245:0x0640, B:247:0x0648, B:249:0x0650, B:259:0x067a, B:263:0x0690, B:267:0x06a2, B:271:0x06b4, B:276:0x06c9, B:277:0x06d1, B:279:0x06d7, B:284:0x06e5, B:288:0x06f6, B:292:0x0702, B:293:0x0709, B:295:0x0718, B:297:0x0726, B:299:0x0734, B:301:0x0742, B:303:0x075c, B:304:0x0792, B:305:0x0799, B:306:0x079a, B:307:0x07a1, B:308:0x07a2, B:309:0x07a9, B:310:0x07aa, B:311:0x07b1, B:312:0x07b2, B:313:0x07b9, B:291:0x06fe, B:287:0x06ed, B:275:0x06c0, B:270:0x06ac, B:266:0x069a, B:262:0x0684, B:241:0x0629, B:236:0x0615, B:219:0x05c6, B:214:0x059a, B:209:0x0586, B:204:0x0572, B:199:0x055c, B:194:0x054b, B:190:0x0530), top: B:318:0x03d2 }] */
    /* JADX WARN: Code duplicated, block: B:290:0x06fc  */
    /* JADX WARN: Code duplicated, block: B:291:0x06fe A[Catch: all -> 0x04a1, TryCatch #0 {all -> 0x04a1, blocks: (B:162:0x03d2, B:163:0x0483, B:165:0x0489, B:167:0x0496, B:171:0x04a6, B:173:0x04b0, B:174:0x04b8, B:176:0x04c2, B:177:0x04ca, B:179:0x04d4, B:180:0x04dc, B:182:0x04ee, B:184:0x04fb, B:185:0x051d, B:187:0x0523, B:191:0x053a, B:195:0x0551, B:200:0x0567, B:205:0x0579, B:210:0x058d, B:215:0x05a1, B:220:0x05d6, B:225:0x05e5, B:227:0x05f1, B:233:0x060b, B:237:0x061d, B:242:0x0632, B:243:0x063a, B:245:0x0640, B:247:0x0648, B:249:0x0650, B:259:0x067a, B:263:0x0690, B:267:0x06a2, B:271:0x06b4, B:276:0x06c9, B:277:0x06d1, B:279:0x06d7, B:284:0x06e5, B:288:0x06f6, B:292:0x0702, B:293:0x0709, B:295:0x0718, B:297:0x0726, B:299:0x0734, B:301:0x0742, B:303:0x075c, B:304:0x0792, B:305:0x0799, B:306:0x079a, B:307:0x07a1, B:308:0x07a2, B:309:0x07a9, B:310:0x07aa, B:311:0x07b1, B:312:0x07b2, B:313:0x07b9, B:291:0x06fe, B:287:0x06ed, B:275:0x06c0, B:270:0x06ac, B:266:0x069a, B:262:0x0684, B:241:0x0629, B:236:0x0615, B:219:0x05c6, B:214:0x059a, B:209:0x0586, B:204:0x0572, B:199:0x055c, B:194:0x054b, B:190:0x0530), top: B:318:0x03d2 }] */
    /* JADX WARN: Code duplicated, block: B:295:0x0718 A[Catch: all -> 0x04a1, TryCatch #0 {all -> 0x04a1, blocks: (B:162:0x03d2, B:163:0x0483, B:165:0x0489, B:167:0x0496, B:171:0x04a6, B:173:0x04b0, B:174:0x04b8, B:176:0x04c2, B:177:0x04ca, B:179:0x04d4, B:180:0x04dc, B:182:0x04ee, B:184:0x04fb, B:185:0x051d, B:187:0x0523, B:191:0x053a, B:195:0x0551, B:200:0x0567, B:205:0x0579, B:210:0x058d, B:215:0x05a1, B:220:0x05d6, B:225:0x05e5, B:227:0x05f1, B:233:0x060b, B:237:0x061d, B:242:0x0632, B:243:0x063a, B:245:0x0640, B:247:0x0648, B:249:0x0650, B:259:0x067a, B:263:0x0690, B:267:0x06a2, B:271:0x06b4, B:276:0x06c9, B:277:0x06d1, B:279:0x06d7, B:284:0x06e5, B:288:0x06f6, B:292:0x0702, B:293:0x0709, B:295:0x0718, B:297:0x0726, B:299:0x0734, B:301:0x0742, B:303:0x075c, B:304:0x0792, B:305:0x0799, B:306:0x079a, B:307:0x07a1, B:308:0x07a2, B:309:0x07a9, B:310:0x07aa, B:311:0x07b1, B:312:0x07b2, B:313:0x07b9, B:291:0x06fe, B:287:0x06ed, B:275:0x06c0, B:270:0x06ac, B:266:0x069a, B:262:0x0684, B:241:0x0629, B:236:0x0615, B:219:0x05c6, B:214:0x059a, B:209:0x0586, B:204:0x0572, B:199:0x055c, B:194:0x054b, B:190:0x0530), top: B:318:0x03d2 }] */
    /* JADX WARN: Code duplicated, block: B:297:0x0726 A[Catch: all -> 0x04a1, TryCatch #0 {all -> 0x04a1, blocks: (B:162:0x03d2, B:163:0x0483, B:165:0x0489, B:167:0x0496, B:171:0x04a6, B:173:0x04b0, B:174:0x04b8, B:176:0x04c2, B:177:0x04ca, B:179:0x04d4, B:180:0x04dc, B:182:0x04ee, B:184:0x04fb, B:185:0x051d, B:187:0x0523, B:191:0x053a, B:195:0x0551, B:200:0x0567, B:205:0x0579, B:210:0x058d, B:215:0x05a1, B:220:0x05d6, B:225:0x05e5, B:227:0x05f1, B:233:0x060b, B:237:0x061d, B:242:0x0632, B:243:0x063a, B:245:0x0640, B:247:0x0648, B:249:0x0650, B:259:0x067a, B:263:0x0690, B:267:0x06a2, B:271:0x06b4, B:276:0x06c9, B:277:0x06d1, B:279:0x06d7, B:284:0x06e5, B:288:0x06f6, B:292:0x0702, B:293:0x0709, B:295:0x0718, B:297:0x0726, B:299:0x0734, B:301:0x0742, B:303:0x075c, B:304:0x0792, B:305:0x0799, B:306:0x079a, B:307:0x07a1, B:308:0x07a2, B:309:0x07a9, B:310:0x07aa, B:311:0x07b1, B:312:0x07b2, B:313:0x07b9, B:291:0x06fe, B:287:0x06ed, B:275:0x06c0, B:270:0x06ac, B:266:0x069a, B:262:0x0684, B:241:0x0629, B:236:0x0615, B:219:0x05c6, B:214:0x059a, B:209:0x0586, B:204:0x0572, B:199:0x055c, B:194:0x054b, B:190:0x0530), top: B:318:0x03d2 }] */
    /* JADX WARN: Code duplicated, block: B:299:0x0734 A[Catch: all -> 0x04a1, TryCatch #0 {all -> 0x04a1, blocks: (B:162:0x03d2, B:163:0x0483, B:165:0x0489, B:167:0x0496, B:171:0x04a6, B:173:0x04b0, B:174:0x04b8, B:176:0x04c2, B:177:0x04ca, B:179:0x04d4, B:180:0x04dc, B:182:0x04ee, B:184:0x04fb, B:185:0x051d, B:187:0x0523, B:191:0x053a, B:195:0x0551, B:200:0x0567, B:205:0x0579, B:210:0x058d, B:215:0x05a1, B:220:0x05d6, B:225:0x05e5, B:227:0x05f1, B:233:0x060b, B:237:0x061d, B:242:0x0632, B:243:0x063a, B:245:0x0640, B:247:0x0648, B:249:0x0650, B:259:0x067a, B:263:0x0690, B:267:0x06a2, B:271:0x06b4, B:276:0x06c9, B:277:0x06d1, B:279:0x06d7, B:284:0x06e5, B:288:0x06f6, B:292:0x0702, B:293:0x0709, B:295:0x0718, B:297:0x0726, B:299:0x0734, B:301:0x0742, B:303:0x075c, B:304:0x0792, B:305:0x0799, B:306:0x079a, B:307:0x07a1, B:308:0x07a2, B:309:0x07a9, B:310:0x07aa, B:311:0x07b1, B:312:0x07b2, B:313:0x07b9, B:291:0x06fe, B:287:0x06ed, B:275:0x06c0, B:270:0x06ac, B:266:0x069a, B:262:0x0684, B:241:0x0629, B:236:0x0615, B:219:0x05c6, B:214:0x059a, B:209:0x0586, B:204:0x0572, B:199:0x055c, B:194:0x054b, B:190:0x0530), top: B:318:0x03d2 }] */
    /* JADX WARN: Code duplicated, block: B:301:0x0742 A[Catch: all -> 0x04a1, TryCatch #0 {all -> 0x04a1, blocks: (B:162:0x03d2, B:163:0x0483, B:165:0x0489, B:167:0x0496, B:171:0x04a6, B:173:0x04b0, B:174:0x04b8, B:176:0x04c2, B:177:0x04ca, B:179:0x04d4, B:180:0x04dc, B:182:0x04ee, B:184:0x04fb, B:185:0x051d, B:187:0x0523, B:191:0x053a, B:195:0x0551, B:200:0x0567, B:205:0x0579, B:210:0x058d, B:215:0x05a1, B:220:0x05d6, B:225:0x05e5, B:227:0x05f1, B:233:0x060b, B:237:0x061d, B:242:0x0632, B:243:0x063a, B:245:0x0640, B:247:0x0648, B:249:0x0650, B:259:0x067a, B:263:0x0690, B:267:0x06a2, B:271:0x06b4, B:276:0x06c9, B:277:0x06d1, B:279:0x06d7, B:284:0x06e5, B:288:0x06f6, B:292:0x0702, B:293:0x0709, B:295:0x0718, B:297:0x0726, B:299:0x0734, B:301:0x0742, B:303:0x075c, B:304:0x0792, B:305:0x0799, B:306:0x079a, B:307:0x07a1, B:308:0x07a2, B:309:0x07a9, B:310:0x07aa, B:311:0x07b1, B:312:0x07b2, B:313:0x07b9, B:291:0x06fe, B:287:0x06ed, B:275:0x06c0, B:270:0x06ac, B:266:0x069a, B:262:0x0684, B:241:0x0629, B:236:0x0615, B:219:0x05c6, B:214:0x059a, B:209:0x0586, B:204:0x0572, B:199:0x055c, B:194:0x054b, B:190:0x0530), top: B:318:0x03d2 }] */
    /* JADX WARN: Code duplicated, block: B:303:0x075c A[Catch: all -> 0x04a1, LOOP:2: B:185:0x051d->B:303:0x075c, LOOP_END, TryCatch #0 {all -> 0x04a1, blocks: (B:162:0x03d2, B:163:0x0483, B:165:0x0489, B:167:0x0496, B:171:0x04a6, B:173:0x04b0, B:174:0x04b8, B:176:0x04c2, B:177:0x04ca, B:179:0x04d4, B:180:0x04dc, B:182:0x04ee, B:184:0x04fb, B:185:0x051d, B:187:0x0523, B:191:0x053a, B:195:0x0551, B:200:0x0567, B:205:0x0579, B:210:0x058d, B:215:0x05a1, B:220:0x05d6, B:225:0x05e5, B:227:0x05f1, B:233:0x060b, B:237:0x061d, B:242:0x0632, B:243:0x063a, B:245:0x0640, B:247:0x0648, B:249:0x0650, B:259:0x067a, B:263:0x0690, B:267:0x06a2, B:271:0x06b4, B:276:0x06c9, B:277:0x06d1, B:279:0x06d7, B:284:0x06e5, B:288:0x06f6, B:292:0x0702, B:293:0x0709, B:295:0x0718, B:297:0x0726, B:299:0x0734, B:301:0x0742, B:303:0x075c, B:304:0x0792, B:305:0x0799, B:306:0x079a, B:307:0x07a1, B:308:0x07a2, B:309:0x07a9, B:310:0x07aa, B:311:0x07b1, B:312:0x07b2, B:313:0x07b9, B:291:0x06fe, B:287:0x06ed, B:275:0x06c0, B:270:0x06ac, B:266:0x069a, B:262:0x0684, B:241:0x0629, B:236:0x0615, B:219:0x05c6, B:214:0x059a, B:209:0x0586, B:204:0x0572, B:199:0x055c, B:194:0x054b, B:190:0x0530), top: B:318:0x03d2 }] */
    /* JADX WARN: Code duplicated, block: B:326:0x07b2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:327:0x07aa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:328:0x07a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:329:0x079a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:330:0x0792 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x0281 A[Catch: all -> 0x0115, TryCatch #1 {all -> 0x0115, blocks: (B:5:0x004d, B:6:0x00f7, B:8:0x00fd, B:10:0x010a, B:14:0x011a, B:16:0x0124, B:17:0x012c, B:19:0x0136, B:20:0x013e, B:22:0x0148, B:23:0x0150, B:25:0x0162, B:27:0x016f, B:29:0x0192, B:33:0x01a9, B:37:0x01c0, B:42:0x01d6, B:47:0x01e8, B:52:0x01fa, B:57:0x020c, B:62:0x0230, B:67:0x023f, B:69:0x024b, B:75:0x025b, B:79:0x0267, B:83:0x0273, B:84:0x027b, B:86:0x0281, B:88:0x0289, B:90:0x0291, B:98:0x02a8, B:102:0x02b8, B:106:0x02c4, B:110:0x02d0, B:114:0x02dc, B:115:0x02e4, B:117:0x02ea, B:122:0x02f8, B:126:0x0309, B:130:0x0315, B:131:0x031c, B:133:0x032d, B:135:0x033b, B:137:0x0349, B:139:0x0357, B:141:0x0371, B:142:0x037f, B:143:0x0386, B:144:0x0387, B:145:0x038e, B:146:0x038f, B:147:0x0396, B:148:0x0397, B:149:0x039e, B:150:0x039f, B:151:0x03a6, B:129:0x0311, B:125:0x0300, B:113:0x02d8, B:109:0x02cc, B:105:0x02c0, B:101:0x02b0, B:82:0x026f, B:78:0x0263, B:61:0x0224, B:56:0x0205, B:51:0x01f3, B:46:0x01e1, B:41:0x01cb, B:36:0x01ba, B:32:0x019f), top: B:319:0x004d }] */
    /* JADX WARN: Code duplicated, block: B:88:0x0289 A[Catch: all -> 0x0115, TryCatch #1 {all -> 0x0115, blocks: (B:5:0x004d, B:6:0x00f7, B:8:0x00fd, B:10:0x010a, B:14:0x011a, B:16:0x0124, B:17:0x012c, B:19:0x0136, B:20:0x013e, B:22:0x0148, B:23:0x0150, B:25:0x0162, B:27:0x016f, B:29:0x0192, B:33:0x01a9, B:37:0x01c0, B:42:0x01d6, B:47:0x01e8, B:52:0x01fa, B:57:0x020c, B:62:0x0230, B:67:0x023f, B:69:0x024b, B:75:0x025b, B:79:0x0267, B:83:0x0273, B:84:0x027b, B:86:0x0281, B:88:0x0289, B:90:0x0291, B:98:0x02a8, B:102:0x02b8, B:106:0x02c4, B:110:0x02d0, B:114:0x02dc, B:115:0x02e4, B:117:0x02ea, B:122:0x02f8, B:126:0x0309, B:130:0x0315, B:131:0x031c, B:133:0x032d, B:135:0x033b, B:137:0x0349, B:139:0x0357, B:141:0x0371, B:142:0x037f, B:143:0x0386, B:144:0x0387, B:145:0x038e, B:146:0x038f, B:147:0x0396, B:148:0x0397, B:149:0x039e, B:150:0x039f, B:151:0x03a6, B:129:0x0311, B:125:0x0300, B:113:0x02d8, B:109:0x02cc, B:105:0x02c0, B:101:0x02b0, B:82:0x026f, B:78:0x0263, B:61:0x0224, B:56:0x0205, B:51:0x01f3, B:46:0x01e1, B:41:0x01cb, B:36:0x01ba, B:32:0x019f), top: B:319:0x004d }] */
    /* JADX WARN: Code duplicated, block: B:90:0x0291 A[Catch: all -> 0x0115, TryCatch #1 {all -> 0x0115, blocks: (B:5:0x004d, B:6:0x00f7, B:8:0x00fd, B:10:0x010a, B:14:0x011a, B:16:0x0124, B:17:0x012c, B:19:0x0136, B:20:0x013e, B:22:0x0148, B:23:0x0150, B:25:0x0162, B:27:0x016f, B:29:0x0192, B:33:0x01a9, B:37:0x01c0, B:42:0x01d6, B:47:0x01e8, B:52:0x01fa, B:57:0x020c, B:62:0x0230, B:67:0x023f, B:69:0x024b, B:75:0x025b, B:79:0x0267, B:83:0x0273, B:84:0x027b, B:86:0x0281, B:88:0x0289, B:90:0x0291, B:98:0x02a8, B:102:0x02b8, B:106:0x02c4, B:110:0x02d0, B:114:0x02dc, B:115:0x02e4, B:117:0x02ea, B:122:0x02f8, B:126:0x0309, B:130:0x0315, B:131:0x031c, B:133:0x032d, B:135:0x033b, B:137:0x0349, B:139:0x0357, B:141:0x0371, B:142:0x037f, B:143:0x0386, B:144:0x0387, B:145:0x038e, B:146:0x038f, B:147:0x0396, B:148:0x0397, B:149:0x039e, B:150:0x039f, B:151:0x03a6, B:129:0x0311, B:125:0x0300, B:113:0x02d8, B:109:0x02cc, B:105:0x02c0, B:101:0x02b0, B:82:0x026f, B:78:0x0263, B:61:0x0224, B:56:0x0205, B:51:0x01f3, B:46:0x01e1, B:41:0x01cb, B:36:0x01ba, B:32:0x019f), top: B:319:0x004d }] */
    /* JADX WARN: Code duplicated, block: B:92:0x0299  */
    /* JADX WARN: Code duplicated, block: B:93:0x029a  */
    /* JADX WARN: Code duplicated, block: B:97:0x02a5  */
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
        h8h h8hVar;
        int i8;
        fht fhtVar2;
        int i9;
        int i10;
        int i11;
        eht ehtVar2;
        int i12;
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
        ab5 ab5Var = this.d;
        long j = this.c;
        switch (b) {
            case 0:
                ofu ofuVar = (ofu) obj;
                ofuVar.getClass();
                ufu ufuVarI1 = ofuVar.i1("\n            SELECT * FROM table_reviews\n            WHERE canonical_trail_id = ?\n            ORDER BY (NOT (comment IS NULL OR comment = '') ) DESC, created_at DESC\n            LIMIT ?\n        ");
                try {
                    ufuVarI1.p(1, j);
                    ufuVarI1.p(2, 10L);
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
                    int i13 = iG14;
                    qjj qjjVar = new qjj((Object) null);
                    int i14 = iG13;
                    qjj qjjVar2 = new qjj((Object) null);
                    int i15 = iG12;
                    qjj qjjVar3 = new qjj((Object) null);
                    int i16 = iG11;
                    qjj qjjVar4 = new qjj((Object) null);
                    int i17 = iG10;
                    qjj qjjVar5 = new qjj((Object) null);
                    int i18 = iG9;
                    qjj qjjVar6 = new qjj((Object) null);
                    while (ufuVarI1.g1()) {
                        int i19 = iG8;
                        int i20 = iG7;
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
                        iG8 = i19;
                        iG7 = i20;
                    }
                    int i21 = iG8;
                    int i22 = iG7;
                    ufuVarI1.reset();
                    ab5Var.o(ofuVar, qjjVar);
                    ab5Var.n(ofuVar, qjjVar2);
                    ab5Var.p(ofuVar, qjjVar3);
                    ab5Var.q(ofuVar, qjjVar4);
                    ab5Var.r(ofuVar, qjjVar5);
                    ab5Var.m(ofuVar, qjjVar6);
                    ArrayList arrayList = new ArrayList();
                    while (ufuVarI1.g1()) {
                        long j7 = ufuVarI1.getLong(iG);
                        Long lValueOf3 = ufuVarI1.isNull(iG2) ? null : Long.valueOf(ufuVarI1.getLong(iG2));
                        long j8 = ufuVarI1.getLong(iG3);
                        String strQ8 = ufuVarI1.Q0(iG4);
                        String strQ9 = ufuVarI1.isNull(iG5) ? null : ufuVarI1.Q0(iG5);
                        Long lValueOf4 = ufuVarI1.isNull(iG6) ? null : Long.valueOf(ufuVarI1.getLong(iG6));
                        int i23 = i22;
                        String strQ10 = ufuVarI1.isNull(i23) ? null : ufuVarI1.Q0(i23);
                        int i24 = i21;
                        String strQ11 = ufuVarI1.isNull(i24) ? null : ufuVarI1.Q0(i24);
                        int i25 = iG3;
                        int i26 = i18;
                        String strQ12 = ufuVarI1.isNull(i26) ? null : ufuVarI1.Q0(i26);
                        i18 = i26;
                        int i27 = i17;
                        String strQ13 = ufuVarI1.Q0(i27);
                        i17 = i27;
                        int i28 = iG6;
                        int i29 = i16;
                        int i30 = iG5;
                        int i31 = (int) ufuVarI1.getLong(i29);
                        int i32 = i15;
                        Integer numValueOf3 = ufuVarI1.isNull(i32) ? null : Integer.valueOf((int) ufuVarI1.getLong(i32));
                        int i33 = i32;
                        int i34 = i14;
                        boolean z = ((int) ufuVarI1.getLong(i34)) != 0;
                        int i35 = i13;
                        String strQ14 = ufuVarI1.Q0(i35);
                        int i36 = iG15;
                        if (ufuVarI1.isNull(i36)) {
                            i14 = i34;
                            i = iG16;
                            if (ufuVarI1.isNull(i)) {
                                i = i;
                                i33 = i33;
                                fhtVar = null;
                            }
                            i2 = iG17;
                            if (ufuVarI1.isNull(i2)) {
                                i3 = iG18;
                                if (ufuVarI1.isNull(i3)) {
                                    i4 = iG19;
                                    if (ufuVarI1.isNull(i4)) {
                                        i35 = i35;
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
                                        i35 = i35;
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
                                    hhtVar = new hht(j7, lValueOf3, j8, strQ8, strQ9, lValueOf4, strQ10, strQ11, strQ12, strQ13, i31, numValueOf3, z, strQ14, fhtVar, ehtVar, ghtVar);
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
                                    iG21 = i6;
                                    iG22 = i7;
                                    iG4 = iG4;
                                    iG16 = i;
                                    iG2 = iG2;
                                    iG5 = i30;
                                    iG6 = i28;
                                    i16 = i29;
                                    iG3 = i25;
                                    i15 = i33;
                                    i21 = i24;
                                    i22 = i23;
                                    i13 = i35;
                                    iG15 = i36;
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
                                hhtVar = new hht(j7, lValueOf3, j8, strQ8, strQ9, lValueOf4, strQ10, strQ11, strQ12, strQ13, i31, numValueOf3, z, strQ14, fhtVar, ehtVar, ghtVar);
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
                                iG21 = i6;
                                iG22 = i7;
                                iG4 = iG4;
                                iG16 = i;
                                iG2 = iG2;
                                iG5 = i30;
                                iG6 = i28;
                                i16 = i29;
                                iG3 = i25;
                                i15 = i33;
                                i21 = i24;
                                i22 = i23;
                                i13 = i35;
                                iG15 = i36;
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
                                hhtVar = new hht(j7, lValueOf3, j8, strQ8, strQ9, lValueOf4, strQ10, strQ11, strQ12, strQ13, i31, numValueOf3, z, strQ14, fhtVar, ehtVar, ghtVar);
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
                                iG21 = i6;
                                iG22 = i7;
                                iG4 = iG4;
                                iG16 = i;
                                iG2 = iG2;
                                iG5 = i30;
                                iG6 = i28;
                                i16 = i29;
                                iG3 = i25;
                                i15 = i33;
                                i21 = i24;
                                i22 = i23;
                                i13 = i35;
                                iG15 = i36;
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
                            hhtVar = new hht(j7, lValueOf3, j8, strQ8, strQ9, lValueOf4, strQ10, strQ11, strQ12, strQ13, i31, numValueOf3, z, strQ14, fhtVar, ehtVar, ghtVar);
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
                            iG21 = i6;
                            iG22 = i7;
                            iG4 = iG4;
                            iG16 = i;
                            iG2 = iG2;
                            iG5 = i30;
                            iG6 = i28;
                            i16 = i29;
                            iG3 = i25;
                            i15 = i33;
                            i21 = i24;
                            i22 = i23;
                            i13 = i35;
                            iG15 = i36;
                            iG17 = i2;
                            iG18 = i3;
                            iG19 = i4;
                            iG20 = i5;
                        } else {
                            i14 = i34;
                            i = iG16;
                        }
                        fhtVar = new fht(ufuVarI1.isNull(i36) ? null : ufuVarI1.Q0(i36), ufuVarI1.isNull(i) ? null : ufuVarI1.Q0(i));
                        i2 = iG17;
                        if (ufuVarI1.isNull(i2)) {
                            i3 = iG18;
                            if (ufuVarI1.isNull(i3)) {
                                i4 = iG19;
                                if (ufuVarI1.isNull(i4)) {
                                    i35 = i35;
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
                                    i35 = i35;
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
                                hhtVar = new hht(j7, lValueOf3, j8, strQ8, strQ9, lValueOf4, strQ10, strQ11, strQ12, strQ13, i31, numValueOf3, z, strQ14, fhtVar, ehtVar, ghtVar);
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
                                iG21 = i6;
                                iG22 = i7;
                                iG4 = iG4;
                                iG16 = i;
                                iG2 = iG2;
                                iG5 = i30;
                                iG6 = i28;
                                i16 = i29;
                                iG3 = i25;
                                i15 = i33;
                                i21 = i24;
                                i22 = i23;
                                i13 = i35;
                                iG15 = i36;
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
                            hhtVar = new hht(j7, lValueOf3, j8, strQ8, strQ9, lValueOf4, strQ10, strQ11, strQ12, strQ13, i31, numValueOf3, z, strQ14, fhtVar, ehtVar, ghtVar);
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
                            iG21 = i6;
                            iG22 = i7;
                            iG4 = iG4;
                            iG16 = i;
                            iG2 = iG2;
                            iG5 = i30;
                            iG6 = i28;
                            i16 = i29;
                            iG3 = i25;
                            i15 = i33;
                            i21 = i24;
                            i22 = i23;
                            i13 = i35;
                            iG15 = i36;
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
                            hhtVar = new hht(j7, lValueOf3, j8, strQ8, strQ9, lValueOf4, strQ10, strQ11, strQ12, strQ13, i31, numValueOf3, z, strQ14, fhtVar, ehtVar, ghtVar);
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
                            iG21 = i6;
                            iG22 = i7;
                            iG4 = iG4;
                            iG16 = i;
                            iG2 = iG2;
                            iG5 = i30;
                            iG6 = i28;
                            i16 = i29;
                            iG3 = i25;
                            i15 = i33;
                            i21 = i24;
                            i22 = i23;
                            i13 = i35;
                            iG15 = i36;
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
                        hhtVar = new hht(j7, lValueOf3, j8, strQ8, strQ9, lValueOf4, strQ10, strQ11, strQ12, strQ13, i31, numValueOf3, z, strQ14, fhtVar, ehtVar, ghtVar);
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
                        iG21 = i6;
                        iG22 = i7;
                        iG4 = iG4;
                        iG16 = i;
                        iG2 = iG2;
                        iG5 = i30;
                        iG6 = i28;
                        i16 = i29;
                        iG3 = i25;
                        i15 = i33;
                        i21 = i24;
                        i22 = i23;
                        i13 = i35;
                        iG15 = i36;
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
            case 1:
                return a(obj);
            case 2:
                return b(obj);
            default:
                ofu ofuVar2 = (ofu) obj;
                ofuVar2.getClass();
                ufu ufuVarI2 = ofuVar2.i1("SELECT * FROM table_reviews WHERE local_id = ? ");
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
                    qjj qjjVar7 = new qjj((Object) null);
                    qjj qjjVar8 = new qjj((Object) null);
                    qjj qjjVar9 = new qjj((Object) null);
                    qjj qjjVar10 = new qjj((Object) null);
                    qjj qjjVar11 = new qjj((Object) null);
                    qjj qjjVar12 = new qjj((Object) null);
                    while (ufuVarI2.g1()) {
                        int i37 = iG30;
                        int i38 = iG29;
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
                        iG30 = i37;
                        iG29 = i38;
                    }
                    int i39 = iG30;
                    int i40 = iG29;
                    ufuVarI2.reset();
                    ab5Var.o(ofuVar2, qjjVar7);
                    ab5Var.n(ofuVar2, qjjVar8);
                    ab5Var.p(ofuVar2, qjjVar9);
                    ab5Var.q(ofuVar2, qjjVar10);
                    ab5Var.r(ofuVar2, qjjVar11);
                    ab5Var.m(ofuVar2, qjjVar12);
                    if (ufuVarI2.g1()) {
                        long j14 = ufuVarI2.getLong(iG23);
                        Long lValueOf5 = ufuVarI2.isNull(iG24) ? null : Long.valueOf(ufuVarI2.getLong(iG24));
                        long j15 = ufuVarI2.getLong(iG25);
                        String strQ15 = ufuVarI2.Q0(iG26);
                        String strQ16 = ufuVarI2.isNull(iG27) ? null : ufuVarI2.Q0(iG27);
                        Long lValueOf6 = ufuVarI2.isNull(iG28) ? null : Long.valueOf(ufuVarI2.getLong(iG28));
                        String strQ17 = ufuVarI2.isNull(i40) ? null : ufuVarI2.Q0(i40);
                        String strQ18 = ufuVarI2.isNull(i39) ? null : ufuVarI2.Q0(i39);
                        String strQ19 = ufuVarI2.isNull(iG31) ? null : ufuVarI2.Q0(iG31);
                        String strQ20 = ufuVarI2.Q0(iG32);
                        int i41 = (int) ufuVarI2.getLong(iG33);
                        Integer numValueOf4 = ufuVarI2.isNull(iG34) ? null : Integer.valueOf((int) ufuVarI2.getLong(iG34));
                        boolean z2 = ((int) ufuVarI2.getLong(iG35)) != 0;
                        String strQ21 = ufuVarI2.Q0(iG36);
                        if (ufuVarI2.isNull(iG37)) {
                            i8 = iG38;
                            if (ufuVarI2.isNull(i8)) {
                                fhtVar2 = null;
                            }
                            if (ufuVarI2.isNull(iG39)) {
                                i9 = iG40;
                                if (ufuVarI2.isNull(i9)) {
                                    i10 = iG41;
                                    if (ufuVarI2.isNull(i10)) {
                                        i11 = iG42;
                                        if (!ufuVarI2.isNull(i11)) {
                                            ehtVar2 = null;
                                        }
                                        if (ufuVarI2.isNull(iG43)) {
                                            i12 = iG44;
                                            if (!ufuVarI2.isNull(i12)) {
                                                ghtVar2 = null;
                                            }
                                            hhtVar2 = new hht(j14, lValueOf5, j15, strQ15, strQ16, lValueOf6, strQ17, strQ18, strQ19, strQ20, i41, numValueOf4, z2, strQ21, fhtVar2, ehtVar2, ghtVar2);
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
                                            h8hVar = new h8h(hhtVar2, list5, list6, list7, list8, hqtVar2, (List) objC10);
                                        } else {
                                            i12 = iG44;
                                        }
                                        if (ufuVarI2.isNull(iG43)) {
                                            numValueOf2 = null;
                                        } else {
                                            numValueOf2 = Integer.valueOf((int) ufuVarI2.getLong(iG43));
                                        }
                                        if (ufuVarI2.isNull(i12)) {
                                            strQ4 = null;
                                        } else {
                                            strQ4 = ufuVarI2.Q0(i12);
                                        }
                                        ghtVar2 = new ght(numValueOf2, strQ4);
                                        hhtVar2 = new hht(j14, lValueOf5, j15, strQ15, strQ16, lValueOf6, strQ17, strQ18, strQ19, strQ20, i41, numValueOf4, z2, strQ21, fhtVar2, ehtVar2, ghtVar2);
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
                                        h8hVar = new h8h(hhtVar2, list5, list6, list7, list8, hqtVar2, (List) objC10);
                                    }
                                    if (ufuVarI2.isNull(iG39)) {
                                        lValueOf2 = null;
                                    } else {
                                        lValueOf2 = Long.valueOf(ufuVarI2.getLong(iG39));
                                    }
                                    if (ufuVarI2.isNull(i9)) {
                                        strQ5 = null;
                                    } else {
                                        strQ5 = ufuVarI2.Q0(i9);
                                    }
                                    if (ufuVarI2.isNull(i10)) {
                                        strQ6 = null;
                                    } else {
                                        strQ6 = ufuVarI2.Q0(i10);
                                    }
                                    if (ufuVarI2.isNull(i11)) {
                                        strQ7 = null;
                                    } else {
                                        strQ7 = ufuVarI2.Q0(i11);
                                    }
                                    ehtVar2 = new eht(lValueOf2, strQ5, strQ6, strQ7);
                                    if (ufuVarI2.isNull(iG43)) {
                                        i12 = iG44;
                                        if (!ufuVarI2.isNull(i12)) {
                                            ghtVar2 = null;
                                        }
                                        hhtVar2 = new hht(j14, lValueOf5, j15, strQ15, strQ16, lValueOf6, strQ17, strQ18, strQ19, strQ20, i41, numValueOf4, z2, strQ21, fhtVar2, ehtVar2, ghtVar2);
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
                                        h8hVar = new h8h(hhtVar2, list5, list6, list7, list8, hqtVar2, (List) objC10);
                                    } else {
                                        i12 = iG44;
                                    }
                                    if (ufuVarI2.isNull(iG43)) {
                                        numValueOf2 = null;
                                    } else {
                                        numValueOf2 = Integer.valueOf((int) ufuVarI2.getLong(iG43));
                                    }
                                    if (ufuVarI2.isNull(i12)) {
                                        strQ4 = null;
                                    } else {
                                        strQ4 = ufuVarI2.Q0(i12);
                                    }
                                    ghtVar2 = new ght(numValueOf2, strQ4);
                                    hhtVar2 = new hht(j14, lValueOf5, j15, strQ15, strQ16, lValueOf6, strQ17, strQ18, strQ19, strQ20, i41, numValueOf4, z2, strQ21, fhtVar2, ehtVar2, ghtVar2);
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
                                    h8hVar = new h8h(hhtVar2, list5, list6, list7, list8, hqtVar2, (List) objC10);
                                }
                                i11 = iG42;
                                if (ufuVarI2.isNull(iG39)) {
                                    lValueOf2 = null;
                                } else {
                                    lValueOf2 = Long.valueOf(ufuVarI2.getLong(iG39));
                                }
                                if (ufuVarI2.isNull(i9)) {
                                    strQ5 = null;
                                } else {
                                    strQ5 = ufuVarI2.Q0(i9);
                                }
                                if (ufuVarI2.isNull(i10)) {
                                    strQ6 = null;
                                } else {
                                    strQ6 = ufuVarI2.Q0(i10);
                                }
                                if (ufuVarI2.isNull(i11)) {
                                    strQ7 = null;
                                } else {
                                    strQ7 = ufuVarI2.Q0(i11);
                                }
                                ehtVar2 = new eht(lValueOf2, strQ5, strQ6, strQ7);
                                if (ufuVarI2.isNull(iG43)) {
                                    i12 = iG44;
                                    if (!ufuVarI2.isNull(i12)) {
                                        ghtVar2 = null;
                                    }
                                    hhtVar2 = new hht(j14, lValueOf5, j15, strQ15, strQ16, lValueOf6, strQ17, strQ18, strQ19, strQ20, i41, numValueOf4, z2, strQ21, fhtVar2, ehtVar2, ghtVar2);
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
                                    h8hVar = new h8h(hhtVar2, list5, list6, list7, list8, hqtVar2, (List) objC10);
                                } else {
                                    i12 = iG44;
                                }
                                if (ufuVarI2.isNull(iG43)) {
                                    numValueOf2 = null;
                                } else {
                                    numValueOf2 = Integer.valueOf((int) ufuVarI2.getLong(iG43));
                                }
                                if (ufuVarI2.isNull(i12)) {
                                    strQ4 = null;
                                } else {
                                    strQ4 = ufuVarI2.Q0(i12);
                                }
                                ghtVar2 = new ght(numValueOf2, strQ4);
                                hhtVar2 = new hht(j14, lValueOf5, j15, strQ15, strQ16, lValueOf6, strQ17, strQ18, strQ19, strQ20, i41, numValueOf4, z2, strQ21, fhtVar2, ehtVar2, ghtVar2);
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
                                h8hVar = new h8h(hhtVar2, list5, list6, list7, list8, hqtVar2, (List) objC10);
                            } else {
                                i9 = iG40;
                            }
                            i10 = iG41;
                            i11 = iG42;
                            if (ufuVarI2.isNull(iG39)) {
                                lValueOf2 = null;
                            } else {
                                lValueOf2 = Long.valueOf(ufuVarI2.getLong(iG39));
                            }
                            if (ufuVarI2.isNull(i9)) {
                                strQ5 = null;
                            } else {
                                strQ5 = ufuVarI2.Q0(i9);
                            }
                            if (ufuVarI2.isNull(i10)) {
                                strQ6 = null;
                            } else {
                                strQ6 = ufuVarI2.Q0(i10);
                            }
                            if (ufuVarI2.isNull(i11)) {
                                strQ7 = null;
                            } else {
                                strQ7 = ufuVarI2.Q0(i11);
                            }
                            ehtVar2 = new eht(lValueOf2, strQ5, strQ6, strQ7);
                            if (ufuVarI2.isNull(iG43)) {
                                i12 = iG44;
                                if (!ufuVarI2.isNull(i12)) {
                                    ghtVar2 = null;
                                }
                                hhtVar2 = new hht(j14, lValueOf5, j15, strQ15, strQ16, lValueOf6, strQ17, strQ18, strQ19, strQ20, i41, numValueOf4, z2, strQ21, fhtVar2, ehtVar2, ghtVar2);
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
                                h8hVar = new h8h(hhtVar2, list5, list6, list7, list8, hqtVar2, (List) objC10);
                            } else {
                                i12 = iG44;
                            }
                            if (ufuVarI2.isNull(iG43)) {
                                numValueOf2 = null;
                            } else {
                                numValueOf2 = Integer.valueOf((int) ufuVarI2.getLong(iG43));
                            }
                            if (ufuVarI2.isNull(i12)) {
                                strQ4 = null;
                            } else {
                                strQ4 = ufuVarI2.Q0(i12);
                            }
                            ghtVar2 = new ght(numValueOf2, strQ4);
                            hhtVar2 = new hht(j14, lValueOf5, j15, strQ15, strQ16, lValueOf6, strQ17, strQ18, strQ19, strQ20, i41, numValueOf4, z2, strQ21, fhtVar2, ehtVar2, ghtVar2);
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
                            h8hVar = new h8h(hhtVar2, list5, list6, list7, list8, hqtVar2, (List) objC10);
                        } else {
                            i8 = iG38;
                        }
                        fhtVar2 = new fht(ufuVarI2.isNull(iG37) ? null : ufuVarI2.Q0(iG37), ufuVarI2.isNull(i8) ? null : ufuVarI2.Q0(i8));
                        if (ufuVarI2.isNull(iG39)) {
                            i9 = iG40;
                            if (ufuVarI2.isNull(i9)) {
                                i10 = iG41;
                                if (ufuVarI2.isNull(i10)) {
                                    i11 = iG42;
                                    if (!ufuVarI2.isNull(i11)) {
                                        ehtVar2 = null;
                                    }
                                    if (ufuVarI2.isNull(iG43)) {
                                        i12 = iG44;
                                        if (!ufuVarI2.isNull(i12)) {
                                            ghtVar2 = null;
                                        }
                                        hhtVar2 = new hht(j14, lValueOf5, j15, strQ15, strQ16, lValueOf6, strQ17, strQ18, strQ19, strQ20, i41, numValueOf4, z2, strQ21, fhtVar2, ehtVar2, ghtVar2);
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
                                        h8hVar = new h8h(hhtVar2, list5, list6, list7, list8, hqtVar2, (List) objC10);
                                    } else {
                                        i12 = iG44;
                                    }
                                    if (ufuVarI2.isNull(iG43)) {
                                        numValueOf2 = null;
                                    } else {
                                        numValueOf2 = Integer.valueOf((int) ufuVarI2.getLong(iG43));
                                    }
                                    if (ufuVarI2.isNull(i12)) {
                                        strQ4 = null;
                                    } else {
                                        strQ4 = ufuVarI2.Q0(i12);
                                    }
                                    ghtVar2 = new ght(numValueOf2, strQ4);
                                    hhtVar2 = new hht(j14, lValueOf5, j15, strQ15, strQ16, lValueOf6, strQ17, strQ18, strQ19, strQ20, i41, numValueOf4, z2, strQ21, fhtVar2, ehtVar2, ghtVar2);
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
                                    h8hVar = new h8h(hhtVar2, list5, list6, list7, list8, hqtVar2, (List) objC10);
                                }
                                if (ufuVarI2.isNull(iG39)) {
                                    lValueOf2 = null;
                                } else {
                                    lValueOf2 = Long.valueOf(ufuVarI2.getLong(iG39));
                                }
                                if (ufuVarI2.isNull(i9)) {
                                    strQ5 = null;
                                } else {
                                    strQ5 = ufuVarI2.Q0(i9);
                                }
                                if (ufuVarI2.isNull(i10)) {
                                    strQ6 = null;
                                } else {
                                    strQ6 = ufuVarI2.Q0(i10);
                                }
                                if (ufuVarI2.isNull(i11)) {
                                    strQ7 = null;
                                } else {
                                    strQ7 = ufuVarI2.Q0(i11);
                                }
                                ehtVar2 = new eht(lValueOf2, strQ5, strQ6, strQ7);
                                if (ufuVarI2.isNull(iG43)) {
                                    i12 = iG44;
                                    if (!ufuVarI2.isNull(i12)) {
                                        ghtVar2 = null;
                                    }
                                    hhtVar2 = new hht(j14, lValueOf5, j15, strQ15, strQ16, lValueOf6, strQ17, strQ18, strQ19, strQ20, i41, numValueOf4, z2, strQ21, fhtVar2, ehtVar2, ghtVar2);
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
                                    h8hVar = new h8h(hhtVar2, list5, list6, list7, list8, hqtVar2, (List) objC10);
                                } else {
                                    i12 = iG44;
                                }
                                if (ufuVarI2.isNull(iG43)) {
                                    numValueOf2 = null;
                                } else {
                                    numValueOf2 = Integer.valueOf((int) ufuVarI2.getLong(iG43));
                                }
                                if (ufuVarI2.isNull(i12)) {
                                    strQ4 = null;
                                } else {
                                    strQ4 = ufuVarI2.Q0(i12);
                                }
                                ghtVar2 = new ght(numValueOf2, strQ4);
                                hhtVar2 = new hht(j14, lValueOf5, j15, strQ15, strQ16, lValueOf6, strQ17, strQ18, strQ19, strQ20, i41, numValueOf4, z2, strQ21, fhtVar2, ehtVar2, ghtVar2);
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
                                h8hVar = new h8h(hhtVar2, list5, list6, list7, list8, hqtVar2, (List) objC10);
                            }
                            i11 = iG42;
                            if (ufuVarI2.isNull(iG39)) {
                                lValueOf2 = null;
                            } else {
                                lValueOf2 = Long.valueOf(ufuVarI2.getLong(iG39));
                            }
                            if (ufuVarI2.isNull(i9)) {
                                strQ5 = null;
                            } else {
                                strQ5 = ufuVarI2.Q0(i9);
                            }
                            if (ufuVarI2.isNull(i10)) {
                                strQ6 = null;
                            } else {
                                strQ6 = ufuVarI2.Q0(i10);
                            }
                            if (ufuVarI2.isNull(i11)) {
                                strQ7 = null;
                            } else {
                                strQ7 = ufuVarI2.Q0(i11);
                            }
                            ehtVar2 = new eht(lValueOf2, strQ5, strQ6, strQ7);
                            if (ufuVarI2.isNull(iG43)) {
                                i12 = iG44;
                                if (!ufuVarI2.isNull(i12)) {
                                    ghtVar2 = null;
                                }
                                hhtVar2 = new hht(j14, lValueOf5, j15, strQ15, strQ16, lValueOf6, strQ17, strQ18, strQ19, strQ20, i41, numValueOf4, z2, strQ21, fhtVar2, ehtVar2, ghtVar2);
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
                                h8hVar = new h8h(hhtVar2, list5, list6, list7, list8, hqtVar2, (List) objC10);
                            } else {
                                i12 = iG44;
                            }
                            if (ufuVarI2.isNull(iG43)) {
                                numValueOf2 = null;
                            } else {
                                numValueOf2 = Integer.valueOf((int) ufuVarI2.getLong(iG43));
                            }
                            if (ufuVarI2.isNull(i12)) {
                                strQ4 = null;
                            } else {
                                strQ4 = ufuVarI2.Q0(i12);
                            }
                            ghtVar2 = new ght(numValueOf2, strQ4);
                            hhtVar2 = new hht(j14, lValueOf5, j15, strQ15, strQ16, lValueOf6, strQ17, strQ18, strQ19, strQ20, i41, numValueOf4, z2, strQ21, fhtVar2, ehtVar2, ghtVar2);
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
                            h8hVar = new h8h(hhtVar2, list5, list6, list7, list8, hqtVar2, (List) objC10);
                        } else {
                            i9 = iG40;
                        }
                        i10 = iG41;
                        i11 = iG42;
                        if (ufuVarI2.isNull(iG39)) {
                            lValueOf2 = null;
                        } else {
                            lValueOf2 = Long.valueOf(ufuVarI2.getLong(iG39));
                        }
                        if (ufuVarI2.isNull(i9)) {
                            strQ5 = null;
                        } else {
                            strQ5 = ufuVarI2.Q0(i9);
                        }
                        if (ufuVarI2.isNull(i10)) {
                            strQ6 = null;
                        } else {
                            strQ6 = ufuVarI2.Q0(i10);
                        }
                        if (ufuVarI2.isNull(i11)) {
                            strQ7 = null;
                        } else {
                            strQ7 = ufuVarI2.Q0(i11);
                        }
                        ehtVar2 = new eht(lValueOf2, strQ5, strQ6, strQ7);
                        if (ufuVarI2.isNull(iG43)) {
                            i12 = iG44;
                            if (!ufuVarI2.isNull(i12)) {
                                ghtVar2 = null;
                            }
                            hhtVar2 = new hht(j14, lValueOf5, j15, strQ15, strQ16, lValueOf6, strQ17, strQ18, strQ19, strQ20, i41, numValueOf4, z2, strQ21, fhtVar2, ehtVar2, ghtVar2);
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
                            h8hVar = new h8h(hhtVar2, list5, list6, list7, list8, hqtVar2, (List) objC10);
                        } else {
                            i12 = iG44;
                        }
                        if (ufuVarI2.isNull(iG43)) {
                            numValueOf2 = null;
                        } else {
                            numValueOf2 = Integer.valueOf((int) ufuVarI2.getLong(iG43));
                        }
                        if (ufuVarI2.isNull(i12)) {
                            strQ4 = null;
                        } else {
                            strQ4 = ufuVarI2.Q0(i12);
                        }
                        ghtVar2 = new ght(numValueOf2, strQ4);
                        hhtVar2 = new hht(j14, lValueOf5, j15, strQ15, strQ16, lValueOf6, strQ17, strQ18, strQ19, strQ20, i41, numValueOf4, z2, strQ21, fhtVar2, ehtVar2, ghtVar2);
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
                        h8hVar = new h8h(hhtVar2, list5, list6, list7, list8, hqtVar2, (List) objC10);
                    } else {
                        h8hVar = null;
                    }
                    ufuVarI2.close();
                    return h8hVar;
                } catch (Throwable th2) {
                    ufuVarI2.close();
                    throw th2;
                }
        }
    }
}
