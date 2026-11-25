package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.os.Build;
import android.util.Pair;
import android.util.Range;
import androidx.media3.common.a;
import ch.qos.logback.core.net.SyslogConstants;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class kpk {
    public static final zrx m = u2j.J(new he2(3));
    public final String a;
    public final String b;
    public final String c;
    public final MediaCodecInfo.CodecCapabilities d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public int j;
    public int k;
    public float l;

    public kpk(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        str.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = codecCapabilities;
        this.g = z;
        this.e = z4;
        this.f = z5;
        this.h = z6;
        this.i = b4l.m(str2);
        this.l = -3.4028235E38f;
        this.j = -1;
        this.k = -1;
    }

    public static boolean a(MediaCodecInfo.VideoCapabilities videoCapabilities, int i, int i2, double d) {
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        Point point = new Point(va20.g(i, widthAlignment) * widthAlignment, va20.g(i2, heightAlignment) * heightAlignment);
        int i3 = point.x;
        int i4 = point.y;
        if (d == -1.0d || d < 1.0d) {
            return videoCapabilities.isSizeSupported(i3, i4);
        }
        double dFloor = Math.floor(d);
        if (!videoCapabilities.areSizeAndRateSupported(i3, i4, dFloor)) {
            return false;
        }
        Range<Double> achievableFrameRatesFor = videoCapabilities.getAchievableFrameRatesFor(i3, i4);
        return achievableFrameRatesFor == null || dFloor <= ((Double) achievableFrameRatesFor.getUpper()).doubleValue();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0074  */
    public static kpk i(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z, boolean z2, boolean z3) {
        boolean z4;
        boolean zIsFeatureSupported = codecCapabilities.isFeatureSupported("adaptive-playback");
        codecCapabilities.isFeatureSupported("tunneled-playback");
        boolean zIsFeatureSupported2 = codecCapabilities.isFeatureSupported("secure-playback");
        if (Build.VERSION.SDK_INT >= 35 && codecCapabilities.isFeatureSupported("detached-surface")) {
            Integer num = (Integer) m.get();
            if (num != null && num.intValue() <= 202604) {
                String str4 = Build.MANUFACTURER;
                z4 = (str4.equals("Xiaomi") || str4.equals("OPPO") || str4.equals("realme") || str4.equals("motorola") || str4.equals("LENOVO") || str4.equals("Fairphone")) ? false : true;
            }
        }
        return new kpk(str, str2, str3, codecCapabilities, z, z2, z3, zIsFeatureSupported, zIsFeatureSupported2, z4);
    }

    public final ci8 b(a aVar, a aVar2) {
        a aVar3;
        a aVar4;
        int i;
        String str = aVar.p;
        xz4 xz4Var = aVar.H;
        String str2 = aVar2.p;
        xz4 xz4Var2 = aVar2.H;
        int i2 = !Objects.equals(str, str2) ? 8 : 0;
        if (this.i) {
            if (aVar.C != aVar2.C) {
                i2 |= 1024;
            }
            boolean z = (aVar.w == aVar2.w && aVar.x == aVar2.x) ? false : true;
            if (!this.e && z) {
                i2 |= 512;
            }
            if ((!xz4.e(xz4Var) || !xz4.e(xz4Var2)) && !Objects.equals(xz4Var, xz4Var2)) {
                i2 |= 2048;
            }
            HashSet hashSet = iqk.a;
            if (Build.MODEL.startsWith("SM-T230") && "OMX.MARVELL.VIDEO.HW.CODA7542DECODER".equals(this.a) && !aVar.b(aVar2)) {
                i2 |= 2;
            }
            int i3 = aVar.z;
            if (i3 != -1 && (i = aVar.A) != -1 && i3 == aVar2.z && i == aVar2.A && z) {
                i2 |= 2;
            }
            if (i2 == 0 && Objects.equals(aVar2.p, "video/dolby-vision")) {
                Pair pairB = gs4.b(aVar);
                Pair pairB2 = gs4.b(aVar2);
                if (pairB == null || pairB2 == null || !((Integer) pairB.first).equals(pairB2.first)) {
                    i2 |= 2;
                }
            }
            if (i2 == 0) {
                return new ci8(this.a, aVar, aVar2, aVar.b(aVar2) ? 3 : 2, 0);
            }
            aVar3 = aVar;
            aVar4 = aVar2;
        } else {
            aVar3 = aVar;
            aVar4 = aVar2;
            if (aVar3.J != aVar4.J) {
                i2 |= 4096;
            }
            if (aVar3.L != aVar4.L) {
                i2 |= 8192;
            }
            if (aVar3.M != aVar4.M) {
                i2 |= 16384;
            }
            String str3 = this.b;
            if (i2 == 0 && (str3.equals("audio/mp4a-latm") || str3.equals("audio/ac4"))) {
                Pair pairB3 = gs4.b(aVar3);
                Pair pairB4 = gs4.b(aVar4);
                if (pairB3 != null && pairB4 != null) {
                    int iIntValue = ((Integer) pairB3.first).intValue();
                    int iIntValue2 = ((Integer) pairB4.first).intValue();
                    if (iIntValue == 42 && iIntValue2 == 42) {
                        return new ci8(this.a, aVar3, aVar4, 3, 0);
                    }
                    if (str3.equals("audio/ac4") && pairB3.equals(pairB4)) {
                        return new ci8(this.a, aVar3, aVar4, 3, 0);
                    }
                }
            }
            if (i2 == 0 && (str3.equals("audio/eac3-joc") || str3.equals("audio/eac3"))) {
                return new ci8(this.a, aVar3, aVar4, 3, 0);
            }
            if (!aVar3.b(aVar4)) {
                i2 |= 32;
            }
            if ("audio/opus".equals(str3)) {
                i2 |= 2;
            }
            if (i2 == 0) {
                return new ci8(this.a, aVar3, aVar4, 1, 0);
            }
        }
        return new ci8(this.a, aVar3, aVar4, 0, i2);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x004e  */
    /* JADX WARN: Code duplicated, block: B:19:0x0053 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0054  */
    /* JADX WARN: Code duplicated, block: B:22:0x006b  */
    /* JADX WARN: Code duplicated, block: B:25:0x0076  */
    /* JADX WARN: Code duplicated, block: B:28:0x007f  */
    /* JADX WARN: Code duplicated, block: B:29:0x0081  */
    /* JADX WARN: Code duplicated, block: B:32:0x0088  */
    /* JADX WARN: Code duplicated, block: B:33:0x008a  */
    /* JADX WARN: Code duplicated, block: B:36:0x0093  */
    /* JADX WARN: Code duplicated, block: B:39:0x0098  */
    /* JADX WARN: Code duplicated, block: B:40:0x009b  */
    /* JADX WARN: Code duplicated, block: B:48:0x00af  */
    /* JADX WARN: Code duplicated, block: B:50:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:53:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:57:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:58:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:61:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:64:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:69:0x010f  */
    /* JADX WARN: Code duplicated, block: B:71:0x0115  */
    /* JADX WARN: Code duplicated, block: B:90:0x0139 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:20:0x0054, please report this as an issue */
    public final boolean c(Context context, a aVar, boolean z) {
        boolean z2;
        int i;
        int i2;
        boolean zEquals;
        String str;
        MediaCodecInfo.CodecCapabilities codecCapabilities;
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        int length;
        int i3;
        MediaCodecInfo.CodecProfileLevel codecProfileLevel;
        MediaCodecInfo.AudioCapabilities audioCapabilities;
        int maxInputChannelCount;
        int i4;
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr2;
        fs4 fs4VarD = gs4.d(aVar);
        String str2 = aVar.p;
        String str3 = this.c;
        if (str2 != null && str2.equals("video/mv-hevc")) {
            String strN = b4l.n(str3);
            if (!strN.equals("video/mv-hevc")) {
                if (strN.equals("video/hevc")) {
                    HashMap map = rpk.a;
                    String strC = kf60.C(aVar.s);
                    if (strC == null) {
                        fs4VarD = null;
                    } else {
                        String strTrim = strC.trim();
                        String str4 = va20.a;
                        fs4VarD = gs4.c(strC, strTrim.split("\\.", -1), aVar.H);
                    }
                }
                if (fs4VarD != null) {
                    z2 = fs4VarD.c;
                    if (!z2) {
                        return false;
                    }
                    ln1.F(z2);
                    i = fs4VarD.a;
                    ln1.F(z2);
                    i2 = fs4VarD.b;
                    zEquals = "video/dolby-vision".equals(str2);
                    str = this.b;
                    if (zEquals) {
                        str.getClass();
                        switch (str) {
                            case "video/av01":
                            case "video/hevc":
                                i2 = 0;
                                i = 2;
                                break;
                            case "video/avc":
                                i = 8;
                                i2 = 0;
                                break;
                        }
                    }
                    if (this.i) {
                        codecCapabilities = this.d;
                        codecProfileLevelArr = codecCapabilities.profileLevels;
                        if (codecProfileLevelArr == null) {
                            codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[0];
                        }
                        if (str.equals("audio/ac4")) {
                            audioCapabilities = codecCapabilities.getAudioCapabilities();
                            if (audioCapabilities != null) {
                                maxInputChannelCount = audioCapabilities.getMaxInputChannelCount();
                            } else {
                                maxInputChannelCount = 2;
                            }
                            if (maxInputChannelCount > 18) {
                            }
                            if (context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
                                codecProfileLevelArr2 = new MediaCodecInfo.CodecProfileLevel[]{rpk.b(1026, i4)};
                            } else {
                                codecProfileLevelArr2 = new MediaCodecInfo.CodecProfileLevel[]{rpk.b(257, i4), rpk.b(513, i4), rpk.b(SyslogConstants.SYSLOG_PORT, i4), rpk.b(1026, i4), rpk.b(1028, i4)};
                            }
                            codecProfileLevelArr = codecProfileLevelArr2;
                        }
                        length = codecProfileLevelArr.length;
                        for (i3 = 0; i3 < length; i3++) {
                            codecProfileLevel = codecProfileLevelArr[i3];
                            if (codecProfileLevel.profile != i) {
                            }
                        }
                        h("codec.profileLevel, " + aVar.l + ", " + str3);
                        return false;
                    }
                    codecCapabilities = this.d;
                    codecProfileLevelArr = codecCapabilities.profileLevels;
                    if (codecProfileLevelArr == null) {
                        codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[0];
                    }
                    if (str.equals("audio/ac4")) {
                        audioCapabilities = codecCapabilities.getAudioCapabilities();
                        if (audioCapabilities != null) {
                            maxInputChannelCount = audioCapabilities.getMaxInputChannelCount();
                        } else {
                            maxInputChannelCount = 2;
                        }
                        if (maxInputChannelCount > 18) {
                        }
                        if (context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
                            codecProfileLevelArr2 = new MediaCodecInfo.CodecProfileLevel[]{rpk.b(1026, i4)};
                        } else {
                            codecProfileLevelArr2 = new MediaCodecInfo.CodecProfileLevel[]{rpk.b(257, i4), rpk.b(513, i4), rpk.b(SyslogConstants.SYSLOG_PORT, i4), rpk.b(1026, i4), rpk.b(1028, i4)};
                        }
                        codecProfileLevelArr = codecProfileLevelArr2;
                    }
                    length = codecProfileLevelArr.length;
                    while (i3 < length) {
                        codecProfileLevel = codecProfileLevelArr[i3];
                        if (codecProfileLevel.profile != i) {
                        }
                    }
                    h("codec.profileLevel, " + aVar.l + ", " + str3);
                    return false;
                }
            }
        } else if (fs4VarD != null) {
            z2 = fs4VarD.c;
            if (!z2) {
                return false;
            }
            ln1.F(z2);
            i = fs4VarD.a;
            ln1.F(z2);
            i2 = fs4VarD.b;
            zEquals = "video/dolby-vision".equals(str2);
            str = this.b;
            if (zEquals) {
                str.getClass();
                switch (str) {
                    case -1662735862:
                        if (str.equals("video/av01")) {
                        }
                        break;
                    case -1662541442:
                        if (str.equals("video/hevc")) {
                        }
                        break;
                    case 1331836730:
                        if (str.equals("video/avc")) {
                        }
                        break;
                }
                /*  JADX ERROR: Method code generation error
                    java.lang.NullPointerException: Switch insn not found in header
                    	at java.base/java.util.Objects.requireNonNull(Objects.java:246)
                    	at jadx.core.codegen.RegionGen.makeSwitch(RegionGen.java:246)
                    	at jadx.core.dex.regions.SwitchRegion.generate(SwitchRegion.java:90)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                    	at jadx.core.codegen.RegionGen.connectElseIf(RegionGen.java:157)
                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:136)
                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                    	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                    	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(ReferencePipeline.java:285)
                    	at java.base/java.util.stream.AbstractPipeline.copyInto(AbstractPipeline.java:571)
                    	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(AbstractPipeline.java:560)
                    	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(ForEachOps.java:151)
                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(ForEachOps.java:174)
                    	at java.base/java.util.stream.AbstractPipeline.evaluate(AbstractPipeline.java:265)
                    	at java.base/java.util.stream.ReferencePipeline.forEach(ReferencePipeline.java:636)
                    	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
                    	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
                    	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
                    	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
                    	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
                    	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
                    	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
                    	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
                    	at jadx.core.ProcessClass.process(ProcessClass.java:89)
                    	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
                    	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:414)
                    	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:402)
                    	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:352)
                    */
                /*
                    Method dump skipped, instruction units count: 368
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: defpackage.kpk.c(android.content.Context, androidx.media3.common.a, boolean):boolean");
            }

            public final boolean d(a aVar) {
                return (Objects.equals(aVar.p, "audio/flac") && aVar.M == 22 && Build.VERSION.SDK_INT < 34 && this.a.equals("c2.android.flac.decoder")) ? false : true;
            }

            public final boolean e(Context context, a aVar) {
                int i;
                int i2;
                String str = aVar.p;
                String str2 = this.b;
                if ((!str2.equals(str) && !str2.equals(rpk.c(aVar))) || !c(context, aVar, true) || !d(aVar)) {
                    return false;
                }
                if (this.i) {
                    int i3 = aVar.w;
                    if (i3 > 0 && (i2 = aVar.x) > 0) {
                        return g(aVar.B, i3, i2);
                    }
                } else {
                    int i4 = aVar.L;
                    MediaCodecInfo.CodecCapabilities codecCapabilities = this.d;
                    if (i4 != -1) {
                        MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
                        if (audioCapabilities == null) {
                            h("sampleRate.aCaps");
                            return false;
                        }
                        if (!audioCapabilities.isSampleRateSupported(i4)) {
                            h("sampleRate.support, " + i4);
                            return false;
                        }
                    }
                    int i5 = aVar.J;
                    if (i5 != -1) {
                        MediaCodecInfo.AudioCapabilities audioCapabilities2 = codecCapabilities.getAudioCapabilities();
                        if (audioCapabilities2 == null) {
                            h("channelCount.aCaps");
                            return false;
                        }
                        int maxInputChannelCount = audioCapabilities2.getMaxInputChannelCount();
                        if (maxInputChannelCount <= 1 && maxInputChannelCount <= 0 && !"audio/mpeg".equals(str2) && !"audio/3gpp".equals(str2) && !"audio/amr-wb".equals(str2) && !"audio/mp4a-latm".equals(str2) && !"audio/vorbis".equals(str2) && !"audio/opus".equals(str2) && !"audio/raw".equals(str2) && !"audio/flac".equals(str2) && !"audio/g711-alaw".equals(str2) && !"audio/g711-mlaw".equals(str2) && !"audio/gsm".equals(str2)) {
                            if ("audio/ac3".equals(str2)) {
                                i = 6;
                            } else {
                                i = "audio/eac3".equals(str2) ? 16 : 30;
                            }
                            StringBuilder sbS = u.s(maxInputChannelCount, "AssumedMaxChannelAdjustment: ", this.a, ", [", " to ");
                            sbS.append(i);
                            sbS.append("]");
                            sm30.I("MediaCodecInfo", sbS.toString());
                            maxInputChannelCount = i;
                        }
                        if (maxInputChannelCount < i5) {
                            h("channelCount.support, " + i5);
                            return false;
                        }
                    }
                }
                return true;
            }

            public final boolean f(a aVar) {
                boolean z;
                if (this.i) {
                    return this.e;
                }
                fs4 fs4VarD = gs4.d(aVar);
                if (fs4VarD == null || !(z = fs4VarD.c)) {
                    return false;
                }
                ln1.F(z);
                return fs4VarD.a == 42;
            }

            /* JADX WARN: Code duplicated, block: B:24:0x004b A[DONT_INVERT] */
            /* JADX WARN: Code duplicated, block: B:25:0x004d  */
            public final boolean g(double d, int i, int i2) {
                String str;
                Boolean bool;
                MediaCodecInfo.VideoCapabilities videoCapabilities = this.d.getVideoCapabilities();
                if (videoCapabilities == null) {
                    h("sizeAndRate.vCaps");
                    return false;
                }
                int i3 = Build.VERSION.SDK_INT;
                if (i3 >= 29) {
                    int I = (i3 < 29 || ((bool = c8j.a) != null && bool.booleanValue())) ? 0 : j61.I(videoCapabilities, i, i2, d);
                    if (I != 2) {
                        if (I == 1) {
                            StringBuilder sbS = d6e.s(i, i2, "sizeAndRate.cover, ", "x", "@");
                            sbS.append(d);
                            h(sbS.toString());
                            return false;
                        }
                        if (!a(videoCapabilities, i, i2, d)) {
                            if (i < i2) {
                                HashSet hashSet = iqk.a;
                                str = this.a;
                                if ("OMX.MTK.VIDEO.DECODER.HEVC".equals(str)) {
                                    StringBuilder sbS2 = d6e.s(i, i2, "sizeAndRate.rotated, ", "x", "@");
                                    sbS2.append(d);
                                    StringBuilder sbW = rr4.w("AssumedSupport [", sbS2.toString(), "] [", str, ", ");
                                    sbW.append(this.b);
                                    sbW.append("] [");
                                    sbW.append(va20.a);
                                    sbW.append("]");
                                    sm30.s("MediaCodecInfo", sbW.toString());
                                    return true;
                                }
                                StringBuilder sbS3 = d6e.s(i, i2, "sizeAndRate.rotated, ", "x", "@");
                                sbS3.append(d);
                                StringBuilder sbW2 = rr4.w("AssumedSupport [", sbS3.toString(), "] [", str, ", ");
                                sbW2.append(this.b);
                                sbW2.append("] [");
                                sbW2.append(va20.a);
                                sbW2.append("]");
                                sm30.s("MediaCodecInfo", sbW2.toString());
                                return true;
                            }
                            StringBuilder sbS4 = d6e.s(i, i2, "sizeAndRate.support, ", "x", "@");
                            sbS4.append(d);
                            h(sbS4.toString());
                            return false;
                        }
                    }
                } else if (!a(videoCapabilities, i, i2, d)) {
                    if (i < i2) {
                        HashSet hashSet2 = iqk.a;
                        str = this.a;
                        if (("OMX.MTK.VIDEO.DECODER.HEVC".equals(str) || !"mcv5a".equals(Build.DEVICE)) && a(videoCapabilities, i2, i, d)) {
                            StringBuilder sbS5 = d6e.s(i, i2, "sizeAndRate.rotated, ", "x", "@");
                            sbS5.append(d);
                            StringBuilder sbW3 = rr4.w("AssumedSupport [", sbS5.toString(), "] [", str, ", ");
                            sbW3.append(this.b);
                            sbW3.append("] [");
                            sbW3.append(va20.a);
                            sbW3.append("]");
                            sm30.s("MediaCodecInfo", sbW3.toString());
                            return true;
                        }
                    }
                    StringBuilder sbS6 = d6e.s(i, i2, "sizeAndRate.support, ", "x", "@");
                    sbS6.append(d);
                    h(sbS6.toString());
                    return false;
                }
                return true;
            }

            public final void h(String str) {
                StringBuilder sbU = u.u("NoSupport [", str, "] [");
                sbU.append(this.a);
                sbU.append(", ");
                sbU.append(this.b);
                sbU.append("] [");
                sbU.append(va20.a);
                sbU.append("]");
                sm30.s("MediaCodecInfo", sbU.toString());
            }

            public final String toString() {
                return this.a;
            }
        }
