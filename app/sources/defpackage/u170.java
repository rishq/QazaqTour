package defpackage;

import android.media.MediaCodecInfo;
import android.util.Pair;
import com.google.android.gms.internal.ads.zzsn;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class u170 {
    public static final HashMap a = new HashMap();

    public static String a(r670 r670Var) {
        Pair pairA;
        String str = r670Var.m;
        String str2 = r670Var.m;
        if ("audio/eac3-joc".equals(str)) {
            return "audio/eac3";
        }
        if ("video/dolby-vision".equals(str2) && (pairA = i250.a(r670Var)) != null) {
            int iIntValue = ((Integer) pairA.first).intValue();
            if (iIntValue == 16 || iIntValue == 256) {
                return "video/hevc";
            }
            if (iIntValue == 512) {
                return "video/avc";
            }
            if (iIntValue == 1024) {
                return "video/av01";
            }
        }
        if ("video/mv-hevc".equals(str2)) {
            return "video/hevc";
        }
        return null;
    }

    public static synchronized List b(String str, boolean z, boolean z2) {
        try {
            r170 r170Var = new r170(str, z, z2);
            HashMap map = a;
            List list = (List) map.get(r170Var);
            if (list != null) {
                return list;
            }
            ArrayList arrayListD = d(r170Var, new ppk(z, z2));
            byte b = 11;
            if (z && arrayListD.isEmpty() && vi50.a <= 23) {
                arrayListD = d(r170Var, new s760(b));
                if (!arrayListD.isEmpty()) {
                    uwm.T("MediaCodecUtil", "MediaCodecList API didn't list secure decoder for: " + str + ". Assuming: " + ((h170) arrayListD.get(0)).a);
                }
            }
            if ("audio/raw".equals(str)) {
                if (vi50.a < 26 && vi50.b.equals("R9") && arrayListD.size() == 1 && ((h170) arrayListD.get(0)).a.equals("OMX.MTK.AUDIO.DECODER.RAW")) {
                    arrayListD.add(h170.b("OMX.google.raw.decoder", "audio/raw", "audio/raw", null, false, false));
                }
                Collections.sort(arrayListD, new pv20(new r760(b), (byte) 2));
            }
            if (vi50.a < 32 && arrayListD.size() > 1 && "OMX.qti.audio.decoder.flac".equals(((h170) arrayListD.get(0)).a)) {
                arrayListD.add((h170) arrayListD.remove(0));
            }
            o160 o160VarT = o160.t(arrayListD);
            map.put(r170Var, o160VarT);
            return o160VarT;
        } catch (Throwable th) {
            throw th;
        }
    }

    public static g260 c(r670 r670Var, boolean z, boolean z2) {
        Iterable iterableB;
        List listB = b(r670Var.m, z, z2);
        String strA = a(r670Var);
        if (strA == null) {
            m160 m160Var = o160.c;
            iterableB = g260.f;
        } else {
            iterableB = b(strA, z, z2);
        }
        m160 m160Var2 = o160.c;
        l160 l160Var = new l160(4);
        l160Var.c(listB);
        l160Var.c(iterableB);
        return l160Var.f();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0178 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:101:0x017a  */
    /* JADX WARN: Code duplicated, block: B:104:0x0182 A[Catch: Exception -> 0x0187, TryCatch #2 {Exception -> 0x0187, blocks: (B:90:0x015e, B:96:0x0169, B:102:0x017c, B:104:0x0182, B:111:0x0195, B:113:0x019c, B:114:0x01a0, B:116:0x01b0, B:118:0x01b8, B:107:0x018c), top: B:155:0x015e }] */
    /* JADX WARN: Code duplicated, block: B:107:0x018c A[Catch: Exception -> 0x0187, TryCatch #2 {Exception -> 0x0187, blocks: (B:90:0x015e, B:96:0x0169, B:102:0x017c, B:104:0x0182, B:111:0x0195, B:113:0x019c, B:114:0x01a0, B:116:0x01b0, B:118:0x01b8, B:107:0x018c), top: B:155:0x015e }] */
    /* JADX WARN: Code duplicated, block: B:109:0x0192  */
    /* JADX WARN: Code duplicated, block: B:110:0x0193  */
    /* JADX WARN: Code duplicated, block: B:113:0x019c A[Catch: Exception -> 0x0187, TryCatch #2 {Exception -> 0x0187, blocks: (B:90:0x015e, B:96:0x0169, B:102:0x017c, B:104:0x0182, B:111:0x0195, B:113:0x019c, B:114:0x01a0, B:116:0x01b0, B:118:0x01b8, B:107:0x018c), top: B:155:0x015e }] */
    /* JADX WARN: Code duplicated, block: B:114:0x01a0 A[Catch: Exception -> 0x0187, TryCatch #2 {Exception -> 0x0187, blocks: (B:90:0x015e, B:96:0x0169, B:102:0x017c, B:104:0x0182, B:111:0x0195, B:113:0x019c, B:114:0x01a0, B:116:0x01b0, B:118:0x01b8, B:107:0x018c), top: B:155:0x015e }] */
    /* JADX WARN: Code duplicated, block: B:116:0x01b0 A[Catch: Exception -> 0x0187, TryCatch #2 {Exception -> 0x0187, blocks: (B:90:0x015e, B:96:0x0169, B:102:0x017c, B:104:0x0182, B:111:0x0195, B:113:0x019c, B:114:0x01a0, B:116:0x01b0, B:118:0x01b8, B:107:0x018c), top: B:155:0x015e }] */
    /* JADX WARN: Code duplicated, block: B:120:0x01bf A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:121:0x01c1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:133:0x01de A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:141:0x0204 A[Catch: Exception -> 0x024f, TRY_ENTER, TryCatch #0 {Exception -> 0x024f, blocks: (B:3:0x000a, B:5:0x001c, B:7:0x0026, B:10:0x0031, B:14:0x0040, B:21:0x0050, B:23:0x0058, B:25:0x0060, B:27:0x006a, B:29:0x0074, B:31:0x007c, B:33:0x0084, B:35:0x008c, B:37:0x0094, B:39:0x009c, B:41:0x00a4, B:45:0x00b0, B:47:0x00b8, B:49:0x00c0, B:51:0x00c8, B:138:0x01fc, B:141:0x0204, B:143:0x020a, B:144:0x0224, B:145:0x0245, B:54:0x00d4, B:55:0x00d9, B:57:0x00e2, B:60:0x00ed, B:62:0x00f5, B:67:0x0103, B:69:0x010b, B:72:0x0116, B:74:0x011e, B:77:0x0129, B:79:0x0131, B:82:0x013c, B:84:0x0144), top: B:151:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:153:0x0150 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:163:0x0224 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:168:0x0246 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:171:0x00d9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:172:0x00d2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:17:0x0047  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c0 A[Catch: Exception -> 0x024f, TryCatch #0 {Exception -> 0x024f, blocks: (B:3:0x000a, B:5:0x001c, B:7:0x0026, B:10:0x0031, B:14:0x0040, B:21:0x0050, B:23:0x0058, B:25:0x0060, B:27:0x006a, B:29:0x0074, B:31:0x007c, B:33:0x0084, B:35:0x008c, B:37:0x0094, B:39:0x009c, B:41:0x00a4, B:45:0x00b0, B:47:0x00b8, B:49:0x00c0, B:51:0x00c8, B:138:0x01fc, B:141:0x0204, B:143:0x020a, B:144:0x0224, B:145:0x0245, B:54:0x00d4, B:55:0x00d9, B:57:0x00e2, B:60:0x00ed, B:62:0x00f5, B:67:0x0103, B:69:0x010b, B:72:0x0116, B:74:0x011e, B:77:0x0129, B:79:0x0131, B:82:0x013c, B:84:0x0144), top: B:151:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00c8 A[Catch: Exception -> 0x024f, TryCatch #0 {Exception -> 0x024f, blocks: (B:3:0x000a, B:5:0x001c, B:7:0x0026, B:10:0x0031, B:14:0x0040, B:21:0x0050, B:23:0x0058, B:25:0x0060, B:27:0x006a, B:29:0x0074, B:31:0x007c, B:33:0x0084, B:35:0x008c, B:37:0x0094, B:39:0x009c, B:41:0x00a4, B:45:0x00b0, B:47:0x00b8, B:49:0x00c0, B:51:0x00c8, B:138:0x01fc, B:141:0x0204, B:143:0x020a, B:144:0x0224, B:145:0x0245, B:54:0x00d4, B:55:0x00d9, B:57:0x00e2, B:60:0x00ed, B:62:0x00f5, B:67:0x0103, B:69:0x010b, B:72:0x0116, B:74:0x011e, B:77:0x0129, B:79:0x0131, B:82:0x013c, B:84:0x0144), top: B:151:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:54:0x00d4 A[Catch: Exception -> 0x024f, LOOP:1: B:50:0x00c6->B:54:0x00d4, LOOP_END, TryCatch #0 {Exception -> 0x024f, blocks: (B:3:0x000a, B:5:0x001c, B:7:0x0026, B:10:0x0031, B:14:0x0040, B:21:0x0050, B:23:0x0058, B:25:0x0060, B:27:0x006a, B:29:0x0074, B:31:0x007c, B:33:0x0084, B:35:0x008c, B:37:0x0094, B:39:0x009c, B:41:0x00a4, B:45:0x00b0, B:47:0x00b8, B:49:0x00c0, B:51:0x00c8, B:138:0x01fc, B:141:0x0204, B:143:0x020a, B:144:0x0224, B:145:0x0245, B:54:0x00d4, B:55:0x00d9, B:57:0x00e2, B:60:0x00ed, B:62:0x00f5, B:67:0x0103, B:69:0x010b, B:72:0x0116, B:74:0x011e, B:77:0x0129, B:79:0x0131, B:82:0x013c, B:84:0x0144), top: B:151:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:57:0x00e2 A[Catch: Exception -> 0x024f, TryCatch #0 {Exception -> 0x024f, blocks: (B:3:0x000a, B:5:0x001c, B:7:0x0026, B:10:0x0031, B:14:0x0040, B:21:0x0050, B:23:0x0058, B:25:0x0060, B:27:0x006a, B:29:0x0074, B:31:0x007c, B:33:0x0084, B:35:0x008c, B:37:0x0094, B:39:0x009c, B:41:0x00a4, B:45:0x00b0, B:47:0x00b8, B:49:0x00c0, B:51:0x00c8, B:138:0x01fc, B:141:0x0204, B:143:0x020a, B:144:0x0224, B:145:0x0245, B:54:0x00d4, B:55:0x00d9, B:57:0x00e2, B:60:0x00ed, B:62:0x00f5, B:67:0x0103, B:69:0x010b, B:72:0x0116, B:74:0x011e, B:77:0x0129, B:79:0x0131, B:82:0x013c, B:84:0x0144), top: B:151:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:59:0x00ea A[EDGE_INSN: B:59:0x00ea->B:87:0x014e BREAK  A[LOOP:1: B:50:0x00c6->B:54:0x00d4]] */
    /* JADX WARN: Code duplicated, block: B:60:0x00ed A[Catch: Exception -> 0x024f, TryCatch #0 {Exception -> 0x024f, blocks: (B:3:0x000a, B:5:0x001c, B:7:0x0026, B:10:0x0031, B:14:0x0040, B:21:0x0050, B:23:0x0058, B:25:0x0060, B:27:0x006a, B:29:0x0074, B:31:0x007c, B:33:0x0084, B:35:0x008c, B:37:0x0094, B:39:0x009c, B:41:0x00a4, B:45:0x00b0, B:47:0x00b8, B:49:0x00c0, B:51:0x00c8, B:138:0x01fc, B:141:0x0204, B:143:0x020a, B:144:0x0224, B:145:0x0245, B:54:0x00d4, B:55:0x00d9, B:57:0x00e2, B:60:0x00ed, B:62:0x00f5, B:67:0x0103, B:69:0x010b, B:72:0x0116, B:74:0x011e, B:77:0x0129, B:79:0x0131, B:82:0x013c, B:84:0x0144), top: B:151:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:62:0x00f5 A[Catch: Exception -> 0x024f, TryCatch #0 {Exception -> 0x024f, blocks: (B:3:0x000a, B:5:0x001c, B:7:0x0026, B:10:0x0031, B:14:0x0040, B:21:0x0050, B:23:0x0058, B:25:0x0060, B:27:0x006a, B:29:0x0074, B:31:0x007c, B:33:0x0084, B:35:0x008c, B:37:0x0094, B:39:0x009c, B:41:0x00a4, B:45:0x00b0, B:47:0x00b8, B:49:0x00c0, B:51:0x00c8, B:138:0x01fc, B:141:0x0204, B:143:0x020a, B:144:0x0224, B:145:0x0245, B:54:0x00d4, B:55:0x00d9, B:57:0x00e2, B:60:0x00ed, B:62:0x00f5, B:67:0x0103, B:69:0x010b, B:72:0x0116, B:74:0x011e, B:77:0x0129, B:79:0x0131, B:82:0x013c, B:84:0x0144), top: B:151:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:65:0x00fe A[EDGE_INSN: B:65:0x00fe->B:87:0x014e BREAK  A[LOOP:1: B:50:0x00c6->B:54:0x00d4]] */
    /* JADX WARN: Code duplicated, block: B:67:0x0103 A[Catch: Exception -> 0x024f, TryCatch #0 {Exception -> 0x024f, blocks: (B:3:0x000a, B:5:0x001c, B:7:0x0026, B:10:0x0031, B:14:0x0040, B:21:0x0050, B:23:0x0058, B:25:0x0060, B:27:0x006a, B:29:0x0074, B:31:0x007c, B:33:0x0084, B:35:0x008c, B:37:0x0094, B:39:0x009c, B:41:0x00a4, B:45:0x00b0, B:47:0x00b8, B:49:0x00c0, B:51:0x00c8, B:138:0x01fc, B:141:0x0204, B:143:0x020a, B:144:0x0224, B:145:0x0245, B:54:0x00d4, B:55:0x00d9, B:57:0x00e2, B:60:0x00ed, B:62:0x00f5, B:67:0x0103, B:69:0x010b, B:72:0x0116, B:74:0x011e, B:77:0x0129, B:79:0x0131, B:82:0x013c, B:84:0x0144), top: B:151:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:69:0x010b A[Catch: Exception -> 0x024f, TryCatch #0 {Exception -> 0x024f, blocks: (B:3:0x000a, B:5:0x001c, B:7:0x0026, B:10:0x0031, B:14:0x0040, B:21:0x0050, B:23:0x0058, B:25:0x0060, B:27:0x006a, B:29:0x0074, B:31:0x007c, B:33:0x0084, B:35:0x008c, B:37:0x0094, B:39:0x009c, B:41:0x00a4, B:45:0x00b0, B:47:0x00b8, B:49:0x00c0, B:51:0x00c8, B:138:0x01fc, B:141:0x0204, B:143:0x020a, B:144:0x0224, B:145:0x0245, B:54:0x00d4, B:55:0x00d9, B:57:0x00e2, B:60:0x00ed, B:62:0x00f5, B:67:0x0103, B:69:0x010b, B:72:0x0116, B:74:0x011e, B:77:0x0129, B:79:0x0131, B:82:0x013c, B:84:0x0144), top: B:151:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0113 A[EDGE_INSN: B:71:0x0113->B:87:0x014e BREAK  A[LOOP:1: B:50:0x00c6->B:54:0x00d4]] */
    /* JADX WARN: Code duplicated, block: B:72:0x0116 A[Catch: Exception -> 0x024f, TryCatch #0 {Exception -> 0x024f, blocks: (B:3:0x000a, B:5:0x001c, B:7:0x0026, B:10:0x0031, B:14:0x0040, B:21:0x0050, B:23:0x0058, B:25:0x0060, B:27:0x006a, B:29:0x0074, B:31:0x007c, B:33:0x0084, B:35:0x008c, B:37:0x0094, B:39:0x009c, B:41:0x00a4, B:45:0x00b0, B:47:0x00b8, B:49:0x00c0, B:51:0x00c8, B:138:0x01fc, B:141:0x0204, B:143:0x020a, B:144:0x0224, B:145:0x0245, B:54:0x00d4, B:55:0x00d9, B:57:0x00e2, B:60:0x00ed, B:62:0x00f5, B:67:0x0103, B:69:0x010b, B:72:0x0116, B:74:0x011e, B:77:0x0129, B:79:0x0131, B:82:0x013c, B:84:0x0144), top: B:151:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:74:0x011e A[Catch: Exception -> 0x024f, TryCatch #0 {Exception -> 0x024f, blocks: (B:3:0x000a, B:5:0x001c, B:7:0x0026, B:10:0x0031, B:14:0x0040, B:21:0x0050, B:23:0x0058, B:25:0x0060, B:27:0x006a, B:29:0x0074, B:31:0x007c, B:33:0x0084, B:35:0x008c, B:37:0x0094, B:39:0x009c, B:41:0x00a4, B:45:0x00b0, B:47:0x00b8, B:49:0x00c0, B:51:0x00c8, B:138:0x01fc, B:141:0x0204, B:143:0x020a, B:144:0x0224, B:145:0x0245, B:54:0x00d4, B:55:0x00d9, B:57:0x00e2, B:60:0x00ed, B:62:0x00f5, B:67:0x0103, B:69:0x010b, B:72:0x0116, B:74:0x011e, B:77:0x0129, B:79:0x0131, B:82:0x013c, B:84:0x0144), top: B:151:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:77:0x0129 A[Catch: Exception -> 0x024f, TryCatch #0 {Exception -> 0x024f, blocks: (B:3:0x000a, B:5:0x001c, B:7:0x0026, B:10:0x0031, B:14:0x0040, B:21:0x0050, B:23:0x0058, B:25:0x0060, B:27:0x006a, B:29:0x0074, B:31:0x007c, B:33:0x0084, B:35:0x008c, B:37:0x0094, B:39:0x009c, B:41:0x00a4, B:45:0x00b0, B:47:0x00b8, B:49:0x00c0, B:51:0x00c8, B:138:0x01fc, B:141:0x0204, B:143:0x020a, B:144:0x0224, B:145:0x0245, B:54:0x00d4, B:55:0x00d9, B:57:0x00e2, B:60:0x00ed, B:62:0x00f5, B:67:0x0103, B:69:0x010b, B:72:0x0116, B:74:0x011e, B:77:0x0129, B:79:0x0131, B:82:0x013c, B:84:0x0144), top: B:151:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:79:0x0131 A[Catch: Exception -> 0x024f, TryCatch #0 {Exception -> 0x024f, blocks: (B:3:0x000a, B:5:0x001c, B:7:0x0026, B:10:0x0031, B:14:0x0040, B:21:0x0050, B:23:0x0058, B:25:0x0060, B:27:0x006a, B:29:0x0074, B:31:0x007c, B:33:0x0084, B:35:0x008c, B:37:0x0094, B:39:0x009c, B:41:0x00a4, B:45:0x00b0, B:47:0x00b8, B:49:0x00c0, B:51:0x00c8, B:138:0x01fc, B:141:0x0204, B:143:0x020a, B:144:0x0224, B:145:0x0245, B:54:0x00d4, B:55:0x00d9, B:57:0x00e2, B:60:0x00ed, B:62:0x00f5, B:67:0x0103, B:69:0x010b, B:72:0x0116, B:74:0x011e, B:77:0x0129, B:79:0x0131, B:82:0x013c, B:84:0x0144), top: B:151:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:82:0x013c A[Catch: Exception -> 0x024f, TryCatch #0 {Exception -> 0x024f, blocks: (B:3:0x000a, B:5:0x001c, B:7:0x0026, B:10:0x0031, B:14:0x0040, B:21:0x0050, B:23:0x0058, B:25:0x0060, B:27:0x006a, B:29:0x0074, B:31:0x007c, B:33:0x0084, B:35:0x008c, B:37:0x0094, B:39:0x009c, B:41:0x00a4, B:45:0x00b0, B:47:0x00b8, B:49:0x00c0, B:51:0x00c8, B:138:0x01fc, B:141:0x0204, B:143:0x020a, B:144:0x0224, B:145:0x0245, B:54:0x00d4, B:55:0x00d9, B:57:0x00e2, B:60:0x00ed, B:62:0x00f5, B:67:0x0103, B:69:0x010b, B:72:0x0116, B:74:0x011e, B:77:0x0129, B:79:0x0131, B:82:0x013c, B:84:0x0144), top: B:151:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:84:0x0144 A[Catch: Exception -> 0x024f, TryCatch #0 {Exception -> 0x024f, blocks: (B:3:0x000a, B:5:0x001c, B:7:0x0026, B:10:0x0031, B:14:0x0040, B:21:0x0050, B:23:0x0058, B:25:0x0060, B:27:0x006a, B:29:0x0074, B:31:0x007c, B:33:0x0084, B:35:0x008c, B:37:0x0094, B:39:0x009c, B:41:0x00a4, B:45:0x00b0, B:47:0x00b8, B:49:0x00c0, B:51:0x00c8, B:138:0x01fc, B:141:0x0204, B:143:0x020a, B:144:0x0224, B:145:0x0245, B:54:0x00d4, B:55:0x00d9, B:57:0x00e2, B:60:0x00ed, B:62:0x00f5, B:67:0x0103, B:69:0x010b, B:72:0x0116, B:74:0x011e, B:77:0x0129, B:79:0x0131, B:82:0x013c, B:84:0x0144), top: B:151:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:92:0x0162 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:93:0x0164  */
    /* JADX WARN: Code duplicated, block: B:94:0x0165 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:95:0x0167  */
    /* JADX WARN: Code duplicated, block: B:96:0x0169 A[Catch: Exception -> 0x0187, TryCatch #2 {Exception -> 0x0187, blocks: (B:90:0x015e, B:96:0x0169, B:102:0x017c, B:104:0x0182, B:111:0x0195, B:113:0x019c, B:114:0x01a0, B:116:0x01b0, B:118:0x01b8, B:107:0x018c), top: B:155:0x015e }] */
    /* JADX WARN: Code duplicated, block: B:98:0x0175 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:99:0x0177  */
    public static ArrayList d(r170 r170Var, s170 s170Var) throws zzsn {
        String str;
        int i;
        String[] supportedTypes;
        int length;
        int i2;
        String str2;
        String str3;
        MediaCodecInfo.CodecCapabilities capabilitiesForType;
        boolean zG;
        boolean zL;
        boolean zG2;
        boolean zL2;
        boolean zIsHardwareAccelerated;
        int i3;
        String strB;
        String[] strArr;
        r170 r170Var2 = r170Var;
        boolean z = r170Var2.b;
        String str4 = "tunneled-playback";
        try {
            ArrayList arrayList = new ArrayList();
            String str5 = r170Var2.a;
            int iB = s170Var.b();
            boolean zC = s170Var.c();
            int i4 = 0;
            while (i4 < iB) {
                MediaCodecInfo mediaCodecInfoW = s170Var.w(i4);
                int i5 = vi50.a;
                if (i5 < 29 || !mediaCodecInfoW.isAlias()) {
                    int i6 = i4;
                    String name = mediaCodecInfoW.getName();
                    if (mediaCodecInfoW.isEncoder() || (!zC && name.endsWith(".secure"))) {
                        str = str4;
                        i = i6;
                    } else if (i5 < 24 && (("OMX.SEC.aac.dec".equals(name) || "OMX.Exynos.AAC.Decoder".equals(name)) && "samsung".equals(vi50.c))) {
                        String str6 = vi50.b;
                        if (str6.startsWith("zeroflte") || str6.startsWith("zerolte") || str6.startsWith("zenlte") || "SC-05G".equals(str6) || "marinelteatt".equals(str6) || "404SC".equals(str6) || "SC-04G".equals(str6) || "SCV31".equals(str6)) {
                            str = str4;
                            i = i6;
                        } else if (i5 > 23) {
                            supportedTypes = mediaCodecInfoW.getSupportedTypes();
                            length = supportedTypes.length;
                            i2 = 0;
                            while (true) {
                                if (i2 >= length) {
                                    if (!str5.equals("video/dolby-vision")) {
                                        if (!str5.equals("video/mv-hevc")) {
                                            if (!str5.equals("audio/alac")) {
                                                if (!str5.equals("audio/flac")) {
                                                    if (!str5.equals("audio/ac3")) {
                                                        str2 = null;
                                                        break;
                                                    }
                                                    str2 = null;
                                                    break;
                                                }
                                                if (!str5.equals("audio/ac3")) {
                                                    str2 = null;
                                                    break;
                                                }
                                                str2 = null;
                                                break;
                                            }
                                            if (!str5.equals("audio/flac")) {
                                                if (!str5.equals("audio/ac3")) {
                                                    str2 = null;
                                                    break;
                                                }
                                                str2 = null;
                                                break;
                                            }
                                            if (!str5.equals("audio/ac3")) {
                                                str2 = null;
                                                break;
                                            }
                                            str2 = null;
                                            break;
                                        }
                                        if (!"c2.qti.mvhevc.decoder".equals(name)) {
                                            str2 = null;
                                            break;
                                        }
                                        str2 = "video/x-mvhevc";
                                        break;
                                    }
                                    if (!"OMX.MS.HEVCDV.Decoder".equals(name)) {
                                        if ("OMX.RTK.video.decoder".equals(name)) {
                                        }
                                        str2 = "video/dv_hevc";
                                        break;
                                    }
                                    str2 = "video/hevcdv";
                                    break;
                                }
                                strArr = supportedTypes;
                                str2 = strArr[i2];
                                if (str2.equalsIgnoreCase(str5)) {
                                    break;
                                    break;
                                }
                                i2++;
                                supportedTypes = strArr;
                            }
                            if (str2 != null) {
                                capabilitiesForType = mediaCodecInfoW.getCapabilitiesForType(str2);
                                zG = s170Var.g(str4, str2, capabilitiesForType);
                                zL = s170Var.l(str4, capabilitiesForType);
                                str = str4;
                                if (r170Var2.c) {
                                    if (zG) {
                                        zG2 = s170Var.g("secure-playback", str2, capabilitiesForType);
                                        zL2 = s170Var.l("secure-playback", capabilitiesForType);
                                        zIsHardwareAccelerated = true;
                                        if (z) {
                                            if (zG2) {
                                                zG2 = true;
                                                i3 = vi50.a;
                                                if (i3 >= 29) {
                                                    zIsHardwareAccelerated = mediaCodecInfoW.isHardwareAccelerated();
                                                } else if (!e(mediaCodecInfoW, str5)) {
                                                    zIsHardwareAccelerated = false;
                                                }
                                                e(mediaCodecInfoW, str5);
                                                if (i3 >= 29) {
                                                    mediaCodecInfoW.isVendor();
                                                } else {
                                                    strB = gz50.b(mediaCodecInfoW.getName());
                                                    if (!strB.startsWith("omx.google.")) {
                                                        strB.startsWith("c2.google.");
                                                    }
                                                }
                                                if (zC) {
                                                    str3 = name;
                                                    i = i6;
                                                    boolean z2 = zIsHardwareAccelerated;
                                                    if (zC) {
                                                        continue;
                                                    }
                                                } else {
                                                    str3 = name;
                                                    i = i6;
                                                    boolean z3 = zIsHardwareAccelerated;
                                                    if (zC) {
                                                        continue;
                                                    }
                                                }
                                            }
                                        } else if (!zL2) {
                                            i3 = vi50.a;
                                            if (i3 >= 29) {
                                                zIsHardwareAccelerated = mediaCodecInfoW.isHardwareAccelerated();
                                            } else if (!e(mediaCodecInfoW, str5)) {
                                                zIsHardwareAccelerated = false;
                                            }
                                            e(mediaCodecInfoW, str5);
                                            if (i3 >= 29) {
                                                mediaCodecInfoW.isVendor();
                                            } else {
                                                strB = gz50.b(mediaCodecInfoW.getName());
                                                if (!strB.startsWith("omx.google.")) {
                                                    strB.startsWith("c2.google.");
                                                }
                                            }
                                            if (zC) {
                                                str3 = name;
                                                i = i6;
                                                boolean z4 = zIsHardwareAccelerated;
                                                if (zC) {
                                                    continue;
                                                }
                                            } else {
                                                str3 = name;
                                                i = i6;
                                                boolean z5 = zIsHardwareAccelerated;
                                                if (zC) {
                                                    continue;
                                                }
                                            }
                                        }
                                    }
                                } else if (!zL) {
                                    zG2 = s170Var.g("secure-playback", str2, capabilitiesForType);
                                    zL2 = s170Var.l("secure-playback", capabilitiesForType);
                                    zIsHardwareAccelerated = true;
                                    if (z) {
                                        if (!zL2) {
                                            i3 = vi50.a;
                                            if (i3 >= 29) {
                                                zIsHardwareAccelerated = mediaCodecInfoW.isHardwareAccelerated();
                                            } else if (!e(mediaCodecInfoW, str5)) {
                                                zIsHardwareAccelerated = false;
                                            }
                                            e(mediaCodecInfoW, str5);
                                            if (i3 >= 29) {
                                                mediaCodecInfoW.isVendor();
                                            } else {
                                                strB = gz50.b(mediaCodecInfoW.getName());
                                                if (!strB.startsWith("omx.google.")) {
                                                    strB.startsWith("c2.google.");
                                                }
                                            }
                                            if (zC) {
                                                str3 = name;
                                                i = i6;
                                                boolean z6 = zIsHardwareAccelerated;
                                                if (zC) {
                                                    continue;
                                                }
                                            } else {
                                                str3 = name;
                                                i = i6;
                                                boolean z7 = zIsHardwareAccelerated;
                                                if (zC) {
                                                    continue;
                                                }
                                            }
                                        }
                                    } else if (zG2) {
                                        zG2 = true;
                                        i3 = vi50.a;
                                        if (i3 >= 29) {
                                            zIsHardwareAccelerated = mediaCodecInfoW.isHardwareAccelerated();
                                        } else if (!e(mediaCodecInfoW, str5)) {
                                            zIsHardwareAccelerated = false;
                                        }
                                        e(mediaCodecInfoW, str5);
                                        if (i3 >= 29) {
                                            mediaCodecInfoW.isVendor();
                                        } else {
                                            strB = gz50.b(mediaCodecInfoW.getName());
                                            if (!strB.startsWith("omx.google.")) {
                                                strB.startsWith("c2.google.");
                                            }
                                        }
                                        if (zC) {
                                            str3 = name;
                                            i = i6;
                                            boolean z8 = zIsHardwareAccelerated;
                                            if (zC) {
                                                continue;
                                            }
                                        } else {
                                            str3 = name;
                                            i = i6;
                                            boolean z9 = zIsHardwareAccelerated;
                                            if (zC) {
                                                continue;
                                            }
                                        }
                                    }
                                }
                            } else {
                                str = str4;
                            }
                            i = i6;
                        } else {
                            supportedTypes = mediaCodecInfoW.getSupportedTypes();
                            length = supportedTypes.length;
                            i2 = 0;
                            while (true) {
                                if (i2 >= length) {
                                    if (!str5.equals("video/dolby-vision")) {
                                        if (!str5.equals("video/mv-hevc")) {
                                            if (!str5.equals("audio/alac")) {
                                                if (!str5.equals("audio/flac")) {
                                                    if (!str5.equals("audio/ac3")) {
                                                        str2 = null;
                                                        break;
                                                    }
                                                    str2 = null;
                                                    break;
                                                }
                                                if (!str5.equals("audio/ac3")) {
                                                    str2 = null;
                                                    break;
                                                }
                                                str2 = null;
                                                break;
                                            }
                                            if (!str5.equals("audio/flac")) {
                                                if (!str5.equals("audio/ac3")) {
                                                    str2 = null;
                                                    break;
                                                }
                                                str2 = null;
                                                break;
                                            }
                                            if (!str5.equals("audio/ac3")) {
                                                str2 = null;
                                                break;
                                            }
                                            str2 = null;
                                            break;
                                        }
                                        if (!"c2.qti.mvhevc.decoder".equals(name)) {
                                            str2 = null;
                                            break;
                                        }
                                        str2 = "video/x-mvhevc";
                                        break;
                                    }
                                    if (!"OMX.MS.HEVCDV.Decoder".equals(name)) {
                                        if ("OMX.RTK.video.decoder".equals(name)) {
                                        }
                                        str2 = "video/dv_hevc";
                                        break;
                                    }
                                    str2 = "video/hevcdv";
                                    break;
                                }
                                strArr = supportedTypes;
                                str2 = strArr[i2];
                                if (str2.equalsIgnoreCase(str5)) {
                                    break;
                                    break;
                                }
                                i2++;
                                supportedTypes = strArr;
                            }
                            if (str2 != null) {
                                capabilitiesForType = mediaCodecInfoW.getCapabilitiesForType(str2);
                                zG = s170Var.g(str4, str2, capabilitiesForType);
                                zL = s170Var.l(str4, capabilitiesForType);
                                str = str4;
                                if (r170Var2.c) {
                                    if (!zL) {
                                        zG2 = s170Var.g("secure-playback", str2, capabilitiesForType);
                                        zL2 = s170Var.l("secure-playback", capabilitiesForType);
                                        zIsHardwareAccelerated = true;
                                        if (z) {
                                            if (!zL2) {
                                                i3 = vi50.a;
                                                if (i3 >= 29) {
                                                    zIsHardwareAccelerated = mediaCodecInfoW.isHardwareAccelerated();
                                                } else if (!e(mediaCodecInfoW, str5)) {
                                                    zIsHardwareAccelerated = false;
                                                }
                                                e(mediaCodecInfoW, str5);
                                                if (i3 >= 29) {
                                                    mediaCodecInfoW.isVendor();
                                                } else {
                                                    strB = gz50.b(mediaCodecInfoW.getName());
                                                    if (!strB.startsWith("omx.google.")) {
                                                        strB.startsWith("c2.google.");
                                                    }
                                                }
                                                if (zC) {
                                                    str3 = name;
                                                    i = i6;
                                                    boolean z10 = zIsHardwareAccelerated;
                                                    if (zC) {
                                                        continue;
                                                    }
                                                } else {
                                                    str3 = name;
                                                    i = i6;
                                                    boolean z11 = zIsHardwareAccelerated;
                                                    if (zC) {
                                                        continue;
                                                    }
                                                }
                                            }
                                        } else if (zG2) {
                                            zG2 = true;
                                            i3 = vi50.a;
                                            if (i3 >= 29) {
                                                zIsHardwareAccelerated = mediaCodecInfoW.isHardwareAccelerated();
                                            } else if (!e(mediaCodecInfoW, str5)) {
                                                zIsHardwareAccelerated = false;
                                            }
                                            e(mediaCodecInfoW, str5);
                                            if (i3 >= 29) {
                                                mediaCodecInfoW.isVendor();
                                            } else {
                                                strB = gz50.b(mediaCodecInfoW.getName());
                                                if (!strB.startsWith("omx.google.")) {
                                                    strB.startsWith("c2.google.");
                                                }
                                            }
                                            if (zC) {
                                                str3 = name;
                                                i = i6;
                                                boolean z12 = zIsHardwareAccelerated;
                                                if (zC) {
                                                    continue;
                                                }
                                            } else {
                                                str3 = name;
                                                i = i6;
                                                boolean z13 = zIsHardwareAccelerated;
                                                if (zC) {
                                                    continue;
                                                }
                                            }
                                        }
                                    }
                                } else if (zG) {
                                    zG2 = s170Var.g("secure-playback", str2, capabilitiesForType);
                                    zL2 = s170Var.l("secure-playback", capabilitiesForType);
                                    zIsHardwareAccelerated = true;
                                    if (z) {
                                        if (!zL2) {
                                            i3 = vi50.a;
                                            if (i3 >= 29) {
                                                zIsHardwareAccelerated = mediaCodecInfoW.isHardwareAccelerated();
                                            } else if (!e(mediaCodecInfoW, str5)) {
                                                zIsHardwareAccelerated = false;
                                            }
                                            e(mediaCodecInfoW, str5);
                                            if (i3 >= 29) {
                                                mediaCodecInfoW.isVendor();
                                            } else {
                                                strB = gz50.b(mediaCodecInfoW.getName());
                                                if (!strB.startsWith("omx.google.")) {
                                                    strB.startsWith("c2.google.");
                                                }
                                            }
                                            if (zC) {
                                                str3 = name;
                                                i = i6;
                                                boolean z14 = zIsHardwareAccelerated;
                                                if (zC) {
                                                    continue;
                                                }
                                            } else {
                                                str3 = name;
                                                i = i6;
                                                boolean z15 = zIsHardwareAccelerated;
                                                if (zC) {
                                                    continue;
                                                }
                                            }
                                        }
                                    } else if (zG2) {
                                        zG2 = true;
                                        i3 = vi50.a;
                                        if (i3 >= 29) {
                                            zIsHardwareAccelerated = mediaCodecInfoW.isHardwareAccelerated();
                                        } else if (!e(mediaCodecInfoW, str5)) {
                                            zIsHardwareAccelerated = false;
                                        }
                                        e(mediaCodecInfoW, str5);
                                        if (i3 >= 29) {
                                            mediaCodecInfoW.isVendor();
                                        } else {
                                            strB = gz50.b(mediaCodecInfoW.getName());
                                            if (!strB.startsWith("omx.google.")) {
                                                strB.startsWith("c2.google.");
                                            }
                                        }
                                        if (zC) {
                                            str3 = name;
                                            i = i6;
                                            boolean z16 = zIsHardwareAccelerated;
                                            if (zC) {
                                                continue;
                                            }
                                        } else {
                                            str3 = name;
                                            i = i6;
                                            boolean z17 = zIsHardwareAccelerated;
                                            if (zC) {
                                                continue;
                                            }
                                        }
                                    }
                                }
                            } else {
                                str = str4;
                            }
                            i = i6;
                        }
                    } else if (i5 > 23 && "audio/eac3-joc".equals(str5) && "OMX.MTK.AUDIO.DECODER.DSPAC3".equals(name)) {
                        str = str4;
                        i = i6;
                    } else {
                        supportedTypes = mediaCodecInfoW.getSupportedTypes();
                        length = supportedTypes.length;
                        i2 = 0;
                        while (true) {
                            if (i2 >= length) {
                                if (!str5.equals("video/dolby-vision")) {
                                    if (!str5.equals("video/mv-hevc")) {
                                        if (!str5.equals("audio/alac") && "OMX.lge.alac.decoder".equals(name)) {
                                            str2 = "audio/x-lg-alac";
                                            break;
                                        }
                                        if (!str5.equals("audio/flac") && "OMX.lge.flac.decoder".equals(name)) {
                                            str2 = "audio/x-lg-flac";
                                            break;
                                        }
                                        if (!str5.equals("audio/ac3") && "OMX.lge.ac3.decoder".equals(name)) {
                                            str2 = "audio/lg-ac3";
                                            break;
                                        }
                                        str2 = null;
                                        break;
                                    }
                                    if (!"c2.qti.mvhevc.decoder".equals(name)) {
                                        str2 = null;
                                        break;
                                    }
                                    str2 = "video/x-mvhevc";
                                    break;
                                }
                                if (!"OMX.MS.HEVCDV.Decoder".equals(name)) {
                                    if ("OMX.RTK.video.decoder".equals(name) && !"OMX.realtek.video.decoder.tunneled".equals(name)) {
                                        str2 = null;
                                        break;
                                    }
                                    str2 = "video/dv_hevc";
                                    break;
                                }
                                str2 = "video/hevcdv";
                                break;
                            }
                            strArr = supportedTypes;
                            str2 = strArr[i2];
                            if (str2.equalsIgnoreCase(str5)) {
                                break;
                            }
                            i2++;
                            supportedTypes = strArr;
                        }
                        if (str2 != null) {
                            try {
                                capabilitiesForType = mediaCodecInfoW.getCapabilitiesForType(str2);
                                zG = s170Var.g(str4, str2, capabilitiesForType);
                                zL = s170Var.l(str4, capabilitiesForType);
                                str = str4;
                                try {
                                    if (r170Var2.c) {
                                        if (!zL) {
                                            zG2 = s170Var.g("secure-playback", str2, capabilitiesForType);
                                            zL2 = s170Var.l("secure-playback", capabilitiesForType);
                                            zIsHardwareAccelerated = true;
                                            if (z) {
                                                if (!zL2) {
                                                    i3 = vi50.a;
                                                    if (i3 >= 29) {
                                                        zIsHardwareAccelerated = mediaCodecInfoW.isHardwareAccelerated();
                                                    } else if (!e(mediaCodecInfoW, str5)) {
                                                        zIsHardwareAccelerated = false;
                                                    }
                                                    e(mediaCodecInfoW, str5);
                                                    if (i3 >= 29) {
                                                        mediaCodecInfoW.isVendor();
                                                    } else {
                                                        strB = gz50.b(mediaCodecInfoW.getName());
                                                        if (!strB.startsWith("omx.google.") && !strB.startsWith("c2.android.")) {
                                                            strB.startsWith("c2.google.");
                                                        }
                                                    }
                                                    if ((zC || z != zG2) && (zC || z)) {
                                                        str3 = name;
                                                        i = i6;
                                                        boolean z18 = zIsHardwareAccelerated;
                                                        if (zC && zG2) {
                                                            arrayList.add(h170.b(str3 + ".secure", str5, str2, capabilitiesForType, z18, true));
                                                            break;
                                                        }
                                                    } else {
                                                        i = i6;
                                                        try {
                                                            str3 = name;
                                                            try {
                                                                arrayList.add(h170.b(name, str5, str2, capabilitiesForType, zIsHardwareAccelerated, false));
                                                            } catch (Exception e) {
                                                                e = e;
                                                                if (vi50.a <= 23) {
                                                                }
                                                                uwm.Q("MediaCodecUtil", "Failed to query codec " + str3 + " (" + str2 + ")");
                                                                throw e;
                                                            }
                                                        } catch (Exception e2) {
                                                            e = e2;
                                                            str3 = name;
                                                            if (vi50.a <= 23) {
                                                            }
                                                            uwm.Q("MediaCodecUtil", "Failed to query codec " + str3 + " (" + str2 + ")");
                                                            throw e;
                                                        }
                                                    }
                                                }
                                            } else if (zG2) {
                                                zG2 = true;
                                                i3 = vi50.a;
                                                if (i3 >= 29) {
                                                    zIsHardwareAccelerated = mediaCodecInfoW.isHardwareAccelerated();
                                                } else if (!e(mediaCodecInfoW, str5)) {
                                                    zIsHardwareAccelerated = false;
                                                }
                                                e(mediaCodecInfoW, str5);
                                                if (i3 >= 29) {
                                                    mediaCodecInfoW.isVendor();
                                                } else {
                                                    strB = gz50.b(mediaCodecInfoW.getName());
                                                    if (!strB.startsWith("omx.google.")) {
                                                        strB.startsWith("c2.google.");
                                                    }
                                                }
                                                if (zC) {
                                                    str3 = name;
                                                    i = i6;
                                                    boolean z19 = zIsHardwareAccelerated;
                                                    if (zC) {
                                                        continue;
                                                    }
                                                } else {
                                                    str3 = name;
                                                    i = i6;
                                                    boolean z110 = zIsHardwareAccelerated;
                                                    if (zC) {
                                                        continue;
                                                    }
                                                }
                                            }
                                        }
                                    } else if (zG) {
                                        zG2 = s170Var.g("secure-playback", str2, capabilitiesForType);
                                        zL2 = s170Var.l("secure-playback", capabilitiesForType);
                                        zIsHardwareAccelerated = true;
                                        if (z) {
                                            if (!zL2) {
                                                i3 = vi50.a;
                                                if (i3 >= 29) {
                                                    zIsHardwareAccelerated = mediaCodecInfoW.isHardwareAccelerated();
                                                } else if (!e(mediaCodecInfoW, str5)) {
                                                    zIsHardwareAccelerated = false;
                                                }
                                                e(mediaCodecInfoW, str5);
                                                if (i3 >= 29) {
                                                    mediaCodecInfoW.isVendor();
                                                } else {
                                                    strB = gz50.b(mediaCodecInfoW.getName());
                                                    if (!strB.startsWith("omx.google.")) {
                                                        strB.startsWith("c2.google.");
                                                    }
                                                }
                                                if (zC) {
                                                    str3 = name;
                                                    i = i6;
                                                    boolean z111 = zIsHardwareAccelerated;
                                                    if (zC) {
                                                        continue;
                                                    }
                                                } else {
                                                    str3 = name;
                                                    i = i6;
                                                    boolean z112 = zIsHardwareAccelerated;
                                                    if (zC) {
                                                        continue;
                                                    }
                                                }
                                            }
                                        } else if (zG2) {
                                            zG2 = true;
                                            i3 = vi50.a;
                                            if (i3 >= 29) {
                                                zIsHardwareAccelerated = mediaCodecInfoW.isHardwareAccelerated();
                                            } else if (!e(mediaCodecInfoW, str5)) {
                                                zIsHardwareAccelerated = false;
                                            }
                                            e(mediaCodecInfoW, str5);
                                            if (i3 >= 29) {
                                                mediaCodecInfoW.isVendor();
                                            } else {
                                                strB = gz50.b(mediaCodecInfoW.getName());
                                                if (!strB.startsWith("omx.google.")) {
                                                    strB.startsWith("c2.google.");
                                                }
                                            }
                                            if (zC) {
                                                str3 = name;
                                                i = i6;
                                                boolean z113 = zIsHardwareAccelerated;
                                                if (zC) {
                                                    continue;
                                                }
                                            } else {
                                                str3 = name;
                                                i = i6;
                                                boolean z114 = zIsHardwareAccelerated;
                                                if (zC) {
                                                    continue;
                                                }
                                            }
                                        }
                                    }
                                } catch (Exception e3) {
                                    e = e3;
                                    str3 = name;
                                    i = i6;
                                    if (vi50.a <= 23 || arrayList.isEmpty()) {
                                        uwm.Q("MediaCodecUtil", "Failed to query codec " + str3 + " (" + str2 + ")");
                                        throw e;
                                    }
                                    uwm.Q("MediaCodecUtil", "Skipping codec " + str3 + " (failed to query capabilities)");
                                    i4 = i + 1;
                                    r170Var2 = r170Var;
                                    str4 = str;
                                }
                            } catch (Exception e4) {
                                e = e4;
                                str = str4;
                            }
                        } else {
                            str = str4;
                        }
                        i = i6;
                    }
                } else {
                    str = str4;
                    i = i4;
                }
                i4 = i + 1;
                r170Var2 = r170Var;
                str4 = str;
            }
            return arrayList;
        } catch (Exception e5) {
            throw new zzsn("Failed to query underlying media codecs", e5);
        }
    }

    public static boolean e(MediaCodecInfo mediaCodecInfo, String str) {
        if (vi50.a >= 29) {
            return mediaCodecInfo.isSoftwareOnly();
        }
        if (x540.h(str)) {
            return true;
        }
        String strB = gz50.b(mediaCodecInfo.getName());
        if (strB.startsWith("arc.")) {
            return false;
        }
        if (strB.startsWith("omx.google.") || strB.startsWith("omx.ffmpeg.")) {
            return true;
        }
        if ((strB.startsWith("omx.sec.") && strB.contains(".sw.")) || strB.equals("omx.qcom.video.decoder.hevcswvdec") || strB.startsWith("c2.android.") || strB.startsWith("c2.google.")) {
            return true;
        }
        return (strB.startsWith("omx.") || strB.startsWith("c2.")) ? false : true;
    }
}
