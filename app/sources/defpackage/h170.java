package defpackage;

import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.util.Pair;
import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class h170 {
    public final String a;
    public final String b;
    public final String c;
    public final MediaCodecInfo.CodecCapabilities d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;

    public h170(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z, boolean z2, boolean z3, boolean z4) {
        str.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = codecCapabilities;
        this.g = z;
        this.e = z2;
        this.f = z3;
        this.h = z4;
        this.i = x540.j(str2);
    }

    public static h170 b(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z, boolean z2) {
        boolean z3;
        if (codecCapabilities == null || !codecCapabilities.isFeatureSupported("adaptive-playback")) {
            z3 = false;
        } else {
            int i = vi50.a;
            z3 = true;
        }
        if (codecCapabilities != null) {
            codecCapabilities.isFeatureSupported("tunneled-playback");
        }
        return new h170(str, str2, str3, codecCapabilities, z, z3, z2 || (codecCapabilities != null && codecCapabilities.isFeatureSupported("secure-playback")), vi50.a >= 35 && codecCapabilities != null && codecCapabilities.isFeatureSupported("detached-surface"));
    }

    public static Point f(MediaCodecInfo.VideoCapabilities videoCapabilities, int i, int i2) {
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        int i3 = vi50.a;
        return new Point((((i + widthAlignment) - 1) / widthAlignment) * widthAlignment, (((i2 + heightAlignment) - 1) / heightAlignment) * heightAlignment);
    }

    public static boolean h(MediaCodecInfo.VideoCapabilities videoCapabilities, int i, int i2, double d) {
        Point pointF = f(videoCapabilities, i, i2);
        int i3 = pointF.x;
        int i4 = pointF.y;
        return (d == -1.0d || d < 1.0d) ? videoCapabilities.isSizeSupported(i3, i4) : videoCapabilities.areSizeAndRateSupported(i3, i4, Math.floor(d));
    }

    public final km60 a(r670 r670Var, r670 r670Var2) {
        r670 r670Var3;
        r670 r670Var4;
        String str = r670Var2.m;
        ur60 ur60Var = r670Var2.A;
        int i = vi50.a;
        String str2 = r670Var.m;
        ur60 ur60Var2 = r670Var.A;
        int i2 = true != Objects.equals(str2, str) ? 8 : 0;
        if (this.i) {
            if (r670Var.w != r670Var2.w) {
                i2 |= 1024;
            }
            if (!this.e && (r670Var.t != r670Var2.t || r670Var.u != r670Var2.u)) {
                i2 |= 512;
            }
            if ((!ur60.e(ur60Var2) || !ur60.e(ur60Var)) && !Objects.equals(ur60Var2, ur60Var)) {
                i2 |= 2048;
            }
            if (vi50.d.startsWith("SM-T230") && "OMX.MARVELL.VIDEO.HW.CODA7542DECODER".equals(this.a) && !r670Var.b(r670Var2)) {
                i2 |= 2;
            }
            if (i2 == 0) {
                return new km60(this.a, r670Var, r670Var2, true != r670Var.b(r670Var2) ? 2 : 3, 0);
            }
            r670Var3 = r670Var;
            r670Var4 = r670Var2;
        } else {
            r670Var3 = r670Var;
            r670Var4 = r670Var2;
            if (r670Var3.C != r670Var4.C) {
                i2 |= 4096;
            }
            if (r670Var3.D != r670Var4.D) {
                i2 |= 8192;
            }
            if (r670Var3.E != r670Var4.E) {
                i2 |= 16384;
            }
            String str3 = this.b;
            if (i2 == 0 && "audio/mp4a-latm".equals(str3)) {
                HashMap map = u170.a;
                Pair pairA = i250.a(r670Var3);
                Pair pairA2 = i250.a(r670Var4);
                if (pairA != null && pairA2 != null) {
                    int iIntValue = ((Integer) pairA.first).intValue();
                    int iIntValue2 = ((Integer) pairA2.first).intValue();
                    if (iIntValue == 42 && iIntValue2 == 42) {
                        return new km60(this.a, r670Var3, r670Var4, 3, 0);
                    }
                }
            }
            if (!r670Var3.b(r670Var4)) {
                i2 |= 32;
            }
            if ("audio/opus".equals(str3)) {
                i2 |= 2;
            }
            if (i2 == 0) {
                return new km60(this.a, r670Var3, r670Var4, 1, 0);
            }
        }
        return new km60(this.a, r670Var3, r670Var4, 0, i2);
    }

    public final boolean c(r670 r670Var) {
        int i;
        int i2;
        String str = r670Var.m;
        String str2 = this.b;
        if ((!str2.equals(str) && !str2.equals(u170.a(r670Var))) || !i(r670Var, true)) {
            return false;
        }
        if (this.i) {
            int i3 = r670Var.t;
            if (i3 > 0 && (i2 = r670Var.u) > 0) {
                return e(r670Var.v, i3, i2);
            }
        } else {
            int i4 = r670Var.D;
            MediaCodecInfo.CodecCapabilities codecCapabilities = this.d;
            if (i4 != -1) {
                if (codecCapabilities == null) {
                    g("sampleRate.caps");
                    return false;
                }
                MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
                if (audioCapabilities == null) {
                    g("sampleRate.aCaps");
                    return false;
                }
                if (!audioCapabilities.isSampleRateSupported(i4)) {
                    g("sampleRate.support, " + i4);
                    return false;
                }
            }
            int i5 = r670Var.C;
            if (i5 != -1) {
                if (codecCapabilities == null) {
                    g("channelCount.caps");
                    return false;
                }
                MediaCodecInfo.AudioCapabilities audioCapabilities2 = codecCapabilities.getAudioCapabilities();
                if (audioCapabilities2 == null) {
                    g("channelCount.aCaps");
                    return false;
                }
                int maxInputChannelCount = audioCapabilities2.getMaxInputChannelCount();
                if (maxInputChannelCount <= 1 && ((vi50.a < 26 || maxInputChannelCount <= 0) && !"audio/mpeg".equals(str2) && !"audio/3gpp".equals(str2) && !"audio/amr-wb".equals(str2) && !"audio/mp4a-latm".equals(str2) && !"audio/vorbis".equals(str2) && !"audio/opus".equals(str2) && !"audio/raw".equals(str2) && !"audio/flac".equals(str2) && !"audio/g711-alaw".equals(str2) && !"audio/g711-mlaw".equals(str2) && !"audio/gsm".equals(str2))) {
                    if ("audio/ac3".equals(str2)) {
                        i = 6;
                    } else {
                        i = "audio/eac3".equals(str2) ? 16 : 30;
                    }
                    StringBuilder sbS = u.s(maxInputChannelCount, "AssumedMaxChannelAdjustment: ", this.a, ", [", " to ");
                    sbS.append(i);
                    sbS.append("]");
                    uwm.T("MediaCodecInfo", sbS.toString());
                    maxInputChannelCount = i;
                }
                if (maxInputChannelCount < i5) {
                    g("channelCount.support, " + i5);
                    return false;
                }
            }
        }
        return true;
    }

    public final boolean d(r670 r670Var) {
        if (this.i) {
            return this.e;
        }
        HashMap map = u170.a;
        Pair pairA = i250.a(r670Var);
        return pairA != null && ((Integer) pairA.first).intValue() == 42;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0053 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x0055  */
    public final boolean e(double d, int i, int i2) {
        String str;
        Boolean bool;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.d;
        if (codecCapabilities == null) {
            g("sizeAndRate.caps");
            return false;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            g("sizeAndRate.vCaps");
            return false;
        }
        int i3 = vi50.a;
        if (i3 >= 29) {
            int iG = (i3 < 29 || ((bool = gw40.a) != null && bool.booleanValue())) ? 0 : un20.g(videoCapabilities, i, i2, d);
            if (iG != 2) {
                if (iG == 1) {
                    StringBuilder sbS = d6e.s(i, i2, "sizeAndRate.cover, ", "x", "@");
                    sbS.append(d);
                    g(sbS.toString());
                    return false;
                }
                if (!h(videoCapabilities, i, i2, d)) {
                    if (i < i2) {
                        str = this.a;
                        if ("OMX.MTK.VIDEO.DECODER.HEVC".equals(str)) {
                            StringBuilder sbS2 = d6e.s(i, i2, "sizeAndRate.rotated, ", "x", "@");
                            sbS2.append(d);
                            uwm.P("MediaCodecInfo", rr4.r(rr4.w("AssumedSupport [", sbS2.toString(), "] [", str, ", "), this.b, "] [", vi50.e, "]"));
                            return true;
                        }
                        StringBuilder sbS3 = d6e.s(i, i2, "sizeAndRate.rotated, ", "x", "@");
                        sbS3.append(d);
                        uwm.P("MediaCodecInfo", rr4.r(rr4.w("AssumedSupport [", sbS3.toString(), "] [", str, ", "), this.b, "] [", vi50.e, "]"));
                        return true;
                    }
                    StringBuilder sbS4 = d6e.s(i, i2, "sizeAndRate.support, ", "x", "@");
                    sbS4.append(d);
                    g(sbS4.toString());
                    return false;
                }
            }
        } else if (!h(videoCapabilities, i, i2, d)) {
            if (i < i2) {
                str = this.a;
                if (("OMX.MTK.VIDEO.DECODER.HEVC".equals(str) || !"mcv5a".equals(vi50.b)) && h(videoCapabilities, i2, i, d)) {
                    StringBuilder sbS5 = d6e.s(i, i2, "sizeAndRate.rotated, ", "x", "@");
                    sbS5.append(d);
                    uwm.P("MediaCodecInfo", rr4.r(rr4.w("AssumedSupport [", sbS5.toString(), "] [", str, ", "), this.b, "] [", vi50.e, "]"));
                    return true;
                }
            }
            StringBuilder sbS6 = d6e.s(i, i2, "sizeAndRate.support, ", "x", "@");
            sbS6.append(d);
            g(sbS6.toString());
            return false;
        }
        return true;
    }

    public final void g(String str) {
        String str2 = vi50.e;
        StringBuilder sbU = u.u("NoSupport [", str, "] [");
        sbU.append(this.a);
        sbU.append(", ");
        uwm.P("MediaCodecInfo", rr4.r(sbU, this.b, "] [", str2, "]"));
    }

    /* JADX WARN: Code duplicated, block: B:110:0x0156 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:16:0x0048  */
    /* JADX WARN: Code duplicated, block: B:18:0x0066  */
    /* JADX WARN: Code duplicated, block: B:20:0x006f  */
    /* JADX WARN: Code duplicated, block: B:22:0x0074  */
    /* JADX WARN: Code duplicated, block: B:29:0x0085  */
    /* JADX WARN: Code duplicated, block: B:31:0x008b  */
    /* JADX WARN: Code duplicated, block: B:32:0x008d  */
    /* JADX WARN: Code duplicated, block: B:37:0x009a  */
    /* JADX WARN: Code duplicated, block: B:39:0x009e  */
    /* JADX WARN: Code duplicated, block: B:40:0x009f A[PHI: r5
  0x009f: PHI (r5v4 int) = (r5v3 int), (r5v5 int) binds: [B:36:0x0098, B:39:0x009e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:42:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:47:0x00af  */
    /* JADX WARN: Code duplicated, block: B:52:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:55:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:58:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:59:0x00da  */
    /* JADX WARN: Code duplicated, block: B:61:0x00df  */
    /* JADX WARN: Code duplicated, block: B:62:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:64:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:68:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:70:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:71:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:73:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:74:0x0102  */
    /* JADX WARN: Code duplicated, block: B:76:0x0107  */
    /* JADX WARN: Code duplicated, block: B:77:0x010a  */
    /* JADX WARN: Code duplicated, block: B:80:0x0110  */
    /* JADX WARN: Code duplicated, block: B:82:0x0115  */
    /* JADX WARN: Code duplicated, block: B:83:0x0117  */
    /* JADX WARN: Code duplicated, block: B:85:0x011c  */
    /* JADX WARN: Code duplicated, block: B:86:0x011e  */
    /* JADX WARN: Code duplicated, block: B:90:0x0130  */
    /* JADX WARN: Code duplicated, block: B:92:0x0136  */
    public final boolean i(r670 r670Var, boolean z) {
        int iIntValue;
        int iIntValue2;
        boolean zEquals;
        int i;
        String str;
        MediaCodecInfo.CodecCapabilities codecCapabilities;
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        int length;
        int i2;
        MediaCodecInfo.CodecProfileLevel codecProfileLevel;
        int iIntValue3;
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        int iHashCode;
        HashMap map = u170.a;
        Pair pairA = i250.a(r670Var);
        String str2 = r670Var.m;
        String str3 = this.c;
        if (str2 != null && str2.equals("video/mv-hevc")) {
            String strE = x540.e(str3);
            if (!strE.equals("video/mv-hevc")) {
                if (strE.equals("video/hevc")) {
                    String strP = cm60.P(r670Var.p);
                    if (strP == null) {
                        pairA = null;
                    } else {
                        String strTrim = strP.trim();
                        int i3 = vi50.a;
                        pairA = i250.b(strP, strTrim.split("\\.", -1), r670Var.A);
                    }
                }
                if (pairA != null) {
                    iIntValue = ((Integer) pairA.first).intValue();
                    iIntValue2 = ((Integer) pairA.second).intValue();
                    zEquals = "video/dolby-vision".equals(str2);
                    i = 8;
                    str = this.b;
                    if (zEquals) {
                        iHashCode = str.hashCode();
                        if (iHashCode != -1662735862) {
                            if (iHashCode != -1662541442) {
                                if (iHashCode == 1331836730) {
                                    iIntValue = 8;
                                    iIntValue2 = 0;
                                }
                            } else if (str.equals("video/hevc")) {
                                iIntValue = 2;
                                iIntValue2 = 0;
                            }
                        } else if (str.equals("video/av01")) {
                            iIntValue = 2;
                            iIntValue2 = 0;
                        }
                    }
                    if (this.i) {
                        codecCapabilities = this.d;
                        if (codecCapabilities != null) {
                            codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[0];
                        } else {
                            codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[0];
                        }
                        if (vi50.a <= 23) {
                            if (codecCapabilities != null) {
                                iIntValue3 = 0;
                            } else {
                                iIntValue3 = 0;
                            }
                            if (iIntValue3 >= 180000000) {
                                i = 1024;
                            } else if (iIntValue3 >= 120000000) {
                                i = 512;
                            } else if (iIntValue3 >= 60000000) {
                                i = 256;
                            } else if (iIntValue3 >= 30000000) {
                                i = 128;
                            } else if (iIntValue3 >= 18000000) {
                                i = 64;
                            } else if (iIntValue3 >= 12000000) {
                                i = 32;
                            } else if (iIntValue3 >= 7200000) {
                                i = 16;
                            } else if (iIntValue3 < 3600000) {
                                if (iIntValue3 >= 1800000) {
                                    i = 4;
                                } else if (iIntValue3 >= 800000) {
                                    i = 2;
                                } else {
                                    i = 1;
                                }
                            }
                            MediaCodecInfo.CodecProfileLevel codecProfileLevel2 = new MediaCodecInfo.CodecProfileLevel();
                            codecProfileLevel2.profile = 1;
                            codecProfileLevel2.level = i;
                            codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[]{codecProfileLevel2};
                        }
                        length = codecProfileLevelArr.length;
                        for (i2 = 0; i2 < length; i2++) {
                            codecProfileLevel = codecProfileLevelArr[i2];
                            if (codecProfileLevel.profile != iIntValue) {
                            }
                        }
                        g("codec.profileLevel, " + r670Var.j + ", " + str3);
                        return false;
                    }
                    if (iIntValue == 42) {
                        iIntValue = 42;
                        codecCapabilities = this.d;
                        if (codecCapabilities != null) {
                            codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[0];
                        } else {
                            codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[0];
                        }
                        if (vi50.a <= 23) {
                            if (codecCapabilities != null) {
                                iIntValue3 = 0;
                            } else {
                                iIntValue3 = 0;
                            }
                            if (iIntValue3 >= 180000000) {
                                i = 1024;
                            } else if (iIntValue3 >= 120000000) {
                                i = 512;
                            } else if (iIntValue3 >= 60000000) {
                                i = 256;
                            } else if (iIntValue3 >= 30000000) {
                                i = 128;
                            } else if (iIntValue3 >= 18000000) {
                                i = 64;
                            } else if (iIntValue3 >= 12000000) {
                                i = 32;
                            } else if (iIntValue3 >= 7200000) {
                                i = 16;
                            } else if (iIntValue3 < 3600000) {
                                if (iIntValue3 >= 1800000) {
                                    i = 4;
                                } else if (iIntValue3 >= 800000) {
                                    i = 2;
                                } else {
                                    i = 1;
                                }
                            }
                            MediaCodecInfo.CodecProfileLevel codecProfileLevel3 = new MediaCodecInfo.CodecProfileLevel();
                            codecProfileLevel3.profile = 1;
                            codecProfileLevel3.level = i;
                            codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[]{codecProfileLevel3};
                        }
                        length = codecProfileLevelArr.length;
                        while (i2 < length) {
                            codecProfileLevel = codecProfileLevelArr[i2];
                            if (codecProfileLevel.profile != iIntValue) {
                            }
                        }
                        g("codec.profileLevel, " + r670Var.j + ", " + str3);
                        return false;
                    }
                }
            }
        } else if (pairA != null) {
            iIntValue = ((Integer) pairA.first).intValue();
            iIntValue2 = ((Integer) pairA.second).intValue();
            zEquals = "video/dolby-vision".equals(str2);
            i = 8;
            str = this.b;
            if (zEquals) {
                iHashCode = str.hashCode();
                if (iHashCode != -1662735862) {
                    if (iHashCode != -1662541442) {
                        if (iHashCode == 1331836730 && str.equals("video/avc")) {
                            iIntValue = 8;
                            iIntValue2 = 0;
                        }
                    } else if (str.equals("video/hevc")) {
                        iIntValue = 2;
                        iIntValue2 = 0;
                    }
                } else if (str.equals("video/av01")) {
                    iIntValue = 2;
                    iIntValue2 = 0;
                }
            }
            if (this.i) {
                codecCapabilities = this.d;
                if (codecCapabilities != null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) {
                    codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[0];
                }
                if (vi50.a <= 23 && "video/x-vnd.on2.vp9".equals(str) && codecProfileLevelArr.length == 0) {
                    if (codecCapabilities != null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) {
                        iIntValue3 = 0;
                    } else {
                        iIntValue3 = ((Integer) videoCapabilities.getBitrateRange().getUpper()).intValue();
                    }
                    if (iIntValue3 >= 180000000) {
                        i = 1024;
                    } else if (iIntValue3 >= 120000000) {
                        i = 512;
                    } else if (iIntValue3 >= 60000000) {
                        i = 256;
                    } else if (iIntValue3 >= 30000000) {
                        i = 128;
                    } else if (iIntValue3 >= 18000000) {
                        i = 64;
                    } else if (iIntValue3 >= 12000000) {
                        i = 32;
                    } else if (iIntValue3 >= 7200000) {
                        i = 16;
                    } else if (iIntValue3 < 3600000) {
                        if (iIntValue3 >= 1800000) {
                            i = 4;
                        } else if (iIntValue3 >= 800000) {
                            i = 2;
                        } else {
                            i = 1;
                        }
                    }
                    MediaCodecInfo.CodecProfileLevel codecProfileLevel4 = new MediaCodecInfo.CodecProfileLevel();
                    codecProfileLevel4.profile = 1;
                    codecProfileLevel4.level = i;
                    codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[]{codecProfileLevel4};
                }
                length = codecProfileLevelArr.length;
                while (i2 < length) {
                    codecProfileLevel = codecProfileLevelArr[i2];
                    if (codecProfileLevel.profile != iIntValue && (codecProfileLevel.level >= iIntValue2 || !z)) {
                        if ("video/hevc".equals(str) && iIntValue == 2) {
                            String str4 = vi50.b;
                            if ("sailfish".equals(str4) || "marlin".equals(str4)) {
                            }
                        }
                    }
                }
                g("codec.profileLevel, " + r670Var.j + ", " + str3);
                return false;
            }
            if (iIntValue == 42) {
                iIntValue = 42;
                codecCapabilities = this.d;
                if (codecCapabilities != null) {
                    codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[0];
                } else {
                    codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[0];
                }
                if (vi50.a <= 23) {
                    if (codecCapabilities != null) {
                        iIntValue3 = 0;
                    } else {
                        iIntValue3 = 0;
                    }
                    if (iIntValue3 >= 180000000) {
                        i = 1024;
                    } else if (iIntValue3 >= 120000000) {
                        i = 512;
                    } else if (iIntValue3 >= 60000000) {
                        i = 256;
                    } else if (iIntValue3 >= 30000000) {
                        i = 128;
                    } else if (iIntValue3 >= 18000000) {
                        i = 64;
                    } else if (iIntValue3 >= 12000000) {
                        i = 32;
                    } else if (iIntValue3 >= 7200000) {
                        i = 16;
                    } else if (iIntValue3 < 3600000) {
                        if (iIntValue3 >= 1800000) {
                            i = 4;
                        } else if (iIntValue3 >= 800000) {
                            i = 2;
                        } else {
                            i = 1;
                        }
                    }
                    MediaCodecInfo.CodecProfileLevel codecProfileLevel5 = new MediaCodecInfo.CodecProfileLevel();
                    codecProfileLevel5.profile = 1;
                    codecProfileLevel5.level = i;
                    codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[]{codecProfileLevel5};
                }
                length = codecProfileLevelArr.length;
                while (i2 < length) {
                    codecProfileLevel = codecProfileLevelArr[i2];
                    if (codecProfileLevel.profile != iIntValue) {
                    }
                }
                g("codec.profileLevel, " + r670Var.j + ", " + str3);
                return false;
            }
        }
        return true;
    }

    public final String toString() {
        return this.a;
    }
}
