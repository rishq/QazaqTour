package defpackage;

import com.mapbox.common.HttpHeaders;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ta5 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ta5(int i, long j, ArrayList arrayList) {
        this.b = (byte) 2;
        this.e = arrayList;
        this.d = i;
        this.c = j;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02f5 A[Catch: all -> 0x0146, TryCatch #0 {all -> 0x0146, blocks: (B:14:0x0077, B:15:0x0128, B:17:0x012e, B:19:0x013b, B:23:0x014b, B:25:0x0155, B:26:0x015d, B:28:0x0167, B:29:0x016f, B:31:0x0179, B:32:0x0181, B:34:0x0193, B:36:0x01a0, B:37:0x01c2, B:39:0x01c8, B:43:0x01df, B:47:0x01f6, B:52:0x020c, B:57:0x021e, B:62:0x0232, B:67:0x0246, B:72:0x027b, B:77:0x028a, B:79:0x0296, B:85:0x02b0, B:89:0x02c2, B:94:0x02d7, B:95:0x02df, B:97:0x02e5, B:99:0x02ed, B:101:0x02f5, B:111:0x031f, B:115:0x0335, B:119:0x0347, B:123:0x0359, B:128:0x036e, B:129:0x0376, B:131:0x037c, B:136:0x038a, B:140:0x039b, B:144:0x03a7, B:145:0x03ae, B:147:0x03bd, B:149:0x03cb, B:151:0x03d9, B:153:0x03e7, B:155:0x0401, B:156:0x0431, B:157:0x0438, B:158:0x0439, B:159:0x0440, B:160:0x0441, B:161:0x0448, B:162:0x0449, B:163:0x0450, B:164:0x0451, B:165:0x0458, B:143:0x03a3, B:139:0x0392, B:127:0x0365, B:122:0x0351, B:118:0x033f, B:114:0x0329, B:93:0x02ce, B:88:0x02ba, B:71:0x026b, B:66:0x023f, B:61:0x022b, B:56:0x0217, B:51:0x0201, B:46:0x01f0, B:42:0x01d5), top: B:326:0x0077 }] */
    /* JADX WARN: Code duplicated, block: B:103:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:104:0x0300  */
    /* JADX WARN: Code duplicated, block: B:106:0x0310  */
    /* JADX WARN: Code duplicated, block: B:108:0x0315  */
    /* JADX WARN: Code duplicated, block: B:110:0x031a  */
    /* JADX WARN: Code duplicated, block: B:113:0x0325  */
    /* JADX WARN: Code duplicated, block: B:114:0x0329 A[Catch: all -> 0x0146, TryCatch #0 {all -> 0x0146, blocks: (B:14:0x0077, B:15:0x0128, B:17:0x012e, B:19:0x013b, B:23:0x014b, B:25:0x0155, B:26:0x015d, B:28:0x0167, B:29:0x016f, B:31:0x0179, B:32:0x0181, B:34:0x0193, B:36:0x01a0, B:37:0x01c2, B:39:0x01c8, B:43:0x01df, B:47:0x01f6, B:52:0x020c, B:57:0x021e, B:62:0x0232, B:67:0x0246, B:72:0x027b, B:77:0x028a, B:79:0x0296, B:85:0x02b0, B:89:0x02c2, B:94:0x02d7, B:95:0x02df, B:97:0x02e5, B:99:0x02ed, B:101:0x02f5, B:111:0x031f, B:115:0x0335, B:119:0x0347, B:123:0x0359, B:128:0x036e, B:129:0x0376, B:131:0x037c, B:136:0x038a, B:140:0x039b, B:144:0x03a7, B:145:0x03ae, B:147:0x03bd, B:149:0x03cb, B:151:0x03d9, B:153:0x03e7, B:155:0x0401, B:156:0x0431, B:157:0x0438, B:158:0x0439, B:159:0x0440, B:160:0x0441, B:161:0x0448, B:162:0x0449, B:163:0x0450, B:164:0x0451, B:165:0x0458, B:143:0x03a3, B:139:0x0392, B:127:0x0365, B:122:0x0351, B:118:0x033f, B:114:0x0329, B:93:0x02ce, B:88:0x02ba, B:71:0x026b, B:66:0x023f, B:61:0x022b, B:56:0x0217, B:51:0x0201, B:46:0x01f0, B:42:0x01d5), top: B:326:0x0077 }] */
    /* JADX WARN: Code duplicated, block: B:117:0x033b  */
    /* JADX WARN: Code duplicated, block: B:118:0x033f A[Catch: all -> 0x0146, TryCatch #0 {all -> 0x0146, blocks: (B:14:0x0077, B:15:0x0128, B:17:0x012e, B:19:0x013b, B:23:0x014b, B:25:0x0155, B:26:0x015d, B:28:0x0167, B:29:0x016f, B:31:0x0179, B:32:0x0181, B:34:0x0193, B:36:0x01a0, B:37:0x01c2, B:39:0x01c8, B:43:0x01df, B:47:0x01f6, B:52:0x020c, B:57:0x021e, B:62:0x0232, B:67:0x0246, B:72:0x027b, B:77:0x028a, B:79:0x0296, B:85:0x02b0, B:89:0x02c2, B:94:0x02d7, B:95:0x02df, B:97:0x02e5, B:99:0x02ed, B:101:0x02f5, B:111:0x031f, B:115:0x0335, B:119:0x0347, B:123:0x0359, B:128:0x036e, B:129:0x0376, B:131:0x037c, B:136:0x038a, B:140:0x039b, B:144:0x03a7, B:145:0x03ae, B:147:0x03bd, B:149:0x03cb, B:151:0x03d9, B:153:0x03e7, B:155:0x0401, B:156:0x0431, B:157:0x0438, B:158:0x0439, B:159:0x0440, B:160:0x0441, B:161:0x0448, B:162:0x0449, B:163:0x0450, B:164:0x0451, B:165:0x0458, B:143:0x03a3, B:139:0x0392, B:127:0x0365, B:122:0x0351, B:118:0x033f, B:114:0x0329, B:93:0x02ce, B:88:0x02ba, B:71:0x026b, B:66:0x023f, B:61:0x022b, B:56:0x0217, B:51:0x0201, B:46:0x01f0, B:42:0x01d5), top: B:326:0x0077 }] */
    /* JADX WARN: Code duplicated, block: B:121:0x034d  */
    /* JADX WARN: Code duplicated, block: B:122:0x0351 A[Catch: all -> 0x0146, TryCatch #0 {all -> 0x0146, blocks: (B:14:0x0077, B:15:0x0128, B:17:0x012e, B:19:0x013b, B:23:0x014b, B:25:0x0155, B:26:0x015d, B:28:0x0167, B:29:0x016f, B:31:0x0179, B:32:0x0181, B:34:0x0193, B:36:0x01a0, B:37:0x01c2, B:39:0x01c8, B:43:0x01df, B:47:0x01f6, B:52:0x020c, B:57:0x021e, B:62:0x0232, B:67:0x0246, B:72:0x027b, B:77:0x028a, B:79:0x0296, B:85:0x02b0, B:89:0x02c2, B:94:0x02d7, B:95:0x02df, B:97:0x02e5, B:99:0x02ed, B:101:0x02f5, B:111:0x031f, B:115:0x0335, B:119:0x0347, B:123:0x0359, B:128:0x036e, B:129:0x0376, B:131:0x037c, B:136:0x038a, B:140:0x039b, B:144:0x03a7, B:145:0x03ae, B:147:0x03bd, B:149:0x03cb, B:151:0x03d9, B:153:0x03e7, B:155:0x0401, B:156:0x0431, B:157:0x0438, B:158:0x0439, B:159:0x0440, B:160:0x0441, B:161:0x0448, B:162:0x0449, B:163:0x0450, B:164:0x0451, B:165:0x0458, B:143:0x03a3, B:139:0x0392, B:127:0x0365, B:122:0x0351, B:118:0x033f, B:114:0x0329, B:93:0x02ce, B:88:0x02ba, B:71:0x026b, B:66:0x023f, B:61:0x022b, B:56:0x0217, B:51:0x0201, B:46:0x01f0, B:42:0x01d5), top: B:326:0x0077 }] */
    /* JADX WARN: Code duplicated, block: B:125:0x035f  */
    /* JADX WARN: Code duplicated, block: B:127:0x0365 A[Catch: all -> 0x0146, TryCatch #0 {all -> 0x0146, blocks: (B:14:0x0077, B:15:0x0128, B:17:0x012e, B:19:0x013b, B:23:0x014b, B:25:0x0155, B:26:0x015d, B:28:0x0167, B:29:0x016f, B:31:0x0179, B:32:0x0181, B:34:0x0193, B:36:0x01a0, B:37:0x01c2, B:39:0x01c8, B:43:0x01df, B:47:0x01f6, B:52:0x020c, B:57:0x021e, B:62:0x0232, B:67:0x0246, B:72:0x027b, B:77:0x028a, B:79:0x0296, B:85:0x02b0, B:89:0x02c2, B:94:0x02d7, B:95:0x02df, B:97:0x02e5, B:99:0x02ed, B:101:0x02f5, B:111:0x031f, B:115:0x0335, B:119:0x0347, B:123:0x0359, B:128:0x036e, B:129:0x0376, B:131:0x037c, B:136:0x038a, B:140:0x039b, B:144:0x03a7, B:145:0x03ae, B:147:0x03bd, B:149:0x03cb, B:151:0x03d9, B:153:0x03e7, B:155:0x0401, B:156:0x0431, B:157:0x0438, B:158:0x0439, B:159:0x0440, B:160:0x0441, B:161:0x0448, B:162:0x0449, B:163:0x0450, B:164:0x0451, B:165:0x0458, B:143:0x03a3, B:139:0x0392, B:127:0x0365, B:122:0x0351, B:118:0x033f, B:114:0x0329, B:93:0x02ce, B:88:0x02ba, B:71:0x026b, B:66:0x023f, B:61:0x022b, B:56:0x0217, B:51:0x0201, B:46:0x01f0, B:42:0x01d5), top: B:326:0x0077 }] */
    /* JADX WARN: Code duplicated, block: B:131:0x037c A[Catch: all -> 0x0146, TryCatch #0 {all -> 0x0146, blocks: (B:14:0x0077, B:15:0x0128, B:17:0x012e, B:19:0x013b, B:23:0x014b, B:25:0x0155, B:26:0x015d, B:28:0x0167, B:29:0x016f, B:31:0x0179, B:32:0x0181, B:34:0x0193, B:36:0x01a0, B:37:0x01c2, B:39:0x01c8, B:43:0x01df, B:47:0x01f6, B:52:0x020c, B:57:0x021e, B:62:0x0232, B:67:0x0246, B:72:0x027b, B:77:0x028a, B:79:0x0296, B:85:0x02b0, B:89:0x02c2, B:94:0x02d7, B:95:0x02df, B:97:0x02e5, B:99:0x02ed, B:101:0x02f5, B:111:0x031f, B:115:0x0335, B:119:0x0347, B:123:0x0359, B:128:0x036e, B:129:0x0376, B:131:0x037c, B:136:0x038a, B:140:0x039b, B:144:0x03a7, B:145:0x03ae, B:147:0x03bd, B:149:0x03cb, B:151:0x03d9, B:153:0x03e7, B:155:0x0401, B:156:0x0431, B:157:0x0438, B:158:0x0439, B:159:0x0440, B:160:0x0441, B:161:0x0448, B:162:0x0449, B:163:0x0450, B:164:0x0451, B:165:0x0458, B:143:0x03a3, B:139:0x0392, B:127:0x0365, B:122:0x0351, B:118:0x033f, B:114:0x0329, B:93:0x02ce, B:88:0x02ba, B:71:0x026b, B:66:0x023f, B:61:0x022b, B:56:0x0217, B:51:0x0201, B:46:0x01f0, B:42:0x01d5), top: B:326:0x0077 }] */
    /* JADX WARN: Code duplicated, block: B:133:0x0384  */
    /* JADX WARN: Code duplicated, block: B:134:0x0385  */
    /* JADX WARN: Code duplicated, block: B:135:0x0388  */
    /* JADX WARN: Code duplicated, block: B:138:0x0390  */
    /* JADX WARN: Code duplicated, block: B:139:0x0392 A[Catch: all -> 0x0146, TryCatch #0 {all -> 0x0146, blocks: (B:14:0x0077, B:15:0x0128, B:17:0x012e, B:19:0x013b, B:23:0x014b, B:25:0x0155, B:26:0x015d, B:28:0x0167, B:29:0x016f, B:31:0x0179, B:32:0x0181, B:34:0x0193, B:36:0x01a0, B:37:0x01c2, B:39:0x01c8, B:43:0x01df, B:47:0x01f6, B:52:0x020c, B:57:0x021e, B:62:0x0232, B:67:0x0246, B:72:0x027b, B:77:0x028a, B:79:0x0296, B:85:0x02b0, B:89:0x02c2, B:94:0x02d7, B:95:0x02df, B:97:0x02e5, B:99:0x02ed, B:101:0x02f5, B:111:0x031f, B:115:0x0335, B:119:0x0347, B:123:0x0359, B:128:0x036e, B:129:0x0376, B:131:0x037c, B:136:0x038a, B:140:0x039b, B:144:0x03a7, B:145:0x03ae, B:147:0x03bd, B:149:0x03cb, B:151:0x03d9, B:153:0x03e7, B:155:0x0401, B:156:0x0431, B:157:0x0438, B:158:0x0439, B:159:0x0440, B:160:0x0441, B:161:0x0448, B:162:0x0449, B:163:0x0450, B:164:0x0451, B:165:0x0458, B:143:0x03a3, B:139:0x0392, B:127:0x0365, B:122:0x0351, B:118:0x033f, B:114:0x0329, B:93:0x02ce, B:88:0x02ba, B:71:0x026b, B:66:0x023f, B:61:0x022b, B:56:0x0217, B:51:0x0201, B:46:0x01f0, B:42:0x01d5), top: B:326:0x0077 }] */
    /* JADX WARN: Code duplicated, block: B:142:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:143:0x03a3 A[Catch: all -> 0x0146, TryCatch #0 {all -> 0x0146, blocks: (B:14:0x0077, B:15:0x0128, B:17:0x012e, B:19:0x013b, B:23:0x014b, B:25:0x0155, B:26:0x015d, B:28:0x0167, B:29:0x016f, B:31:0x0179, B:32:0x0181, B:34:0x0193, B:36:0x01a0, B:37:0x01c2, B:39:0x01c8, B:43:0x01df, B:47:0x01f6, B:52:0x020c, B:57:0x021e, B:62:0x0232, B:67:0x0246, B:72:0x027b, B:77:0x028a, B:79:0x0296, B:85:0x02b0, B:89:0x02c2, B:94:0x02d7, B:95:0x02df, B:97:0x02e5, B:99:0x02ed, B:101:0x02f5, B:111:0x031f, B:115:0x0335, B:119:0x0347, B:123:0x0359, B:128:0x036e, B:129:0x0376, B:131:0x037c, B:136:0x038a, B:140:0x039b, B:144:0x03a7, B:145:0x03ae, B:147:0x03bd, B:149:0x03cb, B:151:0x03d9, B:153:0x03e7, B:155:0x0401, B:156:0x0431, B:157:0x0438, B:158:0x0439, B:159:0x0440, B:160:0x0441, B:161:0x0448, B:162:0x0449, B:163:0x0450, B:164:0x0451, B:165:0x0458, B:143:0x03a3, B:139:0x0392, B:127:0x0365, B:122:0x0351, B:118:0x033f, B:114:0x0329, B:93:0x02ce, B:88:0x02ba, B:71:0x026b, B:66:0x023f, B:61:0x022b, B:56:0x0217, B:51:0x0201, B:46:0x01f0, B:42:0x01d5), top: B:326:0x0077 }] */
    /* JADX WARN: Code duplicated, block: B:147:0x03bd A[Catch: all -> 0x0146, TryCatch #0 {all -> 0x0146, blocks: (B:14:0x0077, B:15:0x0128, B:17:0x012e, B:19:0x013b, B:23:0x014b, B:25:0x0155, B:26:0x015d, B:28:0x0167, B:29:0x016f, B:31:0x0179, B:32:0x0181, B:34:0x0193, B:36:0x01a0, B:37:0x01c2, B:39:0x01c8, B:43:0x01df, B:47:0x01f6, B:52:0x020c, B:57:0x021e, B:62:0x0232, B:67:0x0246, B:72:0x027b, B:77:0x028a, B:79:0x0296, B:85:0x02b0, B:89:0x02c2, B:94:0x02d7, B:95:0x02df, B:97:0x02e5, B:99:0x02ed, B:101:0x02f5, B:111:0x031f, B:115:0x0335, B:119:0x0347, B:123:0x0359, B:128:0x036e, B:129:0x0376, B:131:0x037c, B:136:0x038a, B:140:0x039b, B:144:0x03a7, B:145:0x03ae, B:147:0x03bd, B:149:0x03cb, B:151:0x03d9, B:153:0x03e7, B:155:0x0401, B:156:0x0431, B:157:0x0438, B:158:0x0439, B:159:0x0440, B:160:0x0441, B:161:0x0448, B:162:0x0449, B:163:0x0450, B:164:0x0451, B:165:0x0458, B:143:0x03a3, B:139:0x0392, B:127:0x0365, B:122:0x0351, B:118:0x033f, B:114:0x0329, B:93:0x02ce, B:88:0x02ba, B:71:0x026b, B:66:0x023f, B:61:0x022b, B:56:0x0217, B:51:0x0201, B:46:0x01f0, B:42:0x01d5), top: B:326:0x0077 }] */
    /* JADX WARN: Code duplicated, block: B:149:0x03cb A[Catch: all -> 0x0146, TryCatch #0 {all -> 0x0146, blocks: (B:14:0x0077, B:15:0x0128, B:17:0x012e, B:19:0x013b, B:23:0x014b, B:25:0x0155, B:26:0x015d, B:28:0x0167, B:29:0x016f, B:31:0x0179, B:32:0x0181, B:34:0x0193, B:36:0x01a0, B:37:0x01c2, B:39:0x01c8, B:43:0x01df, B:47:0x01f6, B:52:0x020c, B:57:0x021e, B:62:0x0232, B:67:0x0246, B:72:0x027b, B:77:0x028a, B:79:0x0296, B:85:0x02b0, B:89:0x02c2, B:94:0x02d7, B:95:0x02df, B:97:0x02e5, B:99:0x02ed, B:101:0x02f5, B:111:0x031f, B:115:0x0335, B:119:0x0347, B:123:0x0359, B:128:0x036e, B:129:0x0376, B:131:0x037c, B:136:0x038a, B:140:0x039b, B:144:0x03a7, B:145:0x03ae, B:147:0x03bd, B:149:0x03cb, B:151:0x03d9, B:153:0x03e7, B:155:0x0401, B:156:0x0431, B:157:0x0438, B:158:0x0439, B:159:0x0440, B:160:0x0441, B:161:0x0448, B:162:0x0449, B:163:0x0450, B:164:0x0451, B:165:0x0458, B:143:0x03a3, B:139:0x0392, B:127:0x0365, B:122:0x0351, B:118:0x033f, B:114:0x0329, B:93:0x02ce, B:88:0x02ba, B:71:0x026b, B:66:0x023f, B:61:0x022b, B:56:0x0217, B:51:0x0201, B:46:0x01f0, B:42:0x01d5), top: B:326:0x0077 }] */
    /* JADX WARN: Code duplicated, block: B:151:0x03d9 A[Catch: all -> 0x0146, TryCatch #0 {all -> 0x0146, blocks: (B:14:0x0077, B:15:0x0128, B:17:0x012e, B:19:0x013b, B:23:0x014b, B:25:0x0155, B:26:0x015d, B:28:0x0167, B:29:0x016f, B:31:0x0179, B:32:0x0181, B:34:0x0193, B:36:0x01a0, B:37:0x01c2, B:39:0x01c8, B:43:0x01df, B:47:0x01f6, B:52:0x020c, B:57:0x021e, B:62:0x0232, B:67:0x0246, B:72:0x027b, B:77:0x028a, B:79:0x0296, B:85:0x02b0, B:89:0x02c2, B:94:0x02d7, B:95:0x02df, B:97:0x02e5, B:99:0x02ed, B:101:0x02f5, B:111:0x031f, B:115:0x0335, B:119:0x0347, B:123:0x0359, B:128:0x036e, B:129:0x0376, B:131:0x037c, B:136:0x038a, B:140:0x039b, B:144:0x03a7, B:145:0x03ae, B:147:0x03bd, B:149:0x03cb, B:151:0x03d9, B:153:0x03e7, B:155:0x0401, B:156:0x0431, B:157:0x0438, B:158:0x0439, B:159:0x0440, B:160:0x0441, B:161:0x0448, B:162:0x0449, B:163:0x0450, B:164:0x0451, B:165:0x0458, B:143:0x03a3, B:139:0x0392, B:127:0x0365, B:122:0x0351, B:118:0x033f, B:114:0x0329, B:93:0x02ce, B:88:0x02ba, B:71:0x026b, B:66:0x023f, B:61:0x022b, B:56:0x0217, B:51:0x0201, B:46:0x01f0, B:42:0x01d5), top: B:326:0x0077 }] */
    /* JADX WARN: Code duplicated, block: B:153:0x03e7 A[Catch: all -> 0x0146, TryCatch #0 {all -> 0x0146, blocks: (B:14:0x0077, B:15:0x0128, B:17:0x012e, B:19:0x013b, B:23:0x014b, B:25:0x0155, B:26:0x015d, B:28:0x0167, B:29:0x016f, B:31:0x0179, B:32:0x0181, B:34:0x0193, B:36:0x01a0, B:37:0x01c2, B:39:0x01c8, B:43:0x01df, B:47:0x01f6, B:52:0x020c, B:57:0x021e, B:62:0x0232, B:67:0x0246, B:72:0x027b, B:77:0x028a, B:79:0x0296, B:85:0x02b0, B:89:0x02c2, B:94:0x02d7, B:95:0x02df, B:97:0x02e5, B:99:0x02ed, B:101:0x02f5, B:111:0x031f, B:115:0x0335, B:119:0x0347, B:123:0x0359, B:128:0x036e, B:129:0x0376, B:131:0x037c, B:136:0x038a, B:140:0x039b, B:144:0x03a7, B:145:0x03ae, B:147:0x03bd, B:149:0x03cb, B:151:0x03d9, B:153:0x03e7, B:155:0x0401, B:156:0x0431, B:157:0x0438, B:158:0x0439, B:159:0x0440, B:160:0x0441, B:161:0x0448, B:162:0x0449, B:163:0x0450, B:164:0x0451, B:165:0x0458, B:143:0x03a3, B:139:0x0392, B:127:0x0365, B:122:0x0351, B:118:0x033f, B:114:0x0329, B:93:0x02ce, B:88:0x02ba, B:71:0x026b, B:66:0x023f, B:61:0x022b, B:56:0x0217, B:51:0x0201, B:46:0x01f0, B:42:0x01d5), top: B:326:0x0077 }] */
    /* JADX WARN: Code duplicated, block: B:155:0x0401 A[Catch: all -> 0x0146, LOOP:2: B:37:0x01c2->B:155:0x0401, LOOP_END, TryCatch #0 {all -> 0x0146, blocks: (B:14:0x0077, B:15:0x0128, B:17:0x012e, B:19:0x013b, B:23:0x014b, B:25:0x0155, B:26:0x015d, B:28:0x0167, B:29:0x016f, B:31:0x0179, B:32:0x0181, B:34:0x0193, B:36:0x01a0, B:37:0x01c2, B:39:0x01c8, B:43:0x01df, B:47:0x01f6, B:52:0x020c, B:57:0x021e, B:62:0x0232, B:67:0x0246, B:72:0x027b, B:77:0x028a, B:79:0x0296, B:85:0x02b0, B:89:0x02c2, B:94:0x02d7, B:95:0x02df, B:97:0x02e5, B:99:0x02ed, B:101:0x02f5, B:111:0x031f, B:115:0x0335, B:119:0x0347, B:123:0x0359, B:128:0x036e, B:129:0x0376, B:131:0x037c, B:136:0x038a, B:140:0x039b, B:144:0x03a7, B:145:0x03ae, B:147:0x03bd, B:149:0x03cb, B:151:0x03d9, B:153:0x03e7, B:155:0x0401, B:156:0x0431, B:157:0x0438, B:158:0x0439, B:159:0x0440, B:160:0x0441, B:161:0x0448, B:162:0x0449, B:163:0x0450, B:164:0x0451, B:165:0x0458, B:143:0x03a3, B:139:0x0392, B:127:0x0365, B:122:0x0351, B:118:0x033f, B:114:0x0329, B:93:0x02ce, B:88:0x02ba, B:71:0x026b, B:66:0x023f, B:61:0x022b, B:56:0x0217, B:51:0x0201, B:46:0x01f0, B:42:0x01d5), top: B:326:0x0077 }] */
    /* JADX WARN: Code duplicated, block: B:253:0x06ed A[Catch: all -> 0x054a, TryCatch #1 {all -> 0x054a, blocks: (B:171:0x047b, B:172:0x052c, B:174:0x0532, B:176:0x053f, B:180:0x054f, B:182:0x0559, B:183:0x0561, B:185:0x056b, B:186:0x0573, B:188:0x057d, B:189:0x0585, B:191:0x0597, B:193:0x05a4, B:194:0x05c6, B:196:0x05cc, B:200:0x05e3, B:204:0x05fa, B:209:0x0610, B:214:0x0622, B:219:0x0636, B:224:0x064a, B:228:0x0683, B:233:0x0692, B:235:0x069e, B:241:0x06b8, B:245:0x06ca, B:250:0x06df, B:251:0x06e7, B:253:0x06ed, B:255:0x06f5, B:257:0x06fd, B:267:0x0727, B:271:0x073d, B:275:0x074f, B:279:0x0761, B:284:0x0776, B:285:0x077e, B:287:0x0784, B:292:0x0792, B:296:0x07a3, B:300:0x07af, B:301:0x07b6, B:303:0x07c5, B:305:0x07d3, B:307:0x07e1, B:309:0x07ef, B:311:0x0809, B:312:0x083b, B:313:0x0842, B:314:0x0843, B:315:0x084a, B:316:0x084b, B:317:0x0852, B:318:0x0853, B:319:0x085a, B:320:0x085b, B:321:0x0862, B:299:0x07ab, B:295:0x079a, B:283:0x076d, B:278:0x0759, B:274:0x0747, B:270:0x0731, B:249:0x06d6, B:244:0x06c2, B:227:0x066f, B:223:0x0643, B:218:0x062f, B:213:0x061b, B:208:0x0605, B:203:0x05f4, B:199:0x05d9), top: B:327:0x047b }] */
    /* JADX WARN: Code duplicated, block: B:255:0x06f5 A[Catch: all -> 0x054a, TryCatch #1 {all -> 0x054a, blocks: (B:171:0x047b, B:172:0x052c, B:174:0x0532, B:176:0x053f, B:180:0x054f, B:182:0x0559, B:183:0x0561, B:185:0x056b, B:186:0x0573, B:188:0x057d, B:189:0x0585, B:191:0x0597, B:193:0x05a4, B:194:0x05c6, B:196:0x05cc, B:200:0x05e3, B:204:0x05fa, B:209:0x0610, B:214:0x0622, B:219:0x0636, B:224:0x064a, B:228:0x0683, B:233:0x0692, B:235:0x069e, B:241:0x06b8, B:245:0x06ca, B:250:0x06df, B:251:0x06e7, B:253:0x06ed, B:255:0x06f5, B:257:0x06fd, B:267:0x0727, B:271:0x073d, B:275:0x074f, B:279:0x0761, B:284:0x0776, B:285:0x077e, B:287:0x0784, B:292:0x0792, B:296:0x07a3, B:300:0x07af, B:301:0x07b6, B:303:0x07c5, B:305:0x07d3, B:307:0x07e1, B:309:0x07ef, B:311:0x0809, B:312:0x083b, B:313:0x0842, B:314:0x0843, B:315:0x084a, B:316:0x084b, B:317:0x0852, B:318:0x0853, B:319:0x085a, B:320:0x085b, B:321:0x0862, B:299:0x07ab, B:295:0x079a, B:283:0x076d, B:278:0x0759, B:274:0x0747, B:270:0x0731, B:249:0x06d6, B:244:0x06c2, B:227:0x066f, B:223:0x0643, B:218:0x062f, B:213:0x061b, B:208:0x0605, B:203:0x05f4, B:199:0x05d9), top: B:327:0x047b }] */
    /* JADX WARN: Code duplicated, block: B:257:0x06fd A[Catch: all -> 0x054a, TryCatch #1 {all -> 0x054a, blocks: (B:171:0x047b, B:172:0x052c, B:174:0x0532, B:176:0x053f, B:180:0x054f, B:182:0x0559, B:183:0x0561, B:185:0x056b, B:186:0x0573, B:188:0x057d, B:189:0x0585, B:191:0x0597, B:193:0x05a4, B:194:0x05c6, B:196:0x05cc, B:200:0x05e3, B:204:0x05fa, B:209:0x0610, B:214:0x0622, B:219:0x0636, B:224:0x064a, B:228:0x0683, B:233:0x0692, B:235:0x069e, B:241:0x06b8, B:245:0x06ca, B:250:0x06df, B:251:0x06e7, B:253:0x06ed, B:255:0x06f5, B:257:0x06fd, B:267:0x0727, B:271:0x073d, B:275:0x074f, B:279:0x0761, B:284:0x0776, B:285:0x077e, B:287:0x0784, B:292:0x0792, B:296:0x07a3, B:300:0x07af, B:301:0x07b6, B:303:0x07c5, B:305:0x07d3, B:307:0x07e1, B:309:0x07ef, B:311:0x0809, B:312:0x083b, B:313:0x0842, B:314:0x0843, B:315:0x084a, B:316:0x084b, B:317:0x0852, B:318:0x0853, B:319:0x085a, B:320:0x085b, B:321:0x0862, B:299:0x07ab, B:295:0x079a, B:283:0x076d, B:278:0x0759, B:274:0x0747, B:270:0x0731, B:249:0x06d6, B:244:0x06c2, B:227:0x066f, B:223:0x0643, B:218:0x062f, B:213:0x061b, B:208:0x0605, B:203:0x05f4, B:199:0x05d9), top: B:327:0x047b }] */
    /* JADX WARN: Code duplicated, block: B:259:0x0707  */
    /* JADX WARN: Code duplicated, block: B:260:0x0708  */
    /* JADX WARN: Code duplicated, block: B:262:0x0718  */
    /* JADX WARN: Code duplicated, block: B:264:0x071d  */
    /* JADX WARN: Code duplicated, block: B:266:0x0722  */
    /* JADX WARN: Code duplicated, block: B:269:0x072d  */
    /* JADX WARN: Code duplicated, block: B:270:0x0731 A[Catch: all -> 0x054a, TryCatch #1 {all -> 0x054a, blocks: (B:171:0x047b, B:172:0x052c, B:174:0x0532, B:176:0x053f, B:180:0x054f, B:182:0x0559, B:183:0x0561, B:185:0x056b, B:186:0x0573, B:188:0x057d, B:189:0x0585, B:191:0x0597, B:193:0x05a4, B:194:0x05c6, B:196:0x05cc, B:200:0x05e3, B:204:0x05fa, B:209:0x0610, B:214:0x0622, B:219:0x0636, B:224:0x064a, B:228:0x0683, B:233:0x0692, B:235:0x069e, B:241:0x06b8, B:245:0x06ca, B:250:0x06df, B:251:0x06e7, B:253:0x06ed, B:255:0x06f5, B:257:0x06fd, B:267:0x0727, B:271:0x073d, B:275:0x074f, B:279:0x0761, B:284:0x0776, B:285:0x077e, B:287:0x0784, B:292:0x0792, B:296:0x07a3, B:300:0x07af, B:301:0x07b6, B:303:0x07c5, B:305:0x07d3, B:307:0x07e1, B:309:0x07ef, B:311:0x0809, B:312:0x083b, B:313:0x0842, B:314:0x0843, B:315:0x084a, B:316:0x084b, B:317:0x0852, B:318:0x0853, B:319:0x085a, B:320:0x085b, B:321:0x0862, B:299:0x07ab, B:295:0x079a, B:283:0x076d, B:278:0x0759, B:274:0x0747, B:270:0x0731, B:249:0x06d6, B:244:0x06c2, B:227:0x066f, B:223:0x0643, B:218:0x062f, B:213:0x061b, B:208:0x0605, B:203:0x05f4, B:199:0x05d9), top: B:327:0x047b }] */
    /* JADX WARN: Code duplicated, block: B:273:0x0743  */
    /* JADX WARN: Code duplicated, block: B:274:0x0747 A[Catch: all -> 0x054a, TryCatch #1 {all -> 0x054a, blocks: (B:171:0x047b, B:172:0x052c, B:174:0x0532, B:176:0x053f, B:180:0x054f, B:182:0x0559, B:183:0x0561, B:185:0x056b, B:186:0x0573, B:188:0x057d, B:189:0x0585, B:191:0x0597, B:193:0x05a4, B:194:0x05c6, B:196:0x05cc, B:200:0x05e3, B:204:0x05fa, B:209:0x0610, B:214:0x0622, B:219:0x0636, B:224:0x064a, B:228:0x0683, B:233:0x0692, B:235:0x069e, B:241:0x06b8, B:245:0x06ca, B:250:0x06df, B:251:0x06e7, B:253:0x06ed, B:255:0x06f5, B:257:0x06fd, B:267:0x0727, B:271:0x073d, B:275:0x074f, B:279:0x0761, B:284:0x0776, B:285:0x077e, B:287:0x0784, B:292:0x0792, B:296:0x07a3, B:300:0x07af, B:301:0x07b6, B:303:0x07c5, B:305:0x07d3, B:307:0x07e1, B:309:0x07ef, B:311:0x0809, B:312:0x083b, B:313:0x0842, B:314:0x0843, B:315:0x084a, B:316:0x084b, B:317:0x0852, B:318:0x0853, B:319:0x085a, B:320:0x085b, B:321:0x0862, B:299:0x07ab, B:295:0x079a, B:283:0x076d, B:278:0x0759, B:274:0x0747, B:270:0x0731, B:249:0x06d6, B:244:0x06c2, B:227:0x066f, B:223:0x0643, B:218:0x062f, B:213:0x061b, B:208:0x0605, B:203:0x05f4, B:199:0x05d9), top: B:327:0x047b }] */
    /* JADX WARN: Code duplicated, block: B:277:0x0755  */
    /* JADX WARN: Code duplicated, block: B:278:0x0759 A[Catch: all -> 0x054a, TryCatch #1 {all -> 0x054a, blocks: (B:171:0x047b, B:172:0x052c, B:174:0x0532, B:176:0x053f, B:180:0x054f, B:182:0x0559, B:183:0x0561, B:185:0x056b, B:186:0x0573, B:188:0x057d, B:189:0x0585, B:191:0x0597, B:193:0x05a4, B:194:0x05c6, B:196:0x05cc, B:200:0x05e3, B:204:0x05fa, B:209:0x0610, B:214:0x0622, B:219:0x0636, B:224:0x064a, B:228:0x0683, B:233:0x0692, B:235:0x069e, B:241:0x06b8, B:245:0x06ca, B:250:0x06df, B:251:0x06e7, B:253:0x06ed, B:255:0x06f5, B:257:0x06fd, B:267:0x0727, B:271:0x073d, B:275:0x074f, B:279:0x0761, B:284:0x0776, B:285:0x077e, B:287:0x0784, B:292:0x0792, B:296:0x07a3, B:300:0x07af, B:301:0x07b6, B:303:0x07c5, B:305:0x07d3, B:307:0x07e1, B:309:0x07ef, B:311:0x0809, B:312:0x083b, B:313:0x0842, B:314:0x0843, B:315:0x084a, B:316:0x084b, B:317:0x0852, B:318:0x0853, B:319:0x085a, B:320:0x085b, B:321:0x0862, B:299:0x07ab, B:295:0x079a, B:283:0x076d, B:278:0x0759, B:274:0x0747, B:270:0x0731, B:249:0x06d6, B:244:0x06c2, B:227:0x066f, B:223:0x0643, B:218:0x062f, B:213:0x061b, B:208:0x0605, B:203:0x05f4, B:199:0x05d9), top: B:327:0x047b }] */
    /* JADX WARN: Code duplicated, block: B:281:0x0767  */
    /* JADX WARN: Code duplicated, block: B:283:0x076d A[Catch: all -> 0x054a, TryCatch #1 {all -> 0x054a, blocks: (B:171:0x047b, B:172:0x052c, B:174:0x0532, B:176:0x053f, B:180:0x054f, B:182:0x0559, B:183:0x0561, B:185:0x056b, B:186:0x0573, B:188:0x057d, B:189:0x0585, B:191:0x0597, B:193:0x05a4, B:194:0x05c6, B:196:0x05cc, B:200:0x05e3, B:204:0x05fa, B:209:0x0610, B:214:0x0622, B:219:0x0636, B:224:0x064a, B:228:0x0683, B:233:0x0692, B:235:0x069e, B:241:0x06b8, B:245:0x06ca, B:250:0x06df, B:251:0x06e7, B:253:0x06ed, B:255:0x06f5, B:257:0x06fd, B:267:0x0727, B:271:0x073d, B:275:0x074f, B:279:0x0761, B:284:0x0776, B:285:0x077e, B:287:0x0784, B:292:0x0792, B:296:0x07a3, B:300:0x07af, B:301:0x07b6, B:303:0x07c5, B:305:0x07d3, B:307:0x07e1, B:309:0x07ef, B:311:0x0809, B:312:0x083b, B:313:0x0842, B:314:0x0843, B:315:0x084a, B:316:0x084b, B:317:0x0852, B:318:0x0853, B:319:0x085a, B:320:0x085b, B:321:0x0862, B:299:0x07ab, B:295:0x079a, B:283:0x076d, B:278:0x0759, B:274:0x0747, B:270:0x0731, B:249:0x06d6, B:244:0x06c2, B:227:0x066f, B:223:0x0643, B:218:0x062f, B:213:0x061b, B:208:0x0605, B:203:0x05f4, B:199:0x05d9), top: B:327:0x047b }] */
    /* JADX WARN: Code duplicated, block: B:287:0x0784 A[Catch: all -> 0x054a, TryCatch #1 {all -> 0x054a, blocks: (B:171:0x047b, B:172:0x052c, B:174:0x0532, B:176:0x053f, B:180:0x054f, B:182:0x0559, B:183:0x0561, B:185:0x056b, B:186:0x0573, B:188:0x057d, B:189:0x0585, B:191:0x0597, B:193:0x05a4, B:194:0x05c6, B:196:0x05cc, B:200:0x05e3, B:204:0x05fa, B:209:0x0610, B:214:0x0622, B:219:0x0636, B:224:0x064a, B:228:0x0683, B:233:0x0692, B:235:0x069e, B:241:0x06b8, B:245:0x06ca, B:250:0x06df, B:251:0x06e7, B:253:0x06ed, B:255:0x06f5, B:257:0x06fd, B:267:0x0727, B:271:0x073d, B:275:0x074f, B:279:0x0761, B:284:0x0776, B:285:0x077e, B:287:0x0784, B:292:0x0792, B:296:0x07a3, B:300:0x07af, B:301:0x07b6, B:303:0x07c5, B:305:0x07d3, B:307:0x07e1, B:309:0x07ef, B:311:0x0809, B:312:0x083b, B:313:0x0842, B:314:0x0843, B:315:0x084a, B:316:0x084b, B:317:0x0852, B:318:0x0853, B:319:0x085a, B:320:0x085b, B:321:0x0862, B:299:0x07ab, B:295:0x079a, B:283:0x076d, B:278:0x0759, B:274:0x0747, B:270:0x0731, B:249:0x06d6, B:244:0x06c2, B:227:0x066f, B:223:0x0643, B:218:0x062f, B:213:0x061b, B:208:0x0605, B:203:0x05f4, B:199:0x05d9), top: B:327:0x047b }] */
    /* JADX WARN: Code duplicated, block: B:289:0x078c  */
    /* JADX WARN: Code duplicated, block: B:290:0x078d  */
    /* JADX WARN: Code duplicated, block: B:291:0x0790  */
    /* JADX WARN: Code duplicated, block: B:294:0x0798  */
    /* JADX WARN: Code duplicated, block: B:295:0x079a A[Catch: all -> 0x054a, TryCatch #1 {all -> 0x054a, blocks: (B:171:0x047b, B:172:0x052c, B:174:0x0532, B:176:0x053f, B:180:0x054f, B:182:0x0559, B:183:0x0561, B:185:0x056b, B:186:0x0573, B:188:0x057d, B:189:0x0585, B:191:0x0597, B:193:0x05a4, B:194:0x05c6, B:196:0x05cc, B:200:0x05e3, B:204:0x05fa, B:209:0x0610, B:214:0x0622, B:219:0x0636, B:224:0x064a, B:228:0x0683, B:233:0x0692, B:235:0x069e, B:241:0x06b8, B:245:0x06ca, B:250:0x06df, B:251:0x06e7, B:253:0x06ed, B:255:0x06f5, B:257:0x06fd, B:267:0x0727, B:271:0x073d, B:275:0x074f, B:279:0x0761, B:284:0x0776, B:285:0x077e, B:287:0x0784, B:292:0x0792, B:296:0x07a3, B:300:0x07af, B:301:0x07b6, B:303:0x07c5, B:305:0x07d3, B:307:0x07e1, B:309:0x07ef, B:311:0x0809, B:312:0x083b, B:313:0x0842, B:314:0x0843, B:315:0x084a, B:316:0x084b, B:317:0x0852, B:318:0x0853, B:319:0x085a, B:320:0x085b, B:321:0x0862, B:299:0x07ab, B:295:0x079a, B:283:0x076d, B:278:0x0759, B:274:0x0747, B:270:0x0731, B:249:0x06d6, B:244:0x06c2, B:227:0x066f, B:223:0x0643, B:218:0x062f, B:213:0x061b, B:208:0x0605, B:203:0x05f4, B:199:0x05d9), top: B:327:0x047b }] */
    /* JADX WARN: Code duplicated, block: B:298:0x07a9  */
    /* JADX WARN: Code duplicated, block: B:299:0x07ab A[Catch: all -> 0x054a, TryCatch #1 {all -> 0x054a, blocks: (B:171:0x047b, B:172:0x052c, B:174:0x0532, B:176:0x053f, B:180:0x054f, B:182:0x0559, B:183:0x0561, B:185:0x056b, B:186:0x0573, B:188:0x057d, B:189:0x0585, B:191:0x0597, B:193:0x05a4, B:194:0x05c6, B:196:0x05cc, B:200:0x05e3, B:204:0x05fa, B:209:0x0610, B:214:0x0622, B:219:0x0636, B:224:0x064a, B:228:0x0683, B:233:0x0692, B:235:0x069e, B:241:0x06b8, B:245:0x06ca, B:250:0x06df, B:251:0x06e7, B:253:0x06ed, B:255:0x06f5, B:257:0x06fd, B:267:0x0727, B:271:0x073d, B:275:0x074f, B:279:0x0761, B:284:0x0776, B:285:0x077e, B:287:0x0784, B:292:0x0792, B:296:0x07a3, B:300:0x07af, B:301:0x07b6, B:303:0x07c5, B:305:0x07d3, B:307:0x07e1, B:309:0x07ef, B:311:0x0809, B:312:0x083b, B:313:0x0842, B:314:0x0843, B:315:0x084a, B:316:0x084b, B:317:0x0852, B:318:0x0853, B:319:0x085a, B:320:0x085b, B:321:0x0862, B:299:0x07ab, B:295:0x079a, B:283:0x076d, B:278:0x0759, B:274:0x0747, B:270:0x0731, B:249:0x06d6, B:244:0x06c2, B:227:0x066f, B:223:0x0643, B:218:0x062f, B:213:0x061b, B:208:0x0605, B:203:0x05f4, B:199:0x05d9), top: B:327:0x047b }] */
    /* JADX WARN: Code duplicated, block: B:303:0x07c5 A[Catch: all -> 0x054a, TryCatch #1 {all -> 0x054a, blocks: (B:171:0x047b, B:172:0x052c, B:174:0x0532, B:176:0x053f, B:180:0x054f, B:182:0x0559, B:183:0x0561, B:185:0x056b, B:186:0x0573, B:188:0x057d, B:189:0x0585, B:191:0x0597, B:193:0x05a4, B:194:0x05c6, B:196:0x05cc, B:200:0x05e3, B:204:0x05fa, B:209:0x0610, B:214:0x0622, B:219:0x0636, B:224:0x064a, B:228:0x0683, B:233:0x0692, B:235:0x069e, B:241:0x06b8, B:245:0x06ca, B:250:0x06df, B:251:0x06e7, B:253:0x06ed, B:255:0x06f5, B:257:0x06fd, B:267:0x0727, B:271:0x073d, B:275:0x074f, B:279:0x0761, B:284:0x0776, B:285:0x077e, B:287:0x0784, B:292:0x0792, B:296:0x07a3, B:300:0x07af, B:301:0x07b6, B:303:0x07c5, B:305:0x07d3, B:307:0x07e1, B:309:0x07ef, B:311:0x0809, B:312:0x083b, B:313:0x0842, B:314:0x0843, B:315:0x084a, B:316:0x084b, B:317:0x0852, B:318:0x0853, B:319:0x085a, B:320:0x085b, B:321:0x0862, B:299:0x07ab, B:295:0x079a, B:283:0x076d, B:278:0x0759, B:274:0x0747, B:270:0x0731, B:249:0x06d6, B:244:0x06c2, B:227:0x066f, B:223:0x0643, B:218:0x062f, B:213:0x061b, B:208:0x0605, B:203:0x05f4, B:199:0x05d9), top: B:327:0x047b }] */
    /* JADX WARN: Code duplicated, block: B:305:0x07d3 A[Catch: all -> 0x054a, TryCatch #1 {all -> 0x054a, blocks: (B:171:0x047b, B:172:0x052c, B:174:0x0532, B:176:0x053f, B:180:0x054f, B:182:0x0559, B:183:0x0561, B:185:0x056b, B:186:0x0573, B:188:0x057d, B:189:0x0585, B:191:0x0597, B:193:0x05a4, B:194:0x05c6, B:196:0x05cc, B:200:0x05e3, B:204:0x05fa, B:209:0x0610, B:214:0x0622, B:219:0x0636, B:224:0x064a, B:228:0x0683, B:233:0x0692, B:235:0x069e, B:241:0x06b8, B:245:0x06ca, B:250:0x06df, B:251:0x06e7, B:253:0x06ed, B:255:0x06f5, B:257:0x06fd, B:267:0x0727, B:271:0x073d, B:275:0x074f, B:279:0x0761, B:284:0x0776, B:285:0x077e, B:287:0x0784, B:292:0x0792, B:296:0x07a3, B:300:0x07af, B:301:0x07b6, B:303:0x07c5, B:305:0x07d3, B:307:0x07e1, B:309:0x07ef, B:311:0x0809, B:312:0x083b, B:313:0x0842, B:314:0x0843, B:315:0x084a, B:316:0x084b, B:317:0x0852, B:318:0x0853, B:319:0x085a, B:320:0x085b, B:321:0x0862, B:299:0x07ab, B:295:0x079a, B:283:0x076d, B:278:0x0759, B:274:0x0747, B:270:0x0731, B:249:0x06d6, B:244:0x06c2, B:227:0x066f, B:223:0x0643, B:218:0x062f, B:213:0x061b, B:208:0x0605, B:203:0x05f4, B:199:0x05d9), top: B:327:0x047b }] */
    /* JADX WARN: Code duplicated, block: B:307:0x07e1 A[Catch: all -> 0x054a, TryCatch #1 {all -> 0x054a, blocks: (B:171:0x047b, B:172:0x052c, B:174:0x0532, B:176:0x053f, B:180:0x054f, B:182:0x0559, B:183:0x0561, B:185:0x056b, B:186:0x0573, B:188:0x057d, B:189:0x0585, B:191:0x0597, B:193:0x05a4, B:194:0x05c6, B:196:0x05cc, B:200:0x05e3, B:204:0x05fa, B:209:0x0610, B:214:0x0622, B:219:0x0636, B:224:0x064a, B:228:0x0683, B:233:0x0692, B:235:0x069e, B:241:0x06b8, B:245:0x06ca, B:250:0x06df, B:251:0x06e7, B:253:0x06ed, B:255:0x06f5, B:257:0x06fd, B:267:0x0727, B:271:0x073d, B:275:0x074f, B:279:0x0761, B:284:0x0776, B:285:0x077e, B:287:0x0784, B:292:0x0792, B:296:0x07a3, B:300:0x07af, B:301:0x07b6, B:303:0x07c5, B:305:0x07d3, B:307:0x07e1, B:309:0x07ef, B:311:0x0809, B:312:0x083b, B:313:0x0842, B:314:0x0843, B:315:0x084a, B:316:0x084b, B:317:0x0852, B:318:0x0853, B:319:0x085a, B:320:0x085b, B:321:0x0862, B:299:0x07ab, B:295:0x079a, B:283:0x076d, B:278:0x0759, B:274:0x0747, B:270:0x0731, B:249:0x06d6, B:244:0x06c2, B:227:0x066f, B:223:0x0643, B:218:0x062f, B:213:0x061b, B:208:0x0605, B:203:0x05f4, B:199:0x05d9), top: B:327:0x047b }] */
    /* JADX WARN: Code duplicated, block: B:309:0x07ef A[Catch: all -> 0x054a, TryCatch #1 {all -> 0x054a, blocks: (B:171:0x047b, B:172:0x052c, B:174:0x0532, B:176:0x053f, B:180:0x054f, B:182:0x0559, B:183:0x0561, B:185:0x056b, B:186:0x0573, B:188:0x057d, B:189:0x0585, B:191:0x0597, B:193:0x05a4, B:194:0x05c6, B:196:0x05cc, B:200:0x05e3, B:204:0x05fa, B:209:0x0610, B:214:0x0622, B:219:0x0636, B:224:0x064a, B:228:0x0683, B:233:0x0692, B:235:0x069e, B:241:0x06b8, B:245:0x06ca, B:250:0x06df, B:251:0x06e7, B:253:0x06ed, B:255:0x06f5, B:257:0x06fd, B:267:0x0727, B:271:0x073d, B:275:0x074f, B:279:0x0761, B:284:0x0776, B:285:0x077e, B:287:0x0784, B:292:0x0792, B:296:0x07a3, B:300:0x07af, B:301:0x07b6, B:303:0x07c5, B:305:0x07d3, B:307:0x07e1, B:309:0x07ef, B:311:0x0809, B:312:0x083b, B:313:0x0842, B:314:0x0843, B:315:0x084a, B:316:0x084b, B:317:0x0852, B:318:0x0853, B:319:0x085a, B:320:0x085b, B:321:0x0862, B:299:0x07ab, B:295:0x079a, B:283:0x076d, B:278:0x0759, B:274:0x0747, B:270:0x0731, B:249:0x06d6, B:244:0x06c2, B:227:0x066f, B:223:0x0643, B:218:0x062f, B:213:0x061b, B:208:0x0605, B:203:0x05f4, B:199:0x05d9), top: B:327:0x047b }] */
    /* JADX WARN: Code duplicated, block: B:311:0x0809 A[Catch: all -> 0x054a, LOOP:4: B:194:0x05c6->B:311:0x0809, LOOP_END, TryCatch #1 {all -> 0x054a, blocks: (B:171:0x047b, B:172:0x052c, B:174:0x0532, B:176:0x053f, B:180:0x054f, B:182:0x0559, B:183:0x0561, B:185:0x056b, B:186:0x0573, B:188:0x057d, B:189:0x0585, B:191:0x0597, B:193:0x05a4, B:194:0x05c6, B:196:0x05cc, B:200:0x05e3, B:204:0x05fa, B:209:0x0610, B:214:0x0622, B:219:0x0636, B:224:0x064a, B:228:0x0683, B:233:0x0692, B:235:0x069e, B:241:0x06b8, B:245:0x06ca, B:250:0x06df, B:251:0x06e7, B:253:0x06ed, B:255:0x06f5, B:257:0x06fd, B:267:0x0727, B:271:0x073d, B:275:0x074f, B:279:0x0761, B:284:0x0776, B:285:0x077e, B:287:0x0784, B:292:0x0792, B:296:0x07a3, B:300:0x07af, B:301:0x07b6, B:303:0x07c5, B:305:0x07d3, B:307:0x07e1, B:309:0x07ef, B:311:0x0809, B:312:0x083b, B:313:0x0842, B:314:0x0843, B:315:0x084a, B:316:0x084b, B:317:0x0852, B:318:0x0853, B:319:0x085a, B:320:0x085b, B:321:0x0862, B:299:0x07ab, B:295:0x079a, B:283:0x076d, B:278:0x0759, B:274:0x0747, B:270:0x0731, B:249:0x06d6, B:244:0x06c2, B:227:0x066f, B:223:0x0643, B:218:0x062f, B:213:0x061b, B:208:0x0605, B:203:0x05f4, B:199:0x05d9), top: B:327:0x047b }] */
    /* JADX WARN: Code duplicated, block: B:338:0x0451 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:339:0x0449 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:340:0x0441 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:341:0x0439 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:342:0x0431 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:346:0x085b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:347:0x0853 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:348:0x084b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:349:0x0843 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:350:0x083b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x02e5 A[Catch: all -> 0x0146, TryCatch #0 {all -> 0x0146, blocks: (B:14:0x0077, B:15:0x0128, B:17:0x012e, B:19:0x013b, B:23:0x014b, B:25:0x0155, B:26:0x015d, B:28:0x0167, B:29:0x016f, B:31:0x0179, B:32:0x0181, B:34:0x0193, B:36:0x01a0, B:37:0x01c2, B:39:0x01c8, B:43:0x01df, B:47:0x01f6, B:52:0x020c, B:57:0x021e, B:62:0x0232, B:67:0x0246, B:72:0x027b, B:77:0x028a, B:79:0x0296, B:85:0x02b0, B:89:0x02c2, B:94:0x02d7, B:95:0x02df, B:97:0x02e5, B:99:0x02ed, B:101:0x02f5, B:111:0x031f, B:115:0x0335, B:119:0x0347, B:123:0x0359, B:128:0x036e, B:129:0x0376, B:131:0x037c, B:136:0x038a, B:140:0x039b, B:144:0x03a7, B:145:0x03ae, B:147:0x03bd, B:149:0x03cb, B:151:0x03d9, B:153:0x03e7, B:155:0x0401, B:156:0x0431, B:157:0x0438, B:158:0x0439, B:159:0x0440, B:160:0x0441, B:161:0x0448, B:162:0x0449, B:163:0x0450, B:164:0x0451, B:165:0x0458, B:143:0x03a3, B:139:0x0392, B:127:0x0365, B:122:0x0351, B:118:0x033f, B:114:0x0329, B:93:0x02ce, B:88:0x02ba, B:71:0x026b, B:66:0x023f, B:61:0x022b, B:56:0x0217, B:51:0x0201, B:46:0x01f0, B:42:0x01d5), top: B:326:0x0077 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x02ed A[Catch: all -> 0x0146, TryCatch #0 {all -> 0x0146, blocks: (B:14:0x0077, B:15:0x0128, B:17:0x012e, B:19:0x013b, B:23:0x014b, B:25:0x0155, B:26:0x015d, B:28:0x0167, B:29:0x016f, B:31:0x0179, B:32:0x0181, B:34:0x0193, B:36:0x01a0, B:37:0x01c2, B:39:0x01c8, B:43:0x01df, B:47:0x01f6, B:52:0x020c, B:57:0x021e, B:62:0x0232, B:67:0x0246, B:72:0x027b, B:77:0x028a, B:79:0x0296, B:85:0x02b0, B:89:0x02c2, B:94:0x02d7, B:95:0x02df, B:97:0x02e5, B:99:0x02ed, B:101:0x02f5, B:111:0x031f, B:115:0x0335, B:119:0x0347, B:123:0x0359, B:128:0x036e, B:129:0x0376, B:131:0x037c, B:136:0x038a, B:140:0x039b, B:144:0x03a7, B:145:0x03ae, B:147:0x03bd, B:149:0x03cb, B:151:0x03d9, B:153:0x03e7, B:155:0x0401, B:156:0x0431, B:157:0x0438, B:158:0x0439, B:159:0x0440, B:160:0x0441, B:161:0x0448, B:162:0x0449, B:163:0x0450, B:164:0x0451, B:165:0x0458, B:143:0x03a3, B:139:0x0392, B:127:0x0365, B:122:0x0351, B:118:0x033f, B:114:0x0329, B:93:0x02ce, B:88:0x02ba, B:71:0x026b, B:66:0x023f, B:61:0x022b, B:56:0x0217, B:51:0x0201, B:46:0x01f0, B:42:0x01d5), top: B:326:0x0077 }] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Exception {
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
        long j = this.c;
        int i16 = this.d;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                ab5 ab5Var = (ab5) obj2;
                ofu ofuVar = (ofu) obj;
                ofuVar.getClass();
                ufu ufuVarI1 = ofuVar.i1("\n            SELECT * FROM table_reviews\n            WHERE canonical_trail_id = ?\n            ORDER BY (NOT (comment IS NULL OR comment = '') ) DESC, created_at DESC\n            LIMIT ?\n        ");
                try {
                    ufuVarI1.p(1, j);
                    ufuVarI1.p(2, i16);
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
                        long j7 = ufuVarI1.getLong(iG);
                        Long lValueOf3 = ufuVarI1.isNull(iG2) ? null : Long.valueOf(ufuVarI1.getLong(iG2));
                        long j8 = ufuVarI1.getLong(iG3);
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
                        i25 = i28;
                        int i32 = iG6;
                        int i33 = i20;
                        int i34 = (int) ufuVarI1.getLong(i33);
                        int i35 = i19;
                        Integer numValueOf3 = ufuVarI1.isNull(i35) ? null : Integer.valueOf((int) ufuVarI1.getLong(i35));
                        boolean z = ((int) ufuVarI1.getLong(i18)) != 0;
                        i17 = i17;
                        String strQ14 = ufuVarI1.Q0(i17);
                        int i36 = iG15;
                        if (ufuVarI1.isNull(i36)) {
                            i = i33;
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
                                        i18 = i18;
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
                                        i18 = i18;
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
                                    iG6 = i32;
                                    iG21 = i7;
                                    iG22 = i8;
                                    iG4 = iG4;
                                    iG5 = iG5;
                                    iG2 = i29;
                                    i20 = i;
                                    iG15 = i36;
                                    i19 = i35;
                                    iG18 = i4;
                                    iG16 = i2;
                                    iG20 = i6;
                                    i18 = i18;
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
                                iG6 = i32;
                                iG21 = i7;
                                iG22 = i8;
                                iG4 = iG4;
                                iG5 = iG5;
                                iG2 = i29;
                                i20 = i;
                                iG15 = i36;
                                i19 = i35;
                                iG18 = i4;
                                iG16 = i2;
                                iG20 = i6;
                                i18 = i18;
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
                                iG6 = i32;
                                iG21 = i7;
                                iG22 = i8;
                                iG4 = iG4;
                                iG5 = iG5;
                                iG2 = i29;
                                i20 = i;
                                iG15 = i36;
                                i19 = i35;
                                iG18 = i4;
                                iG16 = i2;
                                iG20 = i6;
                                i18 = i18;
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
                            iG6 = i32;
                            iG21 = i7;
                            iG22 = i8;
                            iG4 = iG4;
                            iG5 = iG5;
                            iG2 = i29;
                            i20 = i;
                            iG15 = i36;
                            i19 = i35;
                            iG18 = i4;
                            iG16 = i2;
                            iG20 = i6;
                            i18 = i18;
                            iG17 = i3;
                            iG19 = i5;
                            i26 = i27;
                        } else {
                            i = i33;
                            i2 = iG16;
                        }
                        fhtVar = new fht(ufuVarI1.isNull(i36) ? null : ufuVarI1.Q0(i36), ufuVarI1.isNull(i2) ? null : ufuVarI1.Q0(i2));
                        i3 = iG17;
                        if (ufuVarI1.isNull(i3)) {
                            i4 = iG18;
                            if (ufuVarI1.isNull(i4)) {
                                i5 = iG19;
                                if (ufuVarI1.isNull(i5)) {
                                    i18 = i18;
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
                                    i18 = i18;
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
                                iG6 = i32;
                                iG21 = i7;
                                iG22 = i8;
                                iG4 = iG4;
                                iG5 = iG5;
                                iG2 = i29;
                                i20 = i;
                                iG15 = i36;
                                i19 = i35;
                                iG18 = i4;
                                iG16 = i2;
                                iG20 = i6;
                                i18 = i18;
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
                            iG6 = i32;
                            iG21 = i7;
                            iG22 = i8;
                            iG4 = iG4;
                            iG5 = iG5;
                            iG2 = i29;
                            i20 = i;
                            iG15 = i36;
                            i19 = i35;
                            iG18 = i4;
                            iG16 = i2;
                            iG20 = i6;
                            i18 = i18;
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
                            iG6 = i32;
                            iG21 = i7;
                            iG22 = i8;
                            iG4 = iG4;
                            iG5 = iG5;
                            iG2 = i29;
                            i20 = i;
                            iG15 = i36;
                            i19 = i35;
                            iG18 = i4;
                            iG16 = i2;
                            iG20 = i6;
                            i18 = i18;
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
                        iG6 = i32;
                        iG21 = i7;
                        iG22 = i8;
                        iG4 = iG4;
                        iG5 = iG5;
                        iG2 = i29;
                        i20 = i;
                        iG15 = i36;
                        i19 = i35;
                        iG18 = i4;
                        iG16 = i2;
                        iG20 = i6;
                        i18 = i18;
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
                dht dhtVar = (dht) obj2;
                ofu ofuVar2 = (ofu) obj;
                ofuVar2.getClass();
                ufu ufuVarI2 = ofuVar2.i1("\n            SELECT * FROM table_reviews\n            WHERE canonical_trail_id = ?\n            ORDER BY (NOT (comment IS NULL OR comment = '') ) DESC, created_at DESC\n            LIMIT ?\n        ");
                try {
                    ufuVarI2.p(1, j);
                    ufuVarI2.p(2, i16);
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
                    int i37 = iG36;
                    qjj qjjVar7 = new qjj((Object) null);
                    int i38 = iG35;
                    qjj qjjVar8 = new qjj((Object) null);
                    int i39 = iG34;
                    qjj qjjVar9 = new qjj((Object) null);
                    int i40 = iG33;
                    qjj qjjVar10 = new qjj((Object) null);
                    int i41 = iG32;
                    qjj qjjVar11 = new qjj((Object) null);
                    int i42 = iG31;
                    qjj qjjVar12 = new qjj((Object) null);
                    while (ufuVarI2.g1()) {
                        int i43 = iG30;
                        int i44 = iG29;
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
                        iG30 = i43;
                        iG29 = i44;
                    }
                    int i45 = iG30;
                    int i46 = iG29;
                    ufuVarI2.reset();
                    dhtVar.o(ofuVar2, qjjVar7);
                    dhtVar.n(ofuVar2, qjjVar8);
                    dhtVar.p(ofuVar2, qjjVar9);
                    dhtVar.q(ofuVar2, qjjVar10);
                    dhtVar.r(ofuVar2, qjjVar11);
                    dhtVar.m(ofuVar2, qjjVar12);
                    ArrayList arrayList2 = new ArrayList();
                    while (ufuVarI2.g1()) {
                        long j14 = ufuVarI2.getLong(iG23);
                        Long lValueOf5 = ufuVarI2.isNull(iG24) ? null : Long.valueOf(ufuVarI2.getLong(iG24));
                        long j15 = ufuVarI2.getLong(iG25);
                        String strQ15 = ufuVarI2.Q0(iG26);
                        String strQ16 = ufuVarI2.isNull(iG27) ? null : ufuVarI2.Q0(iG27);
                        Long lValueOf6 = ufuVarI2.isNull(iG28) ? null : Long.valueOf(ufuVarI2.getLong(iG28));
                        int i47 = i46;
                        String strQ17 = ufuVarI2.isNull(i47) ? null : ufuVarI2.Q0(i47);
                        int i48 = i45;
                        String strQ18 = ufuVarI2.isNull(i48) ? null : ufuVarI2.Q0(i48);
                        int i49 = iG24;
                        int i50 = i42;
                        String strQ19 = ufuVarI2.isNull(i50) ? null : ufuVarI2.Q0(i50);
                        i42 = i50;
                        int i51 = i41;
                        String strQ20 = ufuVarI2.Q0(i51);
                        i41 = i51;
                        i45 = i48;
                        int i52 = iG28;
                        i40 = i40;
                        int i53 = (int) ufuVarI2.getLong(i40);
                        int i54 = i39;
                        Integer numValueOf4 = ufuVarI2.isNull(i54) ? null : Integer.valueOf((int) ufuVarI2.getLong(i54));
                        int i55 = i54;
                        int i56 = i38;
                        boolean z2 = ((int) ufuVarI2.getLong(i56)) != 0;
                        int i57 = i37;
                        String strQ21 = ufuVarI2.Q0(i57);
                        int i58 = iG37;
                        if (ufuVarI2.isNull(i58)) {
                            i38 = i56;
                            i9 = iG38;
                            if (ufuVarI2.isNull(i9)) {
                                i9 = i9;
                                i55 = i55;
                                fhtVar2 = null;
                            }
                            i10 = iG39;
                            if (ufuVarI2.isNull(i10)) {
                                i11 = iG40;
                                if (ufuVarI2.isNull(i11)) {
                                    i12 = iG41;
                                    if (ufuVarI2.isNull(i12)) {
                                        i58 = i58;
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
                                        i58 = i58;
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
                                    hhtVar2 = new hht(j14, lValueOf5, j15, strQ15, strQ16, lValueOf6, strQ17, strQ18, strQ19, strQ20, i53, numValueOf4, z2, strQ21, fhtVar2, ehtVar2, ghtVar2);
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
                                    iG28 = i52;
                                    iG43 = i14;
                                    iG44 = i15;
                                    iG27 = iG27;
                                    iG40 = i11;
                                    iG25 = iG25;
                                    iG42 = i13;
                                    iG24 = i49;
                                    i39 = i55;
                                    iG38 = i9;
                                    i37 = i57;
                                    iG37 = i58;
                                    iG39 = i10;
                                    iG41 = i12;
                                    i46 = i47;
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
                                hhtVar2 = new hht(j14, lValueOf5, j15, strQ15, strQ16, lValueOf6, strQ17, strQ18, strQ19, strQ20, i53, numValueOf4, z2, strQ21, fhtVar2, ehtVar2, ghtVar2);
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
                                iG28 = i52;
                                iG43 = i14;
                                iG44 = i15;
                                iG27 = iG27;
                                iG40 = i11;
                                iG25 = iG25;
                                iG42 = i13;
                                iG24 = i49;
                                i39 = i55;
                                iG38 = i9;
                                i37 = i57;
                                iG37 = i58;
                                iG39 = i10;
                                iG41 = i12;
                                i46 = i47;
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
                                hhtVar2 = new hht(j14, lValueOf5, j15, strQ15, strQ16, lValueOf6, strQ17, strQ18, strQ19, strQ20, i53, numValueOf4, z2, strQ21, fhtVar2, ehtVar2, ghtVar2);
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
                                iG28 = i52;
                                iG43 = i14;
                                iG44 = i15;
                                iG27 = iG27;
                                iG40 = i11;
                                iG25 = iG25;
                                iG42 = i13;
                                iG24 = i49;
                                i39 = i55;
                                iG38 = i9;
                                i37 = i57;
                                iG37 = i58;
                                iG39 = i10;
                                iG41 = i12;
                                i46 = i47;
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
                            hhtVar2 = new hht(j14, lValueOf5, j15, strQ15, strQ16, lValueOf6, strQ17, strQ18, strQ19, strQ20, i53, numValueOf4, z2, strQ21, fhtVar2, ehtVar2, ghtVar2);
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
                            iG28 = i52;
                            iG43 = i14;
                            iG44 = i15;
                            iG27 = iG27;
                            iG40 = i11;
                            iG25 = iG25;
                            iG42 = i13;
                            iG24 = i49;
                            i39 = i55;
                            iG38 = i9;
                            i37 = i57;
                            iG37 = i58;
                            iG39 = i10;
                            iG41 = i12;
                            i46 = i47;
                        } else {
                            i38 = i56;
                            i9 = iG38;
                        }
                        fhtVar2 = new fht(ufuVarI2.isNull(i58) ? null : ufuVarI2.Q0(i58), ufuVarI2.isNull(i9) ? null : ufuVarI2.Q0(i9));
                        i10 = iG39;
                        if (ufuVarI2.isNull(i10)) {
                            i11 = iG40;
                            if (ufuVarI2.isNull(i11)) {
                                i12 = iG41;
                                if (ufuVarI2.isNull(i12)) {
                                    i58 = i58;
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
                                    i58 = i58;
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
                                hhtVar2 = new hht(j14, lValueOf5, j15, strQ15, strQ16, lValueOf6, strQ17, strQ18, strQ19, strQ20, i53, numValueOf4, z2, strQ21, fhtVar2, ehtVar2, ghtVar2);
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
                                iG28 = i52;
                                iG43 = i14;
                                iG44 = i15;
                                iG27 = iG27;
                                iG40 = i11;
                                iG25 = iG25;
                                iG42 = i13;
                                iG24 = i49;
                                i39 = i55;
                                iG38 = i9;
                                i37 = i57;
                                iG37 = i58;
                                iG39 = i10;
                                iG41 = i12;
                                i46 = i47;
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
                            hhtVar2 = new hht(j14, lValueOf5, j15, strQ15, strQ16, lValueOf6, strQ17, strQ18, strQ19, strQ20, i53, numValueOf4, z2, strQ21, fhtVar2, ehtVar2, ghtVar2);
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
                            iG28 = i52;
                            iG43 = i14;
                            iG44 = i15;
                            iG27 = iG27;
                            iG40 = i11;
                            iG25 = iG25;
                            iG42 = i13;
                            iG24 = i49;
                            i39 = i55;
                            iG38 = i9;
                            i37 = i57;
                            iG37 = i58;
                            iG39 = i10;
                            iG41 = i12;
                            i46 = i47;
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
                            hhtVar2 = new hht(j14, lValueOf5, j15, strQ15, strQ16, lValueOf6, strQ17, strQ18, strQ19, strQ20, i53, numValueOf4, z2, strQ21, fhtVar2, ehtVar2, ghtVar2);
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
                            iG28 = i52;
                            iG43 = i14;
                            iG44 = i15;
                            iG27 = iG27;
                            iG40 = i11;
                            iG25 = iG25;
                            iG42 = i13;
                            iG24 = i49;
                            i39 = i55;
                            iG38 = i9;
                            i37 = i57;
                            iG37 = i58;
                            iG39 = i10;
                            iG41 = i12;
                            i46 = i47;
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
                        hhtVar2 = new hht(j14, lValueOf5, j15, strQ15, strQ16, lValueOf6, strQ17, strQ18, strQ19, strQ20, i53, numValueOf4, z2, strQ21, fhtVar2, ehtVar2, ghtVar2);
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
                        iG28 = i52;
                        iG43 = i14;
                        iG44 = i15;
                        iG27 = iG27;
                        iG40 = i11;
                        iG25 = iG25;
                        iG42 = i13;
                        iG24 = i49;
                        i39 = i55;
                        iG38 = i9;
                        i37 = i57;
                        iG37 = i58;
                        iG39 = i10;
                        iG41 = i12;
                        i46 = i47;
                    }
                    ufuVarI2.close();
                    return arrayList2;
                } catch (Throwable th2) {
                    ufuVarI2.close();
                    throw th2;
                }
            default:
                idq idqVar = (idq) obj;
                idqVar.getClass();
                int i59 = 0;
                for (jdq jdqVar : (ArrayList) obj2) {
                    int i60 = jdqVar.b + i16 + i59;
                    if (i60 <= b96.h(j)) {
                        idqVar.r(jdqVar, i59, 0, 0.0f);
                        i59 = i60;
                    }
                }
                return Unit.a;
        }
    }

    public /* synthetic */ ta5(byte b, int i, long j, Object obj) {
        this.b = b;
        this.c = j;
        this.d = i;
        this.e = obj;
    }
}
