package defpackage;

import android.text.TextUtils;
import ch.qos.logback.core.net.SyslogConstants;
import com.mapbox.common.logger.LogPriority;
import io.ktor.http.ContentType;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class x540 {
    public static final ArrayList a = new ArrayList();
    public static final Pattern b = Pattern.compile("^mp4a\\.([a-zA-Z0-9]{2})(?:\\.([0-9]{1,2}))?$");

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:56:0x0095 A[RETURN] */
    public static int a(String str, String str2) {
        switch (str) {
            case "audio/eac3-joc":
                return 18;
            case "audio/vnd.dts.hd;profile=lbr":
                return 8;
            case "audio/vnd.dts":
                return 7;
            case "audio/mp4a-latm":
                if (!str.equals("audio/mp4a-latm") || str2 == null || (r3 = c(str2)) == null) {
                    return 0;
                }
            case "audio/ac3":
                return 5;
            case "audio/ac4":
                return 17;
            case "audio/vnd.dts.uhd;profile=p2":
                return 30;
            case "audio/eac3":
                return 6;
            case "audio/mpeg":
                return 9;
            case "audio/opus":
                return 20;
            case "audio/vnd.dts.hd":
                return 8;
            case "audio/true-hd":
                return 14;
            default:
                return 0;
        }
    }

    public static int b(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        if (h(str)) {
            return 1;
        }
        if (j(str)) {
            return 2;
        }
        if (ContentType.Text.TYPE.equals(k(str)) || "application/x-media3-cues".equals(str) || "application/cea-608".equals(str) || "application/cea-708".equals(str) || "application/x-mp4-cea-608".equals(str) || "application/x-subrip".equals(str) || "application/ttml+xml".equals(str) || "application/x-quicktime-tx3g".equals(str) || "application/x-mp4-vtt".equals(str) || "application/x-rawcc".equals(str) || "application/vobsub".equals(str) || "application/pgs".equals(str) || "application/dvbsubs".equals(str)) {
            return 3;
        }
        if (i(str)) {
            return 4;
        }
        if ("application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str) || "application/x-icy".equals(str) || "application/vnd.dvb.ait".equals(str)) {
            return 5;
        }
        if ("application/x-camera-motion".equals(str)) {
            return 6;
        }
        ArrayList arrayList = a;
        if (arrayList.size() <= 0) {
            return -1;
        }
        arrayList.get(0).getClass();
        rbc.f();
        return 0;
    }

    public static xm c(String str) {
        Matcher matcher = b.matcher(str);
        if (!matcher.matches()) {
            return null;
        }
        String strGroup = matcher.group(1);
        strGroup.getClass();
        String strGroup2 = matcher.group(2);
        try {
            return new xm(Integer.parseInt(strGroup, 16), strGroup2 != null ? Integer.parseInt(strGroup2) : 0);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public static String d(int i) {
        if (i == 32) {
            return "video/mp4v-es";
        }
        if (i == 33) {
            return "video/avc";
        }
        if (i == 35) {
            return "video/hevc";
        }
        if (i == 64) {
            return "audio/mp4a-latm";
        }
        if (i == 163) {
            return "video/wvc1";
        }
        if (i == 177) {
            return "video/x-vnd.on2.vp9";
        }
        if (i == 221) {
            return "audio/vorbis";
        }
        if (i == 165) {
            return "audio/ac3";
        }
        if (i == 166) {
            return "audio/eac3";
        }
        switch (i) {
            case SyslogConstants.LOG_NTP /* 96 */:
            case 97:
            case 98:
            case LogPriority.NONE /* 99 */:
            case 100:
            case 101:
                return "video/mpeg2";
            case 102:
            case 103:
            case SyslogConstants.LOG_AUDIT /* 104 */:
                return "audio/mp4a-latm";
            case 105:
            case 107:
                return "audio/mpeg";
            case 106:
                return "video/mpeg";
            case 108:
                return "image/jpeg";
            default:
                switch (i) {
                    case 169:
                    case 172:
                        return "audio/vnd.dts";
                    case 170:
                    case 171:
                        return "audio/vnd.dts.hd";
                    case 173:
                        return "audio/opus";
                    case 174:
                        return "audio/ac4";
                    default:
                        return null;
                }
        }
    }

    public static String e(String str) {
        if (str == null) {
            return null;
        }
        String strB = gz50.b(str);
        switch (strB.hashCode()) {
            case -1833600100:
                return strB.equals("video/x-mvhevc") ? "video/mv-hevc" : strB;
            case -1007807498:
                return strB.equals("audio/x-flac") ? "audio/flac" : strB;
            case -979095690:
                return strB.equals("application/x-mpegurl") ? "application/x-mpegURL" : strB;
            case -586683234:
                return strB.equals("audio/x-wav") ? "audio/wav" : strB;
            case -432836268:
                return strB.equals("audio/mpeg-l1") ? "audio/mpeg-L1" : strB;
            case -432836267:
                return strB.equals("audio/mpeg-l2") ? "audio/mpeg-L2" : strB;
            case 187090231:
                return strB.equals("audio/mp3") ? "audio/mpeg" : strB;
            default:
                return strB;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:50:0x0087 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:51:0x0088 A[RETURN] */
    public static boolean f(String str, String str2) {
        xm xmVarC;
        int iF;
        if (str == null) {
            return false;
        }
        switch (str.hashCode()) {
            case -2123537834:
                if (str.equals("audio/eac3-joc")) {
                    return true;
                }
                return false;
            case -432837260:
                if (str.equals("audio/mpeg-L1")) {
                    return true;
                }
                return false;
            case -432837259:
                if (str.equals("audio/mpeg-L2")) {
                    return true;
                }
                return false;
            case -53558318:
                return (!str.equals("audio/mp4a-latm") || str2 == null || (xmVarC = c(str2)) == null || (iF = xmVarC.f()) == 0 || iF == 16) ? false : true;
            case 187078296:
                if (str.equals("audio/ac3")) {
                    return true;
                }
                return false;
            case 187094639:
                if (str.equals("audio/raw")) {
                    return true;
                }
                return false;
            case 1504578661:
                if (str.equals("audio/eac3")) {
                    return true;
                }
                return false;
            case 1504619009:
                if (str.equals("audio/flac")) {
                    return true;
                }
                return false;
            case 1504831518:
                if (str.equals("audio/mpeg")) {
                    return true;
                }
                return false;
            case 1903231877:
                if (str.equals("audio/g711-alaw")) {
                    return true;
                }
                return false;
            case 1903589369:
                if (str.equals("audio/g711-mlaw")) {
                    return true;
                }
                return false;
            default:
                return false;
        }
    }

    public static boolean g(String str, String str2) {
        String strD;
        xm xmVarC;
        String string = null;
        if (str != null) {
            int i = vi50.a;
            String[] strArrSplit = TextUtils.isEmpty(str) ? new String[0] : str.trim().split("(\\s*,\\s*)", -1);
            StringBuilder sb = new StringBuilder();
            for (String str3 : strArrSplit) {
                if (str3 == null) {
                    strD = null;
                } else {
                    String strB = gz50.b(str3.trim());
                    if (strB.startsWith("avc1") || strB.startsWith("avc3")) {
                        strD = "video/avc";
                    } else if (strB.startsWith("hev1") || strB.startsWith("hvc1")) {
                        strD = "video/hevc";
                    } else if (strB.startsWith("dvav") || strB.startsWith("dva1") || strB.startsWith("dvhe") || strB.startsWith("dvh1")) {
                        strD = "video/dolby-vision";
                    } else if (strB.startsWith("av01")) {
                        strD = "video/av01";
                    } else if (strB.startsWith("vp9") || strB.startsWith("vp09")) {
                        strD = "video/x-vnd.on2.vp9";
                    } else if (strB.startsWith("vp8") || strB.startsWith("vp08")) {
                        strD = "video/x-vnd.on2.vp8";
                    } else if (strB.startsWith("mp4a")) {
                        strD = (!strB.startsWith("mp4a.") || (xmVarC = c(strB)) == null) ? null : d(xmVarC.a);
                        if (strD == null) {
                            strD = "audio/mp4a-latm";
                        }
                    } else if (strB.startsWith("mha1")) {
                        strD = "audio/mha1";
                    } else if (strB.startsWith("mhm1")) {
                        strD = "audio/mhm1";
                    } else if (strB.startsWith("ac-3") || strB.startsWith("dac3")) {
                        strD = "audio/ac3";
                    } else if (strB.startsWith("ec-3") || strB.startsWith("dec3")) {
                        strD = "audio/eac3";
                    } else if (strB.startsWith("ec+3")) {
                        strD = "audio/eac3-joc";
                    } else if (strB.startsWith("ac-4") || strB.startsWith("dac4")) {
                        strD = "audio/ac4";
                    } else if (strB.startsWith("dtsc")) {
                        strD = "audio/vnd.dts";
                    } else if (strB.startsWith("dtse")) {
                        strD = "audio/vnd.dts.hd;profile=lbr";
                    } else if (strB.startsWith("dtsh") || strB.startsWith("dtsl")) {
                        strD = "audio/vnd.dts.hd";
                    } else if (strB.startsWith("dtsx")) {
                        strD = "audio/vnd.dts.uhd;profile=p2";
                    } else if (strB.startsWith("opus")) {
                        strD = "audio/opus";
                    } else if (strB.startsWith("vorbis")) {
                        strD = "audio/vorbis";
                    } else if (strB.startsWith("flac")) {
                        strD = "audio/flac";
                    } else if (strB.startsWith("stpp")) {
                        strD = "application/ttml+xml";
                    } else if (strB.startsWith("wvtt")) {
                        strD = "text/vtt";
                    } else if (strB.contains("cea708")) {
                        strD = "application/cea-708";
                    } else if (strB.contains("eia608") || strB.contains("cea608")) {
                        strD = "application/cea-608";
                    } else {
                        ArrayList arrayList = a;
                        if (arrayList.size() > 0) {
                            arrayList.get(0).getClass();
                            rbc.f();
                            return false;
                        }
                        strD = null;
                    }
                }
                if (str2.equals(strD)) {
                    if (sb.length() > 0) {
                        sb.append(",");
                    }
                    sb.append(str3);
                }
            }
            if (sb.length() > 0) {
                string = sb.toString();
            }
        }
        return string != null;
    }

    public static boolean h(String str) {
        return ContentType.Audio.TYPE.equals(k(str));
    }

    public static boolean i(String str) {
        return ContentType.Image.TYPE.equals(k(str)) || "application/x-image-uri".equals(str);
    }

    public static boolean j(String str) {
        return ContentType.Video.TYPE.equals(k(str));
    }

    public static String k(String str) {
        int iIndexOf;
        if (str == null || (iIndexOf = str.indexOf(47)) == -1) {
            return null;
        }
        return str.substring(0, iIndexOf);
    }
}
