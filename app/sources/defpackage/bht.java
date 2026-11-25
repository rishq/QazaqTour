package defpackage;

import com.mapbox.common.HttpHeaders;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class bht implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ long c;
    public final /* synthetic */ dht d;

    public /* synthetic */ bht(long j, dht dhtVar, byte b) {
        this.b = b;
        this.c = j;
        this.d = dhtVar;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:101:0x02f4 A[Catch: all -> 0x00fd, TryCatch #0 {all -> 0x00fd, blocks: (B:3:0x0014, B:4:0x00e0, B:6:0x00e6, B:8:0x00f4, B:11:0x0100, B:13:0x010a, B:14:0x0112, B:16:0x011c, B:17:0x0124, B:19:0x012e, B:20:0x0136, B:22:0x0148, B:24:0x015b, B:25:0x0179, B:27:0x017f, B:31:0x0196, B:36:0x01b2, B:41:0x01c8, B:46:0x01da, B:50:0x01f5, B:54:0x0210, B:59:0x0245, B:64:0x0255, B:66:0x0261, B:72:0x027b, B:76:0x028d, B:81:0x02a2, B:82:0x02aa, B:84:0x02b0, B:86:0x02b8, B:88:0x02c0, B:98:0x02ea, B:102:0x0300, B:106:0x0312, B:110:0x0324, B:115:0x0339, B:116:0x0341, B:118:0x0347, B:123:0x0355, B:127:0x0366, B:131:0x0372, B:132:0x0379, B:135:0x038a, B:137:0x039c, B:139:0x03aa, B:141:0x03b8, B:143:0x03d2, B:144:0x0402, B:145:0x0407, B:146:0x0408, B:147:0x040d, B:148:0x040e, B:149:0x0413, B:150:0x0414, B:151:0x0419, B:152:0x041a, B:153:0x041f, B:130:0x036e, B:126:0x035d, B:114:0x0330, B:109:0x031c, B:105:0x030a, B:101:0x02f4, B:80:0x0299, B:75:0x0285, B:58:0x0235, B:53:0x0204, B:49:0x01e9, B:45:0x01d3, B:40:0x01bd, B:35:0x01ab, B:30:0x018c), top: B:158:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:104:0x0306  */
    /* JADX WARN: Code duplicated, block: B:105:0x030a A[Catch: all -> 0x00fd, TryCatch #0 {all -> 0x00fd, blocks: (B:3:0x0014, B:4:0x00e0, B:6:0x00e6, B:8:0x00f4, B:11:0x0100, B:13:0x010a, B:14:0x0112, B:16:0x011c, B:17:0x0124, B:19:0x012e, B:20:0x0136, B:22:0x0148, B:24:0x015b, B:25:0x0179, B:27:0x017f, B:31:0x0196, B:36:0x01b2, B:41:0x01c8, B:46:0x01da, B:50:0x01f5, B:54:0x0210, B:59:0x0245, B:64:0x0255, B:66:0x0261, B:72:0x027b, B:76:0x028d, B:81:0x02a2, B:82:0x02aa, B:84:0x02b0, B:86:0x02b8, B:88:0x02c0, B:98:0x02ea, B:102:0x0300, B:106:0x0312, B:110:0x0324, B:115:0x0339, B:116:0x0341, B:118:0x0347, B:123:0x0355, B:127:0x0366, B:131:0x0372, B:132:0x0379, B:135:0x038a, B:137:0x039c, B:139:0x03aa, B:141:0x03b8, B:143:0x03d2, B:144:0x0402, B:145:0x0407, B:146:0x0408, B:147:0x040d, B:148:0x040e, B:149:0x0413, B:150:0x0414, B:151:0x0419, B:152:0x041a, B:153:0x041f, B:130:0x036e, B:126:0x035d, B:114:0x0330, B:109:0x031c, B:105:0x030a, B:101:0x02f4, B:80:0x0299, B:75:0x0285, B:58:0x0235, B:53:0x0204, B:49:0x01e9, B:45:0x01d3, B:40:0x01bd, B:35:0x01ab, B:30:0x018c), top: B:158:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:108:0x0318  */
    /* JADX WARN: Code duplicated, block: B:109:0x031c A[Catch: all -> 0x00fd, TryCatch #0 {all -> 0x00fd, blocks: (B:3:0x0014, B:4:0x00e0, B:6:0x00e6, B:8:0x00f4, B:11:0x0100, B:13:0x010a, B:14:0x0112, B:16:0x011c, B:17:0x0124, B:19:0x012e, B:20:0x0136, B:22:0x0148, B:24:0x015b, B:25:0x0179, B:27:0x017f, B:31:0x0196, B:36:0x01b2, B:41:0x01c8, B:46:0x01da, B:50:0x01f5, B:54:0x0210, B:59:0x0245, B:64:0x0255, B:66:0x0261, B:72:0x027b, B:76:0x028d, B:81:0x02a2, B:82:0x02aa, B:84:0x02b0, B:86:0x02b8, B:88:0x02c0, B:98:0x02ea, B:102:0x0300, B:106:0x0312, B:110:0x0324, B:115:0x0339, B:116:0x0341, B:118:0x0347, B:123:0x0355, B:127:0x0366, B:131:0x0372, B:132:0x0379, B:135:0x038a, B:137:0x039c, B:139:0x03aa, B:141:0x03b8, B:143:0x03d2, B:144:0x0402, B:145:0x0407, B:146:0x0408, B:147:0x040d, B:148:0x040e, B:149:0x0413, B:150:0x0414, B:151:0x0419, B:152:0x041a, B:153:0x041f, B:130:0x036e, B:126:0x035d, B:114:0x0330, B:109:0x031c, B:105:0x030a, B:101:0x02f4, B:80:0x0299, B:75:0x0285, B:58:0x0235, B:53:0x0204, B:49:0x01e9, B:45:0x01d3, B:40:0x01bd, B:35:0x01ab, B:30:0x018c), top: B:158:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:112:0x032a  */
    /* JADX WARN: Code duplicated, block: B:114:0x0330 A[Catch: all -> 0x00fd, TryCatch #0 {all -> 0x00fd, blocks: (B:3:0x0014, B:4:0x00e0, B:6:0x00e6, B:8:0x00f4, B:11:0x0100, B:13:0x010a, B:14:0x0112, B:16:0x011c, B:17:0x0124, B:19:0x012e, B:20:0x0136, B:22:0x0148, B:24:0x015b, B:25:0x0179, B:27:0x017f, B:31:0x0196, B:36:0x01b2, B:41:0x01c8, B:46:0x01da, B:50:0x01f5, B:54:0x0210, B:59:0x0245, B:64:0x0255, B:66:0x0261, B:72:0x027b, B:76:0x028d, B:81:0x02a2, B:82:0x02aa, B:84:0x02b0, B:86:0x02b8, B:88:0x02c0, B:98:0x02ea, B:102:0x0300, B:106:0x0312, B:110:0x0324, B:115:0x0339, B:116:0x0341, B:118:0x0347, B:123:0x0355, B:127:0x0366, B:131:0x0372, B:132:0x0379, B:135:0x038a, B:137:0x039c, B:139:0x03aa, B:141:0x03b8, B:143:0x03d2, B:144:0x0402, B:145:0x0407, B:146:0x0408, B:147:0x040d, B:148:0x040e, B:149:0x0413, B:150:0x0414, B:151:0x0419, B:152:0x041a, B:153:0x041f, B:130:0x036e, B:126:0x035d, B:114:0x0330, B:109:0x031c, B:105:0x030a, B:101:0x02f4, B:80:0x0299, B:75:0x0285, B:58:0x0235, B:53:0x0204, B:49:0x01e9, B:45:0x01d3, B:40:0x01bd, B:35:0x01ab, B:30:0x018c), top: B:158:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:118:0x0347 A[Catch: all -> 0x00fd, TryCatch #0 {all -> 0x00fd, blocks: (B:3:0x0014, B:4:0x00e0, B:6:0x00e6, B:8:0x00f4, B:11:0x0100, B:13:0x010a, B:14:0x0112, B:16:0x011c, B:17:0x0124, B:19:0x012e, B:20:0x0136, B:22:0x0148, B:24:0x015b, B:25:0x0179, B:27:0x017f, B:31:0x0196, B:36:0x01b2, B:41:0x01c8, B:46:0x01da, B:50:0x01f5, B:54:0x0210, B:59:0x0245, B:64:0x0255, B:66:0x0261, B:72:0x027b, B:76:0x028d, B:81:0x02a2, B:82:0x02aa, B:84:0x02b0, B:86:0x02b8, B:88:0x02c0, B:98:0x02ea, B:102:0x0300, B:106:0x0312, B:110:0x0324, B:115:0x0339, B:116:0x0341, B:118:0x0347, B:123:0x0355, B:127:0x0366, B:131:0x0372, B:132:0x0379, B:135:0x038a, B:137:0x039c, B:139:0x03aa, B:141:0x03b8, B:143:0x03d2, B:144:0x0402, B:145:0x0407, B:146:0x0408, B:147:0x040d, B:148:0x040e, B:149:0x0413, B:150:0x0414, B:151:0x0419, B:152:0x041a, B:153:0x041f, B:130:0x036e, B:126:0x035d, B:114:0x0330, B:109:0x031c, B:105:0x030a, B:101:0x02f4, B:80:0x0299, B:75:0x0285, B:58:0x0235, B:53:0x0204, B:49:0x01e9, B:45:0x01d3, B:40:0x01bd, B:35:0x01ab, B:30:0x018c), top: B:158:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:120:0x034f  */
    /* JADX WARN: Code duplicated, block: B:121:0x0350  */
    /* JADX WARN: Code duplicated, block: B:122:0x0353  */
    /* JADX WARN: Code duplicated, block: B:125:0x035b  */
    /* JADX WARN: Code duplicated, block: B:126:0x035d A[Catch: all -> 0x00fd, TryCatch #0 {all -> 0x00fd, blocks: (B:3:0x0014, B:4:0x00e0, B:6:0x00e6, B:8:0x00f4, B:11:0x0100, B:13:0x010a, B:14:0x0112, B:16:0x011c, B:17:0x0124, B:19:0x012e, B:20:0x0136, B:22:0x0148, B:24:0x015b, B:25:0x0179, B:27:0x017f, B:31:0x0196, B:36:0x01b2, B:41:0x01c8, B:46:0x01da, B:50:0x01f5, B:54:0x0210, B:59:0x0245, B:64:0x0255, B:66:0x0261, B:72:0x027b, B:76:0x028d, B:81:0x02a2, B:82:0x02aa, B:84:0x02b0, B:86:0x02b8, B:88:0x02c0, B:98:0x02ea, B:102:0x0300, B:106:0x0312, B:110:0x0324, B:115:0x0339, B:116:0x0341, B:118:0x0347, B:123:0x0355, B:127:0x0366, B:131:0x0372, B:132:0x0379, B:135:0x038a, B:137:0x039c, B:139:0x03aa, B:141:0x03b8, B:143:0x03d2, B:144:0x0402, B:145:0x0407, B:146:0x0408, B:147:0x040d, B:148:0x040e, B:149:0x0413, B:150:0x0414, B:151:0x0419, B:152:0x041a, B:153:0x041f, B:130:0x036e, B:126:0x035d, B:114:0x0330, B:109:0x031c, B:105:0x030a, B:101:0x02f4, B:80:0x0299, B:75:0x0285, B:58:0x0235, B:53:0x0204, B:49:0x01e9, B:45:0x01d3, B:40:0x01bd, B:35:0x01ab, B:30:0x018c), top: B:158:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:129:0x036c  */
    /* JADX WARN: Code duplicated, block: B:130:0x036e A[Catch: all -> 0x00fd, TryCatch #0 {all -> 0x00fd, blocks: (B:3:0x0014, B:4:0x00e0, B:6:0x00e6, B:8:0x00f4, B:11:0x0100, B:13:0x010a, B:14:0x0112, B:16:0x011c, B:17:0x0124, B:19:0x012e, B:20:0x0136, B:22:0x0148, B:24:0x015b, B:25:0x0179, B:27:0x017f, B:31:0x0196, B:36:0x01b2, B:41:0x01c8, B:46:0x01da, B:50:0x01f5, B:54:0x0210, B:59:0x0245, B:64:0x0255, B:66:0x0261, B:72:0x027b, B:76:0x028d, B:81:0x02a2, B:82:0x02aa, B:84:0x02b0, B:86:0x02b8, B:88:0x02c0, B:98:0x02ea, B:102:0x0300, B:106:0x0312, B:110:0x0324, B:115:0x0339, B:116:0x0341, B:118:0x0347, B:123:0x0355, B:127:0x0366, B:131:0x0372, B:132:0x0379, B:135:0x038a, B:137:0x039c, B:139:0x03aa, B:141:0x03b8, B:143:0x03d2, B:144:0x0402, B:145:0x0407, B:146:0x0408, B:147:0x040d, B:148:0x040e, B:149:0x0413, B:150:0x0414, B:151:0x0419, B:152:0x041a, B:153:0x041f, B:130:0x036e, B:126:0x035d, B:114:0x0330, B:109:0x031c, B:105:0x030a, B:101:0x02f4, B:80:0x0299, B:75:0x0285, B:58:0x0235, B:53:0x0204, B:49:0x01e9, B:45:0x01d3, B:40:0x01bd, B:35:0x01ab, B:30:0x018c), top: B:158:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:135:0x038a A[Catch: all -> 0x00fd, TRY_ENTER, TryCatch #0 {all -> 0x00fd, blocks: (B:3:0x0014, B:4:0x00e0, B:6:0x00e6, B:8:0x00f4, B:11:0x0100, B:13:0x010a, B:14:0x0112, B:16:0x011c, B:17:0x0124, B:19:0x012e, B:20:0x0136, B:22:0x0148, B:24:0x015b, B:25:0x0179, B:27:0x017f, B:31:0x0196, B:36:0x01b2, B:41:0x01c8, B:46:0x01da, B:50:0x01f5, B:54:0x0210, B:59:0x0245, B:64:0x0255, B:66:0x0261, B:72:0x027b, B:76:0x028d, B:81:0x02a2, B:82:0x02aa, B:84:0x02b0, B:86:0x02b8, B:88:0x02c0, B:98:0x02ea, B:102:0x0300, B:106:0x0312, B:110:0x0324, B:115:0x0339, B:116:0x0341, B:118:0x0347, B:123:0x0355, B:127:0x0366, B:131:0x0372, B:132:0x0379, B:135:0x038a, B:137:0x039c, B:139:0x03aa, B:141:0x03b8, B:143:0x03d2, B:144:0x0402, B:145:0x0407, B:146:0x0408, B:147:0x040d, B:148:0x040e, B:149:0x0413, B:150:0x0414, B:151:0x0419, B:152:0x041a, B:153:0x041f, B:130:0x036e, B:126:0x035d, B:114:0x0330, B:109:0x031c, B:105:0x030a, B:101:0x02f4, B:80:0x0299, B:75:0x0285, B:58:0x0235, B:53:0x0204, B:49:0x01e9, B:45:0x01d3, B:40:0x01bd, B:35:0x01ab, B:30:0x018c), top: B:158:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:137:0x039c A[Catch: all -> 0x00fd, TryCatch #0 {all -> 0x00fd, blocks: (B:3:0x0014, B:4:0x00e0, B:6:0x00e6, B:8:0x00f4, B:11:0x0100, B:13:0x010a, B:14:0x0112, B:16:0x011c, B:17:0x0124, B:19:0x012e, B:20:0x0136, B:22:0x0148, B:24:0x015b, B:25:0x0179, B:27:0x017f, B:31:0x0196, B:36:0x01b2, B:41:0x01c8, B:46:0x01da, B:50:0x01f5, B:54:0x0210, B:59:0x0245, B:64:0x0255, B:66:0x0261, B:72:0x027b, B:76:0x028d, B:81:0x02a2, B:82:0x02aa, B:84:0x02b0, B:86:0x02b8, B:88:0x02c0, B:98:0x02ea, B:102:0x0300, B:106:0x0312, B:110:0x0324, B:115:0x0339, B:116:0x0341, B:118:0x0347, B:123:0x0355, B:127:0x0366, B:131:0x0372, B:132:0x0379, B:135:0x038a, B:137:0x039c, B:139:0x03aa, B:141:0x03b8, B:143:0x03d2, B:144:0x0402, B:145:0x0407, B:146:0x0408, B:147:0x040d, B:148:0x040e, B:149:0x0413, B:150:0x0414, B:151:0x0419, B:152:0x041a, B:153:0x041f, B:130:0x036e, B:126:0x035d, B:114:0x0330, B:109:0x031c, B:105:0x030a, B:101:0x02f4, B:80:0x0299, B:75:0x0285, B:58:0x0235, B:53:0x0204, B:49:0x01e9, B:45:0x01d3, B:40:0x01bd, B:35:0x01ab, B:30:0x018c), top: B:158:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:139:0x03aa A[Catch: all -> 0x00fd, TryCatch #0 {all -> 0x00fd, blocks: (B:3:0x0014, B:4:0x00e0, B:6:0x00e6, B:8:0x00f4, B:11:0x0100, B:13:0x010a, B:14:0x0112, B:16:0x011c, B:17:0x0124, B:19:0x012e, B:20:0x0136, B:22:0x0148, B:24:0x015b, B:25:0x0179, B:27:0x017f, B:31:0x0196, B:36:0x01b2, B:41:0x01c8, B:46:0x01da, B:50:0x01f5, B:54:0x0210, B:59:0x0245, B:64:0x0255, B:66:0x0261, B:72:0x027b, B:76:0x028d, B:81:0x02a2, B:82:0x02aa, B:84:0x02b0, B:86:0x02b8, B:88:0x02c0, B:98:0x02ea, B:102:0x0300, B:106:0x0312, B:110:0x0324, B:115:0x0339, B:116:0x0341, B:118:0x0347, B:123:0x0355, B:127:0x0366, B:131:0x0372, B:132:0x0379, B:135:0x038a, B:137:0x039c, B:139:0x03aa, B:141:0x03b8, B:143:0x03d2, B:144:0x0402, B:145:0x0407, B:146:0x0408, B:147:0x040d, B:148:0x040e, B:149:0x0413, B:150:0x0414, B:151:0x0419, B:152:0x041a, B:153:0x041f, B:130:0x036e, B:126:0x035d, B:114:0x0330, B:109:0x031c, B:105:0x030a, B:101:0x02f4, B:80:0x0299, B:75:0x0285, B:58:0x0235, B:53:0x0204, B:49:0x01e9, B:45:0x01d3, B:40:0x01bd, B:35:0x01ab, B:30:0x018c), top: B:158:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:141:0x03b8 A[Catch: all -> 0x00fd, TryCatch #0 {all -> 0x00fd, blocks: (B:3:0x0014, B:4:0x00e0, B:6:0x00e6, B:8:0x00f4, B:11:0x0100, B:13:0x010a, B:14:0x0112, B:16:0x011c, B:17:0x0124, B:19:0x012e, B:20:0x0136, B:22:0x0148, B:24:0x015b, B:25:0x0179, B:27:0x017f, B:31:0x0196, B:36:0x01b2, B:41:0x01c8, B:46:0x01da, B:50:0x01f5, B:54:0x0210, B:59:0x0245, B:64:0x0255, B:66:0x0261, B:72:0x027b, B:76:0x028d, B:81:0x02a2, B:82:0x02aa, B:84:0x02b0, B:86:0x02b8, B:88:0x02c0, B:98:0x02ea, B:102:0x0300, B:106:0x0312, B:110:0x0324, B:115:0x0339, B:116:0x0341, B:118:0x0347, B:123:0x0355, B:127:0x0366, B:131:0x0372, B:132:0x0379, B:135:0x038a, B:137:0x039c, B:139:0x03aa, B:141:0x03b8, B:143:0x03d2, B:144:0x0402, B:145:0x0407, B:146:0x0408, B:147:0x040d, B:148:0x040e, B:149:0x0413, B:150:0x0414, B:151:0x0419, B:152:0x041a, B:153:0x041f, B:130:0x036e, B:126:0x035d, B:114:0x0330, B:109:0x031c, B:105:0x030a, B:101:0x02f4, B:80:0x0299, B:75:0x0285, B:58:0x0235, B:53:0x0204, B:49:0x01e9, B:45:0x01d3, B:40:0x01bd, B:35:0x01ab, B:30:0x018c), top: B:158:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:143:0x03d2 A[Catch: all -> 0x00fd, LOOP:1: B:25:0x0179->B:143:0x03d2, LOOP_END, TryCatch #0 {all -> 0x00fd, blocks: (B:3:0x0014, B:4:0x00e0, B:6:0x00e6, B:8:0x00f4, B:11:0x0100, B:13:0x010a, B:14:0x0112, B:16:0x011c, B:17:0x0124, B:19:0x012e, B:20:0x0136, B:22:0x0148, B:24:0x015b, B:25:0x0179, B:27:0x017f, B:31:0x0196, B:36:0x01b2, B:41:0x01c8, B:46:0x01da, B:50:0x01f5, B:54:0x0210, B:59:0x0245, B:64:0x0255, B:66:0x0261, B:72:0x027b, B:76:0x028d, B:81:0x02a2, B:82:0x02aa, B:84:0x02b0, B:86:0x02b8, B:88:0x02c0, B:98:0x02ea, B:102:0x0300, B:106:0x0312, B:110:0x0324, B:115:0x0339, B:116:0x0341, B:118:0x0347, B:123:0x0355, B:127:0x0366, B:131:0x0372, B:132:0x0379, B:135:0x038a, B:137:0x039c, B:139:0x03aa, B:141:0x03b8, B:143:0x03d2, B:144:0x0402, B:145:0x0407, B:146:0x0408, B:147:0x040d, B:148:0x040e, B:149:0x0413, B:150:0x0414, B:151:0x0419, B:152:0x041a, B:153:0x041f, B:130:0x036e, B:126:0x035d, B:114:0x0330, B:109:0x031c, B:105:0x030a, B:101:0x02f4, B:80:0x0299, B:75:0x0285, B:58:0x0235, B:53:0x0204, B:49:0x01e9, B:45:0x01d3, B:40:0x01bd, B:35:0x01ab, B:30:0x018c), top: B:158:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:166:0x041a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:167:0x0414 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:168:0x040e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:169:0x0408 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:170:0x0402 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x02b0 A[Catch: all -> 0x00fd, TryCatch #0 {all -> 0x00fd, blocks: (B:3:0x0014, B:4:0x00e0, B:6:0x00e6, B:8:0x00f4, B:11:0x0100, B:13:0x010a, B:14:0x0112, B:16:0x011c, B:17:0x0124, B:19:0x012e, B:20:0x0136, B:22:0x0148, B:24:0x015b, B:25:0x0179, B:27:0x017f, B:31:0x0196, B:36:0x01b2, B:41:0x01c8, B:46:0x01da, B:50:0x01f5, B:54:0x0210, B:59:0x0245, B:64:0x0255, B:66:0x0261, B:72:0x027b, B:76:0x028d, B:81:0x02a2, B:82:0x02aa, B:84:0x02b0, B:86:0x02b8, B:88:0x02c0, B:98:0x02ea, B:102:0x0300, B:106:0x0312, B:110:0x0324, B:115:0x0339, B:116:0x0341, B:118:0x0347, B:123:0x0355, B:127:0x0366, B:131:0x0372, B:132:0x0379, B:135:0x038a, B:137:0x039c, B:139:0x03aa, B:141:0x03b8, B:143:0x03d2, B:144:0x0402, B:145:0x0407, B:146:0x0408, B:147:0x040d, B:148:0x040e, B:149:0x0413, B:150:0x0414, B:151:0x0419, B:152:0x041a, B:153:0x041f, B:130:0x036e, B:126:0x035d, B:114:0x0330, B:109:0x031c, B:105:0x030a, B:101:0x02f4, B:80:0x0299, B:75:0x0285, B:58:0x0235, B:53:0x0204, B:49:0x01e9, B:45:0x01d3, B:40:0x01bd, B:35:0x01ab, B:30:0x018c), top: B:158:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x02b8 A[Catch: all -> 0x00fd, TryCatch #0 {all -> 0x00fd, blocks: (B:3:0x0014, B:4:0x00e0, B:6:0x00e6, B:8:0x00f4, B:11:0x0100, B:13:0x010a, B:14:0x0112, B:16:0x011c, B:17:0x0124, B:19:0x012e, B:20:0x0136, B:22:0x0148, B:24:0x015b, B:25:0x0179, B:27:0x017f, B:31:0x0196, B:36:0x01b2, B:41:0x01c8, B:46:0x01da, B:50:0x01f5, B:54:0x0210, B:59:0x0245, B:64:0x0255, B:66:0x0261, B:72:0x027b, B:76:0x028d, B:81:0x02a2, B:82:0x02aa, B:84:0x02b0, B:86:0x02b8, B:88:0x02c0, B:98:0x02ea, B:102:0x0300, B:106:0x0312, B:110:0x0324, B:115:0x0339, B:116:0x0341, B:118:0x0347, B:123:0x0355, B:127:0x0366, B:131:0x0372, B:132:0x0379, B:135:0x038a, B:137:0x039c, B:139:0x03aa, B:141:0x03b8, B:143:0x03d2, B:144:0x0402, B:145:0x0407, B:146:0x0408, B:147:0x040d, B:148:0x040e, B:149:0x0413, B:150:0x0414, B:151:0x0419, B:152:0x041a, B:153:0x041f, B:130:0x036e, B:126:0x035d, B:114:0x0330, B:109:0x031c, B:105:0x030a, B:101:0x02f4, B:80:0x0299, B:75:0x0285, B:58:0x0235, B:53:0x0204, B:49:0x01e9, B:45:0x01d3, B:40:0x01bd, B:35:0x01ab, B:30:0x018c), top: B:158:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x02c0 A[Catch: all -> 0x00fd, TryCatch #0 {all -> 0x00fd, blocks: (B:3:0x0014, B:4:0x00e0, B:6:0x00e6, B:8:0x00f4, B:11:0x0100, B:13:0x010a, B:14:0x0112, B:16:0x011c, B:17:0x0124, B:19:0x012e, B:20:0x0136, B:22:0x0148, B:24:0x015b, B:25:0x0179, B:27:0x017f, B:31:0x0196, B:36:0x01b2, B:41:0x01c8, B:46:0x01da, B:50:0x01f5, B:54:0x0210, B:59:0x0245, B:64:0x0255, B:66:0x0261, B:72:0x027b, B:76:0x028d, B:81:0x02a2, B:82:0x02aa, B:84:0x02b0, B:86:0x02b8, B:88:0x02c0, B:98:0x02ea, B:102:0x0300, B:106:0x0312, B:110:0x0324, B:115:0x0339, B:116:0x0341, B:118:0x0347, B:123:0x0355, B:127:0x0366, B:131:0x0372, B:132:0x0379, B:135:0x038a, B:137:0x039c, B:139:0x03aa, B:141:0x03b8, B:143:0x03d2, B:144:0x0402, B:145:0x0407, B:146:0x0408, B:147:0x040d, B:148:0x040e, B:149:0x0413, B:150:0x0414, B:151:0x0419, B:152:0x041a, B:153:0x041f, B:130:0x036e, B:126:0x035d, B:114:0x0330, B:109:0x031c, B:105:0x030a, B:101:0x02f4, B:80:0x0299, B:75:0x0285, B:58:0x0235, B:53:0x0204, B:49:0x01e9, B:45:0x01d3, B:40:0x01bd, B:35:0x01ab, B:30:0x018c), top: B:158:0x0014 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:91:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:93:0x02db  */
    /* JADX WARN: Code duplicated, block: B:95:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:97:0x02e5  */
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
        dht dhtVar = this.d;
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
            dhtVar.o(ofuVar, qjjVar);
            dhtVar.n(ofuVar, qjjVar2);
            dhtVar.p(ofuVar, qjjVar3);
            dhtVar.q(ofuVar, qjjVar4);
            dhtVar.r(ofuVar, qjjVar5);
            dhtVar.m(ofuVar, qjjVar6);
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
        dht dhtVar = this.d;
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
            dhtVar.o(ofuVar, qjjVar);
            dhtVar.n(ofuVar, qjjVar2);
            dhtVar.p(ofuVar, qjjVar3);
            dhtVar.q(ofuVar, qjjVar4);
            dhtVar.r(ofuVar, qjjVar5);
            dhtVar.m(ofuVar, qjjVar6);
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
    /* JADX WARN: Code duplicated, block: B:101:0x02b0 A[Catch: all -> 0x0115, TryCatch #0 {all -> 0x0115, blocks: (B:5:0x004d, B:6:0x00f7, B:8:0x00fd, B:10:0x010a, B:14:0x011a, B:16:0x0124, B:17:0x012c, B:19:0x0136, B:20:0x013e, B:22:0x0148, B:23:0x0150, B:25:0x0162, B:27:0x016f, B:29:0x0192, B:33:0x01a9, B:37:0x01c0, B:42:0x01d6, B:47:0x01e8, B:52:0x01fa, B:57:0x020c, B:62:0x0230, B:67:0x023f, B:69:0x024b, B:75:0x025b, B:79:0x0267, B:83:0x0273, B:84:0x027b, B:86:0x0281, B:88:0x0289, B:90:0x0291, B:98:0x02a8, B:102:0x02b8, B:106:0x02c4, B:110:0x02d0, B:114:0x02dc, B:115:0x02e4, B:117:0x02ea, B:122:0x02f8, B:126:0x0309, B:130:0x0315, B:131:0x031c, B:133:0x032d, B:135:0x033b, B:137:0x0349, B:139:0x0357, B:141:0x0371, B:142:0x037f, B:143:0x0386, B:144:0x0387, B:145:0x038e, B:146:0x038f, B:147:0x0396, B:148:0x0397, B:149:0x039e, B:150:0x039f, B:151:0x03a6, B:129:0x0311, B:125:0x0300, B:113:0x02d8, B:109:0x02cc, B:105:0x02c0, B:101:0x02b0, B:82:0x026f, B:78:0x0263, B:61:0x0224, B:56:0x0205, B:51:0x01f3, B:46:0x01e1, B:41:0x01cb, B:36:0x01ba, B:32:0x019f), top: B:318:0x004d }] */
    /* JADX WARN: Code duplicated, block: B:104:0x02be  */
    /* JADX WARN: Code duplicated, block: B:105:0x02c0 A[Catch: all -> 0x0115, TryCatch #0 {all -> 0x0115, blocks: (B:5:0x004d, B:6:0x00f7, B:8:0x00fd, B:10:0x010a, B:14:0x011a, B:16:0x0124, B:17:0x012c, B:19:0x0136, B:20:0x013e, B:22:0x0148, B:23:0x0150, B:25:0x0162, B:27:0x016f, B:29:0x0192, B:33:0x01a9, B:37:0x01c0, B:42:0x01d6, B:47:0x01e8, B:52:0x01fa, B:57:0x020c, B:62:0x0230, B:67:0x023f, B:69:0x024b, B:75:0x025b, B:79:0x0267, B:83:0x0273, B:84:0x027b, B:86:0x0281, B:88:0x0289, B:90:0x0291, B:98:0x02a8, B:102:0x02b8, B:106:0x02c4, B:110:0x02d0, B:114:0x02dc, B:115:0x02e4, B:117:0x02ea, B:122:0x02f8, B:126:0x0309, B:130:0x0315, B:131:0x031c, B:133:0x032d, B:135:0x033b, B:137:0x0349, B:139:0x0357, B:141:0x0371, B:142:0x037f, B:143:0x0386, B:144:0x0387, B:145:0x038e, B:146:0x038f, B:147:0x0396, B:148:0x0397, B:149:0x039e, B:150:0x039f, B:151:0x03a6, B:129:0x0311, B:125:0x0300, B:113:0x02d8, B:109:0x02cc, B:105:0x02c0, B:101:0x02b0, B:82:0x026f, B:78:0x0263, B:61:0x0224, B:56:0x0205, B:51:0x01f3, B:46:0x01e1, B:41:0x01cb, B:36:0x01ba, B:32:0x019f), top: B:318:0x004d }] */
    /* JADX WARN: Code duplicated, block: B:108:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:109:0x02cc A[Catch: all -> 0x0115, TryCatch #0 {all -> 0x0115, blocks: (B:5:0x004d, B:6:0x00f7, B:8:0x00fd, B:10:0x010a, B:14:0x011a, B:16:0x0124, B:17:0x012c, B:19:0x0136, B:20:0x013e, B:22:0x0148, B:23:0x0150, B:25:0x0162, B:27:0x016f, B:29:0x0192, B:33:0x01a9, B:37:0x01c0, B:42:0x01d6, B:47:0x01e8, B:52:0x01fa, B:57:0x020c, B:62:0x0230, B:67:0x023f, B:69:0x024b, B:75:0x025b, B:79:0x0267, B:83:0x0273, B:84:0x027b, B:86:0x0281, B:88:0x0289, B:90:0x0291, B:98:0x02a8, B:102:0x02b8, B:106:0x02c4, B:110:0x02d0, B:114:0x02dc, B:115:0x02e4, B:117:0x02ea, B:122:0x02f8, B:126:0x0309, B:130:0x0315, B:131:0x031c, B:133:0x032d, B:135:0x033b, B:137:0x0349, B:139:0x0357, B:141:0x0371, B:142:0x037f, B:143:0x0386, B:144:0x0387, B:145:0x038e, B:146:0x038f, B:147:0x0396, B:148:0x0397, B:149:0x039e, B:150:0x039f, B:151:0x03a6, B:129:0x0311, B:125:0x0300, B:113:0x02d8, B:109:0x02cc, B:105:0x02c0, B:101:0x02b0, B:82:0x026f, B:78:0x0263, B:61:0x0224, B:56:0x0205, B:51:0x01f3, B:46:0x01e1, B:41:0x01cb, B:36:0x01ba, B:32:0x019f), top: B:318:0x004d }] */
    /* JADX WARN: Code duplicated, block: B:112:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:113:0x02d8 A[Catch: all -> 0x0115, TryCatch #0 {all -> 0x0115, blocks: (B:5:0x004d, B:6:0x00f7, B:8:0x00fd, B:10:0x010a, B:14:0x011a, B:16:0x0124, B:17:0x012c, B:19:0x0136, B:20:0x013e, B:22:0x0148, B:23:0x0150, B:25:0x0162, B:27:0x016f, B:29:0x0192, B:33:0x01a9, B:37:0x01c0, B:42:0x01d6, B:47:0x01e8, B:52:0x01fa, B:57:0x020c, B:62:0x0230, B:67:0x023f, B:69:0x024b, B:75:0x025b, B:79:0x0267, B:83:0x0273, B:84:0x027b, B:86:0x0281, B:88:0x0289, B:90:0x0291, B:98:0x02a8, B:102:0x02b8, B:106:0x02c4, B:110:0x02d0, B:114:0x02dc, B:115:0x02e4, B:117:0x02ea, B:122:0x02f8, B:126:0x0309, B:130:0x0315, B:131:0x031c, B:133:0x032d, B:135:0x033b, B:137:0x0349, B:139:0x0357, B:141:0x0371, B:142:0x037f, B:143:0x0386, B:144:0x0387, B:145:0x038e, B:146:0x038f, B:147:0x0396, B:148:0x0397, B:149:0x039e, B:150:0x039f, B:151:0x03a6, B:129:0x0311, B:125:0x0300, B:113:0x02d8, B:109:0x02cc, B:105:0x02c0, B:101:0x02b0, B:82:0x026f, B:78:0x0263, B:61:0x0224, B:56:0x0205, B:51:0x01f3, B:46:0x01e1, B:41:0x01cb, B:36:0x01ba, B:32:0x019f), top: B:318:0x004d }] */
    /* JADX WARN: Code duplicated, block: B:117:0x02ea A[Catch: all -> 0x0115, TryCatch #0 {all -> 0x0115, blocks: (B:5:0x004d, B:6:0x00f7, B:8:0x00fd, B:10:0x010a, B:14:0x011a, B:16:0x0124, B:17:0x012c, B:19:0x0136, B:20:0x013e, B:22:0x0148, B:23:0x0150, B:25:0x0162, B:27:0x016f, B:29:0x0192, B:33:0x01a9, B:37:0x01c0, B:42:0x01d6, B:47:0x01e8, B:52:0x01fa, B:57:0x020c, B:62:0x0230, B:67:0x023f, B:69:0x024b, B:75:0x025b, B:79:0x0267, B:83:0x0273, B:84:0x027b, B:86:0x0281, B:88:0x0289, B:90:0x0291, B:98:0x02a8, B:102:0x02b8, B:106:0x02c4, B:110:0x02d0, B:114:0x02dc, B:115:0x02e4, B:117:0x02ea, B:122:0x02f8, B:126:0x0309, B:130:0x0315, B:131:0x031c, B:133:0x032d, B:135:0x033b, B:137:0x0349, B:139:0x0357, B:141:0x0371, B:142:0x037f, B:143:0x0386, B:144:0x0387, B:145:0x038e, B:146:0x038f, B:147:0x0396, B:148:0x0397, B:149:0x039e, B:150:0x039f, B:151:0x03a6, B:129:0x0311, B:125:0x0300, B:113:0x02d8, B:109:0x02cc, B:105:0x02c0, B:101:0x02b0, B:82:0x026f, B:78:0x0263, B:61:0x0224, B:56:0x0205, B:51:0x01f3, B:46:0x01e1, B:41:0x01cb, B:36:0x01ba, B:32:0x019f), top: B:318:0x004d }] */
    /* JADX WARN: Code duplicated, block: B:119:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:120:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:121:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:124:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:125:0x0300 A[Catch: all -> 0x0115, TryCatch #0 {all -> 0x0115, blocks: (B:5:0x004d, B:6:0x00f7, B:8:0x00fd, B:10:0x010a, B:14:0x011a, B:16:0x0124, B:17:0x012c, B:19:0x0136, B:20:0x013e, B:22:0x0148, B:23:0x0150, B:25:0x0162, B:27:0x016f, B:29:0x0192, B:33:0x01a9, B:37:0x01c0, B:42:0x01d6, B:47:0x01e8, B:52:0x01fa, B:57:0x020c, B:62:0x0230, B:67:0x023f, B:69:0x024b, B:75:0x025b, B:79:0x0267, B:83:0x0273, B:84:0x027b, B:86:0x0281, B:88:0x0289, B:90:0x0291, B:98:0x02a8, B:102:0x02b8, B:106:0x02c4, B:110:0x02d0, B:114:0x02dc, B:115:0x02e4, B:117:0x02ea, B:122:0x02f8, B:126:0x0309, B:130:0x0315, B:131:0x031c, B:133:0x032d, B:135:0x033b, B:137:0x0349, B:139:0x0357, B:141:0x0371, B:142:0x037f, B:143:0x0386, B:144:0x0387, B:145:0x038e, B:146:0x038f, B:147:0x0396, B:148:0x0397, B:149:0x039e, B:150:0x039f, B:151:0x03a6, B:129:0x0311, B:125:0x0300, B:113:0x02d8, B:109:0x02cc, B:105:0x02c0, B:101:0x02b0, B:82:0x026f, B:78:0x0263, B:61:0x0224, B:56:0x0205, B:51:0x01f3, B:46:0x01e1, B:41:0x01cb, B:36:0x01ba, B:32:0x019f), top: B:318:0x004d }] */
    /* JADX WARN: Code duplicated, block: B:128:0x030f  */
    /* JADX WARN: Code duplicated, block: B:129:0x0311 A[Catch: all -> 0x0115, TryCatch #0 {all -> 0x0115, blocks: (B:5:0x004d, B:6:0x00f7, B:8:0x00fd, B:10:0x010a, B:14:0x011a, B:16:0x0124, B:17:0x012c, B:19:0x0136, B:20:0x013e, B:22:0x0148, B:23:0x0150, B:25:0x0162, B:27:0x016f, B:29:0x0192, B:33:0x01a9, B:37:0x01c0, B:42:0x01d6, B:47:0x01e8, B:52:0x01fa, B:57:0x020c, B:62:0x0230, B:67:0x023f, B:69:0x024b, B:75:0x025b, B:79:0x0267, B:83:0x0273, B:84:0x027b, B:86:0x0281, B:88:0x0289, B:90:0x0291, B:98:0x02a8, B:102:0x02b8, B:106:0x02c4, B:110:0x02d0, B:114:0x02dc, B:115:0x02e4, B:117:0x02ea, B:122:0x02f8, B:126:0x0309, B:130:0x0315, B:131:0x031c, B:133:0x032d, B:135:0x033b, B:137:0x0349, B:139:0x0357, B:141:0x0371, B:142:0x037f, B:143:0x0386, B:144:0x0387, B:145:0x038e, B:146:0x038f, B:147:0x0396, B:148:0x0397, B:149:0x039e, B:150:0x039f, B:151:0x03a6, B:129:0x0311, B:125:0x0300, B:113:0x02d8, B:109:0x02cc, B:105:0x02c0, B:101:0x02b0, B:82:0x026f, B:78:0x0263, B:61:0x0224, B:56:0x0205, B:51:0x01f3, B:46:0x01e1, B:41:0x01cb, B:36:0x01ba, B:32:0x019f), top: B:318:0x004d }] */
    /* JADX WARN: Code duplicated, block: B:133:0x032d A[Catch: all -> 0x0115, TryCatch #0 {all -> 0x0115, blocks: (B:5:0x004d, B:6:0x00f7, B:8:0x00fd, B:10:0x010a, B:14:0x011a, B:16:0x0124, B:17:0x012c, B:19:0x0136, B:20:0x013e, B:22:0x0148, B:23:0x0150, B:25:0x0162, B:27:0x016f, B:29:0x0192, B:33:0x01a9, B:37:0x01c0, B:42:0x01d6, B:47:0x01e8, B:52:0x01fa, B:57:0x020c, B:62:0x0230, B:67:0x023f, B:69:0x024b, B:75:0x025b, B:79:0x0267, B:83:0x0273, B:84:0x027b, B:86:0x0281, B:88:0x0289, B:90:0x0291, B:98:0x02a8, B:102:0x02b8, B:106:0x02c4, B:110:0x02d0, B:114:0x02dc, B:115:0x02e4, B:117:0x02ea, B:122:0x02f8, B:126:0x0309, B:130:0x0315, B:131:0x031c, B:133:0x032d, B:135:0x033b, B:137:0x0349, B:139:0x0357, B:141:0x0371, B:142:0x037f, B:143:0x0386, B:144:0x0387, B:145:0x038e, B:146:0x038f, B:147:0x0396, B:148:0x0397, B:149:0x039e, B:150:0x039f, B:151:0x03a6, B:129:0x0311, B:125:0x0300, B:113:0x02d8, B:109:0x02cc, B:105:0x02c0, B:101:0x02b0, B:82:0x026f, B:78:0x0263, B:61:0x0224, B:56:0x0205, B:51:0x01f3, B:46:0x01e1, B:41:0x01cb, B:36:0x01ba, B:32:0x019f), top: B:318:0x004d }] */
    /* JADX WARN: Code duplicated, block: B:135:0x033b A[Catch: all -> 0x0115, TryCatch #0 {all -> 0x0115, blocks: (B:5:0x004d, B:6:0x00f7, B:8:0x00fd, B:10:0x010a, B:14:0x011a, B:16:0x0124, B:17:0x012c, B:19:0x0136, B:20:0x013e, B:22:0x0148, B:23:0x0150, B:25:0x0162, B:27:0x016f, B:29:0x0192, B:33:0x01a9, B:37:0x01c0, B:42:0x01d6, B:47:0x01e8, B:52:0x01fa, B:57:0x020c, B:62:0x0230, B:67:0x023f, B:69:0x024b, B:75:0x025b, B:79:0x0267, B:83:0x0273, B:84:0x027b, B:86:0x0281, B:88:0x0289, B:90:0x0291, B:98:0x02a8, B:102:0x02b8, B:106:0x02c4, B:110:0x02d0, B:114:0x02dc, B:115:0x02e4, B:117:0x02ea, B:122:0x02f8, B:126:0x0309, B:130:0x0315, B:131:0x031c, B:133:0x032d, B:135:0x033b, B:137:0x0349, B:139:0x0357, B:141:0x0371, B:142:0x037f, B:143:0x0386, B:144:0x0387, B:145:0x038e, B:146:0x038f, B:147:0x0396, B:148:0x0397, B:149:0x039e, B:150:0x039f, B:151:0x03a6, B:129:0x0311, B:125:0x0300, B:113:0x02d8, B:109:0x02cc, B:105:0x02c0, B:101:0x02b0, B:82:0x026f, B:78:0x0263, B:61:0x0224, B:56:0x0205, B:51:0x01f3, B:46:0x01e1, B:41:0x01cb, B:36:0x01ba, B:32:0x019f), top: B:318:0x004d }] */
    /* JADX WARN: Code duplicated, block: B:137:0x0349 A[Catch: all -> 0x0115, TryCatch #0 {all -> 0x0115, blocks: (B:5:0x004d, B:6:0x00f7, B:8:0x00fd, B:10:0x010a, B:14:0x011a, B:16:0x0124, B:17:0x012c, B:19:0x0136, B:20:0x013e, B:22:0x0148, B:23:0x0150, B:25:0x0162, B:27:0x016f, B:29:0x0192, B:33:0x01a9, B:37:0x01c0, B:42:0x01d6, B:47:0x01e8, B:52:0x01fa, B:57:0x020c, B:62:0x0230, B:67:0x023f, B:69:0x024b, B:75:0x025b, B:79:0x0267, B:83:0x0273, B:84:0x027b, B:86:0x0281, B:88:0x0289, B:90:0x0291, B:98:0x02a8, B:102:0x02b8, B:106:0x02c4, B:110:0x02d0, B:114:0x02dc, B:115:0x02e4, B:117:0x02ea, B:122:0x02f8, B:126:0x0309, B:130:0x0315, B:131:0x031c, B:133:0x032d, B:135:0x033b, B:137:0x0349, B:139:0x0357, B:141:0x0371, B:142:0x037f, B:143:0x0386, B:144:0x0387, B:145:0x038e, B:146:0x038f, B:147:0x0396, B:148:0x0397, B:149:0x039e, B:150:0x039f, B:151:0x03a6, B:129:0x0311, B:125:0x0300, B:113:0x02d8, B:109:0x02cc, B:105:0x02c0, B:101:0x02b0, B:82:0x026f, B:78:0x0263, B:61:0x0224, B:56:0x0205, B:51:0x01f3, B:46:0x01e1, B:41:0x01cb, B:36:0x01ba, B:32:0x019f), top: B:318:0x004d }] */
    /* JADX WARN: Code duplicated, block: B:139:0x0357 A[Catch: all -> 0x0115, TryCatch #0 {all -> 0x0115, blocks: (B:5:0x004d, B:6:0x00f7, B:8:0x00fd, B:10:0x010a, B:14:0x011a, B:16:0x0124, B:17:0x012c, B:19:0x0136, B:20:0x013e, B:22:0x0148, B:23:0x0150, B:25:0x0162, B:27:0x016f, B:29:0x0192, B:33:0x01a9, B:37:0x01c0, B:42:0x01d6, B:47:0x01e8, B:52:0x01fa, B:57:0x020c, B:62:0x0230, B:67:0x023f, B:69:0x024b, B:75:0x025b, B:79:0x0267, B:83:0x0273, B:84:0x027b, B:86:0x0281, B:88:0x0289, B:90:0x0291, B:98:0x02a8, B:102:0x02b8, B:106:0x02c4, B:110:0x02d0, B:114:0x02dc, B:115:0x02e4, B:117:0x02ea, B:122:0x02f8, B:126:0x0309, B:130:0x0315, B:131:0x031c, B:133:0x032d, B:135:0x033b, B:137:0x0349, B:139:0x0357, B:141:0x0371, B:142:0x037f, B:143:0x0386, B:144:0x0387, B:145:0x038e, B:146:0x038f, B:147:0x0396, B:148:0x0397, B:149:0x039e, B:150:0x039f, B:151:0x03a6, B:129:0x0311, B:125:0x0300, B:113:0x02d8, B:109:0x02cc, B:105:0x02c0, B:101:0x02b0, B:82:0x026f, B:78:0x0263, B:61:0x0224, B:56:0x0205, B:51:0x01f3, B:46:0x01e1, B:41:0x01cb, B:36:0x01ba, B:32:0x019f), top: B:318:0x004d }] */
    /* JADX WARN: Code duplicated, block: B:141:0x0371 A[Catch: all -> 0x0115, TryCatch #0 {all -> 0x0115, blocks: (B:5:0x004d, B:6:0x00f7, B:8:0x00fd, B:10:0x010a, B:14:0x011a, B:16:0x0124, B:17:0x012c, B:19:0x0136, B:20:0x013e, B:22:0x0148, B:23:0x0150, B:25:0x0162, B:27:0x016f, B:29:0x0192, B:33:0x01a9, B:37:0x01c0, B:42:0x01d6, B:47:0x01e8, B:52:0x01fa, B:57:0x020c, B:62:0x0230, B:67:0x023f, B:69:0x024b, B:75:0x025b, B:79:0x0267, B:83:0x0273, B:84:0x027b, B:86:0x0281, B:88:0x0289, B:90:0x0291, B:98:0x02a8, B:102:0x02b8, B:106:0x02c4, B:110:0x02d0, B:114:0x02dc, B:115:0x02e4, B:117:0x02ea, B:122:0x02f8, B:126:0x0309, B:130:0x0315, B:131:0x031c, B:133:0x032d, B:135:0x033b, B:137:0x0349, B:139:0x0357, B:141:0x0371, B:142:0x037f, B:143:0x0386, B:144:0x0387, B:145:0x038e, B:146:0x038f, B:147:0x0396, B:148:0x0397, B:149:0x039e, B:150:0x039f, B:151:0x03a6, B:129:0x0311, B:125:0x0300, B:113:0x02d8, B:109:0x02cc, B:105:0x02c0, B:101:0x02b0, B:82:0x026f, B:78:0x0263, B:61:0x0224, B:56:0x0205, B:51:0x01f3, B:46:0x01e1, B:41:0x01cb, B:36:0x01ba, B:32:0x019f), top: B:318:0x004d }] */
    /* JADX WARN: Code duplicated, block: B:142:0x037f A[Catch: all -> 0x0115, TryCatch #0 {all -> 0x0115, blocks: (B:5:0x004d, B:6:0x00f7, B:8:0x00fd, B:10:0x010a, B:14:0x011a, B:16:0x0124, B:17:0x012c, B:19:0x0136, B:20:0x013e, B:22:0x0148, B:23:0x0150, B:25:0x0162, B:27:0x016f, B:29:0x0192, B:33:0x01a9, B:37:0x01c0, B:42:0x01d6, B:47:0x01e8, B:52:0x01fa, B:57:0x020c, B:62:0x0230, B:67:0x023f, B:69:0x024b, B:75:0x025b, B:79:0x0267, B:83:0x0273, B:84:0x027b, B:86:0x0281, B:88:0x0289, B:90:0x0291, B:98:0x02a8, B:102:0x02b8, B:106:0x02c4, B:110:0x02d0, B:114:0x02dc, B:115:0x02e4, B:117:0x02ea, B:122:0x02f8, B:126:0x0309, B:130:0x0315, B:131:0x031c, B:133:0x032d, B:135:0x033b, B:137:0x0349, B:139:0x0357, B:141:0x0371, B:142:0x037f, B:143:0x0386, B:144:0x0387, B:145:0x038e, B:146:0x038f, B:147:0x0396, B:148:0x0397, B:149:0x039e, B:150:0x039f, B:151:0x03a6, B:129:0x0311, B:125:0x0300, B:113:0x02d8, B:109:0x02cc, B:105:0x02c0, B:101:0x02b0, B:82:0x026f, B:78:0x0263, B:61:0x0224, B:56:0x0205, B:51:0x01f3, B:46:0x01e1, B:41:0x01cb, B:36:0x01ba, B:32:0x019f), top: B:318:0x004d }] */
    /* JADX WARN: Code duplicated, block: B:144:0x0387 A[Catch: all -> 0x0115, TryCatch #0 {all -> 0x0115, blocks: (B:5:0x004d, B:6:0x00f7, B:8:0x00fd, B:10:0x010a, B:14:0x011a, B:16:0x0124, B:17:0x012c, B:19:0x0136, B:20:0x013e, B:22:0x0148, B:23:0x0150, B:25:0x0162, B:27:0x016f, B:29:0x0192, B:33:0x01a9, B:37:0x01c0, B:42:0x01d6, B:47:0x01e8, B:52:0x01fa, B:57:0x020c, B:62:0x0230, B:67:0x023f, B:69:0x024b, B:75:0x025b, B:79:0x0267, B:83:0x0273, B:84:0x027b, B:86:0x0281, B:88:0x0289, B:90:0x0291, B:98:0x02a8, B:102:0x02b8, B:106:0x02c4, B:110:0x02d0, B:114:0x02dc, B:115:0x02e4, B:117:0x02ea, B:122:0x02f8, B:126:0x0309, B:130:0x0315, B:131:0x031c, B:133:0x032d, B:135:0x033b, B:137:0x0349, B:139:0x0357, B:141:0x0371, B:142:0x037f, B:143:0x0386, B:144:0x0387, B:145:0x038e, B:146:0x038f, B:147:0x0396, B:148:0x0397, B:149:0x039e, B:150:0x039f, B:151:0x03a6, B:129:0x0311, B:125:0x0300, B:113:0x02d8, B:109:0x02cc, B:105:0x02c0, B:101:0x02b0, B:82:0x026f, B:78:0x0263, B:61:0x0224, B:56:0x0205, B:51:0x01f3, B:46:0x01e1, B:41:0x01cb, B:36:0x01ba, B:32:0x019f), top: B:318:0x004d }] */
    /* JADX WARN: Code duplicated, block: B:146:0x038f A[Catch: all -> 0x0115, TryCatch #0 {all -> 0x0115, blocks: (B:5:0x004d, B:6:0x00f7, B:8:0x00fd, B:10:0x010a, B:14:0x011a, B:16:0x0124, B:17:0x012c, B:19:0x0136, B:20:0x013e, B:22:0x0148, B:23:0x0150, B:25:0x0162, B:27:0x016f, B:29:0x0192, B:33:0x01a9, B:37:0x01c0, B:42:0x01d6, B:47:0x01e8, B:52:0x01fa, B:57:0x020c, B:62:0x0230, B:67:0x023f, B:69:0x024b, B:75:0x025b, B:79:0x0267, B:83:0x0273, B:84:0x027b, B:86:0x0281, B:88:0x0289, B:90:0x0291, B:98:0x02a8, B:102:0x02b8, B:106:0x02c4, B:110:0x02d0, B:114:0x02dc, B:115:0x02e4, B:117:0x02ea, B:122:0x02f8, B:126:0x0309, B:130:0x0315, B:131:0x031c, B:133:0x032d, B:135:0x033b, B:137:0x0349, B:139:0x0357, B:141:0x0371, B:142:0x037f, B:143:0x0386, B:144:0x0387, B:145:0x038e, B:146:0x038f, B:147:0x0396, B:148:0x0397, B:149:0x039e, B:150:0x039f, B:151:0x03a6, B:129:0x0311, B:125:0x0300, B:113:0x02d8, B:109:0x02cc, B:105:0x02c0, B:101:0x02b0, B:82:0x026f, B:78:0x0263, B:61:0x0224, B:56:0x0205, B:51:0x01f3, B:46:0x01e1, B:41:0x01cb, B:36:0x01ba, B:32:0x019f), top: B:318:0x004d }] */
    /* JADX WARN: Code duplicated, block: B:148:0x0397 A[Catch: all -> 0x0115, TryCatch #0 {all -> 0x0115, blocks: (B:5:0x004d, B:6:0x00f7, B:8:0x00fd, B:10:0x010a, B:14:0x011a, B:16:0x0124, B:17:0x012c, B:19:0x0136, B:20:0x013e, B:22:0x0148, B:23:0x0150, B:25:0x0162, B:27:0x016f, B:29:0x0192, B:33:0x01a9, B:37:0x01c0, B:42:0x01d6, B:47:0x01e8, B:52:0x01fa, B:57:0x020c, B:62:0x0230, B:67:0x023f, B:69:0x024b, B:75:0x025b, B:79:0x0267, B:83:0x0273, B:84:0x027b, B:86:0x0281, B:88:0x0289, B:90:0x0291, B:98:0x02a8, B:102:0x02b8, B:106:0x02c4, B:110:0x02d0, B:114:0x02dc, B:115:0x02e4, B:117:0x02ea, B:122:0x02f8, B:126:0x0309, B:130:0x0315, B:131:0x031c, B:133:0x032d, B:135:0x033b, B:137:0x0349, B:139:0x0357, B:141:0x0371, B:142:0x037f, B:143:0x0386, B:144:0x0387, B:145:0x038e, B:146:0x038f, B:147:0x0396, B:148:0x0397, B:149:0x039e, B:150:0x039f, B:151:0x03a6, B:129:0x0311, B:125:0x0300, B:113:0x02d8, B:109:0x02cc, B:105:0x02c0, B:101:0x02b0, B:82:0x026f, B:78:0x0263, B:61:0x0224, B:56:0x0205, B:51:0x01f3, B:46:0x01e1, B:41:0x01cb, B:36:0x01ba, B:32:0x019f), top: B:318:0x004d }] */
    /* JADX WARN: Code duplicated, block: B:150:0x039f A[Catch: all -> 0x0115, TryCatch #0 {all -> 0x0115, blocks: (B:5:0x004d, B:6:0x00f7, B:8:0x00fd, B:10:0x010a, B:14:0x011a, B:16:0x0124, B:17:0x012c, B:19:0x0136, B:20:0x013e, B:22:0x0148, B:23:0x0150, B:25:0x0162, B:27:0x016f, B:29:0x0192, B:33:0x01a9, B:37:0x01c0, B:42:0x01d6, B:47:0x01e8, B:52:0x01fa, B:57:0x020c, B:62:0x0230, B:67:0x023f, B:69:0x024b, B:75:0x025b, B:79:0x0267, B:83:0x0273, B:84:0x027b, B:86:0x0281, B:88:0x0289, B:90:0x0291, B:98:0x02a8, B:102:0x02b8, B:106:0x02c4, B:110:0x02d0, B:114:0x02dc, B:115:0x02e4, B:117:0x02ea, B:122:0x02f8, B:126:0x0309, B:130:0x0315, B:131:0x031c, B:133:0x032d, B:135:0x033b, B:137:0x0349, B:139:0x0357, B:141:0x0371, B:142:0x037f, B:143:0x0386, B:144:0x0387, B:145:0x038e, B:146:0x038f, B:147:0x0396, B:148:0x0397, B:149:0x039e, B:150:0x039f, B:151:0x03a6, B:129:0x0311, B:125:0x0300, B:113:0x02d8, B:109:0x02cc, B:105:0x02c0, B:101:0x02b0, B:82:0x026f, B:78:0x0263, B:61:0x0224, B:56:0x0205, B:51:0x01f3, B:46:0x01e1, B:41:0x01cb, B:36:0x01ba, B:32:0x019f), top: B:318:0x004d }] */
    /* JADX WARN: Code duplicated, block: B:245:0x0639 A[Catch: all -> 0x049a, TryCatch #1 {all -> 0x049a, blocks: (B:162:0x03d2, B:163:0x047c, B:165:0x0482, B:167:0x048f, B:171:0x049f, B:173:0x04a9, B:174:0x04b1, B:176:0x04bb, B:177:0x04c3, B:179:0x04cd, B:180:0x04d5, B:182:0x04e7, B:184:0x04f4, B:185:0x0516, B:187:0x051c, B:191:0x0533, B:195:0x054a, B:200:0x0560, B:205:0x0572, B:210:0x0586, B:215:0x059a, B:220:0x05cf, B:225:0x05de, B:227:0x05ea, B:233:0x0604, B:237:0x0616, B:242:0x062b, B:243:0x0633, B:245:0x0639, B:247:0x0641, B:249:0x0649, B:259:0x0673, B:263:0x0689, B:267:0x069b, B:271:0x06ad, B:276:0x06c2, B:277:0x06ca, B:279:0x06d0, B:284:0x06de, B:288:0x06ef, B:292:0x06fb, B:293:0x0702, B:295:0x0711, B:297:0x071f, B:299:0x072d, B:301:0x073b, B:303:0x0755, B:304:0x078b, B:305:0x0792, B:306:0x0793, B:307:0x079a, B:308:0x079b, B:309:0x07a2, B:310:0x07a3, B:311:0x07aa, B:312:0x07ab, B:313:0x07b2, B:291:0x06f7, B:287:0x06e6, B:275:0x06b9, B:270:0x06a5, B:266:0x0693, B:262:0x067d, B:241:0x0622, B:236:0x060e, B:219:0x05bf, B:214:0x0593, B:209:0x057f, B:204:0x056b, B:199:0x0555, B:194:0x0544, B:190:0x0529), top: B:319:0x03d2 }] */
    /* JADX WARN: Code duplicated, block: B:247:0x0641 A[Catch: all -> 0x049a, TryCatch #1 {all -> 0x049a, blocks: (B:162:0x03d2, B:163:0x047c, B:165:0x0482, B:167:0x048f, B:171:0x049f, B:173:0x04a9, B:174:0x04b1, B:176:0x04bb, B:177:0x04c3, B:179:0x04cd, B:180:0x04d5, B:182:0x04e7, B:184:0x04f4, B:185:0x0516, B:187:0x051c, B:191:0x0533, B:195:0x054a, B:200:0x0560, B:205:0x0572, B:210:0x0586, B:215:0x059a, B:220:0x05cf, B:225:0x05de, B:227:0x05ea, B:233:0x0604, B:237:0x0616, B:242:0x062b, B:243:0x0633, B:245:0x0639, B:247:0x0641, B:249:0x0649, B:259:0x0673, B:263:0x0689, B:267:0x069b, B:271:0x06ad, B:276:0x06c2, B:277:0x06ca, B:279:0x06d0, B:284:0x06de, B:288:0x06ef, B:292:0x06fb, B:293:0x0702, B:295:0x0711, B:297:0x071f, B:299:0x072d, B:301:0x073b, B:303:0x0755, B:304:0x078b, B:305:0x0792, B:306:0x0793, B:307:0x079a, B:308:0x079b, B:309:0x07a2, B:310:0x07a3, B:311:0x07aa, B:312:0x07ab, B:313:0x07b2, B:291:0x06f7, B:287:0x06e6, B:275:0x06b9, B:270:0x06a5, B:266:0x0693, B:262:0x067d, B:241:0x0622, B:236:0x060e, B:219:0x05bf, B:214:0x0593, B:209:0x057f, B:204:0x056b, B:199:0x0555, B:194:0x0544, B:190:0x0529), top: B:319:0x03d2 }] */
    /* JADX WARN: Code duplicated, block: B:249:0x0649 A[Catch: all -> 0x049a, TryCatch #1 {all -> 0x049a, blocks: (B:162:0x03d2, B:163:0x047c, B:165:0x0482, B:167:0x048f, B:171:0x049f, B:173:0x04a9, B:174:0x04b1, B:176:0x04bb, B:177:0x04c3, B:179:0x04cd, B:180:0x04d5, B:182:0x04e7, B:184:0x04f4, B:185:0x0516, B:187:0x051c, B:191:0x0533, B:195:0x054a, B:200:0x0560, B:205:0x0572, B:210:0x0586, B:215:0x059a, B:220:0x05cf, B:225:0x05de, B:227:0x05ea, B:233:0x0604, B:237:0x0616, B:242:0x062b, B:243:0x0633, B:245:0x0639, B:247:0x0641, B:249:0x0649, B:259:0x0673, B:263:0x0689, B:267:0x069b, B:271:0x06ad, B:276:0x06c2, B:277:0x06ca, B:279:0x06d0, B:284:0x06de, B:288:0x06ef, B:292:0x06fb, B:293:0x0702, B:295:0x0711, B:297:0x071f, B:299:0x072d, B:301:0x073b, B:303:0x0755, B:304:0x078b, B:305:0x0792, B:306:0x0793, B:307:0x079a, B:308:0x079b, B:309:0x07a2, B:310:0x07a3, B:311:0x07aa, B:312:0x07ab, B:313:0x07b2, B:291:0x06f7, B:287:0x06e6, B:275:0x06b9, B:270:0x06a5, B:266:0x0693, B:262:0x067d, B:241:0x0622, B:236:0x060e, B:219:0x05bf, B:214:0x0593, B:209:0x057f, B:204:0x056b, B:199:0x0555, B:194:0x0544, B:190:0x0529), top: B:319:0x03d2 }] */
    /* JADX WARN: Code duplicated, block: B:251:0x0653  */
    /* JADX WARN: Code duplicated, block: B:252:0x0654  */
    /* JADX WARN: Code duplicated, block: B:254:0x0664  */
    /* JADX WARN: Code duplicated, block: B:256:0x0669  */
    /* JADX WARN: Code duplicated, block: B:258:0x066e  */
    /* JADX WARN: Code duplicated, block: B:261:0x0679  */
    /* JADX WARN: Code duplicated, block: B:262:0x067d A[Catch: all -> 0x049a, TryCatch #1 {all -> 0x049a, blocks: (B:162:0x03d2, B:163:0x047c, B:165:0x0482, B:167:0x048f, B:171:0x049f, B:173:0x04a9, B:174:0x04b1, B:176:0x04bb, B:177:0x04c3, B:179:0x04cd, B:180:0x04d5, B:182:0x04e7, B:184:0x04f4, B:185:0x0516, B:187:0x051c, B:191:0x0533, B:195:0x054a, B:200:0x0560, B:205:0x0572, B:210:0x0586, B:215:0x059a, B:220:0x05cf, B:225:0x05de, B:227:0x05ea, B:233:0x0604, B:237:0x0616, B:242:0x062b, B:243:0x0633, B:245:0x0639, B:247:0x0641, B:249:0x0649, B:259:0x0673, B:263:0x0689, B:267:0x069b, B:271:0x06ad, B:276:0x06c2, B:277:0x06ca, B:279:0x06d0, B:284:0x06de, B:288:0x06ef, B:292:0x06fb, B:293:0x0702, B:295:0x0711, B:297:0x071f, B:299:0x072d, B:301:0x073b, B:303:0x0755, B:304:0x078b, B:305:0x0792, B:306:0x0793, B:307:0x079a, B:308:0x079b, B:309:0x07a2, B:310:0x07a3, B:311:0x07aa, B:312:0x07ab, B:313:0x07b2, B:291:0x06f7, B:287:0x06e6, B:275:0x06b9, B:270:0x06a5, B:266:0x0693, B:262:0x067d, B:241:0x0622, B:236:0x060e, B:219:0x05bf, B:214:0x0593, B:209:0x057f, B:204:0x056b, B:199:0x0555, B:194:0x0544, B:190:0x0529), top: B:319:0x03d2 }] */
    /* JADX WARN: Code duplicated, block: B:265:0x068f  */
    /* JADX WARN: Code duplicated, block: B:266:0x0693 A[Catch: all -> 0x049a, TryCatch #1 {all -> 0x049a, blocks: (B:162:0x03d2, B:163:0x047c, B:165:0x0482, B:167:0x048f, B:171:0x049f, B:173:0x04a9, B:174:0x04b1, B:176:0x04bb, B:177:0x04c3, B:179:0x04cd, B:180:0x04d5, B:182:0x04e7, B:184:0x04f4, B:185:0x0516, B:187:0x051c, B:191:0x0533, B:195:0x054a, B:200:0x0560, B:205:0x0572, B:210:0x0586, B:215:0x059a, B:220:0x05cf, B:225:0x05de, B:227:0x05ea, B:233:0x0604, B:237:0x0616, B:242:0x062b, B:243:0x0633, B:245:0x0639, B:247:0x0641, B:249:0x0649, B:259:0x0673, B:263:0x0689, B:267:0x069b, B:271:0x06ad, B:276:0x06c2, B:277:0x06ca, B:279:0x06d0, B:284:0x06de, B:288:0x06ef, B:292:0x06fb, B:293:0x0702, B:295:0x0711, B:297:0x071f, B:299:0x072d, B:301:0x073b, B:303:0x0755, B:304:0x078b, B:305:0x0792, B:306:0x0793, B:307:0x079a, B:308:0x079b, B:309:0x07a2, B:310:0x07a3, B:311:0x07aa, B:312:0x07ab, B:313:0x07b2, B:291:0x06f7, B:287:0x06e6, B:275:0x06b9, B:270:0x06a5, B:266:0x0693, B:262:0x067d, B:241:0x0622, B:236:0x060e, B:219:0x05bf, B:214:0x0593, B:209:0x057f, B:204:0x056b, B:199:0x0555, B:194:0x0544, B:190:0x0529), top: B:319:0x03d2 }] */
    /* JADX WARN: Code duplicated, block: B:269:0x06a1  */
    /* JADX WARN: Code duplicated, block: B:270:0x06a5 A[Catch: all -> 0x049a, TryCatch #1 {all -> 0x049a, blocks: (B:162:0x03d2, B:163:0x047c, B:165:0x0482, B:167:0x048f, B:171:0x049f, B:173:0x04a9, B:174:0x04b1, B:176:0x04bb, B:177:0x04c3, B:179:0x04cd, B:180:0x04d5, B:182:0x04e7, B:184:0x04f4, B:185:0x0516, B:187:0x051c, B:191:0x0533, B:195:0x054a, B:200:0x0560, B:205:0x0572, B:210:0x0586, B:215:0x059a, B:220:0x05cf, B:225:0x05de, B:227:0x05ea, B:233:0x0604, B:237:0x0616, B:242:0x062b, B:243:0x0633, B:245:0x0639, B:247:0x0641, B:249:0x0649, B:259:0x0673, B:263:0x0689, B:267:0x069b, B:271:0x06ad, B:276:0x06c2, B:277:0x06ca, B:279:0x06d0, B:284:0x06de, B:288:0x06ef, B:292:0x06fb, B:293:0x0702, B:295:0x0711, B:297:0x071f, B:299:0x072d, B:301:0x073b, B:303:0x0755, B:304:0x078b, B:305:0x0792, B:306:0x0793, B:307:0x079a, B:308:0x079b, B:309:0x07a2, B:310:0x07a3, B:311:0x07aa, B:312:0x07ab, B:313:0x07b2, B:291:0x06f7, B:287:0x06e6, B:275:0x06b9, B:270:0x06a5, B:266:0x0693, B:262:0x067d, B:241:0x0622, B:236:0x060e, B:219:0x05bf, B:214:0x0593, B:209:0x057f, B:204:0x056b, B:199:0x0555, B:194:0x0544, B:190:0x0529), top: B:319:0x03d2 }] */
    /* JADX WARN: Code duplicated, block: B:273:0x06b3  */
    /* JADX WARN: Code duplicated, block: B:275:0x06b9 A[Catch: all -> 0x049a, TryCatch #1 {all -> 0x049a, blocks: (B:162:0x03d2, B:163:0x047c, B:165:0x0482, B:167:0x048f, B:171:0x049f, B:173:0x04a9, B:174:0x04b1, B:176:0x04bb, B:177:0x04c3, B:179:0x04cd, B:180:0x04d5, B:182:0x04e7, B:184:0x04f4, B:185:0x0516, B:187:0x051c, B:191:0x0533, B:195:0x054a, B:200:0x0560, B:205:0x0572, B:210:0x0586, B:215:0x059a, B:220:0x05cf, B:225:0x05de, B:227:0x05ea, B:233:0x0604, B:237:0x0616, B:242:0x062b, B:243:0x0633, B:245:0x0639, B:247:0x0641, B:249:0x0649, B:259:0x0673, B:263:0x0689, B:267:0x069b, B:271:0x06ad, B:276:0x06c2, B:277:0x06ca, B:279:0x06d0, B:284:0x06de, B:288:0x06ef, B:292:0x06fb, B:293:0x0702, B:295:0x0711, B:297:0x071f, B:299:0x072d, B:301:0x073b, B:303:0x0755, B:304:0x078b, B:305:0x0792, B:306:0x0793, B:307:0x079a, B:308:0x079b, B:309:0x07a2, B:310:0x07a3, B:311:0x07aa, B:312:0x07ab, B:313:0x07b2, B:291:0x06f7, B:287:0x06e6, B:275:0x06b9, B:270:0x06a5, B:266:0x0693, B:262:0x067d, B:241:0x0622, B:236:0x060e, B:219:0x05bf, B:214:0x0593, B:209:0x057f, B:204:0x056b, B:199:0x0555, B:194:0x0544, B:190:0x0529), top: B:319:0x03d2 }] */
    /* JADX WARN: Code duplicated, block: B:279:0x06d0 A[Catch: all -> 0x049a, TryCatch #1 {all -> 0x049a, blocks: (B:162:0x03d2, B:163:0x047c, B:165:0x0482, B:167:0x048f, B:171:0x049f, B:173:0x04a9, B:174:0x04b1, B:176:0x04bb, B:177:0x04c3, B:179:0x04cd, B:180:0x04d5, B:182:0x04e7, B:184:0x04f4, B:185:0x0516, B:187:0x051c, B:191:0x0533, B:195:0x054a, B:200:0x0560, B:205:0x0572, B:210:0x0586, B:215:0x059a, B:220:0x05cf, B:225:0x05de, B:227:0x05ea, B:233:0x0604, B:237:0x0616, B:242:0x062b, B:243:0x0633, B:245:0x0639, B:247:0x0641, B:249:0x0649, B:259:0x0673, B:263:0x0689, B:267:0x069b, B:271:0x06ad, B:276:0x06c2, B:277:0x06ca, B:279:0x06d0, B:284:0x06de, B:288:0x06ef, B:292:0x06fb, B:293:0x0702, B:295:0x0711, B:297:0x071f, B:299:0x072d, B:301:0x073b, B:303:0x0755, B:304:0x078b, B:305:0x0792, B:306:0x0793, B:307:0x079a, B:308:0x079b, B:309:0x07a2, B:310:0x07a3, B:311:0x07aa, B:312:0x07ab, B:313:0x07b2, B:291:0x06f7, B:287:0x06e6, B:275:0x06b9, B:270:0x06a5, B:266:0x0693, B:262:0x067d, B:241:0x0622, B:236:0x060e, B:219:0x05bf, B:214:0x0593, B:209:0x057f, B:204:0x056b, B:199:0x0555, B:194:0x0544, B:190:0x0529), top: B:319:0x03d2 }] */
    /* JADX WARN: Code duplicated, block: B:281:0x06d8  */
    /* JADX WARN: Code duplicated, block: B:282:0x06d9  */
    /* JADX WARN: Code duplicated, block: B:283:0x06dc  */
    /* JADX WARN: Code duplicated, block: B:286:0x06e4  */
    /* JADX WARN: Code duplicated, block: B:287:0x06e6 A[Catch: all -> 0x049a, TryCatch #1 {all -> 0x049a, blocks: (B:162:0x03d2, B:163:0x047c, B:165:0x0482, B:167:0x048f, B:171:0x049f, B:173:0x04a9, B:174:0x04b1, B:176:0x04bb, B:177:0x04c3, B:179:0x04cd, B:180:0x04d5, B:182:0x04e7, B:184:0x04f4, B:185:0x0516, B:187:0x051c, B:191:0x0533, B:195:0x054a, B:200:0x0560, B:205:0x0572, B:210:0x0586, B:215:0x059a, B:220:0x05cf, B:225:0x05de, B:227:0x05ea, B:233:0x0604, B:237:0x0616, B:242:0x062b, B:243:0x0633, B:245:0x0639, B:247:0x0641, B:249:0x0649, B:259:0x0673, B:263:0x0689, B:267:0x069b, B:271:0x06ad, B:276:0x06c2, B:277:0x06ca, B:279:0x06d0, B:284:0x06de, B:288:0x06ef, B:292:0x06fb, B:293:0x0702, B:295:0x0711, B:297:0x071f, B:299:0x072d, B:301:0x073b, B:303:0x0755, B:304:0x078b, B:305:0x0792, B:306:0x0793, B:307:0x079a, B:308:0x079b, B:309:0x07a2, B:310:0x07a3, B:311:0x07aa, B:312:0x07ab, B:313:0x07b2, B:291:0x06f7, B:287:0x06e6, B:275:0x06b9, B:270:0x06a5, B:266:0x0693, B:262:0x067d, B:241:0x0622, B:236:0x060e, B:219:0x05bf, B:214:0x0593, B:209:0x057f, B:204:0x056b, B:199:0x0555, B:194:0x0544, B:190:0x0529), top: B:319:0x03d2 }] */
    /* JADX WARN: Code duplicated, block: B:290:0x06f5  */
    /* JADX WARN: Code duplicated, block: B:291:0x06f7 A[Catch: all -> 0x049a, TryCatch #1 {all -> 0x049a, blocks: (B:162:0x03d2, B:163:0x047c, B:165:0x0482, B:167:0x048f, B:171:0x049f, B:173:0x04a9, B:174:0x04b1, B:176:0x04bb, B:177:0x04c3, B:179:0x04cd, B:180:0x04d5, B:182:0x04e7, B:184:0x04f4, B:185:0x0516, B:187:0x051c, B:191:0x0533, B:195:0x054a, B:200:0x0560, B:205:0x0572, B:210:0x0586, B:215:0x059a, B:220:0x05cf, B:225:0x05de, B:227:0x05ea, B:233:0x0604, B:237:0x0616, B:242:0x062b, B:243:0x0633, B:245:0x0639, B:247:0x0641, B:249:0x0649, B:259:0x0673, B:263:0x0689, B:267:0x069b, B:271:0x06ad, B:276:0x06c2, B:277:0x06ca, B:279:0x06d0, B:284:0x06de, B:288:0x06ef, B:292:0x06fb, B:293:0x0702, B:295:0x0711, B:297:0x071f, B:299:0x072d, B:301:0x073b, B:303:0x0755, B:304:0x078b, B:305:0x0792, B:306:0x0793, B:307:0x079a, B:308:0x079b, B:309:0x07a2, B:310:0x07a3, B:311:0x07aa, B:312:0x07ab, B:313:0x07b2, B:291:0x06f7, B:287:0x06e6, B:275:0x06b9, B:270:0x06a5, B:266:0x0693, B:262:0x067d, B:241:0x0622, B:236:0x060e, B:219:0x05bf, B:214:0x0593, B:209:0x057f, B:204:0x056b, B:199:0x0555, B:194:0x0544, B:190:0x0529), top: B:319:0x03d2 }] */
    /* JADX WARN: Code duplicated, block: B:295:0x0711 A[Catch: all -> 0x049a, TryCatch #1 {all -> 0x049a, blocks: (B:162:0x03d2, B:163:0x047c, B:165:0x0482, B:167:0x048f, B:171:0x049f, B:173:0x04a9, B:174:0x04b1, B:176:0x04bb, B:177:0x04c3, B:179:0x04cd, B:180:0x04d5, B:182:0x04e7, B:184:0x04f4, B:185:0x0516, B:187:0x051c, B:191:0x0533, B:195:0x054a, B:200:0x0560, B:205:0x0572, B:210:0x0586, B:215:0x059a, B:220:0x05cf, B:225:0x05de, B:227:0x05ea, B:233:0x0604, B:237:0x0616, B:242:0x062b, B:243:0x0633, B:245:0x0639, B:247:0x0641, B:249:0x0649, B:259:0x0673, B:263:0x0689, B:267:0x069b, B:271:0x06ad, B:276:0x06c2, B:277:0x06ca, B:279:0x06d0, B:284:0x06de, B:288:0x06ef, B:292:0x06fb, B:293:0x0702, B:295:0x0711, B:297:0x071f, B:299:0x072d, B:301:0x073b, B:303:0x0755, B:304:0x078b, B:305:0x0792, B:306:0x0793, B:307:0x079a, B:308:0x079b, B:309:0x07a2, B:310:0x07a3, B:311:0x07aa, B:312:0x07ab, B:313:0x07b2, B:291:0x06f7, B:287:0x06e6, B:275:0x06b9, B:270:0x06a5, B:266:0x0693, B:262:0x067d, B:241:0x0622, B:236:0x060e, B:219:0x05bf, B:214:0x0593, B:209:0x057f, B:204:0x056b, B:199:0x0555, B:194:0x0544, B:190:0x0529), top: B:319:0x03d2 }] */
    /* JADX WARN: Code duplicated, block: B:297:0x071f A[Catch: all -> 0x049a, TryCatch #1 {all -> 0x049a, blocks: (B:162:0x03d2, B:163:0x047c, B:165:0x0482, B:167:0x048f, B:171:0x049f, B:173:0x04a9, B:174:0x04b1, B:176:0x04bb, B:177:0x04c3, B:179:0x04cd, B:180:0x04d5, B:182:0x04e7, B:184:0x04f4, B:185:0x0516, B:187:0x051c, B:191:0x0533, B:195:0x054a, B:200:0x0560, B:205:0x0572, B:210:0x0586, B:215:0x059a, B:220:0x05cf, B:225:0x05de, B:227:0x05ea, B:233:0x0604, B:237:0x0616, B:242:0x062b, B:243:0x0633, B:245:0x0639, B:247:0x0641, B:249:0x0649, B:259:0x0673, B:263:0x0689, B:267:0x069b, B:271:0x06ad, B:276:0x06c2, B:277:0x06ca, B:279:0x06d0, B:284:0x06de, B:288:0x06ef, B:292:0x06fb, B:293:0x0702, B:295:0x0711, B:297:0x071f, B:299:0x072d, B:301:0x073b, B:303:0x0755, B:304:0x078b, B:305:0x0792, B:306:0x0793, B:307:0x079a, B:308:0x079b, B:309:0x07a2, B:310:0x07a3, B:311:0x07aa, B:312:0x07ab, B:313:0x07b2, B:291:0x06f7, B:287:0x06e6, B:275:0x06b9, B:270:0x06a5, B:266:0x0693, B:262:0x067d, B:241:0x0622, B:236:0x060e, B:219:0x05bf, B:214:0x0593, B:209:0x057f, B:204:0x056b, B:199:0x0555, B:194:0x0544, B:190:0x0529), top: B:319:0x03d2 }] */
    /* JADX WARN: Code duplicated, block: B:299:0x072d A[Catch: all -> 0x049a, TryCatch #1 {all -> 0x049a, blocks: (B:162:0x03d2, B:163:0x047c, B:165:0x0482, B:167:0x048f, B:171:0x049f, B:173:0x04a9, B:174:0x04b1, B:176:0x04bb, B:177:0x04c3, B:179:0x04cd, B:180:0x04d5, B:182:0x04e7, B:184:0x04f4, B:185:0x0516, B:187:0x051c, B:191:0x0533, B:195:0x054a, B:200:0x0560, B:205:0x0572, B:210:0x0586, B:215:0x059a, B:220:0x05cf, B:225:0x05de, B:227:0x05ea, B:233:0x0604, B:237:0x0616, B:242:0x062b, B:243:0x0633, B:245:0x0639, B:247:0x0641, B:249:0x0649, B:259:0x0673, B:263:0x0689, B:267:0x069b, B:271:0x06ad, B:276:0x06c2, B:277:0x06ca, B:279:0x06d0, B:284:0x06de, B:288:0x06ef, B:292:0x06fb, B:293:0x0702, B:295:0x0711, B:297:0x071f, B:299:0x072d, B:301:0x073b, B:303:0x0755, B:304:0x078b, B:305:0x0792, B:306:0x0793, B:307:0x079a, B:308:0x079b, B:309:0x07a2, B:310:0x07a3, B:311:0x07aa, B:312:0x07ab, B:313:0x07b2, B:291:0x06f7, B:287:0x06e6, B:275:0x06b9, B:270:0x06a5, B:266:0x0693, B:262:0x067d, B:241:0x0622, B:236:0x060e, B:219:0x05bf, B:214:0x0593, B:209:0x057f, B:204:0x056b, B:199:0x0555, B:194:0x0544, B:190:0x0529), top: B:319:0x03d2 }] */
    /* JADX WARN: Code duplicated, block: B:301:0x073b A[Catch: all -> 0x049a, TryCatch #1 {all -> 0x049a, blocks: (B:162:0x03d2, B:163:0x047c, B:165:0x0482, B:167:0x048f, B:171:0x049f, B:173:0x04a9, B:174:0x04b1, B:176:0x04bb, B:177:0x04c3, B:179:0x04cd, B:180:0x04d5, B:182:0x04e7, B:184:0x04f4, B:185:0x0516, B:187:0x051c, B:191:0x0533, B:195:0x054a, B:200:0x0560, B:205:0x0572, B:210:0x0586, B:215:0x059a, B:220:0x05cf, B:225:0x05de, B:227:0x05ea, B:233:0x0604, B:237:0x0616, B:242:0x062b, B:243:0x0633, B:245:0x0639, B:247:0x0641, B:249:0x0649, B:259:0x0673, B:263:0x0689, B:267:0x069b, B:271:0x06ad, B:276:0x06c2, B:277:0x06ca, B:279:0x06d0, B:284:0x06de, B:288:0x06ef, B:292:0x06fb, B:293:0x0702, B:295:0x0711, B:297:0x071f, B:299:0x072d, B:301:0x073b, B:303:0x0755, B:304:0x078b, B:305:0x0792, B:306:0x0793, B:307:0x079a, B:308:0x079b, B:309:0x07a2, B:310:0x07a3, B:311:0x07aa, B:312:0x07ab, B:313:0x07b2, B:291:0x06f7, B:287:0x06e6, B:275:0x06b9, B:270:0x06a5, B:266:0x0693, B:262:0x067d, B:241:0x0622, B:236:0x060e, B:219:0x05bf, B:214:0x0593, B:209:0x057f, B:204:0x056b, B:199:0x0555, B:194:0x0544, B:190:0x0529), top: B:319:0x03d2 }] */
    /* JADX WARN: Code duplicated, block: B:303:0x0755 A[Catch: all -> 0x049a, LOOP:2: B:185:0x0516->B:303:0x0755, LOOP_END, TryCatch #1 {all -> 0x049a, blocks: (B:162:0x03d2, B:163:0x047c, B:165:0x0482, B:167:0x048f, B:171:0x049f, B:173:0x04a9, B:174:0x04b1, B:176:0x04bb, B:177:0x04c3, B:179:0x04cd, B:180:0x04d5, B:182:0x04e7, B:184:0x04f4, B:185:0x0516, B:187:0x051c, B:191:0x0533, B:195:0x054a, B:200:0x0560, B:205:0x0572, B:210:0x0586, B:215:0x059a, B:220:0x05cf, B:225:0x05de, B:227:0x05ea, B:233:0x0604, B:237:0x0616, B:242:0x062b, B:243:0x0633, B:245:0x0639, B:247:0x0641, B:249:0x0649, B:259:0x0673, B:263:0x0689, B:267:0x069b, B:271:0x06ad, B:276:0x06c2, B:277:0x06ca, B:279:0x06d0, B:284:0x06de, B:288:0x06ef, B:292:0x06fb, B:293:0x0702, B:295:0x0711, B:297:0x071f, B:299:0x072d, B:301:0x073b, B:303:0x0755, B:304:0x078b, B:305:0x0792, B:306:0x0793, B:307:0x079a, B:308:0x079b, B:309:0x07a2, B:310:0x07a3, B:311:0x07aa, B:312:0x07ab, B:313:0x07b2, B:291:0x06f7, B:287:0x06e6, B:275:0x06b9, B:270:0x06a5, B:266:0x0693, B:262:0x067d, B:241:0x0622, B:236:0x060e, B:219:0x05bf, B:214:0x0593, B:209:0x057f, B:204:0x056b, B:199:0x0555, B:194:0x0544, B:190:0x0529), top: B:319:0x03d2 }] */
    /* JADX WARN: Code duplicated, block: B:326:0x07ab A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:327:0x07a3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:328:0x079b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:329:0x0793 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:330:0x078b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x0281 A[Catch: all -> 0x0115, TryCatch #0 {all -> 0x0115, blocks: (B:5:0x004d, B:6:0x00f7, B:8:0x00fd, B:10:0x010a, B:14:0x011a, B:16:0x0124, B:17:0x012c, B:19:0x0136, B:20:0x013e, B:22:0x0148, B:23:0x0150, B:25:0x0162, B:27:0x016f, B:29:0x0192, B:33:0x01a9, B:37:0x01c0, B:42:0x01d6, B:47:0x01e8, B:52:0x01fa, B:57:0x020c, B:62:0x0230, B:67:0x023f, B:69:0x024b, B:75:0x025b, B:79:0x0267, B:83:0x0273, B:84:0x027b, B:86:0x0281, B:88:0x0289, B:90:0x0291, B:98:0x02a8, B:102:0x02b8, B:106:0x02c4, B:110:0x02d0, B:114:0x02dc, B:115:0x02e4, B:117:0x02ea, B:122:0x02f8, B:126:0x0309, B:130:0x0315, B:131:0x031c, B:133:0x032d, B:135:0x033b, B:137:0x0349, B:139:0x0357, B:141:0x0371, B:142:0x037f, B:143:0x0386, B:144:0x0387, B:145:0x038e, B:146:0x038f, B:147:0x0396, B:148:0x0397, B:149:0x039e, B:150:0x039f, B:151:0x03a6, B:129:0x0311, B:125:0x0300, B:113:0x02d8, B:109:0x02cc, B:105:0x02c0, B:101:0x02b0, B:82:0x026f, B:78:0x0263, B:61:0x0224, B:56:0x0205, B:51:0x01f3, B:46:0x01e1, B:41:0x01cb, B:36:0x01ba, B:32:0x019f), top: B:318:0x004d }] */
    /* JADX WARN: Code duplicated, block: B:88:0x0289 A[Catch: all -> 0x0115, TryCatch #0 {all -> 0x0115, blocks: (B:5:0x004d, B:6:0x00f7, B:8:0x00fd, B:10:0x010a, B:14:0x011a, B:16:0x0124, B:17:0x012c, B:19:0x0136, B:20:0x013e, B:22:0x0148, B:23:0x0150, B:25:0x0162, B:27:0x016f, B:29:0x0192, B:33:0x01a9, B:37:0x01c0, B:42:0x01d6, B:47:0x01e8, B:52:0x01fa, B:57:0x020c, B:62:0x0230, B:67:0x023f, B:69:0x024b, B:75:0x025b, B:79:0x0267, B:83:0x0273, B:84:0x027b, B:86:0x0281, B:88:0x0289, B:90:0x0291, B:98:0x02a8, B:102:0x02b8, B:106:0x02c4, B:110:0x02d0, B:114:0x02dc, B:115:0x02e4, B:117:0x02ea, B:122:0x02f8, B:126:0x0309, B:130:0x0315, B:131:0x031c, B:133:0x032d, B:135:0x033b, B:137:0x0349, B:139:0x0357, B:141:0x0371, B:142:0x037f, B:143:0x0386, B:144:0x0387, B:145:0x038e, B:146:0x038f, B:147:0x0396, B:148:0x0397, B:149:0x039e, B:150:0x039f, B:151:0x03a6, B:129:0x0311, B:125:0x0300, B:113:0x02d8, B:109:0x02cc, B:105:0x02c0, B:101:0x02b0, B:82:0x026f, B:78:0x0263, B:61:0x0224, B:56:0x0205, B:51:0x01f3, B:46:0x01e1, B:41:0x01cb, B:36:0x01ba, B:32:0x019f), top: B:318:0x004d }] */
    /* JADX WARN: Code duplicated, block: B:90:0x0291 A[Catch: all -> 0x0115, TryCatch #0 {all -> 0x0115, blocks: (B:5:0x004d, B:6:0x00f7, B:8:0x00fd, B:10:0x010a, B:14:0x011a, B:16:0x0124, B:17:0x012c, B:19:0x0136, B:20:0x013e, B:22:0x0148, B:23:0x0150, B:25:0x0162, B:27:0x016f, B:29:0x0192, B:33:0x01a9, B:37:0x01c0, B:42:0x01d6, B:47:0x01e8, B:52:0x01fa, B:57:0x020c, B:62:0x0230, B:67:0x023f, B:69:0x024b, B:75:0x025b, B:79:0x0267, B:83:0x0273, B:84:0x027b, B:86:0x0281, B:88:0x0289, B:90:0x0291, B:98:0x02a8, B:102:0x02b8, B:106:0x02c4, B:110:0x02d0, B:114:0x02dc, B:115:0x02e4, B:117:0x02ea, B:122:0x02f8, B:126:0x0309, B:130:0x0315, B:131:0x031c, B:133:0x032d, B:135:0x033b, B:137:0x0349, B:139:0x0357, B:141:0x0371, B:142:0x037f, B:143:0x0386, B:144:0x0387, B:145:0x038e, B:146:0x038f, B:147:0x0396, B:148:0x0397, B:149:0x039e, B:150:0x039f, B:151:0x03a6, B:129:0x0311, B:125:0x0300, B:113:0x02d8, B:109:0x02cc, B:105:0x02c0, B:101:0x02b0, B:82:0x026f, B:78:0x0263, B:61:0x0224, B:56:0x0205, B:51:0x01f3, B:46:0x01e1, B:41:0x01cb, B:36:0x01ba, B:32:0x019f), top: B:318:0x004d }] */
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
        dht dhtVar = this.d;
        long j = this.c;
        switch (b) {
            case 0:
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
                    dhtVar.o(ofuVar, qjjVar);
                    dhtVar.n(ofuVar, qjjVar2);
                    dhtVar.p(ofuVar, qjjVar3);
                    dhtVar.q(ofuVar, qjjVar4);
                    dhtVar.r(ofuVar, qjjVar5);
                    dhtVar.m(ofuVar, qjjVar6);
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
                        int i28 = iG5;
                        int i29 = i16;
                        int i30 = iG4;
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
                                        i36 = i36;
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
                                        i36 = i36;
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
                                    int i37 = i;
                                    i13 = i35;
                                    iG16 = i37;
                                    iG21 = i6;
                                    iG22 = i7;
                                    iG2 = iG2;
                                    iG4 = i30;
                                    iG5 = i28;
                                    i16 = i29;
                                    iG3 = i25;
                                    i15 = i33;
                                    i22 = i23;
                                    iG15 = i36;
                                    i21 = i24;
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
                                int i38 = i;
                                i13 = i35;
                                iG16 = i38;
                                iG21 = i6;
                                iG22 = i7;
                                iG2 = iG2;
                                iG4 = i30;
                                iG5 = i28;
                                i16 = i29;
                                iG3 = i25;
                                i15 = i33;
                                i22 = i23;
                                iG15 = i36;
                                i21 = i24;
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
                                int i39 = i;
                                i13 = i35;
                                iG16 = i39;
                                iG21 = i6;
                                iG22 = i7;
                                iG2 = iG2;
                                iG4 = i30;
                                iG5 = i28;
                                i16 = i29;
                                iG3 = i25;
                                i15 = i33;
                                i22 = i23;
                                iG15 = i36;
                                i21 = i24;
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
                            int i310 = i;
                            i13 = i35;
                            iG16 = i310;
                            iG21 = i6;
                            iG22 = i7;
                            iG2 = iG2;
                            iG4 = i30;
                            iG5 = i28;
                            i16 = i29;
                            iG3 = i25;
                            i15 = i33;
                            i22 = i23;
                            iG15 = i36;
                            i21 = i24;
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
                                    i36 = i36;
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
                                    i36 = i36;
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
                                int i311 = i;
                                i13 = i35;
                                iG16 = i311;
                                iG21 = i6;
                                iG22 = i7;
                                iG2 = iG2;
                                iG4 = i30;
                                iG5 = i28;
                                i16 = i29;
                                iG3 = i25;
                                i15 = i33;
                                i22 = i23;
                                iG15 = i36;
                                i21 = i24;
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
                            int i312 = i;
                            i13 = i35;
                            iG16 = i312;
                            iG21 = i6;
                            iG22 = i7;
                            iG2 = iG2;
                            iG4 = i30;
                            iG5 = i28;
                            i16 = i29;
                            iG3 = i25;
                            i15 = i33;
                            i22 = i23;
                            iG15 = i36;
                            i21 = i24;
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
                            int i313 = i;
                            i13 = i35;
                            iG16 = i313;
                            iG21 = i6;
                            iG22 = i7;
                            iG2 = iG2;
                            iG4 = i30;
                            iG5 = i28;
                            i16 = i29;
                            iG3 = i25;
                            i15 = i33;
                            i22 = i23;
                            iG15 = i36;
                            i21 = i24;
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
                        int i314 = i;
                        i13 = i35;
                        iG16 = i314;
                        iG21 = i6;
                        iG22 = i7;
                        iG2 = iG2;
                        iG4 = i30;
                        iG5 = i28;
                        i16 = i29;
                        iG3 = i25;
                        i15 = i33;
                        i22 = i23;
                        iG15 = i36;
                        i21 = i24;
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
                        int i40 = iG30;
                        int i41 = iG29;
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
                        iG30 = i40;
                        iG29 = i41;
                    }
                    int i42 = iG30;
                    int i43 = iG29;
                    ufuVarI2.reset();
                    dhtVar.o(ofuVar2, qjjVar7);
                    dhtVar.n(ofuVar2, qjjVar8);
                    dhtVar.p(ofuVar2, qjjVar9);
                    dhtVar.q(ofuVar2, qjjVar10);
                    dhtVar.r(ofuVar2, qjjVar11);
                    dhtVar.m(ofuVar2, qjjVar12);
                    if (ufuVarI2.g1()) {
                        long j14 = ufuVarI2.getLong(iG23);
                        Long lValueOf5 = ufuVarI2.isNull(iG24) ? null : Long.valueOf(ufuVarI2.getLong(iG24));
                        long j15 = ufuVarI2.getLong(iG25);
                        String strQ15 = ufuVarI2.Q0(iG26);
                        String strQ16 = ufuVarI2.isNull(iG27) ? null : ufuVarI2.Q0(iG27);
                        Long lValueOf6 = ufuVarI2.isNull(iG28) ? null : Long.valueOf(ufuVarI2.getLong(iG28));
                        String strQ17 = ufuVarI2.isNull(i43) ? null : ufuVarI2.Q0(i43);
                        String strQ18 = ufuVarI2.isNull(i42) ? null : ufuVarI2.Q0(i42);
                        String strQ19 = ufuVarI2.isNull(iG31) ? null : ufuVarI2.Q0(iG31);
                        String strQ20 = ufuVarI2.Q0(iG32);
                        int i44 = (int) ufuVarI2.getLong(iG33);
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
                                            hhtVar2 = new hht(j14, lValueOf5, j15, strQ15, strQ16, lValueOf6, strQ17, strQ18, strQ19, strQ20, i44, numValueOf4, z2, strQ21, fhtVar2, ehtVar2, ghtVar2);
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
                                        hhtVar2 = new hht(j14, lValueOf5, j15, strQ15, strQ16, lValueOf6, strQ17, strQ18, strQ19, strQ20, i44, numValueOf4, z2, strQ21, fhtVar2, ehtVar2, ghtVar2);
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
                                        hhtVar2 = new hht(j14, lValueOf5, j15, strQ15, strQ16, lValueOf6, strQ17, strQ18, strQ19, strQ20, i44, numValueOf4, z2, strQ21, fhtVar2, ehtVar2, ghtVar2);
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
                                    hhtVar2 = new hht(j14, lValueOf5, j15, strQ15, strQ16, lValueOf6, strQ17, strQ18, strQ19, strQ20, i44, numValueOf4, z2, strQ21, fhtVar2, ehtVar2, ghtVar2);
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
                                    hhtVar2 = new hht(j14, lValueOf5, j15, strQ15, strQ16, lValueOf6, strQ17, strQ18, strQ19, strQ20, i44, numValueOf4, z2, strQ21, fhtVar2, ehtVar2, ghtVar2);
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
                                hhtVar2 = new hht(j14, lValueOf5, j15, strQ15, strQ16, lValueOf6, strQ17, strQ18, strQ19, strQ20, i44, numValueOf4, z2, strQ21, fhtVar2, ehtVar2, ghtVar2);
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
                                hhtVar2 = new hht(j14, lValueOf5, j15, strQ15, strQ16, lValueOf6, strQ17, strQ18, strQ19, strQ20, i44, numValueOf4, z2, strQ21, fhtVar2, ehtVar2, ghtVar2);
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
                            hhtVar2 = new hht(j14, lValueOf5, j15, strQ15, strQ16, lValueOf6, strQ17, strQ18, strQ19, strQ20, i44, numValueOf4, z2, strQ21, fhtVar2, ehtVar2, ghtVar2);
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
                                        hhtVar2 = new hht(j14, lValueOf5, j15, strQ15, strQ16, lValueOf6, strQ17, strQ18, strQ19, strQ20, i44, numValueOf4, z2, strQ21, fhtVar2, ehtVar2, ghtVar2);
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
                                    hhtVar2 = new hht(j14, lValueOf5, j15, strQ15, strQ16, lValueOf6, strQ17, strQ18, strQ19, strQ20, i44, numValueOf4, z2, strQ21, fhtVar2, ehtVar2, ghtVar2);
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
                                    hhtVar2 = new hht(j14, lValueOf5, j15, strQ15, strQ16, lValueOf6, strQ17, strQ18, strQ19, strQ20, i44, numValueOf4, z2, strQ21, fhtVar2, ehtVar2, ghtVar2);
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
                                hhtVar2 = new hht(j14, lValueOf5, j15, strQ15, strQ16, lValueOf6, strQ17, strQ18, strQ19, strQ20, i44, numValueOf4, z2, strQ21, fhtVar2, ehtVar2, ghtVar2);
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
                                hhtVar2 = new hht(j14, lValueOf5, j15, strQ15, strQ16, lValueOf6, strQ17, strQ18, strQ19, strQ20, i44, numValueOf4, z2, strQ21, fhtVar2, ehtVar2, ghtVar2);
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
                            hhtVar2 = new hht(j14, lValueOf5, j15, strQ15, strQ16, lValueOf6, strQ17, strQ18, strQ19, strQ20, i44, numValueOf4, z2, strQ21, fhtVar2, ehtVar2, ghtVar2);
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
                            hhtVar2 = new hht(j14, lValueOf5, j15, strQ15, strQ16, lValueOf6, strQ17, strQ18, strQ19, strQ20, i44, numValueOf4, z2, strQ21, fhtVar2, ehtVar2, ghtVar2);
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
                        hhtVar2 = new hht(j14, lValueOf5, j15, strQ15, strQ16, lValueOf6, strQ17, strQ18, strQ19, strQ20, i44, numValueOf4, z2, strQ21, fhtVar2, ehtVar2, ghtVar2);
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
