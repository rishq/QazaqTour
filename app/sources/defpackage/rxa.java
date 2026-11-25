package defpackage;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.a;
import ch.qos.logback.classic.spi.CallerData;
import java.io.IOException;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class rxa implements gz0 {
    public static final y660 d = new y660(", ");
    public static final NumberFormat e;
    public final tuy a = new tuy();
    public final suy b = new suy();
    public final long c = SystemClock.elapsedRealtime();

    static {
        NumberFormat numberFormat = NumberFormat.getInstance(Locale.US);
        e = numberFormat;
        numberFormat.setMinimumFractionDigits(2);
        numberFormat.setMaximumFractionDigits(2);
        numberFormat.setGroupingUsed(false);
    }

    public static String R(xd2 xd2Var) {
        String str;
        String strH;
        ArrayList arrayList = new ArrayList();
        int i = xd2Var.b;
        if (i != -1) {
            String str2 = va20.a;
            if (i == -1) {
                strH = "unset";
            } else if (i == 0) {
                strH = "invalid";
            } else if (i == 30) {
                strH = "dts-uhd-p2";
            } else if (i == 31) {
                strH = "dsd";
            } else if (i == 268435456) {
                strH = "pcm-16be";
            } else if (i == 1073741824) {
                strH = "aac-er-bsac";
            } else if (i == 1342177280) {
                strH = "pcm-24be";
            } else if (i == 1610612736) {
                strH = "pcm-32be";
            } else if (i == 1879048192) {
                strH = "pcm-double";
            } else if (i == 1895825408) {
                strH = "pcm-float-be";
            } else if (i != 1912602624) {
                switch (i) {
                    case 2:
                        strH = "pcm-16";
                        break;
                    case 3:
                        strH = "pcm-8";
                        break;
                    case 4:
                        strH = "pcm-float";
                        break;
                    case 5:
                        strH = "ac3";
                        break;
                    case 6:
                        strH = "eac3";
                        break;
                    case 7:
                        strH = "dts";
                        break;
                    case 8:
                        strH = "dts-hd";
                        break;
                    case 9:
                        strH = "mp3";
                        break;
                    case 10:
                        strH = "aac-lc";
                        break;
                    case 11:
                        strH = "aac-he-v1";
                        break;
                    case 12:
                        strH = "aac-he-v2";
                        break;
                    default:
                        switch (i) {
                            case 14:
                                strH = "truehd";
                                break;
                            case 15:
                                strH = "aac-eld";
                                break;
                            case 16:
                                strH = "aac-xhe";
                                break;
                            case 17:
                                strH = "ac4";
                                break;
                            case 18:
                                strH = "eac3-joc";
                                break;
                            default:
                                switch (i) {
                                    case 20:
                                        strH = "opus";
                                        break;
                                    case 21:
                                        strH = "pcm-24";
                                        break;
                                    case 22:
                                        strH = "pcm-32";
                                        break;
                                    default:
                                        strH = d6e.h(i, "unknown(", ")");
                                        break;
                                }
                                break;
                        }
                        break;
                }
            } else {
                strH = "pcm-double-be";
            }
            arrayList.add("enc=".concat(strH));
        }
        int i2 = xd2Var.e;
        switch (i2) {
            case 4:
                str = "mono";
                break;
            case 12:
                str = "stereo";
                break;
            case 204:
                str = "quad";
                break;
            case 252:
                str = "5.1";
                break;
            case 6396:
                str = "7.1";
                break;
            case 737532:
                str = "5.1.4";
                break;
            case 743676:
                str = "7.1.4";
                break;
            case 3145980:
                str = "5.1.2";
                break;
            case 3152124:
                str = "7.1.2";
                break;
            case 202070268:
                str = "9.1.4";
                break;
            case 205215996:
                str = "9.1.6";
                break;
            default:
                str = "0x" + Integer.toHexString(i2);
                break;
        }
        arrayList.add("channelConf=".concat(str));
        arrayList.add("sampleRate=" + xd2Var.c);
        arrayList.add("bufferSize=" + xd2Var.f);
        if (xd2Var.a) {
            arrayList.add("tunneling");
        }
        if (xd2Var.d) {
            arrayList.add("offload");
        }
        return d.c(arrayList);
    }

    public static String U(long j) {
        if (j == -9223372036854775807L) {
            return CallerData.NA;
        }
        return e.format(j / 1000.0f);
    }

    @Override // defpackage.gz0
    public final void A(fz0 fz0Var, int i) {
        avy avyVar = fz0Var.b;
        int iH = avyVar.h();
        int iO = avyVar.o();
        StringBuilder sb = new StringBuilder("timeline [");
        sb.append(T(fz0Var));
        sb.append(", periodCount=");
        sb.append(iH);
        sb.append(", windowCount=");
        sb.append(iO);
        sb.append(", reason=");
        sb.append(i != 0 ? i != 1 ? CallerData.NA : "SOURCE_UPDATE" : "PLAYLIST_CHANGED");
        X(sb.toString());
        for (int i2 = 0; i2 < Math.min(iH, 3); i2++) {
            suy suyVar = this.b;
            avyVar.f(i2, suyVar, false);
            X("  period [" + U(va20.c0(suyVar.d)) + "]");
        }
        if (iH > 3) {
            X("  ...");
        }
        for (int i3 = 0; i3 < Math.min(iO, 3); i3++) {
            tuy tuyVar = this.a;
            avyVar.n(i3, tuyVar);
            X("  window [" + U(va20.c0(tuyVar.l)) + ", seekable=" + tuyVar.g + ", dynamic=" + tuyVar.h + "]");
        }
        if (iO > 3) {
            X("  ...");
        }
        X("]");
    }

    @Override // defpackage.gz0
    public final void B(fz0 fz0Var, int i) {
        W(fz0Var, "droppedSeeksWhileScrubbing", Integer.toString(i));
    }

    @Override // defpackage.gz0
    public final void C(fz0 fz0Var, int i) {
        String str;
        StringBuilder sb = new StringBuilder("mediaItem [");
        sb.append(T(fz0Var));
        sb.append(", reason=");
        if (i == 0) {
            str = "REPEAT";
        } else if (i == 1) {
            str = "AUTO";
        } else if (i != 2) {
            str = i != 3 ? CallerData.NA : "PLAYLIST_CHANGED";
        } else {
            str = "SEEK";
        }
        sb.append(str);
        sb.append("]");
        X(sb.toString());
    }

    @Override // defpackage.gz0
    public final void D(fz0 fz0Var, String str) {
        W(fz0Var, "videoDecoderReleased", str);
    }

    @Override // defpackage.gz0
    public final void E(fz0 fz0Var, xd2 xd2Var) {
        W(fz0Var, "audioTrackReleased", R(xd2Var));
    }

    @Override // defpackage.gz0
    public final void F(fz0 fz0Var, int i, int i2, boolean z) {
        StringBuilder sbO = fbu.o(i, "rendererIndex=", ", ");
        sbO.append(va20.H(i2));
        sbO.append(", ");
        sbO.append(z);
        W(fz0Var, "rendererReady", sbO.toString());
    }

    @Override // defpackage.gz0
    public final void G(fz0 fz0Var) {
        V(fz0Var, "audioEnabled");
    }

    @Override // defpackage.gz0
    public final void H(fz0 fz0Var, int i) {
        W(fz0Var, "audioSessionId", Integer.toString(i));
    }

    @Override // defpackage.gz0
    public final void I(fz0 fz0Var, float f) {
        W(fz0Var, "volume", Float.toString(f));
    }

    @Override // defpackage.gz0
    public final void J(fz0 fz0Var, int i, long j, long j2) {
        sm30.t("EventLogger", S(fz0Var, "audioTrackUnderrun", i + ", " + j + ", " + j2, null));
    }

    @Override // defpackage.gz0
    public final void K(fz0 fz0Var, jqk jqkVar) {
        W(fz0Var, "downstreamFormat", a.c(jqkVar.c));
    }

    @Override // defpackage.gz0
    public final void L(fz0 fz0Var, String str) {
        W(fz0Var, "videoDecoderInitialized", str);
    }

    @Override // defpackage.gz0
    public final void M(fz0 fz0Var, boolean z) {
        W(fz0Var, "loading", Boolean.toString(z));
    }

    @Override // defpackage.gz0
    public final void N(fz0 fz0Var, boolean z, int i) {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(z);
        sb.append(", ");
        if (i == 1) {
            str = "USER_REQUEST";
        } else if (i == 2) {
            str = "AUDIO_FOCUS_LOSS";
        } else if (i == 3) {
            str = "AUDIO_BECOMING_NOISY";
        } else if (i != 4) {
            str = i != 5 ? CallerData.NA : "END_OF_MEDIA_ITEM";
        } else {
            str = "REMOTE";
        }
        sb.append(str);
        W(fz0Var, "playWhenReady", sb.toString());
    }

    @Override // defpackage.gz0
    public final void O(fz0 fz0Var, a aVar) {
        W(fz0Var, "audioInputFormat", a.c(aVar));
    }

    @Override // defpackage.gz0
    public final void P(fz0 fz0Var, lfz lfzVar) {
        f2l f2lVar;
        X("tracks [".concat(T(fz0Var)));
        sfg sfgVar = lfzVar.a;
        for (int i = 0; i < sfgVar.size(); i++) {
            kfz kfzVar = (kfz) sfgVar.get(i);
            X("  group [ id=" + kfzVar.b.b);
            for (int i2 = 0; i2 < kfzVar.a; i2++) {
                String str = kfzVar.e[i2] ? "[X]" : "[ ]";
                String strB = va20.B(kfzVar.d[i2]);
                StringBuilder sbS = u.s(i2, "    ", str, " Track:", ", ");
                sbS.append(a.c(kfzVar.b.d[i2]));
                sbS.append(", supported=");
                sbS.append(strB);
                X(sbS.toString());
            }
            X("  ]");
        }
        boolean z = false;
        for (int i3 = 0; !z && i3 < sfgVar.size(); i3++) {
            kfz kfzVar2 = (kfz) sfgVar.get(i3);
            for (int i4 = 0; !z && i4 < kfzVar2.a; i4++) {
                if (kfzVar2.e[i4] && (f2lVar = kfzVar2.b.d[i4].m) != null && f2lVar.a.length > 0) {
                    X("  Metadata [");
                    Y(f2lVar, "    ");
                    X("  ]");
                    z = true;
                }
            }
        }
        X("]");
    }

    @Override // defpackage.gz0
    public final void Q(fz0 fz0Var, int i) {
        String str;
        if (i == 0) {
            str = "NONE";
        } else if (i == 1) {
            str = "TRANSIENT_AUDIO_FOCUS_LOSS";
        } else if (i != 3) {
            str = i != 4 ? CallerData.NA : "SCRUBBING";
        } else {
            str = "UNSUITABLE_AUDIO_OUTPUT";
        }
        W(fz0Var, "playbackSuppressionReason", str);
    }

    public final String S(fz0 fz0Var, String str, String str2, Throwable th) {
        String str3;
        StringBuilder sbV = d6e.v(str, " [");
        sbV.append(T(fz0Var));
        String string = sbV.toString();
        if (th instanceof PlaybackException) {
            StringBuilder sbV2 = d6e.v(string, ", errorCode=");
            int i = ((PlaybackException) th).b;
            if (i == -100) {
                str3 = "ERROR_CODE_DISCONNECTED";
            } else if (i == -6) {
                str3 = "ERROR_CODE_NOT_SUPPORTED";
            } else if (i == -4) {
                str3 = "ERROR_CODE_PERMISSION_DENIED";
            } else if (i == -3) {
                str3 = "ERROR_CODE_BAD_VALUE";
            } else if (i == -2) {
                str3 = "ERROR_CODE_INVALID_STATE";
            } else if (i == 7000) {
                str3 = "ERROR_CODE_VIDEO_FRAME_PROCESSOR_INIT_FAILED";
            } else if (i != 7001) {
                switch (i) {
                    case -110:
                        str3 = "ERROR_CODE_CONTENT_ALREADY_PLAYING";
                        break;
                    case -109:
                        str3 = "ERROR_CODE_END_OF_PLAYLIST";
                        break;
                    case -108:
                        str3 = "ERROR_CODE_SETUP_REQUIRED";
                        break;
                    case -107:
                        str3 = "ERROR_CODE_SKIP_LIMIT_REACHED";
                        break;
                    case -106:
                        str3 = "ERROR_CODE_NOT_AVAILABLE_IN_REGION";
                        break;
                    case -105:
                        str3 = "ERROR_CODE_PARENTAL_CONTROL_RESTRICTED";
                        break;
                    case -104:
                        str3 = "ERROR_CODE_CONCURRENT_STREAM_LIMIT";
                        break;
                    case -103:
                        str3 = "ERROR_CODE_PREMIUM_ACCOUNT_REQUIRED";
                        break;
                    case -102:
                        str3 = "ERROR_CODE_AUTHENTICATION_EXPIRED";
                        break;
                    default:
                        switch (i) {
                            case 1000:
                                str3 = "ERROR_CODE_UNSPECIFIED";
                                break;
                            case 1001:
                                str3 = "ERROR_CODE_REMOTE_ERROR";
                                break;
                            case 1002:
                                str3 = "ERROR_CODE_BEHIND_LIVE_WINDOW";
                                break;
                            case 1003:
                                str3 = "ERROR_CODE_TIMEOUT";
                                break;
                            case 1004:
                                str3 = "ERROR_CODE_FAILED_RUNTIME_CHECK";
                                break;
                            default:
                                switch (i) {
                                    case 2000:
                                        str3 = "ERROR_CODE_IO_UNSPECIFIED";
                                        break;
                                    case 2001:
                                        str3 = "ERROR_CODE_IO_NETWORK_CONNECTION_FAILED";
                                        break;
                                    case 2002:
                                        str3 = "ERROR_CODE_IO_NETWORK_CONNECTION_TIMEOUT";
                                        break;
                                    case 2003:
                                        str3 = "ERROR_CODE_IO_INVALID_HTTP_CONTENT_TYPE";
                                        break;
                                    case 2004:
                                        str3 = "ERROR_CODE_IO_BAD_HTTP_STATUS";
                                        break;
                                    case 2005:
                                        str3 = "ERROR_CODE_IO_FILE_NOT_FOUND";
                                        break;
                                    case 2006:
                                        str3 = "ERROR_CODE_IO_NO_PERMISSION";
                                        break;
                                    case 2007:
                                        str3 = "ERROR_CODE_IO_CLEARTEXT_NOT_PERMITTED";
                                        break;
                                    case 2008:
                                        str3 = "ERROR_CODE_IO_READ_POSITION_OUT_OF_RANGE";
                                        break;
                                    default:
                                        switch (i) {
                                            case 3001:
                                                str3 = "ERROR_CODE_PARSING_CONTAINER_MALFORMED";
                                                break;
                                            case 3002:
                                                str3 = "ERROR_CODE_PARSING_MANIFEST_MALFORMED";
                                                break;
                                            case 3003:
                                                str3 = "ERROR_CODE_PARSING_CONTAINER_UNSUPPORTED";
                                                break;
                                            case 3004:
                                                str3 = "ERROR_CODE_PARSING_MANIFEST_UNSUPPORTED";
                                                break;
                                            default:
                                                switch (i) {
                                                    case 4001:
                                                        str3 = "ERROR_CODE_DECODER_INIT_FAILED";
                                                        break;
                                                    case 4002:
                                                        str3 = "ERROR_CODE_DECODER_QUERY_FAILED";
                                                        break;
                                                    case 4003:
                                                        str3 = "ERROR_CODE_DECODING_FAILED";
                                                        break;
                                                    case 4004:
                                                        str3 = "ERROR_CODE_DECODING_FORMAT_EXCEEDS_CAPABILITIES";
                                                        break;
                                                    case 4005:
                                                        str3 = "ERROR_CODE_DECODING_FORMAT_UNSUPPORTED";
                                                        break;
                                                    case 4006:
                                                        str3 = "ERROR_CODE_DECODING_RESOURCES_RECLAIMED";
                                                        break;
                                                    default:
                                                        switch (i) {
                                                            case 5001:
                                                                str3 = "ERROR_CODE_AUDIO_TRACK_INIT_FAILED";
                                                                break;
                                                            case 5002:
                                                                str3 = "ERROR_CODE_AUDIO_TRACK_WRITE_FAILED";
                                                                break;
                                                            case 5003:
                                                                str3 = "ERROR_CODE_AUDIO_TRACK_OFFLOAD_WRITE_FAILED";
                                                                break;
                                                            case 5004:
                                                                str3 = "ERROR_CODE_AUDIO_TRACK_OFFLOAD_INIT_FAILED";
                                                                break;
                                                            default:
                                                                switch (i) {
                                                                    case 6000:
                                                                        str3 = "ERROR_CODE_DRM_UNSPECIFIED";
                                                                        break;
                                                                    case 6001:
                                                                        str3 = "ERROR_CODE_DRM_SCHEME_UNSUPPORTED";
                                                                        break;
                                                                    case 6002:
                                                                        str3 = "ERROR_CODE_DRM_PROVISIONING_FAILED";
                                                                        break;
                                                                    case 6003:
                                                                        str3 = "ERROR_CODE_DRM_CONTENT_ERROR";
                                                                        break;
                                                                    case 6004:
                                                                        str3 = "ERROR_CODE_DRM_LICENSE_ACQUISITION_FAILED";
                                                                        break;
                                                                    case 6005:
                                                                        str3 = "ERROR_CODE_DRM_DISALLOWED_OPERATION";
                                                                        break;
                                                                    case 6006:
                                                                        str3 = "ERROR_CODE_DRM_SYSTEM_ERROR";
                                                                        break;
                                                                    case 6007:
                                                                        str3 = "ERROR_CODE_DRM_DEVICE_REVOKED";
                                                                        break;
                                                                    case 6008:
                                                                        str3 = "ERROR_CODE_DRM_LICENSE_EXPIRED";
                                                                        break;
                                                                    default:
                                                                        str3 = i < 1000000 ? "invalid error code" : "custom error code";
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
                                break;
                        }
                        break;
                }
            } else {
                str3 = "ERROR_CODE_VIDEO_FRAME_PROCESSING_FAILED";
            }
            sbV2.append(str3);
            string = sbV2.toString();
        }
        if (str2 != null) {
            string = d6e.B(string, ", ", str2);
        }
        String strX = sm30.x(th);
        if (!TextUtils.isEmpty(strX)) {
            StringBuilder sbV3 = d6e.v(string, "\n  ");
            sbV3.append(strX.replace("\n", "\n  "));
            sbV3.append('\n');
            string = sbV3.toString();
        }
        return string.concat("]");
    }

    public final String T(fz0 fz0Var) {
        String string = "window=" + fz0Var.c;
        ark arkVar = fz0Var.d;
        if (arkVar != null) {
            StringBuilder sbV = d6e.v(string, ", period=");
            sbV.append(fz0Var.b.b(arkVar.a));
            string = sbV.toString();
            if (arkVar.c()) {
                StringBuilder sbV2 = d6e.v(string, ", adGroup=");
                sbV2.append(arkVar.b);
                StringBuilder sbV3 = d6e.v(sbV2.toString(), ", ad=");
                sbV3.append(arkVar.c);
                string = sbV3.toString();
            }
        }
        return "eventTime=" + U(fz0Var.a - this.c) + ", mediaPos=" + U(fz0Var.e) + ", " + string;
    }

    public final void V(fz0 fz0Var, String str) {
        X(S(fz0Var, str, null, null));
    }

    public final void W(fz0 fz0Var, String str, String str2) {
        X(S(fz0Var, str, str2, null));
    }

    public final void X(String str) {
        sm30.s("EventLogger", str);
    }

    public final void Y(f2l f2lVar, String str) {
        for (int i = 0; i < f2lVar.a.length; i++) {
            X(str + f2lVar.a[i]);
        }
    }

    @Override // defpackage.gz0
    public final void a(fz0 fz0Var, boolean z) {
        W(fz0Var, "isPlaying", Boolean.toString(z));
    }

    @Override // defpackage.gz0
    public final void b(fz0 fz0Var, boolean z) {
        W(fz0Var, "skipSilenceEnabled", Boolean.toString(z));
    }

    @Override // defpackage.gz0
    public final void c(fz0 fz0Var, khq khqVar) {
        W(fz0Var, "playbackParameters", khqVar.toString());
    }

    @Override // defpackage.gz0
    public final void d(fz0 fz0Var, Object obj) {
        W(fz0Var, "renderedFirstFrame", String.valueOf(obj));
    }

    @Override // defpackage.gz0
    public final void e(fz0 fz0Var, long j) {
        W(fz0Var, "audioPositionAdvancing", "since " + U((SystemClock.elapsedRealtime() + (j - System.currentTimeMillis())) - this.c));
    }

    @Override // defpackage.gz0
    public final void f(fz0 fz0Var, f2l f2lVar) {
        X("metadata [".concat(T(fz0Var)));
        Y(f2lVar, "  ");
        X("]");
    }

    @Override // defpackage.gz0
    public final void g(fz0 fz0Var, jqk jqkVar) {
        W(fz0Var, "upstreamDiscarded", a.c(jqkVar.c));
    }

    @Override // defpackage.gz0
    public final void h(fz0 fz0Var, int i, int i2) {
        W(fz0Var, "surfaceSize", d6e.l("w=", i, i2, ", h="));
    }

    @Override // defpackage.gz0
    public final void j(fz0 fz0Var, pc2 pc2Var) {
        W(fz0Var, "audioAttributes", d6e.q(new StringBuilder(), ",0,1,1", pc2Var.a));
    }

    @Override // defpackage.gz0
    public final void k(fz0 fz0Var, xd2 xd2Var) {
        W(fz0Var, "audioTrackInit", R(xd2Var));
    }

    @Override // defpackage.gz0
    public final void l(fz0 fz0Var) {
        V(fz0Var, "videoEnabled");
    }

    @Override // defpackage.gz0
    public final void m(fz0 fz0Var, pi20 pi20Var) {
        StringBuilder sb = new StringBuilder("w=" + pi20Var.a + ", h=" + pi20Var.b);
        float f = pi20Var.c;
        if (f != 1.0f) {
            sb.append(", par=");
            sb.append(f);
        }
        W(fz0Var, "videoSize", sb.toString());
    }

    @Override // defpackage.gz0
    public final void n(fz0 fz0Var, a aVar) {
        W(fz0Var, "videoInputFormat", a.c(aVar));
    }

    @Override // defpackage.gz0
    public final void o(fz0 fz0Var) {
        V(fz0Var, "audioDisabled");
    }

    @Override // defpackage.gz0
    public final void p(fz0 fz0Var, PlaybackException playbackException) {
        sm30.t("EventLogger", S(fz0Var, "playerFailed", null, playbackException));
    }

    @Override // defpackage.gz0
    public final void q(fz0 fz0Var, zh8 zh8Var) {
        V(fz0Var, "videoDisabled");
    }

    @Override // defpackage.gz0
    public final void r(int i, fz0 fz0Var, yhq yhqVar, yhq yhqVar2) {
        String str;
        StringBuilder sb = new StringBuilder("reason=");
        switch (i) {
            case 0:
                str = "AUTO_TRANSITION";
                break;
            case 1:
                str = "SEEK";
                break;
            case 2:
                str = "SEEK_ADJUSTMENT";
                break;
            case 3:
                str = "SKIP";
                break;
            case 4:
                str = "REMOVE";
                break;
            case 5:
                str = "INTERNAL";
                break;
            case 6:
                str = "SILENCE_SKIP";
                break;
            default:
                str = CallerData.NA;
                break;
        }
        sb.append(str);
        sb.append(", PositionInfo:old [");
        sb.append(yhqVar);
        sb.append("], PositionInfo:new [");
        sb.append(yhqVar2);
        sb.append("]");
        W(fz0Var, "positionDiscontinuity", sb.toString());
    }

    @Override // defpackage.gz0
    public final void s(fz0 fz0Var, boolean z) {
        W(fz0Var, "shuffleModeEnabled", Boolean.toString(z));
    }

    @Override // defpackage.gz0
    public final void t(fz0 fz0Var, String str) {
        W(fz0Var, "audioDecoderReleased", str);
    }

    @Override // defpackage.gz0
    public final void u(fz0 fz0Var, String str) {
        W(fz0Var, "audioDecoderInitialized", str);
    }

    @Override // defpackage.gz0
    public final void v(fz0 fz0Var, jqk jqkVar, IOException iOException) {
        sm30.t("EventLogger", S(fz0Var, "internalError", "loadError", iOException));
    }

    @Override // defpackage.gz0
    public final void w(fz0 fz0Var, int i) {
        String str;
        if (i == 1) {
            str = "IDLE";
        } else if (i == 2) {
            str = "BUFFERING";
        } else if (i != 3) {
            str = i != 4 ? CallerData.NA : "ENDED";
        } else {
            str = "READY";
        }
        W(fz0Var, "state", str);
    }

    @Override // defpackage.gz0
    public final void x(fz0 fz0Var, int i) {
        W(fz0Var, "droppedFrames", Integer.toString(i));
    }

    @Override // defpackage.gz0
    public final void y(fz0 fz0Var, int i) {
        String str;
        if (i == 0) {
            str = "OFF";
        } else if (i != 1) {
            str = i != 2 ? CallerData.NA : "ALL";
        } else {
            str = "ONE";
        }
        W(fz0Var, "repeatMode", str);
    }
}
