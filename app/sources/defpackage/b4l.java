package defpackage;

import android.text.TextUtils;
import ch.qos.logback.core.net.SyslogConstants;
import com.mapbox.common.logger.LogPriority;
import io.ktor.http.ContentType;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b4l {
    public static final ArrayList a = new ArrayList();
    public static final Pattern b = Pattern.compile("^mp4a\\.([a-zA-Z0-9]{2})(?:\\.([0-9]{1,2}))?$");

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static boolean a(String str, String str2) {
        xm xmVarF;
        int iB;
        if (str == null) {
            return false;
        }
        byte b2 = -1;
        switch (str.hashCode()) {
            case -2123537834:
                if (str.equals("audio/eac3-joc")) {
                    b2 = 0;
                }
                break;
            case -1354451219:
                if (str.equals("application/vnd.dvb.ait")) {
                    b2 = 1;
                }
                break;
            case -1348231605:
                if (str.equals("application/x-icy")) {
                    b2 = 2;
                }
                break;
            case -1265048566:
                if (str.equals("application/x-camera-motion")) {
                    b2 = 3;
                }
                break;
            case -1248341703:
                if (str.equals("application/id3")) {
                    b2 = 4;
                }
                break;
            case -432837260:
                if (str.equals("audio/mpeg-L1")) {
                    b2 = 5;
                }
                break;
            case -432837259:
                if (str.equals("audio/mpeg-L2")) {
                    b2 = 6;
                }
                break;
            case -53558318:
                if (str.equals("audio/mp4a-latm")) {
                    b2 = 7;
                }
                break;
            case -43764892:
                if (str.equals("application/meta")) {
                    b2 = 8;
                }
                break;
            case 187078296:
                if (str.equals("audio/ac3")) {
                    b2 = 9;
                }
                break;
            case 187094639:
                if (str.equals("audio/raw")) {
                    b2 = 10;
                }
                break;
            case 469933706:
                if (str.equals("application/x-media3-cues")) {
                    b2 = 11;
                }
                break;
            case 1054472807:
                if (str.equals("application/x-itut-t35")) {
                    b2 = 12;
                }
                break;
            case 1154383568:
                if (str.equals("application/x-emsg")) {
                    b2 = HttpConstants.CR;
                }
                break;
            case 1331836563:
                if (str.equals("video/apv")) {
                    b2 = 14;
                }
                break;
            case 1504578661:
                if (str.equals("audio/eac3")) {
                    b2 = 15;
                }
                break;
            case 1504619009:
                if (str.equals("audio/flac")) {
                    b2 = 16;
                }
                break;
            case 1504831518:
                if (str.equals("audio/mpeg")) {
                    b2 = 17;
                }
                break;
            case 1652648887:
                if (str.equals("application/x-scte35")) {
                    b2 = 18;
                }
                break;
            case 1903231877:
                if (str.equals("audio/g711-alaw")) {
                    b2 = 19;
                }
                break;
            case 1903589369:
                if (str.equals("audio/g711-mlaw")) {
                    b2 = 20;
                }
                break;
        }
        switch (b2) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
                return true;
            case 7:
                return (str2 == null || (xmVarF = f(str2)) == null || (iB = xmVarF.b()) == 0 || iB == 16) ? false : true;
            default:
                return false;
        }
    }

    public static String b(String str, String str2) {
        if (str != null && str2 != null) {
            String[] strArrA0 = va20.a0(str);
            StringBuilder sb = new StringBuilder();
            for (String str3 : strArrA0) {
                if (str2.equals(d(str3))) {
                    if (sb.length() > 0) {
                        sb.append(",");
                    }
                    sb.append(str3);
                }
            }
            if (sb.length() > 0) {
                return sb.toString();
            }
        }
        return null;
    }

    public static int c(String str, String str2) {
        xm xmVarF;
        str.getClass();
        switch (str) {
            case "audio/eac3-joc":
                return 18;
            case "audio/vnd.dts.hd;profile=lbr":
                return 8;
            case "audio/vnd.dts":
                return 7;
            case "audio/mp4a-latm":
                if (str2 == null || (xmVarF = f(str2)) == null) {
                    return 0;
                }
                return xmVarF.b();
            case "audio/ac3":
                return 5;
            case "audio/ac4":
                return 17;
            case "audio/dsd":
                return 31;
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

    public static String d(String str) {
        xm xmVarF;
        String strE = null;
        if (str != null) {
            String strG = yqk.G(str.trim());
            if (strG.startsWith("avc1") || strG.startsWith("avc3")) {
                return "video/avc";
            }
            if (strG.startsWith("hev1") || strG.startsWith("hvc1")) {
                return "video/hevc";
            }
            if (strG.startsWith("vvc1") || strG.startsWith("vvi1")) {
                return "video/vvc";
            }
            if (strG.startsWith("dvav") || strG.startsWith("dva1") || strG.startsWith("dvhe") || strG.startsWith("dvh1") || strG.startsWith("dav1")) {
                return "video/dolby-vision";
            }
            if (strG.startsWith("av01")) {
                return "video/av01";
            }
            if (strG.startsWith("vp9") || strG.startsWith("vp09")) {
                return "video/x-vnd.on2.vp9";
            }
            if (strG.startsWith("vp8") || strG.startsWith("vp08")) {
                return "video/x-vnd.on2.vp8";
            }
            if (strG.startsWith("mp4a")) {
                if (strG.startsWith("mp4a.") && (xmVarF = f(strG)) != null) {
                    strE = e(xmVarF.a);
                }
                return strE == null ? "audio/mp4a-latm" : strE;
            }
            if (strG.startsWith("mha1")) {
                return "audio/mha1";
            }
            if (strG.startsWith("mhm1")) {
                return "audio/mhm1";
            }
            if (strG.startsWith("ac-3") || strG.startsWith("dac3")) {
                return "audio/ac3";
            }
            if (strG.startsWith("ec-3") || strG.startsWith("dec3")) {
                return "audio/eac3";
            }
            if (strG.startsWith("ec+3")) {
                return "audio/eac3-joc";
            }
            if (strG.startsWith("ac-4") || strG.startsWith("dac4")) {
                return "audio/ac4";
            }
            if (strG.startsWith("dtsc")) {
                return "audio/vnd.dts";
            }
            if (strG.startsWith("dtse")) {
                return "audio/vnd.dts.hd;profile=lbr";
            }
            if (strG.startsWith("dtsh") || strG.startsWith("dtsl")) {
                return "audio/vnd.dts.hd";
            }
            if (strG.startsWith("dtsx")) {
                return "audio/vnd.dts.uhd;profile=p2";
            }
            if (strG.startsWith("opus")) {
                return "audio/opus";
            }
            if (strG.startsWith("vorbis")) {
                return "audio/vorbis";
            }
            if (strG.startsWith("flac")) {
                return "audio/flac";
            }
            if (strG.startsWith("stpp")) {
                return "application/ttml+xml";
            }
            if (strG.startsWith("wvtt")) {
                return "text/vtt";
            }
            if (strG.contains("cea708")) {
                return "application/cea-708";
            }
            if (strG.contains("eia608") || strG.contains("cea608")) {
                return "application/cea-608";
            }
            ArrayList arrayList = a;
            if (arrayList.size() > 0) {
                arrayList.get(0).getClass();
                rbc.f();
                return null;
            }
        }
        return null;
    }

    public static String e(int i) {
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

    public static xm f(String str) {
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

    public static String g(String str) {
        int iIndexOf;
        if (str == null || (iIndexOf = str.indexOf(47)) == -1) {
            return null;
        }
        return str.substring(0, iIndexOf);
    }

    public static int h(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        if (i(str)) {
            return 1;
        }
        if (m(str)) {
            return 2;
        }
        if (l(str)) {
            return 3;
        }
        if (k(str)) {
            return 4;
        }
        if ("application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str) || "application/x-icy".equals(str) || "application/vnd.dvb.ait".equals(str) || "application/meta".equals(str) || "application/x-itut-t35".equals(str)) {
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

    public static boolean i(String str) {
        return ContentType.Audio.TYPE.equals(g(str));
    }

    public static boolean j(String str, String str2) {
        if (str == null) {
            return false;
        }
        if (str.startsWith("dvhe") || str.startsWith("dvh1") || str.startsWith("dav1")) {
            return true;
        }
        if (str2 == null) {
            return false;
        }
        return (str2.startsWith("dvhe") && str.startsWith("hev1")) || (str2.startsWith("dvh1") && str.startsWith("hvc1")) || ((str2.startsWith("dvav") && str.startsWith("avc3")) || ((str2.startsWith("dva1") && str.startsWith("avc1")) || (str2.startsWith("dav1") && str.startsWith("av01"))));
    }

    public static boolean k(String str) {
        return ContentType.Image.TYPE.equals(g(str)) || "application/x-image-uri".equals(str);
    }

    public static boolean l(String str) {
        return ContentType.Text.TYPE.equals(g(str)) || "application/x-media3-cues".equals(str) || "application/cea-608".equals(str) || "application/cea-708".equals(str) || "application/x-mp4-cea-608".equals(str) || "application/x-subrip".equals(str) || "application/ttml+xml".equals(str) || "application/x-quicktime-tx3g".equals(str) || "application/x-mp4-vtt".equals(str) || "application/x-rawcc".equals(str) || "application/vobsub".equals(str) || "application/pgs".equals(str) || "application/dvbsubs".equals(str);
    }

    public static boolean m(String str) {
        return ContentType.Video.TYPE.equals(g(str));
    }

    public static String n(String str) {
        if (str == null) {
            return null;
        }
        String strG = yqk.G(str);
        strG.getClass();
        switch (strG) {
            case "video/x-mvhevc":
                return "video/mv-hevc";
            case "audio/x-flac":
                return "audio/flac";
            case "application/x-mpegurl":
                return "application/x-mpegURL";
            case "audio/x-wav":
                return "audio/wav";
            case "audio/mpeg-l1":
                return "audio/mpeg-L1";
            case "audio/mpeg-l2":
                return "audio/mpeg-L2";
            case "audio/mp3":
                return "audio/mpeg";
            default:
                return strG;
        }
    }
}
