package defpackage;

import android.util.Pair;
import android.util.SparseArray;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.ParserException;
import androidx.media3.common.a;
import ch.qos.logback.core.net.SyslogConstants;
import io.netty.handler.codec.http.HttpConstants;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class lm8 {
    public final byte[] a;
    public final ArrayDeque b;
    public byte c;
    public int d;
    public long e;
    public final Object f;
    public Object g;

    public lm8(byte b) {
        switch (b) {
            case 1:
                this.a = new byte[8];
                this.b = new ArrayDeque();
                this.f = new dd20((byte) 1);
                break;
            default:
                this.a = new byte[8];
                this.b = new ArrayDeque();
                this.f = new dd20((byte) 0);
                break;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:167:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:312:0x0479  */
    /* JADX WARN: Code duplicated, block: B:462:0x06cd A[PHI: r3 r13 r28 r29
  0x06cd: PHI (r3v111 java.util.List) = (r3v75 java.util.List), (r3v79 java.util.List), (r3v103 java.util.List), (r3v113 java.util.List) binds: [B:509:0x0852, B:503:0x0830, B:474:0x0713, B:461:0x06cb] A[DONT_GENERATE, DONT_INLINE]
  0x06cd: PHI (r13v42 java.lang.String) = (r13v25 java.lang.String), (r13v28 java.lang.String), (r13v35 java.lang.String), (r13v43 java.lang.String) binds: [B:509:0x0852, B:503:0x0830, B:474:0x0713, B:461:0x06cb] A[DONT_GENERATE, DONT_INLINE]
  0x06cd: PHI (r28v48 java.lang.String) = (r28v17 java.lang.String), (r28v19 java.lang.String), (r28v37 java.lang.String), (r28v49 java.lang.String) binds: [B:509:0x0852, B:503:0x0830, B:474:0x0713, B:461:0x06cb] A[DONT_GENERATE, DONT_INLINE]
  0x06cd: PHI (r29v48 int) = (r29v17 int), (r29v19 int), (r29v37 int), (r29v49 int) binds: [B:509:0x0852, B:503:0x0830, B:474:0x0713, B:461:0x06cb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:466:0x06d8 A[PHI: r3 r5 r13 r28 r29
  0x06d8: PHI (r3v107 java.util.List) = (r3v103 java.util.List), (r3v113 java.util.List) binds: [B:474:0x0713, B:461:0x06cb] A[DONT_GENERATE, DONT_INLINE]
  0x06d8: PHI (r5v146 int) = (r5v144 int), (r5v148 int) binds: [B:474:0x0713, B:461:0x06cb] A[DONT_GENERATE, DONT_INLINE]
  0x06d8: PHI (r13v40 java.lang.String) = (r13v35 java.lang.String), (r13v43 java.lang.String) binds: [B:474:0x0713, B:461:0x06cb] A[DONT_GENERATE, DONT_INLINE]
  0x06d8: PHI (r28v44 java.lang.String) = (r28v37 java.lang.String), (r28v49 java.lang.String) binds: [B:474:0x0713, B:461:0x06cb] A[DONT_GENERATE, DONT_INLINE]
  0x06d8: PHI (r29v44 int) = (r29v37 int), (r29v49 int) binds: [B:474:0x0713, B:461:0x06cb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:631:0x0b4d  */
    /* JADX WARN: Code duplicated, block: B:633:0x0b5c  */
    /* JADX WARN: Code duplicated, block: B:634:0x0b63  */
    /* JADX WARN: Code duplicated, block: B:638:0x0b6f  */
    /* JADX WARN: Code duplicated, block: B:639:0x0b72  */
    /* JADX WARN: Code duplicated, block: B:642:0x0b83  */
    /* JADX WARN: Code duplicated, block: B:643:0x0b93  */
    /* JADX WARN: Code duplicated, block: B:645:0x0b99  */
    /* JADX WARN: Code duplicated, block: B:647:0x0b9d  */
    /* JADX WARN: Code duplicated, block: B:649:0x0ba2  */
    /* JADX WARN: Code duplicated, block: B:652:0x0baa  */
    /* JADX WARN: Code duplicated, block: B:654:0x0baf  */
    /* JADX WARN: Code duplicated, block: B:657:0x0bb6  */
    /* JADX WARN: Code duplicated, block: B:661:0x0bc5  */
    /* JADX WARN: Code duplicated, block: B:663:0x0bc9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:666:0x0bce  */
    /* JADX WARN: Code duplicated, block: B:670:0x0bde  */
    /* JADX WARN: Code duplicated, block: B:672:0x0be7 A[PHI: r5
  0x0be7: PHI (r5v175 int) = (r5v149 int), (r5v150 int) binds: [B:671:0x0be5, B:674:0x0bec] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:673:0x0bea  */
    /* JADX WARN: Code duplicated, block: B:678:0x0bf3  */
    /* JADX WARN: Code duplicated, block: B:679:0x0bf6  */
    /* JADX WARN: Code duplicated, block: B:681:0x0bfa  */
    /* JADX WARN: Code duplicated, block: B:682:0x0bfd  */
    /* JADX WARN: Code duplicated, block: B:685:0x0c05  */
    /* JADX WARN: Code duplicated, block: B:705:0x0cbb  */
    /* JADX WARN: Code duplicated, block: B:708:0x0cc8  */
    /* JADX WARN: Code duplicated, block: B:711:0x0cdb  */
    /* JADX WARN: Code duplicated, block: B:714:0x0ce0  */
    /* JADX WARN: Code duplicated, block: B:733:0x0d2d  */
    /* JADX WARN: Code duplicated, block: B:735:0x0d45  */
    /* JADX WARN: Code duplicated, block: B:737:0x0d4b  */
    /* JADX WARN: Code duplicated, block: B:752:0x0d76  */
    /* JADX WARN: Code duplicated, block: B:757:0x0d8a  */
    /* JADX WARN: Code duplicated, block: B:758:0x0d8d  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v59 */
    /* JADX WARN: Type inference failed for: r1v60 */
    /* JADX WARN: Type inference failed for: r1v64 */
    /* JADX WARN: Type inference failed for: r6v50 */
    /* JADX WARN: Type inference failed for: r6v51, types: [java.lang.Exception] */
    /* JADX WARN: Type inference failed for: r6v52 */
    /* JADX WARN: Type inference failed for: r6v60 */
    /* JADX WARN: Type inference failed for: r6v70 */
    /* JADX WARN: Type inference failed for: r6v71, types: [java.lang.Exception] */
    /* JADX WARN: Type inference failed for: r6v72, types: [long] */
    /* JADX WARN: Type inference failed for: r7v120 */
    /* JADX WARN: Type inference failed for: r7v121 */
    public boolean a(d7c d7cVar) throws ParserException {
        boolean z;
        boolean z2;
        int i;
        String str;
        int i2;
        int iA;
        String str2;
        byte b;
        byte b2;
        List listSingletonList;
        int iD;
        ?? r6;
        String str3;
        int i3;
        String str4;
        String str5;
        ?? Q;
        Pair pair;
        String str6;
        String str7;
        String str8;
        int i4;
        int i5;
        int i6;
        List list;
        int i7;
        int i8;
        String str9;
        int i9;
        int i10;
        List listZ;
        int iD2;
        int i11;
        String str10;
        int i12;
        nud nudVar;
        int i13;
        int i14;
        float f;
        int i15;
        int i16;
        int i17;
        byte[] bArr;
        String str11;
        int iIntValue;
        int i18;
        int i19;
        int i20;
        int i21;
        String str12;
        String str13;
        i860 i860VarA;
        int i22;
        dd20 dd20Var = (dd20) this.f;
        ((ecf) this.g).getClass();
        while (true) {
            ArrayDeque arrayDeque = this.b;
            km8 km8Var = (km8) arrayDeque.peek();
            int i23 = 0;
            int i24 = 8;
            if (km8Var != null && d7cVar.getPosition() >= km8Var.b) {
                ecf ecfVar = (ecf) this.g;
                int i25 = ((km8) arrayDeque.pop()).a;
                nmk nmkVar = (nmk) ecfVar.c;
                Map map = nmk.w0;
                SparseArray sparseArray = nmkVar.F;
                SparseArray sparseArray2 = nmkVar.c;
                nmkVar.q0.getClass();
                if (i25 == 128) {
                    jmk jmkVar = nmkVar.A;
                    jmkVar.getClass();
                    if (jmkVar.f != null || (str2 = jmkVar.h) == null) {
                        return true;
                    }
                    jmkVar.f = str2;
                    String str14 = jmkVar.i;
                    if (str14 == null) {
                        return true;
                    }
                    jmkVar.g = str14;
                    return true;
                }
                if (i25 == 160) {
                    if (nmkVar.V != 2) {
                        return true;
                    }
                    mmk mmkVar = (mmk) sparseArray2.get(nmkVar.b0);
                    mmkVar.d0.getClass();
                    if (nmkVar.g0 > 0 && "A_OPUS".equals(mmkVar.c)) {
                        lop lopVar = nmkVar.r;
                        byte[] bArrArray = ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(nmkVar.g0).array();
                        lopVar.getClass();
                        lopVar.K(bArrArray.length, bArrArray);
                    }
                    int i26 = 0;
                    for (int i27 = 0; i27 < nmkVar.Z; i27++) {
                        i26 += nmkVar.a0[i27];
                    }
                    int i28 = 0;
                    while (i28 < nmkVar.Z) {
                        long j = nmkVar.W + ((long) ((mmkVar.g * i28) / 1000));
                        int i29 = nmkVar.d0;
                        if (i28 == 0 && !nmkVar.f0) {
                            i29 |= 1;
                        }
                        int i30 = nmkVar.a0[i28];
                        int i31 = i26 - i30;
                        nmkVar.i(mmkVar, j, i29, i30, i31);
                        i28++;
                        i26 = i31;
                    }
                    nmkVar.V = (byte) 0;
                    return true;
                }
                String str15 = "video/webm";
                if (i25 != 174) {
                    if (i25 == 17849) {
                        while (i23 < sparseArray2.size()) {
                            nmkVar.q((mmk) sparseArray2.valueAt(i23));
                            i23++;
                        }
                    } else {
                        if (i25 == 19899) {
                            int i32 = nmkVar.D;
                            if (i32 != -1) {
                                long j2 = nmkVar.E;
                                if (j2 != -1) {
                                    if (i32 == 475249515) {
                                        nmkVar.N = j2;
                                        return true;
                                    }
                                    if (i32 == 374648427) {
                                        nmkVar.P = j2;
                                        return true;
                                    }
                                }
                            }
                            throw ParserException.a("Mandatory element SeekID or SeekPosition not found", null);
                        }
                        if (i25 == 25152) {
                            nmkVar.h(i25);
                            mmk mmkVar2 = nmkVar.B;
                            if (mmkVar2.j) {
                                if (mmkVar2.l == null) {
                                    throw ParserException.a("Encrypted Track found but ContentEncKeyID was not found", null);
                                }
                                mmkVar2.n = new DrmInitData(null, true, new DrmInitData.SchemeData(gs3.a, null, "video/webm", nmkVar.B.l.b));
                                return true;
                            }
                        } else if (i25 == 28032) {
                            nmkVar.h(i25);
                            mmk mmkVar3 = nmkVar.B;
                            if (mmkVar3.j && mmkVar3.k != null) {
                                throw ParserException.a("Combining encryption and compression is not supported", null);
                            }
                        } else if (i25 == 357149030) {
                            if (nmkVar.v == -9223372036854775807L) {
                                nmkVar.v = 1000000L;
                            }
                            long j3 = nmkVar.w;
                            if (j3 != -9223372036854775807L) {
                                nmkVar.x = nmkVar.p(j3);
                                return true;
                            }
                        } else if (i25 == 374648427) {
                            if (sparseArray2.size() == 0) {
                                throw ParserException.a("No valid tracks were found", null);
                            }
                            ?? r1 = !nmkVar.e || nmkVar.N == -1 || nmkVar.C;
                            int i33 = -1;
                            int i34 = -1;
                            int i35 = -1;
                            int i36 = -1;
                            for (int i37 = 0; i37 < sparseArray2.size(); i37++) {
                                mmk mmkVar4 = (mmk) sparseArray2.valueAt(i37);
                                int i38 = mmkVar4.f;
                                if (i38 == 2) {
                                    if (mmkVar4.b0) {
                                        i33 = mmkVar4.d;
                                    }
                                    if (i34 == -1) {
                                        i34 = mmkVar4.d;
                                    }
                                } else if (i38 == 1) {
                                    if (mmkVar4.b0) {
                                        i35 = mmkVar4.d;
                                    }
                                    if (i36 == -1) {
                                        i36 = mmkVar4.d;
                                    }
                                }
                                if (r1 != false && !mmkVar4.X) {
                                    nmkVar.q(mmkVar4);
                                    mmkVar4.d0.getClass();
                                    jbz jbzVar = mmkVar4.d0;
                                    a aVar = mmkVar4.e0;
                                    aVar.getClass();
                                    jbzVar.d(aVar);
                                }
                            }
                            if (i33 != -1) {
                                nmkVar.L = i33;
                            } else if (i34 != -1) {
                                nmkVar.L = i34;
                            } else if (i35 != -1) {
                                nmkVar.L = i35;
                            } else if (i36 != -1) {
                                nmkVar.L = i36;
                            } else {
                                nmkVar.L = sparseArray2.size() > 0 ? ((mmk) sparseArray2.valueAt(0)).d : -1;
                            }
                            nmkVar.S = true;
                            if (nmkVar.R != -1) {
                                nmkVar.m();
                            }
                            if (r1 != false) {
                                nmkVar.l();
                                return true;
                            }
                        } else if (i25 != 475249515) {
                            if (i25 == 182) {
                                jmk jmkVar2 = nmkVar.A;
                                jmkVar2.getClass();
                                long j4 = jmkVar2.a;
                                if (j4 != 0) {
                                    nmkVar.d.put(j4, jmkVar2);
                                }
                                nmkVar.A = null;
                                return true;
                            }
                            if (i25 == 183 && !nmkVar.C) {
                                nmkVar.g(i25);
                                if (nmkVar.H != -9223372036854775807L && (i22 = nmkVar.I) != -1 && nmkVar.J != -1) {
                                    List arrayList = (List) sparseArray.get(i22);
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                        sparseArray.put(nmkVar.I, arrayList);
                                    }
                                    arrayList.add(new kmk(nmkVar.H, nmkVar.u + nmkVar.J, nmkVar.K));
                                    return true;
                                }
                            }
                        } else if (!nmkVar.C) {
                            int i39 = 0;
                            while (true) {
                                if (i39 < sparseArray.size()) {
                                    if (((List) sparseArray.valueAt(i39)).isEmpty()) {
                                        i39++;
                                    } else if (nmkVar.x != -9223372036854775807L) {
                                        for (int i40 = 0; i40 < sparseArray.size(); i40++) {
                                            Collections.sort((List) sparseArray.valueAt(i40));
                                        }
                                        nmkVar.q0.m(new lmk(sparseArray, nmkVar.x, nmkVar.L, nmkVar.u, nmkVar.t));
                                    }
                                }
                                nmkVar.q0.m(new yw2(nmkVar.x));
                            }
                            nmkVar.C = true;
                            nmkVar.G = false;
                            while (i23 < sparseArray2.size()) {
                                mmk mmkVar5 = (mmk) sparseArray2.valueAt(i23);
                                if (!mmkVar5.X) {
                                    nmkVar.q(mmkVar5);
                                    mmkVar5.d0.getClass();
                                    jbz jbzVar2 = mmkVar5.d0;
                                    a aVar2 = mmkVar5.e0;
                                    aVar2.getClass();
                                    jbzVar2.d(aVar2);
                                }
                                i23++;
                            }
                            nmkVar.l();
                            return true;
                        }
                    }
                    return true;
                }
                mmk mmkVar6 = nmkVar.B;
                mmkVar6.getClass();
                String str16 = mmkVar6.c;
                if (str16 == null) {
                    throw ParserException.a("CodecId is missing in TrackEntry element", null);
                }
                switch (str16.hashCode()) {
                    case -2095576542:
                        if (str16.equals("V_MPEG4/ISO/AP")) {
                            b = 0;
                        } else {
                            b = -1;
                        }
                        break;
                    case -2095575984:
                        if (str16.equals("V_MPEG4/ISO/SP")) {
                            b = 1;
                        } else {
                            b = -1;
                        }
                        break;
                    case -1985379776:
                        if (str16.equals("A_MS/ACM")) {
                            b = 2;
                        } else {
                            b = -1;
                        }
                        break;
                    case -1784763192:
                        if (str16.equals("A_TRUEHD")) {
                            b = 3;
                        } else {
                            b = -1;
                        }
                        break;
                    case -1730367663:
                        if (str16.equals("A_VORBIS")) {
                            b = 4;
                        } else {
                            b = -1;
                        }
                        break;
                    case -1482641358:
                        if (str16.equals("A_MPEG/L2")) {
                            b = 5;
                        } else {
                            b = -1;
                        }
                        break;
                    case -1482641357:
                        if (str16.equals("A_MPEG/L3")) {
                            b = 6;
                        } else {
                            b = -1;
                        }
                        break;
                    case -1373388978:
                        if (str16.equals("V_MS/VFW/FOURCC")) {
                            b = 7;
                        } else {
                            b = -1;
                        }
                        break;
                    case -933872740:
                        if (str16.equals("S_DVBSUB")) {
                            b = 8;
                        } else {
                            b = -1;
                        }
                        break;
                    case -538363189:
                        if (str16.equals("V_MPEG4/ISO/ASP")) {
                            b = 9;
                        } else {
                            b = -1;
                        }
                        break;
                    case -538363109:
                        if (str16.equals("V_MPEG4/ISO/AVC")) {
                            b = 10;
                        } else {
                            b = -1;
                        }
                        break;
                    case -425012669:
                        if (str16.equals("S_VOBSUB")) {
                            b = 11;
                        } else {
                            b = -1;
                        }
                        break;
                    case -356037306:
                        if (str16.equals("A_DTS/LOSSLESS")) {
                            b = 12;
                        } else {
                            b = -1;
                        }
                        break;
                    case 62923557:
                        if (str16.equals("A_AAC")) {
                            b = HttpConstants.CR;
                        } else {
                            b = -1;
                        }
                        break;
                    case 62923603:
                        if (str16.equals("A_AC3")) {
                            b = 14;
                        } else {
                            b = -1;
                        }
                        break;
                    case 62927045:
                        if (str16.equals("A_DTS")) {
                            b = 15;
                        } else {
                            b = -1;
                        }
                        break;
                    case 82318131:
                        if (str16.equals("V_AV1")) {
                            b = 16;
                        } else {
                            b = -1;
                        }
                        break;
                    case 82338133:
                        if (str16.equals("V_VP8")) {
                            b = 17;
                        } else {
                            b = -1;
                        }
                        break;
                    case 82338134:
                        if (str16.equals("V_VP9")) {
                            b = 18;
                        } else {
                            b = -1;
                        }
                        break;
                    case 99146302:
                        if (str16.equals("S_HDMV/PGS")) {
                            b = 19;
                        } else {
                            b = -1;
                        }
                        break;
                    case 444813526:
                        if (str16.equals("V_THEORA")) {
                            b = 20;
                        } else {
                            b = -1;
                        }
                        break;
                    case 542569478:
                        if (str16.equals("A_DTS/EXPRESS")) {
                            b = 21;
                        } else {
                            b = -1;
                        }
                        break;
                    case 635596514:
                        if (str16.equals("A_PCM/FLOAT/IEEE")) {
                            b = 22;
                        } else {
                            b = -1;
                        }
                        break;
                    case 725948237:
                        if (str16.equals("A_PCM/INT/BIG")) {
                            b = 23;
                        } else {
                            b = -1;
                        }
                        break;
                    case 725957860:
                        if (str16.equals("A_PCM/INT/LIT")) {
                            b = 24;
                        } else {
                            b = -1;
                        }
                        break;
                    case 738597099:
                        if (str16.equals("S_TEXT/ASS")) {
                            b = 25;
                        } else {
                            b = -1;
                        }
                        break;
                    case 738614379:
                        if (str16.equals("S_TEXT/SSA")) {
                            b = 26;
                        } else {
                            b = -1;
                        }
                        break;
                    case 855502857:
                        if (str16.equals("V_MPEGH/ISO/HEVC")) {
                            b = 27;
                        } else {
                            b = -1;
                        }
                        break;
                    case 1045209816:
                        if (str16.equals("S_TEXT/WEBVTT")) {
                            b = 28;
                        } else {
                            b = -1;
                        }
                        break;
                    case 1422270023:
                        if (str16.equals("S_TEXT/UTF8")) {
                            b = 29;
                        } else {
                            b = -1;
                        }
                        break;
                    case 1809237540:
                        if (str16.equals("V_MPEG2")) {
                            b = 30;
                        } else {
                            b = -1;
                        }
                        break;
                    case 1950640843:
                        if (str16.equals("A_ALAC")) {
                            b = 31;
                        } else {
                            b = -1;
                        }
                        break;
                    case 1950749482:
                        if (str16.equals("A_EAC3")) {
                            b = HttpConstants.SP;
                        } else {
                            b = -1;
                        }
                        break;
                    case 1950789798:
                        if (str16.equals("A_FLAC")) {
                            b = 33;
                        } else {
                            b = -1;
                        }
                        break;
                    case 1951062397:
                        if (str16.equals("A_OPUS")) {
                            b = HttpConstants.DOUBLE_QUOTE;
                        } else {
                            b = -1;
                        }
                        break;
                    default:
                        b = -1;
                        break;
                }
                switch (b) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                    case 7:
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
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                    case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                    case ct10.CITYID_FIELD_NUMBER /* 26 */:
                    case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                    case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                    case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                    case 30:
                    case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                    case 32:
                    case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                    case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                        int i41 = mmkVar6.d;
                        switch (str16) {
                            case "V_MPEG4/ISO/AP":
                                b2 = 0;
                                break;
                            case "V_MPEG4/ISO/SP":
                                b2 = 1;
                                break;
                            case "A_MS/ACM":
                                b2 = 2;
                                break;
                            case "A_TRUEHD":
                                b2 = 3;
                                break;
                            case "A_VORBIS":
                                b2 = 4;
                                break;
                            case "A_MPEG/L2":
                                b2 = 5;
                                break;
                            case "A_MPEG/L3":
                                b2 = 6;
                                break;
                            case "V_MS/VFW/FOURCC":
                                b2 = 7;
                                break;
                            case "S_DVBSUB":
                                b2 = 8;
                                break;
                            case "V_MPEG4/ISO/ASP":
                                b2 = 9;
                                break;
                            case "V_MPEG4/ISO/AVC":
                                b2 = 10;
                                break;
                            case "S_VOBSUB":
                                b2 = 11;
                                break;
                            case "A_DTS/LOSSLESS":
                                b2 = 12;
                                break;
                            case "A_AAC":
                                b2 = HttpConstants.CR;
                                break;
                            case "A_AC3":
                                b2 = 14;
                                break;
                            case "A_DTS":
                                b2 = 15;
                                break;
                            case "V_AV1":
                                b2 = 16;
                                break;
                            case "V_VP8":
                                b2 = 17;
                                break;
                            case "V_VP9":
                                b2 = 18;
                                break;
                            case "S_HDMV/PGS":
                                b2 = 19;
                                break;
                            case "V_THEORA":
                                b2 = 20;
                                break;
                            case "A_DTS/EXPRESS":
                                b2 = 21;
                                break;
                            case "A_PCM/FLOAT/IEEE":
                                b2 = 22;
                                break;
                            case "A_PCM/INT/BIG":
                                b2 = 23;
                                break;
                            case "A_PCM/INT/LIT":
                                b2 = 24;
                                break;
                            case "S_TEXT/ASS":
                                b2 = 25;
                                break;
                            case "S_TEXT/SSA":
                                b2 = 26;
                                break;
                            case "V_MPEGH/ISO/HEVC":
                                b2 = 27;
                                break;
                            case "S_TEXT/WEBVTT":
                                b2 = 28;
                                break;
                            case "S_TEXT/UTF8":
                                b2 = 29;
                                break;
                            case "V_MPEG2":
                                b2 = 30;
                                break;
                            case "A_ALAC":
                                b2 = 31;
                                break;
                            case "A_EAC3":
                                b2 = HttpConstants.SP;
                                break;
                            case "A_FLAC":
                                b2 = 33;
                                break;
                            case "A_OPUS":
                                b2 = HttpConstants.DOUBLE_QUOTE;
                                break;
                            default:
                                b2 = -1;
                                break;
                        }
                        String str17 = "video/x-unknown";
                        switch (b2) {
                            case 0:
                            case 1:
                            case 9:
                                i41 = i41;
                                str15 = "video/webm";
                                byte[] bArr2 = mmkVar6.m;
                                str17 = "video/mp4v-es";
                                listSingletonList = bArr2 == null ? null : Collections.singletonList(bArr2);
                                str5 = str17;
                                iD = -1;
                                i3 = -1;
                                i7 = -1;
                                i9 = -1;
                                i4 = -1;
                                i5 = -1;
                                i10 = -1;
                                str7 = null;
                                if (mmkVar6.P != null) {
                                    i11 = i3;
                                    i860VarA = i860.a(new lop(mmkVar6.P));
                                    if (i860VarA != null) {
                                        str10 = "video/dolby-vision";
                                        str7 = i860VarA.b;
                                    }
                                    boolean z3 = mmkVar6.b0;
                                    if (mmkVar6.a0) {
                                        i12 = 2;
                                    } else {
                                        i12 = 0;
                                    }
                                    int i42 = (z3 ? 1 : 0) | i12;
                                    nudVar = new nud();
                                    if (b4l.i(str10)) {
                                        nudVar.I = mmkVar6.Q;
                                        nudVar.J = mmkVar6.S;
                                        nudVar.K = mmkVar6.T;
                                        nudVar.L = iD;
                                    } else if (b4l.m(str10)) {
                                        if (mmkVar6.t == 0) {
                                            i20 = mmkVar6.r;
                                            i13 = -1;
                                            if (i20 == -1) {
                                                i20 = mmkVar6.o;
                                            }
                                            mmkVar6.r = i20;
                                            i21 = mmkVar6.s;
                                            if (i21 == -1) {
                                                i21 = mmkVar6.p;
                                            }
                                            mmkVar6.s = i21;
                                        } else {
                                            i13 = -1;
                                        }
                                        i14 = mmkVar6.r;
                                        if (i14 != i13 || (i19 = mmkVar6.s) == i13) {
                                            f = -1.0f;
                                        } else {
                                            f = (mmkVar6.p * i14) / (mmkVar6.o * i19);
                                        }
                                        if (i4 == -1 && i5 == -1) {
                                            if (i9 == -1 && mmkVar6.C == -1) {
                                                i4 = mmkVar6.A;
                                                i5 = mmkVar6.B;
                                            } else {
                                                i4 = mmkVar6.A;
                                                i5 = mmkVar6.B;
                                                i9 = mmkVar6.C;
                                            }
                                        }
                                        int i43 = i9;
                                        int i44 = i4;
                                        int i45 = i5;
                                        if (i7 != -1 && (i7 = mmkVar6.q) == -1) {
                                            i15 = 8;
                                        } else {
                                            i15 = i7;
                                        }
                                        if (i10 != -1) {
                                            i17 = i10;
                                        } else {
                                            i16 = mmkVar6.q;
                                            if (i16 != -1) {
                                                i17 = i16;
                                            } else {
                                                i17 = 8;
                                            }
                                        }
                                        if (mmkVar6.F != -1.0f || mmkVar6.G == -1.0f || mmkVar6.H == -1.0f || mmkVar6.I == -1.0f || mmkVar6.J == -1.0f || mmkVar6.K == -1.0f || mmkVar6.L == -1.0f || mmkVar6.M == -1.0f || mmkVar6.N == -1.0f || mmkVar6.O == -1.0f) {
                                            bArr = null;
                                        } else {
                                            byte[] bArr3 = new byte[25];
                                            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr3).order(ByteOrder.LITTLE_ENDIAN);
                                            byteBufferOrder.put((byte) 0);
                                            byteBufferOrder.putShort((short) ((mmkVar6.F * 50000.0f) + 0.5f));
                                            byteBufferOrder.putShort((short) ((mmkVar6.G * 50000.0f) + 0.5f));
                                            byteBufferOrder.putShort((short) ((mmkVar6.H * 50000.0f) + 0.5f));
                                            byteBufferOrder.putShort((short) ((mmkVar6.I * 50000.0f) + 0.5f));
                                            byteBufferOrder.putShort((short) ((mmkVar6.J * 50000.0f) + 0.5f));
                                            byteBufferOrder.putShort((short) ((mmkVar6.K * 50000.0f) + 0.5f));
                                            byteBufferOrder.putShort((short) ((mmkVar6.L * 50000.0f) + 0.5f));
                                            byteBufferOrder.putShort((short) ((mmkVar6.M * 50000.0f) + 0.5f));
                                            byteBufferOrder.putShort((short) (mmkVar6.N + 0.5f));
                                            byteBufferOrder.putShort((short) (mmkVar6.O + 0.5f));
                                            byteBufferOrder.putShort((short) mmkVar6.D);
                                            byteBufferOrder.putShort((short) mmkVar6.E);
                                            bArr = bArr3;
                                        }
                                        xz4 xz4Var = new xz4(i44, i43, i45, bArr, i15, i17);
                                        str11 = mmkVar6.b;
                                        if (str11 == null && map.containsKey(str11)) {
                                            iIntValue = ((Integer) map.get(mmkVar6.b)).intValue();
                                        } else {
                                            iIntValue = -1;
                                        }
                                        if (mmkVar6.u == 0 || Float.compare(mmkVar6.v, 0.0f) != 0 || Float.compare(mmkVar6.w, 0.0f) != 0) {
                                            i18 = iIntValue;
                                        } else if (Float.compare(mmkVar6.x, 0.0f) == 0) {
                                            i18 = 0;
                                        } else if (Float.compare(mmkVar6.x, 90.0f) == 0) {
                                            i18 = 90;
                                        } else if (Float.compare(mmkVar6.x, -180.0f) == 0 || Float.compare(mmkVar6.x, 180.0f) == 0) {
                                            i18 = 180;
                                        } else if (Float.compare(mmkVar6.x, -90.0f) == 0) {
                                            i18 = 270;
                                        } else {
                                            i18 = iIntValue;
                                        }
                                        nudVar.v = mmkVar6.o;
                                        nudVar.w = mmkVar6.p;
                                        nudVar.D = f;
                                        nudVar.B = i18;
                                        nudVar.E = mmkVar6.y;
                                        nudVar.F = mmkVar6.z;
                                        nudVar.G = xz4Var;
                                    } else if (!"application/x-subrip".equals(str10) && !"text/x-ssa".equals(str10) && !"text/vtt".equals(str10) && !"application/vobsub".equals(str10) && !"application/pgs".equals(str10) && !"application/dvbsubs".equals(str10)) {
                                        throw ParserException.a("Unexpected MIME type.", null);
                                    }
                                    str12 = mmkVar6.b;
                                    if (str12 != null && !map.containsKey(str12)) {
                                        nudVar.b = mmkVar6.b;
                                    }
                                    nudVar.a = Integer.toString(i41);
                                    if (mmkVar6.a) {
                                        str13 = str15;
                                    } else {
                                        str13 = "video/x-matroska";
                                    }
                                    nudVar.n = b4l.n(str13);
                                    nudVar.o = b4l.n(str10);
                                    nudVar.p = i11;
                                    nudVar.d = mmkVar6.c0;
                                    nudVar.e = i42;
                                    nudVar.r = listSingletonList;
                                    nudVar.k = str7;
                                    nudVar.s = mmkVar6.n;
                                    mmkVar6.e0 = new a(nudVar);
                                    nmkVar = nmkVar;
                                    mmkVar6.d0 = nmkVar.q0.I(mmkVar6.d, mmkVar6.f);
                                    sparseArray2.put(mmkVar6.d, mmkVar6);
                                } else {
                                    i11 = i3;
                                }
                                str10 = str5;
                                boolean z4 = mmkVar6.b0;
                                if (mmkVar6.a0) {
                                    i12 = 2;
                                } else {
                                    i12 = 0;
                                }
                                int i46 = (z4 ? 1 : 0) | i12;
                                nudVar = new nud();
                                if (b4l.i(str10)) {
                                    nudVar.I = mmkVar6.Q;
                                    nudVar.J = mmkVar6.S;
                                    nudVar.K = mmkVar6.T;
                                    nudVar.L = iD;
                                } else if (b4l.m(str10)) {
                                    if (mmkVar6.t == 0) {
                                        i20 = mmkVar6.r;
                                        i13 = -1;
                                        if (i20 == -1) {
                                            i20 = mmkVar6.o;
                                        }
                                        mmkVar6.r = i20;
                                        i21 = mmkVar6.s;
                                        if (i21 == -1) {
                                            i21 = mmkVar6.p;
                                        }
                                        mmkVar6.s = i21;
                                    } else {
                                        i13 = -1;
                                    }
                                    i14 = mmkVar6.r;
                                    if (i14 != i13) {
                                        f = -1.0f;
                                    } else {
                                        f = -1.0f;
                                    }
                                    if (i4 == -1) {
                                        if (i9 == -1) {
                                            i4 = mmkVar6.A;
                                            i5 = mmkVar6.B;
                                            i9 = mmkVar6.C;
                                        } else {
                                            i4 = mmkVar6.A;
                                            i5 = mmkVar6.B;
                                            i9 = mmkVar6.C;
                                        }
                                    }
                                    int i47 = i9;
                                    int i48 = i4;
                                    int i49 = i5;
                                    if (i7 != -1) {
                                        i15 = i7;
                                    } else {
                                        i15 = 8;
                                    }
                                    if (i10 != -1) {
                                        i17 = i10;
                                    } else {
                                        i16 = mmkVar6.q;
                                        if (i16 != -1) {
                                            i17 = i16;
                                        } else {
                                            i17 = 8;
                                        }
                                    }
                                    if (mmkVar6.F != -1.0f) {
                                        bArr = null;
                                    } else {
                                        bArr = null;
                                    }
                                    xz4 xz4Var2 = new xz4(i48, i47, i49, bArr, i15, i17);
                                    str11 = mmkVar6.b;
                                    if (str11 == null) {
                                        iIntValue = -1;
                                    } else {
                                        iIntValue = -1;
                                    }
                                    if (mmkVar6.u == 0) {
                                        i18 = iIntValue;
                                    } else {
                                        i18 = iIntValue;
                                    }
                                    nudVar.v = mmkVar6.o;
                                    nudVar.w = mmkVar6.p;
                                    nudVar.D = f;
                                    nudVar.B = i18;
                                    nudVar.E = mmkVar6.y;
                                    nudVar.F = mmkVar6.z;
                                    nudVar.G = xz4Var2;
                                } else if (!"application/x-subrip".equals(str10)) {
                                    throw ParserException.a("Unexpected MIME type.", null);
                                }
                                str12 = mmkVar6.b;
                                if (str12 != null) {
                                    nudVar.b = mmkVar6.b;
                                }
                                nudVar.a = Integer.toString(i41);
                                if (mmkVar6.a) {
                                    str13 = str15;
                                } else {
                                    str13 = "video/x-matroska";
                                }
                                nudVar.n = b4l.n(str13);
                                nudVar.o = b4l.n(str10);
                                nudVar.p = i11;
                                nudVar.d = mmkVar6.c0;
                                nudVar.e = i46;
                                nudVar.r = listSingletonList;
                                nudVar.k = str7;
                                nudVar.s = mmkVar6.n;
                                mmkVar6.e0 = new a(nudVar);
                                nmkVar = nmkVar;
                                mmkVar6.d0 = nmkVar.q0.I(mmkVar6.d, mmkVar6.f);
                                sparseArray2.put(mmkVar6.d, mmkVar6);
                                break;
                            case 2:
                                sparseArray2 = sparseArray2;
                                i41 = i41;
                                str15 = "video/webm";
                                lop lopVar2 = new lop(mmkVar6.a(mmkVar6.c));
                                try {
                                    int iS = lopVar2.s();
                                    if (iS != 1) {
                                        if (iS == 65534) {
                                            lopVar2.M(20);
                                            int iR = lopVar2.r();
                                            if ((iR >> 18) == 0 && (iR == 0 || Integer.bitCount(iR) == mmkVar6.Q)) {
                                                mmkVar6.S = iR == 0 ? -1 : iR << 2;
                                            }
                                            long jT = lopVar2.t();
                                            UUID uuid = nmk.v0;
                                            if (jT != uuid.getMostSignificantBits() || lopVar2.t() != uuid.getLeastSignificantBits()) {
                                            }
                                            str5 = "audio/x-unknown";
                                            iD = -1;
                                            i3 = -1;
                                            i7 = -1;
                                            i9 = -1;
                                            i4 = -1;
                                            i5 = -1;
                                            i10 = -1;
                                            str7 = null;
                                            listSingletonList = null;
                                            if (mmkVar6.P != null) {
                                                i11 = i3;
                                                i860VarA = i860.a(new lop(mmkVar6.P));
                                                if (i860VarA != null) {
                                                    str10 = "video/dolby-vision";
                                                    str7 = i860VarA.b;
                                                }
                                                boolean z5 = mmkVar6.b0;
                                                if (mmkVar6.a0) {
                                                    i12 = 2;
                                                } else {
                                                    i12 = 0;
                                                }
                                                int i410 = (z5 ? 1 : 0) | i12;
                                                nudVar = new nud();
                                                if (b4l.i(str10)) {
                                                    nudVar.I = mmkVar6.Q;
                                                    nudVar.J = mmkVar6.S;
                                                    nudVar.K = mmkVar6.T;
                                                    nudVar.L = iD;
                                                } else if (b4l.m(str10)) {
                                                    if (mmkVar6.t == 0) {
                                                        i20 = mmkVar6.r;
                                                        i13 = -1;
                                                        if (i20 == -1) {
                                                            i20 = mmkVar6.o;
                                                        }
                                                        mmkVar6.r = i20;
                                                        i21 = mmkVar6.s;
                                                        if (i21 == -1) {
                                                            i21 = mmkVar6.p;
                                                        }
                                                        mmkVar6.s = i21;
                                                    } else {
                                                        i13 = -1;
                                                    }
                                                    i14 = mmkVar6.r;
                                                    if (i14 != i13) {
                                                        f = -1.0f;
                                                    } else {
                                                        f = -1.0f;
                                                    }
                                                    if (i4 == -1) {
                                                        if (i9 == -1) {
                                                            i4 = mmkVar6.A;
                                                            i5 = mmkVar6.B;
                                                            i9 = mmkVar6.C;
                                                        } else {
                                                            i4 = mmkVar6.A;
                                                            i5 = mmkVar6.B;
                                                            i9 = mmkVar6.C;
                                                        }
                                                    }
                                                    int i411 = i9;
                                                    int i412 = i4;
                                                    int i413 = i5;
                                                    if (i7 != -1) {
                                                        i15 = i7;
                                                    } else {
                                                        i15 = 8;
                                                    }
                                                    if (i10 != -1) {
                                                        i17 = i10;
                                                    } else {
                                                        i16 = mmkVar6.q;
                                                        if (i16 != -1) {
                                                            i17 = i16;
                                                        } else {
                                                            i17 = 8;
                                                        }
                                                    }
                                                    if (mmkVar6.F != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    xz4 xz4Var3 = new xz4(i412, i411, i413, bArr, i15, i17);
                                                    str11 = mmkVar6.b;
                                                    if (str11 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (mmkVar6.u == 0) {
                                                        i18 = iIntValue;
                                                    } else {
                                                        i18 = iIntValue;
                                                    }
                                                    nudVar.v = mmkVar6.o;
                                                    nudVar.w = mmkVar6.p;
                                                    nudVar.D = f;
                                                    nudVar.B = i18;
                                                    nudVar.E = mmkVar6.y;
                                                    nudVar.F = mmkVar6.z;
                                                    nudVar.G = xz4Var3;
                                                } else if (!"application/x-subrip".equals(str10)) {
                                                    throw ParserException.a("Unexpected MIME type.", null);
                                                }
                                                str12 = mmkVar6.b;
                                                if (str12 != null) {
                                                    nudVar.b = mmkVar6.b;
                                                }
                                                nudVar.a = Integer.toString(i41);
                                                if (mmkVar6.a) {
                                                    str13 = str15;
                                                } else {
                                                    str13 = "video/x-matroska";
                                                }
                                                nudVar.n = b4l.n(str13);
                                                nudVar.o = b4l.n(str10);
                                                nudVar.p = i11;
                                                nudVar.d = mmkVar6.c0;
                                                nudVar.e = i410;
                                                nudVar.r = listSingletonList;
                                                nudVar.k = str7;
                                                nudVar.s = mmkVar6.n;
                                                mmkVar6.e0 = new a(nudVar);
                                                nmkVar = nmkVar;
                                                mmkVar6.d0 = nmkVar.q0.I(mmkVar6.d, mmkVar6.f);
                                                sparseArray2.put(mmkVar6.d, mmkVar6);
                                            } else {
                                                i11 = i3;
                                            }
                                            str10 = str5;
                                            boolean z6 = mmkVar6.b0;
                                            if (mmkVar6.a0) {
                                                i12 = 2;
                                            } else {
                                                i12 = 0;
                                            }
                                            int i414 = (z6 ? 1 : 0) | i12;
                                            nudVar = new nud();
                                            if (b4l.i(str10)) {
                                                nudVar.I = mmkVar6.Q;
                                                nudVar.J = mmkVar6.S;
                                                nudVar.K = mmkVar6.T;
                                                nudVar.L = iD;
                                            } else if (b4l.m(str10)) {
                                                if (mmkVar6.t == 0) {
                                                    i20 = mmkVar6.r;
                                                    i13 = -1;
                                                    if (i20 == -1) {
                                                        i20 = mmkVar6.o;
                                                    }
                                                    mmkVar6.r = i20;
                                                    i21 = mmkVar6.s;
                                                    if (i21 == -1) {
                                                        i21 = mmkVar6.p;
                                                    }
                                                    mmkVar6.s = i21;
                                                } else {
                                                    i13 = -1;
                                                }
                                                i14 = mmkVar6.r;
                                                if (i14 != i13) {
                                                    f = -1.0f;
                                                } else {
                                                    f = -1.0f;
                                                }
                                                if (i4 == -1) {
                                                    if (i9 == -1) {
                                                        i4 = mmkVar6.A;
                                                        i5 = mmkVar6.B;
                                                        i9 = mmkVar6.C;
                                                    } else {
                                                        i4 = mmkVar6.A;
                                                        i5 = mmkVar6.B;
                                                        i9 = mmkVar6.C;
                                                    }
                                                }
                                                int i415 = i9;
                                                int i416 = i4;
                                                int i417 = i5;
                                                if (i7 != -1) {
                                                    i15 = i7;
                                                } else {
                                                    i15 = 8;
                                                }
                                                if (i10 != -1) {
                                                    i17 = i10;
                                                } else {
                                                    i16 = mmkVar6.q;
                                                    if (i16 != -1) {
                                                        i17 = i16;
                                                    } else {
                                                        i17 = 8;
                                                    }
                                                }
                                                if (mmkVar6.F != -1.0f) {
                                                    bArr = null;
                                                } else {
                                                    bArr = null;
                                                }
                                                xz4 xz4Var4 = new xz4(i416, i415, i417, bArr, i15, i17);
                                                str11 = mmkVar6.b;
                                                if (str11 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (mmkVar6.u == 0) {
                                                    i18 = iIntValue;
                                                } else {
                                                    i18 = iIntValue;
                                                }
                                                nudVar.v = mmkVar6.o;
                                                nudVar.w = mmkVar6.p;
                                                nudVar.D = f;
                                                nudVar.B = i18;
                                                nudVar.E = mmkVar6.y;
                                                nudVar.F = mmkVar6.z;
                                                nudVar.G = xz4Var4;
                                            } else if (!"application/x-subrip".equals(str10)) {
                                                throw ParserException.a("Unexpected MIME type.", null);
                                            }
                                            str12 = mmkVar6.b;
                                            if (str12 != null) {
                                                nudVar.b = mmkVar6.b;
                                            }
                                            nudVar.a = Integer.toString(i41);
                                            if (mmkVar6.a) {
                                                str13 = str15;
                                            } else {
                                                str13 = "video/x-matroska";
                                            }
                                            nudVar.n = b4l.n(str13);
                                            nudVar.o = b4l.n(str10);
                                            nudVar.p = i11;
                                            nudVar.d = mmkVar6.c0;
                                            nudVar.e = i414;
                                            nudVar.r = listSingletonList;
                                            nudVar.k = str7;
                                            nudVar.s = mmkVar6.n;
                                            mmkVar6.e0 = new a(nudVar);
                                            nmkVar = nmkVar;
                                            mmkVar6.d0 = nmkVar.q0.I(mmkVar6.d, mmkVar6.f);
                                            sparseArray2.put(mmkVar6.d, mmkVar6);
                                        }
                                        sm30.I("MatroskaExtractor", "Non-PCM MS/ACM is unsupported. Setting mimeType to audio/x-unknown");
                                        str5 = "audio/x-unknown";
                                        iD = -1;
                                        i3 = -1;
                                        i7 = -1;
                                        i9 = -1;
                                        i4 = -1;
                                        i5 = -1;
                                        i10 = -1;
                                        str7 = null;
                                        listSingletonList = null;
                                        if (mmkVar6.P != null) {
                                            i11 = i3;
                                            i860VarA = i860.a(new lop(mmkVar6.P));
                                            if (i860VarA != null) {
                                                str10 = "video/dolby-vision";
                                                str7 = i860VarA.b;
                                            }
                                            boolean z7 = mmkVar6.b0;
                                            if (mmkVar6.a0) {
                                                i12 = 2;
                                            } else {
                                                i12 = 0;
                                            }
                                            int i418 = (z7 ? 1 : 0) | i12;
                                            nudVar = new nud();
                                            if (b4l.i(str10)) {
                                                nudVar.I = mmkVar6.Q;
                                                nudVar.J = mmkVar6.S;
                                                nudVar.K = mmkVar6.T;
                                                nudVar.L = iD;
                                            } else if (b4l.m(str10)) {
                                                if (mmkVar6.t == 0) {
                                                    i20 = mmkVar6.r;
                                                    i13 = -1;
                                                    if (i20 == -1) {
                                                        i20 = mmkVar6.o;
                                                    }
                                                    mmkVar6.r = i20;
                                                    i21 = mmkVar6.s;
                                                    if (i21 == -1) {
                                                        i21 = mmkVar6.p;
                                                    }
                                                    mmkVar6.s = i21;
                                                } else {
                                                    i13 = -1;
                                                }
                                                i14 = mmkVar6.r;
                                                if (i14 != i13) {
                                                    f = -1.0f;
                                                } else {
                                                    f = -1.0f;
                                                }
                                                if (i4 == -1) {
                                                    if (i9 == -1) {
                                                        i4 = mmkVar6.A;
                                                        i5 = mmkVar6.B;
                                                        i9 = mmkVar6.C;
                                                    } else {
                                                        i4 = mmkVar6.A;
                                                        i5 = mmkVar6.B;
                                                        i9 = mmkVar6.C;
                                                    }
                                                }
                                                int i419 = i9;
                                                int i4110 = i4;
                                                int i4111 = i5;
                                                if (i7 != -1) {
                                                    i15 = i7;
                                                } else {
                                                    i15 = 8;
                                                }
                                                if (i10 != -1) {
                                                    i17 = i10;
                                                } else {
                                                    i16 = mmkVar6.q;
                                                    if (i16 != -1) {
                                                        i17 = i16;
                                                    } else {
                                                        i17 = 8;
                                                    }
                                                }
                                                if (mmkVar6.F != -1.0f) {
                                                    bArr = null;
                                                } else {
                                                    bArr = null;
                                                }
                                                xz4 xz4Var5 = new xz4(i4110, i419, i4111, bArr, i15, i17);
                                                str11 = mmkVar6.b;
                                                if (str11 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (mmkVar6.u == 0) {
                                                    i18 = iIntValue;
                                                } else {
                                                    i18 = iIntValue;
                                                }
                                                nudVar.v = mmkVar6.o;
                                                nudVar.w = mmkVar6.p;
                                                nudVar.D = f;
                                                nudVar.B = i18;
                                                nudVar.E = mmkVar6.y;
                                                nudVar.F = mmkVar6.z;
                                                nudVar.G = xz4Var5;
                                            } else if (!"application/x-subrip".equals(str10)) {
                                                throw ParserException.a("Unexpected MIME type.", null);
                                            }
                                            str12 = mmkVar6.b;
                                            if (str12 != null) {
                                                nudVar.b = mmkVar6.b;
                                            }
                                            nudVar.a = Integer.toString(i41);
                                            if (mmkVar6.a) {
                                                str13 = str15;
                                            } else {
                                                str13 = "video/x-matroska";
                                            }
                                            nudVar.n = b4l.n(str13);
                                            nudVar.o = b4l.n(str10);
                                            nudVar.p = i11;
                                            nudVar.d = mmkVar6.c0;
                                            nudVar.e = i418;
                                            nudVar.r = listSingletonList;
                                            nudVar.k = str7;
                                            nudVar.s = mmkVar6.n;
                                            mmkVar6.e0 = new a(nudVar);
                                            nmkVar = nmkVar;
                                            mmkVar6.d0 = nmkVar.q0.I(mmkVar6.d, mmkVar6.f);
                                            sparseArray2.put(mmkVar6.d, mmkVar6);
                                        } else {
                                            i11 = i3;
                                        }
                                        str10 = str5;
                                        boolean z8 = mmkVar6.b0;
                                        if (mmkVar6.a0) {
                                            i12 = 2;
                                        } else {
                                            i12 = 0;
                                        }
                                        int i4112 = (z8 ? 1 : 0) | i12;
                                        nudVar = new nud();
                                        if (b4l.i(str10)) {
                                            nudVar.I = mmkVar6.Q;
                                            nudVar.J = mmkVar6.S;
                                            nudVar.K = mmkVar6.T;
                                            nudVar.L = iD;
                                        } else if (b4l.m(str10)) {
                                            if (mmkVar6.t == 0) {
                                                i20 = mmkVar6.r;
                                                i13 = -1;
                                                if (i20 == -1) {
                                                    i20 = mmkVar6.o;
                                                }
                                                mmkVar6.r = i20;
                                                i21 = mmkVar6.s;
                                                if (i21 == -1) {
                                                    i21 = mmkVar6.p;
                                                }
                                                mmkVar6.s = i21;
                                            } else {
                                                i13 = -1;
                                            }
                                            i14 = mmkVar6.r;
                                            if (i14 != i13) {
                                                f = -1.0f;
                                            } else {
                                                f = -1.0f;
                                            }
                                            if (i4 == -1) {
                                                if (i9 == -1) {
                                                    i4 = mmkVar6.A;
                                                    i5 = mmkVar6.B;
                                                    i9 = mmkVar6.C;
                                                } else {
                                                    i4 = mmkVar6.A;
                                                    i5 = mmkVar6.B;
                                                    i9 = mmkVar6.C;
                                                }
                                            }
                                            int i4113 = i9;
                                            int i4114 = i4;
                                            int i4115 = i5;
                                            if (i7 != -1) {
                                                i15 = i7;
                                            } else {
                                                i15 = 8;
                                            }
                                            if (i10 != -1) {
                                                i17 = i10;
                                            } else {
                                                i16 = mmkVar6.q;
                                                if (i16 != -1) {
                                                    i17 = i16;
                                                } else {
                                                    i17 = 8;
                                                }
                                            }
                                            if (mmkVar6.F != -1.0f) {
                                                bArr = null;
                                            } else {
                                                bArr = null;
                                            }
                                            xz4 xz4Var6 = new xz4(i4114, i4113, i4115, bArr, i15, i17);
                                            str11 = mmkVar6.b;
                                            if (str11 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (mmkVar6.u == 0) {
                                                i18 = iIntValue;
                                            } else {
                                                i18 = iIntValue;
                                            }
                                            nudVar.v = mmkVar6.o;
                                            nudVar.w = mmkVar6.p;
                                            nudVar.D = f;
                                            nudVar.B = i18;
                                            nudVar.E = mmkVar6.y;
                                            nudVar.F = mmkVar6.z;
                                            nudVar.G = xz4Var6;
                                        } else if (!"application/x-subrip".equals(str10)) {
                                            throw ParserException.a("Unexpected MIME type.", null);
                                        }
                                        str12 = mmkVar6.b;
                                        if (str12 != null) {
                                            nudVar.b = mmkVar6.b;
                                        }
                                        nudVar.a = Integer.toString(i41);
                                        if (mmkVar6.a) {
                                            str13 = str15;
                                        } else {
                                            str13 = "video/x-matroska";
                                        }
                                        nudVar.n = b4l.n(str13);
                                        nudVar.o = b4l.n(str10);
                                        nudVar.p = i11;
                                        nudVar.d = mmkVar6.c0;
                                        nudVar.e = i4112;
                                        nudVar.r = listSingletonList;
                                        nudVar.k = str7;
                                        nudVar.s = mmkVar6.n;
                                        mmkVar6.e0 = new a(nudVar);
                                        nmkVar = nmkVar;
                                        mmkVar6.d0 = nmkVar.q0.I(mmkVar6.d, mmkVar6.f);
                                        sparseArray2.put(mmkVar6.d, mmkVar6);
                                        break;
                                    }
                                    int i50 = mmkVar6.R;
                                    String str18 = va20.a;
                                    iD = va20.D(i50, ByteOrder.LITTLE_ENDIAN);
                                    if (iD == 0) {
                                        sm30.I("MatroskaExtractor", "Unsupported PCM bit depth: " + mmkVar6.R + ". Setting mimeType to audio/x-unknown");
                                        str5 = "audio/x-unknown";
                                        iD = -1;
                                        i3 = -1;
                                        i7 = -1;
                                        i9 = -1;
                                        i4 = -1;
                                        i5 = -1;
                                        i10 = -1;
                                        str7 = null;
                                        listSingletonList = null;
                                        if (mmkVar6.P != null) {
                                            i11 = i3;
                                            i860VarA = i860.a(new lop(mmkVar6.P));
                                            if (i860VarA != null) {
                                                str10 = "video/dolby-vision";
                                                str7 = i860VarA.b;
                                            }
                                            boolean z9 = mmkVar6.b0;
                                            if (mmkVar6.a0) {
                                                i12 = 2;
                                            } else {
                                                i12 = 0;
                                            }
                                            int i4116 = (z9 ? 1 : 0) | i12;
                                            nudVar = new nud();
                                            if (b4l.i(str10)) {
                                                nudVar.I = mmkVar6.Q;
                                                nudVar.J = mmkVar6.S;
                                                nudVar.K = mmkVar6.T;
                                                nudVar.L = iD;
                                            } else if (b4l.m(str10)) {
                                                if (mmkVar6.t == 0) {
                                                    i20 = mmkVar6.r;
                                                    i13 = -1;
                                                    if (i20 == -1) {
                                                        i20 = mmkVar6.o;
                                                    }
                                                    mmkVar6.r = i20;
                                                    i21 = mmkVar6.s;
                                                    if (i21 == -1) {
                                                        i21 = mmkVar6.p;
                                                    }
                                                    mmkVar6.s = i21;
                                                } else {
                                                    i13 = -1;
                                                }
                                                i14 = mmkVar6.r;
                                                if (i14 != i13) {
                                                    f = -1.0f;
                                                } else {
                                                    f = -1.0f;
                                                }
                                                if (i4 == -1) {
                                                    if (i9 == -1) {
                                                        i4 = mmkVar6.A;
                                                        i5 = mmkVar6.B;
                                                        i9 = mmkVar6.C;
                                                    } else {
                                                        i4 = mmkVar6.A;
                                                        i5 = mmkVar6.B;
                                                        i9 = mmkVar6.C;
                                                    }
                                                }
                                                int i4117 = i9;
                                                int i4118 = i4;
                                                int i4119 = i5;
                                                if (i7 != -1) {
                                                    i15 = i7;
                                                } else {
                                                    i15 = 8;
                                                }
                                                if (i10 != -1) {
                                                    i17 = i10;
                                                } else {
                                                    i16 = mmkVar6.q;
                                                    if (i16 != -1) {
                                                        i17 = i16;
                                                    } else {
                                                        i17 = 8;
                                                    }
                                                }
                                                if (mmkVar6.F != -1.0f) {
                                                    bArr = null;
                                                } else {
                                                    bArr = null;
                                                }
                                                xz4 xz4Var7 = new xz4(i4118, i4117, i4119, bArr, i15, i17);
                                                str11 = mmkVar6.b;
                                                if (str11 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (mmkVar6.u == 0) {
                                                    i18 = iIntValue;
                                                } else {
                                                    i18 = iIntValue;
                                                }
                                                nudVar.v = mmkVar6.o;
                                                nudVar.w = mmkVar6.p;
                                                nudVar.D = f;
                                                nudVar.B = i18;
                                                nudVar.E = mmkVar6.y;
                                                nudVar.F = mmkVar6.z;
                                                nudVar.G = xz4Var7;
                                            } else if (!"application/x-subrip".equals(str10)) {
                                                throw ParserException.a("Unexpected MIME type.", null);
                                            }
                                            str12 = mmkVar6.b;
                                            if (str12 != null) {
                                                nudVar.b = mmkVar6.b;
                                            }
                                            nudVar.a = Integer.toString(i41);
                                            if (mmkVar6.a) {
                                                str13 = str15;
                                            } else {
                                                str13 = "video/x-matroska";
                                            }
                                            nudVar.n = b4l.n(str13);
                                            nudVar.o = b4l.n(str10);
                                            nudVar.p = i11;
                                            nudVar.d = mmkVar6.c0;
                                            nudVar.e = i4116;
                                            nudVar.r = listSingletonList;
                                            nudVar.k = str7;
                                            nudVar.s = mmkVar6.n;
                                            mmkVar6.e0 = new a(nudVar);
                                            nmkVar = nmkVar;
                                            mmkVar6.d0 = nmkVar.q0.I(mmkVar6.d, mmkVar6.f);
                                            sparseArray2.put(mmkVar6.d, mmkVar6);
                                        } else {
                                            i11 = i3;
                                        }
                                        str10 = str5;
                                        boolean z10 = mmkVar6.b0;
                                        if (mmkVar6.a0) {
                                            i12 = 2;
                                        } else {
                                            i12 = 0;
                                        }
                                        int i41110 = (z10 ? 1 : 0) | i12;
                                        nudVar = new nud();
                                        if (b4l.i(str10)) {
                                            nudVar.I = mmkVar6.Q;
                                            nudVar.J = mmkVar6.S;
                                            nudVar.K = mmkVar6.T;
                                            nudVar.L = iD;
                                        } else if (b4l.m(str10)) {
                                            if (mmkVar6.t == 0) {
                                                i20 = mmkVar6.r;
                                                i13 = -1;
                                                if (i20 == -1) {
                                                    i20 = mmkVar6.o;
                                                }
                                                mmkVar6.r = i20;
                                                i21 = mmkVar6.s;
                                                if (i21 == -1) {
                                                    i21 = mmkVar6.p;
                                                }
                                                mmkVar6.s = i21;
                                            } else {
                                                i13 = -1;
                                            }
                                            i14 = mmkVar6.r;
                                            if (i14 != i13) {
                                                f = -1.0f;
                                            } else {
                                                f = -1.0f;
                                            }
                                            if (i4 == -1) {
                                                if (i9 == -1) {
                                                    i4 = mmkVar6.A;
                                                    i5 = mmkVar6.B;
                                                    i9 = mmkVar6.C;
                                                } else {
                                                    i4 = mmkVar6.A;
                                                    i5 = mmkVar6.B;
                                                    i9 = mmkVar6.C;
                                                }
                                            }
                                            int i41111 = i9;
                                            int i41112 = i4;
                                            int i41113 = i5;
                                            if (i7 != -1) {
                                                i15 = i7;
                                            } else {
                                                i15 = 8;
                                            }
                                            if (i10 != -1) {
                                                i17 = i10;
                                            } else {
                                                i16 = mmkVar6.q;
                                                if (i16 != -1) {
                                                    i17 = i16;
                                                } else {
                                                    i17 = 8;
                                                }
                                            }
                                            if (mmkVar6.F != -1.0f) {
                                                bArr = null;
                                            } else {
                                                bArr = null;
                                            }
                                            xz4 xz4Var8 = new xz4(i41112, i41111, i41113, bArr, i15, i17);
                                            str11 = mmkVar6.b;
                                            if (str11 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (mmkVar6.u == 0) {
                                                i18 = iIntValue;
                                            } else {
                                                i18 = iIntValue;
                                            }
                                            nudVar.v = mmkVar6.o;
                                            nudVar.w = mmkVar6.p;
                                            nudVar.D = f;
                                            nudVar.B = i18;
                                            nudVar.E = mmkVar6.y;
                                            nudVar.F = mmkVar6.z;
                                            nudVar.G = xz4Var8;
                                        } else if (!"application/x-subrip".equals(str10)) {
                                            throw ParserException.a("Unexpected MIME type.", null);
                                        }
                                        str12 = mmkVar6.b;
                                        if (str12 != null) {
                                            nudVar.b = mmkVar6.b;
                                        }
                                        nudVar.a = Integer.toString(i41);
                                        if (mmkVar6.a) {
                                            str13 = str15;
                                        } else {
                                            str13 = "video/x-matroska";
                                        }
                                        nudVar.n = b4l.n(str13);
                                        nudVar.o = b4l.n(str10);
                                        nudVar.p = i11;
                                        nudVar.d = mmkVar6.c0;
                                        nudVar.e = i41110;
                                        nudVar.r = listSingletonList;
                                        nudVar.k = str7;
                                        nudVar.s = mmkVar6.n;
                                        mmkVar6.e0 = new a(nudVar);
                                        nmkVar = nmkVar;
                                        mmkVar6.d0 = nmkVar.q0.I(mmkVar6.d, mmkVar6.f);
                                        sparseArray2.put(mmkVar6.d, mmkVar6);
                                    } else {
                                        str5 = "audio/raw";
                                        i3 = -1;
                                        i7 = -1;
                                        i9 = -1;
                                        i4 = -1;
                                        i5 = -1;
                                        i10 = -1;
                                        str7 = null;
                                        listSingletonList = null;
                                        if (mmkVar6.P != null) {
                                            i11 = i3;
                                            i860VarA = i860.a(new lop(mmkVar6.P));
                                            if (i860VarA != null) {
                                                str10 = "video/dolby-vision";
                                                str7 = i860VarA.b;
                                            }
                                            boolean z11 = mmkVar6.b0;
                                            if (mmkVar6.a0) {
                                                i12 = 2;
                                            } else {
                                                i12 = 0;
                                            }
                                            int i41114 = (z11 ? 1 : 0) | i12;
                                            nudVar = new nud();
                                            if (b4l.i(str10)) {
                                                nudVar.I = mmkVar6.Q;
                                                nudVar.J = mmkVar6.S;
                                                nudVar.K = mmkVar6.T;
                                                nudVar.L = iD;
                                            } else if (b4l.m(str10)) {
                                                if (mmkVar6.t == 0) {
                                                    i20 = mmkVar6.r;
                                                    i13 = -1;
                                                    if (i20 == -1) {
                                                        i20 = mmkVar6.o;
                                                    }
                                                    mmkVar6.r = i20;
                                                    i21 = mmkVar6.s;
                                                    if (i21 == -1) {
                                                        i21 = mmkVar6.p;
                                                    }
                                                    mmkVar6.s = i21;
                                                } else {
                                                    i13 = -1;
                                                }
                                                i14 = mmkVar6.r;
                                                if (i14 != i13) {
                                                    f = -1.0f;
                                                } else {
                                                    f = -1.0f;
                                                }
                                                if (i4 == -1) {
                                                    if (i9 == -1) {
                                                        i4 = mmkVar6.A;
                                                        i5 = mmkVar6.B;
                                                        i9 = mmkVar6.C;
                                                    } else {
                                                        i4 = mmkVar6.A;
                                                        i5 = mmkVar6.B;
                                                        i9 = mmkVar6.C;
                                                    }
                                                }
                                                int i41115 = i9;
                                                int i41116 = i4;
                                                int i41117 = i5;
                                                if (i7 != -1) {
                                                    i15 = i7;
                                                } else {
                                                    i15 = 8;
                                                }
                                                if (i10 != -1) {
                                                    i17 = i10;
                                                } else {
                                                    i16 = mmkVar6.q;
                                                    if (i16 != -1) {
                                                        i17 = i16;
                                                    } else {
                                                        i17 = 8;
                                                    }
                                                }
                                                if (mmkVar6.F != -1.0f) {
                                                    bArr = null;
                                                } else {
                                                    bArr = null;
                                                }
                                                xz4 xz4Var9 = new xz4(i41116, i41115, i41117, bArr, i15, i17);
                                                str11 = mmkVar6.b;
                                                if (str11 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (mmkVar6.u == 0) {
                                                    i18 = iIntValue;
                                                } else {
                                                    i18 = iIntValue;
                                                }
                                                nudVar.v = mmkVar6.o;
                                                nudVar.w = mmkVar6.p;
                                                nudVar.D = f;
                                                nudVar.B = i18;
                                                nudVar.E = mmkVar6.y;
                                                nudVar.F = mmkVar6.z;
                                                nudVar.G = xz4Var9;
                                            } else if (!"application/x-subrip".equals(str10)) {
                                                throw ParserException.a("Unexpected MIME type.", null);
                                            }
                                            str12 = mmkVar6.b;
                                            if (str12 != null) {
                                                nudVar.b = mmkVar6.b;
                                            }
                                            nudVar.a = Integer.toString(i41);
                                            if (mmkVar6.a) {
                                                str13 = str15;
                                            } else {
                                                str13 = "video/x-matroska";
                                            }
                                            nudVar.n = b4l.n(str13);
                                            nudVar.o = b4l.n(str10);
                                            nudVar.p = i11;
                                            nudVar.d = mmkVar6.c0;
                                            nudVar.e = i41114;
                                            nudVar.r = listSingletonList;
                                            nudVar.k = str7;
                                            nudVar.s = mmkVar6.n;
                                            mmkVar6.e0 = new a(nudVar);
                                            nmkVar = nmkVar;
                                            mmkVar6.d0 = nmkVar.q0.I(mmkVar6.d, mmkVar6.f);
                                            sparseArray2.put(mmkVar6.d, mmkVar6);
                                        } else {
                                            i11 = i3;
                                        }
                                        str10 = str5;
                                        boolean z12 = mmkVar6.b0;
                                        if (mmkVar6.a0) {
                                            i12 = 2;
                                        } else {
                                            i12 = 0;
                                        }
                                        int i41118 = (z12 ? 1 : 0) | i12;
                                        nudVar = new nud();
                                        if (b4l.i(str10)) {
                                            nudVar.I = mmkVar6.Q;
                                            nudVar.J = mmkVar6.S;
                                            nudVar.K = mmkVar6.T;
                                            nudVar.L = iD;
                                        } else if (b4l.m(str10)) {
                                            if (mmkVar6.t == 0) {
                                                i20 = mmkVar6.r;
                                                i13 = -1;
                                                if (i20 == -1) {
                                                    i20 = mmkVar6.o;
                                                }
                                                mmkVar6.r = i20;
                                                i21 = mmkVar6.s;
                                                if (i21 == -1) {
                                                    i21 = mmkVar6.p;
                                                }
                                                mmkVar6.s = i21;
                                            } else {
                                                i13 = -1;
                                            }
                                            i14 = mmkVar6.r;
                                            if (i14 != i13) {
                                                f = -1.0f;
                                            } else {
                                                f = -1.0f;
                                            }
                                            if (i4 == -1) {
                                                if (i9 == -1) {
                                                    i4 = mmkVar6.A;
                                                    i5 = mmkVar6.B;
                                                    i9 = mmkVar6.C;
                                                } else {
                                                    i4 = mmkVar6.A;
                                                    i5 = mmkVar6.B;
                                                    i9 = mmkVar6.C;
                                                }
                                            }
                                            int i41119 = i9;
                                            int i411110 = i4;
                                            int i411111 = i5;
                                            if (i7 != -1) {
                                                i15 = i7;
                                            } else {
                                                i15 = 8;
                                            }
                                            if (i10 != -1) {
                                                i17 = i10;
                                            } else {
                                                i16 = mmkVar6.q;
                                                if (i16 != -1) {
                                                    i17 = i16;
                                                } else {
                                                    i17 = 8;
                                                }
                                            }
                                            if (mmkVar6.F != -1.0f) {
                                                bArr = null;
                                            } else {
                                                bArr = null;
                                            }
                                            xz4 xz4Var10 = new xz4(i411110, i41119, i411111, bArr, i15, i17);
                                            str11 = mmkVar6.b;
                                            if (str11 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (mmkVar6.u == 0) {
                                                i18 = iIntValue;
                                            } else {
                                                i18 = iIntValue;
                                            }
                                            nudVar.v = mmkVar6.o;
                                            nudVar.w = mmkVar6.p;
                                            nudVar.D = f;
                                            nudVar.B = i18;
                                            nudVar.E = mmkVar6.y;
                                            nudVar.F = mmkVar6.z;
                                            nudVar.G = xz4Var10;
                                        } else if (!"application/x-subrip".equals(str10)) {
                                            throw ParserException.a("Unexpected MIME type.", null);
                                        }
                                        str12 = mmkVar6.b;
                                        if (str12 != null) {
                                            nudVar.b = mmkVar6.b;
                                        }
                                        nudVar.a = Integer.toString(i41);
                                        if (mmkVar6.a) {
                                            str13 = str15;
                                        } else {
                                            str13 = "video/x-matroska";
                                        }
                                        nudVar.n = b4l.n(str13);
                                        nudVar.o = b4l.n(str10);
                                        nudVar.p = i11;
                                        nudVar.d = mmkVar6.c0;
                                        nudVar.e = i41118;
                                        nudVar.r = listSingletonList;
                                        nudVar.k = str7;
                                        nudVar.s = mmkVar6.n;
                                        mmkVar6.e0 = new a(nudVar);
                                        nmkVar = nmkVar;
                                        mmkVar6.d0 = nmkVar.q0.I(mmkVar6.d, mmkVar6.f);
                                        sparseArray2.put(mmkVar6.d, mmkVar6);
                                    }
                                } catch (ArrayIndexOutOfBoundsException unused) {
                                    throw ParserException.a("Error parsing MS/ACM codec private", null);
                                }
                                break;
                            case 3:
                                i41 = i41;
                                str15 = "video/webm";
                                mmkVar6.W = new vz00((byte) 0);
                                str17 = "audio/true-hd";
                                str5 = str17;
                                iD = -1;
                                i3 = -1;
                                i7 = -1;
                                i9 = -1;
                                i4 = -1;
                                i5 = -1;
                                i10 = -1;
                                str7 = null;
                                listSingletonList = null;
                                if (mmkVar6.P != null) {
                                    i11 = i3;
                                    i860VarA = i860.a(new lop(mmkVar6.P));
                                    if (i860VarA != null) {
                                        str10 = "video/dolby-vision";
                                        str7 = i860VarA.b;
                                    }
                                    boolean z13 = mmkVar6.b0;
                                    if (mmkVar6.a0) {
                                        i12 = 2;
                                    } else {
                                        i12 = 0;
                                    }
                                    int i411112 = (z13 ? 1 : 0) | i12;
                                    nudVar = new nud();
                                    if (b4l.i(str10)) {
                                        nudVar.I = mmkVar6.Q;
                                        nudVar.J = mmkVar6.S;
                                        nudVar.K = mmkVar6.T;
                                        nudVar.L = iD;
                                    } else if (b4l.m(str10)) {
                                        if (mmkVar6.t == 0) {
                                            i20 = mmkVar6.r;
                                            i13 = -1;
                                            if (i20 == -1) {
                                                i20 = mmkVar6.o;
                                            }
                                            mmkVar6.r = i20;
                                            i21 = mmkVar6.s;
                                            if (i21 == -1) {
                                                i21 = mmkVar6.p;
                                            }
                                            mmkVar6.s = i21;
                                        } else {
                                            i13 = -1;
                                        }
                                        i14 = mmkVar6.r;
                                        if (i14 != i13) {
                                            f = -1.0f;
                                        } else {
                                            f = -1.0f;
                                        }
                                        if (i4 == -1) {
                                            if (i9 == -1) {
                                                i4 = mmkVar6.A;
                                                i5 = mmkVar6.B;
                                                i9 = mmkVar6.C;
                                            } else {
                                                i4 = mmkVar6.A;
                                                i5 = mmkVar6.B;
                                                i9 = mmkVar6.C;
                                            }
                                        }
                                        int i411113 = i9;
                                        int i411114 = i4;
                                        int i411115 = i5;
                                        if (i7 != -1) {
                                            i15 = i7;
                                        } else {
                                            i15 = 8;
                                        }
                                        if (i10 != -1) {
                                            i17 = i10;
                                        } else {
                                            i16 = mmkVar6.q;
                                            if (i16 != -1) {
                                                i17 = i16;
                                            } else {
                                                i17 = 8;
                                            }
                                        }
                                        if (mmkVar6.F != -1.0f) {
                                            bArr = null;
                                        } else {
                                            bArr = null;
                                        }
                                        xz4 xz4Var11 = new xz4(i411114, i411113, i411115, bArr, i15, i17);
                                        str11 = mmkVar6.b;
                                        if (str11 == null) {
                                            iIntValue = -1;
                                        } else {
                                            iIntValue = -1;
                                        }
                                        if (mmkVar6.u == 0) {
                                            i18 = iIntValue;
                                        } else {
                                            i18 = iIntValue;
                                        }
                                        nudVar.v = mmkVar6.o;
                                        nudVar.w = mmkVar6.p;
                                        nudVar.D = f;
                                        nudVar.B = i18;
                                        nudVar.E = mmkVar6.y;
                                        nudVar.F = mmkVar6.z;
                                        nudVar.G = xz4Var11;
                                    } else if (!"application/x-subrip".equals(str10)) {
                                        throw ParserException.a("Unexpected MIME type.", null);
                                    }
                                    str12 = mmkVar6.b;
                                    if (str12 != null) {
                                        nudVar.b = mmkVar6.b;
                                    }
                                    nudVar.a = Integer.toString(i41);
                                    if (mmkVar6.a) {
                                        str13 = str15;
                                    } else {
                                        str13 = "video/x-matroska";
                                    }
                                    nudVar.n = b4l.n(str13);
                                    nudVar.o = b4l.n(str10);
                                    nudVar.p = i11;
                                    nudVar.d = mmkVar6.c0;
                                    nudVar.e = i411112;
                                    nudVar.r = listSingletonList;
                                    nudVar.k = str7;
                                    nudVar.s = mmkVar6.n;
                                    mmkVar6.e0 = new a(nudVar);
                                    nmkVar = nmkVar;
                                    mmkVar6.d0 = nmkVar.q0.I(mmkVar6.d, mmkVar6.f);
                                    sparseArray2.put(mmkVar6.d, mmkVar6);
                                } else {
                                    i11 = i3;
                                }
                                str10 = str5;
                                boolean z14 = mmkVar6.b0;
                                if (mmkVar6.a0) {
                                    i12 = 2;
                                } else {
                                    i12 = 0;
                                }
                                int i411116 = (z14 ? 1 : 0) | i12;
                                nudVar = new nud();
                                if (b4l.i(str10)) {
                                    nudVar.I = mmkVar6.Q;
                                    nudVar.J = mmkVar6.S;
                                    nudVar.K = mmkVar6.T;
                                    nudVar.L = iD;
                                } else if (b4l.m(str10)) {
                                    if (mmkVar6.t == 0) {
                                        i20 = mmkVar6.r;
                                        i13 = -1;
                                        if (i20 == -1) {
                                            i20 = mmkVar6.o;
                                        }
                                        mmkVar6.r = i20;
                                        i21 = mmkVar6.s;
                                        if (i21 == -1) {
                                            i21 = mmkVar6.p;
                                        }
                                        mmkVar6.s = i21;
                                    } else {
                                        i13 = -1;
                                    }
                                    i14 = mmkVar6.r;
                                    if (i14 != i13) {
                                        f = -1.0f;
                                    } else {
                                        f = -1.0f;
                                    }
                                    if (i4 == -1) {
                                        if (i9 == -1) {
                                            i4 = mmkVar6.A;
                                            i5 = mmkVar6.B;
                                            i9 = mmkVar6.C;
                                        } else {
                                            i4 = mmkVar6.A;
                                            i5 = mmkVar6.B;
                                            i9 = mmkVar6.C;
                                        }
                                    }
                                    int i411117 = i9;
                                    int i411118 = i4;
                                    int i411119 = i5;
                                    if (i7 != -1) {
                                        i15 = i7;
                                    } else {
                                        i15 = 8;
                                    }
                                    if (i10 != -1) {
                                        i17 = i10;
                                    } else {
                                        i16 = mmkVar6.q;
                                        if (i16 != -1) {
                                            i17 = i16;
                                        } else {
                                            i17 = 8;
                                        }
                                    }
                                    if (mmkVar6.F != -1.0f) {
                                        bArr = null;
                                    } else {
                                        bArr = null;
                                    }
                                    xz4 xz4Var12 = new xz4(i411118, i411117, i411119, bArr, i15, i17);
                                    str11 = mmkVar6.b;
                                    if (str11 == null) {
                                        iIntValue = -1;
                                    } else {
                                        iIntValue = -1;
                                    }
                                    if (mmkVar6.u == 0) {
                                        i18 = iIntValue;
                                    } else {
                                        i18 = iIntValue;
                                    }
                                    nudVar.v = mmkVar6.o;
                                    nudVar.w = mmkVar6.p;
                                    nudVar.D = f;
                                    nudVar.B = i18;
                                    nudVar.E = mmkVar6.y;
                                    nudVar.F = mmkVar6.z;
                                    nudVar.G = xz4Var12;
                                } else if (!"application/x-subrip".equals(str10)) {
                                    throw ParserException.a("Unexpected MIME type.", null);
                                }
                                str12 = mmkVar6.b;
                                if (str12 != null) {
                                    nudVar.b = mmkVar6.b;
                                }
                                nudVar.a = Integer.toString(i41);
                                if (mmkVar6.a) {
                                    str13 = str15;
                                } else {
                                    str13 = "video/x-matroska";
                                }
                                nudVar.n = b4l.n(str13);
                                nudVar.o = b4l.n(str10);
                                nudVar.p = i11;
                                nudVar.d = mmkVar6.c0;
                                nudVar.e = i411116;
                                nudVar.r = listSingletonList;
                                nudVar.k = str7;
                                nudVar.s = mmkVar6.n;
                                mmkVar6.e0 = new a(nudVar);
                                nmkVar = nmkVar;
                                mmkVar6.d0 = nmkVar.q0.I(mmkVar6.d, mmkVar6.f);
                                sparseArray2.put(mmkVar6.d, mmkVar6);
                                break;
                            case 4:
                                byte[] bArrA = mmkVar6.a(str16);
                                try {
                                    r6 = bArrA[0];
                                    try {
                                        if (r6 != 2) {
                                            throw ParserException.a("Error parsing vorbis codec private", null);
                                        }
                                        int i51 = 1;
                                        int i52 = 0;
                                        while (true) {
                                            int i53 = bArrA[i51] & 255;
                                            if (i53 != 255) {
                                                int i54 = i51 + 1;
                                                int i55 = i52 + i53;
                                                int i56 = 0;
                                                while (true) {
                                                    int i57 = i54;
                                                    int i58 = bArrA[i57] & 255;
                                                    if (i58 != 255) {
                                                        int i59 = i57 + 1;
                                                        int i60 = i56 + i58;
                                                        if (bArrA[i59] != 1) {
                                                            throw ParserException.a("Error parsing vorbis codec private", null);
                                                        }
                                                        byte[] bArr4 = new byte[i55];
                                                        System.arraycopy(bArrA, i59, bArr4, 0, i55);
                                                        int i61 = i59 + i55;
                                                        if (bArrA[i61] != 3) {
                                                            throw ParserException.a("Error parsing vorbis codec private", null);
                                                        }
                                                        int i62 = i61 + i60;
                                                        if (bArrA[i62] != 5) {
                                                            throw ParserException.a("Error parsing vorbis codec private", null);
                                                        }
                                                        byte[] bArr5 = new byte[bArrA.length - i62];
                                                        System.arraycopy(bArrA, i62, bArr5, 0, bArrA.length - i62);
                                                        ArrayList arrayList2 = new ArrayList(2);
                                                        arrayList2.add(bArr4);
                                                        arrayList2.add(bArr5);
                                                        str3 = "audio/vorbis";
                                                        i3 = 8192;
                                                        listSingletonList = arrayList2;
                                                        str5 = str3;
                                                        iD = -1;
                                                        i7 = -1;
                                                        i9 = -1;
                                                        i4 = -1;
                                                        i5 = -1;
                                                        i10 = -1;
                                                        str7 = null;
                                                        if (mmkVar6.P != null) {
                                                            i11 = i3;
                                                            i860VarA = i860.a(new lop(mmkVar6.P));
                                                            if (i860VarA != null) {
                                                                str10 = "video/dolby-vision";
                                                                str7 = i860VarA.b;
                                                            }
                                                            boolean z15 = mmkVar6.b0;
                                                            if (mmkVar6.a0) {
                                                                i12 = 2;
                                                            } else {
                                                                i12 = 0;
                                                            }
                                                            int i4111110 = (z15 ? 1 : 0) | i12;
                                                            nudVar = new nud();
                                                            if (b4l.i(str10)) {
                                                                nudVar.I = mmkVar6.Q;
                                                                nudVar.J = mmkVar6.S;
                                                                nudVar.K = mmkVar6.T;
                                                                nudVar.L = iD;
                                                            } else if (b4l.m(str10)) {
                                                                if (mmkVar6.t == 0) {
                                                                    i20 = mmkVar6.r;
                                                                    i13 = -1;
                                                                    if (i20 == -1) {
                                                                        i20 = mmkVar6.o;
                                                                    }
                                                                    mmkVar6.r = i20;
                                                                    i21 = mmkVar6.s;
                                                                    if (i21 == -1) {
                                                                        i21 = mmkVar6.p;
                                                                    }
                                                                    mmkVar6.s = i21;
                                                                } else {
                                                                    i13 = -1;
                                                                }
                                                                i14 = mmkVar6.r;
                                                                if (i14 != i13) {
                                                                    f = -1.0f;
                                                                } else {
                                                                    f = -1.0f;
                                                                }
                                                                if (i4 == -1) {
                                                                    if (i9 == -1) {
                                                                        i4 = mmkVar6.A;
                                                                        i5 = mmkVar6.B;
                                                                        i9 = mmkVar6.C;
                                                                    } else {
                                                                        i4 = mmkVar6.A;
                                                                        i5 = mmkVar6.B;
                                                                        i9 = mmkVar6.C;
                                                                    }
                                                                }
                                                                int i4111111 = i9;
                                                                int i4111112 = i4;
                                                                int i4111113 = i5;
                                                                if (i7 != -1) {
                                                                    i15 = i7;
                                                                } else {
                                                                    i15 = 8;
                                                                }
                                                                if (i10 != -1) {
                                                                    i17 = i10;
                                                                } else {
                                                                    i16 = mmkVar6.q;
                                                                    if (i16 != -1) {
                                                                        i17 = i16;
                                                                    } else {
                                                                        i17 = 8;
                                                                    }
                                                                }
                                                                if (mmkVar6.F != -1.0f) {
                                                                    bArr = null;
                                                                } else {
                                                                    bArr = null;
                                                                }
                                                                xz4 xz4Var13 = new xz4(i4111112, i4111111, i4111113, bArr, i15, i17);
                                                                str11 = mmkVar6.b;
                                                                if (str11 == null) {
                                                                    iIntValue = -1;
                                                                } else {
                                                                    iIntValue = -1;
                                                                }
                                                                if (mmkVar6.u == 0) {
                                                                    i18 = iIntValue;
                                                                } else {
                                                                    i18 = iIntValue;
                                                                }
                                                                nudVar.v = mmkVar6.o;
                                                                nudVar.w = mmkVar6.p;
                                                                nudVar.D = f;
                                                                nudVar.B = i18;
                                                                nudVar.E = mmkVar6.y;
                                                                nudVar.F = mmkVar6.z;
                                                                nudVar.G = xz4Var13;
                                                            } else if (!"application/x-subrip".equals(str10)) {
                                                                throw ParserException.a("Unexpected MIME type.", null);
                                                            }
                                                            str12 = mmkVar6.b;
                                                            if (str12 != null) {
                                                                nudVar.b = mmkVar6.b;
                                                            }
                                                            nudVar.a = Integer.toString(i41);
                                                            if (mmkVar6.a) {
                                                                str13 = str15;
                                                            } else {
                                                                str13 = "video/x-matroska";
                                                            }
                                                            nudVar.n = b4l.n(str13);
                                                            nudVar.o = b4l.n(str10);
                                                            nudVar.p = i11;
                                                            nudVar.d = mmkVar6.c0;
                                                            nudVar.e = i4111110;
                                                            nudVar.r = listSingletonList;
                                                            nudVar.k = str7;
                                                            nudVar.s = mmkVar6.n;
                                                            mmkVar6.e0 = new a(nudVar);
                                                            nmkVar = nmkVar;
                                                            mmkVar6.d0 = nmkVar.q0.I(mmkVar6.d, mmkVar6.f);
                                                            sparseArray2.put(mmkVar6.d, mmkVar6);
                                                        } else {
                                                            i11 = i3;
                                                        }
                                                        str10 = str5;
                                                        boolean z16 = mmkVar6.b0;
                                                        if (mmkVar6.a0) {
                                                            i12 = 2;
                                                        } else {
                                                            i12 = 0;
                                                        }
                                                        int i4111114 = (z16 ? 1 : 0) | i12;
                                                        nudVar = new nud();
                                                        if (b4l.i(str10)) {
                                                            nudVar.I = mmkVar6.Q;
                                                            nudVar.J = mmkVar6.S;
                                                            nudVar.K = mmkVar6.T;
                                                            nudVar.L = iD;
                                                        } else if (b4l.m(str10)) {
                                                            if (mmkVar6.t == 0) {
                                                                i20 = mmkVar6.r;
                                                                i13 = -1;
                                                                if (i20 == -1) {
                                                                    i20 = mmkVar6.o;
                                                                }
                                                                mmkVar6.r = i20;
                                                                i21 = mmkVar6.s;
                                                                if (i21 == -1) {
                                                                    i21 = mmkVar6.p;
                                                                }
                                                                mmkVar6.s = i21;
                                                            } else {
                                                                i13 = -1;
                                                            }
                                                            i14 = mmkVar6.r;
                                                            if (i14 != i13) {
                                                                f = -1.0f;
                                                            } else {
                                                                f = -1.0f;
                                                            }
                                                            if (i4 == -1) {
                                                                if (i9 == -1) {
                                                                    i4 = mmkVar6.A;
                                                                    i5 = mmkVar6.B;
                                                                    i9 = mmkVar6.C;
                                                                } else {
                                                                    i4 = mmkVar6.A;
                                                                    i5 = mmkVar6.B;
                                                                    i9 = mmkVar6.C;
                                                                }
                                                            }
                                                            int i4111115 = i9;
                                                            int i4111116 = i4;
                                                            int i4111117 = i5;
                                                            if (i7 != -1) {
                                                                i15 = i7;
                                                            } else {
                                                                i15 = 8;
                                                            }
                                                            if (i10 != -1) {
                                                                i17 = i10;
                                                            } else {
                                                                i16 = mmkVar6.q;
                                                                if (i16 != -1) {
                                                                    i17 = i16;
                                                                } else {
                                                                    i17 = 8;
                                                                }
                                                            }
                                                            if (mmkVar6.F != -1.0f) {
                                                                bArr = null;
                                                            } else {
                                                                bArr = null;
                                                            }
                                                            xz4 xz4Var14 = new xz4(i4111116, i4111115, i4111117, bArr, i15, i17);
                                                            str11 = mmkVar6.b;
                                                            if (str11 == null) {
                                                                iIntValue = -1;
                                                            } else {
                                                                iIntValue = -1;
                                                            }
                                                            if (mmkVar6.u == 0) {
                                                                i18 = iIntValue;
                                                            } else {
                                                                i18 = iIntValue;
                                                            }
                                                            nudVar.v = mmkVar6.o;
                                                            nudVar.w = mmkVar6.p;
                                                            nudVar.D = f;
                                                            nudVar.B = i18;
                                                            nudVar.E = mmkVar6.y;
                                                            nudVar.F = mmkVar6.z;
                                                            nudVar.G = xz4Var14;
                                                        } else if (!"application/x-subrip".equals(str10)) {
                                                            throw ParserException.a("Unexpected MIME type.", null);
                                                        }
                                                        str12 = mmkVar6.b;
                                                        if (str12 != null) {
                                                            nudVar.b = mmkVar6.b;
                                                        }
                                                        nudVar.a = Integer.toString(i41);
                                                        if (mmkVar6.a) {
                                                            str13 = str15;
                                                        } else {
                                                            str13 = "video/x-matroska";
                                                        }
                                                        nudVar.n = b4l.n(str13);
                                                        nudVar.o = b4l.n(str10);
                                                        nudVar.p = i11;
                                                        nudVar.d = mmkVar6.c0;
                                                        nudVar.e = i4111114;
                                                        nudVar.r = listSingletonList;
                                                        nudVar.k = str7;
                                                        nudVar.s = mmkVar6.n;
                                                        mmkVar6.e0 = new a(nudVar);
                                                        nmkVar = nmkVar;
                                                        mmkVar6.d0 = nmkVar.q0.I(mmkVar6.d, mmkVar6.f);
                                                        sparseArray2.put(mmkVar6.d, mmkVar6);
                                                    } else {
                                                        i56 += 255;
                                                        i54 = i57 + 1;
                                                    }
                                                }
                                            } else {
                                                i52 += 255;
                                                i51++;
                                            }
                                            break;
                                        }
                                    } catch (ArrayIndexOutOfBoundsException unused2) {
                                    }
                                } catch (ArrayIndexOutOfBoundsException unused3) {
                                    r6 = 0;
                                }
                                throw ParserException.a("Error parsing vorbis codec private", r6);
                            case 5:
                                str4 = "audio/mpeg-L2";
                                nmkVar = nmkVar;
                                sparseArray2 = sparseArray2;
                                str5 = str4;
                                iD = -1;
                                i3 = 4096;
                                i7 = -1;
                                i9 = -1;
                                i4 = -1;
                                i5 = -1;
                                i10 = -1;
                                str7 = null;
                                listSingletonList = null;
                                if (mmkVar6.P != null) {
                                    i11 = i3;
                                    i860VarA = i860.a(new lop(mmkVar6.P));
                                    if (i860VarA != null) {
                                        str10 = "video/dolby-vision";
                                        str7 = i860VarA.b;
                                    }
                                    boolean z17 = mmkVar6.b0;
                                    if (mmkVar6.a0) {
                                        i12 = 2;
                                    } else {
                                        i12 = 0;
                                    }
                                    int i4111118 = (z17 ? 1 : 0) | i12;
                                    nudVar = new nud();
                                    if (b4l.i(str10)) {
                                        nudVar.I = mmkVar6.Q;
                                        nudVar.J = mmkVar6.S;
                                        nudVar.K = mmkVar6.T;
                                        nudVar.L = iD;
                                    } else if (b4l.m(str10)) {
                                        if (mmkVar6.t == 0) {
                                            i20 = mmkVar6.r;
                                            i13 = -1;
                                            if (i20 == -1) {
                                                i20 = mmkVar6.o;
                                            }
                                            mmkVar6.r = i20;
                                            i21 = mmkVar6.s;
                                            if (i21 == -1) {
                                                i21 = mmkVar6.p;
                                            }
                                            mmkVar6.s = i21;
                                        } else {
                                            i13 = -1;
                                        }
                                        i14 = mmkVar6.r;
                                        if (i14 != i13) {
                                            f = -1.0f;
                                        } else {
                                            f = -1.0f;
                                        }
                                        if (i4 == -1) {
                                            if (i9 == -1) {
                                                i4 = mmkVar6.A;
                                                i5 = mmkVar6.B;
                                                i9 = mmkVar6.C;
                                            } else {
                                                i4 = mmkVar6.A;
                                                i5 = mmkVar6.B;
                                                i9 = mmkVar6.C;
                                            }
                                        }
                                        int i4111119 = i9;
                                        int i41111110 = i4;
                                        int i41111111 = i5;
                                        if (i7 != -1) {
                                            i15 = i7;
                                        } else {
                                            i15 = 8;
                                        }
                                        if (i10 != -1) {
                                            i17 = i10;
                                        } else {
                                            i16 = mmkVar6.q;
                                            if (i16 != -1) {
                                                i17 = i16;
                                            } else {
                                                i17 = 8;
                                            }
                                        }
                                        if (mmkVar6.F != -1.0f) {
                                            bArr = null;
                                        } else {
                                            bArr = null;
                                        }
                                        xz4 xz4Var15 = new xz4(i41111110, i4111119, i41111111, bArr, i15, i17);
                                        str11 = mmkVar6.b;
                                        if (str11 == null) {
                                            iIntValue = -1;
                                        } else {
                                            iIntValue = -1;
                                        }
                                        if (mmkVar6.u == 0) {
                                            i18 = iIntValue;
                                        } else {
                                            i18 = iIntValue;
                                        }
                                        nudVar.v = mmkVar6.o;
                                        nudVar.w = mmkVar6.p;
                                        nudVar.D = f;
                                        nudVar.B = i18;
                                        nudVar.E = mmkVar6.y;
                                        nudVar.F = mmkVar6.z;
                                        nudVar.G = xz4Var15;
                                    } else if (!"application/x-subrip".equals(str10)) {
                                        throw ParserException.a("Unexpected MIME type.", null);
                                    }
                                    str12 = mmkVar6.b;
                                    if (str12 != null) {
                                        nudVar.b = mmkVar6.b;
                                    }
                                    nudVar.a = Integer.toString(i41);
                                    if (mmkVar6.a) {
                                        str13 = str15;
                                    } else {
                                        str13 = "video/x-matroska";
                                    }
                                    nudVar.n = b4l.n(str13);
                                    nudVar.o = b4l.n(str10);
                                    nudVar.p = i11;
                                    nudVar.d = mmkVar6.c0;
                                    nudVar.e = i4111118;
                                    nudVar.r = listSingletonList;
                                    nudVar.k = str7;
                                    nudVar.s = mmkVar6.n;
                                    mmkVar6.e0 = new a(nudVar);
                                    nmkVar = nmkVar;
                                    mmkVar6.d0 = nmkVar.q0.I(mmkVar6.d, mmkVar6.f);
                                    sparseArray2.put(mmkVar6.d, mmkVar6);
                                } else {
                                    i11 = i3;
                                }
                                str10 = str5;
                                boolean z18 = mmkVar6.b0;
                                if (mmkVar6.a0) {
                                    i12 = 2;
                                } else {
                                    i12 = 0;
                                }
                                int i41111112 = (z18 ? 1 : 0) | i12;
                                nudVar = new nud();
                                if (b4l.i(str10)) {
                                    nudVar.I = mmkVar6.Q;
                                    nudVar.J = mmkVar6.S;
                                    nudVar.K = mmkVar6.T;
                                    nudVar.L = iD;
                                } else if (b4l.m(str10)) {
                                    if (mmkVar6.t == 0) {
                                        i20 = mmkVar6.r;
                                        i13 = -1;
                                        if (i20 == -1) {
                                            i20 = mmkVar6.o;
                                        }
                                        mmkVar6.r = i20;
                                        i21 = mmkVar6.s;
                                        if (i21 == -1) {
                                            i21 = mmkVar6.p;
                                        }
                                        mmkVar6.s = i21;
                                    } else {
                                        i13 = -1;
                                    }
                                    i14 = mmkVar6.r;
                                    if (i14 != i13) {
                                        f = -1.0f;
                                    } else {
                                        f = -1.0f;
                                    }
                                    if (i4 == -1) {
                                        if (i9 == -1) {
                                            i4 = mmkVar6.A;
                                            i5 = mmkVar6.B;
                                            i9 = mmkVar6.C;
                                        } else {
                                            i4 = mmkVar6.A;
                                            i5 = mmkVar6.B;
                                            i9 = mmkVar6.C;
                                        }
                                    }
                                    int i41111113 = i9;
                                    int i41111114 = i4;
                                    int i41111115 = i5;
                                    if (i7 != -1) {
                                        i15 = i7;
                                    } else {
                                        i15 = 8;
                                    }
                                    if (i10 != -1) {
                                        i17 = i10;
                                    } else {
                                        i16 = mmkVar6.q;
                                        if (i16 != -1) {
                                            i17 = i16;
                                        } else {
                                            i17 = 8;
                                        }
                                    }
                                    if (mmkVar6.F != -1.0f) {
                                        bArr = null;
                                    } else {
                                        bArr = null;
                                    }
                                    xz4 xz4Var16 = new xz4(i41111114, i41111113, i41111115, bArr, i15, i17);
                                    str11 = mmkVar6.b;
                                    if (str11 == null) {
                                        iIntValue = -1;
                                    } else {
                                        iIntValue = -1;
                                    }
                                    if (mmkVar6.u == 0) {
                                        i18 = iIntValue;
                                    } else {
                                        i18 = iIntValue;
                                    }
                                    nudVar.v = mmkVar6.o;
                                    nudVar.w = mmkVar6.p;
                                    nudVar.D = f;
                                    nudVar.B = i18;
                                    nudVar.E = mmkVar6.y;
                                    nudVar.F = mmkVar6.z;
                                    nudVar.G = xz4Var16;
                                } else if (!"application/x-subrip".equals(str10)) {
                                    throw ParserException.a("Unexpected MIME type.", null);
                                }
                                str12 = mmkVar6.b;
                                if (str12 != null) {
                                    nudVar.b = mmkVar6.b;
                                }
                                nudVar.a = Integer.toString(i41);
                                if (mmkVar6.a) {
                                    str13 = str15;
                                } else {
                                    str13 = "video/x-matroska";
                                }
                                nudVar.n = b4l.n(str13);
                                nudVar.o = b4l.n(str10);
                                nudVar.p = i11;
                                nudVar.d = mmkVar6.c0;
                                nudVar.e = i41111112;
                                nudVar.r = listSingletonList;
                                nudVar.k = str7;
                                nudVar.s = mmkVar6.n;
                                mmkVar6.e0 = new a(nudVar);
                                nmkVar = nmkVar;
                                mmkVar6.d0 = nmkVar.q0.I(mmkVar6.d, mmkVar6.f);
                                sparseArray2.put(mmkVar6.d, mmkVar6);
                                break;
                            case 6:
                                str4 = "audio/mpeg";
                                nmkVar = nmkVar;
                                sparseArray2 = sparseArray2;
                                str5 = str4;
                                iD = -1;
                                i3 = 4096;
                                i7 = -1;
                                i9 = -1;
                                i4 = -1;
                                i5 = -1;
                                i10 = -1;
                                str7 = null;
                                listSingletonList = null;
                                if (mmkVar6.P != null) {
                                    i11 = i3;
                                    i860VarA = i860.a(new lop(mmkVar6.P));
                                    if (i860VarA != null) {
                                        str10 = "video/dolby-vision";
                                        str7 = i860VarA.b;
                                    }
                                    boolean z19 = mmkVar6.b0;
                                    if (mmkVar6.a0) {
                                        i12 = 2;
                                    } else {
                                        i12 = 0;
                                    }
                                    int i41111116 = (z19 ? 1 : 0) | i12;
                                    nudVar = new nud();
                                    if (b4l.i(str10)) {
                                        nudVar.I = mmkVar6.Q;
                                        nudVar.J = mmkVar6.S;
                                        nudVar.K = mmkVar6.T;
                                        nudVar.L = iD;
                                    } else if (b4l.m(str10)) {
                                        if (mmkVar6.t == 0) {
                                            i20 = mmkVar6.r;
                                            i13 = -1;
                                            if (i20 == -1) {
                                                i20 = mmkVar6.o;
                                            }
                                            mmkVar6.r = i20;
                                            i21 = mmkVar6.s;
                                            if (i21 == -1) {
                                                i21 = mmkVar6.p;
                                            }
                                            mmkVar6.s = i21;
                                        } else {
                                            i13 = -1;
                                        }
                                        i14 = mmkVar6.r;
                                        if (i14 != i13) {
                                            f = -1.0f;
                                        } else {
                                            f = -1.0f;
                                        }
                                        if (i4 == -1) {
                                            if (i9 == -1) {
                                                i4 = mmkVar6.A;
                                                i5 = mmkVar6.B;
                                                i9 = mmkVar6.C;
                                            } else {
                                                i4 = mmkVar6.A;
                                                i5 = mmkVar6.B;
                                                i9 = mmkVar6.C;
                                            }
                                        }
                                        int i41111117 = i9;
                                        int i41111118 = i4;
                                        int i41111119 = i5;
                                        if (i7 != -1) {
                                            i15 = i7;
                                        } else {
                                            i15 = 8;
                                        }
                                        if (i10 != -1) {
                                            i17 = i10;
                                        } else {
                                            i16 = mmkVar6.q;
                                            if (i16 != -1) {
                                                i17 = i16;
                                            } else {
                                                i17 = 8;
                                            }
                                        }
                                        if (mmkVar6.F != -1.0f) {
                                            bArr = null;
                                        } else {
                                            bArr = null;
                                        }
                                        xz4 xz4Var17 = new xz4(i41111118, i41111117, i41111119, bArr, i15, i17);
                                        str11 = mmkVar6.b;
                                        if (str11 == null) {
                                            iIntValue = -1;
                                        } else {
                                            iIntValue = -1;
                                        }
                                        if (mmkVar6.u == 0) {
                                            i18 = iIntValue;
                                        } else {
                                            i18 = iIntValue;
                                        }
                                        nudVar.v = mmkVar6.o;
                                        nudVar.w = mmkVar6.p;
                                        nudVar.D = f;
                                        nudVar.B = i18;
                                        nudVar.E = mmkVar6.y;
                                        nudVar.F = mmkVar6.z;
                                        nudVar.G = xz4Var17;
                                    } else if (!"application/x-subrip".equals(str10)) {
                                        throw ParserException.a("Unexpected MIME type.", null);
                                    }
                                    str12 = mmkVar6.b;
                                    if (str12 != null) {
                                        nudVar.b = mmkVar6.b;
                                    }
                                    nudVar.a = Integer.toString(i41);
                                    if (mmkVar6.a) {
                                        str13 = str15;
                                    } else {
                                        str13 = "video/x-matroska";
                                    }
                                    nudVar.n = b4l.n(str13);
                                    nudVar.o = b4l.n(str10);
                                    nudVar.p = i11;
                                    nudVar.d = mmkVar6.c0;
                                    nudVar.e = i41111116;
                                    nudVar.r = listSingletonList;
                                    nudVar.k = str7;
                                    nudVar.s = mmkVar6.n;
                                    mmkVar6.e0 = new a(nudVar);
                                    nmkVar = nmkVar;
                                    mmkVar6.d0 = nmkVar.q0.I(mmkVar6.d, mmkVar6.f);
                                    sparseArray2.put(mmkVar6.d, mmkVar6);
                                } else {
                                    i11 = i3;
                                }
                                str10 = str5;
                                boolean z110 = mmkVar6.b0;
                                if (mmkVar6.a0) {
                                    i12 = 2;
                                } else {
                                    i12 = 0;
                                }
                                int i411111110 = (z110 ? 1 : 0) | i12;
                                nudVar = new nud();
                                if (b4l.i(str10)) {
                                    nudVar.I = mmkVar6.Q;
                                    nudVar.J = mmkVar6.S;
                                    nudVar.K = mmkVar6.T;
                                    nudVar.L = iD;
                                } else if (b4l.m(str10)) {
                                    if (mmkVar6.t == 0) {
                                        i20 = mmkVar6.r;
                                        i13 = -1;
                                        if (i20 == -1) {
                                            i20 = mmkVar6.o;
                                        }
                                        mmkVar6.r = i20;
                                        i21 = mmkVar6.s;
                                        if (i21 == -1) {
                                            i21 = mmkVar6.p;
                                        }
                                        mmkVar6.s = i21;
                                    } else {
                                        i13 = -1;
                                    }
                                    i14 = mmkVar6.r;
                                    if (i14 != i13) {
                                        f = -1.0f;
                                    } else {
                                        f = -1.0f;
                                    }
                                    if (i4 == -1) {
                                        if (i9 == -1) {
                                            i4 = mmkVar6.A;
                                            i5 = mmkVar6.B;
                                            i9 = mmkVar6.C;
                                        } else {
                                            i4 = mmkVar6.A;
                                            i5 = mmkVar6.B;
                                            i9 = mmkVar6.C;
                                        }
                                    }
                                    int i411111111 = i9;
                                    int i411111112 = i4;
                                    int i411111113 = i5;
                                    if (i7 != -1) {
                                        i15 = i7;
                                    } else {
                                        i15 = 8;
                                    }
                                    if (i10 != -1) {
                                        i17 = i10;
                                    } else {
                                        i16 = mmkVar6.q;
                                        if (i16 != -1) {
                                            i17 = i16;
                                        } else {
                                            i17 = 8;
                                        }
                                    }
                                    if (mmkVar6.F != -1.0f) {
                                        bArr = null;
                                    } else {
                                        bArr = null;
                                    }
                                    xz4 xz4Var18 = new xz4(i411111112, i411111111, i411111113, bArr, i15, i17);
                                    str11 = mmkVar6.b;
                                    if (str11 == null) {
                                        iIntValue = -1;
                                    } else {
                                        iIntValue = -1;
                                    }
                                    if (mmkVar6.u == 0) {
                                        i18 = iIntValue;
                                    } else {
                                        i18 = iIntValue;
                                    }
                                    nudVar.v = mmkVar6.o;
                                    nudVar.w = mmkVar6.p;
                                    nudVar.D = f;
                                    nudVar.B = i18;
                                    nudVar.E = mmkVar6.y;
                                    nudVar.F = mmkVar6.z;
                                    nudVar.G = xz4Var18;
                                } else if (!"application/x-subrip".equals(str10)) {
                                    throw ParserException.a("Unexpected MIME type.", null);
                                }
                                str12 = mmkVar6.b;
                                if (str12 != null) {
                                    nudVar.b = mmkVar6.b;
                                }
                                nudVar.a = Integer.toString(i41);
                                if (mmkVar6.a) {
                                    str13 = str15;
                                } else {
                                    str13 = "video/x-matroska";
                                }
                                nudVar.n = b4l.n(str13);
                                nudVar.o = b4l.n(str10);
                                nudVar.p = i11;
                                nudVar.d = mmkVar6.c0;
                                nudVar.e = i411111110;
                                nudVar.r = listSingletonList;
                                nudVar.k = str7;
                                nudVar.s = mmkVar6.n;
                                mmkVar6.e0 = new a(nudVar);
                                nmkVar = nmkVar;
                                mmkVar6.d0 = nmkVar.q0.I(mmkVar6.d, mmkVar6.f);
                                sparseArray2.put(mmkVar6.d, mmkVar6);
                                break;
                            case 7:
                                lop lopVar3 = new lop(mmkVar6.a(mmkVar6.c));
                                try {
                                    lopVar3.N(16);
                                    Q = lopVar3.q();
                                    try {
                                        if (Q == 1482049860) {
                                            pair = new Pair("video/divx", null);
                                        } else if (Q != 859189832) {
                                            if (Q == 826496599) {
                                                int i63 = lopVar3.b + 20;
                                                byte[] bArr6 = lopVar3.a;
                                                while (true) {
                                                    if (i63 >= bArr6.length - 4) {
                                                        throw ParserException.a("Failed to find FourCC VC1 initialization data", null);
                                                    }
                                                    if (bArr6[i63] == 0 && bArr6[i63 + 1] == 0 && bArr6[i63 + 2] == 1) {
                                                        if (bArr6[i63 + 3] == 15) {
                                                            pair = new Pair("video/wvc1", Collections.singletonList(Arrays.copyOfRange(bArr6, i63, bArr6.length)));
                                                        }
                                                    }
                                                    i63++;
                                                }
                                            } else {
                                                sm30.I("MatroskaExtractor", "Unknown FourCC. Setting mimeType to video/x-unknown");
                                                str6 = null;
                                                pair = new Pair("video/x-unknown", null);
                                            }
                                            str7 = str6;
                                            str5 = (String) pair.first;
                                            listSingletonList = (List) pair.second;
                                            iD = -1;
                                            i3 = -1;
                                            i7 = -1;
                                            i9 = -1;
                                            i4 = -1;
                                            i5 = -1;
                                            i10 = -1;
                                            if (mmkVar6.P != null) {
                                                i11 = i3;
                                                i860VarA = i860.a(new lop(mmkVar6.P));
                                                if (i860VarA != null) {
                                                    str10 = "video/dolby-vision";
                                                    str7 = i860VarA.b;
                                                }
                                                boolean z111 = mmkVar6.b0;
                                                if (mmkVar6.a0) {
                                                    i12 = 2;
                                                } else {
                                                    i12 = 0;
                                                }
                                                int i411111114 = (z111 ? 1 : 0) | i12;
                                                nudVar = new nud();
                                                if (b4l.i(str10)) {
                                                    nudVar.I = mmkVar6.Q;
                                                    nudVar.J = mmkVar6.S;
                                                    nudVar.K = mmkVar6.T;
                                                    nudVar.L = iD;
                                                } else if (b4l.m(str10)) {
                                                    if (mmkVar6.t == 0) {
                                                        i20 = mmkVar6.r;
                                                        i13 = -1;
                                                        if (i20 == -1) {
                                                            i20 = mmkVar6.o;
                                                        }
                                                        mmkVar6.r = i20;
                                                        i21 = mmkVar6.s;
                                                        if (i21 == -1) {
                                                            i21 = mmkVar6.p;
                                                        }
                                                        mmkVar6.s = i21;
                                                    } else {
                                                        i13 = -1;
                                                    }
                                                    i14 = mmkVar6.r;
                                                    if (i14 != i13) {
                                                        f = -1.0f;
                                                    } else {
                                                        f = -1.0f;
                                                    }
                                                    if (i4 == -1) {
                                                        if (i9 == -1) {
                                                            i4 = mmkVar6.A;
                                                            i5 = mmkVar6.B;
                                                            i9 = mmkVar6.C;
                                                        } else {
                                                            i4 = mmkVar6.A;
                                                            i5 = mmkVar6.B;
                                                            i9 = mmkVar6.C;
                                                        }
                                                    }
                                                    int i411111115 = i9;
                                                    int i411111116 = i4;
                                                    int i411111117 = i5;
                                                    if (i7 != -1) {
                                                        i15 = i7;
                                                    } else {
                                                        i15 = 8;
                                                    }
                                                    if (i10 != -1) {
                                                        i17 = i10;
                                                    } else {
                                                        i16 = mmkVar6.q;
                                                        if (i16 != -1) {
                                                            i17 = i16;
                                                        } else {
                                                            i17 = 8;
                                                        }
                                                    }
                                                    if (mmkVar6.F != -1.0f) {
                                                        bArr = null;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    xz4 xz4Var19 = new xz4(i411111116, i411111115, i411111117, bArr, i15, i17);
                                                    str11 = mmkVar6.b;
                                                    if (str11 == null) {
                                                        iIntValue = -1;
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    if (mmkVar6.u == 0) {
                                                        i18 = iIntValue;
                                                    } else {
                                                        i18 = iIntValue;
                                                    }
                                                    nudVar.v = mmkVar6.o;
                                                    nudVar.w = mmkVar6.p;
                                                    nudVar.D = f;
                                                    nudVar.B = i18;
                                                    nudVar.E = mmkVar6.y;
                                                    nudVar.F = mmkVar6.z;
                                                    nudVar.G = xz4Var19;
                                                } else if (!"application/x-subrip".equals(str10)) {
                                                    throw ParserException.a("Unexpected MIME type.", null);
                                                }
                                                str12 = mmkVar6.b;
                                                if (str12 != null) {
                                                    nudVar.b = mmkVar6.b;
                                                }
                                                nudVar.a = Integer.toString(i41);
                                                if (mmkVar6.a) {
                                                    str13 = str15;
                                                } else {
                                                    str13 = "video/x-matroska";
                                                }
                                                nudVar.n = b4l.n(str13);
                                                nudVar.o = b4l.n(str10);
                                                nudVar.p = i11;
                                                nudVar.d = mmkVar6.c0;
                                                nudVar.e = i411111114;
                                                nudVar.r = listSingletonList;
                                                nudVar.k = str7;
                                                nudVar.s = mmkVar6.n;
                                                mmkVar6.e0 = new a(nudVar);
                                                nmkVar = nmkVar;
                                                mmkVar6.d0 = nmkVar.q0.I(mmkVar6.d, mmkVar6.f);
                                                sparseArray2.put(mmkVar6.d, mmkVar6);
                                            } else {
                                                i11 = i3;
                                            }
                                            str10 = str5;
                                            boolean z112 = mmkVar6.b0;
                                            if (mmkVar6.a0) {
                                                i12 = 2;
                                            } else {
                                                i12 = 0;
                                            }
                                            int i411111118 = (z112 ? 1 : 0) | i12;
                                            nudVar = new nud();
                                            if (b4l.i(str10)) {
                                                nudVar.I = mmkVar6.Q;
                                                nudVar.J = mmkVar6.S;
                                                nudVar.K = mmkVar6.T;
                                                nudVar.L = iD;
                                            } else if (b4l.m(str10)) {
                                                if (mmkVar6.t == 0) {
                                                    i20 = mmkVar6.r;
                                                    i13 = -1;
                                                    if (i20 == -1) {
                                                        i20 = mmkVar6.o;
                                                    }
                                                    mmkVar6.r = i20;
                                                    i21 = mmkVar6.s;
                                                    if (i21 == -1) {
                                                        i21 = mmkVar6.p;
                                                    }
                                                    mmkVar6.s = i21;
                                                } else {
                                                    i13 = -1;
                                                }
                                                i14 = mmkVar6.r;
                                                if (i14 != i13) {
                                                    f = -1.0f;
                                                } else {
                                                    f = -1.0f;
                                                }
                                                if (i4 == -1) {
                                                    if (i9 == -1) {
                                                        i4 = mmkVar6.A;
                                                        i5 = mmkVar6.B;
                                                        i9 = mmkVar6.C;
                                                    } else {
                                                        i4 = mmkVar6.A;
                                                        i5 = mmkVar6.B;
                                                        i9 = mmkVar6.C;
                                                    }
                                                }
                                                int i411111119 = i9;
                                                int i4111111110 = i4;
                                                int i4111111111 = i5;
                                                if (i7 != -1) {
                                                    i15 = i7;
                                                } else {
                                                    i15 = 8;
                                                }
                                                if (i10 != -1) {
                                                    i17 = i10;
                                                } else {
                                                    i16 = mmkVar6.q;
                                                    if (i16 != -1) {
                                                        i17 = i16;
                                                    } else {
                                                        i17 = 8;
                                                    }
                                                }
                                                if (mmkVar6.F != -1.0f) {
                                                    bArr = null;
                                                } else {
                                                    bArr = null;
                                                }
                                                xz4 xz4Var110 = new xz4(i4111111110, i411111119, i4111111111, bArr, i15, i17);
                                                str11 = mmkVar6.b;
                                                if (str11 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (mmkVar6.u == 0) {
                                                    i18 = iIntValue;
                                                } else {
                                                    i18 = iIntValue;
                                                }
                                                nudVar.v = mmkVar6.o;
                                                nudVar.w = mmkVar6.p;
                                                nudVar.D = f;
                                                nudVar.B = i18;
                                                nudVar.E = mmkVar6.y;
                                                nudVar.F = mmkVar6.z;
                                                nudVar.G = xz4Var110;
                                            } else if (!"application/x-subrip".equals(str10)) {
                                                throw ParserException.a("Unexpected MIME type.", null);
                                            }
                                            str12 = mmkVar6.b;
                                            if (str12 != null) {
                                                nudVar.b = mmkVar6.b;
                                            }
                                            nudVar.a = Integer.toString(i41);
                                            if (mmkVar6.a) {
                                                str13 = str15;
                                            } else {
                                                str13 = "video/x-matroska";
                                            }
                                            nudVar.n = b4l.n(str13);
                                            nudVar.o = b4l.n(str10);
                                            nudVar.p = i11;
                                            nudVar.d = mmkVar6.c0;
                                            nudVar.e = i411111118;
                                            nudVar.r = listSingletonList;
                                            nudVar.k = str7;
                                            nudVar.s = mmkVar6.n;
                                            mmkVar6.e0 = new a(nudVar);
                                            nmkVar = nmkVar;
                                            mmkVar6.d0 = nmkVar.q0.I(mmkVar6.d, mmkVar6.f);
                                            sparseArray2.put(mmkVar6.d, mmkVar6);
                                        } else {
                                            pair = new Pair("video/3gpp", null);
                                        }
                                        str6 = null;
                                        str7 = str6;
                                        str5 = (String) pair.first;
                                        listSingletonList = (List) pair.second;
                                        iD = -1;
                                        i3 = -1;
                                        i7 = -1;
                                        i9 = -1;
                                        i4 = -1;
                                        i5 = -1;
                                        i10 = -1;
                                        if (mmkVar6.P != null) {
                                            i11 = i3;
                                            i860VarA = i860.a(new lop(mmkVar6.P));
                                            if (i860VarA != null) {
                                                str10 = "video/dolby-vision";
                                                str7 = i860VarA.b;
                                            }
                                            boolean z113 = mmkVar6.b0;
                                            if (mmkVar6.a0) {
                                                i12 = 2;
                                            } else {
                                                i12 = 0;
                                            }
                                            int i4111111112 = (z113 ? 1 : 0) | i12;
                                            nudVar = new nud();
                                            if (b4l.i(str10)) {
                                                nudVar.I = mmkVar6.Q;
                                                nudVar.J = mmkVar6.S;
                                                nudVar.K = mmkVar6.T;
                                                nudVar.L = iD;
                                            } else if (b4l.m(str10)) {
                                                if (mmkVar6.t == 0) {
                                                    i20 = mmkVar6.r;
                                                    i13 = -1;
                                                    if (i20 == -1) {
                                                        i20 = mmkVar6.o;
                                                    }
                                                    mmkVar6.r = i20;
                                                    i21 = mmkVar6.s;
                                                    if (i21 == -1) {
                                                        i21 = mmkVar6.p;
                                                    }
                                                    mmkVar6.s = i21;
                                                } else {
                                                    i13 = -1;
                                                }
                                                i14 = mmkVar6.r;
                                                if (i14 != i13) {
                                                    f = -1.0f;
                                                } else {
                                                    f = -1.0f;
                                                }
                                                if (i4 == -1) {
                                                    if (i9 == -1) {
                                                        i4 = mmkVar6.A;
                                                        i5 = mmkVar6.B;
                                                        i9 = mmkVar6.C;
                                                    } else {
                                                        i4 = mmkVar6.A;
                                                        i5 = mmkVar6.B;
                                                        i9 = mmkVar6.C;
                                                    }
                                                }
                                                int i4111111113 = i9;
                                                int i4111111114 = i4;
                                                int i4111111115 = i5;
                                                if (i7 != -1) {
                                                    i15 = i7;
                                                } else {
                                                    i15 = 8;
                                                }
                                                if (i10 != -1) {
                                                    i17 = i10;
                                                } else {
                                                    i16 = mmkVar6.q;
                                                    if (i16 != -1) {
                                                        i17 = i16;
                                                    } else {
                                                        i17 = 8;
                                                    }
                                                }
                                                if (mmkVar6.F != -1.0f) {
                                                    bArr = null;
                                                } else {
                                                    bArr = null;
                                                }
                                                xz4 xz4Var111 = new xz4(i4111111114, i4111111113, i4111111115, bArr, i15, i17);
                                                str11 = mmkVar6.b;
                                                if (str11 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (mmkVar6.u == 0) {
                                                    i18 = iIntValue;
                                                } else {
                                                    i18 = iIntValue;
                                                }
                                                nudVar.v = mmkVar6.o;
                                                nudVar.w = mmkVar6.p;
                                                nudVar.D = f;
                                                nudVar.B = i18;
                                                nudVar.E = mmkVar6.y;
                                                nudVar.F = mmkVar6.z;
                                                nudVar.G = xz4Var111;
                                            } else if (!"application/x-subrip".equals(str10)) {
                                                throw ParserException.a("Unexpected MIME type.", null);
                                            }
                                            str12 = mmkVar6.b;
                                            if (str12 != null) {
                                                nudVar.b = mmkVar6.b;
                                            }
                                            nudVar.a = Integer.toString(i41);
                                            if (mmkVar6.a) {
                                                str13 = str15;
                                            } else {
                                                str13 = "video/x-matroska";
                                            }
                                            nudVar.n = b4l.n(str13);
                                            nudVar.o = b4l.n(str10);
                                            nudVar.p = i11;
                                            nudVar.d = mmkVar6.c0;
                                            nudVar.e = i4111111112;
                                            nudVar.r = listSingletonList;
                                            nudVar.k = str7;
                                            nudVar.s = mmkVar6.n;
                                            mmkVar6.e0 = new a(nudVar);
                                            nmkVar = nmkVar;
                                            mmkVar6.d0 = nmkVar.q0.I(mmkVar6.d, mmkVar6.f);
                                            sparseArray2.put(mmkVar6.d, mmkVar6);
                                        } else {
                                            i11 = i3;
                                        }
                                        str10 = str5;
                                        boolean z114 = mmkVar6.b0;
                                        if (mmkVar6.a0) {
                                            i12 = 2;
                                        } else {
                                            i12 = 0;
                                        }
                                        int i4111111116 = (z114 ? 1 : 0) | i12;
                                        nudVar = new nud();
                                        if (b4l.i(str10)) {
                                            nudVar.I = mmkVar6.Q;
                                            nudVar.J = mmkVar6.S;
                                            nudVar.K = mmkVar6.T;
                                            nudVar.L = iD;
                                        } else if (b4l.m(str10)) {
                                            if (mmkVar6.t == 0) {
                                                i20 = mmkVar6.r;
                                                i13 = -1;
                                                if (i20 == -1) {
                                                    i20 = mmkVar6.o;
                                                }
                                                mmkVar6.r = i20;
                                                i21 = mmkVar6.s;
                                                if (i21 == -1) {
                                                    i21 = mmkVar6.p;
                                                }
                                                mmkVar6.s = i21;
                                            } else {
                                                i13 = -1;
                                            }
                                            i14 = mmkVar6.r;
                                            if (i14 != i13) {
                                                f = -1.0f;
                                            } else {
                                                f = -1.0f;
                                            }
                                            if (i4 == -1) {
                                                if (i9 == -1) {
                                                    i4 = mmkVar6.A;
                                                    i5 = mmkVar6.B;
                                                    i9 = mmkVar6.C;
                                                } else {
                                                    i4 = mmkVar6.A;
                                                    i5 = mmkVar6.B;
                                                    i9 = mmkVar6.C;
                                                }
                                            }
                                            int i4111111117 = i9;
                                            int i4111111118 = i4;
                                            int i4111111119 = i5;
                                            if (i7 != -1) {
                                                i15 = i7;
                                            } else {
                                                i15 = 8;
                                            }
                                            if (i10 != -1) {
                                                i17 = i10;
                                            } else {
                                                i16 = mmkVar6.q;
                                                if (i16 != -1) {
                                                    i17 = i16;
                                                } else {
                                                    i17 = 8;
                                                }
                                            }
                                            if (mmkVar6.F != -1.0f) {
                                                bArr = null;
                                            } else {
                                                bArr = null;
                                            }
                                            xz4 xz4Var112 = new xz4(i4111111118, i4111111117, i4111111119, bArr, i15, i17);
                                            str11 = mmkVar6.b;
                                            if (str11 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (mmkVar6.u == 0) {
                                                i18 = iIntValue;
                                            } else {
                                                i18 = iIntValue;
                                            }
                                            nudVar.v = mmkVar6.o;
                                            nudVar.w = mmkVar6.p;
                                            nudVar.D = f;
                                            nudVar.B = i18;
                                            nudVar.E = mmkVar6.y;
                                            nudVar.F = mmkVar6.z;
                                            nudVar.G = xz4Var112;
                                        } else if (!"application/x-subrip".equals(str10)) {
                                            throw ParserException.a("Unexpected MIME type.", null);
                                        }
                                        str12 = mmkVar6.b;
                                        if (str12 != null) {
                                            nudVar.b = mmkVar6.b;
                                        }
                                        nudVar.a = Integer.toString(i41);
                                        if (mmkVar6.a) {
                                            str13 = str15;
                                        } else {
                                            str13 = "video/x-matroska";
                                        }
                                        nudVar.n = b4l.n(str13);
                                        nudVar.o = b4l.n(str10);
                                        nudVar.p = i11;
                                        nudVar.d = mmkVar6.c0;
                                        nudVar.e = i4111111116;
                                        nudVar.r = listSingletonList;
                                        nudVar.k = str7;
                                        nudVar.s = mmkVar6.n;
                                        mmkVar6.e0 = new a(nudVar);
                                        nmkVar = nmkVar;
                                        mmkVar6.d0 = nmkVar.q0.I(mmkVar6.d, mmkVar6.f);
                                        sparseArray2.put(mmkVar6.d, mmkVar6);
                                    } catch (ArrayIndexOutOfBoundsException unused4) {
                                        throw ParserException.a("Error parsing FourCC private data", Q);
                                    }
                                } catch (ArrayIndexOutOfBoundsException unused5) {
                                    Q = 0;
                                }
                                break;
                            case 8:
                                i41 = i41;
                                str15 = "video/webm";
                                byte[] bArr7 = new byte[4];
                                System.arraycopy(mmkVar6.a(str16), 0, bArr7, 0, 4);
                                nmkVar = nmkVar;
                                listSingletonList = sfg.z(bArr7);
                                sparseArray2 = sparseArray2;
                                str5 = "application/dvbsubs";
                                iD = -1;
                                i3 = -1;
                                i7 = -1;
                                i9 = -1;
                                i4 = -1;
                                i5 = -1;
                                i10 = -1;
                                str7 = null;
                                if (mmkVar6.P != null) {
                                    i11 = i3;
                                    i860VarA = i860.a(new lop(mmkVar6.P));
                                    if (i860VarA != null) {
                                        str10 = "video/dolby-vision";
                                        str7 = i860VarA.b;
                                    }
                                    boolean z115 = mmkVar6.b0;
                                    if (mmkVar6.a0) {
                                        i12 = 2;
                                    } else {
                                        i12 = 0;
                                    }
                                    int i41111111110 = (z115 ? 1 : 0) | i12;
                                    nudVar = new nud();
                                    if (b4l.i(str10)) {
                                        nudVar.I = mmkVar6.Q;
                                        nudVar.J = mmkVar6.S;
                                        nudVar.K = mmkVar6.T;
                                        nudVar.L = iD;
                                    } else if (b4l.m(str10)) {
                                        if (mmkVar6.t == 0) {
                                            i20 = mmkVar6.r;
                                            i13 = -1;
                                            if (i20 == -1) {
                                                i20 = mmkVar6.o;
                                            }
                                            mmkVar6.r = i20;
                                            i21 = mmkVar6.s;
                                            if (i21 == -1) {
                                                i21 = mmkVar6.p;
                                            }
                                            mmkVar6.s = i21;
                                        } else {
                                            i13 = -1;
                                        }
                                        i14 = mmkVar6.r;
                                        if (i14 != i13) {
                                            f = -1.0f;
                                        } else {
                                            f = -1.0f;
                                        }
                                        if (i4 == -1) {
                                            if (i9 == -1) {
                                                i4 = mmkVar6.A;
                                                i5 = mmkVar6.B;
                                                i9 = mmkVar6.C;
                                            } else {
                                                i4 = mmkVar6.A;
                                                i5 = mmkVar6.B;
                                                i9 = mmkVar6.C;
                                            }
                                        }
                                        int i41111111111 = i9;
                                        int i41111111112 = i4;
                                        int i41111111113 = i5;
                                        if (i7 != -1) {
                                            i15 = i7;
                                        } else {
                                            i15 = 8;
                                        }
                                        if (i10 != -1) {
                                            i17 = i10;
                                        } else {
                                            i16 = mmkVar6.q;
                                            if (i16 != -1) {
                                                i17 = i16;
                                            } else {
                                                i17 = 8;
                                            }
                                        }
                                        if (mmkVar6.F != -1.0f) {
                                            bArr = null;
                                        } else {
                                            bArr = null;
                                        }
                                        xz4 xz4Var113 = new xz4(i41111111112, i41111111111, i41111111113, bArr, i15, i17);
                                        str11 = mmkVar6.b;
                                        if (str11 == null) {
                                            iIntValue = -1;
                                        } else {
                                            iIntValue = -1;
                                        }
                                        if (mmkVar6.u == 0) {
                                            i18 = iIntValue;
                                        } else {
                                            i18 = iIntValue;
                                        }
                                        nudVar.v = mmkVar6.o;
                                        nudVar.w = mmkVar6.p;
                                        nudVar.D = f;
                                        nudVar.B = i18;
                                        nudVar.E = mmkVar6.y;
                                        nudVar.F = mmkVar6.z;
                                        nudVar.G = xz4Var113;
                                    } else if (!"application/x-subrip".equals(str10)) {
                                        throw ParserException.a("Unexpected MIME type.", null);
                                    }
                                    str12 = mmkVar6.b;
                                    if (str12 != null) {
                                        nudVar.b = mmkVar6.b;
                                    }
                                    nudVar.a = Integer.toString(i41);
                                    if (mmkVar6.a) {
                                        str13 = str15;
                                    } else {
                                        str13 = "video/x-matroska";
                                    }
                                    nudVar.n = b4l.n(str13);
                                    nudVar.o = b4l.n(str10);
                                    nudVar.p = i11;
                                    nudVar.d = mmkVar6.c0;
                                    nudVar.e = i41111111110;
                                    nudVar.r = listSingletonList;
                                    nudVar.k = str7;
                                    nudVar.s = mmkVar6.n;
                                    mmkVar6.e0 = new a(nudVar);
                                    nmkVar = nmkVar;
                                    mmkVar6.d0 = nmkVar.q0.I(mmkVar6.d, mmkVar6.f);
                                    sparseArray2.put(mmkVar6.d, mmkVar6);
                                } else {
                                    i11 = i3;
                                }
                                str10 = str5;
                                boolean z116 = mmkVar6.b0;
                                if (mmkVar6.a0) {
                                    i12 = 2;
                                } else {
                                    i12 = 0;
                                }
                                int i41111111114 = (z116 ? 1 : 0) | i12;
                                nudVar = new nud();
                                if (b4l.i(str10)) {
                                    nudVar.I = mmkVar6.Q;
                                    nudVar.J = mmkVar6.S;
                                    nudVar.K = mmkVar6.T;
                                    nudVar.L = iD;
                                } else if (b4l.m(str10)) {
                                    if (mmkVar6.t == 0) {
                                        i20 = mmkVar6.r;
                                        i13 = -1;
                                        if (i20 == -1) {
                                            i20 = mmkVar6.o;
                                        }
                                        mmkVar6.r = i20;
                                        i21 = mmkVar6.s;
                                        if (i21 == -1) {
                                            i21 = mmkVar6.p;
                                        }
                                        mmkVar6.s = i21;
                                    } else {
                                        i13 = -1;
                                    }
                                    i14 = mmkVar6.r;
                                    if (i14 != i13) {
                                        f = -1.0f;
                                    } else {
                                        f = -1.0f;
                                    }
                                    if (i4 == -1) {
                                        if (i9 == -1) {
                                            i4 = mmkVar6.A;
                                            i5 = mmkVar6.B;
                                            i9 = mmkVar6.C;
                                        } else {
                                            i4 = mmkVar6.A;
                                            i5 = mmkVar6.B;
                                            i9 = mmkVar6.C;
                                        }
                                    }
                                    int i41111111115 = i9;
                                    int i41111111116 = i4;
                                    int i41111111117 = i5;
                                    if (i7 != -1) {
                                        i15 = i7;
                                    } else {
                                        i15 = 8;
                                    }
                                    if (i10 != -1) {
                                        i17 = i10;
                                    } else {
                                        i16 = mmkVar6.q;
                                        if (i16 != -1) {
                                            i17 = i16;
                                        } else {
                                            i17 = 8;
                                        }
                                    }
                                    if (mmkVar6.F != -1.0f) {
                                        bArr = null;
                                    } else {
                                        bArr = null;
                                    }
                                    xz4 xz4Var114 = new xz4(i41111111116, i41111111115, i41111111117, bArr, i15, i17);
                                    str11 = mmkVar6.b;
                                    if (str11 == null) {
                                        iIntValue = -1;
                                    } else {
                                        iIntValue = -1;
                                    }
                                    if (mmkVar6.u == 0) {
                                        i18 = iIntValue;
                                    } else {
                                        i18 = iIntValue;
                                    }
                                    nudVar.v = mmkVar6.o;
                                    nudVar.w = mmkVar6.p;
                                    nudVar.D = f;
                                    nudVar.B = i18;
                                    nudVar.E = mmkVar6.y;
                                    nudVar.F = mmkVar6.z;
                                    nudVar.G = xz4Var114;
                                } else if (!"application/x-subrip".equals(str10)) {
                                    throw ParserException.a("Unexpected MIME type.", null);
                                }
                                str12 = mmkVar6.b;
                                if (str12 != null) {
                                    nudVar.b = mmkVar6.b;
                                }
                                nudVar.a = Integer.toString(i41);
                                if (mmkVar6.a) {
                                    str13 = str15;
                                } else {
                                    str13 = "video/x-matroska";
                                }
                                nudVar.n = b4l.n(str13);
                                nudVar.o = b4l.n(str10);
                                nudVar.p = i11;
                                nudVar.d = mmkVar6.c0;
                                nudVar.e = i41111111114;
                                nudVar.r = listSingletonList;
                                nudVar.k = str7;
                                nudVar.s = mmkVar6.n;
                                mmkVar6.e0 = new a(nudVar);
                                nmkVar = nmkVar;
                                mmkVar6.d0 = nmkVar.q0.I(mmkVar6.d, mmkVar6.f);
                                sparseArray2.put(mmkVar6.d, mmkVar6);
                                break;
                            case 10:
                                vw2 vw2VarA = vw2.a(new lop(mmkVar6.a(mmkVar6.c)));
                                ArrayList arrayList3 = vw2VarA.a;
                                mmkVar6.f0 = vw2VarA.b;
                                str8 = vw2VarA.l;
                                i4 = vw2VarA.g;
                                i5 = vw2VarA.i;
                                i6 = vw2VarA.h;
                                list = arrayList3;
                                i7 = vw2VarA.e;
                                i8 = vw2VarA.f;
                                str9 = "video/avc";
                                str5 = str9;
                                i3 = -1;
                                listSingletonList = list;
                                str7 = str8;
                                i9 = i6;
                                i10 = i8;
                                iD = -1;
                                if (mmkVar6.P != null) {
                                    i11 = i3;
                                    i860VarA = i860.a(new lop(mmkVar6.P));
                                    if (i860VarA != null) {
                                        str10 = "video/dolby-vision";
                                        str7 = i860VarA.b;
                                    }
                                    boolean z117 = mmkVar6.b0;
                                    if (mmkVar6.a0) {
                                        i12 = 2;
                                    } else {
                                        i12 = 0;
                                    }
                                    int i41111111118 = (z117 ? 1 : 0) | i12;
                                    nudVar = new nud();
                                    if (b4l.i(str10)) {
                                        nudVar.I = mmkVar6.Q;
                                        nudVar.J = mmkVar6.S;
                                        nudVar.K = mmkVar6.T;
                                        nudVar.L = iD;
                                    } else if (b4l.m(str10)) {
                                        if (mmkVar6.t == 0) {
                                            i20 = mmkVar6.r;
                                            i13 = -1;
                                            if (i20 == -1) {
                                                i20 = mmkVar6.o;
                                            }
                                            mmkVar6.r = i20;
                                            i21 = mmkVar6.s;
                                            if (i21 == -1) {
                                                i21 = mmkVar6.p;
                                            }
                                            mmkVar6.s = i21;
                                        } else {
                                            i13 = -1;
                                        }
                                        i14 = mmkVar6.r;
                                        if (i14 != i13) {
                                            f = -1.0f;
                                        } else {
                                            f = -1.0f;
                                        }
                                        if (i4 == -1) {
                                            if (i9 == -1) {
                                                i4 = mmkVar6.A;
                                                i5 = mmkVar6.B;
                                                i9 = mmkVar6.C;
                                            } else {
                                                i4 = mmkVar6.A;
                                                i5 = mmkVar6.B;
                                                i9 = mmkVar6.C;
                                            }
                                        }
                                        int i41111111119 = i9;
                                        int i411111111110 = i4;
                                        int i411111111111 = i5;
                                        if (i7 != -1) {
                                            i15 = i7;
                                        } else {
                                            i15 = 8;
                                        }
                                        if (i10 != -1) {
                                            i17 = i10;
                                        } else {
                                            i16 = mmkVar6.q;
                                            if (i16 != -1) {
                                                i17 = i16;
                                            } else {
                                                i17 = 8;
                                            }
                                        }
                                        if (mmkVar6.F != -1.0f) {
                                            bArr = null;
                                        } else {
                                            bArr = null;
                                        }
                                        xz4 xz4Var115 = new xz4(i411111111110, i41111111119, i411111111111, bArr, i15, i17);
                                        str11 = mmkVar6.b;
                                        if (str11 == null) {
                                            iIntValue = -1;
                                        } else {
                                            iIntValue = -1;
                                        }
                                        if (mmkVar6.u == 0) {
                                            i18 = iIntValue;
                                        } else {
                                            i18 = iIntValue;
                                        }
                                        nudVar.v = mmkVar6.o;
                                        nudVar.w = mmkVar6.p;
                                        nudVar.D = f;
                                        nudVar.B = i18;
                                        nudVar.E = mmkVar6.y;
                                        nudVar.F = mmkVar6.z;
                                        nudVar.G = xz4Var115;
                                    } else if (!"application/x-subrip".equals(str10)) {
                                        throw ParserException.a("Unexpected MIME type.", null);
                                    }
                                    str12 = mmkVar6.b;
                                    if (str12 != null) {
                                        nudVar.b = mmkVar6.b;
                                    }
                                    nudVar.a = Integer.toString(i41);
                                    if (mmkVar6.a) {
                                        str13 = str15;
                                    } else {
                                        str13 = "video/x-matroska";
                                    }
                                    nudVar.n = b4l.n(str13);
                                    nudVar.o = b4l.n(str10);
                                    nudVar.p = i11;
                                    nudVar.d = mmkVar6.c0;
                                    nudVar.e = i41111111118;
                                    nudVar.r = listSingletonList;
                                    nudVar.k = str7;
                                    nudVar.s = mmkVar6.n;
                                    mmkVar6.e0 = new a(nudVar);
                                    nmkVar = nmkVar;
                                    mmkVar6.d0 = nmkVar.q0.I(mmkVar6.d, mmkVar6.f);
                                    sparseArray2.put(mmkVar6.d, mmkVar6);
                                } else {
                                    i11 = i3;
                                }
                                str10 = str5;
                                boolean z118 = mmkVar6.b0;
                                if (mmkVar6.a0) {
                                    i12 = 2;
                                } else {
                                    i12 = 0;
                                }
                                int i411111111112 = (z118 ? 1 : 0) | i12;
                                nudVar = new nud();
                                if (b4l.i(str10)) {
                                    nudVar.I = mmkVar6.Q;
                                    nudVar.J = mmkVar6.S;
                                    nudVar.K = mmkVar6.T;
                                    nudVar.L = iD;
                                } else if (b4l.m(str10)) {
                                    if (mmkVar6.t == 0) {
                                        i20 = mmkVar6.r;
                                        i13 = -1;
                                        if (i20 == -1) {
                                            i20 = mmkVar6.o;
                                        }
                                        mmkVar6.r = i20;
                                        i21 = mmkVar6.s;
                                        if (i21 == -1) {
                                            i21 = mmkVar6.p;
                                        }
                                        mmkVar6.s = i21;
                                    } else {
                                        i13 = -1;
                                    }
                                    i14 = mmkVar6.r;
                                    if (i14 != i13) {
                                        f = -1.0f;
                                    } else {
                                        f = -1.0f;
                                    }
                                    if (i4 == -1) {
                                        if (i9 == -1) {
                                            i4 = mmkVar6.A;
                                            i5 = mmkVar6.B;
                                            i9 = mmkVar6.C;
                                        } else {
                                            i4 = mmkVar6.A;
                                            i5 = mmkVar6.B;
                                            i9 = mmkVar6.C;
                                        }
                                    }
                                    int i411111111113 = i9;
                                    int i411111111114 = i4;
                                    int i411111111115 = i5;
                                    if (i7 != -1) {
                                        i15 = i7;
                                    } else {
                                        i15 = 8;
                                    }
                                    if (i10 != -1) {
                                        i17 = i10;
                                    } else {
                                        i16 = mmkVar6.q;
                                        if (i16 != -1) {
                                            i17 = i16;
                                        } else {
                                            i17 = 8;
                                        }
                                    }
                                    if (mmkVar6.F != -1.0f) {
                                        bArr = null;
                                    } else {
                                        bArr = null;
                                    }
                                    xz4 xz4Var116 = new xz4(i411111111114, i411111111113, i411111111115, bArr, i15, i17);
                                    str11 = mmkVar6.b;
                                    if (str11 == null) {
                                        iIntValue = -1;
                                    } else {
                                        iIntValue = -1;
                                    }
                                    if (mmkVar6.u == 0) {
                                        i18 = iIntValue;
                                    } else {
                                        i18 = iIntValue;
                                    }
                                    nudVar.v = mmkVar6.o;
                                    nudVar.w = mmkVar6.p;
                                    nudVar.D = f;
                                    nudVar.B = i18;
                                    nudVar.E = mmkVar6.y;
                                    nudVar.F = mmkVar6.z;
                                    nudVar.G = xz4Var116;
                                } else if (!"application/x-subrip".equals(str10)) {
                                    throw ParserException.a("Unexpected MIME type.", null);
                                }
                                str12 = mmkVar6.b;
                                if (str12 != null) {
                                    nudVar.b = mmkVar6.b;
                                }
                                nudVar.a = Integer.toString(i41);
                                if (mmkVar6.a) {
                                    str13 = str15;
                                } else {
                                    str13 = "video/x-matroska";
                                }
                                nudVar.n = b4l.n(str13);
                                nudVar.o = b4l.n(str10);
                                nudVar.p = i11;
                                nudVar.d = mmkVar6.c0;
                                nudVar.e = i411111111112;
                                nudVar.r = listSingletonList;
                                nudVar.k = str7;
                                nudVar.s = mmkVar6.n;
                                mmkVar6.e0 = new a(nudVar);
                                nmkVar = nmkVar;
                                mmkVar6.d0 = nmkVar.q0.I(mmkVar6.d, mmkVar6.f);
                                sparseArray2.put(mmkVar6.d, mmkVar6);
                                break;
                            case 11:
                                i41 = i41;
                                str15 = "video/webm";
                                nmkVar = nmkVar;
                                listSingletonList = sfg.z(mmkVar6.a(str16));
                                sparseArray2 = sparseArray2;
                                str5 = "application/vobsub";
                                iD = -1;
                                i3 = -1;
                                i7 = -1;
                                i9 = -1;
                                i4 = -1;
                                i5 = -1;
                                i10 = -1;
                                str7 = null;
                                if (mmkVar6.P != null) {
                                    i11 = i3;
                                    i860VarA = i860.a(new lop(mmkVar6.P));
                                    if (i860VarA != null) {
                                        str10 = "video/dolby-vision";
                                        str7 = i860VarA.b;
                                    }
                                    boolean z119 = mmkVar6.b0;
                                    if (mmkVar6.a0) {
                                        i12 = 2;
                                    } else {
                                        i12 = 0;
                                    }
                                    int i411111111116 = (z119 ? 1 : 0) | i12;
                                    nudVar = new nud();
                                    if (b4l.i(str10)) {
                                        nudVar.I = mmkVar6.Q;
                                        nudVar.J = mmkVar6.S;
                                        nudVar.K = mmkVar6.T;
                                        nudVar.L = iD;
                                    } else if (b4l.m(str10)) {
                                        if (mmkVar6.t == 0) {
                                            i20 = mmkVar6.r;
                                            i13 = -1;
                                            if (i20 == -1) {
                                                i20 = mmkVar6.o;
                                            }
                                            mmkVar6.r = i20;
                                            i21 = mmkVar6.s;
                                            if (i21 == -1) {
                                                i21 = mmkVar6.p;
                                            }
                                            mmkVar6.s = i21;
                                        } else {
                                            i13 = -1;
                                        }
                                        i14 = mmkVar6.r;
                                        if (i14 != i13) {
                                            f = -1.0f;
                                        } else {
                                            f = -1.0f;
                                        }
                                        if (i4 == -1) {
                                            if (i9 == -1) {
                                                i4 = mmkVar6.A;
                                                i5 = mmkVar6.B;
                                                i9 = mmkVar6.C;
                                            } else {
                                                i4 = mmkVar6.A;
                                                i5 = mmkVar6.B;
                                                i9 = mmkVar6.C;
                                            }
                                        }
                                        int i411111111117 = i9;
                                        int i411111111118 = i4;
                                        int i411111111119 = i5;
                                        if (i7 != -1) {
                                            i15 = i7;
                                        } else {
                                            i15 = 8;
                                        }
                                        if (i10 != -1) {
                                            i17 = i10;
                                        } else {
                                            i16 = mmkVar6.q;
                                            if (i16 != -1) {
                                                i17 = i16;
                                            } else {
                                                i17 = 8;
                                            }
                                        }
                                        if (mmkVar6.F != -1.0f) {
                                            bArr = null;
                                        } else {
                                            bArr = null;
                                        }
                                        xz4 xz4Var117 = new xz4(i411111111118, i411111111117, i411111111119, bArr, i15, i17);
                                        str11 = mmkVar6.b;
                                        if (str11 == null) {
                                            iIntValue = -1;
                                        } else {
                                            iIntValue = -1;
                                        }
                                        if (mmkVar6.u == 0) {
                                            i18 = iIntValue;
                                        } else {
                                            i18 = iIntValue;
                                        }
                                        nudVar.v = mmkVar6.o;
                                        nudVar.w = mmkVar6.p;
                                        nudVar.D = f;
                                        nudVar.B = i18;
                                        nudVar.E = mmkVar6.y;
                                        nudVar.F = mmkVar6.z;
                                        nudVar.G = xz4Var117;
                                    } else if (!"application/x-subrip".equals(str10)) {
                                        throw ParserException.a("Unexpected MIME type.", null);
                                    }
                                    str12 = mmkVar6.b;
                                    if (str12 != null) {
                                        nudVar.b = mmkVar6.b;
                                    }
                                    nudVar.a = Integer.toString(i41);
                                    if (mmkVar6.a) {
                                        str13 = str15;
                                    } else {
                                        str13 = "video/x-matroska";
                                    }
                                    nudVar.n = b4l.n(str13);
                                    nudVar.o = b4l.n(str10);
                                    nudVar.p = i11;
                                    nudVar.d = mmkVar6.c0;
                                    nudVar.e = i411111111116;
                                    nudVar.r = listSingletonList;
                                    nudVar.k = str7;
                                    nudVar.s = mmkVar6.n;
                                    mmkVar6.e0 = new a(nudVar);
                                    nmkVar = nmkVar;
                                    mmkVar6.d0 = nmkVar.q0.I(mmkVar6.d, mmkVar6.f);
                                    sparseArray2.put(mmkVar6.d, mmkVar6);
                                } else {
                                    i11 = i3;
                                }
                                str10 = str5;
                                boolean z1110 = mmkVar6.b0;
                                if (mmkVar6.a0) {
                                    i12 = 2;
                                } else {
                                    i12 = 0;
                                }
                                int i4111111111110 = (z1110 ? 1 : 0) | i12;
                                nudVar = new nud();
                                if (b4l.i(str10)) {
                                    nudVar.I = mmkVar6.Q;
                                    nudVar.J = mmkVar6.S;
                                    nudVar.K = mmkVar6.T;
                                    nudVar.L = iD;
                                } else if (b4l.m(str10)) {
                                    if (mmkVar6.t == 0) {
                                        i20 = mmkVar6.r;
                                        i13 = -1;
                                        if (i20 == -1) {
                                            i20 = mmkVar6.o;
                                        }
                                        mmkVar6.r = i20;
                                        i21 = mmkVar6.s;
                                        if (i21 == -1) {
                                            i21 = mmkVar6.p;
                                        }
                                        mmkVar6.s = i21;
                                    } else {
                                        i13 = -1;
                                    }
                                    i14 = mmkVar6.r;
                                    if (i14 != i13) {
                                        f = -1.0f;
                                    } else {
                                        f = -1.0f;
                                    }
                                    if (i4 == -1) {
                                        if (i9 == -1) {
                                            i4 = mmkVar6.A;
                                            i5 = mmkVar6.B;
                                            i9 = mmkVar6.C;
                                        } else {
                                            i4 = mmkVar6.A;
                                            i5 = mmkVar6.B;
                                            i9 = mmkVar6.C;
                                        }
                                    }
                                    int i4111111111111 = i9;
                                    int i4111111111112 = i4;
                                    int i4111111111113 = i5;
                                    if (i7 != -1) {
                                        i15 = i7;
                                    } else {
                                        i15 = 8;
                                    }
                                    if (i10 != -1) {
                                        i17 = i10;
                                    } else {
                                        i16 = mmkVar6.q;
                                        if (i16 != -1) {
                                            i17 = i16;
                                        } else {
                                            i17 = 8;
                                        }
                                    }
                                    if (mmkVar6.F != -1.0f) {
                                        bArr = null;
                                    } else {
                                        bArr = null;
                                    }
                                    xz4 xz4Var118 = new xz4(i4111111111112, i4111111111111, i4111111111113, bArr, i15, i17);
                                    str11 = mmkVar6.b;
                                    if (str11 == null) {
                                        iIntValue = -1;
                                    } else {
                                        iIntValue = -1;
                                    }
                                    if (mmkVar6.u == 0) {
                                        i18 = iIntValue;
                                    } else {
                                        i18 = iIntValue;
                                    }
                                    nudVar.v = mmkVar6.o;
                                    nudVar.w = mmkVar6.p;
                                    nudVar.D = f;
                                    nudVar.B = i18;
                                    nudVar.E = mmkVar6.y;
                                    nudVar.F = mmkVar6.z;
                                    nudVar.G = xz4Var118;
                                } else if (!"application/x-subrip".equals(str10)) {
                                    throw ParserException.a("Unexpected MIME type.", null);
                                }
                                str12 = mmkVar6.b;
                                if (str12 != null) {
                                    nudVar.b = mmkVar6.b;
                                }
                                nudVar.a = Integer.toString(i41);
                                if (mmkVar6.a) {
                                    str13 = str15;
                                } else {
                                    str13 = "video/x-matroska";
                                }
                                nudVar.n = b4l.n(str13);
                                nudVar.o = b4l.n(str10);
                                nudVar.p = i11;
                                nudVar.d = mmkVar6.c0;
                                nudVar.e = i4111111111110;
                                nudVar.r = listSingletonList;
                                nudVar.k = str7;
                                nudVar.s = mmkVar6.n;
                                mmkVar6.e0 = new a(nudVar);
                                nmkVar = nmkVar;
                                mmkVar6.d0 = nmkVar.q0.I(mmkVar6.d, mmkVar6.f);
                                sparseArray2.put(mmkVar6.d, mmkVar6);
                                break;
                            case 12:
                                i41 = i41;
                                str15 = "video/webm";
                                str17 = "audio/vnd.dts.hd";
                                str5 = str17;
                                iD = -1;
                                i3 = -1;
                                i7 = -1;
                                i9 = -1;
                                i4 = -1;
                                i5 = -1;
                                i10 = -1;
                                str7 = null;
                                listSingletonList = null;
                                if (mmkVar6.P != null) {
                                    i11 = i3;
                                    i860VarA = i860.a(new lop(mmkVar6.P));
                                    if (i860VarA != null) {
                                        str10 = "video/dolby-vision";
                                        str7 = i860VarA.b;
                                    }
                                    boolean z1111 = mmkVar6.b0;
                                    if (mmkVar6.a0) {
                                        i12 = 2;
                                    } else {
                                        i12 = 0;
                                    }
                                    int i4111111111114 = (z1111 ? 1 : 0) | i12;
                                    nudVar = new nud();
                                    if (b4l.i(str10)) {
                                        nudVar.I = mmkVar6.Q;
                                        nudVar.J = mmkVar6.S;
                                        nudVar.K = mmkVar6.T;
                                        nudVar.L = iD;
                                    } else if (b4l.m(str10)) {
                                        if (mmkVar6.t == 0) {
                                            i20 = mmkVar6.r;
                                            i13 = -1;
                                            if (i20 == -1) {
                                                i20 = mmkVar6.o;
                                            }
                                            mmkVar6.r = i20;
                                            i21 = mmkVar6.s;
                                            if (i21 == -1) {
                                                i21 = mmkVar6.p;
                                            }
                                            mmkVar6.s = i21;
                                        } else {
                                            i13 = -1;
                                        }
                                        i14 = mmkVar6.r;
                                        if (i14 != i13) {
                                            f = -1.0f;
                                        } else {
                                            f = -1.0f;
                                        }
                                        if (i4 == -1) {
                                            if (i9 == -1) {
                                                i4 = mmkVar6.A;
                                                i5 = mmkVar6.B;
                                                i9 = mmkVar6.C;
                                            } else {
                                                i4 = mmkVar6.A;
                                                i5 = mmkVar6.B;
                                                i9 = mmkVar6.C;
                                            }
                                        }
                                        int i4111111111115 = i9;
                                        int i4111111111116 = i4;
                                        int i4111111111117 = i5;
                                        if (i7 != -1) {
                                            i15 = i7;
                                        } else {
                                            i15 = 8;
                                        }
                                        if (i10 != -1) {
                                            i17 = i10;
                                        } else {
                                            i16 = mmkVar6.q;
                                            if (i16 != -1) {
                                                i17 = i16;
                                            } else {
                                                i17 = 8;
                                            }
                                        }
                                        if (mmkVar6.F != -1.0f) {
                                            bArr = null;
                                        } else {
                                            bArr = null;
                                        }
                                        xz4 xz4Var119 = new xz4(i4111111111116, i4111111111115, i4111111111117, bArr, i15, i17);
                                        str11 = mmkVar6.b;
                                        if (str11 == null) {
                                            iIntValue = -1;
                                        } else {
                                            iIntValue = -1;
                                        }
                                        if (mmkVar6.u == 0) {
                                            i18 = iIntValue;
                                        } else {
                                            i18 = iIntValue;
                                        }
                                        nudVar.v = mmkVar6.o;
                                        nudVar.w = mmkVar6.p;
                                        nudVar.D = f;
                                        nudVar.B = i18;
                                        nudVar.E = mmkVar6.y;
                                        nudVar.F = mmkVar6.z;
                                        nudVar.G = xz4Var119;
                                    } else if (!"application/x-subrip".equals(str10)) {
                                        throw ParserException.a("Unexpected MIME type.", null);
                                    }
                                    str12 = mmkVar6.b;
                                    if (str12 != null) {
                                        nudVar.b = mmkVar6.b;
                                    }
                                    nudVar.a = Integer.toString(i41);
                                    if (mmkVar6.a) {
                                        str13 = str15;
                                    } else {
                                        str13 = "video/x-matroska";
                                    }
                                    nudVar.n = b4l.n(str13);
                                    nudVar.o = b4l.n(str10);
                                    nudVar.p = i11;
                                    nudVar.d = mmkVar6.c0;
                                    nudVar.e = i4111111111114;
                                    nudVar.r = listSingletonList;
                                    nudVar.k = str7;
                                    nudVar.s = mmkVar6.n;
                                    mmkVar6.e0 = new a(nudVar);
                                    nmkVar = nmkVar;
                                    mmkVar6.d0 = nmkVar.q0.I(mmkVar6.d, mmkVar6.f);
                                    sparseArray2.put(mmkVar6.d, mmkVar6);
                                } else {
                                    i11 = i3;
                                }
                                str10 = str5;
                                boolean z1112 = mmkVar6.b0;
                                if (mmkVar6.a0) {
                                    i12 = 2;
                                } else {
                                    i12 = 0;
                                }
                                int i4111111111118 = (z1112 ? 1 : 0) | i12;
                                nudVar = new nud();
                                if (b4l.i(str10)) {
                                    nudVar.I = mmkVar6.Q;
                                    nudVar.J = mmkVar6.S;
                                    nudVar.K = mmkVar6.T;
                                    nudVar.L = iD;
                                } else if (b4l.m(str10)) {
                                    if (mmkVar6.t == 0) {
                                        i20 = mmkVar6.r;
                                        i13 = -1;
                                        if (i20 == -1) {
                                            i20 = mmkVar6.o;
                                        }
                                        mmkVar6.r = i20;
                                        i21 = mmkVar6.s;
                                        if (i21 == -1) {
                                            i21 = mmkVar6.p;
                                        }
                                        mmkVar6.s = i21;
                                    } else {
                                        i13 = -1;
                                    }
                                    i14 = mmkVar6.r;
                                    if (i14 != i13) {
                                        f = -1.0f;
                                    } else {
                                        f = -1.0f;
                                    }
                                    if (i4 == -1) {
                                        if (i9 == -1) {
                                            i4 = mmkVar6.A;
                                            i5 = mmkVar6.B;
                                            i9 = mmkVar6.C;
                                        } else {
                                            i4 = mmkVar6.A;
                                            i5 = mmkVar6.B;
                                            i9 = mmkVar6.C;
                                        }
                                    }
                                    int i4111111111119 = i9;
                                    int i41111111111110 = i4;
                                    int i41111111111111 = i5;
                                    if (i7 != -1) {
                                        i15 = i7;
                                    } else {
                                        i15 = 8;
                                    }
                                    if (i10 != -1) {
                                        i17 = i10;
                                    } else {
                                        i16 = mmkVar6.q;
                                        if (i16 != -1) {
                                            i17 = i16;
                                        } else {
                                            i17 = 8;
                                        }
                                    }
                                    if (mmkVar6.F != -1.0f) {
                                        bArr = null;
                                    } else {
                                        bArr = null;
                                    }
                                    xz4 xz4Var1110 = new xz4(i41111111111110, i4111111111119, i41111111111111, bArr, i15, i17);
                                    str11 = mmkVar6.b;
                                    if (str11 == null) {
                                        iIntValue = -1;
                                    } else {
                                        iIntValue = -1;
                                    }
                                    if (mmkVar6.u == 0) {
                                        i18 = iIntValue;
                                    } else {
                                        i18 = iIntValue;
                                    }
                                    nudVar.v = mmkVar6.o;
                                    nudVar.w = mmkVar6.p;
                                    nudVar.D = f;
                                    nudVar.B = i18;
                                    nudVar.E = mmkVar6.y;
                                    nudVar.F = mmkVar6.z;
                                    nudVar.G = xz4Var1110;
                                } else if (!"application/x-subrip".equals(str10)) {
                                    throw ParserException.a("Unexpected MIME type.", null);
                                }
                                str12 = mmkVar6.b;
                                if (str12 != null) {
                                    nudVar.b = mmkVar6.b;
                                }
                                nudVar.a = Integer.toString(i41);
                                if (mmkVar6.a) {
                                    str13 = str15;
                                } else {
                                    str13 = "video/x-matroska";
                                }
                                nudVar.n = b4l.n(str13);
                                nudVar.o = b4l.n(str10);
                                nudVar.p = i11;
                                nudVar.d = mmkVar6.c0;
                                nudVar.e = i4111111111118;
                                nudVar.r = listSingletonList;
                                nudVar.k = str7;
                                nudVar.s = mmkVar6.n;
                                mmkVar6.e0 = new a(nudVar);
                                nmkVar = nmkVar;
                                mmkVar6.d0 = nmkVar.q0.I(mmkVar6.d, mmkVar6.f);
                                sparseArray2.put(mmkVar6.d, mmkVar6);
                                break;
                            case 13:
                                List listSingletonList2 = Collections.singletonList(mmkVar6.a(str16));
                                byte[] bArr8 = mmkVar6.m;
                                o0 o0VarE = wv7.E(new xb4(bArr8, bArr8.length, (byte) 1), false);
                                mmkVar6.T = o0VarE.a;
                                mmkVar6.Q = o0VarE.b;
                                listSingletonList = listSingletonList2;
                                str7 = o0VarE.c;
                                str5 = "audio/mp4a-latm";
                                iD = -1;
                                i3 = -1;
                                i7 = -1;
                                i9 = -1;
                                i4 = -1;
                                i5 = -1;
                                i10 = -1;
                                if (mmkVar6.P != null) {
                                    i11 = i3;
                                    i860VarA = i860.a(new lop(mmkVar6.P));
                                    if (i860VarA != null) {
                                        str10 = "video/dolby-vision";
                                        str7 = i860VarA.b;
                                    }
                                    boolean z1113 = mmkVar6.b0;
                                    if (mmkVar6.a0) {
                                        i12 = 2;
                                    } else {
                                        i12 = 0;
                                    }
                                    int i41111111111112 = (z1113 ? 1 : 0) | i12;
                                    nudVar = new nud();
                                    if (b4l.i(str10)) {
                                        nudVar.I = mmkVar6.Q;
                                        nudVar.J = mmkVar6.S;
                                        nudVar.K = mmkVar6.T;
                                        nudVar.L = iD;
                                    } else if (b4l.m(str10)) {
                                        if (mmkVar6.t == 0) {
                                            i20 = mmkVar6.r;
                                            i13 = -1;
                                            if (i20 == -1) {
                                                i20 = mmkVar6.o;
                                            }
                                            mmkVar6.r = i20;
                                            i21 = mmkVar6.s;
                                            if (i21 == -1) {
                                                i21 = mmkVar6.p;
                                            }
                                            mmkVar6.s = i21;
                                        } else {
                                            i13 = -1;
                                        }
                                        i14 = mmkVar6.r;
                                        if (i14 != i13) {
                                            f = -1.0f;
                                        } else {
                                            f = -1.0f;
                                        }
                                        if (i4 == -1) {
                                            if (i9 == -1) {
                                                i4 = mmkVar6.A;
                                                i5 = mmkVar6.B;
                                                i9 = mmkVar6.C;
                                            } else {
                                                i4 = mmkVar6.A;
                                                i5 = mmkVar6.B;
                                                i9 = mmkVar6.C;
                                            }
                                        }
                                        int i41111111111113 = i9;
                                        int i41111111111114 = i4;
                                        int i41111111111115 = i5;
                                        if (i7 != -1) {
                                            i15 = i7;
                                        } else {
                                            i15 = 8;
                                        }
                                        if (i10 != -1) {
                                            i17 = i10;
                                        } else {
                                            i16 = mmkVar6.q;
                                            if (i16 != -1) {
                                                i17 = i16;
                                            } else {
                                                i17 = 8;
                                            }
                                        }
                                        if (mmkVar6.F != -1.0f) {
                                            bArr = null;
                                        } else {
                                            bArr = null;
                                        }
                                        xz4 xz4Var1111 = new xz4(i41111111111114, i41111111111113, i41111111111115, bArr, i15, i17);
                                        str11 = mmkVar6.b;
                                        if (str11 == null) {
                                            iIntValue = -1;
                                        } else {
                                            iIntValue = -1;
                                        }
                                        if (mmkVar6.u == 0) {
                                            i18 = iIntValue;
                                        } else {
                                            i18 = iIntValue;
                                        }
                                        nudVar.v = mmkVar6.o;
                                        nudVar.w = mmkVar6.p;
                                        nudVar.D = f;
                                        nudVar.B = i18;
                                        nudVar.E = mmkVar6.y;
                                        nudVar.F = mmkVar6.z;
                                        nudVar.G = xz4Var1111;
                                    } else if (!"application/x-subrip".equals(str10)) {
                                        throw ParserException.a("Unexpected MIME type.", null);
                                    }
                                    str12 = mmkVar6.b;
                                    if (str12 != null) {
                                        nudVar.b = mmkVar6.b;
                                    }
                                    nudVar.a = Integer.toString(i41);
                                    if (mmkVar6.a) {
                                        str13 = str15;
                                    } else {
                                        str13 = "video/x-matroska";
                                    }
                                    nudVar.n = b4l.n(str13);
                                    nudVar.o = b4l.n(str10);
                                    nudVar.p = i11;
                                    nudVar.d = mmkVar6.c0;
                                    nudVar.e = i41111111111112;
                                    nudVar.r = listSingletonList;
                                    nudVar.k = str7;
                                    nudVar.s = mmkVar6.n;
                                    mmkVar6.e0 = new a(nudVar);
                                    nmkVar = nmkVar;
                                    mmkVar6.d0 = nmkVar.q0.I(mmkVar6.d, mmkVar6.f);
                                    sparseArray2.put(mmkVar6.d, mmkVar6);
                                } else {
                                    i11 = i3;
                                }
                                str10 = str5;
                                boolean z1114 = mmkVar6.b0;
                                if (mmkVar6.a0) {
                                    i12 = 2;
                                } else {
                                    i12 = 0;
                                }
                                int i41111111111116 = (z1114 ? 1 : 0) | i12;
                                nudVar = new nud();
                                if (b4l.i(str10)) {
                                    nudVar.I = mmkVar6.Q;
                                    nudVar.J = mmkVar6.S;
                                    nudVar.K = mmkVar6.T;
                                    nudVar.L = iD;
                                } else if (b4l.m(str10)) {
                                    if (mmkVar6.t == 0) {
                                        i20 = mmkVar6.r;
                                        i13 = -1;
                                        if (i20 == -1) {
                                            i20 = mmkVar6.o;
                                        }
                                        mmkVar6.r = i20;
                                        i21 = mmkVar6.s;
                                        if (i21 == -1) {
                                            i21 = mmkVar6.p;
                                        }
                                        mmkVar6.s = i21;
                                    } else {
                                        i13 = -1;
                                    }
                                    i14 = mmkVar6.r;
                                    if (i14 != i13) {
                                        f = -1.0f;
                                    } else {
                                        f = -1.0f;
                                    }
                                    if (i4 == -1) {
                                        if (i9 == -1) {
                                            i4 = mmkVar6.A;
                                            i5 = mmkVar6.B;
                                            i9 = mmkVar6.C;
                                        } else {
                                            i4 = mmkVar6.A;
                                            i5 = mmkVar6.B;
                                            i9 = mmkVar6.C;
                                        }
                                    }
                                    int i41111111111117 = i9;
                                    int i41111111111118 = i4;
                                    int i41111111111119 = i5;
                                    if (i7 != -1) {
                                        i15 = i7;
                                    } else {
                                        i15 = 8;
                                    }
                                    if (i10 != -1) {
                                        i17 = i10;
                                    } else {
                                        i16 = mmkVar6.q;
                                        if (i16 != -1) {
                                            i17 = i16;
                                        } else {
                                            i17 = 8;
                                        }
                                    }
                                    if (mmkVar6.F != -1.0f) {
                                        bArr = null;
                                    } else {
                                        bArr = null;
                                    }
                                    xz4 xz4Var1112 = new xz4(i41111111111118, i41111111111117, i41111111111119, bArr, i15, i17);
                                    str11 = mmkVar6.b;
                                    if (str11 == null) {
                                        iIntValue = -1;
                                    } else {
                                        iIntValue = -1;
                                    }
                                    if (mmkVar6.u == 0) {
                                        i18 = iIntValue;
                                    } else {
                                        i18 = iIntValue;
                                    }
                                    nudVar.v = mmkVar6.o;
                                    nudVar.w = mmkVar6.p;
                                    nudVar.D = f;
                                    nudVar.B = i18;
                                    nudVar.E = mmkVar6.y;
                                    nudVar.F = mmkVar6.z;
                                    nudVar.G = xz4Var1112;
                                } else if (!"application/x-subrip".equals(str10)) {
                                    throw ParserException.a("Unexpected MIME type.", null);
                                }
                                str12 = mmkVar6.b;
                                if (str12 != null) {
                                    nudVar.b = mmkVar6.b;
                                }
                                nudVar.a = Integer.toString(i41);
                                if (mmkVar6.a) {
                                    str13 = str15;
                                } else {
                                    str13 = "video/x-matroska";
                                }
                                nudVar.n = b4l.n(str13);
                                nudVar.o = b4l.n(str10);
                                nudVar.p = i11;
                                nudVar.d = mmkVar6.c0;
                                nudVar.e = i41111111111116;
                                nudVar.r = listSingletonList;
                                nudVar.k = str7;
                                nudVar.s = mmkVar6.n;
                                mmkVar6.e0 = new a(nudVar);
                                nmkVar = nmkVar;
                                mmkVar6.d0 = nmkVar.q0.I(mmkVar6.d, mmkVar6.f);
                                sparseArray2.put(mmkVar6.d, mmkVar6);
                                break;
                            case 14:
                                i41 = i41;
                                str15 = "video/webm";
                                str17 = "audio/ac3";
                                str5 = str17;
                                iD = -1;
                                i3 = -1;
                                i7 = -1;
                                i9 = -1;
                                i4 = -1;
                                i5 = -1;
                                i10 = -1;
                                str7 = null;
                                listSingletonList = null;
                                if (mmkVar6.P != null) {
                                    i11 = i3;
                                    i860VarA = i860.a(new lop(mmkVar6.P));
                                    if (i860VarA != null) {
                                        str10 = "video/dolby-vision";
                                        str7 = i860VarA.b;
                                    }
                                    boolean z1115 = mmkVar6.b0;
                                    if (mmkVar6.a0) {
                                        i12 = 2;
                                    } else {
                                        i12 = 0;
                                    }
                                    int i411111111111110 = (z1115 ? 1 : 0) | i12;
                                    nudVar = new nud();
                                    if (b4l.i(str10)) {
                                        nudVar.I = mmkVar6.Q;
                                        nudVar.J = mmkVar6.S;
                                        nudVar.K = mmkVar6.T;
                                        nudVar.L = iD;
                                    } else if (b4l.m(str10)) {
                                        if (mmkVar6.t == 0) {
                                            i20 = mmkVar6.r;
                                            i13 = -1;
                                            if (i20 == -1) {
                                                i20 = mmkVar6.o;
                                            }
                                            mmkVar6.r = i20;
                                            i21 = mmkVar6.s;
                                            if (i21 == -1) {
                                                i21 = mmkVar6.p;
                                            }
                                            mmkVar6.s = i21;
                                        } else {
                                            i13 = -1;
                                        }
                                        i14 = mmkVar6.r;
                                        if (i14 != i13) {
                                            f = -1.0f;
                                        } else {
                                            f = -1.0f;
                                        }
                                        if (i4 == -1) {
                                            if (i9 == -1) {
                                                i4 = mmkVar6.A;
                                                i5 = mmkVar6.B;
                                                i9 = mmkVar6.C;
                                            } else {
                                                i4 = mmkVar6.A;
                                                i5 = mmkVar6.B;
                                                i9 = mmkVar6.C;
                                            }
                                        }
                                        int i411111111111111 = i9;
                                        int i411111111111112 = i4;
                                        int i411111111111113 = i5;
                                        if (i7 != -1) {
                                            i15 = i7;
                                        } else {
                                            i15 = 8;
                                        }
                                        if (i10 != -1) {
                                            i17 = i10;
                                        } else {
                                            i16 = mmkVar6.q;
                                            if (i16 != -1) {
                                                i17 = i16;
                                            } else {
                                                i17 = 8;
                                            }
                                        }
                                        if (mmkVar6.F != -1.0f) {
                                            bArr = null;
                                        } else {
                                            bArr = null;
                                        }
                                        xz4 xz4Var1113 = new xz4(i411111111111112, i411111111111111, i411111111111113, bArr, i15, i17);
                                        str11 = mmkVar6.b;
                                        if (str11 == null) {
                                            iIntValue = -1;
                                        } else {
                                            iIntValue = -1;
                                        }
                                        if (mmkVar6.u == 0) {
                                            i18 = iIntValue;
                                        } else {
                                            i18 = iIntValue;
                                        }
                                        nudVar.v = mmkVar6.o;
                                        nudVar.w = mmkVar6.p;
                                        nudVar.D = f;
                                        nudVar.B = i18;
                                        nudVar.E = mmkVar6.y;
                                        nudVar.F = mmkVar6.z;
                                        nudVar.G = xz4Var1113;
                                    } else if (!"application/x-subrip".equals(str10)) {
                                        throw ParserException.a("Unexpected MIME type.", null);
                                    }
                                    str12 = mmkVar6.b;
                                    if (str12 != null) {
                                        nudVar.b = mmkVar6.b;
                                    }
                                    nudVar.a = Integer.toString(i41);
                                    if (mmkVar6.a) {
                                        str13 = str15;
                                    } else {
                                        str13 = "video/x-matroska";
                                    }
                                    nudVar.n = b4l.n(str13);
                                    nudVar.o = b4l.n(str10);
                                    nudVar.p = i11;
                                    nudVar.d = mmkVar6.c0;
                                    nudVar.e = i411111111111110;
                                    nudVar.r = listSingletonList;
                                    nudVar.k = str7;
                                    nudVar.s = mmkVar6.n;
                                    mmkVar6.e0 = new a(nudVar);
                                    nmkVar = nmkVar;
                                    mmkVar6.d0 = nmkVar.q0.I(mmkVar6.d, mmkVar6.f);
                                    sparseArray2.put(mmkVar6.d, mmkVar6);
                                } else {
                                    i11 = i3;
                                }
                                str10 = str5;
                                boolean z1116 = mmkVar6.b0;
                                if (mmkVar6.a0) {
                                    i12 = 2;
                                } else {
                                    i12 = 0;
                                }
                                int i411111111111114 = (z1116 ? 1 : 0) | i12;
                                nudVar = new nud();
                                if (b4l.i(str10)) {
                                    nudVar.I = mmkVar6.Q;
                                    nudVar.J = mmkVar6.S;
                                    nudVar.K = mmkVar6.T;
                                    nudVar.L = iD;
                                } else if (b4l.m(str10)) {
                                    if (mmkVar6.t == 0) {
                                        i20 = mmkVar6.r;
                                        i13 = -1;
                                        if (i20 == -1) {
                                            i20 = mmkVar6.o;
                                        }
                                        mmkVar6.r = i20;
                                        i21 = mmkVar6.s;
                                        if (i21 == -1) {
                                            i21 = mmkVar6.p;
                                        }
                                        mmkVar6.s = i21;
                                    } else {
                                        i13 = -1;
                                    }
                                    i14 = mmkVar6.r;
                                    if (i14 != i13) {
                                        f = -1.0f;
                                    } else {
                                        f = -1.0f;
                                    }
                                    if (i4 == -1) {
                                        if (i9 == -1) {
                                            i4 = mmkVar6.A;
                                            i5 = mmkVar6.B;
                                            i9 = mmkVar6.C;
                                        } else {
                                            i4 = mmkVar6.A;
                                            i5 = mmkVar6.B;
                                            i9 = mmkVar6.C;
                                        }
                                    }
                                    int i411111111111115 = i9;
                                    int i411111111111116 = i4;
                                    int i411111111111117 = i5;
                                    if (i7 != -1) {
                                        i15 = i7;
                                    } else {
                                        i15 = 8;
                                    }
                                    if (i10 != -1) {
                                        i17 = i10;
                                    } else {
                                        i16 = mmkVar6.q;
                                        if (i16 != -1) {
                                            i17 = i16;
                                        } else {
                                            i17 = 8;
                                        }
                                    }
                                    if (mmkVar6.F != -1.0f) {
                                        bArr = null;
                                    } else {
                                        bArr = null;
                                    }
                                    xz4 xz4Var1114 = new xz4(i411111111111116, i411111111111115, i411111111111117, bArr, i15, i17);
                                    str11 = mmkVar6.b;
                                    if (str11 == null) {
                                        iIntValue = -1;
                                    } else {
                                        iIntValue = -1;
                                    }
                                    if (mmkVar6.u == 0) {
                                        i18 = iIntValue;
                                    } else {
                                        i18 = iIntValue;
                                    }
                                    nudVar.v = mmkVar6.o;
                                    nudVar.w = mmkVar6.p;
                                    nudVar.D = f;
                                    nudVar.B = i18;
                                    nudVar.E = mmkVar6.y;
                                    nudVar.F = mmkVar6.z;
                                    nudVar.G = xz4Var1114;
                                } else if (!"application/x-subrip".equals(str10)) {
                                    throw ParserException.a("Unexpected MIME type.", null);
                                }
                                str12 = mmkVar6.b;
                                if (str12 != null) {
                                    nudVar.b = mmkVar6.b;
                                }
                                nudVar.a = Integer.toString(i41);
                                if (mmkVar6.a) {
                                    str13 = str15;
                                } else {
                                    str13 = "video/x-matroska";
                                }
                                nudVar.n = b4l.n(str13);
                                nudVar.o = b4l.n(str10);
                                nudVar.p = i11;
                                nudVar.d = mmkVar6.c0;
                                nudVar.e = i411111111111114;
                                nudVar.r = listSingletonList;
                                nudVar.k = str7;
                                nudVar.s = mmkVar6.n;
                                mmkVar6.e0 = new a(nudVar);
                                nmkVar = nmkVar;
                                mmkVar6.d0 = nmkVar.q0.I(mmkVar6.d, mmkVar6.f);
                                sparseArray2.put(mmkVar6.d, mmkVar6);
                                break;
                            case 15:
                                i41 = i41;
                                str15 = "video/webm";
                                mmkVar6.X = true;
                                str17 = "audio/vnd.dts";
                                str5 = str17;
                                iD = -1;
                                i3 = -1;
                                i7 = -1;
                                i9 = -1;
                                i4 = -1;
                                i5 = -1;
                                i10 = -1;
                                str7 = null;
                                listSingletonList = null;
                                if (mmkVar6.P != null) {
                                    i11 = i3;
                                    i860VarA = i860.a(new lop(mmkVar6.P));
                                    if (i860VarA != null) {
                                        str10 = "video/dolby-vision";
                                        str7 = i860VarA.b;
                                    }
                                    boolean z1117 = mmkVar6.b0;
                                    if (mmkVar6.a0) {
                                        i12 = 2;
                                    } else {
                                        i12 = 0;
                                    }
                                    int i411111111111118 = (z1117 ? 1 : 0) | i12;
                                    nudVar = new nud();
                                    if (b4l.i(str10)) {
                                        nudVar.I = mmkVar6.Q;
                                        nudVar.J = mmkVar6.S;
                                        nudVar.K = mmkVar6.T;
                                        nudVar.L = iD;
                                    } else if (b4l.m(str10)) {
                                        if (mmkVar6.t == 0) {
                                            i20 = mmkVar6.r;
                                            i13 = -1;
                                            if (i20 == -1) {
                                                i20 = mmkVar6.o;
                                            }
                                            mmkVar6.r = i20;
                                            i21 = mmkVar6.s;
                                            if (i21 == -1) {
                                                i21 = mmkVar6.p;
                                            }
                                            mmkVar6.s = i21;
                                        } else {
                                            i13 = -1;
                                        }
                                        i14 = mmkVar6.r;
                                        if (i14 != i13) {
                                            f = -1.0f;
                                        } else {
                                            f = -1.0f;
                                        }
                                        if (i4 == -1) {
                                            if (i9 == -1) {
                                                i4 = mmkVar6.A;
                                                i5 = mmkVar6.B;
                                                i9 = mmkVar6.C;
                                            } else {
                                                i4 = mmkVar6.A;
                                                i5 = mmkVar6.B;
                                                i9 = mmkVar6.C;
                                            }
                                        }
                                        int i411111111111119 = i9;
                                        int i4111111111111110 = i4;
                                        int i4111111111111111 = i5;
                                        if (i7 != -1) {
                                            i15 = i7;
                                        } else {
                                            i15 = 8;
                                        }
                                        if (i10 != -1) {
                                            i17 = i10;
                                        } else {
                                            i16 = mmkVar6.q;
                                            if (i16 != -1) {
                                                i17 = i16;
                                            } else {
                                                i17 = 8;
                                            }
                                        }
                                        if (mmkVar6.F != -1.0f) {
                                            bArr = null;
                                        } else {
                                            bArr = null;
                                        }
                                        xz4 xz4Var1115 = new xz4(i4111111111111110, i411111111111119, i4111111111111111, bArr, i15, i17);
                                        str11 = mmkVar6.b;
                                        if (str11 == null) {
                                            iIntValue = -1;
                                        } else {
                                            iIntValue = -1;
                                        }
                                        if (mmkVar6.u == 0) {
                                            i18 = iIntValue;
                                        } else {
                                            i18 = iIntValue;
                                        }
                                        nudVar.v = mmkVar6.o;
                                        nudVar.w = mmkVar6.p;
                                        nudVar.D = f;
                                        nudVar.B = i18;
                                        nudVar.E = mmkVar6.y;
                                        nudVar.F = mmkVar6.z;
                                        nudVar.G = xz4Var1115;
                                    } else if (!"application/x-subrip".equals(str10)) {
                                        throw ParserException.a("Unexpected MIME type.", null);
                                    }
                                    str12 = mmkVar6.b;
                                    if (str12 != null) {
                                        nudVar.b = mmkVar6.b;
                                    }
                                    nudVar.a = Integer.toString(i41);
                                    if (mmkVar6.a) {
                                        str13 = str15;
                                    } else {
                                        str13 = "video/x-matroska";
                                    }
                                    nudVar.n = b4l.n(str13);
                                    nudVar.o = b4l.n(str10);
                                    nudVar.p = i11;
                                    nudVar.d = mmkVar6.c0;
                                    nudVar.e = i411111111111118;
                                    nudVar.r = listSingletonList;
                                    nudVar.k = str7;
                                    nudVar.s = mmkVar6.n;
                                    mmkVar6.e0 = new a(nudVar);
                                    nmkVar = nmkVar;
                                    mmkVar6.d0 = nmkVar.q0.I(mmkVar6.d, mmkVar6.f);
                                    sparseArray2.put(mmkVar6.d, mmkVar6);
                                } else {
                                    i11 = i3;
                                }
                                str10 = str5;
                                boolean z1118 = mmkVar6.b0;
                                if (mmkVar6.a0) {
                                    i12 = 2;
                                } else {
                                    i12 = 0;
                                }
                                int i4111111111111112 = (z1118 ? 1 : 0) | i12;
                                nudVar = new nud();
                                if (b4l.i(str10)) {
                                    nudVar.I = mmkVar6.Q;
                                    nudVar.J = mmkVar6.S;
                                    nudVar.K = mmkVar6.T;
                                    nudVar.L = iD;
                                } else if (b4l.m(str10)) {
                                    if (mmkVar6.t == 0) {
                                        i20 = mmkVar6.r;
                                        i13 = -1;
                                        if (i20 == -1) {
                                            i20 = mmkVar6.o;
                                        }
                                        mmkVar6.r = i20;
                                        i21 = mmkVar6.s;
                                        if (i21 == -1) {
                                            i21 = mmkVar6.p;
                                        }
                                        mmkVar6.s = i21;
                                    } else {
                                        i13 = -1;
                                    }
                                    i14 = mmkVar6.r;
                                    if (i14 != i13) {
                                        f = -1.0f;
                                    } else {
                                        f = -1.0f;
                                    }
                                    if (i4 == -1) {
                                        if (i9 == -1) {
                                            i4 = mmkVar6.A;
                                            i5 = mmkVar6.B;
                                            i9 = mmkVar6.C;
                                        } else {
                                            i4 = mmkVar6.A;
                                            i5 = mmkVar6.B;
                                            i9 = mmkVar6.C;
                                        }
                                    }
                                    int i4111111111111113 = i9;
                                    int i4111111111111114 = i4;
                                    int i4111111111111115 = i5;
                                    if (i7 != -1) {
                                        i15 = i7;
                                    } else {
                                        i15 = 8;
                                    }
                                    if (i10 != -1) {
                                        i17 = i10;
                                    } else {
                                        i16 = mmkVar6.q;
                                        if (i16 != -1) {
                                            i17 = i16;
                                        } else {
                                            i17 = 8;
                                        }
                                    }
                                    if (mmkVar6.F != -1.0f) {
                                        bArr = null;
                                    } else {
                                        bArr = null;
                                    }
                                    xz4 xz4Var1116 = new xz4(i4111111111111114, i4111111111111113, i4111111111111115, bArr, i15, i17);
                                    str11 = mmkVar6.b;
                                    if (str11 == null) {
                                        iIntValue = -1;
                                    } else {
                                        iIntValue = -1;
                                    }
                                    if (mmkVar6.u == 0) {
                                        i18 = iIntValue;
                                    } else {
                                        i18 = iIntValue;
                                    }
                                    nudVar.v = mmkVar6.o;
                                    nudVar.w = mmkVar6.p;
                                    nudVar.D = f;
                                    nudVar.B = i18;
                                    nudVar.E = mmkVar6.y;
                                    nudVar.F = mmkVar6.z;
                                    nudVar.G = xz4Var1116;
                                } else if (!"application/x-subrip".equals(str10)) {
                                    throw ParserException.a("Unexpected MIME type.", null);
                                }
                                str12 = mmkVar6.b;
                                if (str12 != null) {
                                    nudVar.b = mmkVar6.b;
                                }
                                nudVar.a = Integer.toString(i41);
                                if (mmkVar6.a) {
                                    str13 = str15;
                                } else {
                                    str13 = "video/x-matroska";
                                }
                                nudVar.n = b4l.n(str13);
                                nudVar.o = b4l.n(str10);
                                nudVar.p = i11;
                                nudVar.d = mmkVar6.c0;
                                nudVar.e = i4111111111111112;
                                nudVar.r = listSingletonList;
                                nudVar.k = str7;
                                nudVar.s = mmkVar6.n;
                                mmkVar6.e0 = new a(nudVar);
                                nmkVar = nmkVar;
                                mmkVar6.d0 = nmkVar.q0.I(mmkVar6.d, mmkVar6.f);
                                sparseArray2.put(mmkVar6.d, mmkVar6);
                                break;
                            case 16:
                                i41 = i41;
                                str15 = "video/webm";
                                byte[] bArr9 = mmkVar6.m;
                                str17 = "video/av01";
                                if (bArr9 != null) {
                                    listZ = sfg.z(bArr9);
                                    jw2 jw2VarB = jw2.b(mmkVar6.m);
                                    if (jw2VarB != null) {
                                        int i64 = jw2VarB.b;
                                        int i65 = jw2VarB.d;
                                        int i66 = jw2VarB.c;
                                        int i67 = jw2VarB.a;
                                        i4 = i64;
                                        i9 = i66;
                                        i5 = i65;
                                        listSingletonList = listZ;
                                        str7 = (String) jw2VarB.e;
                                        str5 = "video/av01";
                                        i3 = -1;
                                        i7 = i67;
                                        i10 = i7;
                                        iD = -1;
                                        if (mmkVar6.P != null) {
                                            i11 = i3;
                                            i860VarA = i860.a(new lop(mmkVar6.P));
                                            if (i860VarA != null) {
                                                str10 = "video/dolby-vision";
                                                str7 = i860VarA.b;
                                            }
                                            boolean z1119 = mmkVar6.b0;
                                            if (mmkVar6.a0) {
                                                i12 = 2;
                                            } else {
                                                i12 = 0;
                                            }
                                            int i4111111111111116 = (z1119 ? 1 : 0) | i12;
                                            nudVar = new nud();
                                            if (b4l.i(str10)) {
                                                nudVar.I = mmkVar6.Q;
                                                nudVar.J = mmkVar6.S;
                                                nudVar.K = mmkVar6.T;
                                                nudVar.L = iD;
                                            } else if (b4l.m(str10)) {
                                                if (mmkVar6.t == 0) {
                                                    i20 = mmkVar6.r;
                                                    i13 = -1;
                                                    if (i20 == -1) {
                                                        i20 = mmkVar6.o;
                                                    }
                                                    mmkVar6.r = i20;
                                                    i21 = mmkVar6.s;
                                                    if (i21 == -1) {
                                                        i21 = mmkVar6.p;
                                                    }
                                                    mmkVar6.s = i21;
                                                } else {
                                                    i13 = -1;
                                                }
                                                i14 = mmkVar6.r;
                                                if (i14 != i13) {
                                                    f = -1.0f;
                                                } else {
                                                    f = -1.0f;
                                                }
                                                if (i4 == -1) {
                                                    if (i9 == -1) {
                                                        i4 = mmkVar6.A;
                                                        i5 = mmkVar6.B;
                                                        i9 = mmkVar6.C;
                                                    } else {
                                                        i4 = mmkVar6.A;
                                                        i5 = mmkVar6.B;
                                                        i9 = mmkVar6.C;
                                                    }
                                                }
                                                int i4111111111111117 = i9;
                                                int i4111111111111118 = i4;
                                                int i4111111111111119 = i5;
                                                if (i7 != -1) {
                                                    i15 = i7;
                                                } else {
                                                    i15 = 8;
                                                }
                                                if (i10 != -1) {
                                                    i17 = i10;
                                                } else {
                                                    i16 = mmkVar6.q;
                                                    if (i16 != -1) {
                                                        i17 = i16;
                                                    } else {
                                                        i17 = 8;
                                                    }
                                                }
                                                if (mmkVar6.F != -1.0f) {
                                                    bArr = null;
                                                } else {
                                                    bArr = null;
                                                }
                                                xz4 xz4Var1117 = new xz4(i4111111111111118, i4111111111111117, i4111111111111119, bArr, i15, i17);
                                                str11 = mmkVar6.b;
                                                if (str11 == null) {
                                                    iIntValue = -1;
                                                } else {
                                                    iIntValue = -1;
                                                }
                                                if (mmkVar6.u == 0) {
                                                    i18 = iIntValue;
                                                } else {
                                                    i18 = iIntValue;
                                                }
                                                nudVar.v = mmkVar6.o;
                                                nudVar.w = mmkVar6.p;
                                                nudVar.D = f;
                                                nudVar.B = i18;
                                                nudVar.E = mmkVar6.y;
                                                nudVar.F = mmkVar6.z;
                                                nudVar.G = xz4Var1117;
                                            } else if (!"application/x-subrip".equals(str10)) {
                                                throw ParserException.a("Unexpected MIME type.", null);
                                            }
                                            str12 = mmkVar6.b;
                                            if (str12 != null) {
                                                nudVar.b = mmkVar6.b;
                                            }
                                            nudVar.a = Integer.toString(i41);
                                            if (mmkVar6.a) {
                                                str13 = str15;
                                            } else {
                                                str13 = "video/x-matroska";
                                            }
                                            nudVar.n = b4l.n(str13);
                                            nudVar.o = b4l.n(str10);
                                            nudVar.p = i11;
                                            nudVar.d = mmkVar6.c0;
                                            nudVar.e = i4111111111111116;
                                            nudVar.r = listSingletonList;
                                            nudVar.k = str7;
                                            nudVar.s = mmkVar6.n;
                                            mmkVar6.e0 = new a(nudVar);
                                            nmkVar = nmkVar;
                                            mmkVar6.d0 = nmkVar.q0.I(mmkVar6.d, mmkVar6.f);
                                            sparseArray2.put(mmkVar6.d, mmkVar6);
                                        } else {
                                            i11 = i3;
                                        }
                                        str10 = str5;
                                        boolean z11110 = mmkVar6.b0;
                                        if (mmkVar6.a0) {
                                            i12 = 2;
                                        } else {
                                            i12 = 0;
                                        }
                                        int i41111111111111110 = (z11110 ? 1 : 0) | i12;
                                        nudVar = new nud();
                                        if (b4l.i(str10)) {
                                            nudVar.I = mmkVar6.Q;
                                            nudVar.J = mmkVar6.S;
                                            nudVar.K = mmkVar6.T;
                                            nudVar.L = iD;
                                        } else if (b4l.m(str10)) {
                                            if (mmkVar6.t == 0) {
                                                i20 = mmkVar6.r;
                                                i13 = -1;
                                                if (i20 == -1) {
                                                    i20 = mmkVar6.o;
                                                }
                                                mmkVar6.r = i20;
                                                i21 = mmkVar6.s;
                                                if (i21 == -1) {
                                                    i21 = mmkVar6.p;
                                                }
                                                mmkVar6.s = i21;
                                            } else {
                                                i13 = -1;
                                            }
                                            i14 = mmkVar6.r;
                                            if (i14 != i13) {
                                                f = -1.0f;
                                            } else {
                                                f = -1.0f;
                                            }
                                            if (i4 == -1) {
                                                if (i9 == -1) {
                                                    i4 = mmkVar6.A;
                                                    i5 = mmkVar6.B;
                                                    i9 = mmkVar6.C;
                                                } else {
                                                    i4 = mmkVar6.A;
                                                    i5 = mmkVar6.B;
                                                    i9 = mmkVar6.C;
                                                }
                                            }
                                            int i41111111111111111 = i9;
                                            int i41111111111111112 = i4;
                                            int i41111111111111113 = i5;
                                            if (i7 != -1) {
                                                i15 = i7;
                                            } else {
                                                i15 = 8;
                                            }
                                            if (i10 != -1) {
                                                i17 = i10;
                                            } else {
                                                i16 = mmkVar6.q;
                                                if (i16 != -1) {
                                                    i17 = i16;
                                                } else {
                                                    i17 = 8;
                                                }
                                            }
                                            if (mmkVar6.F != -1.0f) {
                                                bArr = null;
                                            } else {
                                                bArr = null;
                                            }
                                            xz4 xz4Var1118 = new xz4(i41111111111111112, i41111111111111111, i41111111111111113, bArr, i15, i17);
                                            str11 = mmkVar6.b;
                                            if (str11 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (mmkVar6.u == 0) {
                                                i18 = iIntValue;
                                            } else {
                                                i18 = iIntValue;
                                            }
                                            nudVar.v = mmkVar6.o;
                                            nudVar.w = mmkVar6.p;
                                            nudVar.D = f;
                                            nudVar.B = i18;
                                            nudVar.E = mmkVar6.y;
                                            nudVar.F = mmkVar6.z;
                                            nudVar.G = xz4Var1118;
                                        } else if (!"application/x-subrip".equals(str10)) {
                                            throw ParserException.a("Unexpected MIME type.", null);
                                        }
                                        str12 = mmkVar6.b;
                                        if (str12 != null) {
                                            nudVar.b = mmkVar6.b;
                                        }
                                        nudVar.a = Integer.toString(i41);
                                        if (mmkVar6.a) {
                                            str13 = str15;
                                        } else {
                                            str13 = "video/x-matroska";
                                        }
                                        nudVar.n = b4l.n(str13);
                                        nudVar.o = b4l.n(str10);
                                        nudVar.p = i11;
                                        nudVar.d = mmkVar6.c0;
                                        nudVar.e = i41111111111111110;
                                        nudVar.r = listSingletonList;
                                        nudVar.k = str7;
                                        nudVar.s = mmkVar6.n;
                                        mmkVar6.e0 = new a(nudVar);
                                        nmkVar = nmkVar;
                                        mmkVar6.d0 = nmkVar.q0.I(mmkVar6.d, mmkVar6.f);
                                        sparseArray2.put(mmkVar6.d, mmkVar6);
                                    }
                                    listSingletonList = listZ;
                                    str5 = str17;
                                    iD = -1;
                                    i3 = -1;
                                    i7 = -1;
                                    i9 = -1;
                                    i4 = -1;
                                    i5 = -1;
                                    i10 = -1;
                                    str7 = null;
                                    if (mmkVar6.P != null) {
                                        i11 = i3;
                                        i860VarA = i860.a(new lop(mmkVar6.P));
                                        if (i860VarA != null) {
                                            str10 = "video/dolby-vision";
                                            str7 = i860VarA.b;
                                        }
                                        boolean z11111 = mmkVar6.b0;
                                        if (mmkVar6.a0) {
                                            i12 = 2;
                                        } else {
                                            i12 = 0;
                                        }
                                        int i41111111111111114 = (z11111 ? 1 : 0) | i12;
                                        nudVar = new nud();
                                        if (b4l.i(str10)) {
                                            nudVar.I = mmkVar6.Q;
                                            nudVar.J = mmkVar6.S;
                                            nudVar.K = mmkVar6.T;
                                            nudVar.L = iD;
                                        } else if (b4l.m(str10)) {
                                            if (mmkVar6.t == 0) {
                                                i20 = mmkVar6.r;
                                                i13 = -1;
                                                if (i20 == -1) {
                                                    i20 = mmkVar6.o;
                                                }
                                                mmkVar6.r = i20;
                                                i21 = mmkVar6.s;
                                                if (i21 == -1) {
                                                    i21 = mmkVar6.p;
                                                }
                                                mmkVar6.s = i21;
                                            } else {
                                                i13 = -1;
                                            }
                                            i14 = mmkVar6.r;
                                            if (i14 != i13) {
                                                f = -1.0f;
                                            } else {
                                                f = -1.0f;
                                            }
                                            if (i4 == -1) {
                                                if (i9 == -1) {
                                                    i4 = mmkVar6.A;
                                                    i5 = mmkVar6.B;
                                                    i9 = mmkVar6.C;
                                                } else {
                                                    i4 = mmkVar6.A;
                                                    i5 = mmkVar6.B;
                                                    i9 = mmkVar6.C;
                                                }
                                            }
                                            int i41111111111111115 = i9;
                                            int i41111111111111116 = i4;
                                            int i41111111111111117 = i5;
                                            if (i7 != -1) {
                                                i15 = i7;
                                            } else {
                                                i15 = 8;
                                            }
                                            if (i10 != -1) {
                                                i17 = i10;
                                            } else {
                                                i16 = mmkVar6.q;
                                                if (i16 != -1) {
                                                    i17 = i16;
                                                } else {
                                                    i17 = 8;
                                                }
                                            }
                                            if (mmkVar6.F != -1.0f) {
                                                bArr = null;
                                            } else {
                                                bArr = null;
                                            }
                                            xz4 xz4Var1119 = new xz4(i41111111111111116, i41111111111111115, i41111111111111117, bArr, i15, i17);
                                            str11 = mmkVar6.b;
                                            if (str11 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (mmkVar6.u == 0) {
                                                i18 = iIntValue;
                                            } else {
                                                i18 = iIntValue;
                                            }
                                            nudVar.v = mmkVar6.o;
                                            nudVar.w = mmkVar6.p;
                                            nudVar.D = f;
                                            nudVar.B = i18;
                                            nudVar.E = mmkVar6.y;
                                            nudVar.F = mmkVar6.z;
                                            nudVar.G = xz4Var1119;
                                        } else if (!"application/x-subrip".equals(str10)) {
                                            throw ParserException.a("Unexpected MIME type.", null);
                                        }
                                        str12 = mmkVar6.b;
                                        if (str12 != null) {
                                            nudVar.b = mmkVar6.b;
                                        }
                                        nudVar.a = Integer.toString(i41);
                                        if (mmkVar6.a) {
                                            str13 = str15;
                                        } else {
                                            str13 = "video/x-matroska";
                                        }
                                        nudVar.n = b4l.n(str13);
                                        nudVar.o = b4l.n(str10);
                                        nudVar.p = i11;
                                        nudVar.d = mmkVar6.c0;
                                        nudVar.e = i41111111111111114;
                                        nudVar.r = listSingletonList;
                                        nudVar.k = str7;
                                        nudVar.s = mmkVar6.n;
                                        mmkVar6.e0 = new a(nudVar);
                                        nmkVar = nmkVar;
                                        mmkVar6.d0 = nmkVar.q0.I(mmkVar6.d, mmkVar6.f);
                                        sparseArray2.put(mmkVar6.d, mmkVar6);
                                    } else {
                                        i11 = i3;
                                    }
                                    str10 = str5;
                                    boolean z11112 = mmkVar6.b0;
                                    if (mmkVar6.a0) {
                                        i12 = 2;
                                    } else {
                                        i12 = 0;
                                    }
                                    int i41111111111111118 = (z11112 ? 1 : 0) | i12;
                                    nudVar = new nud();
                                    if (b4l.i(str10)) {
                                        nudVar.I = mmkVar6.Q;
                                        nudVar.J = mmkVar6.S;
                                        nudVar.K = mmkVar6.T;
                                        nudVar.L = iD;
                                    } else if (b4l.m(str10)) {
                                        if (mmkVar6.t == 0) {
                                            i20 = mmkVar6.r;
                                            i13 = -1;
                                            if (i20 == -1) {
                                                i20 = mmkVar6.o;
                                            }
                                            mmkVar6.r = i20;
                                            i21 = mmkVar6.s;
                                            if (i21 == -1) {
                                                i21 = mmkVar6.p;
                                            }
                                            mmkVar6.s = i21;
                                        } else {
                                            i13 = -1;
                                        }
                                        i14 = mmkVar6.r;
                                        if (i14 != i13) {
                                            f = -1.0f;
                                        } else {
                                            f = -1.0f;
                                        }
                                        if (i4 == -1) {
                                            if (i9 == -1) {
                                                i4 = mmkVar6.A;
                                                i5 = mmkVar6.B;
                                                i9 = mmkVar6.C;
                                            } else {
                                                i4 = mmkVar6.A;
                                                i5 = mmkVar6.B;
                                                i9 = mmkVar6.C;
                                            }
                                        }
                                        int i41111111111111119 = i9;
                                        int i411111111111111110 = i4;
                                        int i411111111111111111 = i5;
                                        if (i7 != -1) {
                                            i15 = i7;
                                        } else {
                                            i15 = 8;
                                        }
                                        if (i10 != -1) {
                                            i17 = i10;
                                        } else {
                                            i16 = mmkVar6.q;
                                            if (i16 != -1) {
                                                i17 = i16;
                                            } else {
                                                i17 = 8;
                                            }
                                        }
                                        if (mmkVar6.F != -1.0f) {
                                            bArr = null;
                                        } else {
                                            bArr = null;
                                        }
                                        xz4 xz4Var11110 = new xz4(i411111111111111110, i41111111111111119, i411111111111111111, bArr, i15, i17);
                                        str11 = mmkVar6.b;
                                        if (str11 == null) {
                                            iIntValue = -1;
                                        } else {
                                            iIntValue = -1;
                                        }
                                        if (mmkVar6.u == 0) {
                                            i18 = iIntValue;
                                        } else {
                                            i18 = iIntValue;
                                        }
                                        nudVar.v = mmkVar6.o;
                                        nudVar.w = mmkVar6.p;
                                        nudVar.D = f;
                                        nudVar.B = i18;
                                        nudVar.E = mmkVar6.y;
                                        nudVar.F = mmkVar6.z;
                                        nudVar.G = xz4Var11110;
                                    } else if (!"application/x-subrip".equals(str10)) {
                                        throw ParserException.a("Unexpected MIME type.", null);
                                    }
                                    str12 = mmkVar6.b;
                                    if (str12 != null) {
                                        nudVar.b = mmkVar6.b;
                                    }
                                    nudVar.a = Integer.toString(i41);
                                    if (mmkVar6.a) {
                                        str13 = str15;
                                    } else {
                                        str13 = "video/x-matroska";
                                    }
                                    nudVar.n = b4l.n(str13);
                                    nudVar.o = b4l.n(str10);
                                    nudVar.p = i11;
                                    nudVar.d = mmkVar6.c0;
                                    nudVar.e = i41111111111111118;
                                    nudVar.r = listSingletonList;
                                    nudVar.k = str7;
                                    nudVar.s = mmkVar6.n;
                                    mmkVar6.e0 = new a(nudVar);
                                    nmkVar = nmkVar;
                                    mmkVar6.d0 = nmkVar.q0.I(mmkVar6.d, mmkVar6.f);
                                    sparseArray2.put(mmkVar6.d, mmkVar6);
                                }
                                str5 = str17;
                                iD = -1;
                                i3 = -1;
                                i7 = -1;
                                i9 = -1;
                                i4 = -1;
                                i5 = -1;
                                i10 = -1;
                                str7 = null;
                                listSingletonList = null;
                                if (mmkVar6.P != null) {
                                    i11 = i3;
                                    i860VarA = i860.a(new lop(mmkVar6.P));
                                    if (i860VarA != null) {
                                        str10 = "video/dolby-vision";
                                        str7 = i860VarA.b;
                                    }
                                    boolean z11113 = mmkVar6.b0;
                                    if (mmkVar6.a0) {
                                        i12 = 2;
                                    } else {
                                        i12 = 0;
                                    }
                                    int i411111111111111112 = (z11113 ? 1 : 0) | i12;
                                    nudVar = new nud();
                                    if (b4l.i(str10)) {
                                        nudVar.I = mmkVar6.Q;
                                        nudVar.J = mmkVar6.S;
                                        nudVar.K = mmkVar6.T;
                                        nudVar.L = iD;
                                    } else if (b4l.m(str10)) {
                                        if (mmkVar6.t == 0) {
                                            i20 = mmkVar6.r;
                                            i13 = -1;
                                            if (i20 == -1) {
                                                i20 = mmkVar6.o;
                                            }
                                            mmkVar6.r = i20;
                                            i21 = mmkVar6.s;
                                            if (i21 == -1) {
                                                i21 = mmkVar6.p;
                                            }
                                            mmkVar6.s = i21;
                                        } else {
                                            i13 = -1;
                                        }
                                        i14 = mmkVar6.r;
                                        if (i14 != i13) {
                                            f = -1.0f;
                                        } else {
                                            f = -1.0f;
                                        }
                                        if (i4 == -1) {
                                            if (i9 == -1) {
                                                i4 = mmkVar6.A;
                                                i5 = mmkVar6.B;
                                                i9 = mmkVar6.C;
                                            } else {
                                                i4 = mmkVar6.A;
                                                i5 = mmkVar6.B;
                                                i9 = mmkVar6.C;
                                            }
                                        }
                                        int i411111111111111113 = i9;
                                        int i411111111111111114 = i4;
                                        int i411111111111111115 = i5;
                                        if (i7 != -1) {
                                            i15 = i7;
                                        } else {
                                            i15 = 8;
                                        }
                                        if (i10 != -1) {
                                            i17 = i10;
                                        } else {
                                            i16 = mmkVar6.q;
                                            if (i16 != -1) {
                                                i17 = i16;
                                            } else {
                                                i17 = 8;
                                            }
                                        }
                                        if (mmkVar6.F != -1.0f) {
                                            bArr = null;
                                        } else {
                                            bArr = null;
                                        }
                                        xz4 xz4Var11111 = new xz4(i411111111111111114, i411111111111111113, i411111111111111115, bArr, i15, i17);
                                        str11 = mmkVar6.b;
                                        if (str11 == null) {
                                            iIntValue = -1;
                                        } else {
                                            iIntValue = -1;
                                        }
                                        if (mmkVar6.u == 0) {
                                            i18 = iIntValue;
                                        } else {
                                            i18 = iIntValue;
                                        }
                                        nudVar.v = mmkVar6.o;
                                        nudVar.w = mmkVar6.p;
                                        nudVar.D = f;
                                        nudVar.B = i18;
                                        nudVar.E = mmkVar6.y;
                                        nudVar.F = mmkVar6.z;
                                        nudVar.G = xz4Var11111;
                                    } else if (!"application/x-subrip".equals(str10)) {
                                        throw ParserException.a("Unexpected MIME type.", null);
                                    }
                                    str12 = mmkVar6.b;
                                    if (str12 != null) {
                                        nudVar.b = mmkVar6.b;
                                    }
                                    nudVar.a = Integer.toString(i41);
                                    if (mmkVar6.a) {
                                        str13 = str15;
                                    } else {
                                        str13 = "video/x-matroska";
                                    }
                                    nudVar.n = b4l.n(str13);
                                    nudVar.o = b4l.n(str10);
                                    nudVar.p = i11;
                                    nudVar.d = mmkVar6.c0;
                                    nudVar.e = i411111111111111112;
                                    nudVar.r = listSingletonList;
                                    nudVar.k = str7;
                                    nudVar.s = mmkVar6.n;
                                    mmkVar6.e0 = new a(nudVar);
                                    nmkVar = nmkVar;
                                    mmkVar6.d0 = nmkVar.q0.I(mmkVar6.d, mmkVar6.f);
                                    sparseArray2.put(mmkVar6.d, mmkVar6);
                                } else {
                                    i11 = i3;
                                }
                                str10 = str5;
                                boolean z11114 = mmkVar6.b0;
                                if (mmkVar6.a0) {
                                    i12 = 2;
                                } else {
                                    i12 = 0;
                                }
                                int i411111111111111116 = (z11114 ? 1 : 0) | i12;
                                nudVar = new nud();
                                if (b4l.i(str10)) {
                                    nudVar.I = mmkVar6.Q;
                                    nudVar.J = mmkVar6.S;
                                    nudVar.K = mmkVar6.T;
                                    nudVar.L = iD;
                                } else if (b4l.m(str10)) {
                                    if (mmkVar6.t == 0) {
                                        i20 = mmkVar6.r;
                                        i13 = -1;
                                        if (i20 == -1) {
                                            i20 = mmkVar6.o;
                                        }
                                        mmkVar6.r = i20;
                                        i21 = mmkVar6.s;
                                        if (i21 == -1) {
                                            i21 = mmkVar6.p;
                                        }
                                        mmkVar6.s = i21;
                                    } else {
                                        i13 = -1;
                                    }
                                    i14 = mmkVar6.r;
                                    if (i14 != i13) {
                                        f = -1.0f;
                                    } else {
                                        f = -1.0f;
                                    }
                                    if (i4 == -1) {
                                        if (i9 == -1) {
                                            i4 = mmkVar6.A;
                                            i5 = mmkVar6.B;
                                            i9 = mmkVar6.C;
                                        } else {
                                            i4 = mmkVar6.A;
                                            i5 = mmkVar6.B;
                                            i9 = mmkVar6.C;
                                        }
                                    }
                                    int i411111111111111117 = i9;
                                    int i411111111111111118 = i4;
                                    int i411111111111111119 = i5;
                                    if (i7 != -1) {
                                        i15 = i7;
                                    } else {
                                        i15 = 8;
                                    }
                                    if (i10 != -1) {
                                        i17 = i10;
                                    } else {
                                        i16 = mmkVar6.q;
                                        if (i16 != -1) {
                                            i17 = i16;
                                        } else {
                                            i17 = 8;
                                        }
                                    }
                                    if (mmkVar6.F != -1.0f) {
                                        bArr = null;
                                    } else {
                                        bArr = null;
                                    }
                                    xz4 xz4Var11112 = new xz4(i411111111111111118, i411111111111111117, i411111111111111119, bArr, i15, i17);
                                    str11 = mmkVar6.b;
                                    if (str11 == null) {
                                        iIntValue = -1;
                                    } else {
                                        iIntValue = -1;
                                    }
                                    if (mmkVar6.u == 0) {
                                        i18 = iIntValue;
                                    } else {
                                        i18 = iIntValue;
                                    }
                                    nudVar.v = mmkVar6.o;
                                    nudVar.w = mmkVar6.p;
                                    nudVar.D = f;
                                    nudVar.B = i18;
                                    nudVar.E = mmkVar6.y;
                                    nudVar.F = mmkVar6.z;
                                    nudVar.G = xz4Var11112;
                                } else if (!"application/x-subrip".equals(str10)) {
                                    throw ParserException.a("Unexpected MIME type.", null);
                                }
                                str12 = mmkVar6.b;
                                if (str12 != null) {
                                    nudVar.b = mmkVar6.b;
                                }
                                nudVar.a = Integer.toString(i41);
                                if (mmkVar6.a) {
                                    str13 = str15;
                                } else {
                                    str13 = "video/x-matroska";
                                }
                                nudVar.n = b4l.n(str13);
                                nudVar.o = b4l.n(str10);
                                nudVar.p = i11;
                                nudVar.d = mmkVar6.c0;
                                nudVar.e = i411111111111111116;
                                nudVar.r = listSingletonList;
                                nudVar.k = str7;
                                nudVar.s = mmkVar6.n;
                                mmkVar6.e0 = new a(nudVar);
                                nmkVar = nmkVar;
                                mmkVar6.d0 = nmkVar.q0.I(mmkVar6.d, mmkVar6.f);
                                sparseArray2.put(mmkVar6.d, mmkVar6);
                                break;
                            case 17:
                                i41 = i41;
                                str15 = "video/webm";
                                str17 = "video/x-vnd.on2.vp8";
                                str5 = str17;
                                iD = -1;
                                i3 = -1;
                                i7 = -1;
                                i9 = -1;
                                i4 = -1;
                                i5 = -1;
                                i10 = -1;
                                str7 = null;
                                listSingletonList = null;
                                if (mmkVar6.P != null) {
                                    i11 = i3;
                                    i860VarA = i860.a(new lop(mmkVar6.P));
                                    if (i860VarA != null) {
                                        str10 = "video/dolby-vision";
                                        str7 = i860VarA.b;
                                    }
                                    boolean z11115 = mmkVar6.b0;
                                    if (mmkVar6.a0) {
                                        i12 = 2;
                                    } else {
                                        i12 = 0;
                                    }
                                    int i4111111111111111110 = (z11115 ? 1 : 0) | i12;
                                    nudVar = new nud();
                                    if (b4l.i(str10)) {
                                        nudVar.I = mmkVar6.Q;
                                        nudVar.J = mmkVar6.S;
                                        nudVar.K = mmkVar6.T;
                                        nudVar.L = iD;
                                    } else if (b4l.m(str10)) {
                                        if (mmkVar6.t == 0) {
                                            i20 = mmkVar6.r;
                                            i13 = -1;
                                            if (i20 == -1) {
                                                i20 = mmkVar6.o;
                                            }
                                            mmkVar6.r = i20;
                                            i21 = mmkVar6.s;
                                            if (i21 == -1) {
                                                i21 = mmkVar6.p;
                                            }
                                            mmkVar6.s = i21;
                                        } else {
                                            i13 = -1;
                                        }
                                        i14 = mmkVar6.r;
                                        if (i14 != i13) {
                                            f = -1.0f;
                                        } else {
                                            f = -1.0f;
                                        }
                                        if (i4 == -1) {
                                            if (i9 == -1) {
                                                i4 = mmkVar6.A;
                                                i5 = mmkVar6.B;
                                                i9 = mmkVar6.C;
                                            } else {
                                                i4 = mmkVar6.A;
                                                i5 = mmkVar6.B;
                                                i9 = mmkVar6.C;
                                            }
                                        }
                                        int i4111111111111111111 = i9;
                                        int i4111111111111111112 = i4;
                                        int i4111111111111111113 = i5;
                                        if (i7 != -1) {
                                            i15 = i7;
                                        } else {
                                            i15 = 8;
                                        }
                                        if (i10 != -1) {
                                            i17 = i10;
                                        } else {
                                            i16 = mmkVar6.q;
                                            if (i16 != -1) {
                                                i17 = i16;
                                            } else {
                                                i17 = 8;
                                            }
                                        }
                                        if (mmkVar6.F != -1.0f) {
                                            bArr = null;
                                        } else {
                                            bArr = null;
                                        }
                                        xz4 xz4Var11113 = new xz4(i4111111111111111112, i4111111111111111111, i4111111111111111113, bArr, i15, i17);
                                        str11 = mmkVar6.b;
                                        if (str11 == null) {
                                            iIntValue = -1;
                                        } else {
                                            iIntValue = -1;
                                        }
                                        if (mmkVar6.u == 0) {
                                            i18 = iIntValue;
                                        } else {
                                            i18 = iIntValue;
                                        }
                                        nudVar.v = mmkVar6.o;
                                        nudVar.w = mmkVar6.p;
                                        nudVar.D = f;
                                        nudVar.B = i18;
                                        nudVar.E = mmkVar6.y;
                                        nudVar.F = mmkVar6.z;
                                        nudVar.G = xz4Var11113;
                                    } else if (!"application/x-subrip".equals(str10)) {
                                        throw ParserException.a("Unexpected MIME type.", null);
                                    }
                                    str12 = mmkVar6.b;
                                    if (str12 != null) {
                                        nudVar.b = mmkVar6.b;
                                    }
                                    nudVar.a = Integer.toString(i41);
                                    if (mmkVar6.a) {
                                        str13 = str15;
                                    } else {
                                        str13 = "video/x-matroska";
                                    }
                                    nudVar.n = b4l.n(str13);
                                    nudVar.o = b4l.n(str10);
                                    nudVar.p = i11;
                                    nudVar.d = mmkVar6.c0;
                                    nudVar.e = i4111111111111111110;
                                    nudVar.r = listSingletonList;
                                    nudVar.k = str7;
                                    nudVar.s = mmkVar6.n;
                                    mmkVar6.e0 = new a(nudVar);
                                    nmkVar = nmkVar;
                                    mmkVar6.d0 = nmkVar.q0.I(mmkVar6.d, mmkVar6.f);
                                    sparseArray2.put(mmkVar6.d, mmkVar6);
                                } else {
                                    i11 = i3;
                                }
                                str10 = str5;
                                boolean z11116 = mmkVar6.b0;
                                if (mmkVar6.a0) {
                                    i12 = 2;
                                } else {
                                    i12 = 0;
                                }
                                int i4111111111111111114 = (z11116 ? 1 : 0) | i12;
                                nudVar = new nud();
                                if (b4l.i(str10)) {
                                    nudVar.I = mmkVar6.Q;
                                    nudVar.J = mmkVar6.S;
                                    nudVar.K = mmkVar6.T;
                                    nudVar.L = iD;
                                } else if (b4l.m(str10)) {
                                    if (mmkVar6.t == 0) {
                                        i20 = mmkVar6.r;
                                        i13 = -1;
                                        if (i20 == -1) {
                                            i20 = mmkVar6.o;
                                        }
                                        mmkVar6.r = i20;
                                        i21 = mmkVar6.s;
                                        if (i21 == -1) {
                                            i21 = mmkVar6.p;
                                        }
                                        mmkVar6.s = i21;
                                    } else {
                                        i13 = -1;
                                    }
                                    i14 = mmkVar6.r;
                                    if (i14 != i13) {
                                        f = -1.0f;
                                    } else {
                                        f = -1.0f;
                                    }
                                    if (i4 == -1) {
                                        if (i9 == -1) {
                                            i4 = mmkVar6.A;
                                            i5 = mmkVar6.B;
                                            i9 = mmkVar6.C;
                                        } else {
                                            i4 = mmkVar6.A;
                                            i5 = mmkVar6.B;
                                            i9 = mmkVar6.C;
                                        }
                                    }
                                    int i4111111111111111115 = i9;
                                    int i4111111111111111116 = i4;
                                    int i4111111111111111117 = i5;
                                    if (i7 != -1) {
                                        i15 = i7;
                                    } else {
                                        i15 = 8;
                                    }
                                    if (i10 != -1) {
                                        i17 = i10;
                                    } else {
                                        i16 = mmkVar6.q;
                                        if (i16 != -1) {
                                            i17 = i16;
                                        } else {
                                            i17 = 8;
                                        }
                                    }
                                    if (mmkVar6.F != -1.0f) {
                                        bArr = null;
                                    } else {
                                        bArr = null;
                                    }
                                    xz4 xz4Var11114 = new xz4(i4111111111111111116, i4111111111111111115, i4111111111111111117, bArr, i15, i17);
                                    str11 = mmkVar6.b;
                                    if (str11 == null) {
                                        iIntValue = -1;
                                    } else {
                                        iIntValue = -1;
                                    }
                                    if (mmkVar6.u == 0) {
                                        i18 = iIntValue;
                                    } else {
                                        i18 = iIntValue;
                                    }
                                    nudVar.v = mmkVar6.o;
                                    nudVar.w = mmkVar6.p;
                                    nudVar.D = f;
                                    nudVar.B = i18;
                                    nudVar.E = mmkVar6.y;
                                    nudVar.F = mmkVar6.z;
                                    nudVar.G = xz4Var11114;
                                } else if (!"application/x-subrip".equals(str10)) {
                                    throw ParserException.a("Unexpected MIME type.", null);
                                }
                                str12 = mmkVar6.b;
                                if (str12 != null) {
                                    nudVar.b = mmkVar6.b;
                                }
                                nudVar.a = Integer.toString(i41);
                                if (mmkVar6.a) {
                                    str13 = str15;
                                } else {
                                    str13 = "video/x-matroska";
                                }
                                nudVar.n = b4l.n(str13);
                                nudVar.o = b4l.n(str10);
                                nudVar.p = i11;
                                nudVar.d = mmkVar6.c0;
                                nudVar.e = i4111111111111111114;
                                nudVar.r = listSingletonList;
                                nudVar.k = str7;
                                nudVar.s = mmkVar6.n;
                                mmkVar6.e0 = new a(nudVar);
                                nmkVar = nmkVar;
                                mmkVar6.d0 = nmkVar.q0.I(mmkVar6.d, mmkVar6.f);
                                sparseArray2.put(mmkVar6.d, mmkVar6);
                                break;
                            case 18:
                                i41 = i41;
                                str15 = "video/webm";
                                byte[] bArr10 = mmkVar6.m;
                                listZ = bArr10 == null ? null : sfg.z(bArr10);
                                str17 = "video/x-vnd.on2.vp9";
                                listSingletonList = listZ;
                                str5 = str17;
                                iD = -1;
                                i3 = -1;
                                i7 = -1;
                                i9 = -1;
                                i4 = -1;
                                i5 = -1;
                                i10 = -1;
                                str7 = null;
                                if (mmkVar6.P != null) {
                                    i11 = i3;
                                    i860VarA = i860.a(new lop(mmkVar6.P));
                                    if (i860VarA != null) {
                                        str10 = "video/dolby-vision";
                                        str7 = i860VarA.b;
                                    }
                                    boolean z11117 = mmkVar6.b0;
                                    if (mmkVar6.a0) {
                                        i12 = 2;
                                    } else {
                                        i12 = 0;
                                    }
                                    int i4111111111111111118 = (z11117 ? 1 : 0) | i12;
                                    nudVar = new nud();
                                    if (b4l.i(str10)) {
                                        nudVar.I = mmkVar6.Q;
                                        nudVar.J = mmkVar6.S;
                                        nudVar.K = mmkVar6.T;
                                        nudVar.L = iD;
                                    } else if (b4l.m(str10)) {
                                        if (mmkVar6.t == 0) {
                                            i20 = mmkVar6.r;
                                            i13 = -1;
                                            if (i20 == -1) {
                                                i20 = mmkVar6.o;
                                            }
                                            mmkVar6.r = i20;
                                            i21 = mmkVar6.s;
                                            if (i21 == -1) {
                                                i21 = mmkVar6.p;
                                            }
                                            mmkVar6.s = i21;
                                        } else {
                                            i13 = -1;
                                        }
                                        i14 = mmkVar6.r;
                                        if (i14 != i13) {
                                            f = -1.0f;
                                        } else {
                                            f = -1.0f;
                                        }
                                        if (i4 == -1) {
                                            if (i9 == -1) {
                                                i4 = mmkVar6.A;
                                                i5 = mmkVar6.B;
                                                i9 = mmkVar6.C;
                                            } else {
                                                i4 = mmkVar6.A;
                                                i5 = mmkVar6.B;
                                                i9 = mmkVar6.C;
                                            }
                                        }
                                        int i4111111111111111119 = i9;
                                        int i41111111111111111110 = i4;
                                        int i41111111111111111111 = i5;
                                        if (i7 != -1) {
                                            i15 = i7;
                                        } else {
                                            i15 = 8;
                                        }
                                        if (i10 != -1) {
                                            i17 = i10;
                                        } else {
                                            i16 = mmkVar6.q;
                                            if (i16 != -1) {
                                                i17 = i16;
                                            } else {
                                                i17 = 8;
                                            }
                                        }
                                        if (mmkVar6.F != -1.0f) {
                                            bArr = null;
                                        } else {
                                            bArr = null;
                                        }
                                        xz4 xz4Var11115 = new xz4(i41111111111111111110, i4111111111111111119, i41111111111111111111, bArr, i15, i17);
                                        str11 = mmkVar6.b;
                                        if (str11 == null) {
                                            iIntValue = -1;
                                        } else {
                                            iIntValue = -1;
                                        }
                                        if (mmkVar6.u == 0) {
                                            i18 = iIntValue;
                                        } else {
                                            i18 = iIntValue;
                                        }
                                        nudVar.v = mmkVar6.o;
                                        nudVar.w = mmkVar6.p;
                                        nudVar.D = f;
                                        nudVar.B = i18;
                                        nudVar.E = mmkVar6.y;
                                        nudVar.F = mmkVar6.z;
                                        nudVar.G = xz4Var11115;
                                    } else if (!"application/x-subrip".equals(str10)) {
                                        throw ParserException.a("Unexpected MIME type.", null);
                                    }
                                    str12 = mmkVar6.b;
                                    if (str12 != null) {
                                        nudVar.b = mmkVar6.b;
                                    }
                                    nudVar.a = Integer.toString(i41);
                                    if (mmkVar6.a) {
                                        str13 = str15;
                                    } else {
                                        str13 = "video/x-matroska";
                                    }
                                    nudVar.n = b4l.n(str13);
                                    nudVar.o = b4l.n(str10);
                                    nudVar.p = i11;
                                    nudVar.d = mmkVar6.c0;
                                    nudVar.e = i4111111111111111118;
                                    nudVar.r = listSingletonList;
                                    nudVar.k = str7;
                                    nudVar.s = mmkVar6.n;
                                    mmkVar6.e0 = new a(nudVar);
                                    nmkVar = nmkVar;
                                    mmkVar6.d0 = nmkVar.q0.I(mmkVar6.d, mmkVar6.f);
                                    sparseArray2.put(mmkVar6.d, mmkVar6);
                                } else {
                                    i11 = i3;
                                }
                                str10 = str5;
                                boolean z11118 = mmkVar6.b0;
                                if (mmkVar6.a0) {
                                    i12 = 2;
                                } else {
                                    i12 = 0;
                                }
                                int i41111111111111111112 = (z11118 ? 1 : 0) | i12;
                                nudVar = new nud();
                                if (b4l.i(str10)) {
                                    nudVar.I = mmkVar6.Q;
                                    nudVar.J = mmkVar6.S;
                                    nudVar.K = mmkVar6.T;
                                    nudVar.L = iD;
                                } else if (b4l.m(str10)) {
                                    if (mmkVar6.t == 0) {
                                        i20 = mmkVar6.r;
                                        i13 = -1;
                                        if (i20 == -1) {
                                            i20 = mmkVar6.o;
                                        }
                                        mmkVar6.r = i20;
                                        i21 = mmkVar6.s;
                                        if (i21 == -1) {
                                            i21 = mmkVar6.p;
                                        }
                                        mmkVar6.s = i21;
                                    } else {
                                        i13 = -1;
                                    }
                                    i14 = mmkVar6.r;
                                    if (i14 != i13) {
                                        f = -1.0f;
                                    } else {
                                        f = -1.0f;
                                    }
                                    if (i4 == -1) {
                                        if (i9 == -1) {
                                            i4 = mmkVar6.A;
                                            i5 = mmkVar6.B;
                                            i9 = mmkVar6.C;
                                        } else {
                                            i4 = mmkVar6.A;
                                            i5 = mmkVar6.B;
                                            i9 = mmkVar6.C;
                                        }
                                    }
                                    int i41111111111111111113 = i9;
                                    int i41111111111111111114 = i4;
                                    int i41111111111111111115 = i5;
                                    if (i7 != -1) {
                                        i15 = i7;
                                    } else {
                                        i15 = 8;
                                    }
                                    if (i10 != -1) {
                                        i17 = i10;
                                    } else {
                                        i16 = mmkVar6.q;
                                        if (i16 != -1) {
                                            i17 = i16;
                                        } else {
                                            i17 = 8;
                                        }
                                    }
                                    if (mmkVar6.F != -1.0f) {
                                        bArr = null;
                                    } else {
                                        bArr = null;
                                    }
                                    xz4 xz4Var11116 = new xz4(i41111111111111111114, i41111111111111111113, i41111111111111111115, bArr, i15, i17);
                                    str11 = mmkVar6.b;
                                    if (str11 == null) {
                                        iIntValue = -1;
                                    } else {
                                        iIntValue = -1;
                                    }
                                    if (mmkVar6.u == 0) {
                                        i18 = iIntValue;
                                    } else {
                                        i18 = iIntValue;
                                    }
                                    nudVar.v = mmkVar6.o;
                                    nudVar.w = mmkVar6.p;
                                    nudVar.D = f;
                                    nudVar.B = i18;
                                    nudVar.E = mmkVar6.y;
                                    nudVar.F = mmkVar6.z;
                                    nudVar.G = xz4Var11116;
                                } else if (!"application/x-subrip".equals(str10)) {
                                    throw ParserException.a("Unexpected MIME type.", null);
                                }
                                str12 = mmkVar6.b;
                                if (str12 != null) {
                                    nudVar.b = mmkVar6.b;
                                }
                                nudVar.a = Integer.toString(i41);
                                if (mmkVar6.a) {
                                    str13 = str15;
                                } else {
                                    str13 = "video/x-matroska";
                                }
                                nudVar.n = b4l.n(str13);
                                nudVar.o = b4l.n(str10);
                                nudVar.p = i11;
                                nudVar.d = mmkVar6.c0;
                                nudVar.e = i41111111111111111112;
                                nudVar.r = listSingletonList;
                                nudVar.k = str7;
                                nudVar.s = mmkVar6.n;
                                mmkVar6.e0 = new a(nudVar);
                                nmkVar = nmkVar;
                                mmkVar6.d0 = nmkVar.q0.I(mmkVar6.d, mmkVar6.f);
                                sparseArray2.put(mmkVar6.d, mmkVar6);
                                break;
                            case 19:
                                i41 = i41;
                                str15 = "video/webm";
                                nmkVar = nmkVar;
                                sparseArray2 = sparseArray2;
                                str5 = "application/pgs";
                                iD = -1;
                                i3 = -1;
                                i7 = -1;
                                i9 = -1;
                                i4 = -1;
                                i5 = -1;
                                i10 = -1;
                                str7 = null;
                                listSingletonList = null;
                                if (mmkVar6.P != null) {
                                    i11 = i3;
                                    i860VarA = i860.a(new lop(mmkVar6.P));
                                    if (i860VarA != null) {
                                        str10 = "video/dolby-vision";
                                        str7 = i860VarA.b;
                                    }
                                    boolean z11119 = mmkVar6.b0;
                                    if (mmkVar6.a0) {
                                        i12 = 2;
                                    } else {
                                        i12 = 0;
                                    }
                                    int i41111111111111111116 = (z11119 ? 1 : 0) | i12;
                                    nudVar = new nud();
                                    if (b4l.i(str10)) {
                                        nudVar.I = mmkVar6.Q;
                                        nudVar.J = mmkVar6.S;
                                        nudVar.K = mmkVar6.T;
                                        nudVar.L = iD;
                                    } else if (b4l.m(str10)) {
                                        if (mmkVar6.t == 0) {
                                            i20 = mmkVar6.r;
                                            i13 = -1;
                                            if (i20 == -1) {
                                                i20 = mmkVar6.o;
                                            }
                                            mmkVar6.r = i20;
                                            i21 = mmkVar6.s;
                                            if (i21 == -1) {
                                                i21 = mmkVar6.p;
                                            }
                                            mmkVar6.s = i21;
                                        } else {
                                            i13 = -1;
                                        }
                                        i14 = mmkVar6.r;
                                        if (i14 != i13) {
                                            f = -1.0f;
                                        } else {
                                            f = -1.0f;
                                        }
                                        if (i4 == -1) {
                                            if (i9 == -1) {
                                                i4 = mmkVar6.A;
                                                i5 = mmkVar6.B;
                                                i9 = mmkVar6.C;
                                            } else {
                                                i4 = mmkVar6.A;
                                                i5 = mmkVar6.B;
                                                i9 = mmkVar6.C;
                                            }
                                        }
                                        int i41111111111111111117 = i9;
                                        int i41111111111111111118 = i4;
                                        int i41111111111111111119 = i5;
                                        if (i7 != -1) {
                                            i15 = i7;
                                        } else {
                                            i15 = 8;
                                        }
                                        if (i10 != -1) {
                                            i17 = i10;
                                        } else {
                                            i16 = mmkVar6.q;
                                            if (i16 != -1) {
                                                i17 = i16;
                                            } else {
                                                i17 = 8;
                                            }
                                        }
                                        if (mmkVar6.F != -1.0f) {
                                            bArr = null;
                                        } else {
                                            bArr = null;
                                        }
                                        xz4 xz4Var11117 = new xz4(i41111111111111111118, i41111111111111111117, i41111111111111111119, bArr, i15, i17);
                                        str11 = mmkVar6.b;
                                        if (str11 == null) {
                                            iIntValue = -1;
                                        } else {
                                            iIntValue = -1;
                                        }
                                        if (mmkVar6.u == 0) {
                                            i18 = iIntValue;
                                        } else {
                                            i18 = iIntValue;
                                        }
                                        nudVar.v = mmkVar6.o;
                                        nudVar.w = mmkVar6.p;
                                        nudVar.D = f;
                                        nudVar.B = i18;
                                        nudVar.E = mmkVar6.y;
                                        nudVar.F = mmkVar6.z;
                                        nudVar.G = xz4Var11117;
                                    } else if (!"application/x-subrip".equals(str10)) {
                                        throw ParserException.a("Unexpected MIME type.", null);
                                    }
                                    str12 = mmkVar6.b;
                                    if (str12 != null) {
                                        nudVar.b = mmkVar6.b;
                                    }
                                    nudVar.a = Integer.toString(i41);
                                    if (mmkVar6.a) {
                                        str13 = str15;
                                    } else {
                                        str13 = "video/x-matroska";
                                    }
                                    nudVar.n = b4l.n(str13);
                                    nudVar.o = b4l.n(str10);
                                    nudVar.p = i11;
                                    nudVar.d = mmkVar6.c0;
                                    nudVar.e = i41111111111111111116;
                                    nudVar.r = listSingletonList;
                                    nudVar.k = str7;
                                    nudVar.s = mmkVar6.n;
                                    mmkVar6.e0 = new a(nudVar);
                                    nmkVar = nmkVar;
                                    mmkVar6.d0 = nmkVar.q0.I(mmkVar6.d, mmkVar6.f);
                                    sparseArray2.put(mmkVar6.d, mmkVar6);
                                } else {
                                    i11 = i3;
                                }
                                str10 = str5;
                                boolean z111110 = mmkVar6.b0;
                                if (mmkVar6.a0) {
                                    i12 = 2;
                                } else {
                                    i12 = 0;
                                }
                                int i411111111111111111110 = (z111110 ? 1 : 0) | i12;
                                nudVar = new nud();
                                if (b4l.i(str10)) {
                                    nudVar.I = mmkVar6.Q;
                                    nudVar.J = mmkVar6.S;
                                    nudVar.K = mmkVar6.T;
                                    nudVar.L = iD;
                                } else if (b4l.m(str10)) {
                                    if (mmkVar6.t == 0) {
                                        i20 = mmkVar6.r;
                                        i13 = -1;
                                        if (i20 == -1) {
                                            i20 = mmkVar6.o;
                                        }
                                        mmkVar6.r = i20;
                                        i21 = mmkVar6.s;
                                        if (i21 == -1) {
                                            i21 = mmkVar6.p;
                                        }
                                        mmkVar6.s = i21;
                                    } else {
                                        i13 = -1;
                                    }
                                    i14 = mmkVar6.r;
                                    if (i14 != i13) {
                                        f = -1.0f;
                                    } else {
                                        f = -1.0f;
                                    }
                                    if (i4 == -1) {
                                        if (i9 == -1) {
                                            i4 = mmkVar6.A;
                                            i5 = mmkVar6.B;
                                            i9 = mmkVar6.C;
                                        } else {
                                            i4 = mmkVar6.A;
                                            i5 = mmkVar6.B;
                                            i9 = mmkVar6.C;
                                        }
                                    }
                                    int i411111111111111111111 = i9;
                                    int i411111111111111111112 = i4;
                                    int i411111111111111111113 = i5;
                                    if (i7 != -1) {
                                        i15 = i7;
                                    } else {
                                        i15 = 8;
                                    }
                                    if (i10 != -1) {
                                        i17 = i10;
                                    } else {
                                        i16 = mmkVar6.q;
                                        if (i16 != -1) {
                                            i17 = i16;
                                        } else {
                                            i17 = 8;
                                        }
                                    }
                                    if (mmkVar6.F != -1.0f) {
                                        bArr = null;
                                    } else {
                                        bArr = null;
                                    }
                                    xz4 xz4Var11118 = new xz4(i411111111111111111112, i411111111111111111111, i411111111111111111113, bArr, i15, i17);
                                    str11 = mmkVar6.b;
                                    if (str11 == null) {
                                        iIntValue = -1;
                                    } else {
                                        iIntValue = -1;
                                    }
                                    if (mmkVar6.u == 0) {
                                        i18 = iIntValue;
                                    } else {
                                        i18 = iIntValue;
                                    }
                                    nudVar.v = mmkVar6.o;
                                    nudVar.w = mmkVar6.p;
                                    nudVar.D = f;
                                    nudVar.B = i18;
                                    nudVar.E = mmkVar6.y;
                                    nudVar.F = mmkVar6.z;
                                    nudVar.G = xz4Var11118;
                                } else if (!"application/x-subrip".equals(str10)) {
                                    throw ParserException.a("Unexpected MIME type.", null);
                                }
                                str12 = mmkVar6.b;
                                if (str12 != null) {
                                    nudVar.b = mmkVar6.b;
                                }
                                nudVar.a = Integer.toString(i41);
                                if (mmkVar6.a) {
                                    str13 = str15;
                                } else {
                                    str13 = "video/x-matroska";
                                }
                                nudVar.n = b4l.n(str13);
                                nudVar.o = b4l.n(str10);
                                nudVar.p = i11;
                                nudVar.d = mmkVar6.c0;
                                nudVar.e = i411111111111111111110;
                                nudVar.r = listSingletonList;
                                nudVar.k = str7;
                                nudVar.s = mmkVar6.n;
                                mmkVar6.e0 = new a(nudVar);
                                nmkVar = nmkVar;
                                mmkVar6.d0 = nmkVar.q0.I(mmkVar6.d, mmkVar6.f);
                                sparseArray2.put(mmkVar6.d, mmkVar6);
                                break;
                            case 20:
                                i41 = i41;
                                str15 = "video/webm";
                                str5 = str17;
                                iD = -1;
                                i3 = -1;
                                i7 = -1;
                                i9 = -1;
                                i4 = -1;
                                i5 = -1;
                                i10 = -1;
                                str7 = null;
                                listSingletonList = null;
                                if (mmkVar6.P != null) {
                                    i11 = i3;
                                    i860VarA = i860.a(new lop(mmkVar6.P));
                                    if (i860VarA != null) {
                                        str10 = "video/dolby-vision";
                                        str7 = i860VarA.b;
                                    }
                                    boolean z111111 = mmkVar6.b0;
                                    if (mmkVar6.a0) {
                                        i12 = 2;
                                    } else {
                                        i12 = 0;
                                    }
                                    int i411111111111111111114 = (z111111 ? 1 : 0) | i12;
                                    nudVar = new nud();
                                    if (b4l.i(str10)) {
                                        nudVar.I = mmkVar6.Q;
                                        nudVar.J = mmkVar6.S;
                                        nudVar.K = mmkVar6.T;
                                        nudVar.L = iD;
                                    } else if (b4l.m(str10)) {
                                        if (mmkVar6.t == 0) {
                                            i20 = mmkVar6.r;
                                            i13 = -1;
                                            if (i20 == -1) {
                                                i20 = mmkVar6.o;
                                            }
                                            mmkVar6.r = i20;
                                            i21 = mmkVar6.s;
                                            if (i21 == -1) {
                                                i21 = mmkVar6.p;
                                            }
                                            mmkVar6.s = i21;
                                        } else {
                                            i13 = -1;
                                        }
                                        i14 = mmkVar6.r;
                                        if (i14 != i13) {
                                            f = -1.0f;
                                        } else {
                                            f = -1.0f;
                                        }
                                        if (i4 == -1) {
                                            if (i9 == -1) {
                                                i4 = mmkVar6.A;
                                                i5 = mmkVar6.B;
                                                i9 = mmkVar6.C;
                                            } else {
                                                i4 = mmkVar6.A;
                                                i5 = mmkVar6.B;
                                                i9 = mmkVar6.C;
                                            }
                                        }
                                        int i411111111111111111115 = i9;
                                        int i411111111111111111116 = i4;
                                        int i411111111111111111117 = i5;
                                        if (i7 != -1) {
                                            i15 = i7;
                                        } else {
                                            i15 = 8;
                                        }
                                        if (i10 != -1) {
                                            i17 = i10;
                                        } else {
                                            i16 = mmkVar6.q;
                                            if (i16 != -1) {
                                                i17 = i16;
                                            } else {
                                                i17 = 8;
                                            }
                                        }
                                        if (mmkVar6.F != -1.0f) {
                                            bArr = null;
                                        } else {
                                            bArr = null;
                                        }
                                        xz4 xz4Var11119 = new xz4(i411111111111111111116, i411111111111111111115, i411111111111111111117, bArr, i15, i17);
                                        str11 = mmkVar6.b;
                                        if (str11 == null) {
                                            iIntValue = -1;
                                        } else {
                                            iIntValue = -1;
                                        }
                                        if (mmkVar6.u == 0) {
                                            i18 = iIntValue;
                                        } else {
                                            i18 = iIntValue;
                                        }
                                        nudVar.v = mmkVar6.o;
                                        nudVar.w = mmkVar6.p;
                                        nudVar.D = f;
                                        nudVar.B = i18;
                                        nudVar.E = mmkVar6.y;
                                        nudVar.F = mmkVar6.z;
                                        nudVar.G = xz4Var11119;
                                    } else if (!"application/x-subrip".equals(str10)) {
                                        throw ParserException.a("Unexpected MIME type.", null);
                                    }
                                    str12 = mmkVar6.b;
                                    if (str12 != null) {
                                        nudVar.b = mmkVar6.b;
                                    }
                                    nudVar.a = Integer.toString(i41);
                                    if (mmkVar6.a) {
                                        str13 = str15;
                                    } else {
                                        str13 = "video/x-matroska";
                                    }
                                    nudVar.n = b4l.n(str13);
                                    nudVar.o = b4l.n(str10);
                                    nudVar.p = i11;
                                    nudVar.d = mmkVar6.c0;
                                    nudVar.e = i411111111111111111114;
                                    nudVar.r = listSingletonList;
                                    nudVar.k = str7;
                                    nudVar.s = mmkVar6.n;
                                    mmkVar6.e0 = new a(nudVar);
                                    nmkVar = nmkVar;
                                    mmkVar6.d0 = nmkVar.q0.I(mmkVar6.d, mmkVar6.f);
                                    sparseArray2.put(mmkVar6.d, mmkVar6);
                                } else {
                                    i11 = i3;
                                }
                                str10 = str5;
                                boolean z111112 = mmkVar6.b0;
                                if (mmkVar6.a0) {
                                    i12 = 2;
                                } else {
                                    i12 = 0;
                                }
                                int i411111111111111111118 = (z111112 ? 1 : 0) | i12;
                                nudVar = new nud();
                                if (b4l.i(str10)) {
                                    nudVar.I = mmkVar6.Q;
                                    nudVar.J = mmkVar6.S;
                                    nudVar.K = mmkVar6.T;
                                    nudVar.L = iD;
                                } else if (b4l.m(str10)) {
                                    if (mmkVar6.t == 0) {
                                        i20 = mmkVar6.r;
                                        i13 = -1;
                                        if (i20 == -1) {
                                            i20 = mmkVar6.o;
                                        }
                                        mmkVar6.r = i20;
                                        i21 = mmkVar6.s;
                                        if (i21 == -1) {
                                            i21 = mmkVar6.p;
                                        }
                                        mmkVar6.s = i21;
                                    } else {
                                        i13 = -1;
                                    }
                                    i14 = mmkVar6.r;
                                    if (i14 != i13) {
                                        f = -1.0f;
                                    } else {
                                        f = -1.0f;
                                    }
                                    if (i4 == -1) {
                                        if (i9 == -1) {
                                            i4 = mmkVar6.A;
                                            i5 = mmkVar6.B;
                                            i9 = mmkVar6.C;
                                        } else {
                                            i4 = mmkVar6.A;
                                            i5 = mmkVar6.B;
                                            i9 = mmkVar6.C;
                                        }
                                    }
                                    int i411111111111111111119 = i9;
                                    int i4111111111111111111110 = i4;
                                    int i4111111111111111111111 = i5;
                                    if (i7 != -1) {
                                        i15 = i7;
                                    } else {
                                        i15 = 8;
                                    }
                                    if (i10 != -1) {
                                        i17 = i10;
                                    } else {
                                        i16 = mmkVar6.q;
                                        if (i16 != -1) {
                                            i17 = i16;
                                        } else {
                                            i17 = 8;
                                        }
                                    }
                                    if (mmkVar6.F != -1.0f) {
                                        bArr = null;
                                    } else {
                                        bArr = null;
                                    }
                                    xz4 xz4Var111110 = new xz4(i4111111111111111111110, i411111111111111111119, i4111111111111111111111, bArr, i15, i17);
                                    str11 = mmkVar6.b;
                                    if (str11 == null) {
                                        iIntValue = -1;
                                    } else {
                                        iIntValue = -1;
                                    }
                                    if (mmkVar6.u == 0) {
                                        i18 = iIntValue;
                                    } else {
                                        i18 = iIntValue;
                                    }
                                    nudVar.v = mmkVar6.o;
                                    nudVar.w = mmkVar6.p;
                                    nudVar.D = f;
                                    nudVar.B = i18;
                                    nudVar.E = mmkVar6.y;
                                    nudVar.F = mmkVar6.z;
                                    nudVar.G = xz4Var111110;
                                } else if (!"application/x-subrip".equals(str10)) {
                                    throw ParserException.a("Unexpected MIME type.", null);
                                }
                                str12 = mmkVar6.b;
                                if (str12 != null) {
                                    nudVar.b = mmkVar6.b;
                                }
                                nudVar.a = Integer.toString(i41);
                                if (mmkVar6.a) {
                                    str13 = str15;
                                } else {
                                    str13 = "video/x-matroska";
                                }
                                nudVar.n = b4l.n(str13);
                                nudVar.o = b4l.n(str10);
                                nudVar.p = i11;
                                nudVar.d = mmkVar6.c0;
                                nudVar.e = i411111111111111111118;
                                nudVar.r = listSingletonList;
                                nudVar.k = str7;
                                nudVar.s = mmkVar6.n;
                                mmkVar6.e0 = new a(nudVar);
                                nmkVar = nmkVar;
                                mmkVar6.d0 = nmkVar.q0.I(mmkVar6.d, mmkVar6.f);
                                sparseArray2.put(mmkVar6.d, mmkVar6);
                                break;
                            case 21:
                                i41 = i41;
                                str15 = "video/webm";
                                str17 = "audio/vnd.dts.hd;profile=lbr";
                                str5 = str17;
                                iD = -1;
                                i3 = -1;
                                i7 = -1;
                                i9 = -1;
                                i4 = -1;
                                i5 = -1;
                                i10 = -1;
                                str7 = null;
                                listSingletonList = null;
                                if (mmkVar6.P != null) {
                                    i11 = i3;
                                    i860VarA = i860.a(new lop(mmkVar6.P));
                                    if (i860VarA != null) {
                                        str10 = "video/dolby-vision";
                                        str7 = i860VarA.b;
                                    }
                                    boolean z111113 = mmkVar6.b0;
                                    if (mmkVar6.a0) {
                                        i12 = 2;
                                    } else {
                                        i12 = 0;
                                    }
                                    int i4111111111111111111112 = (z111113 ? 1 : 0) | i12;
                                    nudVar = new nud();
                                    if (b4l.i(str10)) {
                                        nudVar.I = mmkVar6.Q;
                                        nudVar.J = mmkVar6.S;
                                        nudVar.K = mmkVar6.T;
                                        nudVar.L = iD;
                                    } else if (b4l.m(str10)) {
                                        if (mmkVar6.t == 0) {
                                            i20 = mmkVar6.r;
                                            i13 = -1;
                                            if (i20 == -1) {
                                                i20 = mmkVar6.o;
                                            }
                                            mmkVar6.r = i20;
                                            i21 = mmkVar6.s;
                                            if (i21 == -1) {
                                                i21 = mmkVar6.p;
                                            }
                                            mmkVar6.s = i21;
                                        } else {
                                            i13 = -1;
                                        }
                                        i14 = mmkVar6.r;
                                        if (i14 != i13) {
                                            f = -1.0f;
                                        } else {
                                            f = -1.0f;
                                        }
                                        if (i4 == -1) {
                                            if (i9 == -1) {
                                                i4 = mmkVar6.A;
                                                i5 = mmkVar6.B;
                                                i9 = mmkVar6.C;
                                            } else {
                                                i4 = mmkVar6.A;
                                                i5 = mmkVar6.B;
                                                i9 = mmkVar6.C;
                                            }
                                        }
                                        int i4111111111111111111113 = i9;
                                        int i4111111111111111111114 = i4;
                                        int i4111111111111111111115 = i5;
                                        if (i7 != -1) {
                                            i15 = i7;
                                        } else {
                                            i15 = 8;
                                        }
                                        if (i10 != -1) {
                                            i17 = i10;
                                        } else {
                                            i16 = mmkVar6.q;
                                            if (i16 != -1) {
                                                i17 = i16;
                                            } else {
                                                i17 = 8;
                                            }
                                        }
                                        if (mmkVar6.F != -1.0f) {
                                            bArr = null;
                                        } else {
                                            bArr = null;
                                        }
                                        xz4 xz4Var111111 = new xz4(i4111111111111111111114, i4111111111111111111113, i4111111111111111111115, bArr, i15, i17);
                                        str11 = mmkVar6.b;
                                        if (str11 == null) {
                                            iIntValue = -1;
                                        } else {
                                            iIntValue = -1;
                                        }
                                        if (mmkVar6.u == 0) {
                                            i18 = iIntValue;
                                        } else {
                                            i18 = iIntValue;
                                        }
                                        nudVar.v = mmkVar6.o;
                                        nudVar.w = mmkVar6.p;
                                        nudVar.D = f;
                                        nudVar.B = i18;
                                        nudVar.E = mmkVar6.y;
                                        nudVar.F = mmkVar6.z;
                                        nudVar.G = xz4Var111111;
                                    } else if (!"application/x-subrip".equals(str10)) {
                                        throw ParserException.a("Unexpected MIME type.", null);
                                    }
                                    str12 = mmkVar6.b;
                                    if (str12 != null) {
                                        nudVar.b = mmkVar6.b;
                                    }
                                    nudVar.a = Integer.toString(i41);
                                    if (mmkVar6.a) {
                                        str13 = str15;
                                    } else {
                                        str13 = "video/x-matroska";
                                    }
                                    nudVar.n = b4l.n(str13);
                                    nudVar.o = b4l.n(str10);
                                    nudVar.p = i11;
                                    nudVar.d = mmkVar6.c0;
                                    nudVar.e = i4111111111111111111112;
                                    nudVar.r = listSingletonList;
                                    nudVar.k = str7;
                                    nudVar.s = mmkVar6.n;
                                    mmkVar6.e0 = new a(nudVar);
                                    nmkVar = nmkVar;
                                    mmkVar6.d0 = nmkVar.q0.I(mmkVar6.d, mmkVar6.f);
                                    sparseArray2.put(mmkVar6.d, mmkVar6);
                                } else {
                                    i11 = i3;
                                }
                                str10 = str5;
                                boolean z111114 = mmkVar6.b0;
                                if (mmkVar6.a0) {
                                    i12 = 2;
                                } else {
                                    i12 = 0;
                                }
                                int i4111111111111111111116 = (z111114 ? 1 : 0) | i12;
                                nudVar = new nud();
                                if (b4l.i(str10)) {
                                    nudVar.I = mmkVar6.Q;
                                    nudVar.J = mmkVar6.S;
                                    nudVar.K = mmkVar6.T;
                                    nudVar.L = iD;
                                } else if (b4l.m(str10)) {
                                    if (mmkVar6.t == 0) {
                                        i20 = mmkVar6.r;
                                        i13 = -1;
                                        if (i20 == -1) {
                                            i20 = mmkVar6.o;
                                        }
                                        mmkVar6.r = i20;
                                        i21 = mmkVar6.s;
                                        if (i21 == -1) {
                                            i21 = mmkVar6.p;
                                        }
                                        mmkVar6.s = i21;
                                    } else {
                                        i13 = -1;
                                    }
                                    i14 = mmkVar6.r;
                                    if (i14 != i13) {
                                        f = -1.0f;
                                    } else {
                                        f = -1.0f;
                                    }
                                    if (i4 == -1) {
                                        if (i9 == -1) {
                                            i4 = mmkVar6.A;
                                            i5 = mmkVar6.B;
                                            i9 = mmkVar6.C;
                                        } else {
                                            i4 = mmkVar6.A;
                                            i5 = mmkVar6.B;
                                            i9 = mmkVar6.C;
                                        }
                                    }
                                    int i4111111111111111111117 = i9;
                                    int i4111111111111111111118 = i4;
                                    int i4111111111111111111119 = i5;
                                    if (i7 != -1) {
                                        i15 = i7;
                                    } else {
                                        i15 = 8;
                                    }
                                    if (i10 != -1) {
                                        i17 = i10;
                                    } else {
                                        i16 = mmkVar6.q;
                                        if (i16 != -1) {
                                            i17 = i16;
                                        } else {
                                            i17 = 8;
                                        }
                                    }
                                    if (mmkVar6.F != -1.0f) {
                                        bArr = null;
                                    } else {
                                        bArr = null;
                                    }
                                    xz4 xz4Var111112 = new xz4(i4111111111111111111118, i4111111111111111111117, i4111111111111111111119, bArr, i15, i17);
                                    str11 = mmkVar6.b;
                                    if (str11 == null) {
                                        iIntValue = -1;
                                    } else {
                                        iIntValue = -1;
                                    }
                                    if (mmkVar6.u == 0) {
                                        i18 = iIntValue;
                                    } else {
                                        i18 = iIntValue;
                                    }
                                    nudVar.v = mmkVar6.o;
                                    nudVar.w = mmkVar6.p;
                                    nudVar.D = f;
                                    nudVar.B = i18;
                                    nudVar.E = mmkVar6.y;
                                    nudVar.F = mmkVar6.z;
                                    nudVar.G = xz4Var111112;
                                } else if (!"application/x-subrip".equals(str10)) {
                                    throw ParserException.a("Unexpected MIME type.", null);
                                }
                                str12 = mmkVar6.b;
                                if (str12 != null) {
                                    nudVar.b = mmkVar6.b;
                                }
                                nudVar.a = Integer.toString(i41);
                                if (mmkVar6.a) {
                                    str13 = str15;
                                } else {
                                    str13 = "video/x-matroska";
                                }
                                nudVar.n = b4l.n(str13);
                                nudVar.o = b4l.n(str10);
                                nudVar.p = i11;
                                nudVar.d = mmkVar6.c0;
                                nudVar.e = i4111111111111111111116;
                                nudVar.r = listSingletonList;
                                nudVar.k = str7;
                                nudVar.s = mmkVar6.n;
                                mmkVar6.e0 = new a(nudVar);
                                nmkVar = nmkVar;
                                mmkVar6.d0 = nmkVar.q0.I(mmkVar6.d, mmkVar6.f);
                                sparseArray2.put(mmkVar6.d, mmkVar6);
                                break;
                            case 22:
                                i41 = i41;
                                str15 = "video/webm";
                                int i68 = mmkVar6.R;
                                String str19 = va20.a;
                                iD = va20.A(i68, ByteOrder.LITTLE_ENDIAN);
                                if (iD == 0) {
                                    sm30.I("MatroskaExtractor", "Unsupported floating point PCM bit depth: " + mmkVar6.R + ". Setting mimeType to audio/x-unknown");
                                    sparseArray2 = sparseArray2;
                                    str5 = "audio/x-unknown";
                                    iD = -1;
                                    i3 = -1;
                                    i7 = -1;
                                    i9 = -1;
                                    i4 = -1;
                                    i5 = -1;
                                    i10 = -1;
                                    str7 = null;
                                    listSingletonList = null;
                                    if (mmkVar6.P != null) {
                                        i11 = i3;
                                        i860VarA = i860.a(new lop(mmkVar6.P));
                                        if (i860VarA != null) {
                                            str10 = "video/dolby-vision";
                                            str7 = i860VarA.b;
                                        }
                                        boolean z111115 = mmkVar6.b0;
                                        if (mmkVar6.a0) {
                                            i12 = 2;
                                        } else {
                                            i12 = 0;
                                        }
                                        int i41111111111111111111110 = (z111115 ? 1 : 0) | i12;
                                        nudVar = new nud();
                                        if (b4l.i(str10)) {
                                            nudVar.I = mmkVar6.Q;
                                            nudVar.J = mmkVar6.S;
                                            nudVar.K = mmkVar6.T;
                                            nudVar.L = iD;
                                        } else if (b4l.m(str10)) {
                                            if (mmkVar6.t == 0) {
                                                i20 = mmkVar6.r;
                                                i13 = -1;
                                                if (i20 == -1) {
                                                    i20 = mmkVar6.o;
                                                }
                                                mmkVar6.r = i20;
                                                i21 = mmkVar6.s;
                                                if (i21 == -1) {
                                                    i21 = mmkVar6.p;
                                                }
                                                mmkVar6.s = i21;
                                            } else {
                                                i13 = -1;
                                            }
                                            i14 = mmkVar6.r;
                                            if (i14 != i13) {
                                                f = -1.0f;
                                            } else {
                                                f = -1.0f;
                                            }
                                            if (i4 == -1) {
                                                if (i9 == -1) {
                                                    i4 = mmkVar6.A;
                                                    i5 = mmkVar6.B;
                                                    i9 = mmkVar6.C;
                                                } else {
                                                    i4 = mmkVar6.A;
                                                    i5 = mmkVar6.B;
                                                    i9 = mmkVar6.C;
                                                }
                                            }
                                            int i41111111111111111111111 = i9;
                                            int i41111111111111111111112 = i4;
                                            int i41111111111111111111113 = i5;
                                            if (i7 != -1) {
                                                i15 = i7;
                                            } else {
                                                i15 = 8;
                                            }
                                            if (i10 != -1) {
                                                i17 = i10;
                                            } else {
                                                i16 = mmkVar6.q;
                                                if (i16 != -1) {
                                                    i17 = i16;
                                                } else {
                                                    i17 = 8;
                                                }
                                            }
                                            if (mmkVar6.F != -1.0f) {
                                                bArr = null;
                                            } else {
                                                bArr = null;
                                            }
                                            xz4 xz4Var111113 = new xz4(i41111111111111111111112, i41111111111111111111111, i41111111111111111111113, bArr, i15, i17);
                                            str11 = mmkVar6.b;
                                            if (str11 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (mmkVar6.u == 0) {
                                                i18 = iIntValue;
                                            } else {
                                                i18 = iIntValue;
                                            }
                                            nudVar.v = mmkVar6.o;
                                            nudVar.w = mmkVar6.p;
                                            nudVar.D = f;
                                            nudVar.B = i18;
                                            nudVar.E = mmkVar6.y;
                                            nudVar.F = mmkVar6.z;
                                            nudVar.G = xz4Var111113;
                                        } else if (!"application/x-subrip".equals(str10)) {
                                            throw ParserException.a("Unexpected MIME type.", null);
                                        }
                                        str12 = mmkVar6.b;
                                        if (str12 != null) {
                                            nudVar.b = mmkVar6.b;
                                        }
                                        nudVar.a = Integer.toString(i41);
                                        if (mmkVar6.a) {
                                            str13 = str15;
                                        } else {
                                            str13 = "video/x-matroska";
                                        }
                                        nudVar.n = b4l.n(str13);
                                        nudVar.o = b4l.n(str10);
                                        nudVar.p = i11;
                                        nudVar.d = mmkVar6.c0;
                                        nudVar.e = i41111111111111111111110;
                                        nudVar.r = listSingletonList;
                                        nudVar.k = str7;
                                        nudVar.s = mmkVar6.n;
                                        mmkVar6.e0 = new a(nudVar);
                                        nmkVar = nmkVar;
                                        mmkVar6.d0 = nmkVar.q0.I(mmkVar6.d, mmkVar6.f);
                                        sparseArray2.put(mmkVar6.d, mmkVar6);
                                    } else {
                                        i11 = i3;
                                    }
                                    str10 = str5;
                                    boolean z111116 = mmkVar6.b0;
                                    if (mmkVar6.a0) {
                                        i12 = 2;
                                    } else {
                                        i12 = 0;
                                    }
                                    int i41111111111111111111114 = (z111116 ? 1 : 0) | i12;
                                    nudVar = new nud();
                                    if (b4l.i(str10)) {
                                        nudVar.I = mmkVar6.Q;
                                        nudVar.J = mmkVar6.S;
                                        nudVar.K = mmkVar6.T;
                                        nudVar.L = iD;
                                    } else if (b4l.m(str10)) {
                                        if (mmkVar6.t == 0) {
                                            i20 = mmkVar6.r;
                                            i13 = -1;
                                            if (i20 == -1) {
                                                i20 = mmkVar6.o;
                                            }
                                            mmkVar6.r = i20;
                                            i21 = mmkVar6.s;
                                            if (i21 == -1) {
                                                i21 = mmkVar6.p;
                                            }
                                            mmkVar6.s = i21;
                                        } else {
                                            i13 = -1;
                                        }
                                        i14 = mmkVar6.r;
                                        if (i14 != i13) {
                                            f = -1.0f;
                                        } else {
                                            f = -1.0f;
                                        }
                                        if (i4 == -1) {
                                            if (i9 == -1) {
                                                i4 = mmkVar6.A;
                                                i5 = mmkVar6.B;
                                                i9 = mmkVar6.C;
                                            } else {
                                                i4 = mmkVar6.A;
                                                i5 = mmkVar6.B;
                                                i9 = mmkVar6.C;
                                            }
                                        }
                                        int i41111111111111111111115 = i9;
                                        int i41111111111111111111116 = i4;
                                        int i41111111111111111111117 = i5;
                                        if (i7 != -1) {
                                            i15 = i7;
                                        } else {
                                            i15 = 8;
                                        }
                                        if (i10 != -1) {
                                            i17 = i10;
                                        } else {
                                            i16 = mmkVar6.q;
                                            if (i16 != -1) {
                                                i17 = i16;
                                            } else {
                                                i17 = 8;
                                            }
                                        }
                                        if (mmkVar6.F != -1.0f) {
                                            bArr = null;
                                        } else {
                                            bArr = null;
                                        }
                                        xz4 xz4Var111114 = new xz4(i41111111111111111111116, i41111111111111111111115, i41111111111111111111117, bArr, i15, i17);
                                        str11 = mmkVar6.b;
                                        if (str11 == null) {
                                            iIntValue = -1;
                                        } else {
                                            iIntValue = -1;
                                        }
                                        if (mmkVar6.u == 0) {
                                            i18 = iIntValue;
                                        } else {
                                            i18 = iIntValue;
                                        }
                                        nudVar.v = mmkVar6.o;
                                        nudVar.w = mmkVar6.p;
                                        nudVar.D = f;
                                        nudVar.B = i18;
                                        nudVar.E = mmkVar6.y;
                                        nudVar.F = mmkVar6.z;
                                        nudVar.G = xz4Var111114;
                                    } else if (!"application/x-subrip".equals(str10)) {
                                        throw ParserException.a("Unexpected MIME type.", null);
                                    }
                                    str12 = mmkVar6.b;
                                    if (str12 != null) {
                                        nudVar.b = mmkVar6.b;
                                    }
                                    nudVar.a = Integer.toString(i41);
                                    if (mmkVar6.a) {
                                        str13 = str15;
                                    } else {
                                        str13 = "video/x-matroska";
                                    }
                                    nudVar.n = b4l.n(str13);
                                    nudVar.o = b4l.n(str10);
                                    nudVar.p = i11;
                                    nudVar.d = mmkVar6.c0;
                                    nudVar.e = i41111111111111111111114;
                                    nudVar.r = listSingletonList;
                                    nudVar.k = str7;
                                    nudVar.s = mmkVar6.n;
                                    mmkVar6.e0 = new a(nudVar);
                                    nmkVar = nmkVar;
                                    mmkVar6.d0 = nmkVar.q0.I(mmkVar6.d, mmkVar6.f);
                                    sparseArray2.put(mmkVar6.d, mmkVar6);
                                }
                                sparseArray2 = sparseArray2;
                                str5 = "audio/raw";
                                i3 = -1;
                                i7 = -1;
                                i9 = -1;
                                i4 = -1;
                                i5 = -1;
                                i10 = -1;
                                str7 = null;
                                listSingletonList = null;
                                if (mmkVar6.P != null) {
                                    i11 = i3;
                                    i860VarA = i860.a(new lop(mmkVar6.P));
                                    if (i860VarA != null) {
                                        str10 = "video/dolby-vision";
                                        str7 = i860VarA.b;
                                    }
                                    boolean z111117 = mmkVar6.b0;
                                    if (mmkVar6.a0) {
                                        i12 = 2;
                                    } else {
                                        i12 = 0;
                                    }
                                    int i41111111111111111111118 = (z111117 ? 1 : 0) | i12;
                                    nudVar = new nud();
                                    if (b4l.i(str10)) {
                                        nudVar.I = mmkVar6.Q;
                                        nudVar.J = mmkVar6.S;
                                        nudVar.K = mmkVar6.T;
                                        nudVar.L = iD;
                                    } else if (b4l.m(str10)) {
                                        if (mmkVar6.t == 0) {
                                            i20 = mmkVar6.r;
                                            i13 = -1;
                                            if (i20 == -1) {
                                                i20 = mmkVar6.o;
                                            }
                                            mmkVar6.r = i20;
                                            i21 = mmkVar6.s;
                                            if (i21 == -1) {
                                                i21 = mmkVar6.p;
                                            }
                                            mmkVar6.s = i21;
                                        } else {
                                            i13 = -1;
                                        }
                                        i14 = mmkVar6.r;
                                        if (i14 != i13) {
                                            f = -1.0f;
                                        } else {
                                            f = -1.0f;
                                        }
                                        if (i4 == -1) {
                                            if (i9 == -1) {
                                                i4 = mmkVar6.A;
                                                i5 = mmkVar6.B;
                                                i9 = mmkVar6.C;
                                            } else {
                                                i4 = mmkVar6.A;
                                                i5 = mmkVar6.B;
                                                i9 = mmkVar6.C;
                                            }
                                        }
                                        int i41111111111111111111119 = i9;
                                        int i411111111111111111111110 = i4;
                                        int i411111111111111111111111 = i5;
                                        if (i7 != -1) {
                                            i15 = i7;
                                        } else {
                                            i15 = 8;
                                        }
                                        if (i10 != -1) {
                                            i17 = i10;
                                        } else {
                                            i16 = mmkVar6.q;
                                            if (i16 != -1) {
                                                i17 = i16;
                                            } else {
                                                i17 = 8;
                                            }
                                        }
                                        if (mmkVar6.F != -1.0f) {
                                            bArr = null;
                                        } else {
                                            bArr = null;
                                        }
                                        xz4 xz4Var111115 = new xz4(i411111111111111111111110, i41111111111111111111119, i411111111111111111111111, bArr, i15, i17);
                                        str11 = mmkVar6.b;
                                        if (str11 == null) {
                                            iIntValue = -1;
                                        } else {
                                            iIntValue = -1;
                                        }
                                        if (mmkVar6.u == 0) {
                                            i18 = iIntValue;
                                        } else {
                                            i18 = iIntValue;
                                        }
                                        nudVar.v = mmkVar6.o;
                                        nudVar.w = mmkVar6.p;
                                        nudVar.D = f;
                                        nudVar.B = i18;
                                        nudVar.E = mmkVar6.y;
                                        nudVar.F = mmkVar6.z;
                                        nudVar.G = xz4Var111115;
                                    } else if (!"application/x-subrip".equals(str10)) {
                                        throw ParserException.a("Unexpected MIME type.", null);
                                    }
                                    str12 = mmkVar6.b;
                                    if (str12 != null) {
                                        nudVar.b = mmkVar6.b;
                                    }
                                    nudVar.a = Integer.toString(i41);
                                    if (mmkVar6.a) {
                                        str13 = str15;
                                    } else {
                                        str13 = "video/x-matroska";
                                    }
                                    nudVar.n = b4l.n(str13);
                                    nudVar.o = b4l.n(str10);
                                    nudVar.p = i11;
                                    nudVar.d = mmkVar6.c0;
                                    nudVar.e = i41111111111111111111118;
                                    nudVar.r = listSingletonList;
                                    nudVar.k = str7;
                                    nudVar.s = mmkVar6.n;
                                    mmkVar6.e0 = new a(nudVar);
                                    nmkVar = nmkVar;
                                    mmkVar6.d0 = nmkVar.q0.I(mmkVar6.d, mmkVar6.f);
                                    sparseArray2.put(mmkVar6.d, mmkVar6);
                                } else {
                                    i11 = i3;
                                }
                                str10 = str5;
                                boolean z111118 = mmkVar6.b0;
                                if (mmkVar6.a0) {
                                    i12 = 2;
                                } else {
                                    i12 = 0;
                                }
                                int i411111111111111111111112 = (z111118 ? 1 : 0) | i12;
                                nudVar = new nud();
                                if (b4l.i(str10)) {
                                    nudVar.I = mmkVar6.Q;
                                    nudVar.J = mmkVar6.S;
                                    nudVar.K = mmkVar6.T;
                                    nudVar.L = iD;
                                } else if (b4l.m(str10)) {
                                    if (mmkVar6.t == 0) {
                                        i20 = mmkVar6.r;
                                        i13 = -1;
                                        if (i20 == -1) {
                                            i20 = mmkVar6.o;
                                        }
                                        mmkVar6.r = i20;
                                        i21 = mmkVar6.s;
                                        if (i21 == -1) {
                                            i21 = mmkVar6.p;
                                        }
                                        mmkVar6.s = i21;
                                    } else {
                                        i13 = -1;
                                    }
                                    i14 = mmkVar6.r;
                                    if (i14 != i13) {
                                        f = -1.0f;
                                    } else {
                                        f = -1.0f;
                                    }
                                    if (i4 == -1) {
                                        if (i9 == -1) {
                                            i4 = mmkVar6.A;
                                            i5 = mmkVar6.B;
                                            i9 = mmkVar6.C;
                                        } else {
                                            i4 = mmkVar6.A;
                                            i5 = mmkVar6.B;
                                            i9 = mmkVar6.C;
                                        }
                                    }
                                    int i411111111111111111111113 = i9;
                                    int i411111111111111111111114 = i4;
                                    int i411111111111111111111115 = i5;
                                    if (i7 != -1) {
                                        i15 = i7;
                                    } else {
                                        i15 = 8;
                                    }
                                    if (i10 != -1) {
                                        i17 = i10;
                                    } else {
                                        i16 = mmkVar6.q;
                                        if (i16 != -1) {
                                            i17 = i16;
                                        } else {
                                            i17 = 8;
                                        }
                                    }
                                    if (mmkVar6.F != -1.0f) {
                                        bArr = null;
                                    } else {
                                        bArr = null;
                                    }
                                    xz4 xz4Var111116 = new xz4(i411111111111111111111114, i411111111111111111111113, i411111111111111111111115, bArr, i15, i17);
                                    str11 = mmkVar6.b;
                                    if (str11 == null) {
                                        iIntValue = -1;
                                    } else {
                                        iIntValue = -1;
                                    }
                                    if (mmkVar6.u == 0) {
                                        i18 = iIntValue;
                                    } else {
                                        i18 = iIntValue;
                                    }
                                    nudVar.v = mmkVar6.o;
                                    nudVar.w = mmkVar6.p;
                                    nudVar.D = f;
                                    nudVar.B = i18;
                                    nudVar.E = mmkVar6.y;
                                    nudVar.F = mmkVar6.z;
                                    nudVar.G = xz4Var111116;
                                } else if (!"application/x-subrip".equals(str10)) {
                                    throw ParserException.a("Unexpected MIME type.", null);
                                }
                                str12 = mmkVar6.b;
                                if (str12 != null) {
                                    nudVar.b = mmkVar6.b;
                                }
                                nudVar.a = Integer.toString(i41);
                                if (mmkVar6.a) {
                                    str13 = str15;
                                } else {
                                    str13 = "video/x-matroska";
                                }
                                nudVar.n = b4l.n(str13);
                                nudVar.o = b4l.n(str10);
                                nudVar.p = i11;
                                nudVar.d = mmkVar6.c0;
                                nudVar.e = i411111111111111111111112;
                                nudVar.r = listSingletonList;
                                nudVar.k = str7;
                                nudVar.s = mmkVar6.n;
                                mmkVar6.e0 = new a(nudVar);
                                nmkVar = nmkVar;
                                mmkVar6.d0 = nmkVar.q0.I(mmkVar6.d, mmkVar6.f);
                                sparseArray2.put(mmkVar6.d, mmkVar6);
                                break;
                            case 23:
                                i41 = i41;
                                str15 = "video/webm";
                                iD = va20.D(mmkVar6.R, ByteOrder.BIG_ENDIAN);
                                if (iD == 0) {
                                    sm30.I("MatroskaExtractor", "Unsupported big endian PCM bit depth: " + mmkVar6.R + ". Setting mimeType to audio/x-unknown");
                                    sparseArray2 = sparseArray2;
                                    str5 = "audio/x-unknown";
                                    iD = -1;
                                    i3 = -1;
                                    i7 = -1;
                                    i9 = -1;
                                    i4 = -1;
                                    i5 = -1;
                                    i10 = -1;
                                    str7 = null;
                                    listSingletonList = null;
                                    if (mmkVar6.P != null) {
                                        i11 = i3;
                                        i860VarA = i860.a(new lop(mmkVar6.P));
                                        if (i860VarA != null) {
                                            str10 = "video/dolby-vision";
                                            str7 = i860VarA.b;
                                        }
                                        boolean z111119 = mmkVar6.b0;
                                        if (mmkVar6.a0) {
                                            i12 = 2;
                                        } else {
                                            i12 = 0;
                                        }
                                        int i411111111111111111111116 = (z111119 ? 1 : 0) | i12;
                                        nudVar = new nud();
                                        if (b4l.i(str10)) {
                                            nudVar.I = mmkVar6.Q;
                                            nudVar.J = mmkVar6.S;
                                            nudVar.K = mmkVar6.T;
                                            nudVar.L = iD;
                                        } else if (b4l.m(str10)) {
                                            if (mmkVar6.t == 0) {
                                                i20 = mmkVar6.r;
                                                i13 = -1;
                                                if (i20 == -1) {
                                                    i20 = mmkVar6.o;
                                                }
                                                mmkVar6.r = i20;
                                                i21 = mmkVar6.s;
                                                if (i21 == -1) {
                                                    i21 = mmkVar6.p;
                                                }
                                                mmkVar6.s = i21;
                                            } else {
                                                i13 = -1;
                                            }
                                            i14 = mmkVar6.r;
                                            if (i14 != i13) {
                                                f = -1.0f;
                                            } else {
                                                f = -1.0f;
                                            }
                                            if (i4 == -1) {
                                                if (i9 == -1) {
                                                    i4 = mmkVar6.A;
                                                    i5 = mmkVar6.B;
                                                    i9 = mmkVar6.C;
                                                } else {
                                                    i4 = mmkVar6.A;
                                                    i5 = mmkVar6.B;
                                                    i9 = mmkVar6.C;
                                                }
                                            }
                                            int i411111111111111111111117 = i9;
                                            int i411111111111111111111118 = i4;
                                            int i411111111111111111111119 = i5;
                                            if (i7 != -1) {
                                                i15 = i7;
                                            } else {
                                                i15 = 8;
                                            }
                                            if (i10 != -1) {
                                                i17 = i10;
                                            } else {
                                                i16 = mmkVar6.q;
                                                if (i16 != -1) {
                                                    i17 = i16;
                                                } else {
                                                    i17 = 8;
                                                }
                                            }
                                            if (mmkVar6.F != -1.0f) {
                                                bArr = null;
                                            } else {
                                                bArr = null;
                                            }
                                            xz4 xz4Var111117 = new xz4(i411111111111111111111118, i411111111111111111111117, i411111111111111111111119, bArr, i15, i17);
                                            str11 = mmkVar6.b;
                                            if (str11 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (mmkVar6.u == 0) {
                                                i18 = iIntValue;
                                            } else {
                                                i18 = iIntValue;
                                            }
                                            nudVar.v = mmkVar6.o;
                                            nudVar.w = mmkVar6.p;
                                            nudVar.D = f;
                                            nudVar.B = i18;
                                            nudVar.E = mmkVar6.y;
                                            nudVar.F = mmkVar6.z;
                                            nudVar.G = xz4Var111117;
                                        } else if (!"application/x-subrip".equals(str10)) {
                                            throw ParserException.a("Unexpected MIME type.", null);
                                        }
                                        str12 = mmkVar6.b;
                                        if (str12 != null) {
                                            nudVar.b = mmkVar6.b;
                                        }
                                        nudVar.a = Integer.toString(i41);
                                        if (mmkVar6.a) {
                                            str13 = str15;
                                        } else {
                                            str13 = "video/x-matroska";
                                        }
                                        nudVar.n = b4l.n(str13);
                                        nudVar.o = b4l.n(str10);
                                        nudVar.p = i11;
                                        nudVar.d = mmkVar6.c0;
                                        nudVar.e = i411111111111111111111116;
                                        nudVar.r = listSingletonList;
                                        nudVar.k = str7;
                                        nudVar.s = mmkVar6.n;
                                        mmkVar6.e0 = new a(nudVar);
                                        nmkVar = nmkVar;
                                        mmkVar6.d0 = nmkVar.q0.I(mmkVar6.d, mmkVar6.f);
                                        sparseArray2.put(mmkVar6.d, mmkVar6);
                                    } else {
                                        i11 = i3;
                                    }
                                    str10 = str5;
                                    boolean z1111110 = mmkVar6.b0;
                                    if (mmkVar6.a0) {
                                        i12 = 2;
                                    } else {
                                        i12 = 0;
                                    }
                                    int i4111111111111111111111110 = (z1111110 ? 1 : 0) | i12;
                                    nudVar = new nud();
                                    if (b4l.i(str10)) {
                                        nudVar.I = mmkVar6.Q;
                                        nudVar.J = mmkVar6.S;
                                        nudVar.K = mmkVar6.T;
                                        nudVar.L = iD;
                                    } else if (b4l.m(str10)) {
                                        if (mmkVar6.t == 0) {
                                            i20 = mmkVar6.r;
                                            i13 = -1;
                                            if (i20 == -1) {
                                                i20 = mmkVar6.o;
                                            }
                                            mmkVar6.r = i20;
                                            i21 = mmkVar6.s;
                                            if (i21 == -1) {
                                                i21 = mmkVar6.p;
                                            }
                                            mmkVar6.s = i21;
                                        } else {
                                            i13 = -1;
                                        }
                                        i14 = mmkVar6.r;
                                        if (i14 != i13) {
                                            f = -1.0f;
                                        } else {
                                            f = -1.0f;
                                        }
                                        if (i4 == -1) {
                                            if (i9 == -1) {
                                                i4 = mmkVar6.A;
                                                i5 = mmkVar6.B;
                                                i9 = mmkVar6.C;
                                            } else {
                                                i4 = mmkVar6.A;
                                                i5 = mmkVar6.B;
                                                i9 = mmkVar6.C;
                                            }
                                        }
                                        int i4111111111111111111111111 = i9;
                                        int i4111111111111111111111112 = i4;
                                        int i4111111111111111111111113 = i5;
                                        if (i7 != -1) {
                                            i15 = i7;
                                        } else {
                                            i15 = 8;
                                        }
                                        if (i10 != -1) {
                                            i17 = i10;
                                        } else {
                                            i16 = mmkVar6.q;
                                            if (i16 != -1) {
                                                i17 = i16;
                                            } else {
                                                i17 = 8;
                                            }
                                        }
                                        if (mmkVar6.F != -1.0f) {
                                            bArr = null;
                                        } else {
                                            bArr = null;
                                        }
                                        xz4 xz4Var111118 = new xz4(i4111111111111111111111112, i4111111111111111111111111, i4111111111111111111111113, bArr, i15, i17);
                                        str11 = mmkVar6.b;
                                        if (str11 == null) {
                                            iIntValue = -1;
                                        } else {
                                            iIntValue = -1;
                                        }
                                        if (mmkVar6.u == 0) {
                                            i18 = iIntValue;
                                        } else {
                                            i18 = iIntValue;
                                        }
                                        nudVar.v = mmkVar6.o;
                                        nudVar.w = mmkVar6.p;
                                        nudVar.D = f;
                                        nudVar.B = i18;
                                        nudVar.E = mmkVar6.y;
                                        nudVar.F = mmkVar6.z;
                                        nudVar.G = xz4Var111118;
                                    } else if (!"application/x-subrip".equals(str10)) {
                                        throw ParserException.a("Unexpected MIME type.", null);
                                    }
                                    str12 = mmkVar6.b;
                                    if (str12 != null) {
                                        nudVar.b = mmkVar6.b;
                                    }
                                    nudVar.a = Integer.toString(i41);
                                    if (mmkVar6.a) {
                                        str13 = str15;
                                    } else {
                                        str13 = "video/x-matroska";
                                    }
                                    nudVar.n = b4l.n(str13);
                                    nudVar.o = b4l.n(str10);
                                    nudVar.p = i11;
                                    nudVar.d = mmkVar6.c0;
                                    nudVar.e = i4111111111111111111111110;
                                    nudVar.r = listSingletonList;
                                    nudVar.k = str7;
                                    nudVar.s = mmkVar6.n;
                                    mmkVar6.e0 = new a(nudVar);
                                    nmkVar = nmkVar;
                                    mmkVar6.d0 = nmkVar.q0.I(mmkVar6.d, mmkVar6.f);
                                    sparseArray2.put(mmkVar6.d, mmkVar6);
                                }
                                sparseArray2 = sparseArray2;
                                str5 = "audio/raw";
                                i3 = -1;
                                i7 = -1;
                                i9 = -1;
                                i4 = -1;
                                i5 = -1;
                                i10 = -1;
                                str7 = null;
                                listSingletonList = null;
                                if (mmkVar6.P != null) {
                                    i11 = i3;
                                    i860VarA = i860.a(new lop(mmkVar6.P));
                                    if (i860VarA != null) {
                                        str10 = "video/dolby-vision";
                                        str7 = i860VarA.b;
                                    }
                                    boolean z1111111 = mmkVar6.b0;
                                    if (mmkVar6.a0) {
                                        i12 = 2;
                                    } else {
                                        i12 = 0;
                                    }
                                    int i4111111111111111111111114 = (z1111111 ? 1 : 0) | i12;
                                    nudVar = new nud();
                                    if (b4l.i(str10)) {
                                        nudVar.I = mmkVar6.Q;
                                        nudVar.J = mmkVar6.S;
                                        nudVar.K = mmkVar6.T;
                                        nudVar.L = iD;
                                    } else if (b4l.m(str10)) {
                                        if (mmkVar6.t == 0) {
                                            i20 = mmkVar6.r;
                                            i13 = -1;
                                            if (i20 == -1) {
                                                i20 = mmkVar6.o;
                                            }
                                            mmkVar6.r = i20;
                                            i21 = mmkVar6.s;
                                            if (i21 == -1) {
                                                i21 = mmkVar6.p;
                                            }
                                            mmkVar6.s = i21;
                                        } else {
                                            i13 = -1;
                                        }
                                        i14 = mmkVar6.r;
                                        if (i14 != i13) {
                                            f = -1.0f;
                                        } else {
                                            f = -1.0f;
                                        }
                                        if (i4 == -1) {
                                            if (i9 == -1) {
                                                i4 = mmkVar6.A;
                                                i5 = mmkVar6.B;
                                                i9 = mmkVar6.C;
                                            } else {
                                                i4 = mmkVar6.A;
                                                i5 = mmkVar6.B;
                                                i9 = mmkVar6.C;
                                            }
                                        }
                                        int i4111111111111111111111115 = i9;
                                        int i4111111111111111111111116 = i4;
                                        int i4111111111111111111111117 = i5;
                                        if (i7 != -1) {
                                            i15 = i7;
                                        } else {
                                            i15 = 8;
                                        }
                                        if (i10 != -1) {
                                            i17 = i10;
                                        } else {
                                            i16 = mmkVar6.q;
                                            if (i16 != -1) {
                                                i17 = i16;
                                            } else {
                                                i17 = 8;
                                            }
                                        }
                                        if (mmkVar6.F != -1.0f) {
                                            bArr = null;
                                        } else {
                                            bArr = null;
                                        }
                                        xz4 xz4Var111119 = new xz4(i4111111111111111111111116, i4111111111111111111111115, i4111111111111111111111117, bArr, i15, i17);
                                        str11 = mmkVar6.b;
                                        if (str11 == null) {
                                            iIntValue = -1;
                                        } else {
                                            iIntValue = -1;
                                        }
                                        if (mmkVar6.u == 0) {
                                            i18 = iIntValue;
                                        } else {
                                            i18 = iIntValue;
                                        }
                                        nudVar.v = mmkVar6.o;
                                        nudVar.w = mmkVar6.p;
                                        nudVar.D = f;
                                        nudVar.B = i18;
                                        nudVar.E = mmkVar6.y;
                                        nudVar.F = mmkVar6.z;
                                        nudVar.G = xz4Var111119;
                                    } else if (!"application/x-subrip".equals(str10)) {
                                        throw ParserException.a("Unexpected MIME type.", null);
                                    }
                                    str12 = mmkVar6.b;
                                    if (str12 != null) {
                                        nudVar.b = mmkVar6.b;
                                    }
                                    nudVar.a = Integer.toString(i41);
                                    if (mmkVar6.a) {
                                        str13 = str15;
                                    } else {
                                        str13 = "video/x-matroska";
                                    }
                                    nudVar.n = b4l.n(str13);
                                    nudVar.o = b4l.n(str10);
                                    nudVar.p = i11;
                                    nudVar.d = mmkVar6.c0;
                                    nudVar.e = i4111111111111111111111114;
                                    nudVar.r = listSingletonList;
                                    nudVar.k = str7;
                                    nudVar.s = mmkVar6.n;
                                    mmkVar6.e0 = new a(nudVar);
                                    nmkVar = nmkVar;
                                    mmkVar6.d0 = nmkVar.q0.I(mmkVar6.d, mmkVar6.f);
                                    sparseArray2.put(mmkVar6.d, mmkVar6);
                                } else {
                                    i11 = i3;
                                }
                                str10 = str5;
                                boolean z1111112 = mmkVar6.b0;
                                if (mmkVar6.a0) {
                                    i12 = 2;
                                } else {
                                    i12 = 0;
                                }
                                int i4111111111111111111111118 = (z1111112 ? 1 : 0) | i12;
                                nudVar = new nud();
                                if (b4l.i(str10)) {
                                    nudVar.I = mmkVar6.Q;
                                    nudVar.J = mmkVar6.S;
                                    nudVar.K = mmkVar6.T;
                                    nudVar.L = iD;
                                } else if (b4l.m(str10)) {
                                    if (mmkVar6.t == 0) {
                                        i20 = mmkVar6.r;
                                        i13 = -1;
                                        if (i20 == -1) {
                                            i20 = mmkVar6.o;
                                        }
                                        mmkVar6.r = i20;
                                        i21 = mmkVar6.s;
                                        if (i21 == -1) {
                                            i21 = mmkVar6.p;
                                        }
                                        mmkVar6.s = i21;
                                    } else {
                                        i13 = -1;
                                    }
                                    i14 = mmkVar6.r;
                                    if (i14 != i13) {
                                        f = -1.0f;
                                    } else {
                                        f = -1.0f;
                                    }
                                    if (i4 == -1) {
                                        if (i9 == -1) {
                                            i4 = mmkVar6.A;
                                            i5 = mmkVar6.B;
                                            i9 = mmkVar6.C;
                                        } else {
                                            i4 = mmkVar6.A;
                                            i5 = mmkVar6.B;
                                            i9 = mmkVar6.C;
                                        }
                                    }
                                    int i4111111111111111111111119 = i9;
                                    int i41111111111111111111111110 = i4;
                                    int i41111111111111111111111111 = i5;
                                    if (i7 != -1) {
                                        i15 = i7;
                                    } else {
                                        i15 = 8;
                                    }
                                    if (i10 != -1) {
                                        i17 = i10;
                                    } else {
                                        i16 = mmkVar6.q;
                                        if (i16 != -1) {
                                            i17 = i16;
                                        } else {
                                            i17 = 8;
                                        }
                                    }
                                    if (mmkVar6.F != -1.0f) {
                                        bArr = null;
                                    } else {
                                        bArr = null;
                                    }
                                    xz4 xz4Var1111110 = new xz4(i41111111111111111111111110, i4111111111111111111111119, i41111111111111111111111111, bArr, i15, i17);
                                    str11 = mmkVar6.b;
                                    if (str11 == null) {
                                        iIntValue = -1;
                                    } else {
                                        iIntValue = -1;
                                    }
                                    if (mmkVar6.u == 0) {
                                        i18 = iIntValue;
                                    } else {
                                        i18 = iIntValue;
                                    }
                                    nudVar.v = mmkVar6.o;
                                    nudVar.w = mmkVar6.p;
                                    nudVar.D = f;
                                    nudVar.B = i18;
                                    nudVar.E = mmkVar6.y;
                                    nudVar.F = mmkVar6.z;
                                    nudVar.G = xz4Var1111110;
                                } else if (!"application/x-subrip".equals(str10)) {
                                    throw ParserException.a("Unexpected MIME type.", null);
                                }
                                str12 = mmkVar6.b;
                                if (str12 != null) {
                                    nudVar.b = mmkVar6.b;
                                }
                                nudVar.a = Integer.toString(i41);
                                if (mmkVar6.a) {
                                    str13 = str15;
                                } else {
                                    str13 = "video/x-matroska";
                                }
                                nudVar.n = b4l.n(str13);
                                nudVar.o = b4l.n(str10);
                                nudVar.p = i11;
                                nudVar.d = mmkVar6.c0;
                                nudVar.e = i4111111111111111111111118;
                                nudVar.r = listSingletonList;
                                nudVar.k = str7;
                                nudVar.s = mmkVar6.n;
                                mmkVar6.e0 = new a(nudVar);
                                nmkVar = nmkVar;
                                mmkVar6.d0 = nmkVar.q0.I(mmkVar6.d, mmkVar6.f);
                                sparseArray2.put(mmkVar6.d, mmkVar6);
                                break;
                            case 24:
                                i41 = i41;
                                str15 = "video/webm";
                                int i69 = mmkVar6.R;
                                String str20 = va20.a;
                                iD = va20.D(i69, ByteOrder.LITTLE_ENDIAN);
                                if (iD == 0) {
                                    sm30.I("MatroskaExtractor", "Unsupported little endian PCM bit depth: " + mmkVar6.R + ". Setting mimeType to audio/x-unknown");
                                    sparseArray2 = sparseArray2;
                                    str5 = "audio/x-unknown";
                                    iD = -1;
                                    i3 = -1;
                                    i7 = -1;
                                    i9 = -1;
                                    i4 = -1;
                                    i5 = -1;
                                    i10 = -1;
                                    str7 = null;
                                    listSingletonList = null;
                                    if (mmkVar6.P != null) {
                                        i11 = i3;
                                        i860VarA = i860.a(new lop(mmkVar6.P));
                                        if (i860VarA != null) {
                                            str10 = "video/dolby-vision";
                                            str7 = i860VarA.b;
                                        }
                                        boolean z1111113 = mmkVar6.b0;
                                        if (mmkVar6.a0) {
                                            i12 = 2;
                                        } else {
                                            i12 = 0;
                                        }
                                        int i41111111111111111111111112 = (z1111113 ? 1 : 0) | i12;
                                        nudVar = new nud();
                                        if (b4l.i(str10)) {
                                            nudVar.I = mmkVar6.Q;
                                            nudVar.J = mmkVar6.S;
                                            nudVar.K = mmkVar6.T;
                                            nudVar.L = iD;
                                        } else if (b4l.m(str10)) {
                                            if (mmkVar6.t == 0) {
                                                i20 = mmkVar6.r;
                                                i13 = -1;
                                                if (i20 == -1) {
                                                    i20 = mmkVar6.o;
                                                }
                                                mmkVar6.r = i20;
                                                i21 = mmkVar6.s;
                                                if (i21 == -1) {
                                                    i21 = mmkVar6.p;
                                                }
                                                mmkVar6.s = i21;
                                            } else {
                                                i13 = -1;
                                            }
                                            i14 = mmkVar6.r;
                                            if (i14 != i13) {
                                                f = -1.0f;
                                            } else {
                                                f = -1.0f;
                                            }
                                            if (i4 == -1) {
                                                if (i9 == -1) {
                                                    i4 = mmkVar6.A;
                                                    i5 = mmkVar6.B;
                                                    i9 = mmkVar6.C;
                                                } else {
                                                    i4 = mmkVar6.A;
                                                    i5 = mmkVar6.B;
                                                    i9 = mmkVar6.C;
                                                }
                                            }
                                            int i41111111111111111111111113 = i9;
                                            int i41111111111111111111111114 = i4;
                                            int i41111111111111111111111115 = i5;
                                            if (i7 != -1) {
                                                i15 = i7;
                                            } else {
                                                i15 = 8;
                                            }
                                            if (i10 != -1) {
                                                i17 = i10;
                                            } else {
                                                i16 = mmkVar6.q;
                                                if (i16 != -1) {
                                                    i17 = i16;
                                                } else {
                                                    i17 = 8;
                                                }
                                            }
                                            if (mmkVar6.F != -1.0f) {
                                                bArr = null;
                                            } else {
                                                bArr = null;
                                            }
                                            xz4 xz4Var1111111 = new xz4(i41111111111111111111111114, i41111111111111111111111113, i41111111111111111111111115, bArr, i15, i17);
                                            str11 = mmkVar6.b;
                                            if (str11 == null) {
                                                iIntValue = -1;
                                            } else {
                                                iIntValue = -1;
                                            }
                                            if (mmkVar6.u == 0) {
                                                i18 = iIntValue;
                                            } else {
                                                i18 = iIntValue;
                                            }
                                            nudVar.v = mmkVar6.o;
                                            nudVar.w = mmkVar6.p;
                                            nudVar.D = f;
                                            nudVar.B = i18;
                                            nudVar.E = mmkVar6.y;
                                            nudVar.F = mmkVar6.z;
                                            nudVar.G = xz4Var1111111;
                                        } else if (!"application/x-subrip".equals(str10)) {
                                            throw ParserException.a("Unexpected MIME type.", null);
                                        }
                                        str12 = mmkVar6.b;
                                        if (str12 != null) {
                                            nudVar.b = mmkVar6.b;
                                        }
                                        nudVar.a = Integer.toString(i41);
                                        if (mmkVar6.a) {
                                            str13 = str15;
                                        } else {
                                            str13 = "video/x-matroska";
                                        }
                                        nudVar.n = b4l.n(str13);
                                        nudVar.o = b4l.n(str10);
                                        nudVar.p = i11;
                                        nudVar.d = mmkVar6.c0;
                                        nudVar.e = i41111111111111111111111112;
                                        nudVar.r = listSingletonList;
                                        nudVar.k = str7;
                                        nudVar.s = mmkVar6.n;
                                        mmkVar6.e0 = new a(nudVar);
                                        nmkVar = nmkVar;
                                        mmkVar6.d0 = nmkVar.q0.I(mmkVar6.d, mmkVar6.f);
                                        sparseArray2.put(mmkVar6.d, mmkVar6);
                                    } else {
                                        i11 = i3;
                                    }
                                    str10 = str5;
                                    boolean z1111114 = mmkVar6.b0;
                                    if (mmkVar6.a0) {
                                        i12 = 2;
                                    } else {
                                        i12 = 0;
                                    }
                                    int i41111111111111111111111116 = (z1111114 ? 1 : 0) | i12;
                                    nudVar = new nud();
                                    if (b4l.i(str10)) {
                                        nudVar.I = mmkVar6.Q;
                                        nudVar.J = mmkVar6.S;
                                        nudVar.K = mmkVar6.T;
                                        nudVar.L = iD;
                                    } else if (b4l.m(str10)) {
                                        if (mmkVar6.t == 0) {
                                            i20 = mmkVar6.r;
                                            i13 = -1;
                                            if (i20 == -1) {
                                                i20 = mmkVar6.o;
                                            }
                                            mmkVar6.r = i20;
                                            i21 = mmkVar6.s;
                                            if (i21 == -1) {
                                                i21 = mmkVar6.p;
                                            }
                                            mmkVar6.s = i21;
                                        } else {
                                            i13 = -1;
                                        }
                                        i14 = mmkVar6.r;
                                        if (i14 != i13) {
                                            f = -1.0f;
                                        } else {
                                            f = -1.0f;
                                        }
                                        if (i4 == -1) {
                                            if (i9 == -1) {
                                                i4 = mmkVar6.A;
                                                i5 = mmkVar6.B;
                                                i9 = mmkVar6.C;
                                            } else {
                                                i4 = mmkVar6.A;
                                                i5 = mmkVar6.B;
                                                i9 = mmkVar6.C;
                                            }
                                        }
                                        int i41111111111111111111111117 = i9;
                                        int i41111111111111111111111118 = i4;
                                        int i41111111111111111111111119 = i5;
                                        if (i7 != -1) {
                                            i15 = i7;
                                        } else {
                                            i15 = 8;
                                        }
                                        if (i10 != -1) {
                                            i17 = i10;
                                        } else {
                                            i16 = mmkVar6.q;
                                            if (i16 != -1) {
                                                i17 = i16;
                                            } else {
                                                i17 = 8;
                                            }
                                        }
                                        if (mmkVar6.F != -1.0f) {
                                            bArr = null;
                                        } else {
                                            bArr = null;
                                        }
                                        xz4 xz4Var1111112 = new xz4(i41111111111111111111111118, i41111111111111111111111117, i41111111111111111111111119, bArr, i15, i17);
                                        str11 = mmkVar6.b;
                                        if (str11 == null) {
                                            iIntValue = -1;
                                        } else {
                                            iIntValue = -1;
                                        }
                                        if (mmkVar6.u == 0) {
                                            i18 = iIntValue;
                                        } else {
                                            i18 = iIntValue;
                                        }
                                        nudVar.v = mmkVar6.o;
                                        nudVar.w = mmkVar6.p;
                                        nudVar.D = f;
                                        nudVar.B = i18;
                                        nudVar.E = mmkVar6.y;
                                        nudVar.F = mmkVar6.z;
                                        nudVar.G = xz4Var1111112;
                                    } else if (!"application/x-subrip".equals(str10)) {
                                        throw ParserException.a("Unexpected MIME type.", null);
                                    }
                                    str12 = mmkVar6.b;
                                    if (str12 != null) {
                                        nudVar.b = mmkVar6.b;
                                    }
                                    nudVar.a = Integer.toString(i41);
                                    if (mmkVar6.a) {
                                        str13 = str15;
                                    } else {
                                        str13 = "video/x-matroska";
                                    }
                                    nudVar.n = b4l.n(str13);
                                    nudVar.o = b4l.n(str10);
                                    nudVar.p = i11;
                                    nudVar.d = mmkVar6.c0;
                                    nudVar.e = i41111111111111111111111116;
                                    nudVar.r = listSingletonList;
                                    nudVar.k = str7;
                                    nudVar.s = mmkVar6.n;
                                    mmkVar6.e0 = new a(nudVar);
                                    nmkVar = nmkVar;
                                    mmkVar6.d0 = nmkVar.q0.I(mmkVar6.d, mmkVar6.f);
                                    sparseArray2.put(mmkVar6.d, mmkVar6);
                                }
                                sparseArray2 = sparseArray2;
                                str5 = "audio/raw";
                                i3 = -1;
                                i7 = -1;
                                i9 = -1;
                                i4 = -1;
                                i5 = -1;
                                i10 = -1;
                                str7 = null;
                                listSingletonList = null;
                                if (mmkVar6.P != null) {
                                    i11 = i3;
                                    i860VarA = i860.a(new lop(mmkVar6.P));
                                    if (i860VarA != null) {
                                        str10 = "video/dolby-vision";
                                        str7 = i860VarA.b;
                                    }
                                    boolean z1111115 = mmkVar6.b0;
                                    if (mmkVar6.a0) {
                                        i12 = 2;
                                    } else {
                                        i12 = 0;
                                    }
                                    int i411111111111111111111111110 = (z1111115 ? 1 : 0) | i12;
                                    nudVar = new nud();
                                    if (b4l.i(str10)) {
                                        nudVar.I = mmkVar6.Q;
                                        nudVar.J = mmkVar6.S;
                                        nudVar.K = mmkVar6.T;
                                        nudVar.L = iD;
                                    } else if (b4l.m(str10)) {
                                        if (mmkVar6.t == 0) {
                                            i20 = mmkVar6.r;
                                            i13 = -1;
                                            if (i20 == -1) {
                                                i20 = mmkVar6.o;
                                            }
                                            mmkVar6.r = i20;
                                            i21 = mmkVar6.s;
                                            if (i21 == -1) {
                                                i21 = mmkVar6.p;
                                            }
                                            mmkVar6.s = i21;
                                        } else {
                                            i13 = -1;
                                        }
                                        i14 = mmkVar6.r;
                                        if (i14 != i13) {
                                            f = -1.0f;
                                        } else {
                                            f = -1.0f;
                                        }
                                        if (i4 == -1) {
                                            if (i9 == -1) {
                                                i4 = mmkVar6.A;
                                                i5 = mmkVar6.B;
                                                i9 = mmkVar6.C;
                                            } else {
                                                i4 = mmkVar6.A;
                                                i5 = mmkVar6.B;
                                                i9 = mmkVar6.C;
                                            }
                                        }
                                        int i411111111111111111111111111 = i9;
                                        int i411111111111111111111111112 = i4;
                                        int i411111111111111111111111113 = i5;
                                        if (i7 != -1) {
                                            i15 = i7;
                                        } else {
                                            i15 = 8;
                                        }
                                        if (i10 != -1) {
                                            i17 = i10;
                                        } else {
                                            i16 = mmkVar6.q;
                                            if (i16 != -1) {
                                                i17 = i16;
                                            } else {
                                                i17 = 8;
                                            }
                                        }
                                        if (mmkVar6.F != -1.0f) {
                                            bArr = null;
                                        } else {
                                            bArr = null;
                                        }
                                        xz4 xz4Var1111113 = new xz4(i411111111111111111111111112, i411111111111111111111111111, i411111111111111111111111113, bArr, i15, i17);
                                        str11 = mmkVar6.b;
                                        if (str11 == null) {
                                            iIntValue = -1;
                                        } else {
                                            iIntValue = -1;
                                        }
                                        if (mmkVar6.u == 0) {
                                            i18 = iIntValue;
                                        } else {
                                            i18 = iIntValue;
                                        }
                                        nudVar.v = mmkVar6.o;
                                        nudVar.w = mmkVar6.p;
                                        nudVar.D = f;
                                        nudVar.B = i18;
                                        nudVar.E = mmkVar6.y;
                                        nudVar.F = mmkVar6.z;
                                        nudVar.G = xz4Var1111113;
                                    } else if (!"application/x-subrip".equals(str10)) {
                                        throw ParserException.a("Unexpected MIME type.", null);
                                    }
                                    str12 = mmkVar6.b;
                                    if (str12 != null) {
                                        nudVar.b = mmkVar6.b;
                                    }
                                    nudVar.a = Integer.toString(i41);
                                    if (mmkVar6.a) {
                                        str13 = str15;
                                    } else {
                                        str13 = "video/x-matroska";
                                    }
                                    nudVar.n = b4l.n(str13);
                                    nudVar.o = b4l.n(str10);
                                    nudVar.p = i11;
                                    nudVar.d = mmkVar6.c0;
                                    nudVar.e = i411111111111111111111111110;
                                    nudVar.r = listSingletonList;
                                    nudVar.k = str7;
                                    nudVar.s = mmkVar6.n;
                                    mmkVar6.e0 = new a(nudVar);
                                    nmkVar = nmkVar;
                                    mmkVar6.d0 = nmkVar.q0.I(mmkVar6.d, mmkVar6.f);
                                    sparseArray2.put(mmkVar6.d, mmkVar6);
                                } else {
                                    i11 = i3;
                                }
                                str10 = str5;
                                boolean z1111116 = mmkVar6.b0;
                                if (mmkVar6.a0) {
                                    i12 = 2;
                                } else {
                                    i12 = 0;
                                }
                                int i411111111111111111111111114 = (z1111116 ? 1 : 0) | i12;
                                nudVar = new nud();
                                if (b4l.i(str10)) {
                                    nudVar.I = mmkVar6.Q;
                                    nudVar.J = mmkVar6.S;
                                    nudVar.K = mmkVar6.T;
                                    nudVar.L = iD;
                                } else if (b4l.m(str10)) {
                                    if (mmkVar6.t == 0) {
                                        i20 = mmkVar6.r;
                                        i13 = -1;
                                        if (i20 == -1) {
                                            i20 = mmkVar6.o;
                                        }
                                        mmkVar6.r = i20;
                                        i21 = mmkVar6.s;
                                        if (i21 == -1) {
                                            i21 = mmkVar6.p;
                                        }
                                        mmkVar6.s = i21;
                                    } else {
                                        i13 = -1;
                                    }
                                    i14 = mmkVar6.r;
                                    if (i14 != i13) {
                                        f = -1.0f;
                                    } else {
                                        f = -1.0f;
                                    }
                                    if (i4 == -1) {
                                        if (i9 == -1) {
                                            i4 = mmkVar6.A;
                                            i5 = mmkVar6.B;
                                            i9 = mmkVar6.C;
                                        } else {
                                            i4 = mmkVar6.A;
                                            i5 = mmkVar6.B;
                                            i9 = mmkVar6.C;
                                        }
                                    }
                                    int i411111111111111111111111115 = i9;
                                    int i411111111111111111111111116 = i4;
                                    int i411111111111111111111111117 = i5;
                                    if (i7 != -1) {
                                        i15 = i7;
                                    } else {
                                        i15 = 8;
                                    }
                                    if (i10 != -1) {
                                        i17 = i10;
                                    } else {
                                        i16 = mmkVar6.q;
                                        if (i16 != -1) {
                                            i17 = i16;
                                        } else {
                                            i17 = 8;
                                        }
                                    }
                                    if (mmkVar6.F != -1.0f) {
                                        bArr = null;
                                    } else {
                                        bArr = null;
                                    }
                                    xz4 xz4Var1111114 = new xz4(i411111111111111111111111116, i411111111111111111111111115, i411111111111111111111111117, bArr, i15, i17);
                                    str11 = mmkVar6.b;
                                    if (str11 == null) {
                                        iIntValue = -1;
                                    } else {
                                        iIntValue = -1;
                                    }
                                    if (mmkVar6.u == 0) {
                                        i18 = iIntValue;
                                    } else {
                                        i18 = iIntValue;
                                    }
                                    nudVar.v = mmkVar6.o;
                                    nudVar.w = mmkVar6.p;
                                    nudVar.D = f;
                                    nudVar.B = i18;
                                    nudVar.E = mmkVar6.y;
                                    nudVar.F = mmkVar6.z;
                                    nudVar.G = xz4Var1111114;
                                } else if (!"application/x-subrip".equals(str10)) {
                                    throw ParserException.a("Unexpected MIME type.", null);
                                }
                                str12 = mmkVar6.b;
                                if (str12 != null) {
                                    nudVar.b = mmkVar6.b;
                                }
                                nudVar.a = Integer.toString(i41);
                                if (mmkVar6.a) {
                                    str13 = str15;
                                } else {
                                    str13 = "video/x-matroska";
                                }
                                nudVar.n = b4l.n(str13);
                                nudVar.o = b4l.n(str10);
                                nudVar.p = i11;
                                nudVar.d = mmkVar6.c0;
                                nudVar.e = i411111111111111111111111114;
                                nudVar.r = listSingletonList;
                                nudVar.k = str7;
                                nudVar.s = mmkVar6.n;
                                mmkVar6.e0 = new a(nudVar);
                                nmkVar = nmkVar;
                                mmkVar6.d0 = nmkVar.q0.I(mmkVar6.d, mmkVar6.f);
                                sparseArray2.put(mmkVar6.d, mmkVar6);
                                break;
                            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                                i41 = i41;
                                str15 = "video/webm";
                                nmkVar = nmkVar;
                                listSingletonList = sfg.A(nmk.s0, mmkVar6.a(str16));
                                sparseArray2 = sparseArray2;
                                str5 = "text/x-ssa";
                                iD = -1;
                                i3 = -1;
                                i7 = -1;
                                i9 = -1;
                                i4 = -1;
                                i5 = -1;
                                i10 = -1;
                                str7 = null;
                                if (mmkVar6.P != null) {
                                    i11 = i3;
                                    i860VarA = i860.a(new lop(mmkVar6.P));
                                    if (i860VarA != null) {
                                        str10 = "video/dolby-vision";
                                        str7 = i860VarA.b;
                                    }
                                    boolean z1111117 = mmkVar6.b0;
                                    if (mmkVar6.a0) {
                                        i12 = 2;
                                    } else {
                                        i12 = 0;
                                    }
                                    int i411111111111111111111111118 = (z1111117 ? 1 : 0) | i12;
                                    nudVar = new nud();
                                    if (b4l.i(str10)) {
                                        nudVar.I = mmkVar6.Q;
                                        nudVar.J = mmkVar6.S;
                                        nudVar.K = mmkVar6.T;
                                        nudVar.L = iD;
                                    } else if (b4l.m(str10)) {
                                        if (mmkVar6.t == 0) {
                                            i20 = mmkVar6.r;
                                            i13 = -1;
                                            if (i20 == -1) {
                                                i20 = mmkVar6.o;
                                            }
                                            mmkVar6.r = i20;
                                            i21 = mmkVar6.s;
                                            if (i21 == -1) {
                                                i21 = mmkVar6.p;
                                            }
                                            mmkVar6.s = i21;
                                        } else {
                                            i13 = -1;
                                        }
                                        i14 = mmkVar6.r;
                                        if (i14 != i13) {
                                            f = -1.0f;
                                        } else {
                                            f = -1.0f;
                                        }
                                        if (i4 == -1) {
                                            if (i9 == -1) {
                                                i4 = mmkVar6.A;
                                                i5 = mmkVar6.B;
                                                i9 = mmkVar6.C;
                                            } else {
                                                i4 = mmkVar6.A;
                                                i5 = mmkVar6.B;
                                                i9 = mmkVar6.C;
                                            }
                                        }
                                        int i411111111111111111111111119 = i9;
                                        int i4111111111111111111111111110 = i4;
                                        int i4111111111111111111111111111 = i5;
                                        if (i7 != -1) {
                                            i15 = i7;
                                        } else {
                                            i15 = 8;
                                        }
                                        if (i10 != -1) {
                                            i17 = i10;
                                        } else {
                                            i16 = mmkVar6.q;
                                            if (i16 != -1) {
                                                i17 = i16;
                                            } else {
                                                i17 = 8;
                                            }
                                        }
                                        if (mmkVar6.F != -1.0f) {
                                            bArr = null;
                                        } else {
                                            bArr = null;
                                        }
                                        xz4 xz4Var1111115 = new xz4(i4111111111111111111111111110, i411111111111111111111111119, i4111111111111111111111111111, bArr, i15, i17);
                                        str11 = mmkVar6.b;
                                        if (str11 == null) {
                                            iIntValue = -1;
                                        } else {
                                            iIntValue = -1;
                                        }
                                        if (mmkVar6.u == 0) {
                                            i18 = iIntValue;
                                        } else {
                                            i18 = iIntValue;
                                        }
                                        nudVar.v = mmkVar6.o;
                                        nudVar.w = mmkVar6.p;
                                        nudVar.D = f;
                                        nudVar.B = i18;
                                        nudVar.E = mmkVar6.y;
                                        nudVar.F = mmkVar6.z;
                                        nudVar.G = xz4Var1111115;
                                    } else if (!"application/x-subrip".equals(str10)) {
                                        throw ParserException.a("Unexpected MIME type.", null);
                                    }
                                    str12 = mmkVar6.b;
                                    if (str12 != null) {
                                        nudVar.b = mmkVar6.b;
                                    }
                                    nudVar.a = Integer.toString(i41);
                                    if (mmkVar6.a) {
                                        str13 = str15;
                                    } else {
                                        str13 = "video/x-matroska";
                                    }
                                    nudVar.n = b4l.n(str13);
                                    nudVar.o = b4l.n(str10);
                                    nudVar.p = i11;
                                    nudVar.d = mmkVar6.c0;
                                    nudVar.e = i411111111111111111111111118;
                                    nudVar.r = listSingletonList;
                                    nudVar.k = str7;
                                    nudVar.s = mmkVar6.n;
                                    mmkVar6.e0 = new a(nudVar);
                                    nmkVar = nmkVar;
                                    mmkVar6.d0 = nmkVar.q0.I(mmkVar6.d, mmkVar6.f);
                                    sparseArray2.put(mmkVar6.d, mmkVar6);
                                } else {
                                    i11 = i3;
                                }
                                str10 = str5;
                                boolean z1111118 = mmkVar6.b0;
                                if (mmkVar6.a0) {
                                    i12 = 2;
                                } else {
                                    i12 = 0;
                                }
                                int i4111111111111111111111111112 = (z1111118 ? 1 : 0) | i12;
                                nudVar = new nud();
                                if (b4l.i(str10)) {
                                    nudVar.I = mmkVar6.Q;
                                    nudVar.J = mmkVar6.S;
                                    nudVar.K = mmkVar6.T;
                                    nudVar.L = iD;
                                } else if (b4l.m(str10)) {
                                    if (mmkVar6.t == 0) {
                                        i20 = mmkVar6.r;
                                        i13 = -1;
                                        if (i20 == -1) {
                                            i20 = mmkVar6.o;
                                        }
                                        mmkVar6.r = i20;
                                        i21 = mmkVar6.s;
                                        if (i21 == -1) {
                                            i21 = mmkVar6.p;
                                        }
                                        mmkVar6.s = i21;
                                    } else {
                                        i13 = -1;
                                    }
                                    i14 = mmkVar6.r;
                                    if (i14 != i13) {
                                        f = -1.0f;
                                    } else {
                                        f = -1.0f;
                                    }
                                    if (i4 == -1) {
                                        if (i9 == -1) {
                                            i4 = mmkVar6.A;
                                            i5 = mmkVar6.B;
                                            i9 = mmkVar6.C;
                                        } else {
                                            i4 = mmkVar6.A;
                                            i5 = mmkVar6.B;
                                            i9 = mmkVar6.C;
                                        }
                                    }
                                    int i4111111111111111111111111113 = i9;
                                    int i4111111111111111111111111114 = i4;
                                    int i4111111111111111111111111115 = i5;
                                    if (i7 != -1) {
                                        i15 = i7;
                                    } else {
                                        i15 = 8;
                                    }
                                    if (i10 != -1) {
                                        i17 = i10;
                                    } else {
                                        i16 = mmkVar6.q;
                                        if (i16 != -1) {
                                            i17 = i16;
                                        } else {
                                            i17 = 8;
                                        }
                                    }
                                    if (mmkVar6.F != -1.0f) {
                                        bArr = null;
                                    } else {
                                        bArr = null;
                                    }
                                    xz4 xz4Var1111116 = new xz4(i4111111111111111111111111114, i4111111111111111111111111113, i4111111111111111111111111115, bArr, i15, i17);
                                    str11 = mmkVar6.b;
                                    if (str11 == null) {
                                        iIntValue = -1;
                                    } else {
                                        iIntValue = -1;
                                    }
                                    if (mmkVar6.u == 0) {
                                        i18 = iIntValue;
                                    } else {
                                        i18 = iIntValue;
                                    }
                                    nudVar.v = mmkVar6.o;
                                    nudVar.w = mmkVar6.p;
                                    nudVar.D = f;
                                    nudVar.B = i18;
                                    nudVar.E = mmkVar6.y;
                                    nudVar.F = mmkVar6.z;
                                    nudVar.G = xz4Var1111116;
                                } else if (!"application/x-subrip".equals(str10)) {
                                    throw ParserException.a("Unexpected MIME type.", null);
                                }
                                str12 = mmkVar6.b;
                                if (str12 != null) {
                                    nudVar.b = mmkVar6.b;
                                }
                                nudVar.a = Integer.toString(i41);
                                if (mmkVar6.a) {
                                    str13 = str15;
                                } else {
                                    str13 = "video/x-matroska";
                                }
                                nudVar.n = b4l.n(str13);
                                nudVar.o = b4l.n(str10);
                                nudVar.p = i11;
                                nudVar.d = mmkVar6.c0;
                                nudVar.e = i4111111111111111111111111112;
                                nudVar.r = listSingletonList;
                                nudVar.k = str7;
                                nudVar.s = mmkVar6.n;
                                mmkVar6.e0 = new a(nudVar);
                                nmkVar = nmkVar;
                                mmkVar6.d0 = nmkVar.q0.I(mmkVar6.d, mmkVar6.f);
                                sparseArray2.put(mmkVar6.d, mmkVar6);
                                break;
                            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                                lpf lpfVarA = lpf.a(new lop(mmkVar6.a(mmkVar6.c)), false, null);
                                List list2 = lpfVarA.a;
                                mmkVar6.f0 = lpfVarA.b;
                                str8 = lpfVarA.n;
                                i4 = lpfVarA.h;
                                i5 = lpfVarA.j;
                                i6 = lpfVarA.i;
                                list = list2;
                                i7 = lpfVarA.f;
                                i8 = lpfVarA.g;
                                str9 = "video/hevc";
                                str5 = str9;
                                i3 = -1;
                                listSingletonList = list;
                                str7 = str8;
                                i9 = i6;
                                i10 = i8;
                                iD = -1;
                                if (mmkVar6.P != null) {
                                    i11 = i3;
                                    i860VarA = i860.a(new lop(mmkVar6.P));
                                    if (i860VarA != null) {
                                        str10 = "video/dolby-vision";
                                        str7 = i860VarA.b;
                                    }
                                    boolean z1111119 = mmkVar6.b0;
                                    if (mmkVar6.a0) {
                                        i12 = 2;
                                    } else {
                                        i12 = 0;
                                    }
                                    int i4111111111111111111111111116 = (z1111119 ? 1 : 0) | i12;
                                    nudVar = new nud();
                                    if (b4l.i(str10)) {
                                        nudVar.I = mmkVar6.Q;
                                        nudVar.J = mmkVar6.S;
                                        nudVar.K = mmkVar6.T;
                                        nudVar.L = iD;
                                    } else if (b4l.m(str10)) {
                                        if (mmkVar6.t == 0) {
                                            i20 = mmkVar6.r;
                                            i13 = -1;
                                            if (i20 == -1) {
                                                i20 = mmkVar6.o;
                                            }
                                            mmkVar6.r = i20;
                                            i21 = mmkVar6.s;
                                            if (i21 == -1) {
                                                i21 = mmkVar6.p;
                                            }
                                            mmkVar6.s = i21;
                                        } else {
                                            i13 = -1;
                                        }
                                        i14 = mmkVar6.r;
                                        if (i14 != i13) {
                                            f = -1.0f;
                                        } else {
                                            f = -1.0f;
                                        }
                                        if (i4 == -1) {
                                            if (i9 == -1) {
                                                i4 = mmkVar6.A;
                                                i5 = mmkVar6.B;
                                                i9 = mmkVar6.C;
                                            } else {
                                                i4 = mmkVar6.A;
                                                i5 = mmkVar6.B;
                                                i9 = mmkVar6.C;
                                            }
                                        }
                                        int i4111111111111111111111111117 = i9;
                                        int i4111111111111111111111111118 = i4;
                                        int i4111111111111111111111111119 = i5;
                                        if (i7 != -1) {
                                            i15 = i7;
                                        } else {
                                            i15 = 8;
                                        }
                                        if (i10 != -1) {
                                            i17 = i10;
                                        } else {
                                            i16 = mmkVar6.q;
                                            if (i16 != -1) {
                                                i17 = i16;
                                            } else {
                                                i17 = 8;
                                            }
                                        }
                                        if (mmkVar6.F != -1.0f) {
                                            bArr = null;
                                        } else {
                                            bArr = null;
                                        }
                                        xz4 xz4Var1111117 = new xz4(i4111111111111111111111111118, i4111111111111111111111111117, i4111111111111111111111111119, bArr, i15, i17);
                                        str11 = mmkVar6.b;
                                        if (str11 == null) {
                                            iIntValue = -1;
                                        } else {
                                            iIntValue = -1;
                                        }
                                        if (mmkVar6.u == 0) {
                                            i18 = iIntValue;
                                        } else {
                                            i18 = iIntValue;
                                        }
                                        nudVar.v = mmkVar6.o;
                                        nudVar.w = mmkVar6.p;
                                        nudVar.D = f;
                                        nudVar.B = i18;
                                        nudVar.E = mmkVar6.y;
                                        nudVar.F = mmkVar6.z;
                                        nudVar.G = xz4Var1111117;
                                    } else if (!"application/x-subrip".equals(str10)) {
                                        throw ParserException.a("Unexpected MIME type.", null);
                                    }
                                    str12 = mmkVar6.b;
                                    if (str12 != null) {
                                        nudVar.b = mmkVar6.b;
                                    }
                                    nudVar.a = Integer.toString(i41);
                                    if (mmkVar6.a) {
                                        str13 = str15;
                                    } else {
                                        str13 = "video/x-matroska";
                                    }
                                    nudVar.n = b4l.n(str13);
                                    nudVar.o = b4l.n(str10);
                                    nudVar.p = i11;
                                    nudVar.d = mmkVar6.c0;
                                    nudVar.e = i4111111111111111111111111116;
                                    nudVar.r = listSingletonList;
                                    nudVar.k = str7;
                                    nudVar.s = mmkVar6.n;
                                    mmkVar6.e0 = new a(nudVar);
                                    nmkVar = nmkVar;
                                    mmkVar6.d0 = nmkVar.q0.I(mmkVar6.d, mmkVar6.f);
                                    sparseArray2.put(mmkVar6.d, mmkVar6);
                                } else {
                                    i11 = i3;
                                }
                                str10 = str5;
                                boolean z11111110 = mmkVar6.b0;
                                if (mmkVar6.a0) {
                                    i12 = 2;
                                } else {
                                    i12 = 0;
                                }
                                int i41111111111111111111111111110 = (z11111110 ? 1 : 0) | i12;
                                nudVar = new nud();
                                if (b4l.i(str10)) {
                                    nudVar.I = mmkVar6.Q;
                                    nudVar.J = mmkVar6.S;
                                    nudVar.K = mmkVar6.T;
                                    nudVar.L = iD;
                                } else if (b4l.m(str10)) {
                                    if (mmkVar6.t == 0) {
                                        i20 = mmkVar6.r;
                                        i13 = -1;
                                        if (i20 == -1) {
                                            i20 = mmkVar6.o;
                                        }
                                        mmkVar6.r = i20;
                                        i21 = mmkVar6.s;
                                        if (i21 == -1) {
                                            i21 = mmkVar6.p;
                                        }
                                        mmkVar6.s = i21;
                                    } else {
                                        i13 = -1;
                                    }
                                    i14 = mmkVar6.r;
                                    if (i14 != i13) {
                                        f = -1.0f;
                                    } else {
                                        f = -1.0f;
                                    }
                                    if (i4 == -1) {
                                        if (i9 == -1) {
                                            i4 = mmkVar6.A;
                                            i5 = mmkVar6.B;
                                            i9 = mmkVar6.C;
                                        } else {
                                            i4 = mmkVar6.A;
                                            i5 = mmkVar6.B;
                                            i9 = mmkVar6.C;
                                        }
                                    }
                                    int i41111111111111111111111111111 = i9;
                                    int i41111111111111111111111111112 = i4;
                                    int i41111111111111111111111111113 = i5;
                                    if (i7 != -1) {
                                        i15 = i7;
                                    } else {
                                        i15 = 8;
                                    }
                                    if (i10 != -1) {
                                        i17 = i10;
                                    } else {
                                        i16 = mmkVar6.q;
                                        if (i16 != -1) {
                                            i17 = i16;
                                        } else {
                                            i17 = 8;
                                        }
                                    }
                                    if (mmkVar6.F != -1.0f) {
                                        bArr = null;
                                    } else {
                                        bArr = null;
                                    }
                                    xz4 xz4Var1111118 = new xz4(i41111111111111111111111111112, i41111111111111111111111111111, i41111111111111111111111111113, bArr, i15, i17);
                                    str11 = mmkVar6.b;
                                    if (str11 == null) {
                                        iIntValue = -1;
                                    } else {
                                        iIntValue = -1;
                                    }
                                    if (mmkVar6.u == 0) {
                                        i18 = iIntValue;
                                    } else {
                                        i18 = iIntValue;
                                    }
                                    nudVar.v = mmkVar6.o;
                                    nudVar.w = mmkVar6.p;
                                    nudVar.D = f;
                                    nudVar.B = i18;
                                    nudVar.E = mmkVar6.y;
                                    nudVar.F = mmkVar6.z;
                                    nudVar.G = xz4Var1111118;
                                } else if (!"application/x-subrip".equals(str10)) {
                                    throw ParserException.a("Unexpected MIME type.", null);
                                }
                                str12 = mmkVar6.b;
                                if (str12 != null) {
                                    nudVar.b = mmkVar6.b;
                                }
                                nudVar.a = Integer.toString(i41);
                                if (mmkVar6.a) {
                                    str13 = str15;
                                } else {
                                    str13 = "video/x-matroska";
                                }
                                nudVar.n = b4l.n(str13);
                                nudVar.o = b4l.n(str10);
                                nudVar.p = i11;
                                nudVar.d = mmkVar6.c0;
                                nudVar.e = i41111111111111111111111111110;
                                nudVar.r = listSingletonList;
                                nudVar.k = str7;
                                nudVar.s = mmkVar6.n;
                                mmkVar6.e0 = new a(nudVar);
                                nmkVar = nmkVar;
                                mmkVar6.d0 = nmkVar.q0.I(mmkVar6.d, mmkVar6.f);
                                sparseArray2.put(mmkVar6.d, mmkVar6);
                                break;
                            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                                i41 = i41;
                                str15 = "video/webm";
                                nmkVar = nmkVar;
                                sparseArray2 = sparseArray2;
                                str5 = "text/vtt";
                                iD = -1;
                                i3 = -1;
                                i7 = -1;
                                i9 = -1;
                                i4 = -1;
                                i5 = -1;
                                i10 = -1;
                                str7 = null;
                                listSingletonList = null;
                                if (mmkVar6.P != null) {
                                    i11 = i3;
                                    i860VarA = i860.a(new lop(mmkVar6.P));
                                    if (i860VarA != null) {
                                        str10 = "video/dolby-vision";
                                        str7 = i860VarA.b;
                                    }
                                    boolean z11111111 = mmkVar6.b0;
                                    if (mmkVar6.a0) {
                                        i12 = 2;
                                    } else {
                                        i12 = 0;
                                    }
                                    int i41111111111111111111111111114 = (z11111111 ? 1 : 0) | i12;
                                    nudVar = new nud();
                                    if (b4l.i(str10)) {
                                        nudVar.I = mmkVar6.Q;
                                        nudVar.J = mmkVar6.S;
                                        nudVar.K = mmkVar6.T;
                                        nudVar.L = iD;
                                    } else if (b4l.m(str10)) {
                                        if (mmkVar6.t == 0) {
                                            i20 = mmkVar6.r;
                                            i13 = -1;
                                            if (i20 == -1) {
                                                i20 = mmkVar6.o;
                                            }
                                            mmkVar6.r = i20;
                                            i21 = mmkVar6.s;
                                            if (i21 == -1) {
                                                i21 = mmkVar6.p;
                                            }
                                            mmkVar6.s = i21;
                                        } else {
                                            i13 = -1;
                                        }
                                        i14 = mmkVar6.r;
                                        if (i14 != i13) {
                                            f = -1.0f;
                                        } else {
                                            f = -1.0f;
                                        }
                                        if (i4 == -1) {
                                            if (i9 == -1) {
                                                i4 = mmkVar6.A;
                                                i5 = mmkVar6.B;
                                                i9 = mmkVar6.C;
                                            } else {
                                                i4 = mmkVar6.A;
                                                i5 = mmkVar6.B;
                                                i9 = mmkVar6.C;
                                            }
                                        }
                                        int i41111111111111111111111111115 = i9;
                                        int i41111111111111111111111111116 = i4;
                                        int i41111111111111111111111111117 = i5;
                                        if (i7 != -1) {
                                            i15 = i7;
                                        } else {
                                            i15 = 8;
                                        }
                                        if (i10 != -1) {
                                            i17 = i10;
                                        } else {
                                            i16 = mmkVar6.q;
                                            if (i16 != -1) {
                                                i17 = i16;
                                            } else {
                                                i17 = 8;
                                            }
                                        }
                                        if (mmkVar6.F != -1.0f) {
                                            bArr = null;
                                        } else {
                                            bArr = null;
                                        }
                                        xz4 xz4Var1111119 = new xz4(i41111111111111111111111111116, i41111111111111111111111111115, i41111111111111111111111111117, bArr, i15, i17);
                                        str11 = mmkVar6.b;
                                        if (str11 == null) {
                                            iIntValue = -1;
                                        } else {
                                            iIntValue = -1;
                                        }
                                        if (mmkVar6.u == 0) {
                                            i18 = iIntValue;
                                        } else {
                                            i18 = iIntValue;
                                        }
                                        nudVar.v = mmkVar6.o;
                                        nudVar.w = mmkVar6.p;
                                        nudVar.D = f;
                                        nudVar.B = i18;
                                        nudVar.E = mmkVar6.y;
                                        nudVar.F = mmkVar6.z;
                                        nudVar.G = xz4Var1111119;
                                    } else if (!"application/x-subrip".equals(str10)) {
                                        throw ParserException.a("Unexpected MIME type.", null);
                                    }
                                    str12 = mmkVar6.b;
                                    if (str12 != null) {
                                        nudVar.b = mmkVar6.b;
                                    }
                                    nudVar.a = Integer.toString(i41);
                                    if (mmkVar6.a) {
                                        str13 = str15;
                                    } else {
                                        str13 = "video/x-matroska";
                                    }
                                    nudVar.n = b4l.n(str13);
                                    nudVar.o = b4l.n(str10);
                                    nudVar.p = i11;
                                    nudVar.d = mmkVar6.c0;
                                    nudVar.e = i41111111111111111111111111114;
                                    nudVar.r = listSingletonList;
                                    nudVar.k = str7;
                                    nudVar.s = mmkVar6.n;
                                    mmkVar6.e0 = new a(nudVar);
                                    nmkVar = nmkVar;
                                    mmkVar6.d0 = nmkVar.q0.I(mmkVar6.d, mmkVar6.f);
                                    sparseArray2.put(mmkVar6.d, mmkVar6);
                                } else {
                                    i11 = i3;
                                }
                                str10 = str5;
                                boolean z11111112 = mmkVar6.b0;
                                if (mmkVar6.a0) {
                                    i12 = 2;
                                } else {
                                    i12 = 0;
                                }
                                int i41111111111111111111111111118 = (z11111112 ? 1 : 0) | i12;
                                nudVar = new nud();
                                if (b4l.i(str10)) {
                                    nudVar.I = mmkVar6.Q;
                                    nudVar.J = mmkVar6.S;
                                    nudVar.K = mmkVar6.T;
                                    nudVar.L = iD;
                                } else if (b4l.m(str10)) {
                                    if (mmkVar6.t == 0) {
                                        i20 = mmkVar6.r;
                                        i13 = -1;
                                        if (i20 == -1) {
                                            i20 = mmkVar6.o;
                                        }
                                        mmkVar6.r = i20;
                                        i21 = mmkVar6.s;
                                        if (i21 == -1) {
                                            i21 = mmkVar6.p;
                                        }
                                        mmkVar6.s = i21;
                                    } else {
                                        i13 = -1;
                                    }
                                    i14 = mmkVar6.r;
                                    if (i14 != i13) {
                                        f = -1.0f;
                                    } else {
                                        f = -1.0f;
                                    }
                                    if (i4 == -1) {
                                        if (i9 == -1) {
                                            i4 = mmkVar6.A;
                                            i5 = mmkVar6.B;
                                            i9 = mmkVar6.C;
                                        } else {
                                            i4 = mmkVar6.A;
                                            i5 = mmkVar6.B;
                                            i9 = mmkVar6.C;
                                        }
                                    }
                                    int i41111111111111111111111111119 = i9;
                                    int i411111111111111111111111111110 = i4;
                                    int i411111111111111111111111111111 = i5;
                                    if (i7 != -1) {
                                        i15 = i7;
                                    } else {
                                        i15 = 8;
                                    }
                                    if (i10 != -1) {
                                        i17 = i10;
                                    } else {
                                        i16 = mmkVar6.q;
                                        if (i16 != -1) {
                                            i17 = i16;
                                        } else {
                                            i17 = 8;
                                        }
                                    }
                                    if (mmkVar6.F != -1.0f) {
                                        bArr = null;
                                    } else {
                                        bArr = null;
                                    }
                                    xz4 xz4Var11111110 = new xz4(i411111111111111111111111111110, i41111111111111111111111111119, i411111111111111111111111111111, bArr, i15, i17);
                                    str11 = mmkVar6.b;
                                    if (str11 == null) {
                                        iIntValue = -1;
                                    } else {
                                        iIntValue = -1;
                                    }
                                    if (mmkVar6.u == 0) {
                                        i18 = iIntValue;
                                    } else {
                                        i18 = iIntValue;
                                    }
                                    nudVar.v = mmkVar6.o;
                                    nudVar.w = mmkVar6.p;
                                    nudVar.D = f;
                                    nudVar.B = i18;
                                    nudVar.E = mmkVar6.y;
                                    nudVar.F = mmkVar6.z;
                                    nudVar.G = xz4Var11111110;
                                } else if (!"application/x-subrip".equals(str10)) {
                                    throw ParserException.a("Unexpected MIME type.", null);
                                }
                                str12 = mmkVar6.b;
                                if (str12 != null) {
                                    nudVar.b = mmkVar6.b;
                                }
                                nudVar.a = Integer.toString(i41);
                                if (mmkVar6.a) {
                                    str13 = str15;
                                } else {
                                    str13 = "video/x-matroska";
                                }
                                nudVar.n = b4l.n(str13);
                                nudVar.o = b4l.n(str10);
                                nudVar.p = i11;
                                nudVar.d = mmkVar6.c0;
                                nudVar.e = i41111111111111111111111111118;
                                nudVar.r = listSingletonList;
                                nudVar.k = str7;
                                nudVar.s = mmkVar6.n;
                                mmkVar6.e0 = new a(nudVar);
                                nmkVar = nmkVar;
                                mmkVar6.d0 = nmkVar.q0.I(mmkVar6.d, mmkVar6.f);
                                sparseArray2.put(mmkVar6.d, mmkVar6);
                                break;
                            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                                i41 = i41;
                                str15 = "video/webm";
                                nmkVar = nmkVar;
                                sparseArray2 = sparseArray2;
                                str5 = "application/x-subrip";
                                iD = -1;
                                i3 = -1;
                                i7 = -1;
                                i9 = -1;
                                i4 = -1;
                                i5 = -1;
                                i10 = -1;
                                str7 = null;
                                listSingletonList = null;
                                if (mmkVar6.P != null) {
                                    i11 = i3;
                                    i860VarA = i860.a(new lop(mmkVar6.P));
                                    if (i860VarA != null) {
                                        str10 = "video/dolby-vision";
                                        str7 = i860VarA.b;
                                    }
                                    boolean z11111113 = mmkVar6.b0;
                                    if (mmkVar6.a0) {
                                        i12 = 2;
                                    } else {
                                        i12 = 0;
                                    }
                                    int i411111111111111111111111111112 = (z11111113 ? 1 : 0) | i12;
                                    nudVar = new nud();
                                    if (b4l.i(str10)) {
                                        nudVar.I = mmkVar6.Q;
                                        nudVar.J = mmkVar6.S;
                                        nudVar.K = mmkVar6.T;
                                        nudVar.L = iD;
                                    } else if (b4l.m(str10)) {
                                        if (mmkVar6.t == 0) {
                                            i20 = mmkVar6.r;
                                            i13 = -1;
                                            if (i20 == -1) {
                                                i20 = mmkVar6.o;
                                            }
                                            mmkVar6.r = i20;
                                            i21 = mmkVar6.s;
                                            if (i21 == -1) {
                                                i21 = mmkVar6.p;
                                            }
                                            mmkVar6.s = i21;
                                        } else {
                                            i13 = -1;
                                        }
                                        i14 = mmkVar6.r;
                                        if (i14 != i13) {
                                            f = -1.0f;
                                        } else {
                                            f = -1.0f;
                                        }
                                        if (i4 == -1) {
                                            if (i9 == -1) {
                                                i4 = mmkVar6.A;
                                                i5 = mmkVar6.B;
                                                i9 = mmkVar6.C;
                                            } else {
                                                i4 = mmkVar6.A;
                                                i5 = mmkVar6.B;
                                                i9 = mmkVar6.C;
                                            }
                                        }
                                        int i411111111111111111111111111113 = i9;
                                        int i411111111111111111111111111114 = i4;
                                        int i411111111111111111111111111115 = i5;
                                        if (i7 != -1) {
                                            i15 = i7;
                                        } else {
                                            i15 = 8;
                                        }
                                        if (i10 != -1) {
                                            i17 = i10;
                                        } else {
                                            i16 = mmkVar6.q;
                                            if (i16 != -1) {
                                                i17 = i16;
                                            } else {
                                                i17 = 8;
                                            }
                                        }
                                        if (mmkVar6.F != -1.0f) {
                                            bArr = null;
                                        } else {
                                            bArr = null;
                                        }
                                        xz4 xz4Var11111111 = new xz4(i411111111111111111111111111114, i411111111111111111111111111113, i411111111111111111111111111115, bArr, i15, i17);
                                        str11 = mmkVar6.b;
                                        if (str11 == null) {
                                            iIntValue = -1;
                                        } else {
                                            iIntValue = -1;
                                        }
                                        if (mmkVar6.u == 0) {
                                            i18 = iIntValue;
                                        } else {
                                            i18 = iIntValue;
                                        }
                                        nudVar.v = mmkVar6.o;
                                        nudVar.w = mmkVar6.p;
                                        nudVar.D = f;
                                        nudVar.B = i18;
                                        nudVar.E = mmkVar6.y;
                                        nudVar.F = mmkVar6.z;
                                        nudVar.G = xz4Var11111111;
                                    } else if (!"application/x-subrip".equals(str10)) {
                                        throw ParserException.a("Unexpected MIME type.", null);
                                    }
                                    str12 = mmkVar6.b;
                                    if (str12 != null) {
                                        nudVar.b = mmkVar6.b;
                                    }
                                    nudVar.a = Integer.toString(i41);
                                    if (mmkVar6.a) {
                                        str13 = str15;
                                    } else {
                                        str13 = "video/x-matroska";
                                    }
                                    nudVar.n = b4l.n(str13);
                                    nudVar.o = b4l.n(str10);
                                    nudVar.p = i11;
                                    nudVar.d = mmkVar6.c0;
                                    nudVar.e = i411111111111111111111111111112;
                                    nudVar.r = listSingletonList;
                                    nudVar.k = str7;
                                    nudVar.s = mmkVar6.n;
                                    mmkVar6.e0 = new a(nudVar);
                                    nmkVar = nmkVar;
                                    mmkVar6.d0 = nmkVar.q0.I(mmkVar6.d, mmkVar6.f);
                                    sparseArray2.put(mmkVar6.d, mmkVar6);
                                } else {
                                    i11 = i3;
                                }
                                str10 = str5;
                                boolean z11111114 = mmkVar6.b0;
                                if (mmkVar6.a0) {
                                    i12 = 2;
                                } else {
                                    i12 = 0;
                                }
                                int i411111111111111111111111111116 = (z11111114 ? 1 : 0) | i12;
                                nudVar = new nud();
                                if (b4l.i(str10)) {
                                    nudVar.I = mmkVar6.Q;
                                    nudVar.J = mmkVar6.S;
                                    nudVar.K = mmkVar6.T;
                                    nudVar.L = iD;
                                } else if (b4l.m(str10)) {
                                    if (mmkVar6.t == 0) {
                                        i20 = mmkVar6.r;
                                        i13 = -1;
                                        if (i20 == -1) {
                                            i20 = mmkVar6.o;
                                        }
                                        mmkVar6.r = i20;
                                        i21 = mmkVar6.s;
                                        if (i21 == -1) {
                                            i21 = mmkVar6.p;
                                        }
                                        mmkVar6.s = i21;
                                    } else {
                                        i13 = -1;
                                    }
                                    i14 = mmkVar6.r;
                                    if (i14 != i13) {
                                        f = -1.0f;
                                    } else {
                                        f = -1.0f;
                                    }
                                    if (i4 == -1) {
                                        if (i9 == -1) {
                                            i4 = mmkVar6.A;
                                            i5 = mmkVar6.B;
                                            i9 = mmkVar6.C;
                                        } else {
                                            i4 = mmkVar6.A;
                                            i5 = mmkVar6.B;
                                            i9 = mmkVar6.C;
                                        }
                                    }
                                    int i411111111111111111111111111117 = i9;
                                    int i411111111111111111111111111118 = i4;
                                    int i411111111111111111111111111119 = i5;
                                    if (i7 != -1) {
                                        i15 = i7;
                                    } else {
                                        i15 = 8;
                                    }
                                    if (i10 != -1) {
                                        i17 = i10;
                                    } else {
                                        i16 = mmkVar6.q;
                                        if (i16 != -1) {
                                            i17 = i16;
                                        } else {
                                            i17 = 8;
                                        }
                                    }
                                    if (mmkVar6.F != -1.0f) {
                                        bArr = null;
                                    } else {
                                        bArr = null;
                                    }
                                    xz4 xz4Var11111112 = new xz4(i411111111111111111111111111118, i411111111111111111111111111117, i411111111111111111111111111119, bArr, i15, i17);
                                    str11 = mmkVar6.b;
                                    if (str11 == null) {
                                        iIntValue = -1;
                                    } else {
                                        iIntValue = -1;
                                    }
                                    if (mmkVar6.u == 0) {
                                        i18 = iIntValue;
                                    } else {
                                        i18 = iIntValue;
                                    }
                                    nudVar.v = mmkVar6.o;
                                    nudVar.w = mmkVar6.p;
                                    nudVar.D = f;
                                    nudVar.B = i18;
                                    nudVar.E = mmkVar6.y;
                                    nudVar.F = mmkVar6.z;
                                    nudVar.G = xz4Var11111112;
                                } else if (!"application/x-subrip".equals(str10)) {
                                    throw ParserException.a("Unexpected MIME type.", null);
                                }
                                str12 = mmkVar6.b;
                                if (str12 != null) {
                                    nudVar.b = mmkVar6.b;
                                }
                                nudVar.a = Integer.toString(i41);
                                if (mmkVar6.a) {
                                    str13 = str15;
                                } else {
                                    str13 = "video/x-matroska";
                                }
                                nudVar.n = b4l.n(str13);
                                nudVar.o = b4l.n(str10);
                                nudVar.p = i11;
                                nudVar.d = mmkVar6.c0;
                                nudVar.e = i411111111111111111111111111116;
                                nudVar.r = listSingletonList;
                                nudVar.k = str7;
                                nudVar.s = mmkVar6.n;
                                mmkVar6.e0 = new a(nudVar);
                                nmkVar = nmkVar;
                                mmkVar6.d0 = nmkVar.q0.I(mmkVar6.d, mmkVar6.f);
                                sparseArray2.put(mmkVar6.d, mmkVar6);
                                break;
                            case 30:
                                i41 = i41;
                                str15 = "video/webm";
                                str17 = "video/mpeg2";
                                str5 = str17;
                                iD = -1;
                                i3 = -1;
                                i7 = -1;
                                i9 = -1;
                                i4 = -1;
                                i5 = -1;
                                i10 = -1;
                                str7 = null;
                                listSingletonList = null;
                                if (mmkVar6.P != null) {
                                    i11 = i3;
                                    i860VarA = i860.a(new lop(mmkVar6.P));
                                    if (i860VarA != null) {
                                        str10 = "video/dolby-vision";
                                        str7 = i860VarA.b;
                                    }
                                    boolean z11111115 = mmkVar6.b0;
                                    if (mmkVar6.a0) {
                                        i12 = 2;
                                    } else {
                                        i12 = 0;
                                    }
                                    int i4111111111111111111111111111110 = (z11111115 ? 1 : 0) | i12;
                                    nudVar = new nud();
                                    if (b4l.i(str10)) {
                                        nudVar.I = mmkVar6.Q;
                                        nudVar.J = mmkVar6.S;
                                        nudVar.K = mmkVar6.T;
                                        nudVar.L = iD;
                                    } else if (b4l.m(str10)) {
                                        if (mmkVar6.t == 0) {
                                            i20 = mmkVar6.r;
                                            i13 = -1;
                                            if (i20 == -1) {
                                                i20 = mmkVar6.o;
                                            }
                                            mmkVar6.r = i20;
                                            i21 = mmkVar6.s;
                                            if (i21 == -1) {
                                                i21 = mmkVar6.p;
                                            }
                                            mmkVar6.s = i21;
                                        } else {
                                            i13 = -1;
                                        }
                                        i14 = mmkVar6.r;
                                        if (i14 != i13) {
                                            f = -1.0f;
                                        } else {
                                            f = -1.0f;
                                        }
                                        if (i4 == -1) {
                                            if (i9 == -1) {
                                                i4 = mmkVar6.A;
                                                i5 = mmkVar6.B;
                                                i9 = mmkVar6.C;
                                            } else {
                                                i4 = mmkVar6.A;
                                                i5 = mmkVar6.B;
                                                i9 = mmkVar6.C;
                                            }
                                        }
                                        int i4111111111111111111111111111111 = i9;
                                        int i4111111111111111111111111111112 = i4;
                                        int i4111111111111111111111111111113 = i5;
                                        if (i7 != -1) {
                                            i15 = i7;
                                        } else {
                                            i15 = 8;
                                        }
                                        if (i10 != -1) {
                                            i17 = i10;
                                        } else {
                                            i16 = mmkVar6.q;
                                            if (i16 != -1) {
                                                i17 = i16;
                                            } else {
                                                i17 = 8;
                                            }
                                        }
                                        if (mmkVar6.F != -1.0f) {
                                            bArr = null;
                                        } else {
                                            bArr = null;
                                        }
                                        xz4 xz4Var11111113 = new xz4(i4111111111111111111111111111112, i4111111111111111111111111111111, i4111111111111111111111111111113, bArr, i15, i17);
                                        str11 = mmkVar6.b;
                                        if (str11 == null) {
                                            iIntValue = -1;
                                        } else {
                                            iIntValue = -1;
                                        }
                                        if (mmkVar6.u == 0) {
                                            i18 = iIntValue;
                                        } else {
                                            i18 = iIntValue;
                                        }
                                        nudVar.v = mmkVar6.o;
                                        nudVar.w = mmkVar6.p;
                                        nudVar.D = f;
                                        nudVar.B = i18;
                                        nudVar.E = mmkVar6.y;
                                        nudVar.F = mmkVar6.z;
                                        nudVar.G = xz4Var11111113;
                                    } else if (!"application/x-subrip".equals(str10)) {
                                        throw ParserException.a("Unexpected MIME type.", null);
                                    }
                                    str12 = mmkVar6.b;
                                    if (str12 != null) {
                                        nudVar.b = mmkVar6.b;
                                    }
                                    nudVar.a = Integer.toString(i41);
                                    if (mmkVar6.a) {
                                        str13 = str15;
                                    } else {
                                        str13 = "video/x-matroska";
                                    }
                                    nudVar.n = b4l.n(str13);
                                    nudVar.o = b4l.n(str10);
                                    nudVar.p = i11;
                                    nudVar.d = mmkVar6.c0;
                                    nudVar.e = i4111111111111111111111111111110;
                                    nudVar.r = listSingletonList;
                                    nudVar.k = str7;
                                    nudVar.s = mmkVar6.n;
                                    mmkVar6.e0 = new a(nudVar);
                                    nmkVar = nmkVar;
                                    mmkVar6.d0 = nmkVar.q0.I(mmkVar6.d, mmkVar6.f);
                                    sparseArray2.put(mmkVar6.d, mmkVar6);
                                } else {
                                    i11 = i3;
                                }
                                str10 = str5;
                                boolean z11111116 = mmkVar6.b0;
                                if (mmkVar6.a0) {
                                    i12 = 2;
                                } else {
                                    i12 = 0;
                                }
                                int i4111111111111111111111111111114 = (z11111116 ? 1 : 0) | i12;
                                nudVar = new nud();
                                if (b4l.i(str10)) {
                                    nudVar.I = mmkVar6.Q;
                                    nudVar.J = mmkVar6.S;
                                    nudVar.K = mmkVar6.T;
                                    nudVar.L = iD;
                                } else if (b4l.m(str10)) {
                                    if (mmkVar6.t == 0) {
                                        i20 = mmkVar6.r;
                                        i13 = -1;
                                        if (i20 == -1) {
                                            i20 = mmkVar6.o;
                                        }
                                        mmkVar6.r = i20;
                                        i21 = mmkVar6.s;
                                        if (i21 == -1) {
                                            i21 = mmkVar6.p;
                                        }
                                        mmkVar6.s = i21;
                                    } else {
                                        i13 = -1;
                                    }
                                    i14 = mmkVar6.r;
                                    if (i14 != i13) {
                                        f = -1.0f;
                                    } else {
                                        f = -1.0f;
                                    }
                                    if (i4 == -1) {
                                        if (i9 == -1) {
                                            i4 = mmkVar6.A;
                                            i5 = mmkVar6.B;
                                            i9 = mmkVar6.C;
                                        } else {
                                            i4 = mmkVar6.A;
                                            i5 = mmkVar6.B;
                                            i9 = mmkVar6.C;
                                        }
                                    }
                                    int i4111111111111111111111111111115 = i9;
                                    int i4111111111111111111111111111116 = i4;
                                    int i4111111111111111111111111111117 = i5;
                                    if (i7 != -1) {
                                        i15 = i7;
                                    } else {
                                        i15 = 8;
                                    }
                                    if (i10 != -1) {
                                        i17 = i10;
                                    } else {
                                        i16 = mmkVar6.q;
                                        if (i16 != -1) {
                                            i17 = i16;
                                        } else {
                                            i17 = 8;
                                        }
                                    }
                                    if (mmkVar6.F != -1.0f) {
                                        bArr = null;
                                    } else {
                                        bArr = null;
                                    }
                                    xz4 xz4Var11111114 = new xz4(i4111111111111111111111111111116, i4111111111111111111111111111115, i4111111111111111111111111111117, bArr, i15, i17);
                                    str11 = mmkVar6.b;
                                    if (str11 == null) {
                                        iIntValue = -1;
                                    } else {
                                        iIntValue = -1;
                                    }
                                    if (mmkVar6.u == 0) {
                                        i18 = iIntValue;
                                    } else {
                                        i18 = iIntValue;
                                    }
                                    nudVar.v = mmkVar6.o;
                                    nudVar.w = mmkVar6.p;
                                    nudVar.D = f;
                                    nudVar.B = i18;
                                    nudVar.E = mmkVar6.y;
                                    nudVar.F = mmkVar6.z;
                                    nudVar.G = xz4Var11111114;
                                } else if (!"application/x-subrip".equals(str10)) {
                                    throw ParserException.a("Unexpected MIME type.", null);
                                }
                                str12 = mmkVar6.b;
                                if (str12 != null) {
                                    nudVar.b = mmkVar6.b;
                                }
                                nudVar.a = Integer.toString(i41);
                                if (mmkVar6.a) {
                                    str13 = str15;
                                } else {
                                    str13 = "video/x-matroska";
                                }
                                nudVar.n = b4l.n(str13);
                                nudVar.o = b4l.n(str10);
                                nudVar.p = i11;
                                nudVar.d = mmkVar6.c0;
                                nudVar.e = i4111111111111111111111111111114;
                                nudVar.r = listSingletonList;
                                nudVar.k = str7;
                                nudVar.s = mmkVar6.n;
                                mmkVar6.e0 = new a(nudVar);
                                nmkVar = nmkVar;
                                mmkVar6.d0 = nmkVar.q0.I(mmkVar6.d, mmkVar6.f);
                                sparseArray2.put(mmkVar6.d, mmkVar6);
                                break;
                            case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                                i41 = i41;
                                str15 = "video/webm";
                                listZ = Collections.singletonList(mmkVar6.a(str16));
                                int i70 = mmkVar6.R;
                                String str21 = va20.a;
                                iD2 = va20.D(i70, ByteOrder.LITTLE_ENDIAN);
                                str17 = "audio/alac";
                                if (iD2 == 0) {
                                    listSingletonList = listZ;
                                    str5 = str17;
                                    iD = -1;
                                } else {
                                    nmkVar = nmkVar;
                                    listSingletonList = listZ;
                                    sparseArray2 = sparseArray2;
                                    iD = iD2;
                                    str5 = str17;
                                }
                                i3 = -1;
                                i7 = -1;
                                i9 = -1;
                                i4 = -1;
                                i5 = -1;
                                i10 = -1;
                                str7 = null;
                                if (mmkVar6.P != null) {
                                    i11 = i3;
                                    i860VarA = i860.a(new lop(mmkVar6.P));
                                    if (i860VarA != null) {
                                        str10 = "video/dolby-vision";
                                        str7 = i860VarA.b;
                                    }
                                    boolean z11111117 = mmkVar6.b0;
                                    if (mmkVar6.a0) {
                                        i12 = 2;
                                    } else {
                                        i12 = 0;
                                    }
                                    int i4111111111111111111111111111118 = (z11111117 ? 1 : 0) | i12;
                                    nudVar = new nud();
                                    if (b4l.i(str10)) {
                                        nudVar.I = mmkVar6.Q;
                                        nudVar.J = mmkVar6.S;
                                        nudVar.K = mmkVar6.T;
                                        nudVar.L = iD;
                                    } else if (b4l.m(str10)) {
                                        if (mmkVar6.t == 0) {
                                            i20 = mmkVar6.r;
                                            i13 = -1;
                                            if (i20 == -1) {
                                                i20 = mmkVar6.o;
                                            }
                                            mmkVar6.r = i20;
                                            i21 = mmkVar6.s;
                                            if (i21 == -1) {
                                                i21 = mmkVar6.p;
                                            }
                                            mmkVar6.s = i21;
                                        } else {
                                            i13 = -1;
                                        }
                                        i14 = mmkVar6.r;
                                        if (i14 != i13) {
                                            f = -1.0f;
                                        } else {
                                            f = -1.0f;
                                        }
                                        if (i4 == -1) {
                                            if (i9 == -1) {
                                                i4 = mmkVar6.A;
                                                i5 = mmkVar6.B;
                                                i9 = mmkVar6.C;
                                            } else {
                                                i4 = mmkVar6.A;
                                                i5 = mmkVar6.B;
                                                i9 = mmkVar6.C;
                                            }
                                        }
                                        int i4111111111111111111111111111119 = i9;
                                        int i41111111111111111111111111111110 = i4;
                                        int i41111111111111111111111111111111 = i5;
                                        if (i7 != -1) {
                                            i15 = i7;
                                        } else {
                                            i15 = 8;
                                        }
                                        if (i10 != -1) {
                                            i17 = i10;
                                        } else {
                                            i16 = mmkVar6.q;
                                            if (i16 != -1) {
                                                i17 = i16;
                                            } else {
                                                i17 = 8;
                                            }
                                        }
                                        if (mmkVar6.F != -1.0f) {
                                            bArr = null;
                                        } else {
                                            bArr = null;
                                        }
                                        xz4 xz4Var11111115 = new xz4(i41111111111111111111111111111110, i4111111111111111111111111111119, i41111111111111111111111111111111, bArr, i15, i17);
                                        str11 = mmkVar6.b;
                                        if (str11 == null) {
                                            iIntValue = -1;
                                        } else {
                                            iIntValue = -1;
                                        }
                                        if (mmkVar6.u == 0) {
                                            i18 = iIntValue;
                                        } else {
                                            i18 = iIntValue;
                                        }
                                        nudVar.v = mmkVar6.o;
                                        nudVar.w = mmkVar6.p;
                                        nudVar.D = f;
                                        nudVar.B = i18;
                                        nudVar.E = mmkVar6.y;
                                        nudVar.F = mmkVar6.z;
                                        nudVar.G = xz4Var11111115;
                                    } else if (!"application/x-subrip".equals(str10)) {
                                        throw ParserException.a("Unexpected MIME type.", null);
                                    }
                                    str12 = mmkVar6.b;
                                    if (str12 != null) {
                                        nudVar.b = mmkVar6.b;
                                    }
                                    nudVar.a = Integer.toString(i41);
                                    if (mmkVar6.a) {
                                        str13 = str15;
                                    } else {
                                        str13 = "video/x-matroska";
                                    }
                                    nudVar.n = b4l.n(str13);
                                    nudVar.o = b4l.n(str10);
                                    nudVar.p = i11;
                                    nudVar.d = mmkVar6.c0;
                                    nudVar.e = i4111111111111111111111111111118;
                                    nudVar.r = listSingletonList;
                                    nudVar.k = str7;
                                    nudVar.s = mmkVar6.n;
                                    mmkVar6.e0 = new a(nudVar);
                                    nmkVar = nmkVar;
                                    mmkVar6.d0 = nmkVar.q0.I(mmkVar6.d, mmkVar6.f);
                                    sparseArray2.put(mmkVar6.d, mmkVar6);
                                } else {
                                    i11 = i3;
                                }
                                str10 = str5;
                                boolean z11111118 = mmkVar6.b0;
                                if (mmkVar6.a0) {
                                    i12 = 2;
                                } else {
                                    i12 = 0;
                                }
                                int i41111111111111111111111111111112 = (z11111118 ? 1 : 0) | i12;
                                nudVar = new nud();
                                if (b4l.i(str10)) {
                                    nudVar.I = mmkVar6.Q;
                                    nudVar.J = mmkVar6.S;
                                    nudVar.K = mmkVar6.T;
                                    nudVar.L = iD;
                                } else if (b4l.m(str10)) {
                                    if (mmkVar6.t == 0) {
                                        i20 = mmkVar6.r;
                                        i13 = -1;
                                        if (i20 == -1) {
                                            i20 = mmkVar6.o;
                                        }
                                        mmkVar6.r = i20;
                                        i21 = mmkVar6.s;
                                        if (i21 == -1) {
                                            i21 = mmkVar6.p;
                                        }
                                        mmkVar6.s = i21;
                                    } else {
                                        i13 = -1;
                                    }
                                    i14 = mmkVar6.r;
                                    if (i14 != i13) {
                                        f = -1.0f;
                                    } else {
                                        f = -1.0f;
                                    }
                                    if (i4 == -1) {
                                        if (i9 == -1) {
                                            i4 = mmkVar6.A;
                                            i5 = mmkVar6.B;
                                            i9 = mmkVar6.C;
                                        } else {
                                            i4 = mmkVar6.A;
                                            i5 = mmkVar6.B;
                                            i9 = mmkVar6.C;
                                        }
                                    }
                                    int i41111111111111111111111111111113 = i9;
                                    int i41111111111111111111111111111114 = i4;
                                    int i41111111111111111111111111111115 = i5;
                                    if (i7 != -1) {
                                        i15 = i7;
                                    } else {
                                        i15 = 8;
                                    }
                                    if (i10 != -1) {
                                        i17 = i10;
                                    } else {
                                        i16 = mmkVar6.q;
                                        if (i16 != -1) {
                                            i17 = i16;
                                        } else {
                                            i17 = 8;
                                        }
                                    }
                                    if (mmkVar6.F != -1.0f) {
                                        bArr = null;
                                    } else {
                                        bArr = null;
                                    }
                                    xz4 xz4Var11111116 = new xz4(i41111111111111111111111111111114, i41111111111111111111111111111113, i41111111111111111111111111111115, bArr, i15, i17);
                                    str11 = mmkVar6.b;
                                    if (str11 == null) {
                                        iIntValue = -1;
                                    } else {
                                        iIntValue = -1;
                                    }
                                    if (mmkVar6.u == 0) {
                                        i18 = iIntValue;
                                    } else {
                                        i18 = iIntValue;
                                    }
                                    nudVar.v = mmkVar6.o;
                                    nudVar.w = mmkVar6.p;
                                    nudVar.D = f;
                                    nudVar.B = i18;
                                    nudVar.E = mmkVar6.y;
                                    nudVar.F = mmkVar6.z;
                                    nudVar.G = xz4Var11111116;
                                } else if (!"application/x-subrip".equals(str10)) {
                                    throw ParserException.a("Unexpected MIME type.", null);
                                }
                                str12 = mmkVar6.b;
                                if (str12 != null) {
                                    nudVar.b = mmkVar6.b;
                                }
                                nudVar.a = Integer.toString(i41);
                                if (mmkVar6.a) {
                                    str13 = str15;
                                } else {
                                    str13 = "video/x-matroska";
                                }
                                nudVar.n = b4l.n(str13);
                                nudVar.o = b4l.n(str10);
                                nudVar.p = i11;
                                nudVar.d = mmkVar6.c0;
                                nudVar.e = i41111111111111111111111111111112;
                                nudVar.r = listSingletonList;
                                nudVar.k = str7;
                                nudVar.s = mmkVar6.n;
                                mmkVar6.e0 = new a(nudVar);
                                nmkVar = nmkVar;
                                mmkVar6.d0 = nmkVar.q0.I(mmkVar6.d, mmkVar6.f);
                                sparseArray2.put(mmkVar6.d, mmkVar6);
                                break;
                            case 32:
                                i41 = i41;
                                str15 = "video/webm";
                                str17 = "audio/eac3";
                                str5 = str17;
                                iD = -1;
                                i3 = -1;
                                i7 = -1;
                                i9 = -1;
                                i4 = -1;
                                i5 = -1;
                                i10 = -1;
                                str7 = null;
                                listSingletonList = null;
                                if (mmkVar6.P != null) {
                                    i11 = i3;
                                    i860VarA = i860.a(new lop(mmkVar6.P));
                                    if (i860VarA != null) {
                                        str10 = "video/dolby-vision";
                                        str7 = i860VarA.b;
                                    }
                                    boolean z11111119 = mmkVar6.b0;
                                    if (mmkVar6.a0) {
                                        i12 = 2;
                                    } else {
                                        i12 = 0;
                                    }
                                    int i41111111111111111111111111111116 = (z11111119 ? 1 : 0) | i12;
                                    nudVar = new nud();
                                    if (b4l.i(str10)) {
                                        nudVar.I = mmkVar6.Q;
                                        nudVar.J = mmkVar6.S;
                                        nudVar.K = mmkVar6.T;
                                        nudVar.L = iD;
                                    } else if (b4l.m(str10)) {
                                        if (mmkVar6.t == 0) {
                                            i20 = mmkVar6.r;
                                            i13 = -1;
                                            if (i20 == -1) {
                                                i20 = mmkVar6.o;
                                            }
                                            mmkVar6.r = i20;
                                            i21 = mmkVar6.s;
                                            if (i21 == -1) {
                                                i21 = mmkVar6.p;
                                            }
                                            mmkVar6.s = i21;
                                        } else {
                                            i13 = -1;
                                        }
                                        i14 = mmkVar6.r;
                                        if (i14 != i13) {
                                            f = -1.0f;
                                        } else {
                                            f = -1.0f;
                                        }
                                        if (i4 == -1) {
                                            if (i9 == -1) {
                                                i4 = mmkVar6.A;
                                                i5 = mmkVar6.B;
                                                i9 = mmkVar6.C;
                                            } else {
                                                i4 = mmkVar6.A;
                                                i5 = mmkVar6.B;
                                                i9 = mmkVar6.C;
                                            }
                                        }
                                        int i41111111111111111111111111111117 = i9;
                                        int i41111111111111111111111111111118 = i4;
                                        int i41111111111111111111111111111119 = i5;
                                        if (i7 != -1) {
                                            i15 = i7;
                                        } else {
                                            i15 = 8;
                                        }
                                        if (i10 != -1) {
                                            i17 = i10;
                                        } else {
                                            i16 = mmkVar6.q;
                                            if (i16 != -1) {
                                                i17 = i16;
                                            } else {
                                                i17 = 8;
                                            }
                                        }
                                        if (mmkVar6.F != -1.0f) {
                                            bArr = null;
                                        } else {
                                            bArr = null;
                                        }
                                        xz4 xz4Var11111117 = new xz4(i41111111111111111111111111111118, i41111111111111111111111111111117, i41111111111111111111111111111119, bArr, i15, i17);
                                        str11 = mmkVar6.b;
                                        if (str11 == null) {
                                            iIntValue = -1;
                                        } else {
                                            iIntValue = -1;
                                        }
                                        if (mmkVar6.u == 0) {
                                            i18 = iIntValue;
                                        } else {
                                            i18 = iIntValue;
                                        }
                                        nudVar.v = mmkVar6.o;
                                        nudVar.w = mmkVar6.p;
                                        nudVar.D = f;
                                        nudVar.B = i18;
                                        nudVar.E = mmkVar6.y;
                                        nudVar.F = mmkVar6.z;
                                        nudVar.G = xz4Var11111117;
                                    } else if (!"application/x-subrip".equals(str10)) {
                                        throw ParserException.a("Unexpected MIME type.", null);
                                    }
                                    str12 = mmkVar6.b;
                                    if (str12 != null) {
                                        nudVar.b = mmkVar6.b;
                                    }
                                    nudVar.a = Integer.toString(i41);
                                    if (mmkVar6.a) {
                                        str13 = str15;
                                    } else {
                                        str13 = "video/x-matroska";
                                    }
                                    nudVar.n = b4l.n(str13);
                                    nudVar.o = b4l.n(str10);
                                    nudVar.p = i11;
                                    nudVar.d = mmkVar6.c0;
                                    nudVar.e = i41111111111111111111111111111116;
                                    nudVar.r = listSingletonList;
                                    nudVar.k = str7;
                                    nudVar.s = mmkVar6.n;
                                    mmkVar6.e0 = new a(nudVar);
                                    nmkVar = nmkVar;
                                    mmkVar6.d0 = nmkVar.q0.I(mmkVar6.d, mmkVar6.f);
                                    sparseArray2.put(mmkVar6.d, mmkVar6);
                                } else {
                                    i11 = i3;
                                }
                                str10 = str5;
                                boolean z111111110 = mmkVar6.b0;
                                if (mmkVar6.a0) {
                                    i12 = 2;
                                } else {
                                    i12 = 0;
                                }
                                int i411111111111111111111111111111110 = (z111111110 ? 1 : 0) | i12;
                                nudVar = new nud();
                                if (b4l.i(str10)) {
                                    nudVar.I = mmkVar6.Q;
                                    nudVar.J = mmkVar6.S;
                                    nudVar.K = mmkVar6.T;
                                    nudVar.L = iD;
                                } else if (b4l.m(str10)) {
                                    if (mmkVar6.t == 0) {
                                        i20 = mmkVar6.r;
                                        i13 = -1;
                                        if (i20 == -1) {
                                            i20 = mmkVar6.o;
                                        }
                                        mmkVar6.r = i20;
                                        i21 = mmkVar6.s;
                                        if (i21 == -1) {
                                            i21 = mmkVar6.p;
                                        }
                                        mmkVar6.s = i21;
                                    } else {
                                        i13 = -1;
                                    }
                                    i14 = mmkVar6.r;
                                    if (i14 != i13) {
                                        f = -1.0f;
                                    } else {
                                        f = -1.0f;
                                    }
                                    if (i4 == -1) {
                                        if (i9 == -1) {
                                            i4 = mmkVar6.A;
                                            i5 = mmkVar6.B;
                                            i9 = mmkVar6.C;
                                        } else {
                                            i4 = mmkVar6.A;
                                            i5 = mmkVar6.B;
                                            i9 = mmkVar6.C;
                                        }
                                    }
                                    int i411111111111111111111111111111111 = i9;
                                    int i411111111111111111111111111111112 = i4;
                                    int i411111111111111111111111111111113 = i5;
                                    if (i7 != -1) {
                                        i15 = i7;
                                    } else {
                                        i15 = 8;
                                    }
                                    if (i10 != -1) {
                                        i17 = i10;
                                    } else {
                                        i16 = mmkVar6.q;
                                        if (i16 != -1) {
                                            i17 = i16;
                                        } else {
                                            i17 = 8;
                                        }
                                    }
                                    if (mmkVar6.F != -1.0f) {
                                        bArr = null;
                                    } else {
                                        bArr = null;
                                    }
                                    xz4 xz4Var11111118 = new xz4(i411111111111111111111111111111112, i411111111111111111111111111111111, i411111111111111111111111111111113, bArr, i15, i17);
                                    str11 = mmkVar6.b;
                                    if (str11 == null) {
                                        iIntValue = -1;
                                    } else {
                                        iIntValue = -1;
                                    }
                                    if (mmkVar6.u == 0) {
                                        i18 = iIntValue;
                                    } else {
                                        i18 = iIntValue;
                                    }
                                    nudVar.v = mmkVar6.o;
                                    nudVar.w = mmkVar6.p;
                                    nudVar.D = f;
                                    nudVar.B = i18;
                                    nudVar.E = mmkVar6.y;
                                    nudVar.F = mmkVar6.z;
                                    nudVar.G = xz4Var11111118;
                                } else if (!"application/x-subrip".equals(str10)) {
                                    throw ParserException.a("Unexpected MIME type.", null);
                                }
                                str12 = mmkVar6.b;
                                if (str12 != null) {
                                    nudVar.b = mmkVar6.b;
                                }
                                nudVar.a = Integer.toString(i41);
                                if (mmkVar6.a) {
                                    str13 = str15;
                                } else {
                                    str13 = "video/x-matroska";
                                }
                                nudVar.n = b4l.n(str13);
                                nudVar.o = b4l.n(str10);
                                nudVar.p = i11;
                                nudVar.d = mmkVar6.c0;
                                nudVar.e = i411111111111111111111111111111110;
                                nudVar.r = listSingletonList;
                                nudVar.k = str7;
                                nudVar.s = mmkVar6.n;
                                mmkVar6.e0 = new a(nudVar);
                                nmkVar = nmkVar;
                                mmkVar6.d0 = nmkVar.q0.I(mmkVar6.d, mmkVar6.f);
                                sparseArray2.put(mmkVar6.d, mmkVar6);
                                break;
                            case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                                i41 = i41;
                                str15 = "video/webm";
                                listZ = Collections.singletonList(mmkVar6.a(str16));
                                int i71 = mmkVar6.R;
                                String str22 = va20.a;
                                iD2 = va20.D(i71, ByteOrder.LITTLE_ENDIAN);
                                str17 = "audio/flac";
                                if (iD2 == 0) {
                                    listSingletonList = listZ;
                                    str5 = str17;
                                    iD = -1;
                                } else {
                                    nmkVar = nmkVar;
                                    listSingletonList = listZ;
                                    sparseArray2 = sparseArray2;
                                    iD = iD2;
                                    str5 = str17;
                                }
                                i3 = -1;
                                i7 = -1;
                                i9 = -1;
                                i4 = -1;
                                i5 = -1;
                                i10 = -1;
                                str7 = null;
                                if (mmkVar6.P != null) {
                                    i11 = i3;
                                    i860VarA = i860.a(new lop(mmkVar6.P));
                                    if (i860VarA != null) {
                                        str10 = "video/dolby-vision";
                                        str7 = i860VarA.b;
                                    }
                                    boolean z111111111 = mmkVar6.b0;
                                    if (mmkVar6.a0) {
                                        i12 = 2;
                                    } else {
                                        i12 = 0;
                                    }
                                    int i411111111111111111111111111111114 = (z111111111 ? 1 : 0) | i12;
                                    nudVar = new nud();
                                    if (b4l.i(str10)) {
                                        nudVar.I = mmkVar6.Q;
                                        nudVar.J = mmkVar6.S;
                                        nudVar.K = mmkVar6.T;
                                        nudVar.L = iD;
                                    } else if (b4l.m(str10)) {
                                        if (mmkVar6.t == 0) {
                                            i20 = mmkVar6.r;
                                            i13 = -1;
                                            if (i20 == -1) {
                                                i20 = mmkVar6.o;
                                            }
                                            mmkVar6.r = i20;
                                            i21 = mmkVar6.s;
                                            if (i21 == -1) {
                                                i21 = mmkVar6.p;
                                            }
                                            mmkVar6.s = i21;
                                        } else {
                                            i13 = -1;
                                        }
                                        i14 = mmkVar6.r;
                                        if (i14 != i13) {
                                            f = -1.0f;
                                        } else {
                                            f = -1.0f;
                                        }
                                        if (i4 == -1) {
                                            if (i9 == -1) {
                                                i4 = mmkVar6.A;
                                                i5 = mmkVar6.B;
                                                i9 = mmkVar6.C;
                                            } else {
                                                i4 = mmkVar6.A;
                                                i5 = mmkVar6.B;
                                                i9 = mmkVar6.C;
                                            }
                                        }
                                        int i411111111111111111111111111111115 = i9;
                                        int i411111111111111111111111111111116 = i4;
                                        int i411111111111111111111111111111117 = i5;
                                        if (i7 != -1) {
                                            i15 = i7;
                                        } else {
                                            i15 = 8;
                                        }
                                        if (i10 != -1) {
                                            i17 = i10;
                                        } else {
                                            i16 = mmkVar6.q;
                                            if (i16 != -1) {
                                                i17 = i16;
                                            } else {
                                                i17 = 8;
                                            }
                                        }
                                        if (mmkVar6.F != -1.0f) {
                                            bArr = null;
                                        } else {
                                            bArr = null;
                                        }
                                        xz4 xz4Var11111119 = new xz4(i411111111111111111111111111111116, i411111111111111111111111111111115, i411111111111111111111111111111117, bArr, i15, i17);
                                        str11 = mmkVar6.b;
                                        if (str11 == null) {
                                            iIntValue = -1;
                                        } else {
                                            iIntValue = -1;
                                        }
                                        if (mmkVar6.u == 0) {
                                            i18 = iIntValue;
                                        } else {
                                            i18 = iIntValue;
                                        }
                                        nudVar.v = mmkVar6.o;
                                        nudVar.w = mmkVar6.p;
                                        nudVar.D = f;
                                        nudVar.B = i18;
                                        nudVar.E = mmkVar6.y;
                                        nudVar.F = mmkVar6.z;
                                        nudVar.G = xz4Var11111119;
                                    } else if (!"application/x-subrip".equals(str10)) {
                                        throw ParserException.a("Unexpected MIME type.", null);
                                    }
                                    str12 = mmkVar6.b;
                                    if (str12 != null) {
                                        nudVar.b = mmkVar6.b;
                                    }
                                    nudVar.a = Integer.toString(i41);
                                    if (mmkVar6.a) {
                                        str13 = str15;
                                    } else {
                                        str13 = "video/x-matroska";
                                    }
                                    nudVar.n = b4l.n(str13);
                                    nudVar.o = b4l.n(str10);
                                    nudVar.p = i11;
                                    nudVar.d = mmkVar6.c0;
                                    nudVar.e = i411111111111111111111111111111114;
                                    nudVar.r = listSingletonList;
                                    nudVar.k = str7;
                                    nudVar.s = mmkVar6.n;
                                    mmkVar6.e0 = new a(nudVar);
                                    nmkVar = nmkVar;
                                    mmkVar6.d0 = nmkVar.q0.I(mmkVar6.d, mmkVar6.f);
                                    sparseArray2.put(mmkVar6.d, mmkVar6);
                                } else {
                                    i11 = i3;
                                }
                                str10 = str5;
                                boolean z111111112 = mmkVar6.b0;
                                if (mmkVar6.a0) {
                                    i12 = 2;
                                } else {
                                    i12 = 0;
                                }
                                int i411111111111111111111111111111118 = (z111111112 ? 1 : 0) | i12;
                                nudVar = new nud();
                                if (b4l.i(str10)) {
                                    nudVar.I = mmkVar6.Q;
                                    nudVar.J = mmkVar6.S;
                                    nudVar.K = mmkVar6.T;
                                    nudVar.L = iD;
                                } else if (b4l.m(str10)) {
                                    if (mmkVar6.t == 0) {
                                        i20 = mmkVar6.r;
                                        i13 = -1;
                                        if (i20 == -1) {
                                            i20 = mmkVar6.o;
                                        }
                                        mmkVar6.r = i20;
                                        i21 = mmkVar6.s;
                                        if (i21 == -1) {
                                            i21 = mmkVar6.p;
                                        }
                                        mmkVar6.s = i21;
                                    } else {
                                        i13 = -1;
                                    }
                                    i14 = mmkVar6.r;
                                    if (i14 != i13) {
                                        f = -1.0f;
                                    } else {
                                        f = -1.0f;
                                    }
                                    if (i4 == -1) {
                                        if (i9 == -1) {
                                            i4 = mmkVar6.A;
                                            i5 = mmkVar6.B;
                                            i9 = mmkVar6.C;
                                        } else {
                                            i4 = mmkVar6.A;
                                            i5 = mmkVar6.B;
                                            i9 = mmkVar6.C;
                                        }
                                    }
                                    int i411111111111111111111111111111119 = i9;
                                    int i4111111111111111111111111111111110 = i4;
                                    int i4111111111111111111111111111111111 = i5;
                                    if (i7 != -1) {
                                        i15 = i7;
                                    } else {
                                        i15 = 8;
                                    }
                                    if (i10 != -1) {
                                        i17 = i10;
                                    } else {
                                        i16 = mmkVar6.q;
                                        if (i16 != -1) {
                                            i17 = i16;
                                        } else {
                                            i17 = 8;
                                        }
                                    }
                                    if (mmkVar6.F != -1.0f) {
                                        bArr = null;
                                    } else {
                                        bArr = null;
                                    }
                                    xz4 xz4Var111111110 = new xz4(i4111111111111111111111111111111110, i411111111111111111111111111111119, i4111111111111111111111111111111111, bArr, i15, i17);
                                    str11 = mmkVar6.b;
                                    if (str11 == null) {
                                        iIntValue = -1;
                                    } else {
                                        iIntValue = -1;
                                    }
                                    if (mmkVar6.u == 0) {
                                        i18 = iIntValue;
                                    } else {
                                        i18 = iIntValue;
                                    }
                                    nudVar.v = mmkVar6.o;
                                    nudVar.w = mmkVar6.p;
                                    nudVar.D = f;
                                    nudVar.B = i18;
                                    nudVar.E = mmkVar6.y;
                                    nudVar.F = mmkVar6.z;
                                    nudVar.G = xz4Var111111110;
                                } else if (!"application/x-subrip".equals(str10)) {
                                    throw ParserException.a("Unexpected MIME type.", null);
                                }
                                str12 = mmkVar6.b;
                                if (str12 != null) {
                                    nudVar.b = mmkVar6.b;
                                }
                                nudVar.a = Integer.toString(i41);
                                if (mmkVar6.a) {
                                    str13 = str15;
                                } else {
                                    str13 = "video/x-matroska";
                                }
                                nudVar.n = b4l.n(str13);
                                nudVar.o = b4l.n(str10);
                                nudVar.p = i11;
                                nudVar.d = mmkVar6.c0;
                                nudVar.e = i411111111111111111111111111111118;
                                nudVar.r = listSingletonList;
                                nudVar.k = str7;
                                nudVar.s = mmkVar6.n;
                                mmkVar6.e0 = new a(nudVar);
                                nmkVar = nmkVar;
                                mmkVar6.d0 = nmkVar.q0.I(mmkVar6.d, mmkVar6.f);
                                sparseArray2.put(mmkVar6.d, mmkVar6);
                                break;
                            case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                                ArrayList arrayList4 = new ArrayList(3);
                                arrayList4.add(mmkVar6.a(mmkVar6.c));
                                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
                                ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                                arrayList4.add(byteBufferAllocate.order(byteOrder).putLong(mmkVar6.U).array());
                                arrayList4.add(ByteBuffer.allocate(8).order(byteOrder).putLong(mmkVar6.V).array());
                                str3 = "audio/opus";
                                listSingletonList = arrayList4;
                                i3 = 5760;
                                str5 = str3;
                                iD = -1;
                                i7 = -1;
                                i9 = -1;
                                i4 = -1;
                                i5 = -1;
                                i10 = -1;
                                str7 = null;
                                if (mmkVar6.P != null) {
                                    i11 = i3;
                                    i860VarA = i860.a(new lop(mmkVar6.P));
                                    if (i860VarA != null) {
                                        str10 = "video/dolby-vision";
                                        str7 = i860VarA.b;
                                    }
                                    boolean z111111113 = mmkVar6.b0;
                                    if (mmkVar6.a0) {
                                        i12 = 2;
                                    } else {
                                        i12 = 0;
                                    }
                                    int i4111111111111111111111111111111112 = (z111111113 ? 1 : 0) | i12;
                                    nudVar = new nud();
                                    if (b4l.i(str10)) {
                                        nudVar.I = mmkVar6.Q;
                                        nudVar.J = mmkVar6.S;
                                        nudVar.K = mmkVar6.T;
                                        nudVar.L = iD;
                                    } else if (b4l.m(str10)) {
                                        if (mmkVar6.t == 0) {
                                            i20 = mmkVar6.r;
                                            i13 = -1;
                                            if (i20 == -1) {
                                                i20 = mmkVar6.o;
                                            }
                                            mmkVar6.r = i20;
                                            i21 = mmkVar6.s;
                                            if (i21 == -1) {
                                                i21 = mmkVar6.p;
                                            }
                                            mmkVar6.s = i21;
                                        } else {
                                            i13 = -1;
                                        }
                                        i14 = mmkVar6.r;
                                        if (i14 != i13) {
                                            f = -1.0f;
                                        } else {
                                            f = -1.0f;
                                        }
                                        if (i4 == -1) {
                                            if (i9 == -1) {
                                                i4 = mmkVar6.A;
                                                i5 = mmkVar6.B;
                                                i9 = mmkVar6.C;
                                            } else {
                                                i4 = mmkVar6.A;
                                                i5 = mmkVar6.B;
                                                i9 = mmkVar6.C;
                                            }
                                        }
                                        int i4111111111111111111111111111111113 = i9;
                                        int i4111111111111111111111111111111114 = i4;
                                        int i4111111111111111111111111111111115 = i5;
                                        if (i7 != -1) {
                                            i15 = i7;
                                        } else {
                                            i15 = 8;
                                        }
                                        if (i10 != -1) {
                                            i17 = i10;
                                        } else {
                                            i16 = mmkVar6.q;
                                            if (i16 != -1) {
                                                i17 = i16;
                                            } else {
                                                i17 = 8;
                                            }
                                        }
                                        if (mmkVar6.F != -1.0f) {
                                            bArr = null;
                                        } else {
                                            bArr = null;
                                        }
                                        xz4 xz4Var111111111 = new xz4(i4111111111111111111111111111111114, i4111111111111111111111111111111113, i4111111111111111111111111111111115, bArr, i15, i17);
                                        str11 = mmkVar6.b;
                                        if (str11 == null) {
                                            iIntValue = -1;
                                        } else {
                                            iIntValue = -1;
                                        }
                                        if (mmkVar6.u == 0) {
                                            i18 = iIntValue;
                                        } else {
                                            i18 = iIntValue;
                                        }
                                        nudVar.v = mmkVar6.o;
                                        nudVar.w = mmkVar6.p;
                                        nudVar.D = f;
                                        nudVar.B = i18;
                                        nudVar.E = mmkVar6.y;
                                        nudVar.F = mmkVar6.z;
                                        nudVar.G = xz4Var111111111;
                                    } else if (!"application/x-subrip".equals(str10)) {
                                        throw ParserException.a("Unexpected MIME type.", null);
                                    }
                                    str12 = mmkVar6.b;
                                    if (str12 != null) {
                                        nudVar.b = mmkVar6.b;
                                    }
                                    nudVar.a = Integer.toString(i41);
                                    if (mmkVar6.a) {
                                        str13 = str15;
                                    } else {
                                        str13 = "video/x-matroska";
                                    }
                                    nudVar.n = b4l.n(str13);
                                    nudVar.o = b4l.n(str10);
                                    nudVar.p = i11;
                                    nudVar.d = mmkVar6.c0;
                                    nudVar.e = i4111111111111111111111111111111112;
                                    nudVar.r = listSingletonList;
                                    nudVar.k = str7;
                                    nudVar.s = mmkVar6.n;
                                    mmkVar6.e0 = new a(nudVar);
                                    nmkVar = nmkVar;
                                    mmkVar6.d0 = nmkVar.q0.I(mmkVar6.d, mmkVar6.f);
                                    sparseArray2.put(mmkVar6.d, mmkVar6);
                                } else {
                                    i11 = i3;
                                }
                                str10 = str5;
                                boolean z111111114 = mmkVar6.b0;
                                if (mmkVar6.a0) {
                                    i12 = 2;
                                } else {
                                    i12 = 0;
                                }
                                int i4111111111111111111111111111111116 = (z111111114 ? 1 : 0) | i12;
                                nudVar = new nud();
                                if (b4l.i(str10)) {
                                    nudVar.I = mmkVar6.Q;
                                    nudVar.J = mmkVar6.S;
                                    nudVar.K = mmkVar6.T;
                                    nudVar.L = iD;
                                } else if (b4l.m(str10)) {
                                    if (mmkVar6.t == 0) {
                                        i20 = mmkVar6.r;
                                        i13 = -1;
                                        if (i20 == -1) {
                                            i20 = mmkVar6.o;
                                        }
                                        mmkVar6.r = i20;
                                        i21 = mmkVar6.s;
                                        if (i21 == -1) {
                                            i21 = mmkVar6.p;
                                        }
                                        mmkVar6.s = i21;
                                    } else {
                                        i13 = -1;
                                    }
                                    i14 = mmkVar6.r;
                                    if (i14 != i13) {
                                        f = -1.0f;
                                    } else {
                                        f = -1.0f;
                                    }
                                    if (i4 == -1) {
                                        if (i9 == -1) {
                                            i4 = mmkVar6.A;
                                            i5 = mmkVar6.B;
                                            i9 = mmkVar6.C;
                                        } else {
                                            i4 = mmkVar6.A;
                                            i5 = mmkVar6.B;
                                            i9 = mmkVar6.C;
                                        }
                                    }
                                    int i4111111111111111111111111111111117 = i9;
                                    int i4111111111111111111111111111111118 = i4;
                                    int i4111111111111111111111111111111119 = i5;
                                    if (i7 != -1) {
                                        i15 = i7;
                                    } else {
                                        i15 = 8;
                                    }
                                    if (i10 != -1) {
                                        i17 = i10;
                                    } else {
                                        i16 = mmkVar6.q;
                                        if (i16 != -1) {
                                            i17 = i16;
                                        } else {
                                            i17 = 8;
                                        }
                                    }
                                    if (mmkVar6.F != -1.0f) {
                                        bArr = null;
                                    } else {
                                        bArr = null;
                                    }
                                    xz4 xz4Var111111112 = new xz4(i4111111111111111111111111111111118, i4111111111111111111111111111111117, i4111111111111111111111111111111119, bArr, i15, i17);
                                    str11 = mmkVar6.b;
                                    if (str11 == null) {
                                        iIntValue = -1;
                                    } else {
                                        iIntValue = -1;
                                    }
                                    if (mmkVar6.u == 0) {
                                        i18 = iIntValue;
                                    } else {
                                        i18 = iIntValue;
                                    }
                                    nudVar.v = mmkVar6.o;
                                    nudVar.w = mmkVar6.p;
                                    nudVar.D = f;
                                    nudVar.B = i18;
                                    nudVar.E = mmkVar6.y;
                                    nudVar.F = mmkVar6.z;
                                    nudVar.G = xz4Var111111112;
                                } else if (!"application/x-subrip".equals(str10)) {
                                    throw ParserException.a("Unexpected MIME type.", null);
                                }
                                str12 = mmkVar6.b;
                                if (str12 != null) {
                                    nudVar.b = mmkVar6.b;
                                }
                                nudVar.a = Integer.toString(i41);
                                if (mmkVar6.a) {
                                    str13 = str15;
                                } else {
                                    str13 = "video/x-matroska";
                                }
                                nudVar.n = b4l.n(str13);
                                nudVar.o = b4l.n(str10);
                                nudVar.p = i11;
                                nudVar.d = mmkVar6.c0;
                                nudVar.e = i4111111111111111111111111111111116;
                                nudVar.r = listSingletonList;
                                nudVar.k = str7;
                                nudVar.s = mmkVar6.n;
                                mmkVar6.e0 = new a(nudVar);
                                nmkVar = nmkVar;
                                mmkVar6.d0 = nmkVar.q0.I(mmkVar6.d, mmkVar6.f);
                                sparseArray2.put(mmkVar6.d, mmkVar6);
                                break;
                            default:
                                throw ParserException.a("Unrecognized codec identifier.", null);
                        }
                        break;
                }
                nmkVar.B = null;
                return true;
            }
            byte b3 = this.c;
            if (b3 == 0) {
                int i72 = 4;
                int i73 = 0;
                long jB = dd20Var.b(d7cVar, true, false, 4);
                if (jB == -2) {
                    d7cVar.l();
                    while (true) {
                        byte[] bArr11 = this.a;
                        d7cVar.J(bArr11, i73, i72);
                        byte b4 = bArr11[i73];
                        int i74 = 0;
                        while (true) {
                            long[] jArr = dd20.d;
                            if (i74 >= i24) {
                                i2 = -1;
                            } else if ((jArr[i74] & ((long) b4)) != 0) {
                                i2 = i74 + 1;
                            } else {
                                i74++;
                                i24 = 8;
                            }
                        }
                        if (i2 != -1 && i2 <= 4) {
                            iA = (int) dd20.a(bArr11, i2, false);
                            Object obj = ((ecf) this.g).c;
                            if (iA == 357149030 || iA == 272869232 || iA == 524531317 || iA == 475249515 || iA == 374648427) {
                            }
                        }
                        d7cVar.H(1);
                        i72 = 4;
                        i73 = 0;
                        i24 = 8;
                    }
                    d7cVar.H(i2);
                    jB = iA;
                }
                z = true;
                if (jB == -1) {
                    return false;
                }
                z2 = false;
                this.d = (int) jB;
                this.c = (byte) 1;
                b3 = 1;
            } else {
                z = true;
                z2 = false;
            }
            if (b3 == z) {
                this.e = dd20Var.b(d7cVar, z2, z, 8);
                this.c = (byte) 2;
            }
            ecf ecfVar2 = (ecf) this.g;
            int i75 = this.d;
            Object obj2 = ecfVar2.c;
            switch (i75) {
                case 128:
                case 143:
                case SyslogConstants.LOG_LOCAL4 /* 160 */:
                case 166:
                case 174:
                case 182:
                case 183:
                case 187:
                case 224:
                case 225:
                case 16868:
                case 17849:
                case 18407:
                case 19899:
                case 20532:
                case 20533:
                case 21936:
                case 21968:
                case 25152:
                case 28032:
                case 30113:
                case 30320:
                case 272869232:
                case 290298740:
                case 357149030:
                case 374648427:
                case 408125543:
                case 440786851:
                case 475249515:
                case 524531317:
                    i = 1;
                    break;
                case 131:
                case SyslogConstants.LOG_LOCAL1 /* 136 */:
                case 137:
                case 145:
                case 146:
                case SyslogConstants.LOG_LOCAL3 /* 152 */:
                case 155:
                case 159:
                case SyslogConstants.LOG_LOCAL6 /* 176 */:
                case 179:
                case 186:
                case 215:
                case 231:
                case 238:
                case 240:
                case 241:
                case 247:
                case 251:
                case 16871:
                case 16980:
                case 17029:
                case 17143:
                case 18401:
                case 18408:
                case 20529:
                case 20530:
                case 21420:
                case 21432:
                case 21680:
                case 21682:
                case 21690:
                case 21930:
                case 21938:
                case 21945:
                case 21946:
                case 21947:
                case 21948:
                case 21949:
                case 21998:
                case 22186:
                case 22203:
                case 25188:
                case 29636:
                case 29637:
                case 30114:
                case 30321:
                case 2352003:
                case 2807729:
                    i = 2;
                    break;
                case 133:
                case 134:
                case 17026:
                case 17276:
                case 21358:
                case 2274716:
                    i = 3;
                    break;
                case 161:
                case 163:
                case 165:
                case 16877:
                case 16981:
                case 18402:
                case 21419:
                case 25506:
                case 30322:
                    i = 4;
                    break;
                case 181:
                case 17545:
                case 21969:
                case 21970:
                case 21971:
                case 21972:
                case 21973:
                case 21974:
                case 21975:
                case 21976:
                case 21977:
                case 21978:
                case 30323:
                case 30324:
                case 30325:
                    i = 5;
                    break;
                default:
                    i = 0;
                    break;
            }
            if (i != 0) {
                if (i == 1) {
                    long position = d7cVar.getPosition();
                    arrayDeque.push(new km8(this.d, this.e + position));
                    ((ecf) this.g).s(position, this.d, this.e);
                    this.c = (byte) 0;
                    return true;
                }
                if (i == 2) {
                    long j5 = this.e;
                    if (j5 <= 8) {
                        ecfVar2.f(i75, b(d7cVar, (int) j5));
                        this.c = (byte) 0;
                        return true;
                    }
                    throw ParserException.a("Invalid integer size: " + this.e, null);
                }
                if (i == 3) {
                    byte b5 = 0;
                    long j6 = this.e;
                    if (j6 > 2147483647L) {
                        throw ParserException.a("String element size: " + this.e, null);
                    }
                    int i76 = (int) j6;
                    if (i76 == 0) {
                        str = "";
                    } else {
                        byte[] bArr12 = new byte[i76];
                        d7cVar.readFully(bArr12, 0, i76);
                        while (i76 > 0 && bArr12[i76 - 1] == 0) {
                            i76--;
                        }
                        b5 = 0;
                        str = new String(bArr12, 0, i76);
                    }
                    ecfVar2.t(i75, str);
                    this.c = b5;
                    return true;
                }
                if (i == 4) {
                    ecfVar2.b(i75, (int) this.e, d7cVar);
                    this.c = (byte) 0;
                    return true;
                }
                if (i != 5) {
                    throw ParserException.a("Invalid element type " + i, null);
                }
                long j7 = this.e;
                if (j7 != 4 && j7 != 8) {
                    throw ParserException.a("Invalid float size: " + this.e, null);
                }
                int i77 = (int) j7;
                long jB2 = b(d7cVar, i77);
                double dIntBitsToFloat = i77 == 4 ? Float.intBitsToFloat((int) jB2) : Double.longBitsToDouble(jB2);
                nmk nmkVar2 = (nmk) ecfVar2.c;
                if (i75 == 181) {
                    nmkVar2.h(i75);
                    nmkVar2.B.T = (int) dIntBitsToFloat;
                } else if (i75 != 17545) {
                    switch (i75) {
                        case 21969:
                            nmkVar2.h(i75);
                            nmkVar2.B.F = (float) dIntBitsToFloat;
                            break;
                        case 21970:
                            nmkVar2.h(i75);
                            nmkVar2.B.G = (float) dIntBitsToFloat;
                            break;
                        case 21971:
                            nmkVar2.h(i75);
                            nmkVar2.B.H = (float) dIntBitsToFloat;
                            break;
                        case 21972:
                            nmkVar2.h(i75);
                            nmkVar2.B.I = (float) dIntBitsToFloat;
                            break;
                        case 21973:
                            nmkVar2.h(i75);
                            nmkVar2.B.J = (float) dIntBitsToFloat;
                            break;
                        case 21974:
                            nmkVar2.h(i75);
                            nmkVar2.B.K = (float) dIntBitsToFloat;
                            break;
                        case 21975:
                            nmkVar2.h(i75);
                            nmkVar2.B.L = (float) dIntBitsToFloat;
                            break;
                        case 21976:
                            nmkVar2.h(i75);
                            nmkVar2.B.M = (float) dIntBitsToFloat;
                            break;
                        case 21977:
                            nmkVar2.h(i75);
                            nmkVar2.B.N = (float) dIntBitsToFloat;
                            break;
                        case 21978:
                            nmkVar2.h(i75);
                            nmkVar2.B.O = (float) dIntBitsToFloat;
                            break;
                        default:
                            switch (i75) {
                                case 30323:
                                    nmkVar2.h(i75);
                                    nmkVar2.B.v = (float) dIntBitsToFloat;
                                    break;
                                case 30324:
                                    nmkVar2.h(i75);
                                    nmkVar2.B.w = (float) dIntBitsToFloat;
                                    break;
                                case 30325:
                                    nmkVar2.h(i75);
                                    nmkVar2.B.x = (float) dIntBitsToFloat;
                                    break;
                            }
                            break;
                    }
                } else {
                    nmkVar2.w = (long) dIntBitsToFloat;
                }
                this.c = (byte) 0;
                return true;
            }
            d7cVar.H((int) this.e);
            this.c = (byte) 0;
        }
    }

    public long b(d7c d7cVar, int i) {
        byte[] bArr = this.a;
        d7cVar.readFully(bArr, 0, i);
        long j = 0;
        for (int i2 = 0; i2 < i; i2++) {
            j = (j << 8) | ((long) (bArr[i2] & 255));
        }
        return j;
    }

    public long c(ds30 ds30Var, int i) {
        byte[] bArr = this.a;
        ds30Var.D(bArr, 0, i);
        long j = 0;
        for (int i2 = 0; i2 < i; i2++) {
            j = (j << 8) | ((long) (bArr[i2] & 255));
        }
        return j;
    }
}
