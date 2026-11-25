package defpackage;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.ParserException;
import androidx.media3.common.a;
import io.ktor.sse.ServerSentEventKt;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class awf implements gpp {
    public final yvf b;
    public final uvf c;
    public static final Pattern d = Pattern.compile("AVERAGE-BANDWIDTH=(\\d+)\\b");
    public static final Pattern e = Pattern.compile("VIDEO=\"((?:.|\f)+?)\"");
    public static final Pattern f = Pattern.compile("AUDIO=\"((?:.|\f)+?)\"");
    public static final Pattern g = Pattern.compile("SUBTITLES=\"((?:.|\f)+?)\"");
    public static final Pattern h = Pattern.compile("CLOSED-CAPTIONS=\"((?:.|\f)+?)\"");
    public static final Pattern i = Pattern.compile("[^-]BANDWIDTH=(\\d+)\\b");
    public static final Pattern j = Pattern.compile("CHANNELS=\"((?:.|\f)+?)\"");
    public static final Pattern k = Pattern.compile("SAMPLE-RATE=(\\d+)\\b");
    public static final Pattern l = Pattern.compile("VIDEO-RANGE=(SDR|PQ|HLG)");
    public static final Pattern m = Pattern.compile("CODECS=\"((?:.|\f)+?)\"");
    public static final Pattern n = Pattern.compile("SUPPLEMENTAL-CODECS=\"((?:.|\f)+?)\"");
    public static final Pattern o = Pattern.compile("RESOLUTION=(\\d+x\\d+)");
    public static final Pattern p = Pattern.compile("FRAME-RATE=([\\d\\.]+)\\b");
    public static final Pattern q = Pattern.compile("SCORE=([\\d\\.]+)\\b");
    public static final Pattern r = Pattern.compile("SERVER-URI=\"((?:.|\f)+?)\"");
    public static final Pattern s = Pattern.compile("PATHWAY-ID=\"((?:.|\f)+?)\"");
    public static final Pattern t = Pattern.compile("STABLE-VARIANT-ID=\"((?:.|\f)+?)\"");
    public static final Pattern u = Pattern.compile("STABLE-RENDITION-ID=\"((?:.|\f)+?)\"");
    public static final Pattern v = Pattern.compile("#EXT-X-TARGETDURATION:(\\d+)\\b");
    public static final Pattern w = Pattern.compile("DURATION=([\\d\\.]+)\\b");
    public static final Pattern x = Pattern.compile("[:,]DURATION=([\\d\\.]+)\\b");
    public static final Pattern y = Pattern.compile("PART-TARGET=([\\d\\.]+)\\b");
    public static final Pattern z = Pattern.compile("#EXT-X-VERSION:(\\d+)\\b");
    public static final Pattern A = Pattern.compile("#EXT-X-PLAYLIST-TYPE:(.+)\\b");
    public static final Pattern B = Pattern.compile("CAN-SKIP-UNTIL=([\\d\\.]+)\\b");
    public static final Pattern C = a("CAN-SKIP-DATERANGES");
    public static final Pattern D = Pattern.compile("SKIPPED-SEGMENTS=(\\d+)\\b");
    public static final Pattern E = Pattern.compile("[:|,]HOLD-BACK=([\\d\\.]+)\\b");
    public static final Pattern F = Pattern.compile("PART-HOLD-BACK=([\\d\\.]+)\\b");
    public static final Pattern G = a("CAN-BLOCK-RELOAD");
    public static final Pattern H = Pattern.compile("#EXT-X-MEDIA-SEQUENCE:(\\d+)\\b");
    public static final Pattern I = Pattern.compile("#EXTINF:([\\d\\.]+)\\b");
    public static final Pattern J = Pattern.compile("#EXTINF:[\\d\\.]+\\b,(.+)");
    public static final Pattern K = Pattern.compile("LAST-MSN=(\\d+)\\b");
    public static final Pattern L = Pattern.compile("LAST-PART=(\\d+)\\b");
    public static final Pattern M = Pattern.compile("TIME-OFFSET=(-?[\\d\\.]+)\\b");
    public static final Pattern N = Pattern.compile("#EXT-X-BYTERANGE:(\\d+(?:@\\d+)?)\\b");
    public static final Pattern O = Pattern.compile("BYTERANGE=\"(\\d+(?:@\\d+)?)\\b\"");
    public static final Pattern P = Pattern.compile("BYTERANGE-START=(\\d+)\\b");
    public static final Pattern Q = Pattern.compile("BYTERANGE-LENGTH=(\\d+)\\b");
    public static final Pattern R = Pattern.compile("METHOD=(NONE|AES-128|SAMPLE-AES|SAMPLE-AES-CENC|SAMPLE-AES-CTR)\\s*(?:,|$)");
    public static final Pattern S = Pattern.compile("KEYFORMAT=\"((?:.|\f)+?)\"");
    public static final Pattern T = Pattern.compile("KEYFORMATVERSIONS=\"((?:.|\f)+?)\"");
    public static final Pattern U = Pattern.compile("URI=\"((?:.|\f)+?)\"");
    public static final Pattern V = Pattern.compile("IV=([^,.*]+)");
    public static final Pattern W = Pattern.compile("TYPE=(AUDIO|VIDEO|SUBTITLES|CLOSED-CAPTIONS)");
    public static final Pattern X = Pattern.compile("TYPE=(PART|MAP)");
    public static final Pattern Y = Pattern.compile("LANGUAGE=\"((?:.|\f)+?)\"");
    public static final Pattern Z = Pattern.compile("NAME=\"((?:.|\f)+?)\"");
    public static final Pattern i1 = Pattern.compile("QUERYPARAM=\"((?:.|\f)+?)\"");
    public static final Pattern y1 = Pattern.compile("GROUP-ID=\"((?:.|\f)+?)\"");
    public static final Pattern z1 = Pattern.compile("CHARACTERISTICS=\"((?:.|\f)+?)\"");
    public static final Pattern A1 = Pattern.compile("INSTREAM-ID=\"((?:CC|SERVICE)\\d+)\"");
    public static final Pattern B1 = a("AUTOSELECT");
    public static final Pattern C1 = a("DEFAULT");
    public static final Pattern D1 = a("FORCED");
    public static final Pattern E1 = a("INDEPENDENT");
    public static final Pattern F1 = a("GAP");
    public static final Pattern G1 = a("PRECISE");
    public static final Pattern H1 = Pattern.compile("VALUE=\"((?:.|\f)+?)\"");
    public static final Pattern I1 = Pattern.compile("IMPORT=\"((?:.|\f)+?)\"");
    public static final Pattern J1 = Pattern.compile("[:,]ID=\"((?:.|\f)+?)\"");
    public static final Pattern K1 = Pattern.compile("CLASS=\"((?:.|\f)+?)\"");
    public static final Pattern L1 = Pattern.compile("START-DATE=\"((?:.|\f)+?)\"");
    public static final Pattern M1 = Pattern.compile("CUE=\"((?:.|\f)+?)\"");
    public static final Pattern N1 = Pattern.compile("END-DATE=\"((?:.|\f)+?)\"");
    public static final Pattern O1 = Pattern.compile("PLANNED-DURATION=([\\d\\.]+)\\b");
    public static final Pattern P1 = a("END-ON-NEXT");
    public static final Pattern Q1 = Pattern.compile("X-ASSET-URI=\"((?:.|\f)+?)\"");
    public static final Pattern R1 = Pattern.compile("X-ASSET-LIST=\"((?:.|\f)+?)\"");
    public static final Pattern S1 = Pattern.compile("X-RESUME-OFFSET=(-?[\\d\\.]+)\\b");
    public static final Pattern T1 = Pattern.compile("X-PLAYOUT-LIMIT=([\\d\\.]+)\\b");
    public static final Pattern U1 = Pattern.compile("X-SNAP=\"((?:.|\f)+?)\"");
    public static final Pattern V1 = Pattern.compile("X-RESTRICT=\"((?:.|\f)+?)\"");
    public static final Pattern W1 = Pattern.compile("X-CONTENT-MAY-VARY=\"((?:.|\f)+?)\"");
    public static final Pattern X1 = Pattern.compile("X-TIMELINE-OCCUPIES=\"((?:.|\f)+?)\"");
    public static final Pattern Y1 = Pattern.compile("X-TIMELINE-STYLE=\"((?:.|\f)+?)\"");
    public static final Pattern Z1 = Pattern.compile("X-SKIP-CONTROL-OFFSET=([\\d\\.]+)\\b");
    public static final Pattern a2 = Pattern.compile("X-SKIP-CONTROL-DURATION=([\\d\\.]+)\\b");
    public static final Pattern b2 = Pattern.compile("X-SKIP-CONTROL-LABEL-ID=\"((?:.|\f)+?)\"");
    public static final Pattern c2 = Pattern.compile("\\{\\$([a-zA-Z0-9\\-_]+)\\}");
    public static final Pattern d2 = Pattern.compile("\\b(X-[A-Z0-9-]+)=");

    public awf(yvf yvfVar, uvf uvfVar) {
        this.b = yvfVar;
        this.c = uvfVar;
    }

    public static Pattern a(String str) {
        return Pattern.compile(str.concat("=(NO|YES)"));
    }

    public static DrmInitData b(String str, DrmInitData.SchemeData[] schemeDataArr) {
        DrmInitData.SchemeData[] schemeDataArr2 = new DrmInitData.SchemeData[schemeDataArr.length];
        for (int i2 = 0; i2 < schemeDataArr.length; i2++) {
            DrmInitData.SchemeData schemeData = schemeDataArr[i2];
            schemeDataArr2[i2] = new DrmInitData.SchemeData(schemeData.c, schemeData.d, schemeData.e, null);
        }
        return new DrmInitData(str, true, schemeDataArr2);
    }

    public static DrmInitData.SchemeData c(String str, String str2, HashMap map, c3e c3eVar) throws ParserException {
        String strK = k(str, T, "1", map, c3eVar);
        boolean zEquals = "urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed".equals(str2);
        Pattern pattern = U;
        if (zEquals) {
            String strL = l(str, pattern, map, c3eVar);
            return new DrmInitData.SchemeData(gs3.d, null, "video/mp4", Base64.decode(strL.substring(strL.indexOf(44)), 0));
        }
        if ("com.widevine".equals(str2)) {
            UUID uuid = gs3.d;
            String str3 = va20.a;
            return new DrmInitData.SchemeData(uuid, null, "hls", str.getBytes(StandardCharsets.UTF_8));
        }
        if (!"com.microsoft.playready".equals(str2) || !"1".equals(strK)) {
            return null;
        }
        String strL2 = l(str, pattern, map, c3eVar);
        byte[] bArrDecode = Base64.decode(strL2.substring(strL2.indexOf(44)), 0);
        UUID uuid2 = gs3.e;
        int length = (bArrDecode != null ? bArrDecode.length : 0) + 32;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length);
        byteBufferAllocate.putInt(length);
        byteBufferAllocate.putInt(1886614376);
        byteBufferAllocate.putInt(0);
        byteBufferAllocate.putLong(uuid2.getMostSignificantBits());
        byteBufferAllocate.putLong(uuid2.getLeastSignificantBits());
        if (bArrDecode == null || bArrDecode.length == 0) {
            byteBufferAllocate.putInt(0);
        } else {
            byteBufferAllocate.putInt(bArrDecode.length);
            byteBufferAllocate.put(bArrDecode);
        }
        return new DrmInitData.SchemeData(uuid2, null, "video/mp4", byteBufferAllocate.array());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:218:0x06ec  */
    /* JADX WARN: Code duplicated, block: B:221:0x06f1  */
    /* JADX WARN: Code duplicated, block: B:257:0x07fa  */
    /* JADX WARN: Code duplicated, block: B:288:0x08c5 A[PHI: r38
  0x08c5: PHI (r38v42 int) = (r38v38 int), (r38v39 int), (r38v40 int), (r38v43 int) binds: [B:298:0x08ea, B:294:0x08dd, B:290:0x08cf, B:287:0x08c3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:357:0x0a13  */
    /* JADX WARN: Code duplicated, block: B:366:0x0a2f  */
    /* JADX WARN: Code duplicated, block: B:380:0x0a8f  */
    /* JADX WARN: Code duplicated, block: B:623:0x0ebe  */
    /* JADX WARN: Code duplicated, block: B:624:0x0ec1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:625:0x0ec3  */
    /* JADX WARN: Code duplicated, block: B:626:0x0ec6  */
    /* JADX WARN: Code duplicated, block: B:629:0x0ede  */
    /* JADX WARN: Code duplicated, block: B:630:0x0ee1  */
    /* JADX WARN: Code duplicated, block: B:642:0x0f23  */
    /* JADX WARN: Code duplicated, block: B:645:0x0f2c  */
    /* JADX WARN: Code duplicated, block: B:647:0x0f3f  */
    /* JADX WARN: Code duplicated, block: B:650:0x0f57  */
    /* JADX WARN: Code duplicated, block: B:704:0x10d0  */
    /* JADX WARN: Code duplicated, block: B:755:0x0ebc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:763:0x0e8b A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public static uvf e(yvf yvfVar, uvf uvfVar, vge vgeVar, Uri uri, c3e c3eVar) throws IOException {
        Uri uri2;
        ovf ovfVar;
        ArrayList arrayList;
        String str;
        int i2;
        String str2;
        int i3;
        pvf pvfVar;
        String str3;
        ArrayList arrayList2;
        String str4;
        ArrayList arrayList3;
        LinkedHashMap linkedHashMap;
        String str5;
        DrmInitData drmInitData;
        DrmInitData drmInitDataB;
        int i4;
        String str6;
        ArrayList arrayList4;
        ArrayList arrayList5;
        String hexString;
        String strM;
        rvf rvfVar;
        long j2;
        String str7;
        int i5;
        DrmInitData drmInitData2;
        rvf rvfVar2;
        long j3;
        String str8;
        ArrayList arrayList6;
        ArrayList arrayList7;
        ArrayList arrayList8;
        int i6;
        byte b;
        String str9;
        long j4;
        DrmInitData drmInitData3;
        DrmInitData drmInitDataB2;
        yvfVar = yvfVar;
        uvf uvfVar2 = uvfVar;
        c3e c3eVar2 = c3eVar;
        String string = uri.toString();
        boolean z2 = yvfVar.c;
        rvf rvfVar3 = uvfVar2 != null ? uvfVar2.x : null;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        ArrayList arrayList9 = new ArrayList();
        ArrayList arrayList10 = new ArrayList();
        ArrayList arrayList11 = new ArrayList();
        ArrayList arrayList12 = new ArrayList();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        tvf tvfVar = new tvf(-9223372036854775807L, false, -9223372036854775807L, -9223372036854775807L, false);
        TreeMap treeMap = new TreeMap();
        String str10 = "";
        int i7 = 0;
        String strK = "";
        rvf rvfVar4 = rvfVar3;
        long j5 = -1;
        boolean z3 = z2;
        long j6 = -9223372036854775807L;
        long j7 = -9223372036854775807L;
        long j8 = -9223372036854775807L;
        long j9 = 0;
        long j10 = 0;
        long jQ = 0;
        long j11 = 0;
        long j12 = 0;
        long j13 = 0;
        long jLongValue = 0;
        long j14 = 0;
        int i8 = 0;
        int i9 = 0;
        boolean z4 = false;
        boolean zG = false;
        boolean z5 = false;
        int i10 = 0;
        int i11 = 0;
        boolean z6 = false;
        int i12 = 1;
        DrmInitData drmInitDataB3 = null;
        DrmInitData drmInitData4 = null;
        String strL = null;
        String strK2 = null;
        pvf pvfVar2 = null;
        String str11 = null;
        while (true) {
            i8 = i8;
            String str12 = "POINT";
            tvfVar = tvfVar;
            if (!vgeVar.A()) {
                ArrayList arrayList13 = arrayList9;
                ArrayList arrayList14 = arrayList10;
                ArrayList arrayList15 = arrayList11;
                ArrayList arrayList16 = arrayList12;
                LinkedHashMap linkedHashMap3 = linkedHashMap2;
                pvf pvfVar3 = pvfVar2;
                HashMap map3 = new HashMap();
                int i13 = i7;
                while (i13 < arrayList15.size()) {
                    ArrayList arrayList17 = arrayList15;
                    qvf qvfVar = (qvf) arrayList17.get(i13);
                    long size = qvfVar.b;
                    if (size == -1) {
                        size = (j9 + ((long) arrayList13.size())) - (arrayList14.isEmpty() ? 1L : 0L);
                    }
                    int size2 = qvfVar.c;
                    if (size2 == -1 && j6 != -9223372036854775807L) {
                        size2 = (arrayList14.isEmpty() ? ((rvf) si3.C(arrayList13)).n : arrayList14).size() - 1;
                    }
                    Uri uri3 = qvfVar.a;
                    map3.put(uri3, new qvf(uri3, size, size2));
                    i13++;
                    arrayList15 = arrayList17;
                }
                if (pvfVar3 != null) {
                    arrayList14.add(pvfVar3);
                }
                ArrayList arrayList18 = new ArrayList();
                Iterator it = linkedHashMap3.values().iterator();
                while (it.hasNext()) {
                    nvf nvfVar = (nvf) it.next();
                    Uri uri4 = nvfVar.d;
                    if ((uri4 != null || (uri2 = nvfVar.c) == null) && (uri4 == null || (uri2 = nvfVar.c) != null)) {
                        ovfVar = null;
                    } else {
                        Uri uri5 = uri2;
                        long j15 = nvfVar.e;
                        if (j15 != -9223372036854775807L) {
                            String str13 = nvfVar.a;
                            long j16 = nvfVar.f;
                            long j17 = nvfVar.g;
                            long j18 = nvfVar.h;
                            ArrayList arrayList19 = nvfVar.i;
                            boolean z7 = nvfVar.j;
                            long j19 = nvfVar.k;
                            long j20 = nvfVar.l;
                            ArrayList arrayList20 = nvfVar.m;
                            ArrayList arrayList21 = nvfVar.n;
                            ArrayList arrayList22 = new ArrayList(nvfVar.b.values());
                            Boolean bool = nvfVar.o;
                            boolean z8 = bool == null || bool.booleanValue();
                            String str14 = nvfVar.p;
                            String str15 = str14 != null ? str14 : "POINT";
                            String str16 = nvfVar.q;
                            ovfVar = new ovf(str13, uri5, uri4, j15, j16, j17, j18, arrayList19, z7, j19, j20, arrayList20, arrayList21, arrayList22, z8, str15, str16 != null ? str16 : "HIGHLIGHT", nvfVar.r, nvfVar.s, nvfVar.t);
                        } else {
                            ovfVar = null;
                        }
                    }
                    if (ovfVar != null) {
                        arrayList18.add(ovfVar);
                    }
                    it = it;
                    map3 = map3;
                    arrayList13 = arrayList13;
                }
                HashMap map4 = map3;
                ArrayList arrayList23 = arrayList13;
                if (jQ == 0 && uvfVar != null && uvfVar.p) {
                    jQ = uvfVar.h;
                }
                return new uvf(i11, uri.toString(), arrayList16, j7, zG, jQ, z4, i9, j9, i12, j8, j6, z3, z5, jQ != 0, drmInitDataB3, arrayList23, arrayList14, tvfVar, map4, arrayList18, rvfVar4);
            }
            String strE = vgeVar.E();
            map2 = map2;
            if (strE.startsWith("#EXT")) {
                arrayList12.add(strE);
            }
            if (strE.startsWith("#EXT-X-PLAYLIST-TYPE")) {
                String strL2 = l(strE, A, map, c3eVar2);
                if ("VOD".equals(strL2)) {
                    i11 = 1;
                } else if ("EVENT".equals(strL2)) {
                    i11 = 2;
                }
            } else if (strE.equals("#EXT-X-I-FRAMES-ONLY")) {
                i8 = i8;
                tvfVar = tvfVar;
                map2 = map2;
                z6 = true;
            } else {
                if (strE.startsWith("#EXT-X-START")) {
                    arrayList = arrayList12;
                    linkedHashMap2 = linkedHashMap2;
                    long j21 = (long) (Double.parseDouble(l(strE, M, Collections.EMPTY_MAP, c3eVar2)) * 1000000.0d);
                    zG = g(strE, G1, c3eVar2);
                    j7 = j21;
                } else {
                    arrayList = arrayList12;
                    linkedHashMap2 = linkedHashMap2;
                    if (strE.startsWith("#EXT-X-SERVER-CONTROL")) {
                        double dH = h(strE, B, -9.223372036854776E18d, c3eVar2);
                        long j22 = dH == -9.223372036854776E18d ? -9223372036854775807L : (long) (dH * 1000000.0d);
                        boolean zG2 = g(strE, C, c3eVar2);
                        double dH2 = h(strE, E, -9.223372036854776E18d, c3eVar2);
                        long j23 = dH2 == -9.223372036854776E18d ? -9223372036854775807L : (long) (dH2 * 1000000.0d);
                        double dH3 = h(strE, F, -9.223372036854776E18d, c3eVar2);
                        arrayList12 = arrayList;
                        i8 = i8;
                        map2 = map2;
                        linkedHashMap2 = linkedHashMap2;
                        tvfVar = new tvf(j22, zG2, j23, dH3 == -9.223372036854776E18d ? -9223372036854775807L : (long) (dH3 * 1000000.0d), g(strE, G, c3eVar2));
                    } else if (strE.startsWith("#EXT-X-PART-INF")) {
                        j6 = (long) (Double.parseDouble(l(strE, y, Collections.EMPTY_MAP, c3eVar2)) * 1000000.0d);
                    } else {
                        boolean zStartsWith = strE.startsWith("#EXT-X-MAP");
                        Pattern pattern = O;
                        arrayList12 = arrayList;
                        Pattern pattern2 = U;
                        if (zStartsWith) {
                            String strL3 = l(strE, pattern2, map, c3eVar2);
                            String strK3 = k(strE, pattern, null, map, c3eVar2);
                            if (strK3 != null) {
                                String str17 = va20.a;
                                String[] strArrSplit = strK3.split("@", -1);
                                j5 = Long.parseLong(strArrSplit[i7]);
                                if (strArrSplit.length > 1) {
                                    j12 = Long.parseLong(strArrSplit[1]);
                                }
                            }
                            long j24 = j5;
                            long j25 = j24 == -1 ? 0L : j12;
                            if (strL != null && strK2 == null) {
                                throw ParserException.b("The encryption IV attribute must be present when an initialization segment is encrypted with METHOD=AES-128.");
                            }
                            rvf rvfVar5 = new rvf(j25, j24, strL3, strL, strK2);
                            String str18 = strK2;
                            if (j24 != -1) {
                                j25 += j24;
                            }
                            j12 = j25;
                            rvfVar4 = rvfVar5;
                            i8 = i8;
                            j5 = -1;
                            tvfVar = tvfVar;
                            map2 = map2;
                            linkedHashMap2 = linkedHashMap2;
                            arrayList12 = arrayList12;
                            strK2 = str18;
                        } else {
                            String str19 = strK2;
                            ArrayList arrayList24 = arrayList10;
                            ArrayList arrayList25 = arrayList11;
                            if (strE.startsWith("#EXT-X-TARGETDURATION")) {
                                j8 = ((long) Integer.parseInt(l(strE, v, Collections.EMPTY_MAP, c3eVar2))) * 1000000;
                            } else if (strE.startsWith("#EXT-X-MEDIA-SEQUENCE")) {
                                j11 = Long.parseLong(l(strE, H, Collections.EMPTY_MAP, c3eVar2));
                                j9 = j11;
                                tvfVar = tvfVar;
                                map2 = map2;
                                linkedHashMap2 = linkedHashMap2;
                                arrayList12 = arrayList12;
                                strK2 = str19;
                                arrayList11 = arrayList25;
                                arrayList10 = arrayList24;
                            } else if (strE.startsWith("#EXT-X-VERSION")) {
                                i12 = Integer.parseInt(l(strE, z, Collections.EMPTY_MAP, c3eVar2));
                            } else {
                                if (strE.startsWith("#EXT-X-DEFINE")) {
                                    String strK4 = k(strE, Z, null, map, c3eVar2);
                                    String strK5 = k(strE, i1, null, map, c3eVar2);
                                    if (strK4 != null) {
                                        n(strK4, map);
                                        map.put(strK4, l(strE, H1, map, c3eVar2));
                                    } else if (strK5 != null) {
                                        n(strK5, map);
                                        String queryParameter = uri.getQueryParameter(strK5);
                                        if (queryParameter == null) {
                                            throw ParserException.b("QUERYPARAM \"" + strK5 + "\" not found in playlist URI");
                                        }
                                        map.put(strK5, queryParameter);
                                    } else {
                                        String strL4 = l(strE, I1, map, c3eVar2);
                                        n(strL4, map);
                                        String str20 = (String) yvfVar.j.get(strL4);
                                        if (str20 != null) {
                                            map.put(strL4, str20);
                                        }
                                    }
                                    str = strL;
                                    i2 = i8;
                                    str2 = str10;
                                    i3 = i7;
                                    pvfVar = pvfVar2;
                                    str3 = str11;
                                    arrayList2 = arrayList24;
                                    str4 = string;
                                    arrayList3 = arrayList9;
                                    treeMap = treeMap;
                                    linkedHashMap = linkedHashMap2;
                                } else if (strE.startsWith("#EXTINF")) {
                                    jLongValue = new BigDecimal(l(strE, I, Collections.EMPTY_MAP, c3eVar2)).multiply(new BigDecimal(1000000L)).longValue();
                                    strK = k(strE, J, str10, map, c3eVar2);
                                } else if (strE.startsWith("#EXT-X-SKIP")) {
                                    int i14 = Integer.parseInt(l(strE, D, Collections.EMPTY_MAP, c3eVar2));
                                    ln1.F((uvfVar2 == null || !arrayList9.isEmpty()) ? i7 : 1);
                                    String str21 = va20.a;
                                    long j26 = uvfVar2.k;
                                    sfg sfgVar = uvfVar2.r;
                                    int i15 = (int) (j9 - j26);
                                    int i16 = i14 + i15;
                                    if (i15 < 0 || i16 > sfgVar.size()) {
                                        throw new IOException() { // from class: androidx.media3.exoplayer.hls.playlist.HlsPlaylistParser$DeltaUpdateException
                                        };
                                    }
                                    long j27 = j13;
                                    strK2 = str19;
                                    while (i15 < i16) {
                                        rvf rvfVar6 = (rvf) sfgVar.get(i15);
                                        if (j9 != uvfVar2.k) {
                                            int i17 = (uvfVar2.j - i9) + rvfVar6.e;
                                            sfg sfgVar2 = rvfVar6.n;
                                            ArrayList arrayList26 = new ArrayList();
                                            int i18 = i7;
                                            long j28 = j27;
                                            while (i18 < sfgVar2.size()) {
                                                pvf pvfVar4 = (pvf) sfgVar2.get(i18);
                                                arrayList26.add(new pvf(pvfVar4.b, pvfVar4.c, pvfVar4.d, i17, j28, pvfVar4.g, pvfVar4.h, pvfVar4.i, pvfVar4.j, pvfVar4.k, pvfVar4.l, pvfVar4.m, pvfVar4.n));
                                                j28 += pvfVar4.d;
                                                i18++;
                                                str10 = str10;
                                            }
                                            str5 = str10;
                                            rvfVar6 = new rvf(rvfVar6.b, rvfVar6.c, rvfVar6.m, rvfVar6.d, i17, j27, rvfVar6.g, rvfVar6.h, rvfVar6.i, rvfVar6.j, rvfVar6.k, rvfVar6.l, arrayList26);
                                        } else {
                                            str5 = str10;
                                        }
                                        arrayList9.add(rvfVar6);
                                        long j29 = rvfVar6.d;
                                        String str22 = rvfVar6.i;
                                        j27 += j29;
                                        long j30 = rvfVar6.k;
                                        if (j30 != -1) {
                                            j12 = rvfVar6.j + j30;
                                        }
                                        int i19 = rvfVar6.e;
                                        rvf rvfVar7 = rvfVar6.c;
                                        DrmInitData drmInitData5 = rvfVar6.g;
                                        String str23 = rvfVar6.h;
                                        if (str22 == null || !str22.equals(Long.toHexString(j11))) {
                                            strK2 = str22;
                                        }
                                        j11++;
                                        i15++;
                                        i8 = i19;
                                        rvfVar4 = rvfVar7;
                                        strL = str23;
                                        drmInitData4 = drmInitData5;
                                        j10 = j27;
                                        str10 = str5;
                                    }
                                    yvfVar = yvfVar;
                                    i8 = i8;
                                    tvfVar = tvfVar;
                                    map2 = map2;
                                    linkedHashMap2 = linkedHashMap2;
                                    arrayList12 = arrayList12;
                                    arrayList11 = arrayList25;
                                    arrayList10 = arrayList24;
                                    j13 = j27;
                                } else {
                                    str2 = str10;
                                    if (strE.startsWith("#EXT-X-KEY")) {
                                        String strL5 = l(strE, R, map, c3eVar2);
                                        String strK6 = k(strE, S, "identity", map, c3eVar2);
                                        if ("NONE".equals(strL5)) {
                                            treeMap.clear();
                                            drmInitData4 = null;
                                            strL = null;
                                            strK2 = null;
                                        } else {
                                            strK2 = k(strE, V, null, map, c3eVar2);
                                            if (!"identity".equals(strK6)) {
                                                String str24 = str11;
                                                str11 = str24 == null ? ("SAMPLE-AES-CENC".equals(strL5) || "SAMPLE-AES-CTR".equals(strL5)) ? "cenc" : "cbcs" : str24;
                                                DrmInitData.SchemeData schemeDataC = c(strE, strK6, map, c3eVar2);
                                                if (schemeDataC != null) {
                                                    treeMap.put(strK6, schemeDataC);
                                                    drmInitData4 = null;
                                                }
                                                strL = null;
                                            } else if ("AES-128".equals(strL5)) {
                                                strL = l(strE, pattern2, map, c3eVar2);
                                                strK2 = strK2;
                                            }
                                            strL = null;
                                        }
                                        yvfVar = yvfVar;
                                        i8 = i8;
                                    } else {
                                        str11 = str11;
                                        if (strE.startsWith("#EXT-X-BYTERANGE")) {
                                            String strL6 = l(strE, N, map, c3eVar2);
                                            String str25 = va20.a;
                                            String[] strArrSplit2 = strL6.split("@", -1);
                                            j5 = Long.parseLong(strArrSplit2[i7]);
                                            if (strArrSplit2.length > 1) {
                                                j12 = Long.parseLong(strArrSplit2[1]);
                                            }
                                        } else if (strE.startsWith("#EXT-X-DISCONTINUITY-SEQUENCE")) {
                                            i9 = Integer.parseInt(strE.substring(strE.indexOf(58) + 1));
                                            yvfVar = yvfVar;
                                            str11 = str11;
                                            i8 = i8;
                                            tvfVar = tvfVar;
                                            map2 = map2;
                                            linkedHashMap2 = linkedHashMap2;
                                            arrayList12 = arrayList12;
                                            strK2 = str19;
                                            arrayList11 = arrayList25;
                                            arrayList10 = arrayList24;
                                            str10 = str2;
                                            z4 = true;
                                        } else if (strE.equals("#EXT-X-DISCONTINUITY")) {
                                            i8++;
                                            strK2 = str19;
                                        } else {
                                            if (strE.startsWith("#EXT-X-PROGRAM-DATE-TIME")) {
                                                if (jQ == 0) {
                                                    jQ = va20.Q(va20.T(strE.substring(strE.indexOf(58) + 1))) - j13;
                                                }
                                            } else if (strE.equals("#EXT-X-GAP")) {
                                                yvfVar = yvfVar;
                                                str11 = str11;
                                                i8 = i8;
                                                tvfVar = tvfVar;
                                                map2 = map2;
                                                linkedHashMap2 = linkedHashMap2;
                                                arrayList12 = arrayList12;
                                                strK2 = str19;
                                                arrayList11 = arrayList25;
                                                arrayList10 = arrayList24;
                                                str10 = str2;
                                                i10 = 1;
                                            } else if (strE.equals("#EXT-X-INDEPENDENT-SEGMENTS")) {
                                                yvfVar = yvfVar;
                                                str11 = str11;
                                                i8 = i8;
                                                tvfVar = tvfVar;
                                                map2 = map2;
                                                linkedHashMap2 = linkedHashMap2;
                                                arrayList12 = arrayList12;
                                                strK2 = str19;
                                                arrayList11 = arrayList25;
                                                arrayList10 = arrayList24;
                                                str10 = str2;
                                                z3 = true;
                                            } else if (strE.equals("#EXT-X-ENDLIST")) {
                                                yvfVar = yvfVar;
                                                str11 = str11;
                                                i8 = i8;
                                                tvfVar = tvfVar;
                                                map2 = map2;
                                                linkedHashMap2 = linkedHashMap2;
                                                arrayList12 = arrayList12;
                                                strK2 = str19;
                                                arrayList11 = arrayList25;
                                                arrayList10 = arrayList24;
                                                str10 = str2;
                                                z5 = true;
                                            } else if (strE.startsWith("#EXT-X-RENDITION-REPORT")) {
                                                arrayList25.add(new qvf(Uri.parse(t2j.Z(string, l(strE, pattern2, map, c3eVar2))), j(strE, K, c3eVar2), i(strE, L, c3eVar2)));
                                            } else if (strE.startsWith("#EXT-X-PRELOAD-HINT")) {
                                                pvf pvfVar5 = pvfVar2;
                                                if (pvfVar5 == null && "PART".equals(l(strE, X, map, c3eVar2))) {
                                                    DrmInitData drmInitData6 = drmInitData4;
                                                    String strL7 = l(strE, pattern2, map, c3eVar2);
                                                    long j31 = j(strE, P, c3eVar2);
                                                    long j32 = j(strE, Q, c3eVar2);
                                                    String hexString2 = strL == null ? null : str19 != null ? str19 : Long.toHexString(j11);
                                                    if (drmInitData6 != null || treeMap.isEmpty()) {
                                                        drmInitData = drmInitData6;
                                                    } else {
                                                        DrmInitData.SchemeData[] schemeDataArr = (DrmInitData.SchemeData[]) treeMap.values().toArray(new DrmInitData.SchemeData[i7]);
                                                        DrmInitData drmInitData7 = new DrmInitData(str11, true, schemeDataArr);
                                                        if (drmInitDataB3 == null) {
                                                            drmInitDataB = b(str11, schemeDataArr);
                                                            drmInitData = drmInitData7;
                                                        } else {
                                                            drmInitData = drmInitData7;
                                                        }
                                                        if (j31 == -1 && j32 == -1) {
                                                            i4 = i8;
                                                            pvfVar2 = pvfVar5;
                                                        } else {
                                                            if (j31 == -1) {
                                                                j31 = 0;
                                                            }
                                                            long j33 = j10;
                                                            pvf pvfVar6 = new pvf(strL7, rvfVar4, 0L, i8, j33, drmInitData, strL, hexString2, j31, j32, false, false, true);
                                                            j10 = j33;
                                                            i4 = i8;
                                                            pvfVar2 = pvfVar6;
                                                        }
                                                        arrayList11 = arrayList25;
                                                        str11 = str11;
                                                        drmInitDataB3 = drmInitDataB;
                                                        drmInitData4 = drmInitData;
                                                        i8 = i4;
                                                        strL = strL;
                                                        tvfVar = tvfVar;
                                                        map2 = map2;
                                                        linkedHashMap2 = linkedHashMap2;
                                                        arrayList12 = arrayList12;
                                                        strK2 = str19;
                                                        arrayList10 = arrayList24;
                                                        str10 = str2;
                                                        i7 = 0;
                                                        yvfVar = yvfVar;
                                                    }
                                                    drmInitDataB = drmInitDataB3;
                                                    if (j31 == -1) {
                                                        if (j31 == -1) {
                                                            j31 = 0;
                                                        }
                                                        long j34 = j10;
                                                        pvf pvfVar7 = new pvf(strL7, rvfVar4, 0L, i8, j34, drmInitData, strL, hexString2, j31, j32, false, false, true);
                                                        j10 = j34;
                                                        i4 = i8;
                                                        pvfVar2 = pvfVar7;
                                                    } else {
                                                        if (j31 == -1) {
                                                            j31 = 0;
                                                        }
                                                        long j35 = j10;
                                                        pvf pvfVar8 = new pvf(strL7, rvfVar4, 0L, i8, j35, drmInitData, strL, hexString2, j31, j32, false, false, true);
                                                        j10 = j35;
                                                        i4 = i8;
                                                        pvfVar2 = pvfVar8;
                                                    }
                                                    arrayList11 = arrayList25;
                                                    str11 = str11;
                                                    drmInitDataB3 = drmInitDataB;
                                                    drmInitData4 = drmInitData;
                                                    i8 = i4;
                                                    strL = strL;
                                                    tvfVar = tvfVar;
                                                    map2 = map2;
                                                    linkedHashMap2 = linkedHashMap2;
                                                    arrayList12 = arrayList12;
                                                    strK2 = str19;
                                                    arrayList10 = arrayList24;
                                                    str10 = str2;
                                                    i7 = 0;
                                                    yvfVar = yvfVar;
                                                } else {
                                                    str = strL;
                                                    i2 = i8;
                                                    arrayList25 = arrayList25;
                                                    str4 = string;
                                                    pvfVar = pvfVar5;
                                                    str3 = str11;
                                                    arrayList3 = arrayList9;
                                                    treeMap = treeMap;
                                                    i3 = i7;
                                                    linkedHashMap = linkedHashMap2;
                                                    arrayList2 = arrayList24;
                                                }
                                            } else {
                                                str = strL;
                                                i2 = i8;
                                                DrmInitData drmInitData8 = drmInitData4;
                                                pvf pvfVar9 = pvfVar2;
                                                if (strE.startsWith("#EXT-X-PART")) {
                                                    String hexString3 = str == null ? null : str19 != null ? str19 : Long.toHexString(j11);
                                                    String strL8 = l(strE, pattern2, map, c3eVar2);
                                                    long j36 = (long) (Double.parseDouble(l(strE, w, Collections.EMPTY_MAP, c3eVar2)) * 1000000.0d);
                                                    boolean zG3 = g(strE, E1, c3eVar2) | (z3 && arrayList24.isEmpty());
                                                    boolean zG4 = g(strE, F1, c3eVar2);
                                                    String strK7 = k(strE, pattern, null, map, c3eVar2);
                                                    if (strK7 != null) {
                                                        String str26 = va20.a;
                                                        String[] strArrSplit3 = strK7.split("@", -1);
                                                        j4 = Long.parseLong(strArrSplit3[0]);
                                                        str9 = string;
                                                        if (strArrSplit3.length > 1) {
                                                            j14 = Long.parseLong(strArrSplit3[1]);
                                                        }
                                                    } else {
                                                        str9 = string;
                                                        j4 = -1;
                                                    }
                                                    if (j4 == -1) {
                                                        j14 = 0;
                                                    }
                                                    if (drmInitData8 != null || treeMap.isEmpty()) {
                                                        drmInitData3 = drmInitData8;
                                                    } else {
                                                        DrmInitData.SchemeData[] schemeDataArr2 = (DrmInitData.SchemeData[]) treeMap.values().toArray(new DrmInitData.SchemeData[0]);
                                                        DrmInitData drmInitData9 = new DrmInitData(str11, true, schemeDataArr2);
                                                        if (drmInitDataB3 == null) {
                                                            drmInitDataB2 = b(str11, schemeDataArr2);
                                                            drmInitData3 = drmInitData9;
                                                        } else {
                                                            drmInitData3 = drmInitData9;
                                                        }
                                                        long j37 = j10;
                                                        arrayList24.add(new pvf(strL8, rvfVar4, j36, i2, j37, drmInitData3, str, hexString3, j14, j4, zG4, zG3, false));
                                                        j10 = j37 + j36;
                                                        if (j4 != -1) {
                                                            j14 += j4;
                                                        }
                                                        arrayList11 = arrayList25;
                                                        str11 = str11;
                                                        drmInitDataB3 = drmInitDataB2;
                                                        arrayList10 = arrayList24;
                                                        drmInitData4 = drmInitData3;
                                                        i8 = i2;
                                                        strL = str;
                                                        string = str9;
                                                        tvfVar = tvfVar;
                                                        map2 = map2;
                                                        linkedHashMap2 = linkedHashMap2;
                                                        arrayList12 = arrayList12;
                                                        strK2 = str19;
                                                        str10 = str2;
                                                        i7 = 0;
                                                        yvfVar = yvfVar;
                                                        pvfVar2 = pvfVar9;
                                                    }
                                                    drmInitDataB2 = drmInitDataB3;
                                                    long j38 = j10;
                                                    arrayList24.add(new pvf(strL8, rvfVar4, j36, i2, j38, drmInitData3, str, hexString3, j14, j4, zG4, zG3, false));
                                                    j10 = j38 + j36;
                                                    if (j4 != -1) {
                                                        j14 += j4;
                                                    }
                                                    arrayList11 = arrayList25;
                                                    str11 = str11;
                                                    drmInitDataB3 = drmInitDataB2;
                                                    arrayList10 = arrayList24;
                                                    drmInitData4 = drmInitData3;
                                                    i8 = i2;
                                                    strL = str;
                                                    string = str9;
                                                    tvfVar = tvfVar;
                                                    map2 = map2;
                                                    linkedHashMap2 = linkedHashMap2;
                                                    arrayList12 = arrayList12;
                                                    strK2 = str19;
                                                    str10 = str2;
                                                    i7 = 0;
                                                    yvfVar = yvfVar;
                                                    pvfVar2 = pvfVar9;
                                                } else {
                                                    str4 = string;
                                                    if (strE.startsWith("#EXT-X-DATERANGE")) {
                                                        if (k(strE, K1, str2, map, c3eVar2).equals("com.apple.hls.interstitial")) {
                                                            String strL9 = l(strE, J1, map, c3eVar2);
                                                            String strK8 = k(strE, Q1, null, map, c3eVar2);
                                                            Uri uri6 = strK8 != null ? Uri.parse(strK8) : null;
                                                            arrayList4 = arrayList24;
                                                            String strK9 = k(strE, R1, null, map, c3eVar2);
                                                            Uri uri7 = strK9 != null ? Uri.parse(strK9) : null;
                                                            drmInitData4 = drmInitData8;
                                                            String strK10 = k(strE, L1, null, map, c3eVar2);
                                                            long jQ2 = strK10 != null ? va20.Q(va20.T(strK10)) : -9223372036854775807L;
                                                            String strK11 = k(strE, N1, null, map, c3eVar2);
                                                            long jQ3 = strK11 != null ? va20.Q(va20.T(strK11)) : -9223372036854775807L;
                                                            ArrayList arrayList27 = new ArrayList();
                                                            str2 = str2;
                                                            String strK12 = k(strE, M1, null, map, c3eVar2);
                                                            if (strK12 != null) {
                                                                String str27 = va20.a;
                                                                String[] strArrSplit4 = strK12.split(",", -1);
                                                                int length = strArrSplit4.length;
                                                                int i20 = 0;
                                                                while (i20 < length) {
                                                                    int i21 = i20;
                                                                    String strTrim = strArrSplit4[i20].trim();
                                                                    strTrim.getClass();
                                                                    switch (strTrim.hashCode()) {
                                                                        case 79491:
                                                                            i6 = length;
                                                                            if (!strTrim.equals("PRE")) {
                                                                                b = -1;
                                                                            } else {
                                                                                b = 0;
                                                                            }
                                                                            break;
                                                                        case 2430593:
                                                                            i6 = length;
                                                                            if (!strTrim.equals("ONCE")) {
                                                                                b = -1;
                                                                            } else {
                                                                                b = 1;
                                                                            }
                                                                            break;
                                                                        case 2461856:
                                                                            i6 = length;
                                                                            if (!strTrim.equals("POST")) {
                                                                                b = -1;
                                                                            } else {
                                                                                b = 2;
                                                                            }
                                                                            break;
                                                                        default:
                                                                            i6 = length;
                                                                            b = -1;
                                                                            break;
                                                                    }
                                                                    switch (b) {
                                                                        case 0:
                                                                        case 1:
                                                                        case 2:
                                                                            arrayList27.add(strTrim);
                                                                            break;
                                                                    }
                                                                    i20 = i21 + 1;
                                                                    length = i6;
                                                                }
                                                            }
                                                            arrayList25 = arrayList25;
                                                            double dH4 = h(strE, x, -1.0d, c3eVar2);
                                                            long j39 = dH4 >= 0.0d ? (long) (dH4 * 1000000.0d) : -9223372036854775807L;
                                                            pvf pvfVar10 = pvfVar9;
                                                            double dH5 = h(strE, O1, -1.0d, c3eVar2);
                                                            long j40 = dH5 >= 0.0d ? (long) (dH5 * 1000000.0d) : -9223372036854775807L;
                                                            boolean zG5 = g(strE, P1, c3eVar2);
                                                            double dH6 = h(strE, S1, Double.MIN_VALUE, c3eVar2);
                                                            long j41 = dH6 != Double.MIN_VALUE ? (long) (dH6 * 1000000.0d) : -9223372036854775807L;
                                                            str6 = str11;
                                                            double dH7 = h(strE, T1, -1.0d, c3eVar2);
                                                            long j42 = dH7 >= 0.0d ? (long) (dH7 * 1000000.0d) : -9223372036854775807L;
                                                            ArrayList arrayList28 = new ArrayList();
                                                            String strK13 = k(strE, U1, null, map, c3eVar2);
                                                            if (strK13 != null) {
                                                                String str28 = va20.a;
                                                                String[] strArrSplit5 = strK13.split(",", -1);
                                                                int length2 = strArrSplit5.length;
                                                                int i22 = 0;
                                                                while (i22 < length2) {
                                                                    int i23 = i22;
                                                                    String strTrim2 = strArrSplit5[i22].trim();
                                                                    strTrim2.getClass();
                                                                    String[] strArr = strArrSplit5;
                                                                    if (strTrim2.equals("IN") || strTrim2.equals("OUT")) {
                                                                        arrayList28.add(strTrim2);
                                                                    }
                                                                    i22 = i23 + 1;
                                                                    strArrSplit5 = strArr;
                                                                }
                                                            }
                                                            ArrayList arrayList29 = new ArrayList();
                                                            String strK14 = k(strE, V1, null, map, c3eVar2);
                                                            if (strK14 != null) {
                                                                String str29 = va20.a;
                                                                String[] strArrSplit6 = strK14.split(",", -1);
                                                                int length3 = strArrSplit6.length;
                                                                int i24 = 0;
                                                                while (i24 < length3) {
                                                                    String[] strArr2 = strArrSplit6;
                                                                    String strTrim3 = strArrSplit6[i24].trim();
                                                                    strTrim3.getClass();
                                                                    int i25 = length3;
                                                                    if (strTrim3.equals("JUMP") || strTrim3.equals("SKIP")) {
                                                                        arrayList29.add(strTrim3);
                                                                    }
                                                                    i24++;
                                                                    length3 = i25;
                                                                    strArrSplit6 = strArr2;
                                                                }
                                                            }
                                                            String strK15 = k(strE, W1, null, map, c3eVar2);
                                                            Boolean boolValueOf = strK15 != null ? Boolean.valueOf(!strK15.equals("NO")) : null;
                                                            String strK16 = k(strE, X1, null, map, c3eVar2);
                                                            if (strK16 == null) {
                                                                str12 = null;
                                                            } else if (strK16.equals("RANGE")) {
                                                                str12 = "RANGE";
                                                            } else if (!strK16.equals("POINT")) {
                                                                str12 = null;
                                                            }
                                                            String strK17 = k(strE, Y1, null, map, c3eVar2);
                                                            if (strK17 != null) {
                                                                str8 = "PRIMARY";
                                                                if (!strK17.equals("PRIMARY")) {
                                                                    str8 = "HIGHLIGHT";
                                                                    if (!strK17.equals(str8)) {
                                                                        str8 = null;
                                                                    }
                                                                }
                                                            } else {
                                                                str8 = null;
                                                            }
                                                            double dH8 = h(strE, Z1, -1.0d, c3eVar2);
                                                            long j43 = dH8 >= 0.0d ? (long) (dH8 * 1000000.0d) : -9223372036854775807L;
                                                            String str30 = str12;
                                                            double dH9 = h(strE, a2, -1.0d, c3eVar2);
                                                            long j44 = dH9 >= 0.0d ? (long) (dH9 * 1000000.0d) : -9223372036854775807L;
                                                            String strK18 = k(strE, b2, null, map, c3eVar2);
                                                            ArrayList arrayList30 = new ArrayList();
                                                            String strSubstring = strE.substring(17);
                                                            int i26 = c3e.c;
                                                            Matcher matcherA = c3eVar2.a(strSubstring, d2);
                                                            while (matcherA.find()) {
                                                                String str31 = str30;
                                                                String strGroup = matcherA.group();
                                                                strGroup.getClass();
                                                                pvf pvfVar11 = pvfVar10;
                                                                switch (strGroup) {
                                                                    case "X-SNAP=":
                                                                    case "X-CONTENT-MAY-VARY=":
                                                                    case "X-PLAYOUT-LIMIT=":
                                                                    case "X-TIMELINE-STYLE=":
                                                                    case "X-ASSET-LIST=":
                                                                    case "X-TIMELINE-OCCUPIES=":
                                                                    case "X-SKIP-CONTROL-DURATION=":
                                                                    case "X-SKIP-CONTROL-OFFSET=":
                                                                    case "X-RESTRICT=":
                                                                    case "X-RESUME-OFFSET=":
                                                                    case "X-ASSET-URI=":
                                                                    case "X-SKIP-CONTROL-LABEL-ID=":
                                                                        arrayList27 = arrayList27;
                                                                        arrayList9 = arrayList9;
                                                                        break;
                                                                    default:
                                                                        String strG = d6e.g(1, 0, strGroup);
                                                                        String strConcat = strG.concat("=");
                                                                        int length4 = strConcat.length() + strSubstring.indexOf(strConcat);
                                                                        String strSubstring2 = strSubstring.substring(length4, (strSubstring.length() == length4 + 1 ? 1 : 2) + length4);
                                                                        arrayList30.add(strSubstring2.startsWith("\"") ? new mvf(strG, l(strSubstring, Pattern.compile(strG.concat("=\"((?:.|\f)+?)\"")), map, c3eVar2), 0) : (strSubstring2.equals("0x") || strSubstring2.equals("0X")) ? new mvf(strG, l(strSubstring, Pattern.compile(strG.concat("=(0[xX][A-F0-9]+)")), map, c3eVar2), 1) : new mvf(strG, Double.parseDouble(l(strSubstring, Pattern.compile(strG.concat("=([\\d\\.]+)\\b")), Collections.EMPTY_MAP, c3eVar2))));
                                                                        break;
                                                                }
                                                                arrayList9 = arrayList9;
                                                                str30 = str31;
                                                                matcherA = matcherA;
                                                                zG5 = zG5;
                                                                arrayList27 = arrayList27;
                                                                pvfVar10 = pvfVar11;
                                                            }
                                                            String str32 = str30;
                                                            ArrayList arrayList31 = arrayList27;
                                                            pvfVar = pvfVar10;
                                                            boolean z9 = zG5;
                                                            LinkedHashMap linkedHashMap4 = linkedHashMap2;
                                                            ArrayList arrayList32 = arrayList9;
                                                            nvf nvfVar2 = linkedHashMap4.containsKey(strL9) ? (nvf) linkedHashMap4.get(strL9) : new nvf(strL9);
                                                            if (uri6 == null) {
                                                                nvfVar2.getClass();
                                                            } else {
                                                                Uri uri8 = nvfVar2.c;
                                                                if (uri8 != null) {
                                                                    ln1.y(uri8.equals(uri6), "Can't change assetUri from %s to %s", nvfVar2.c, uri6);
                                                                }
                                                                nvfVar2.c = uri6;
                                                            }
                                                            if (uri7 != null) {
                                                                Uri uri9 = nvfVar2.d;
                                                                if (uri9 != null) {
                                                                    ln1.y(uri9.equals(uri7), "Can't change assetListUri from %s to %s", nvfVar2.d, uri7);
                                                                }
                                                                nvfVar2.d = uri7;
                                                            }
                                                            if (jQ2 != -9223372036854775807L) {
                                                                long j45 = nvfVar2.e;
                                                                if (j45 != -9223372036854775807L) {
                                                                    ln1.x(j45 == jQ2, "Can't change startDateUnixUs from %s to %s", j45, jQ2);
                                                                }
                                                                nvfVar2.e = jQ2;
                                                            }
                                                            if (jQ3 != -9223372036854775807L) {
                                                                long j46 = nvfVar2.f;
                                                                if (j46 != -9223372036854775807L) {
                                                                    ln1.x(j46 == jQ3, "Can't change endDateUnixUs from %s to %s", j46, jQ3);
                                                                }
                                                                nvfVar2.f = jQ3;
                                                            }
                                                            if (j39 != -9223372036854775807L) {
                                                                long j47 = nvfVar2.g;
                                                                if (j47 != -9223372036854775807L) {
                                                                    ln1.x(j47 == j39, "Can't change durationUs from %s to %s", j47, j39);
                                                                }
                                                                nvfVar2.g = j39;
                                                            }
                                                            if (j40 != -9223372036854775807L) {
                                                                long j48 = nvfVar2.h;
                                                                if (j48 != -9223372036854775807L) {
                                                                    ln1.x(j48 == j40, "Can't change plannedDurationUs from %s to %s", j48, j40);
                                                                }
                                                                nvfVar2.h = j40;
                                                            }
                                                            if (!arrayList31.isEmpty()) {
                                                                if (nvfVar2.i.isEmpty()) {
                                                                    arrayList8 = arrayList31;
                                                                } else {
                                                                    arrayList8 = arrayList31;
                                                                    ln1.v("Can't change cue from " + String.join(", ", nvfVar2.i) + " to " + String.join(", ", arrayList8), nvfVar2.i.equals(arrayList8));
                                                                }
                                                                nvfVar2.i = arrayList8;
                                                            }
                                                            if (z9) {
                                                                nvfVar2.j = true;
                                                            }
                                                            if (j41 != -9223372036854775807L) {
                                                                long j49 = nvfVar2.k;
                                                                if (j49 != -9223372036854775807L) {
                                                                    ln1.x(j49 == j41, "Can't change resumeOffsetUs from %s to %s", j49, j41);
                                                                }
                                                                nvfVar2.k = j41;
                                                            }
                                                            if (j42 != -9223372036854775807L) {
                                                                long j50 = nvfVar2.l;
                                                                if (j50 != -9223372036854775807L) {
                                                                    ln1.x(j50 == j42, "Can't change playoutLimitUs from %s to %s", j50, j42);
                                                                }
                                                                nvfVar2.l = j42;
                                                            }
                                                            if (!arrayList28.isEmpty()) {
                                                                if (nvfVar2.m.isEmpty()) {
                                                                    arrayList7 = arrayList28;
                                                                } else {
                                                                    arrayList7 = arrayList28;
                                                                    ln1.v("Can't change snapTypes from " + String.join(", ", nvfVar2.m) + " to " + String.join(", ", arrayList7), nvfVar2.m.equals(arrayList7));
                                                                }
                                                                nvfVar2.m = arrayList7;
                                                            }
                                                            if (!arrayList29.isEmpty()) {
                                                                if (nvfVar2.n.isEmpty()) {
                                                                    arrayList6 = arrayList29;
                                                                } else {
                                                                    arrayList6 = arrayList29;
                                                                    ln1.v("Can't change restrictions from " + String.join(", ", nvfVar2.n) + " to " + String.join(", ", arrayList6), nvfVar2.n.equals(arrayList6));
                                                                }
                                                                nvfVar2.n = arrayList6;
                                                            }
                                                            HashMap map5 = nvfVar2.b;
                                                            if (!arrayList30.isEmpty()) {
                                                                int i27 = 0;
                                                                while (i27 < arrayList30.size()) {
                                                                    mvf mvfVar = (mvf) arrayList30.get(i27);
                                                                    String str33 = mvfVar.a;
                                                                    mvf mvfVar2 = (mvf) map5.get(str33);
                                                                    if (mvfVar2 != null) {
                                                                        boolean zEquals = mvfVar2.equals(mvfVar);
                                                                        Object[] objArr = {str33, mvfVar2.d, Double.valueOf(mvfVar2.c), mvfVar.d, Double.valueOf(mvfVar.c)};
                                                                        if (!zEquals) {
                                                                            k530.l(mcj.Z("Can't change %s from %s %s to %s %s", objArr));
                                                                            return null;
                                                                        }
                                                                    }
                                                                    map5.put(str33, mvfVar);
                                                                    i27++;
                                                                    linkedHashMap4 = linkedHashMap4;
                                                                    arrayList30 = arrayList30;
                                                                    arrayList32 = arrayList32;
                                                                }
                                                            }
                                                            arrayList5 = arrayList32;
                                                            linkedHashMap = linkedHashMap4;
                                                            if (boolValueOf != null) {
                                                                Boolean bool2 = nvfVar2.o;
                                                                if (bool2 != null) {
                                                                    ln1.y(bool2.equals(boolValueOf), "Can't change contentMayVary from %s to %s", nvfVar2.o, boolValueOf);
                                                                }
                                                                nvfVar2.o = boolValueOf;
                                                            }
                                                            if (str32 != null) {
                                                                String str34 = nvfVar2.p;
                                                                if (str34 != null) {
                                                                    ln1.y(str34.equals(str32), "Can't change timelineOccupies from %s to %s", nvfVar2.p, str32);
                                                                }
                                                                nvfVar2.p = str32;
                                                            }
                                                            if (str8 != null) {
                                                                String str35 = nvfVar2.q;
                                                                if (str35 != null) {
                                                                    ln1.y(str35.equals(str8), "Can't change timelineStyle from %s to %s", nvfVar2.q, str8);
                                                                }
                                                                nvfVar2.q = str8;
                                                            }
                                                            if (j43 != -9223372036854775807L) {
                                                                long j51 = nvfVar2.r;
                                                                if (j51 != -9223372036854775807L) {
                                                                    ln1.x(j51 == j43, "Can't change skipControlOffsetUs from %s to %s", j51, j43);
                                                                }
                                                                nvfVar2.r = j43;
                                                            }
                                                            if (j44 != -9223372036854775807L) {
                                                                long j52 = nvfVar2.s;
                                                                if (j52 != -9223372036854775807L) {
                                                                    ln1.x(j52 == j44, "Can't change skipControlDurationUs from %s to %s", j52, j44);
                                                                }
                                                                nvfVar2.s = j44;
                                                            }
                                                            if (strK18 != null) {
                                                                String str36 = nvfVar2.t;
                                                                if (str36 != null) {
                                                                    ln1.y(str36.equals(strK18), "Can't change skipControlLabelId from %s to %s", nvfVar2.t, strK18);
                                                                }
                                                                nvfVar2.t = strK18;
                                                            }
                                                            linkedHashMap.put(strL9, nvfVar2);
                                                        } else {
                                                            str2 = str2;
                                                            arrayList25 = arrayList25;
                                                            pvfVar = pvfVar9;
                                                            str6 = str11;
                                                            arrayList4 = arrayList24;
                                                            drmInitData4 = drmInitData8;
                                                            treeMap = treeMap;
                                                            linkedHashMap = linkedHashMap2;
                                                            arrayList5 = arrayList9;
                                                            if (strE.startsWith("#")) {
                                                                if (str == null) {
                                                                    hexString = null;
                                                                } else if (str19 != null) {
                                                                    hexString = str19;
                                                                } else {
                                                                    hexString = Long.toHexString(j11);
                                                                }
                                                                long j53 = j11 + 1;
                                                                c3eVar2 = c3eVar;
                                                                strM = m(strE, map, c3eVar2);
                                                                rvfVar = (rvf) map2.get(strM);
                                                                if (j5 == -1) {
                                                                    j2 = 0;
                                                                } else {
                                                                    if (z6) {
                                                                        rvfVar = new rvf(0L, j12, strM, null, null);
                                                                        map2.put(strM, rvfVar);
                                                                    }
                                                                    j2 = j12;
                                                                }
                                                                if (drmInitData4 == null) {
                                                                    str7 = str6;
                                                                    i5 = 0;
                                                                    drmInitData2 = drmInitData4;
                                                                } else {
                                                                    str7 = str6;
                                                                    i5 = 0;
                                                                    drmInitData2 = drmInitData4;
                                                                }
                                                                if (rvfVar4 != null) {
                                                                    rvfVar2 = rvfVar4;
                                                                } else {
                                                                    rvfVar2 = rvfVar;
                                                                }
                                                                String str37 = hexString;
                                                                j3 = j5;
                                                                long j54 = j13;
                                                                long j55 = jLongValue;
                                                                arrayList5.add(new rvf(strM, rvfVar2, strK, j55, i2, j54, drmInitData2, str, str37, j2, j3, i10, arrayList4));
                                                                long j56 = j54 + j55;
                                                                ArrayList arrayList33 = new ArrayList();
                                                                if (j5 != -1) {
                                                                    j2 += j3;
                                                                }
                                                                j12 = j2;
                                                                j11 = j53;
                                                                j13 = j56;
                                                                i7 = i5;
                                                                i10 = i7;
                                                                linkedHashMap2 = linkedHashMap;
                                                                i8 = i2;
                                                                drmInitData4 = drmInitData2;
                                                                strL = str;
                                                                treeMap = treeMap;
                                                                j5 = -1;
                                                                jLongValue = 0;
                                                                tvfVar = tvfVar;
                                                                arrayList12 = arrayList12;
                                                                strK2 = str19;
                                                                arrayList11 = arrayList25;
                                                                strK = str2;
                                                                yvfVar = yvfVar;
                                                                uvfVar2 = uvfVar;
                                                                arrayList9 = arrayList5;
                                                                map2 = map2;
                                                                j10 = j13;
                                                                str11 = str7;
                                                                string = str4;
                                                                pvfVar2 = pvfVar;
                                                                arrayList10 = arrayList33;
                                                                str10 = strK;
                                                            }
                                                        }
                                                        c3eVar2 = c3eVar;
                                                        str3 = str6;
                                                        arrayList3 = arrayList5;
                                                        arrayList2 = arrayList4;
                                                        i3 = 0;
                                                    } else {
                                                        arrayList25 = arrayList25;
                                                        pvfVar = pvfVar9;
                                                        str6 = str11;
                                                        arrayList4 = arrayList24;
                                                        drmInitData4 = drmInitData8;
                                                        treeMap = treeMap;
                                                        linkedHashMap = linkedHashMap2;
                                                        arrayList5 = arrayList9;
                                                        if (strE.startsWith("#")) {
                                                            c3eVar2 = c3eVar;
                                                            str3 = str6;
                                                            arrayList3 = arrayList5;
                                                            arrayList2 = arrayList4;
                                                            i3 = 0;
                                                        } else {
                                                            if (str == null) {
                                                                hexString = null;
                                                            } else if (str19 != null) {
                                                                hexString = str19;
                                                            } else {
                                                                hexString = Long.toHexString(j11);
                                                            }
                                                            long j57 = j11 + 1;
                                                            c3eVar2 = c3eVar;
                                                            strM = m(strE, map, c3eVar2);
                                                            rvfVar = (rvf) map2.get(strM);
                                                            if (j5 == -1) {
                                                                j2 = 0;
                                                            } else {
                                                                if (z6 && rvfVar4 == null && rvfVar == null) {
                                                                    rvfVar = new rvf(0L, j12, strM, null, null);
                                                                    map2.put(strM, rvfVar);
                                                                }
                                                                j2 = j12;
                                                            }
                                                            if (drmInitData4 == null || treeMap.isEmpty()) {
                                                                str7 = str6;
                                                                i5 = 0;
                                                                drmInitData2 = drmInitData4;
                                                            } else {
                                                                i5 = 0;
                                                                DrmInitData.SchemeData[] schemeDataArr3 = (DrmInitData.SchemeData[]) treeMap.values().toArray(new DrmInitData.SchemeData[0]);
                                                                str7 = str6;
                                                                DrmInitData drmInitData10 = new DrmInitData(str7, true, schemeDataArr3);
                                                                if (drmInitDataB3 == null) {
                                                                    drmInitDataB3 = b(str7, schemeDataArr3);
                                                                }
                                                                drmInitData2 = drmInitData10;
                                                            }
                                                            if (rvfVar4 != null) {
                                                                rvfVar2 = rvfVar4;
                                                            } else {
                                                                rvfVar2 = rvfVar;
                                                            }
                                                            String str38 = hexString;
                                                            j3 = j5;
                                                            long j58 = j13;
                                                            long j59 = jLongValue;
                                                            arrayList5.add(new rvf(strM, rvfVar2, strK, j59, i2, j58, drmInitData2, str, str38, j2, j3, i10, arrayList4));
                                                            long j510 = j58 + j59;
                                                            ArrayList arrayList34 = new ArrayList();
                                                            if (j5 != -1) {
                                                                j2 += j3;
                                                            }
                                                            j12 = j2;
                                                            j11 = j57;
                                                            j13 = j510;
                                                            i7 = i5;
                                                            i10 = i7;
                                                            linkedHashMap2 = linkedHashMap;
                                                            i8 = i2;
                                                            drmInitData4 = drmInitData2;
                                                            strL = str;
                                                            treeMap = treeMap;
                                                            j5 = -1;
                                                            jLongValue = 0;
                                                            tvfVar = tvfVar;
                                                            arrayList12 = arrayList12;
                                                            strK2 = str19;
                                                            arrayList11 = arrayList25;
                                                            strK = str2;
                                                            yvfVar = yvfVar;
                                                            uvfVar2 = uvfVar;
                                                            arrayList9 = arrayList5;
                                                            map2 = map2;
                                                            j10 = j13;
                                                            str11 = str7;
                                                            string = str4;
                                                            pvfVar2 = pvfVar;
                                                            arrayList10 = arrayList34;
                                                            str10 = strK;
                                                        }
                                                    }
                                                }
                                            }
                                            str = strL;
                                            i2 = i8;
                                            str3 = str11;
                                            treeMap = treeMap;
                                            i3 = i7;
                                            pvfVar = pvfVar2;
                                            linkedHashMap = linkedHashMap2;
                                            arrayList2 = arrayList24;
                                            str4 = string;
                                            arrayList3 = arrayList9;
                                        }
                                        i8 = i8;
                                        strK2 = str19;
                                    }
                                    arrayList11 = arrayList25;
                                    arrayList10 = arrayList24;
                                    str10 = str2;
                                }
                                yvfVar = yvfVar;
                                uvfVar2 = uvfVar;
                                arrayList9 = arrayList3;
                                i7 = i3;
                                linkedHashMap2 = linkedHashMap;
                                strK = strK;
                                jLongValue = jLongValue;
                                i8 = i2;
                                strL = str;
                                i10 = i10;
                                string = str4;
                                treeMap = treeMap;
                                tvfVar = tvfVar;
                                arrayList12 = arrayList12;
                                strK2 = str19;
                                arrayList11 = arrayList25;
                                pvfVar2 = pvfVar;
                                str10 = str2;
                                str11 = str3;
                                j5 = j5;
                                arrayList10 = arrayList2;
                                map2 = map2;
                            }
                            tvfVar = tvfVar;
                            map2 = map2;
                            linkedHashMap2 = linkedHashMap2;
                            arrayList12 = arrayList12;
                            strK2 = str19;
                            arrayList11 = arrayList25;
                            arrayList10 = arrayList24;
                        }
                    }
                }
                linkedHashMap2 = linkedHashMap2;
                arrayList12 = arrayList;
            }
            map2 = map2;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:102:0x0270  */
    /* JADX WARN: Code duplicated, block: B:103:0x0277  */
    /* JADX WARN: Code duplicated, block: B:106:0x027f  */
    /* JADX WARN: Code duplicated, block: B:109:0x028f  */
    /* JADX WARN: Code duplicated, block: B:112:0x0298  */
    /* JADX WARN: Code duplicated, block: B:113:0x029a  */
    /* JADX WARN: Code duplicated, block: B:115:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:117:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:119:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:124:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:126:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:127:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:132:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:135:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:138:0x030a  */
    /* JADX WARN: Code duplicated, block: B:139:0x030f  */
    /* JADX WARN: Code duplicated, block: B:142:0x0318  */
    /* JADX WARN: Code duplicated, block: B:145:0x0340  */
    /* JADX WARN: Code duplicated, block: B:147:0x034b  */
    /* JADX WARN: Code duplicated, block: B:149:0x0351  */
    /* JADX WARN: Code duplicated, block: B:152:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:202:0x0560  */
    /* JADX WARN: Code duplicated, block: B:299:0x03da A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:304:0x02bf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:64:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:66:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:67:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:84:0x0232  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r29v1 */
    /* JADX WARN: Type inference failed for: r29v5 */
    /* JADX WARN: Type inference failed for: r29v9 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16, types: [int] */
    /* JADX WARN: Type inference failed for: r4v52 */
    public static yvf f(vge vgeVar, Uri uri, c3e c3eVar) throws IOException {
        int i2;
        int i3;
        ArrayList arrayList;
        xvf xvfVar;
        String strD;
        ArrayList arrayList2;
        int i4;
        String str;
        xvf xvfVar2;
        String strD2;
        xvf xvfVar3;
        int i5;
        String str2;
        String str3;
        String strV;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        xz4 xz4Var;
        String[] strArrA0;
        StringBuilder sb;
        int length;
        int i11;
        String string;
        String str4;
        xz4 xz4Var2;
        String strK;
        int i12;
        int i13;
        String strK2;
        float f2;
        Uri uriA0;
        Uri uri2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        String string2 = uri.toString();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        ArrayList arrayList8 = new ArrayList();
        ArrayList arrayList9 = new ArrayList();
        ArrayList arrayList10 = new ArrayList();
        ArrayList arrayList11 = new ArrayList();
        ArrayList arrayList12 = new ArrayList();
        boolean z2 = false;
        boolean z3 = false;
        ijc ijcVar = null;
        while (true) {
            boolean zA = vgeVar.A();
            Pattern pattern = U;
            ArrayList arrayList13 = arrayList9;
            Pattern pattern2 = Z;
            boolean zContains = z2;
            boolean z4 = z3;
            if (!zA) {
                ArrayList arrayList14 = arrayList5;
                HashMap map3 = map;
                ArrayList arrayList15 = arrayList10;
                ArrayList arrayList16 = arrayList12;
                ArrayList arrayList17 = arrayList6;
                ArrayList arrayList18 = arrayList7;
                ArrayList arrayList19 = arrayList8;
                ArrayList arrayList20 = arrayList11;
                ArrayList arrayList21 = new ArrayList();
                HashSet hashSet = new HashSet();
                int i14 = 0;
                while (i14 < arrayList14.size()) {
                    xvf xvfVar4 = (xvf) arrayList14.get(i14);
                    Uri uri3 = xvfVar4.a;
                    a aVar = xvfVar4.b;
                    if (hashSet.add(uri3)) {
                        ln1.F(aVar.m == null);
                        ArrayList arrayList22 = (ArrayList) map3.get(xvfVar4.a);
                        arrayList22.getClass();
                        f2l f2lVar = new f2l(new lwf(null, null, arrayList22));
                        nud nudVarA = aVar.a();
                        nudVarA.l = f2lVar;
                        arrayList21.add(new xvf(xvfVar4.a, new a(nudVarA), xvfVar4.c, xvfVar4.d, xvfVar4.e, xvfVar4.f, xvfVar4.g, xvfVar4.h));
                    }
                    i14++;
                    hashSet = hashSet;
                    map3 = map3;
                }
                int i15 = 0;
                ArrayList arrayList23 = null;
                a aVar2 = null;
                while (i15 < arrayList15.size()) {
                    ArrayList arrayList24 = arrayList15;
                    String str5 = (String) arrayList24.get(i15);
                    String strL = l(str5, y1, map2, c3eVar);
                    String strL2 = l(str5, pattern2, map2, c3eVar);
                    ArrayList arrayList25 = arrayList23;
                    ArrayList arrayList26 = arrayList21;
                    String strK3 = k(str5, u, null, map2, c3eVar);
                    nud nudVar = new nud();
                    nudVar.a = d6e.B(strL, ServerSentEventKt.COLON, strL2);
                    nudVar.b = strL2;
                    nudVar.n = b4l.n("application/x-mpegURL");
                    boolean zG = g(str5, C1, c3eVar);
                    ?? r29 = zG;
                    if (g(str5, D1, c3eVar)) {
                        r29 = (zG ? 1 : 0) | 2;
                    }
                    nudVar.e = g(str5, B1, c3eVar) ? r29 | 4 : r29;
                    a aVar3 = aVar2;
                    String strK4 = k(str5, z1, null, map2, c3eVar);
                    if (TextUtils.isEmpty(strK4)) {
                        i3 = i15;
                        i2 = 0;
                    } else {
                        String str6 = va20.a;
                        String[] strArrSplit = strK4.split(",", -1);
                        i2 = va20.m("public.accessibility.describes-video", strArrSplit) ? 512 : 0;
                        i3 = i15;
                        if (va20.m("public.accessibility.transcribes-spoken-dialog", strArrSplit)) {
                            i2 |= 4096;
                        }
                        if (va20.m("public.accessibility.describes-music-and-sound", strArrSplit)) {
                            i2 |= 1024;
                        }
                        if (va20.m("public.easy-to-read", strArrSplit)) {
                            i2 |= 8192;
                        }
                    }
                    nudVar.f = i2;
                    nudVar.d = k(str5, Y, null, map2, c3eVar);
                    String strK5 = k(str5, pattern, null, map2, c3eVar);
                    Uri uriA1 = strK5 == null ? null : t2j.a0(string2, strK5);
                    String str7 = string2;
                    f2l f2lVar2 = new f2l(new lwf(strL, strL2, Collections.EMPTY_LIST));
                    switch (l(str5, W, map2, c3eVar)) {
                        case "SUBTITLES":
                            arrayList = arrayList18;
                            int i16 = 0;
                            while (true) {
                                if (i16 < arrayList14.size()) {
                                    xvf xvfVar5 = (xvf) arrayList14.get(i16);
                                    if (strL.equals(xvfVar5.e)) {
                                        xvfVar = xvfVar5;
                                    } else {
                                        i16++;
                                    }
                                } else {
                                    xvfVar = null;
                                }
                            }
                            if (xvfVar != null) {
                                String strV2 = va20.v(3, xvfVar.b.l);
                                nudVar.k = strV2;
                                strD = b4l.d(strV2);
                            } else {
                                strD = null;
                            }
                            if (strD == null) {
                                strD = "text/vtt";
                            }
                            nudVar.o = b4l.n(strD);
                            nudVar.l = f2lVar2;
                            if (uriA1 != null) {
                                arrayList2 = arrayList19;
                                arrayList2.add(new wvf(uriA1, new a(nudVar), strL, strL2, strK3));
                            } else {
                                arrayList2 = arrayList19;
                                sm30.I("HlsPlaylistParser", "EXT-X-MEDIA tag with missing mandatory URI attribute: skipping");
                            }
                            arrayList23 = arrayList25;
                            aVar2 = aVar3;
                            break;
                        case "CLOSED-CAPTIONS":
                            arrayList = arrayList18;
                            String strL3 = l(str5, A1, map2, c3eVar);
                            if (strL3.startsWith("CC")) {
                                i4 = Integer.parseInt(strL3.substring(2));
                                str = "application/cea-608";
                            } else {
                                i4 = Integer.parseInt(strL3.substring(7));
                                str = "application/cea-708";
                            }
                            ArrayList arrayList27 = arrayList25 == null ? new ArrayList() : arrayList25;
                            nudVar.o = b4l.n(str);
                            nudVar.O = i4;
                            arrayList27.add(new a(nudVar));
                            arrayList23 = arrayList27;
                            arrayList2 = arrayList19;
                            aVar2 = aVar3;
                            break;
                        case "AUDIO":
                            ArrayList arrayList28 = arrayList17;
                            int i17 = 0;
                            while (true) {
                                if (i17 < arrayList14.size()) {
                                    xvfVar2 = (xvf) arrayList14.get(i17);
                                    if (!strL.equals(xvfVar2.d)) {
                                        i17++;
                                    }
                                } else {
                                    xvfVar2 = null;
                                }
                            }
                            if (xvfVar2 != null) {
                                String strV3 = va20.v(1, xvfVar2.b.l);
                                nudVar.k = strV3;
                                strD2 = b4l.d(strV3);
                            } else {
                                strD2 = null;
                            }
                            arrayList17 = arrayList28;
                            String strK6 = k(str5, j, null, map2, c3eVar);
                            if (strK6 != null) {
                                String str8 = va20.a;
                                nudVar.I = Integer.parseInt(strK6.split("/", 2)[0]);
                                if ("audio/eac3".equals(strD2) && strK6.endsWith("/JOC")) {
                                    nudVar.k = "ec+3";
                                    strD2 = "audio/eac3-joc";
                                }
                            }
                            int i18 = i(str5, k, c3eVar);
                            if (i18 != -1) {
                                nudVar.K = i18;
                            }
                            nudVar.o = b4l.n(strD2);
                            if (uriA1 == null) {
                                arrayList = arrayList18;
                                if (xvfVar2 != null) {
                                    a aVar4 = new a(nudVar);
                                    arrayList23 = arrayList25;
                                    aVar2 = aVar4;
                                    arrayList2 = arrayList19;
                                }
                                break;
                            } else {
                                nudVar.l = f2lVar2;
                                arrayList = arrayList18;
                                arrayList.add(new wvf(uriA1, new a(nudVar), strL, strL2, strK3));
                            }
                            arrayList2 = arrayList19;
                            arrayList23 = arrayList25;
                            aVar2 = aVar3;
                            break;
                        case "VIDEO":
                            int i19 = 0;
                            while (true) {
                                if (i19 < arrayList14.size()) {
                                    xvfVar3 = (xvf) arrayList14.get(i19);
                                    if (!strL.equals(xvfVar3.c)) {
                                        i19++;
                                    }
                                } else {
                                    xvfVar3 = null;
                                }
                            }
                            if (xvfVar3 != null) {
                                a aVar5 = xvfVar3.b;
                                String strV4 = va20.v(2, aVar5.l);
                                nudVar.k = strV4;
                                nudVar.o = b4l.n(b4l.d(strV4));
                                nudVar.v = aVar5.w;
                                nudVar.w = aVar5.x;
                                nudVar.a(aVar5.B);
                            }
                            if (uriA1 != null) {
                                nudVar.l = f2lVar2;
                                arrayList17.add(new wvf(uriA1, new a(nudVar), strL, strL2, strK3));
                                break;
                            }
                        default:
                            arrayList2 = arrayList19;
                            arrayList = arrayList18;
                            arrayList23 = arrayList25;
                            aVar2 = aVar3;
                            break;
                    }
                    i15 = i3 + 1;
                    arrayList18 = arrayList;
                    arrayList15 = arrayList24;
                    arrayList19 = arrayList2;
                    arrayList21 = arrayList26;
                    string2 = str7;
                }
                return new yvf(uri.toString(), arrayList16, arrayList21, arrayList17, arrayList18, arrayList19, arrayList13, aVar2, zContains ? Collections.EMPTY_LIST : arrayList23, z4, map2, arrayList20, ijcVar);
            }
            String strE = vgeVar.E();
            ArrayList arrayList29 = arrayList8;
            if (strE.startsWith("#EXT")) {
                arrayList12.add(strE);
            }
            boolean zStartsWith = strE.startsWith("#EXT-X-I-FRAME-STREAM-INF");
            ArrayList arrayList30 = arrayList12;
            if (strE.startsWith("#EXT-X-DEFINE")) {
                String strK7 = k(strE, pattern2, null, map2, c3eVar);
                if (strK7 != null) {
                    n(strK7, map2);
                    map2.put(strK7, l(strE, H1, map2, c3eVar));
                } else {
                    String strL4 = l(strE, i1, map2, c3eVar);
                    n(strL4, map2);
                    String queryParameter = uri.getQueryParameter(strL4);
                    if (queryParameter == null) {
                        throw ParserException.b("QUERYPARAM \"" + strL4 + "\" not found in playlist URI");
                    }
                    map2.put(strL4, queryParameter);
                }
            } else {
                if (strE.equals("#EXT-X-INDEPENDENT-SEGMENTS")) {
                    ArrayList arrayList31 = arrayList5;
                    map = map;
                    arrayList3 = arrayList31;
                    arrayList10 = arrayList10;
                    arrayList6 = arrayList6;
                    arrayList7 = arrayList7;
                    arrayList11 = arrayList11;
                    z2 = zContains;
                    z3 = true;
                } else if (strE.startsWith("#EXT-X-MEDIA")) {
                    arrayList10.add(strE);
                } else if (strE.startsWith("#EXT-X-SESSION-KEY")) {
                    DrmInitData.SchemeData schemeDataC = c(strE, k(strE, S, "identity", map2, c3eVar), map2, c3eVar);
                    if (schemeDataC != null) {
                        String strL5 = l(strE, R, map2, c3eVar);
                        arrayList11.add(new DrmInitData(("SAMPLE-AES-CENC".equals(strL5) || "SAMPLE-AES-CTR".equals(strL5)) ? "cenc" : "cbcs", true, schemeDataC));
                    }
                } else {
                    boolean zStartsWith2 = strE.startsWith("#EXT-X-CONTENT-STEERING");
                    Pattern pattern3 = s;
                    if (zStartsWith2) {
                        if (ijcVar != null) {
                            throw ParserException.b("The #EXT-X-CONTENT-STEERING tag must not appear more than once in a multivariant playlist");
                        }
                        arrayList3 = arrayList5;
                        ijcVar = new ijc(t2j.a0(string2, l(strE, r, map2, c3eVar)), k(strE, pattern3, null, map2, c3eVar));
                    } else if (strE.startsWith("#EXT-X-STREAM-INF") || zStartsWith) {
                        zContains |= strE.contains("CLOSED-CAPTIONS=NONE");
                        int i20 = zStartsWith ? 16384 : 0;
                        int i21 = Integer.parseInt(l(strE, i, Collections.EMPTY_MAP, c3eVar));
                        int i22 = i(strE, d, c3eVar);
                        arrayList7 = arrayList7;
                        arrayList6 = arrayList6;
                        String strK8 = k(strE, l, null, map2, c3eVar);
                        arrayList10 = arrayList10;
                        String strK9 = k(strE, m, null, map2, c3eVar);
                        HashMap map4 = map;
                        String strK10 = k(strE, n, null, map2, c3eVar);
                        if (strK10 != null) {
                            String str9 = va20.a;
                            String[] strArrSplit2 = strK10.split(",", 2)[0].split("/", -1);
                            str2 = strArrSplit2[0];
                            if (strArrSplit2.length > 1) {
                                str3 = strArrSplit2[1];
                                arrayList5 = arrayList5;
                                i5 = 2;
                            } else {
                                i5 = 2;
                            }
                            strV = va20.v(i5, strK9);
                            if (b4l.j(strV, str2)) {
                                if (str2 == null) {
                                    i6 = i20;
                                } else {
                                    if (strK8 != null || str3 == null) {
                                        i6 = i20;
                                    } else {
                                        i6 = i20;
                                        if ((!strK8.equals("PQ") || str3.equals("db1p")) && ((!strK8.equals("SDR") || str3.equals("db2g")) && (!strK8.equals("HLG") || str3.startsWith("db4")))) {
                                        }
                                    }
                                    xz4Var2 = null;
                                }
                                if (strK9 == null && b4l.j(strK9, str2)) {
                                    i7 = 6;
                                    if (!strK9.startsWith("dvhe") || strK9.startsWith("dvh1") || strK9.startsWith("dav1")) {
                                        i8 = 6;
                                        i9 = -1;
                                        i10 = 1;
                                    } else if (str3 == null) {
                                        i9 = -1;
                                        i7 = -1;
                                        i10 = -1;
                                        i8 = -1;
                                    } else if (str3.equals("db1p")) {
                                        i8 = 6;
                                        i9 = -1;
                                        i10 = 2;
                                    } else if (str3.startsWith("db4")) {
                                        i9 = -1;
                                        i10 = 2;
                                        i8 = 7;
                                    } else {
                                        i9 = -1;
                                        i7 = -1;
                                        i10 = -1;
                                        i8 = -1;
                                    }
                                    if (i7 == i9) {
                                        xz4Var = null;
                                    } else {
                                        xz4Var = new xz4(i7, i10, i8, null, -1, -1);
                                    }
                                } else {
                                    xz4Var = null;
                                }
                                if (str2 == null) {
                                    str2 = strV;
                                }
                                strArrA0 = va20.a0(strK9);
                                if (strArrA0.length == 0) {
                                    string = null;
                                } else {
                                    sb = new StringBuilder();
                                    length = strArrA0.length;
                                    i11 = 0;
                                    while (i11 < length) {
                                        str4 = strArrA0[i11];
                                        String[] strArr = strArrA0;
                                        if (2 == b4l.h(b4l.d(str4))) {
                                            if (sb.length() > 0) {
                                                sb.append(",");
                                            }
                                            sb.append(str4);
                                        }
                                        i11++;
                                        strArrA0 = strArr;
                                    }
                                    if (sb.length() > 0) {
                                        string = sb.toString();
                                    } else {
                                        string = null;
                                    }
                                }
                                if (string != null) {
                                    strK9 = d6e.o(str2, ",", string);
                                } else {
                                    strK9 = str2;
                                }
                                xz4Var2 = xz4Var;
                            } else {
                                i6 = i20;
                                xz4Var2 = null;
                            }
                            strK = k(strE, o, null, map2, c3eVar);
                            if (strK != null) {
                                String[] strArrSplit3 = strK.split("x", -1);
                                i13 = Integer.parseInt(strArrSplit3[0]);
                                i12 = Integer.parseInt(strArrSplit3[1]);
                                if (i13 > 0 || i12 <= 0) {
                                    i12 = -1;
                                    i13 = -1;
                                }
                            } else {
                                i12 = -1;
                                i13 = -1;
                            }
                            strK2 = k(strE, p, null, map2, c3eVar);
                            if (strK2 != null) {
                                f2 = Float.parseFloat(strK2);
                            } else {
                                f2 = -1.0f;
                            }
                            String strK11 = k(strE, q, null, map2, c3eVar);
                            float f3 = strK11 != null ? Float.parseFloat(strK11) : -1.0f;
                            String strK12 = k(strE, pattern3, null, map2, c3eVar);
                            String strK13 = k(strE, e, null, map2, c3eVar);
                            String strK14 = k(strE, f, null, map2, c3eVar);
                            String strK15 = k(strE, g, null, map2, c3eVar);
                            String strK16 = k(strE, h, null, map2, c3eVar);
                            String strK17 = k(strE, t, null, map2, c3eVar);
                            if (zStartsWith) {
                                uriA0 = t2j.a0(string2, l(strE, pattern, map2, c3eVar));
                            } else {
                                if (vgeVar.A()) {
                                    throw ParserException.b("#EXT-X-STREAM-INF must be followed by another line");
                                }
                                uriA0 = t2j.a0(string2, m(vgeVar.E(), map2, c3eVar));
                            }
                            uri2 = uriA0;
                            nud nudVar2 = new nud();
                            nudVar2.a = Integer.toString(arrayList5.size());
                            nudVar2.n = b4l.n("application/x-mpegURL");
                            nudVar2.k = strK9;
                            nudVar2.i = i22;
                            nudVar2.j = i21;
                            nudVar2.v = i13;
                            nudVar2.w = i12;
                            nudVar2.a(f2);
                            nudVar2.g = f3;
                            nudVar2.f = i6;
                            nudVar2.G = xz4Var2;
                            arrayList3 = arrayList5;
                            arrayList3.add(new xvf(uri2, new a(nudVar2), strK13, strK14, strK15, strK16, strK12, strK17));
                            map = map4;
                            arrayList4 = (ArrayList) map.get(uri2);
                            if (arrayList4 == null) {
                                arrayList4 = new ArrayList();
                                map.put(uri2, arrayList4);
                            }
                            arrayList4.add(new kwf(i22, i21, strK13, strK14, strK15, strK16));
                        } else {
                            i5 = 2;
                            str2 = null;
                        }
                        str3 = null;
                        strV = va20.v(i5, strK9);
                        if (b4l.j(strV, str2)) {
                            if (str2 == null) {
                                i6 = i20;
                            } else {
                                if (strK8 != null) {
                                    i6 = i20;
                                } else {
                                    i6 = i20;
                                }
                                xz4Var2 = null;
                            }
                            if (strK9 == null) {
                                xz4Var = null;
                            } else {
                                i7 = 6;
                                if (strK9.startsWith("dvhe")) {
                                    i8 = 6;
                                    i9 = -1;
                                    i10 = 1;
                                } else {
                                    i8 = 6;
                                    i9 = -1;
                                    i10 = 1;
                                }
                                if (i7 == i9) {
                                    xz4Var = null;
                                } else {
                                    xz4Var = new xz4(i7, i10, i8, null, -1, -1);
                                }
                            }
                            if (str2 == null) {
                                str2 = strV;
                            }
                            strArrA0 = va20.a0(strK9);
                            if (strArrA0.length == 0) {
                                string = null;
                            } else {
                                sb = new StringBuilder();
                                length = strArrA0.length;
                                i11 = 0;
                                while (i11 < length) {
                                    str4 = strArrA0[i11];
                                    String[] strArr2 = strArrA0;
                                    if (2 == b4l.h(b4l.d(str4))) {
                                        if (sb.length() > 0) {
                                            sb.append(",");
                                        }
                                        sb.append(str4);
                                    }
                                    i11++;
                                    strArrA0 = strArr2;
                                }
                                if (sb.length() > 0) {
                                    string = sb.toString();
                                } else {
                                    string = null;
                                }
                            }
                            if (string != null) {
                                strK9 = d6e.o(str2, ",", string);
                            } else {
                                strK9 = str2;
                            }
                            xz4Var2 = xz4Var;
                        } else {
                            i6 = i20;
                            xz4Var2 = null;
                        }
                        strK = k(strE, o, null, map2, c3eVar);
                        if (strK != null) {
                            String[] strArrSplit4 = strK.split("x", -1);
                            i13 = Integer.parseInt(strArrSplit4[0]);
                            i12 = Integer.parseInt(strArrSplit4[1]);
                            if (i13 > 0) {
                                i12 = -1;
                                i13 = -1;
                            } else {
                                i12 = -1;
                                i13 = -1;
                            }
                        } else {
                            i12 = -1;
                            i13 = -1;
                        }
                        strK2 = k(strE, p, null, map2, c3eVar);
                        if (strK2 != null) {
                            f2 = Float.parseFloat(strK2);
                        } else {
                            f2 = -1.0f;
                        }
                        String strK18 = k(strE, q, null, map2, c3eVar);
                        if (strK18 != null) {
                        }
                        String strK19 = k(strE, pattern3, null, map2, c3eVar);
                        String strK110 = k(strE, e, null, map2, c3eVar);
                        String strK111 = k(strE, f, null, map2, c3eVar);
                        String strK112 = k(strE, g, null, map2, c3eVar);
                        String strK113 = k(strE, h, null, map2, c3eVar);
                        String strK114 = k(strE, t, null, map2, c3eVar);
                        if (zStartsWith) {
                            uriA0 = t2j.a0(string2, l(strE, pattern, map2, c3eVar));
                        } else {
                            if (vgeVar.A()) {
                                throw ParserException.b("#EXT-X-STREAM-INF must be followed by another line");
                            }
                            uriA0 = t2j.a0(string2, m(vgeVar.E(), map2, c3eVar));
                        }
                        uri2 = uriA0;
                        nud nudVar3 = new nud();
                        nudVar3.a = Integer.toString(arrayList5.size());
                        nudVar3.n = b4l.n("application/x-mpegURL");
                        nudVar3.k = strK9;
                        nudVar3.i = i22;
                        nudVar3.j = i21;
                        nudVar3.v = i13;
                        nudVar3.w = i12;
                        nudVar3.a(f2);
                        nudVar3.g = f3;
                        nudVar3.f = i6;
                        nudVar3.G = xz4Var2;
                        arrayList3 = arrayList5;
                        arrayList3.add(new xvf(uri2, new a(nudVar3), strK110, strK111, strK112, strK113, strK19, strK114));
                        map = map4;
                        arrayList4 = (ArrayList) map.get(uri2);
                        if (arrayList4 == null) {
                            arrayList4 = new ArrayList();
                            map.put(uri2, arrayList4);
                        }
                        arrayList4.add(new kwf(i22, i21, strK110, strK111, strK112, strK113));
                    }
                    z2 = zContains;
                    z3 = z4;
                }
                HashMap map5 = map;
                arrayList5 = arrayList3;
                map = map5;
                arrayList9 = arrayList13;
                arrayList8 = arrayList29;
                arrayList12 = arrayList30;
                arrayList11 = arrayList11;
                arrayList7 = arrayList7;
                arrayList6 = arrayList6;
                arrayList10 = arrayList10;
            }
            arrayList3 = arrayList5;
            z2 = zContains;
            z3 = z4;
            HashMap map6 = map;
            arrayList5 = arrayList3;
            map = map6;
            arrayList9 = arrayList13;
            arrayList8 = arrayList29;
            arrayList12 = arrayList30;
            arrayList11 = arrayList11;
            arrayList7 = arrayList7;
            arrayList6 = arrayList6;
            arrayList10 = arrayList10;
        }
    }

    public static boolean g(String str, Pattern pattern, c3e c3eVar) {
        int i2 = c3e.c;
        Matcher matcherA = c3eVar.a(str, pattern);
        if (matcherA.find()) {
            return "YES".equals(matcherA.group(1));
        }
        return false;
    }

    public static double h(String str, Pattern pattern, double d3, c3e c3eVar) {
        int i2 = c3e.c;
        Matcher matcherA = c3eVar.a(str, pattern);
        if (!matcherA.find()) {
            return d3;
        }
        String strGroup = matcherA.group(1);
        strGroup.getClass();
        return Double.parseDouble(strGroup);
    }

    public static int i(String str, Pattern pattern, c3e c3eVar) {
        int i2 = c3e.c;
        Matcher matcherA = c3eVar.a(str, pattern);
        if (!matcherA.find()) {
            return -1;
        }
        String strGroup = matcherA.group(1);
        strGroup.getClass();
        return Integer.parseInt(strGroup);
    }

    public static long j(String str, Pattern pattern, c3e c3eVar) {
        int i2 = c3e.c;
        Matcher matcherA = c3eVar.a(str, pattern);
        if (!matcherA.find()) {
            return -1L;
        }
        String strGroup = matcherA.group(1);
        strGroup.getClass();
        return Long.parseLong(strGroup);
    }

    public static String k(String str, Pattern pattern, String str2, Map map, c3e c3eVar) {
        int i2 = c3e.c;
        Matcher matcherA = c3eVar.a(str, pattern);
        if (matcherA.find()) {
            str2 = matcherA.group(1);
            str2.getClass();
        }
        return (map.isEmpty() || str2 == null) ? str2 : m(str2, map, c3eVar);
    }

    public static String l(String str, Pattern pattern, Map map, c3e c3eVar) throws ParserException {
        String strK = k(str, pattern, null, map, c3eVar);
        if (strK != null) {
            return strK;
        }
        throw ParserException.b("Couldn't match " + pattern.pattern() + " in " + str);
    }

    public static String m(String str, Map map, c3e c3eVar) {
        int i2 = c3e.c;
        Matcher matcherA = c3eVar.a(str, c2);
        StringBuffer stringBuffer = new StringBuffer();
        while (matcherA.find()) {
            String strGroup = matcherA.group(1);
            if (map.containsKey(strGroup)) {
                matcherA.appendReplacement(stringBuffer, Matcher.quoteReplacement((String) map.get(strGroup)));
            }
        }
        matcherA.appendTail(stringBuffer);
        return stringBuffer.toString();
    }

    public static void n(String str, HashMap map) throws ParserException {
        if (map.containsKey(str)) {
            throw ParserException.b("duplicate variable name \"" + str + "\"");
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0049 A[Catch: all -> 0x009b, TryCatch #0 {all -> 0x009b, blocks: (B:3:0x0019, B:5:0x0022, B:7:0x002a, B:10:0x0033, B:31:0x0072, B:33:0x0078, B:36:0x0083, B:38:0x008b, B:43:0x009d, B:45:0x00a5, B:47:0x00ad, B:49:0x00b5, B:51:0x00bd, B:53:0x00c5, B:55:0x00cd, B:57:0x00d5, B:60:0x00de, B:61:0x00e2, B:66:0x0100, B:67:0x0106, B:13:0x003a, B:15:0x0040, B:19:0x0049, B:22:0x0052, B:24:0x005b, B:26:0x0061, B:28:0x0067, B:29:0x006c), top: B:70:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x0052 A[Catch: all -> 0x009b, LOOP:2: B:17:0x0046->B:22:0x0052, LOOP_END, TryCatch #0 {all -> 0x009b, blocks: (B:3:0x0019, B:5:0x0022, B:7:0x002a, B:10:0x0033, B:31:0x0072, B:33:0x0078, B:36:0x0083, B:38:0x008b, B:43:0x009d, B:45:0x00a5, B:47:0x00ad, B:49:0x00b5, B:51:0x00bd, B:53:0x00c5, B:55:0x00cd, B:57:0x00d5, B:60:0x00de, B:61:0x00e2, B:66:0x0100, B:67:0x0106, B:13:0x003a, B:15:0x0040, B:19:0x0049, B:22:0x0052, B:24:0x005b, B:26:0x0061, B:28:0x0067, B:29:0x006c), top: B:70:0x0019 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x0059 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x0051 A[SYNTHETIC] */
    @Override // defpackage.gpp
    public final Object d(Uri uri, f98 f98Var) throws ParserException {
        int i2;
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(f98Var));
        ArrayDeque arrayDeque = new ArrayDeque();
        c3e c3eVar = new c3e(16, 0.75f, true, (byte) 1);
        try {
            int i3 = bufferedReader.read();
            boolean zO = false;
            if (i3 == 239) {
                if (bufferedReader.read() == 187 && bufferedReader.read() == 191) {
                    i3 = bufferedReader.read();
                    while (i3 != -1) {
                        i3 = bufferedReader.read();
                    }
                    i2 = 0;
                    while (true) {
                        if (i2 < 7) {
                            while (i3 != -1) {
                                i3 = bufferedReader.read();
                            }
                            zO = va20.O(i3);
                            break;
                        }
                        if (i3 != "#EXTM3U".charAt(i2)) {
                            break;
                            break;
                        }
                        i3 = bufferedReader.read();
                        i2++;
                    }
                }
            } else {
                while (i3 != -1 && Character.isWhitespace(i3)) {
                    i3 = bufferedReader.read();
                }
                i2 = 0;
                while (true) {
                    if (i2 < 7) {
                        while (i3 != -1 && Character.isWhitespace(i3) && !va20.O(i3)) {
                            i3 = bufferedReader.read();
                        }
                        zO = va20.O(i3);
                        break;
                    }
                    if (i3 != "#EXTM3U".charAt(i2)) {
                        break;
                    }
                    i3 = bufferedReader.read();
                    i2++;
                }
            }
            if (!zO) {
                throw ParserException.b("Input does not start with the #EXTM3U header.");
            }
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    va20.h(bufferedReader);
                    throw ParserException.b("Failed to parse the playlist, could not identify any tags.");
                }
                String strTrim = line.trim();
                if (!strTrim.isEmpty()) {
                    if (strTrim.startsWith("#EXT-X-STREAM-INF")) {
                        arrayDeque.add(strTrim);
                        yvf yvfVarF = f(new vge(arrayDeque, bufferedReader), uri, c3eVar);
                        va20.h(bufferedReader);
                        return yvfVarF;
                    }
                    if (!strTrim.startsWith("#EXT-X-TARGETDURATION") && !strTrim.startsWith("#EXT-X-MEDIA-SEQUENCE") && !strTrim.startsWith("#EXTINF") && !strTrim.startsWith("#EXT-X-KEY") && !strTrim.startsWith("#EXT-X-BYTERANGE") && !strTrim.equals("#EXT-X-DISCONTINUITY") && !strTrim.equals("#EXT-X-DISCONTINUITY-SEQUENCE") && !strTrim.equals("#EXT-X-ENDLIST")) {
                        arrayDeque.add(strTrim);
                    }
                    arrayDeque.add(strTrim);
                    uvf uvfVarE = e(this.b, this.c, new vge(arrayDeque, bufferedReader), uri, c3eVar);
                    va20.h(bufferedReader);
                    return uvfVarE;
                }
            }
        } catch (Throwable th) {
            va20.h(bufferedReader);
            throw th;
        }
    }
}
