package defpackage;

import android.util.Pair;
import com.mapbox.maps.MapView;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class i250 {
    public static final byte[] a = {0, 0, 0, 1};
    public static final String[] b = {"", "A", "B", "C"};
    public static final Pattern c = Pattern.compile("^\\D?(\\d+)$");

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:101:0x01af  */
    /* JADX WARN: Code duplicated, block: B:102:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:104:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:106:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:108:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:228:0x0352  */
    /* JADX WARN: Code duplicated, block: B:232:0x035e A[Catch: NumberFormatException -> 0x0420, TryCatch #2 {NumberFormatException -> 0x0420, blocks: (B:230:0x0356, B:232:0x035e, B:235:0x037a, B:288:0x0410), top: B:351:0x0356 }] */
    /* JADX WARN: Code duplicated, block: B:233:0x0376  */
    /* JADX WARN: Code duplicated, block: B:235:0x037a A[Catch: NumberFormatException -> 0x0420, TRY_LEAVE, TryCatch #2 {NumberFormatException -> 0x0420, blocks: (B:230:0x0356, B:232:0x035e, B:235:0x037a, B:288:0x0410), top: B:351:0x0356 }] */
    /* JADX WARN: Code duplicated, block: B:238:0x038c  */
    /* JADX WARN: Code duplicated, block: B:240:0x0390  */
    /* JADX WARN: Code duplicated, block: B:242:0x0394  */
    /* JADX WARN: Code duplicated, block: B:244:0x0398  */
    /* JADX WARN: Code duplicated, block: B:246:0x039c  */
    /* JADX WARN: Code duplicated, block: B:248:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:250:0x03a4  */
    /* JADX WARN: Code duplicated, block: B:251:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:252:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:253:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:254:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:255:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:256:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:257:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:259:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:261:0x03be  */
    /* JADX WARN: Code duplicated, block: B:262:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:263:0x03c4  */
    /* JADX WARN: Code duplicated, block: B:264:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:265:0x03ca  */
    /* JADX WARN: Code duplicated, block: B:266:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:267:0x03cf  */
    /* JADX WARN: Code duplicated, block: B:268:0x03d1  */
    /* JADX WARN: Code duplicated, block: B:269:0x03d5  */
    /* JADX WARN: Code duplicated, block: B:270:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:271:0x03da  */
    /* JADX WARN: Code duplicated, block: B:272:0x03dd  */
    /* JADX WARN: Code duplicated, block: B:273:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:274:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:275:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:276:0x03e9  */
    /* JADX WARN: Code duplicated, block: B:277:0x03ec  */
    /* JADX WARN: Code duplicated, block: B:278:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:279:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:280:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:281:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:282:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:284:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:286:0x0402  */
    /* JADX WARN: Code duplicated, block: B:288:0x0410 A[Catch: NumberFormatException -> 0x0420, TRY_ENTER, TRY_LEAVE, TryCatch #2 {NumberFormatException -> 0x0420, blocks: (B:230:0x0356, B:232:0x035e, B:235:0x037a, B:288:0x0410), top: B:351:0x0356 }] */
    /* JADX WARN: Code duplicated, block: B:351:0x0356 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:356:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:357:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:358:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:359:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:360:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:361:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:362:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:363:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:364:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:365:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:366:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:367:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:368:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:369:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x0120  */
    /* JADX WARN: Code duplicated, block: B:59:0x0126  */
    /* JADX WARN: Code duplicated, block: B:61:0x012a  */
    /* JADX WARN: Code duplicated, block: B:62:0x012e  */
    /* JADX WARN: Code duplicated, block: B:64:0x0135  */
    /* JADX WARN: Code duplicated, block: B:66:0x0139  */
    /* JADX WARN: Code duplicated, block: B:68:0x0141  */
    /* JADX WARN: Code duplicated, block: B:69:0x0147  */
    /* JADX WARN: Code duplicated, block: B:71:0x014f  */
    /* JADX WARN: Code duplicated, block: B:72:0x0155  */
    /* JADX WARN: Code duplicated, block: B:74:0x015d  */
    /* JADX WARN: Code duplicated, block: B:75:0x0161  */
    /* JADX WARN: Code duplicated, block: B:77:0x0167  */
    /* JADX WARN: Code duplicated, block: B:78:0x016a  */
    /* JADX WARN: Code duplicated, block: B:80:0x0170  */
    /* JADX WARN: Code duplicated, block: B:81:0x0173  */
    /* JADX WARN: Code duplicated, block: B:83:0x0179  */
    /* JADX WARN: Code duplicated, block: B:84:0x017c  */
    /* JADX WARN: Code duplicated, block: B:86:0x0182  */
    /* JADX WARN: Code duplicated, block: B:87:0x0185  */
    /* JADX WARN: Code duplicated, block: B:89:0x018b  */
    /* JADX WARN: Code duplicated, block: B:90:0x018e  */
    /* JADX WARN: Code duplicated, block: B:92:0x0194  */
    /* JADX WARN: Code duplicated, block: B:93:0x0197  */
    /* JADX WARN: Code duplicated, block: B:95:0x019d  */
    /* JADX WARN: Code duplicated, block: B:96:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:98:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:99:0x01a9  */
    /* JADX WARN: Failed to clean up code after switch over string restore
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r9v3 int, still in use, count: 1, list:
  (r9v3 int) from 0x0135: SWITCH (r9v3 int)
 case 1567: goto B:75:0x0161
 case 1568: goto B:72:0x0155
 case 1569: goto B:69:0x0147
 case 1570: goto B:66:0x0139
 default: goto B:369:? A[RegionRef:SW:64] (LINE:310)
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
    	at jadx.core.utils.InsnRemover.remove(InsnRemover.java:226)
    	at jadx.core.utils.InsnRemover.remove(InsnRemover.java:215)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.replaceWithMergedSwitch(SwitchOverStringVisitor.java:355)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:111)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:72)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:140)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:47)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:66)
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Instruction removed from duplicated block: B:288:0x0410, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:62:0x012e, please report this as an issue */
    public static Pair a(r670 r670Var) {
        int i;
        int i2;
        int length;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        Integer num;
        Integer num2;
        Integer num3;
        String str;
        Integer num4;
        String str2 = r670Var.j;
        String str3 = r670Var.j;
        if (str2 == null) {
            return null;
        }
        String[] strArrSplit = str2.split("\\.");
        if ("video/dolby-vision".equals(r670Var.m)) {
            if (strArrSplit.length < 3) {
                n830.j(str3, "Ignoring malformed Dolby Vision codec string: ", "CodecSpecificDataUtil");
                return null;
            }
            Matcher matcher = c.matcher(strArrSplit[1]);
            if (!matcher.matches()) {
                n830.j(str3, "Ignoring malformed Dolby Vision codec string: ", "CodecSpecificDataUtil");
                return null;
            }
            String strGroup = matcher.group(1);
            if (strGroup != null) {
                num = 64;
                int iHashCode = strGroup.hashCode();
                num2 = 8;
                if (iHashCode != 1567) {
                    switch (iHashCode) {
                        case 1536:
                            if (strGroup.equals("00")) {
                                num3 = 1;
                            }
                            break;
                        case 1537:
                            if (strGroup.equals("01")) {
                                num3 = 2;
                            }
                            break;
                        case 1538:
                            if (strGroup.equals("02")) {
                                num3 = 4;
                            }
                            break;
                        case 1539:
                            if (strGroup.equals("03")) {
                                num3 = 8;
                            }
                            break;
                        case 1540:
                            if (strGroup.equals("04")) {
                                num3 = 16;
                            }
                            break;
                        case 1541:
                            if (strGroup.equals("05")) {
                                num3 = 32;
                            }
                            break;
                        case 1542:
                            if (strGroup.equals("06")) {
                                num3 = 64;
                            }
                            break;
                        case 1543:
                            if (strGroup.equals("07")) {
                                num3 = 128;
                            }
                            break;
                        case 1544:
                            if (strGroup.equals("08")) {
                                num3 = 256;
                            }
                            break;
                        case 1545:
                            if (strGroup.equals("09")) {
                                num3 = 512;
                            }
                            break;
                    }
                } else if (strGroup.equals("10")) {
                    num3 = 1024;
                }
                if (num3 == null) {
                    n830.j(strGroup, "Unknown Dolby Vision profile string: ", "CodecSpecificDataUtil");
                    return null;
                }
                str = strArrSplit[2];
                if (str == null) {
                    switch (str) {
                        case "01":
                            num4 = 1;
                            break;
                        case "02":
                            num4 = 2;
                            break;
                        case "03":
                            num4 = 4;
                            break;
                        case "04":
                            num4 = num2;
                            break;
                        case "05":
                            num4 = 16;
                            break;
                        case "06":
                            num4 = 32;
                            break;
                        case "07":
                            num4 = num;
                            break;
                        case "08":
                            num4 = 128;
                            break;
                        case "09":
                            num4 = 256;
                            break;
                        default:
                            switch (str) {
                                case 1567:
                                    if (str.equals("10")) {
                                        num4 = null;
                                    } else {
                                        num4 = 512;
                                    }
                                    break;
                                case 1568:
                                    if (str.equals("11")) {
                                        num4 = null;
                                    } else {
                                        num4 = 1024;
                                    }
                                    break;
                                case 1569:
                                    if (str.equals("12")) {
                                        num4 = null;
                                    } else {
                                        num4 = 2048;
                                    }
                                    break;
                                case 1570:
                                    if (str.equals("13")) {
                                        num4 = null;
                                    } else {
                                        num4 = 4096;
                                    }
                                    break;
                                default:
                                    num4 = null;
                                    break;
                            }
                    }
                } else {
                    num4 = null;
                }
                if (num4 == null) {
                    return new Pair(num3, num4);
                }
                n830.j(str, "Unknown Dolby Vision level string: ", "CodecSpecificDataUtil");
                return null;
            }
            num = 64;
            num2 = 8;
            num3 = null;
            if (num3 == null) {
                n830.j(strGroup, "Unknown Dolby Vision profile string: ", "CodecSpecificDataUtil");
                return null;
            }
            str = strArrSplit[2];
            if (str == null) {
                switch (str) {
                    case 1537:
                        if (!str.equals("01")) {
                            num4 = 1;
                        }
                        break;
                    case 1538:
                        if (!str.equals("02")) {
                            num4 = 2;
                        }
                        break;
                    case 1539:
                        if (!str.equals("03")) {
                            num4 = 4;
                        }
                        break;
                    case 1540:
                        if (!str.equals("04")) {
                            num4 = num2;
                        }
                        break;
                    case 1541:
                        if (!str.equals("05")) {
                            num4 = 16;
                        }
                        break;
                    case 1542:
                        if (!str.equals("06")) {
                            num4 = 32;
                        }
                        break;
                    case 1543:
                        if (!str.equals("07")) {
                            num4 = num;
                        }
                        break;
                    case 1544:
                        if (!str.equals("08")) {
                            num4 = 128;
                        }
                        break;
                    case 1545:
                        if (!str.equals("09")) {
                            num4 = 256;
                        }
                        break;
                    default:
                        switch (str) {
                            case 1567:
                                if (str.equals("10")) {
                                    num4 = null;
                                } else {
                                    num4 = 512;
                                }
                                break;
                            case 1568:
                                if (str.equals("11")) {
                                    num4 = null;
                                } else {
                                    num4 = 1024;
                                }
                                break;
                            case 1569:
                                if (str.equals("12")) {
                                    num4 = null;
                                } else {
                                    num4 = 2048;
                                }
                                break;
                            case 1570:
                                if (str.equals("13")) {
                                    num4 = null;
                                } else {
                                    num4 = 4096;
                                }
                                break;
                            default:
                                num4 = null;
                                break;
                        }
                        break;
                }
            } else {
                num4 = null;
            }
            if (num4 == null) {
                return new Pair(num3, num4);
            }
            n830.j(str, "Unknown Dolby Vision level string: ", "CodecSpecificDataUtil");
            return null;
        }
        String str4 = strArrSplit[0];
        switch (str4.hashCode()) {
            case 3004662:
                if (!str4.equals("av01")) {
                    return null;
                }
                ur60 ur60Var = r670Var.A;
                if (strArrSplit.length < 4) {
                    n830.j(str3, "Ignoring malformed AV1 codec string: ", "CodecSpecificDataUtil");
                    return null;
                }
                try {
                    int i10 = Integer.parseInt(strArrSplit[1]);
                    int i11 = Integer.parseInt(strArrSplit[2].substring(0, 2));
                    int i12 = Integer.parseInt(strArrSplit[3]);
                    if (i10 != 0) {
                        n830.i(i10, "Unknown AV1 profile: ", "CodecSpecificDataUtil");
                        return null;
                    }
                    int i13 = 8;
                    if (i12 == 8) {
                        i = 1;
                    } else {
                        if (i12 != 10) {
                            n830.i(i12, "Unknown AV1 bit depth: ", "CodecSpecificDataUtil");
                            return null;
                        }
                        i = (ur60Var == null || !(ur60Var.d != null || (i2 = ur60Var.c) == 7 || i2 == 6)) ? 2 : 4096;
                    }
                    switch (i11) {
                        case 0:
                            i13 = 1;
                            break;
                        case 1:
                            i13 = 2;
                            break;
                        case 2:
                            i13 = 4;
                            break;
                        case 3:
                            break;
                        case 4:
                            i13 = 16;
                            break;
                        case 5:
                            i13 = 32;
                            break;
                        case 6:
                            i13 = 64;
                            break;
                        case 7:
                            i13 = 128;
                            break;
                        case 8:
                            i13 = 256;
                            break;
                        case 9:
                            i13 = 512;
                            break;
                        case 10:
                            i13 = 1024;
                            break;
                        case 11:
                            i13 = 2048;
                            break;
                        case 12:
                            i13 = 4096;
                            break;
                        case 13:
                            i13 = 8192;
                            break;
                        case 14:
                            i13 = 16384;
                            break;
                        case 15:
                            i13 = 32768;
                            break;
                        case 16:
                            i13 = 65536;
                            break;
                        case 17:
                            i13 = 131072;
                            break;
                        case 18:
                            i13 = 262144;
                            break;
                        case 19:
                            i13 = 524288;
                            break;
                        case 20:
                            i13 = ByteChannelKt.CHANNEL_MAX_SIZE;
                            break;
                        case 21:
                            i13 = 2097152;
                            break;
                        case 22:
                            i13 = 4194304;
                            break;
                        case 23:
                            i13 = 8388608;
                            break;
                        default:
                            i13 = -1;
                            break;
                    }
                    if (i13 != -1) {
                        return new Pair(Integer.valueOf(i), Integer.valueOf(i13));
                    }
                    n830.i(i11, "Unknown AV1 level: ", "CodecSpecificDataUtil");
                    return null;
                } catch (NumberFormatException unused) {
                    n830.j(str3, "Ignoring malformed AV1 codec string: ", "CodecSpecificDataUtil");
                    return null;
                }
            case 3006243:
                if (!str4.equals("avc1")) {
                    return null;
                }
                length = strArrSplit.length;
                if (length < 2) {
                    n830.j(str3, "Ignoring malformed AVC codec string: ", "CodecSpecificDataUtil");
                    return null;
                }
                try {
                    if (strArrSplit[1].length() == 6) {
                        i3 = 16;
                        i4 = Integer.parseInt(strArrSplit[1].substring(0, 2), 16);
                        i5 = Integer.parseInt(strArrSplit[1].substring(4), 16);
                    } else {
                        i3 = 16;
                        if (length >= 3) {
                            uwm.T("CodecSpecificDataUtil", "Ignoring malformed AVC codec string: " + str3);
                            return null;
                        }
                        i4 = Integer.parseInt(strArrSplit[1]);
                        i5 = Integer.parseInt(strArrSplit[2]);
                    }
                    if (i4 != 66) {
                        i6 = 1;
                    } else if (i4 != 77) {
                        i6 = 2;
                    } else if (i4 != 88) {
                        i6 = 4;
                    } else if (i4 != 100) {
                        i6 = 8;
                    } else if (i4 != 110) {
                        i6 = i3;
                    } else if (i4 != 122) {
                        i6 = 32;
                    } else if (i4 != 244) {
                        i6 = -1;
                    } else {
                        i6 = 64;
                    }
                    if (i6 == -1) {
                        n830.i(i4, "Unknown AVC profile: ", "CodecSpecificDataUtil");
                        return null;
                    }
                    switch (i5) {
                        case 10:
                            i7 = 1;
                            break;
                        case 11:
                            i7 = 4;
                            break;
                        case 12:
                            i7 = 8;
                            break;
                        case 13:
                            i7 = i3;
                            break;
                        default:
                            switch (i5) {
                                case 20:
                                    i7 = 32;
                                    break;
                                case 21:
                                    i7 = 64;
                                    break;
                                case 22:
                                    i7 = 128;
                                    break;
                                default:
                                    switch (i5) {
                                        case 30:
                                            i7 = 256;
                                            break;
                                        case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                                            i7 = 512;
                                            break;
                                        case 32:
                                            i7 = 1024;
                                            break;
                                        default:
                                            switch (i5) {
                                                case 40:
                                                    i7 = 2048;
                                                    break;
                                                case 41:
                                                    i7 = 4096;
                                                    break;
                                                case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
                                                    i7 = 8192;
                                                    break;
                                                default:
                                                    switch (i5) {
                                                        case 50:
                                                            i7 = 16384;
                                                            break;
                                                        case 51:
                                                            i7 = 32768;
                                                            break;
                                                        case 52:
                                                            i7 = 65536;
                                                            break;
                                                        default:
                                                            i7 = -1;
                                                            break;
                                                    }
                                                    break;
                                            }
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    if (i7 == -1) {
                        return new Pair(Integer.valueOf(i6), Integer.valueOf(i7));
                    }
                    n830.i(i5, "Unknown AVC level: ", "CodecSpecificDataUtil");
                    return null;
                } catch (NumberFormatException unused2) {
                    n830.j(str3, "Ignoring malformed AVC codec string: ", "CodecSpecificDataUtil");
                    return null;
                }
            case 3006244:
                if (!str4.equals("avc2")) {
                    return null;
                }
                length = strArrSplit.length;
                if (length < 2) {
                    n830.j(str3, "Ignoring malformed AVC codec string: ", "CodecSpecificDataUtil");
                    return null;
                }
                if (strArrSplit[1].length() == 6) {
                    i3 = 16;
                    i4 = Integer.parseInt(strArrSplit[1].substring(0, 2), 16);
                    i5 = Integer.parseInt(strArrSplit[1].substring(4), 16);
                } else {
                    i3 = 16;
                    if (length >= 3) {
                        uwm.T("CodecSpecificDataUtil", "Ignoring malformed AVC codec string: " + str3);
                        return null;
                    }
                    i4 = Integer.parseInt(strArrSplit[1]);
                    i5 = Integer.parseInt(strArrSplit[2]);
                }
                if (i4 != 66) {
                    i6 = 1;
                } else if (i4 != 77) {
                    i6 = 2;
                } else if (i4 != 88) {
                    i6 = 4;
                } else if (i4 != 100) {
                    i6 = 8;
                } else if (i4 != 110) {
                    i6 = i3;
                } else if (i4 != 122) {
                    i6 = 32;
                } else if (i4 != 244) {
                    i6 = -1;
                } else {
                    i6 = 64;
                }
                if (i6 == -1) {
                    n830.i(i4, "Unknown AVC profile: ", "CodecSpecificDataUtil");
                    return null;
                }
                switch (i5) {
                    case 10:
                        i7 = 1;
                        break;
                    case 11:
                        i7 = 4;
                        break;
                    case 12:
                        i7 = 8;
                        break;
                    case 13:
                        i7 = i3;
                        break;
                    default:
                        switch (i5) {
                            case 20:
                                i7 = 32;
                                break;
                            case 21:
                                i7 = 64;
                                break;
                            case 22:
                                i7 = 128;
                                break;
                            default:
                                switch (i5) {
                                    case 30:
                                        i7 = 256;
                                        break;
                                    case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                                        i7 = 512;
                                        break;
                                    case 32:
                                        i7 = 1024;
                                        break;
                                    default:
                                        switch (i5) {
                                            case 40:
                                                i7 = 2048;
                                                break;
                                            case 41:
                                                i7 = 4096;
                                                break;
                                            case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
                                                i7 = 8192;
                                                break;
                                            default:
                                                switch (i5) {
                                                    case 50:
                                                        i7 = 16384;
                                                        break;
                                                    case 51:
                                                        i7 = 32768;
                                                        break;
                                                    case 52:
                                                        i7 = 65536;
                                                        break;
                                                    default:
                                                        i7 = -1;
                                                        break;
                                                }
                                                break;
                                        }
                                        break;
                                }
                                break;
                        }
                        break;
                }
                if (i7 == -1) {
                    return new Pair(Integer.valueOf(i6), Integer.valueOf(i7));
                }
                n830.i(i5, "Unknown AVC level: ", "CodecSpecificDataUtil");
                return null;
            case 3199032:
                if (!str4.equals("hev1")) {
                    return null;
                }
                return b(str3, strArrSplit, r670Var.A);
            case 3214780:
                if (!str4.equals("hvc1")) {
                    return null;
                }
                return b(str3, strArrSplit, r670Var.A);
            case 3356560:
                if (!str4.equals("mp4a")) {
                    return null;
                }
                if (strArrSplit.length != 3) {
                    n830.j(str3, "Ignoring malformed MP4A codec string: ", "CodecSpecificDataUtil");
                    return null;
                }
                try {
                    if ("audio/mp4a-latm".equals(x540.d(Integer.parseInt(strArrSplit[1], 16)))) {
                        int i14 = Integer.parseInt(strArrSplit[2]);
                        int i15 = 17;
                        if (i14 != 17) {
                            if (i14 != 20) {
                                i15 = 23;
                                if (i14 != 23) {
                                    i15 = 29;
                                    if (i14 != 29) {
                                        i15 = 39;
                                        if (i14 != 39) {
                                            i15 = 42;
                                            if (i14 != 42) {
                                                switch (i14) {
                                                    case 1:
                                                        i15 = 1;
                                                        break;
                                                    case 2:
                                                        i15 = 2;
                                                        break;
                                                    case 3:
                                                        i15 = 3;
                                                        break;
                                                    case 4:
                                                        i15 = 4;
                                                        break;
                                                    case 5:
                                                        i15 = 5;
                                                        break;
                                                    case 6:
                                                        i15 = 6;
                                                        break;
                                                    default:
                                                        i15 = -1;
                                                        break;
                                                }
                                            }
                                        }
                                    }
                                }
                            } else {
                                i15 = 20;
                            }
                        }
                        if (i15 != -1) {
                            return new Pair(Integer.valueOf(i15), 0);
                        }
                    }
                    return null;
                } catch (NumberFormatException unused3) {
                    n830.j(str3, "Ignoring malformed MP4A codec string: ", "CodecSpecificDataUtil");
                    return null;
                }
            case 3475740:
                if (!str4.equals("s263")) {
                    return null;
                }
                Pair pair = new Pair(1, 1);
                if (strArrSplit.length < 3) {
                    n830.j(str3, "Ignoring malformed H263 codec string: ", "CodecSpecificDataUtil");
                } else {
                    try {
                        return new Pair(Integer.valueOf(Integer.parseInt(strArrSplit[1])), Integer.valueOf(Integer.parseInt(strArrSplit[2])));
                    } catch (NumberFormatException unused4) {
                        n830.j(str3, "Ignoring malformed H263 codec string: ", "CodecSpecificDataUtil");
                    }
                }
                return pair;
            case 3624515:
                if (!str4.equals("vp09")) {
                    return null;
                }
                if (strArrSplit.length < 3) {
                    n830.j(str3, "Ignoring malformed VP9 codec string: ", "CodecSpecificDataUtil");
                    return null;
                }
                try {
                    int i16 = Integer.parseInt(strArrSplit[1]);
                    int i17 = Integer.parseInt(strArrSplit[2]);
                    if (i16 == 0) {
                        i8 = 1;
                    } else if (i16 == 1) {
                        i8 = 2;
                    } else if (i16 != 2) {
                        i8 = i16 != 3 ? -1 : 8;
                    } else {
                        i8 = 4;
                    }
                    if (i8 == -1) {
                        n830.i(i16, "Unknown VP9 profile: ", "CodecSpecificDataUtil");
                        return null;
                    }
                    if (i17 == 10) {
                        i9 = 1;
                    } else if (i17 == 11) {
                        i9 = 2;
                    } else if (i17 == 20) {
                        i9 = 4;
                    } else if (i17 == 21) {
                        i9 = 8;
                    } else if (i17 == 30) {
                        i9 = 16;
                    } else if (i17 == 31) {
                        i9 = 32;
                    } else if (i17 == 40) {
                        i9 = 64;
                    } else if (i17 == 41) {
                        i9 = 128;
                    } else if (i17 == 50) {
                        i9 = 256;
                    } else if (i17 != 51) {
                        switch (i17) {
                            case MapView.DEFAULT_FPS /* 60 */:
                                i9 = 2048;
                                break;
                            case 61:
                                i9 = 4096;
                                break;
                            case 62:
                                i9 = 8192;
                                break;
                            default:
                                i9 = -1;
                                break;
                        }
                    } else {
                        i9 = 512;
                    }
                    if (i9 != -1) {
                        return new Pair(Integer.valueOf(i8), Integer.valueOf(i9));
                    }
                    n830.i(i17, "Unknown VP9 level: ", "CodecSpecificDataUtil");
                    return null;
                } catch (NumberFormatException unused5) {
                    n830.j(str3, "Ignoring malformed VP9 codec string: ", "CodecSpecificDataUtil");
                    return null;
                }
            default:
                return null;
        }
    }

    public static Pair b(String str, String[] strArr, ur60 ur60Var) {
        int i;
        Integer numValueOf;
        if (strArr.length < 4) {
            n830.j(str, "Ignoring malformed HEVC codec string: ", "CodecSpecificDataUtil");
            return null;
        }
        Matcher matcher = c.matcher(strArr[1]);
        if (!matcher.matches()) {
            n830.j(str, "Ignoring malformed HEVC codec string: ", "CodecSpecificDataUtil");
            return null;
        }
        String strGroup = matcher.group(1);
        if ("1".equals(strGroup)) {
            i = 1;
        } else {
            i = 6;
            if ("2".equals(strGroup)) {
                i = (ur60Var == null || ur60Var.c != 6) ? 2 : 4096;
            } else if (!"6".equals(strGroup)) {
                n830.j(strGroup, "Unknown HEVC profile string: ", "CodecSpecificDataUtil");
                return null;
            }
        }
        String str2 = strArr[3];
        if (str2 != null) {
            switch (str2) {
                case "H30":
                    numValueOf = 2;
                    break;
                case "H60":
                    numValueOf = 8;
                    break;
                case "H63":
                    numValueOf = 32;
                    break;
                case "H90":
                    numValueOf = 128;
                    break;
                case "H93":
                    numValueOf = 512;
                    break;
                case "L30":
                    numValueOf = 1;
                    break;
                case "L60":
                    numValueOf = 4;
                    break;
                case "L63":
                    numValueOf = 16;
                    break;
                case "L90":
                    numValueOf = 64;
                    break;
                case "L93":
                    numValueOf = 256;
                    break;
                case "H120":
                    numValueOf = 2048;
                    break;
                case "H123":
                    numValueOf = 8192;
                    break;
                case "H150":
                    numValueOf = 32768;
                    break;
                case "H153":
                    numValueOf = 131072;
                    break;
                case "H156":
                    numValueOf = 524288;
                    break;
                case "H180":
                    numValueOf = 2097152;
                    break;
                case "H183":
                    numValueOf = 8388608;
                    break;
                case "H186":
                    numValueOf = 33554432;
                    break;
                case "L120":
                    numValueOf = 1024;
                    break;
                case "L123":
                    numValueOf = 4096;
                    break;
                case "L150":
                    numValueOf = 16384;
                    break;
                case "L153":
                    numValueOf = Integer.valueOf(AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM);
                    break;
                case "L156":
                    numValueOf = 262144;
                    break;
                case "L180":
                    numValueOf = Integer.valueOf(ByteChannelKt.CHANNEL_MAX_SIZE);
                    break;
                case "L183":
                    numValueOf = 4194304;
                    break;
                case "L186":
                    numValueOf = 16777216;
                    break;
                default:
                    numValueOf = null;
                    break;
            }
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return new Pair(Integer.valueOf(i), numValueOf);
        }
        n830.j(str2, "Unknown HEVC level string: ", "CodecSpecificDataUtil");
        return null;
    }

    public static String c(int i, boolean z, int i2, int i3, int[] iArr, int i4) {
        int i5;
        Object[] objArr = {b[i], Integer.valueOf(i2), Integer.valueOf(i3), Character.valueOf(true != z ? 'L' : 'H'), Integer.valueOf(i4)};
        int i6 = vi50.a;
        StringBuilder sb = new StringBuilder(String.format(Locale.US, "hvc1.%s%d.%X.%c%d", objArr));
        int i7 = 6;
        while (true) {
            if (i7 <= 0) {
                break;
            }
            int i8 = i7 - 1;
            if (iArr[i8] != 0) {
                break;
            }
            i7 = i8;
        }
        for (i5 = 0; i5 < i7; i5++) {
            sb.append(String.format(".%02X", Integer.valueOf(iArr[i5])));
        }
        return sb.toString();
    }
}
