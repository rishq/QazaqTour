package defpackage;

import android.util.Pair;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.ParserException;
import androidx.media3.common.a;
import ch.qos.logback.core.net.SyslogConstants;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class dk3 {
    public static final byte[] a;

    static {
        String str = va20.a;
        a = "OpusHead".getBytes(StandardCharsets.UTF_8);
    }

    public static void a(lop lopVar) {
        int i = lopVar.b;
        lopVar.N(4);
        if (lopVar.m() != 1751411826) {
            i += 4;
        }
        lopVar.M(i);
    }

    /* JADX WARN: Code duplicated, block: B:195:0x03d5  */
    /* JADX WARN: Code duplicated, block: B:264:0x056f  */
    /* JADX WARN: Code duplicated, block: B:276:0x0596  */
    /* JADX WARN: Code duplicated, block: B:282:0x05a3  */
    /* JADX WARN: Code duplicated, block: B:356:0x06a6  */
    /* JADX WARN: Code duplicated, block: B:88:0x0164  */
    public static void b(lop lopVar, int i, int i2, int i3, int i4, String str, boolean z, DrmInitData drmInitData, zj3 zj3Var, int i5) throws ParserException {
        int iG;
        int iM;
        int iRound;
        int iD;
        int iA;
        DrmInitData drmInitDataA;
        String str2;
        String str3;
        int i6;
        String str4;
        int i7;
        String str5;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int iG2;
        int i17;
        boolean z2;
        boolean z3;
        int i18;
        int i19;
        boolean zF;
        int i20;
        int iG3;
        String str6;
        lop lopVar2 = lopVar;
        int iIntValue = i;
        int i21 = i3;
        int[] iArr = ta20.g;
        int[] iArr2 = ta20.e;
        lopVar2.M(i2 + 16);
        if (z) {
            iG = lopVar2.G();
            lopVar2.N(6);
        } else {
            lopVar2.N(8);
            iG = 0;
        }
        int i22 = 4;
        int i23 = 2;
        if (iG == 0 || iG == 1) {
            i22 = 4;
            int iG4 = lopVar2.G();
            lopVar2.N(6);
            int iA2 = lopVar2.A();
            lopVar2.M(lopVar2.b - 4);
            iM = lopVar2.m();
            if (iG == 1) {
                lopVar2.N(16);
            }
            iRound = iA2;
            iD = iG4;
            iA = -1;
        } else {
            if (iG != 2) {
                return;
            }
            lopVar2.N(16);
            iRound = (int) Math.round(Double.longBitsToDouble(lopVar2.t()));
            iD = lopVar2.D();
            lopVar2.N(4);
            int iD2 = lopVar2.D();
            int iD3 = lopVar2.D();
            boolean z4 = (iD3 & 1) != 0;
            boolean z5 = (iD3 & 2) != 0;
            iA = z4 ? va20.A(iD2, z5 ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN) : va20.D(iD2, z5 ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
            if (iA == 0) {
                iA = -1;
            }
            lopVar2.N(8);
            iM = 0;
        }
        if (iIntValue == 1767992678) {
            iRound = -1;
            iD = -1;
        } else {
            if (iIntValue != 1935764850) {
                iRound = iIntValue == 1935767394 ? 16000 : 8000;
            }
            iD = 1;
        }
        int i24 = lopVar2.b;
        if (iIntValue == 1701733217) {
            Pair pairH = h(lopVar2, i2, i21);
            if (pairH != null) {
                iIntValue = ((Integer) pairH.first).intValue();
                drmInitDataA = drmInitData == null ? null : drmInitData.a(((ebz) pairH.second).b);
                ((ebz[]) zj3Var.c)[i5] = (ebz) pairH.second;
            } else {
                drmInitDataA = drmInitData;
            }
            lopVar2.M(i24);
        } else {
            drmInitDataA = drmInitData;
        }
        String str7 = "audio/mhm1";
        if (iIntValue == 1633889587) {
            str2 = "audio/ac3";
        } else if (iIntValue == 1700998451) {
            str2 = "audio/eac3";
        } else if (iIntValue == 1633889588) {
            str2 = "audio/ac4";
        } else if (iIntValue == 1685353315) {
            str2 = "audio/vnd.dts";
        } else if (iIntValue == 1685353320 || iIntValue == 1685353324) {
            str2 = "audio/vnd.dts.hd";
        } else if (iIntValue == 1685353317) {
            str2 = "audio/vnd.dts.hd;profile=lbr";
        } else if (iIntValue == 1685353336) {
            str2 = "audio/vnd.dts.uhd;profile=p2";
        } else if (iIntValue == 1935764850) {
            str2 = "audio/3gpp";
        } else if (iIntValue == 1935767394) {
            str2 = "audio/amr-wb";
        } else if (iIntValue != 1936684916) {
            if (iIntValue == 1953984371) {
                iA = 268435456;
            } else if (iIntValue == 1819304813) {
                if (iA == -1) {
                    iA = i23;
                }
            } else if (iIntValue == 778924082 || iIntValue == 778924083) {
                str2 = "audio/mpeg";
            } else if (iIntValue == 1835557169) {
                str2 = "audio/mha1";
            } else if (iIntValue == 1835560241) {
                str2 = "audio/mhm1";
            } else if (iIntValue == 1634492771) {
                str2 = "audio/alac";
            } else if (iIntValue == 1634492791) {
                str2 = "audio/g711-alaw";
            } else if (iIntValue == 1970037111) {
                str2 = "audio/g711-mlaw";
            } else if (iIntValue == 1332770163) {
                str2 = "audio/opus";
            } else if (iIntValue == 1716281667) {
                str2 = "audio/flac";
            } else if (iIntValue == 1835823201) {
                str2 = "audio/true-hd";
            } else {
                str2 = iIntValue == 1767992678 ? "audio/iamf" : null;
            }
            str2 = "audio/raw";
        } else {
            iA = i23;
            str2 = "audio/raw";
        }
        xj3 xj3VarC = null;
        String str8 = null;
        List listZ = null;
        vj3 vj3Var = null;
        while (i24 - i2 < i21) {
            lopVar2.M(i24);
            int iM2 = lopVar2.m();
            int i25 = iA;
            fos.s("childAtomSize must be positive", iM2 > 0);
            int iM3 = lopVar2.m();
            String str9 = str8;
            if (iM3 == 1835557187) {
                lopVar2.M(i24 + 8);
                lopVar2.N(1);
                int iZ = lopVar2.z();
                lopVar2.N(1);
                String str10 = Objects.equals(str2, str7) ? String.format("mhm1.%02X", Integer.valueOf(iZ)) : String.format("mha1.%02X", Integer.valueOf(iZ));
                int iG5 = lopVar2.G();
                byte[] bArr = new byte[iG5];
                str9 = str10;
                lopVar2.k(bArr, 0, iG5);
                listZ = listZ == null ? sfg.z(bArr) : sfg.A(bArr, (byte[]) listZ.get(0));
            } else if (iM3 == 1835557200) {
                lopVar2.M(i24 + 8);
                int iZ2 = lopVar2.z();
                if (iZ2 > 0) {
                    byte[] bArr2 = new byte[iZ2];
                    lopVar2.k(bArr2, 0, iZ2);
                    listZ = listZ == null ? sfg.z(bArr2) : sfg.A((byte[]) listZ.get(0), bArr2);
                }
            } else {
                if (iM3 == 1702061171 || (z && iM3 == 2002876005)) {
                    String str11 = str2;
                    List list = listZ;
                    int i26 = iM2;
                    str3 = str7;
                    int i27 = i24;
                    iRound = iRound;
                    int i28 = iD;
                    iIntValue = iIntValue;
                    if (iM3 == 1702061171) {
                        iM2 = i26;
                        i6 = i27;
                        i24 = i6;
                    } else {
                        i6 = lopVar2.b;
                        i24 = i27;
                        fos.s(null, i6 >= i24);
                        while (true) {
                            iM2 = i26;
                            if (i6 - i24 < iM2) {
                                lopVar2.M(i6);
                                int iM4 = lopVar2.m();
                                fos.s("childAtomSize must be positive", iM4 > 0);
                                if (lopVar2.m() != 1702061171) {
                                    i6 += iM4;
                                    i26 = iM2;
                                }
                            } else {
                                i6 = -1;
                            }
                        }
                    }
                    if (i6 != -1) {
                        xj3VarC = c(i6, lopVar2);
                        str4 = xj3VarC.a;
                        byte[] bArr3 = xj3VarC.b;
                        if (bArr3 != null) {
                            if ("audio/vorbis".equals(str4)) {
                                lfg lfgVar = fq20.a;
                                lop lopVar3 = new lop(bArr3);
                                lopVar3.N(1);
                                int i29 = 0;
                                while (lopVar3.a() > 0 && lopVar3.j() == 255) {
                                    i29 += 255;
                                    lopVar3.N(1);
                                }
                                int iZ3 = lopVar3.z() + i29;
                                int i30 = 0;
                                while (true) {
                                    if (lopVar3.a() > 0) {
                                        i24 = i24;
                                        if (lopVar3.j() == 255) {
                                            i30 += 255;
                                            lopVar3.N(1);
                                            i24 = i24;
                                        }
                                    } else {
                                        i24 = i24;
                                    }
                                }
                                int iZ4 = lopVar3.z() + i30;
                                byte[] bArr4 = new byte[iZ3];
                                int i31 = lopVar3.b;
                                System.arraycopy(bArr3, i31, bArr4, 0, iZ3);
                                int i32 = i31 + iZ3 + iZ4;
                                int length = bArr3.length - i32;
                                byte[] bArr5 = new byte[length];
                                System.arraycopy(bArr3, i32, bArr5, 0, length);
                                iRound = iRound;
                                listZ = sfg.A(bArr4, bArr5);
                                i28 = i28;
                                str8 = str9;
                            } else {
                                i24 = i24;
                                if ("audio/mp4a-latm".equals(str4)) {
                                    o0 o0VarE = wv7.E(new xb4(bArr3, bArr3.length, (byte) 1), false);
                                    iRound = o0VarE.a;
                                    int i33 = o0VarE.b;
                                    str8 = o0VarE.c;
                                    i28 = i33;
                                } else {
                                    i28 = i28;
                                    iRound = iRound;
                                    str8 = str9;
                                }
                                listZ = sfg.z(bArr3);
                            }
                        }
                        i7 = i28;
                        str5 = str4;
                    } else {
                        xj3VarC = xj3VarC;
                        str4 = str11;
                    }
                    listZ = list;
                    str8 = str9;
                    i7 = i28;
                    str5 = str4;
                } else if (iM3 == 1651798644) {
                    lopVar2.M(i24 + 8);
                    lopVar2.N(i22);
                    vj3Var = new vj3((byte) 0, lopVar2.B(), lopVar2.B());
                } else {
                    if (iM3 == 1684103987) {
                        lopVar2.M(i24 + 8);
                        String string = Integer.toString(i4);
                        xb4 xb4Var = new xb4((byte) 1);
                        xb4Var.l(lopVar2);
                        int i34 = iArr2[xb4Var.g(i23)];
                        str5 = str2;
                        xb4Var.o(8);
                        int i35 = iArr[xb4Var.g(3)];
                        int i36 = xb4Var.g(1) != 0 ? i35 + 1 : i35;
                        str3 = str7;
                        int i37 = ta20.h[xb4Var.g(5)] * 1000;
                        xb4Var.c();
                        lopVar2.M(xb4Var.d());
                        nud nudVar = new nud();
                        nudVar.a = string;
                        nudVar.o = b4l.n("audio/ac3");
                        nudVar.I = i36;
                        nudVar.K = i34;
                        nudVar.s = drmInitDataA;
                        nudVar.d = str;
                        nudVar.i = i37;
                        nudVar.j = i37;
                        zj3Var.d = new a(nudVar);
                    } else {
                        str5 = str2;
                        str3 = str7;
                        if (iM3 == 1684366131) {
                            lopVar2.M(i24 + 8);
                            String string2 = Integer.toString(i4);
                            xb4 xb4Var2 = new xb4((byte) 1);
                            xb4Var2.l(lopVar2);
                            int iG6 = xb4Var2.g(13) * 1000;
                            xb4Var2.o(3);
                            int i38 = iArr2[xb4Var2.g(2)];
                            xb4Var2.o(10);
                            int i39 = iArr[xb4Var2.g(3)];
                            if (xb4Var2.g(1) != 0) {
                                i39++;
                            }
                            xb4Var2.o(3);
                            int iG7 = xb4Var2.g(4);
                            xb4Var2.o(1);
                            if (iG7 > 0) {
                                xb4Var2.o(6);
                                if (xb4Var2.g(1) != 0) {
                                    i39 += 2;
                                }
                                xb4Var2.o(1);
                            }
                            int i40 = i39;
                            if (xb4Var2.b() > 7) {
                                xb4Var2.o(7);
                                if (xb4Var2.g(1) != 0) {
                                    str6 = "audio/eac3-joc";
                                } else {
                                    str6 = "audio/eac3";
                                }
                            } else {
                                str6 = "audio/eac3";
                            }
                            xb4Var2.c();
                            lopVar2.M(xb4Var2.d());
                            nud nudVar2 = new nud();
                            nudVar2.a = string2;
                            nudVar2.o = b4l.n(str6);
                            nudVar2.I = i40;
                            nudVar2.K = i38;
                            nudVar2.s = drmInitDataA;
                            nudVar2.d = str;
                            nudVar2.j = iG6;
                            zj3Var.d = new a(nudVar2);
                        } else {
                            listZ = listZ;
                            iM2 = iM2;
                            if (iM3 == 1684103988) {
                                lopVar2.M(i24 + 8);
                                String string3 = Integer.toString(i4);
                                xb4 xb4Var3 = new xb4((byte) 1);
                                xb4Var3.l(lopVar2);
                                int iB = xb4Var3.b();
                                int iG8 = xb4Var3.g(3);
                                if (iG8 > 1) {
                                    throw ParserException.d("Unsupported AC-4 DSI version: " + iG8);
                                }
                                int iG9 = xb4Var3.g(7);
                                int i41 = xb4Var3.f() ? 48000 : 44100;
                                xb4Var3.o(4);
                                int iG10 = xb4Var3.g(9);
                                if (iG9 > 1) {
                                    if (iG8 == 0) {
                                        throw ParserException.d("Invalid AC-4 DSI version: " + iG8);
                                    }
                                    if (xb4Var3.f()) {
                                        xb4Var3.o(16);
                                        if (xb4Var3.f()) {
                                            xb4Var3.o(128);
                                        }
                                    }
                                }
                                if (iG8 == 1) {
                                    if (xb4Var3.b() < 66) {
                                        throw ParserException.d("Invalid AC-4 DSI bitrate.");
                                    }
                                    xb4Var3.o(66);
                                    xb4Var3.c();
                                }
                                s6 s6Var = new s6();
                                s6Var.a = true;
                                s6Var.b = -1;
                                s6Var.c = -1;
                                s6Var.d = true;
                                s6Var.e = 2;
                                s6Var.f = 1;
                                s6Var.g = 0;
                                int i42 = 0;
                                while (true) {
                                    if (i42 < iG10) {
                                        if (iG8 == 0) {
                                            boolean zF2 = xb4Var3.f();
                                            int iG11 = xb4Var3.g(5);
                                            i11 = iRound;
                                            iG2 = xb4Var3.g(5);
                                            i17 = 0;
                                            z2 = false;
                                            z3 = zF2;
                                            i18 = iG11;
                                            i19 = 0;
                                        } else {
                                            int i43 = iG10;
                                            int iG12 = xb4Var3.g(8);
                                            i11 = iRound;
                                            int iG13 = xb4Var3.g(8);
                                            if (iG13 == 255) {
                                                iG13 = xb4Var3.g(16) + iG13;
                                            }
                                            if (iG12 > 2) {
                                                xb4Var3.o(iG13 * 8);
                                                i42++;
                                                iG10 = i43;
                                                iRound = i11;
                                            } else {
                                                int iB2 = (iB - xb4Var3.b()) / 8;
                                                int i44 = iG13;
                                                int iG14 = xb4Var3.g(5);
                                                z2 = iG14 == 31;
                                                i18 = iG14;
                                                iG2 = iG12;
                                                i19 = iB2;
                                                i17 = i44;
                                                z3 = false;
                                            }
                                        }
                                        s6Var.f = iG2;
                                        i12 = iD;
                                        if (z3 || z2 || i18 != 6) {
                                            s6Var.g = xb4Var3.g(3);
                                            if (xb4Var3.f()) {
                                                xb4Var3.o(5);
                                            }
                                            xb4Var3.o(2);
                                            int i45 = 1;
                                            if (iG8 == 1 && (iG2 == 1 || iG2 == 2)) {
                                                xb4Var3.o(2);
                                            }
                                            xb4Var3.o(5);
                                            xb4Var3.o(10);
                                            if (iG8 == 1) {
                                                if (iG2 > 0) {
                                                    s6Var.a = xb4Var3.f();
                                                }
                                                if (s6Var.a) {
                                                    if (iG2 != 1) {
                                                        i20 = 2;
                                                        if (iG2 == 2) {
                                                            iG3 = xb4Var3.g(5);
                                                            if (iG3 >= 0 && iG3 <= 15) {
                                                                s6Var.b = iG3;
                                                            }
                                                            if (iG3 >= 11 || iG3 > 14) {
                                                                i20 = 2;
                                                            } else {
                                                                s6Var.d = xb4Var3.f();
                                                                i20 = 2;
                                                                s6Var.e = xb4Var3.g(2);
                                                            }
                                                        }
                                                    } else {
                                                        iG3 = xb4Var3.g(5);
                                                        if (iG3 >= 0) {
                                                            s6Var.b = iG3;
                                                        }
                                                        if (iG3 >= 11) {
                                                            i20 = 2;
                                                        } else {
                                                            i20 = 2;
                                                        }
                                                    }
                                                    xb4Var3.o(24);
                                                    i45 = 1;
                                                } else {
                                                    i20 = 2;
                                                }
                                                if (iG2 == i45 || iG2 == i20) {
                                                    if (xb4Var3.f() && xb4Var3.f()) {
                                                        xb4Var3.o(i20);
                                                    }
                                                    if (xb4Var3.f()) {
                                                        xb4Var3.n();
                                                        int i46 = 8;
                                                        int iG15 = xb4Var3.g(8);
                                                        int i47 = 0;
                                                        while (i47 < iG15) {
                                                            xb4Var3.o(i46);
                                                            i47++;
                                                            i46 = 8;
                                                        }
                                                    }
                                                }
                                            }
                                            if (!z3 && !z2) {
                                                xb4Var3.n();
                                                if (i18 == 0 || i18 == 1 || i18 == 2) {
                                                    if (iG2 == 0) {
                                                        for (int i48 = 0; i48 < 2; i48++) {
                                                            gn1.O(xb4Var3, s6Var);
                                                        }
                                                    } else {
                                                        for (int i49 = 0; i49 < 2; i49++) {
                                                            gn1.P(xb4Var3, s6Var);
                                                        }
                                                    }
                                                } else if (i18 == 3 || i18 == 4) {
                                                    if (iG2 == 0) {
                                                        for (int i50 = 0; i50 < 3; i50++) {
                                                            gn1.O(xb4Var3, s6Var);
                                                        }
                                                    } else {
                                                        for (int i51 = 0; i51 < 3; i51++) {
                                                            gn1.P(xb4Var3, s6Var);
                                                        }
                                                    }
                                                } else if (i18 != 5) {
                                                    int iG16 = xb4Var3.g(7);
                                                    for (int i52 = 0; i52 < iG16; i52++) {
                                                        xb4Var3.o(8);
                                                    }
                                                } else if (iG2 == 0) {
                                                    gn1.O(xb4Var3, s6Var);
                                                } else {
                                                    int iG17 = xb4Var3.g(3);
                                                    for (int i53 = 0; i53 < iG17 + 2; i53++) {
                                                        gn1.P(xb4Var3, s6Var);
                                                    }
                                                }
                                            } else if (iG2 == 0) {
                                                gn1.O(xb4Var3, s6Var);
                                            } else {
                                                gn1.P(xb4Var3, s6Var);
                                            }
                                            xb4Var3.n();
                                            zF = xb4Var3.f();
                                        } else {
                                            iG2 = iG2;
                                            zF = true;
                                        }
                                        if (zF) {
                                            int iG18 = xb4Var3.g(7);
                                            for (int i54 = 0; i54 < iG18; i54++) {
                                                xb4Var3.o(15);
                                            }
                                        }
                                        if (iG2 <= 0) {
                                            i13 = 8;
                                        } else {
                                            if (xb4Var3.f()) {
                                                if (xb4Var3.b() < 66) {
                                                    throw ParserException.d("Can't parse bitrate DSI.");
                                                }
                                                xb4Var3.o(66);
                                            }
                                            if (xb4Var3.f()) {
                                                xb4Var3.c();
                                                xb4Var3.p(xb4Var3.g(16));
                                                int iG19 = xb4Var3.g(5);
                                                for (int i55 = 0; i55 < iG19; i55++) {
                                                    xb4Var3.o(3);
                                                    xb4Var3.o(8);
                                                }
                                                i13 = 8;
                                            } else {
                                                i13 = 8;
                                            }
                                        }
                                        xb4Var3.c();
                                        if (iG8 == 1) {
                                            int iB3 = ((iB - xb4Var3.b()) / 8) - i19;
                                            if (i17 < iB3) {
                                                throw ParserException.d("pres_bytes is smaller than presentation bytes read.");
                                            }
                                            xb4Var3.p(i17 - iB3);
                                        }
                                        if (s6Var.a && s6Var.b == -1) {
                                            throw ParserException.d("Can't determine channel mode of presentation " + i42);
                                        }
                                    } else {
                                        iIntValue = iIntValue;
                                        i11 = iRound;
                                        i12 = iD;
                                        i13 = 8;
                                    }
                                    if (s6Var.a) {
                                        int i56 = s6Var.b;
                                        boolean z6 = s6Var.d;
                                        int i57 = s6Var.e;
                                        switch (i56) {
                                            case 0:
                                                i15 = 11;
                                                i16 = 1;
                                                break;
                                            case 1:
                                                i15 = 11;
                                                i16 = 2;
                                                break;
                                            case 2:
                                                i15 = 11;
                                                i16 = 3;
                                                break;
                                            case 3:
                                                i15 = 11;
                                                i16 = 5;
                                                break;
                                            case 4:
                                                i15 = 11;
                                                i16 = 6;
                                                break;
                                            case 5:
                                            case 7:
                                            case 9:
                                                i15 = 11;
                                                i16 = 7;
                                                break;
                                            case 6:
                                            case 8:
                                            case 10:
                                                i16 = i13;
                                                i15 = 11;
                                                break;
                                            case 11:
                                                i15 = 11;
                                                i16 = 11;
                                                break;
                                            case 12:
                                                i16 = 12;
                                                i15 = 11;
                                                break;
                                            case 13:
                                                i15 = 11;
                                                i16 = 13;
                                                break;
                                            case 14:
                                                i15 = 11;
                                                i16 = 14;
                                                break;
                                            case 15:
                                                i15 = 11;
                                                i16 = 24;
                                                break;
                                            default:
                                                i15 = 11;
                                                i16 = -1;
                                                break;
                                        }
                                        if (i56 == i15 || i56 == 12 || i56 == 13 || i56 == 14) {
                                            if (!z6) {
                                                i16 -= 2;
                                            }
                                            if (i57 == 0) {
                                                i16 -= 4;
                                            } else if (i57 == 1) {
                                                i16 -= 2;
                                            }
                                        }
                                        i14 = i16;
                                    } else {
                                        int i58 = s6Var.c;
                                        int i59 = s6Var.g;
                                        if (i58 > 0) {
                                            i14 = i58 + 1;
                                            if (i59 == 4 && i14 == 17) {
                                                i14 = 21;
                                            }
                                        } else if (i59 == 0) {
                                            i14 = 2;
                                        } else if (i59 == 1) {
                                            i14 = 6;
                                        } else if (i59 == 2) {
                                            i14 = i13;
                                        } else if (i59 == 3) {
                                            i14 = 10;
                                        } else if (i59 != 4) {
                                            sm30.I("Ac4Util", "AC-4 level " + s6Var.g + " has not been defined.");
                                            i14 = 2;
                                        } else {
                                            i14 = 12;
                                        }
                                    }
                                    if (i14 <= 0) {
                                        throw ParserException.d("Cannot determine channel count of presentation.");
                                    }
                                    Object[] objArr = {Integer.valueOf(iG9), Integer.valueOf(s6Var.f), Integer.valueOf(s6Var.g)};
                                    String str12 = va20.a;
                                    String str13 = String.format(Locale.US, "ac-4.%02d.%02d.%02d", objArr);
                                    nud nudVar3 = new nud();
                                    nudVar3.a = string3;
                                    nudVar3.o = b4l.n("audio/ac4");
                                    nudVar3.I = i14;
                                    nudVar3.K = i41;
                                    nudVar3.s = drmInitDataA;
                                    nudVar3.d = str;
                                    nudVar3.k = str13;
                                    zj3Var.d = new a(nudVar3);
                                    i9 = i11;
                                    i8 = i12;
                                    iIntValue = iIntValue;
                                    i7 = i8;
                                    iRound = i9;
                                    listZ = listZ;
                                    iM2 = iM2;
                                    str8 = str9;
                                }
                            } else {
                                int i60 = iIntValue;
                                i24 = i24;
                                iRound = iRound;
                                i7 = iD;
                                if (iM3 != 1684892784) {
                                    if (iM3 == 1684305011 || iM3 == 1969517683) {
                                        iIntValue = i60;
                                        nud nudVar4 = new nud();
                                        nudVar4.a = Integer.toString(i4);
                                        nudVar4.o = b4l.n(str5);
                                        i8 = i7;
                                        nudVar4.I = i8;
                                        i9 = iRound;
                                        nudVar4.K = i9;
                                        nudVar4.s = drmInitDataA;
                                        nudVar4.d = str;
                                        zj3Var.d = new a(nudVar4);
                                    } else {
                                        if (iM3 == 1682927731) {
                                            int i61 = iM2 - 8;
                                            byte[] bArr6 = a;
                                            byte[] bArrCopyOf = Arrays.copyOf(bArr6, bArr6.length + i61);
                                            lopVar2.M(i24 + 8);
                                            lopVar2.k(bArrCopyOf, bArr6.length, i61);
                                            listZ = b3j.p(bArrCopyOf);
                                        } else if (iM3 == 1684425825) {
                                            byte[] bArr7 = new byte[iM2 - 8];
                                            bArr7[0] = 102;
                                            bArr7[1] = 76;
                                            bArr7[2] = 97;
                                            bArr7[3] = 67;
                                            lopVar2.M(i24 + 12);
                                            lopVar2.k(bArr7, 4, iM2 - 12);
                                            listZ = sfg.z(bArr7);
                                        } else if (iM3 == 1634492771) {
                                            int i62 = iM2 - 12;
                                            byte[] bArr8 = new byte[i62];
                                            lopVar2.M(i24 + 12);
                                            lopVar2.k(bArr8, 0, i62);
                                            byte[] bArr9 = gs4.a;
                                            lop lopVar4 = new lop(bArr8);
                                            lopVar4.M(5);
                                            int iZ5 = lopVar4.z();
                                            lopVar4.M(9);
                                            int iZ6 = lopVar4.z();
                                            lopVar4.M(20);
                                            int[] iArr3 = {lopVar4.D(), iZ6, iZ5};
                                            int i63 = iArr3[0];
                                            int i64 = iArr3[1];
                                            int i65 = iArr3[2];
                                            String str14 = va20.a;
                                            int iD4 = va20.D(i65, ByteOrder.LITTLE_ENDIAN);
                                            if (iD4 == 0) {
                                                iD4 = -1;
                                            }
                                            i25 = iD4;
                                            iRound = i63;
                                            i7 = i64;
                                            iM2 = iM2;
                                            iIntValue = i60;
                                            listZ = sfg.z(bArr8);
                                            str8 = str9;
                                        } else if (iM3 == 1767990114) {
                                            lopVar2.M(i24 + 9);
                                            int iE = lopVar2.E();
                                            byte[] bArr10 = new byte[iE];
                                            lopVar2.k(bArr10, 0, iE);
                                            byte[] bArr11 = gs4.a;
                                            lop lopVar5 = new lop(bArr10);
                                            String str15 = null;
                                            String strX = null;
                                            while (lopVar5.a() > 0 && (str15 == null || strX == null)) {
                                                int iZ7 = lopVar5.z();
                                                int i66 = iZ7 >> 3;
                                                boolean z7 = (iZ7 & 2) != 0;
                                                boolean z8 = (iZ7 & 1) != 0;
                                                int iE2 = lopVar5.E();
                                                if (i66 > 4 && i66 < 24 && z7) {
                                                    do {
                                                    } while ((lopVar5.z() & 128) != 0);
                                                    for (i10 = 128; (lopVar5.z() & i10) != 0; i10 = 128) {
                                                    }
                                                }
                                                if (z8) {
                                                    lopVar5.N(lopVar5.E());
                                                }
                                                int i67 = lopVar5.b + iE2;
                                                if (i66 == 31) {
                                                    lopVar5.N(4);
                                                    Object[] objArr2 = {Integer.valueOf(lopVar5.z()), Integer.valueOf(lopVar5.z())};
                                                    String str16 = va20.a;
                                                    str15 = String.format(Locale.US, "iamf.%03X.%03X", objArr2);
                                                } else {
                                                    if (i66 == 0) {
                                                        while ((lopVar5.z() & 128) != 0) {
                                                        }
                                                        strX = lopVar5.x(4, StandardCharsets.UTF_8);
                                                        if (strX.equals("mp4a")) {
                                                            while ((lopVar5.z() & 128) != 0) {
                                                            }
                                                            lopVar5.N(2);
                                                            xb4 xb4Var4 = new xb4((byte) 1);
                                                            xb4Var4.l(lopVar5);
                                                            int iG20 = xb4Var4.g(5);
                                                            if (iG20 == 31) {
                                                                iG20 = xb4Var4.g(6) + 32;
                                                            }
                                                            strX = strX + ".40." + iG20;
                                                        }
                                                        lopVar5.M(i67);
                                                    }
                                                    lopVar5.M(i67);
                                                }
                                                lopVar5.M(i67);
                                            }
                                            String strB = (str15 == null || strX == null) ? null : d6e.B(str15, ".", strX);
                                            listZ = sfg.z(bArr10);
                                            str8 = strB;
                                            iIntValue = i60;
                                        } else if (iM3 == 1885564227) {
                                            lopVar2.M(i24 + 12);
                                            ByteOrder byteOrder = (lopVar2.z() & 1) != 0 ? ByteOrder.LITTLE_ENDIAN : ByteOrder.BIG_ENDIAN;
                                            int iZ8 = lopVar2.z();
                                            iIntValue = i60;
                                            int iD5 = iIntValue == 1768973165 ? va20.D(iZ8, byteOrder) : iIntValue == 1718641517 ? va20.A(iZ8, byteOrder) : i25;
                                            if (iD5 == 0) {
                                                iD5 = -1;
                                            }
                                            str8 = str9;
                                            i25 = iD5;
                                            if (iD5 != -1) {
                                                str5 = "audio/raw";
                                            }
                                            listZ = listZ;
                                        } else {
                                            iIntValue = i60;
                                            i9 = iRound;
                                            i8 = i7;
                                        }
                                        xj3VarC = xj3VarC;
                                        str8 = str9;
                                        iM2 = iM2;
                                        iRound = iRound;
                                        iIntValue = i60;
                                    }
                                    i7 = i8;
                                    iRound = i9;
                                    listZ = listZ;
                                    iM2 = iM2;
                                    str8 = str9;
                                } else {
                                    if (iM <= 0) {
                                        throw ParserException.a("Invalid sample rate for Dolby TrueHD MLP stream: " + iM, null);
                                    }
                                    xj3VarC = xj3VarC;
                                    str8 = str9;
                                    iRound = iM;
                                    listZ = listZ;
                                    iM2 = iM2;
                                    iIntValue = i60;
                                    i7 = 2;
                                }
                            }
                        }
                    }
                    i9 = iRound;
                    i8 = iD;
                    i7 = i8;
                    iRound = i9;
                    listZ = listZ;
                    iM2 = iM2;
                    str8 = str9;
                }
                i24 += iM2;
                i22 = 4;
                i23 = 2;
                lopVar2 = lopVar;
                i21 = i3;
                iIntValue = iIntValue;
                xj3VarC = xj3VarC;
                iA = i25;
                str2 = str5;
                str7 = str3;
                iD = i7;
            }
            str8 = str9;
            str5 = str2;
            str3 = str7;
            i24 = i24;
            i7 = iD;
            iIntValue = iIntValue;
            iM2 = iM2;
            xj3VarC = xj3VarC;
            i24 += iM2;
            i22 = 4;
            i23 = 2;
            lopVar2 = lopVar;
            i21 = i3;
            iIntValue = iIntValue;
            xj3VarC = xj3VarC;
            iA = i25;
            str2 = str5;
            str7 = str3;
            iD = i7;
        }
        String str17 = str8;
        String str18 = str2;
        List list2 = listZ;
        int i68 = iRound;
        int i69 = iA;
        int i70 = iD;
        if (((a) zj3Var.d) != null || str18 == null) {
            return;
        }
        nud nudVar5 = new nud();
        nudVar5.a = Integer.toString(i4);
        nudVar5.o = b4l.n(str18);
        nudVar5.k = str17;
        nudVar5.I = i70;
        nudVar5.K = i68;
        nudVar5.L = i69;
        nudVar5.r = list2;
        nudVar5.s = drmInitDataA;
        nudVar5.d = str;
        if (xj3VarC != null) {
            xj3 xj3Var = xj3VarC;
            nudVar5.i = j62.R(xj3Var.c);
            nudVar5.j = j62.R(xj3Var.d);
        } else {
            vj3 vj3Var2 = vj3Var;
            if (vj3Var2 != null) {
                nudVar5.i = j62.R(vj3Var2.b);
                nudVar5.j = j62.R(vj3Var2.c);
            }
        }
        zj3Var.d = new a(nudVar5);
    }

    public static xj3 c(int i, lop lopVar) {
        lopVar.M(i + 12);
        lopVar.N(1);
        d(lopVar);
        lopVar.N(2);
        int iZ = lopVar.z();
        if ((iZ & 128) != 0) {
            lopVar.N(2);
        }
        if ((iZ & 64) != 0) {
            lopVar.N(lopVar.z());
        }
        if ((iZ & 32) != 0) {
            lopVar.N(2);
        }
        lopVar.N(1);
        d(lopVar);
        String strE = b4l.e(lopVar.z());
        if ("audio/mpeg".equals(strE) || "audio/vnd.dts".equals(strE) || "audio/vnd.dts.hd".equals(strE)) {
            return new xj3(strE, null, -1L, -1L);
        }
        lopVar.N(4);
        long jB = lopVar.B();
        long jB2 = lopVar.B();
        lopVar.N(1);
        int iD = d(lopVar);
        long j = jB2;
        byte[] bArr = new byte[iD];
        lopVar.k(bArr, 0, iD);
        if (j <= 0) {
            j = -1;
        }
        return new xj3(strE, bArr, j, jB > 0 ? jB : -1L);
    }

    public static int d(lop lopVar) {
        int iZ = lopVar.z();
        int i = iZ & ModuleDescriptor.MODULE_VERSION;
        while ((iZ & 128) == 128) {
            iZ = lopVar.z();
            i = (i << 7) | (iZ & ModuleDescriptor.MODULE_VERSION);
        }
        return i;
    }

    public static int e(int i) {
        return (i >> 24) & 255;
    }

    public static f2l f(mcl mclVar) {
        knk knkVar;
        ncl nclVarH = mclVar.h(1751411826);
        ncl nclVarH2 = mclVar.h(1801812339);
        ncl nclVarH3 = mclVar.h(1768715124);
        if (nclVarH == null || nclVarH2 == null || nclVarH3 == null) {
            return null;
        }
        lop lopVar = nclVarH.d;
        lopVar.M(16);
        if (lopVar.m() != 1835299937) {
            return null;
        }
        lop lopVar2 = nclVarH2.d;
        lopVar2.M(12);
        int iM = lopVar2.m();
        String[] strArr = new String[iM];
        for (int i = 0; i < iM; i++) {
            int iM2 = lopVar2.m();
            lopVar2.N(4);
            strArr[i] = lopVar2.x(iM2 - 8, StandardCharsets.UTF_8);
        }
        lop lopVar3 = nclVarH3.d;
        lopVar3.M(8);
        ArrayList arrayList = new ArrayList();
        while (lopVar3.a() > 8) {
            int i2 = lopVar3.b;
            int iM3 = lopVar3.m();
            int iM4 = lopVar3.m() - 1;
            if (iM4 < 0 || iM4 >= iM) {
                cy3.q(iM4, "Skipped metadata with unknown key index: ", "BoxParsers");
            } else {
                String str = strArr[iM4];
                int i3 = i2 + iM3;
                while (true) {
                    int i4 = lopVar3.b;
                    if (i4 < i3) {
                        int iM5 = lopVar3.m();
                        if (lopVar3.m() == 1684108385) {
                            int iM6 = lopVar3.m();
                            int iM7 = lopVar3.m();
                            int i5 = iM5 - 16;
                            byte[] bArr = new byte[i5];
                            lopVar3.k(bArr, 0, i5);
                            try {
                                knkVar = new knk(str, bArr, iM7, iM6);
                                break;
                            } catch (Exception unused) {
                                jg3.m("Failed to parse metadata entry with key: ", str, "MetadataUtil");
                                knkVar = null;
                                break;
                            }
                        }
                        lopVar3.M(i4 + iM5);
                    }
                    knkVar = null;
                    break;
                }
                if (knkVar != null) {
                    arrayList.add(knkVar);
                }
            }
            lopVar3.M(i2 + iM3);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new f2l(arrayList);
    }

    public static scl g(lop lopVar) {
        long jT;
        long jT2;
        lopVar.M(8);
        if (e(lopVar.m()) == 0) {
            jT = lopVar.B();
            jT2 = lopVar.B();
        } else {
            jT = lopVar.t();
            jT2 = lopVar.t();
        }
        return new scl(jT, jT2, lopVar.B());
    }

    public static Pair h(lop lopVar, int i, int i2) throws ParserException {
        ebz ebzVar;
        Pair pairCreate;
        int i3;
        int i4;
        int i5 = lopVar.b;
        while (i5 - i < i2) {
            lopVar.M(i5);
            int iM = lopVar.m();
            fos.s("childAtomSize must be positive", iM > 0);
            if (lopVar.m() == 1936289382) {
                int i6 = i5 + 8;
                int i7 = 0;
                int i8 = -1;
                Integer numValueOf = null;
                String strX = null;
                while (i6 - i5 < iM) {
                    lopVar.M(i6);
                    int iM2 = lopVar.m();
                    int iM3 = lopVar.m();
                    if (iM3 == 1718775137) {
                        numValueOf = Integer.valueOf(lopVar.m());
                    } else if (iM3 == 1935894637) {
                        lopVar.N(4);
                        strX = lopVar.x(4, StandardCharsets.UTF_8);
                    } else if (iM3 == 1935894633) {
                        i8 = i6;
                        i7 = iM2;
                    }
                    i6 += iM2;
                }
                byte[] bArr = null;
                if ("cenc".equals(strX) || "cbc1".equals(strX) || "cens".equals(strX) || "cbcs".equals(strX)) {
                    fos.s("frma atom is mandatory", numValueOf != null);
                    fos.s("schi atom is mandatory", i8 != -1);
                    int i9 = i8 + 8;
                    while (true) {
                        if (i9 - i8 >= i7) {
                            ebzVar = null;
                            break;
                        }
                        lopVar.M(i9);
                        int iM4 = lopVar.m();
                        if (lopVar.m() == 1952804451) {
                            int iE = e(lopVar.m());
                            lopVar.N(1);
                            if (iE == 0) {
                                lopVar.N(1);
                                i4 = 0;
                                i3 = 0;
                            } else {
                                int iZ = lopVar.z();
                                i3 = iZ & 15;
                                i4 = (iZ & 240) >> 4;
                            }
                            boolean z = lopVar.z() == 1;
                            int iZ2 = lopVar.z();
                            byte[] bArr2 = new byte[16];
                            lopVar.k(bArr2, 0, 16);
                            if (z && iZ2 == 0) {
                                int iZ3 = lopVar.z();
                                byte[] bArr3 = new byte[iZ3];
                                lopVar.k(bArr3, 0, iZ3);
                                bArr = bArr3;
                            }
                            ebzVar = new ebz(z, strX, iZ2, bArr2, i4, i3, bArr);
                            break;
                        }
                        i9 += iM4;
                    }
                    fos.s("tenc atom is mandatory", ebzVar != null);
                    String str = va20.a;
                    pairCreate = Pair.create(numValueOf, ebzVar);
                } else {
                    pairCreate = null;
                }
                if (pairCreate != null) {
                    return pairCreate;
                }
            }
            i5 += iM;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:167:0x032b  */
    public static zj3 i(lop lopVar, ck3 ck3Var, String str, DrmInitData drmInitData, boolean z) throws ParserException {
        DrmInitData drmInitData2;
        String str2;
        int i;
        int i2;
        int i3;
        int i4;
        char c;
        String str3;
        String str4;
        ck3 ck3Var2;
        String str5;
        int i5;
        String str6;
        String str7;
        int i6;
        byte[] bArrCopyOfRange;
        int i7;
        kx50 kx50Var;
        int iZ;
        int iZ2;
        int i8;
        int i9;
        DrmInitData drmInitDataA;
        String str8;
        cqs cqsVarZ;
        long j;
        lop lopVar2 = lopVar;
        ck3 ck3Var3 = ck3Var;
        String str9 = str;
        int i10 = ck3Var3.a;
        lopVar2.M(12);
        int iM = lopVar2.m();
        boolean z2 = false;
        zj3 zj3Var = new zj3(iM, (byte) 0);
        int i11 = 0;
        while (i11 < iM) {
            int i12 = lopVar2.b;
            int iM2 = lopVar2.m();
            String str10 = "childAtomSize must be positive";
            fos.s("childAtomSize must be positive", iM2 > 0 ? true : z2);
            int iM3 = lopVar2.m();
            byte b = 3;
            int i13 = 8;
            String str11 = null;
            if (iM3 == 1635148593 || iM3 == 1635148595 || iM3 == 1701733238 || iM3 == 1831958048 || iM3 == 1836070006 || iM3 == 1752589105 || iM3 == 1751479857 || iM3 == 1987470129 || iM3 == 1987471665 || iM3 == 1932670515 || iM3 == 1211250227 || iM3 == 1748121139 || iM3 == 1987063864 || iM3 == 1987063865 || iM3 == 1635135537 || iM3 == 1685479798 || iM3 == 1685479729 || iM3 == 1685481573 || iM3 == 1685481521 || iM3 == 1634760241 || iM3 == 1684108849) {
                lopVar2.M(i12 + 16);
                lopVar2.N(16);
                int iG = lopVar2.G();
                int iG2 = lopVar2.G();
                lopVar2.N(50);
                int i14 = lopVar2.b;
                if (iM3 == 1701733238) {
                    Pair pairH = h(lopVar2, i12, iM2);
                    if (pairH != null) {
                        iM3 = ((Integer) pairH.first).intValue();
                        drmInitDataA = drmInitData == null ? null : drmInitData.a(((ebz) pairH.second).b);
                        ((ebz[]) zj3Var.c)[i11] = (ebz) pairH.second;
                    } else {
                        i12 = i12;
                        drmInitDataA = drmInitData;
                    }
                    lopVar2.M(i14);
                    drmInitData2 = drmInitDataA;
                } else {
                    i12 = i12;
                    drmInitData2 = drmInitData;
                }
                if (iM3 == 1831958048) {
                    str2 = "video/mpeg";
                } else {
                    str2 = iM3 == 1211250227 ? "video/3gpp" : null;
                }
                DrmInitData drmInitData3 = drmInitData2;
                i = iM;
                int i15 = 8;
                zdk zdkVar = null;
                List listZ = null;
                String string = null;
                byte[] bArr = null;
                ByteBuffer byteBuffer = null;
                i860 i860VarA = null;
                vj3 vj3Var = null;
                xj3 xj3Var = null;
                String str12 = str2;
                float fD = 1.0f;
                int i16 = i14;
                int i17 = -1;
                int iG3 = -1;
                int iF = -1;
                boolean z3 = false;
                int i18 = -1;
                int i19 = -1;
                int i20 = -1;
                int i21 = -1;
                i2 = i11;
                i3 = i10;
                int i22 = 8;
                int i23 = -1;
                while (i16 - i12 < iM2) {
                    lopVar2.M(i16);
                    int i24 = lopVar2.b;
                    int i25 = i16;
                    int iM4 = lopVar2.m();
                    if (iM4 == 0 && lopVar2.b - i12 == iM2) {
                        break;
                    }
                    fos.s(str10, iM4 > 0);
                    int iM5 = lopVar2.m();
                    int i26 = iM2;
                    if (iM5 == 1635148611) {
                        fos.s(str11, str12 == null);
                        lopVar2.M(i24 + 8);
                        vw2 vw2VarA = vw2.a(lopVar2);
                        listZ = vw2VarA.a;
                        zj3Var.a = vw2VarA.b;
                        float f = !z3 ? vw2VarA.k : fD;
                        String str13 = vw2VarA.l;
                        int i27 = vw2VarA.j;
                        iF = vw2VarA.g;
                        int i28 = vw2VarA.h;
                        int i29 = vw2VarA.i;
                        int i30 = vw2VarA.e;
                        i15 = vw2VarA.f;
                        i5 = iM3;
                        str6 = str10;
                        i19 = i27;
                        fD = f;
                        zdkVar = zdkVar;
                        i22 = i30;
                        str12 = "video/avc";
                        string = str13;
                        i23 = i28;
                        iG3 = i29;
                        i6 = i13;
                    } else {
                        i5 = iM3;
                        if (iM5 == 1752589123) {
                            fos.s(null, str12 == null);
                            lopVar2.M(i24 + 8);
                            lpf lpfVarA = lpf.a(lopVar2, false, null);
                            listZ = lpfVarA.a;
                            zj3Var.a = lpfVarA.b;
                            float f2 = !z3 ? lpfVarA.l : fD;
                            int i31 = lpfVarA.m;
                            int i32 = lpfVarA.c;
                            String str14 = lpfVarA.n;
                            int i33 = lpfVarA.k;
                            if (i33 != -1) {
                                i17 = i33;
                            }
                            int i34 = lpfVarA.d;
                            int i35 = lpfVarA.e;
                            int i36 = lpfVarA.h;
                            int i37 = lpfVarA.i;
                            int i38 = i17;
                            int i39 = lpfVarA.j;
                            int i40 = lpfVarA.f;
                            i15 = lpfVarA.g;
                            str6 = str10;
                            zdkVar = lpfVarA.o;
                            i21 = i34;
                            i20 = i35;
                            fD = f2;
                            iF = i36;
                            i23 = i37;
                            i6 = i13;
                            i17 = i38;
                            i22 = i40;
                            str12 = "video/hevc";
                            string = str14;
                            i19 = i31;
                            iG3 = i39;
                            i18 = i32;
                        } else {
                            int i41 = i17;
                            if (iM5 == 1818785347) {
                                fos.s("lhvC must follow hvcC atom", "video/hevc".equals(str12));
                                fos.s("must have at least two layers", zdkVar != null && ((sfg) zdkVar.b).size() >= 2);
                                lopVar2.M(i24 + 8);
                                zdkVar.getClass();
                                lpf lpfVarA2 = lpf.a(lopVar2, true, zdkVar);
                                fos.s("nalUnitLengthFieldLength must be same for both hvcC and lhvC atoms", zj3Var.a == lpfVarA2.b);
                                int i42 = lpfVarA2.h;
                                if (i42 != -1) {
                                    fos.s("colorSpace must be the same for both views", iF == i42);
                                }
                                int i43 = lpfVarA2.i;
                                if (i43 != -1) {
                                    fos.s("colorRange must be the same for both views", i23 == i43);
                                }
                                int i44 = lpfVarA2.j;
                                if (i44 != -1) {
                                    fos.s("colorTransfer must be the same for both views", iG3 == i44);
                                }
                                fos.s("bitdepthLuma must be the same for both views", i22 == lpfVarA2.f);
                                fos.s("bitdepthChroma must be the same for both views", i15 == lpfVarA2.g);
                                if (listZ != null) {
                                    nfg nfgVarS = sfg.s();
                                    nfgVarS.d(listZ);
                                    nfgVarS.d(lpfVarA2.a);
                                    listZ = nfgVarS.g();
                                } else {
                                    fos.s("initializationData must be already set from hvcC atom", false);
                                }
                                string = lpfVarA2.n;
                                str12 = "video/mv-hevc";
                                str6 = str10;
                                i6 = i13;
                                i17 = i41;
                            } else {
                                if (iM5 == 1987470147) {
                                    fos.s(null, str12 == null);
                                    lopVar2.M(i24 + 8);
                                    try {
                                        if (lopVar2.m() != 0) {
                                            throw ParserException.a("Unsupported VVC version", null);
                                        }
                                        int iZ3 = lopVar2.z();
                                        int i45 = (iZ3 >> 1) & 3;
                                        boolean z4 = (iZ3 & 1) != 0;
                                        int i46 = i45 + 1;
                                        String str15 = "L";
                                        if (z4) {
                                            lopVar2.N(1);
                                            int iZ4 = (lopVar2.z() >> 4) & 7;
                                            iZ = 7 & (lopVar2.z() >> 5);
                                            int iZ5 = lopVar2.z() & 63;
                                            int iZ6 = lopVar2.z();
                                            i8 = (iZ6 >> 1) & ModuleDescriptor.MODULE_VERSION;
                                            str15 = (iZ6 & 1) != 0 ? "H" : "L";
                                            iZ2 = lopVar2.z();
                                            lopVar2.N(iZ5);
                                            int i47 = 1;
                                            if (iZ4 > 1) {
                                                int iZ7 = lopVar2.z();
                                                int i48 = 0;
                                                while (true) {
                                                    int i49 = i47;
                                                    if (i48 >= iZ4 - 1) {
                                                        break;
                                                    }
                                                    if (((iZ7 >> (7 - i48)) & 1) != 0) {
                                                        lopVar2.N(i49);
                                                    }
                                                    i48++;
                                                    i47 = 1;
                                                }
                                            }
                                            lopVar2.N(lopVar2.z() * 4);
                                            lopVar2.N(6);
                                        } else {
                                            iZ = 0;
                                            iZ2 = 0;
                                            i8 = 0;
                                        }
                                        int iZ8 = lopVar2.z();
                                        int i50 = lopVar2.b;
                                        int i51 = iZ;
                                        int i52 = i23;
                                        int i53 = 0;
                                        int i54 = 0;
                                        while (true) {
                                            i9 = 13;
                                            if (i54 >= iZ8) {
                                                break;
                                            }
                                            int i55 = i54;
                                            int iZ9 = lopVar2.z() & 31;
                                            int iG4 = (iZ9 == 13 || iZ9 == 12) ? 1 : lopVar2.G();
                                            int i56 = 0;
                                            while (i56 < iG4) {
                                                int i57 = i53;
                                                int iG5 = lopVar2.G();
                                                lopVar2.N(iG5);
                                                i56++;
                                                i53 = iG5 + 4 + i57;
                                            }
                                            i54 = i55 + 1;
                                        }
                                        lopVar2.M(i50);
                                        byte[] bArr2 = new byte[i53];
                                        int i58 = 0;
                                        int i59 = 0;
                                        while (i58 < iZ8) {
                                            int i60 = iZ8;
                                            int iZ10 = lopVar2.z() & 31;
                                            int iG6 = (iZ10 == i9 || iZ10 == 12) ? 1 : lopVar2.G();
                                            int i61 = 0;
                                            while (i61 < iG6) {
                                                int i62 = iG6;
                                                int iG7 = lopVar2.G();
                                                System.arraycopy(kf60.k, 0, bArr2, i59, 4);
                                                int i63 = i59 + 4;
                                                lopVar2.k(bArr2, i63, iG7);
                                                i59 = i63 + iG7;
                                                i61++;
                                                iG6 = i62;
                                                i58 = i58;
                                                iG3 = iG3;
                                            }
                                            i58++;
                                            iZ8 = i60;
                                            i9 = 13;
                                        }
                                        int i64 = iG3;
                                        Locale locale = Locale.US;
                                        String str16 = "vvc1." + i8 + "." + str15 + iZ2;
                                        listZ = sfg.z(bArr2);
                                        int i65 = i51 + 8;
                                        zj3Var.a = i46;
                                        str12 = "video/vvc";
                                        string = str16;
                                        str6 = str10;
                                        i22 = i65;
                                        i15 = i22;
                                        zdkVar = zdkVar;
                                        i6 = i13;
                                        i17 = i41;
                                        i23 = i52;
                                        iG3 = i64;
                                        i19 = 16;
                                    } catch (ArrayIndexOutOfBoundsException e) {
                                        throw ParserException.a("Error parsing VVC configuration", e);
                                    }
                                } else {
                                    iG3 = iG3;
                                    i23 = i23;
                                    if (iM5 == 1986361461) {
                                        lopVar2.M(i24 + 8);
                                        int i66 = lopVar2.b;
                                        kx50 kx50Var2 = null;
                                        while (i66 - i24 < iM4) {
                                            lopVar2.M(i66);
                                            int iM6 = lopVar2.m();
                                            fos.s(str10, iM6 > 0);
                                            if (lopVar2.m() == 1702454643) {
                                                lopVar2.M(i66 + 8);
                                                int i67 = lopVar2.b;
                                                while (true) {
                                                    if (i67 - i66 >= iM6) {
                                                        kx50Var = null;
                                                        break;
                                                    }
                                                    lopVar2.M(i67);
                                                    int iM7 = lopVar2.m();
                                                    fos.s(str10, iM7 > 0);
                                                    if (lopVar2.m() == 1937011305) {
                                                        lopVar2.N(4);
                                                        int iZ11 = lopVar2.z();
                                                        kx50Var = new kx50(new dd2((iZ11 & 1) == 1, (iZ11 & 2) == 2, (iZ11 & 8) == i13), (byte) 7);
                                                        break;
                                                    }
                                                    i67 += iM7;
                                                    i13 = 8;
                                                }
                                                kx50Var2 = kx50Var;
                                            } else {
                                                i66 = i66;
                                                str10 = str10;
                                            }
                                            i66 += iM6;
                                            str10 = str10;
                                            i13 = 8;
                                        }
                                        str6 = str10;
                                        ox50 ox50Var = kx50Var2 == null ? null : new ox50(kx50Var2, (byte) 10);
                                        if (ox50Var != null) {
                                            dd2 dd2Var = (dd2) ((kx50) ox50Var.c).c;
                                            boolean z5 = dd2Var.c;
                                            if (zdkVar == null || ((sfg) zdkVar.b).size() < 2) {
                                                i17 = i41;
                                                if (i17 == -1) {
                                                    i17 = z5 ? 5 : 4;
                                                }
                                            } else {
                                                fos.s("both eye views must be marked as available", dd2Var.a && dd2Var.b);
                                                fos.s("for MV-HEVC, eye_views_reversed must be set to false", !z5);
                                                i17 = i41;
                                            }
                                        } else {
                                            i17 = i41;
                                        }
                                        i23 = i23;
                                        iG3 = iG3;
                                        i6 = 8;
                                    } else {
                                        str6 = str10;
                                        i17 = i41;
                                        if (iM5 == 1685480259 || iM5 == 1685485123 || iM5 == 1685485379) {
                                            str7 = str12;
                                            i22 = i22;
                                            zdkVar = zdkVar;
                                            i15 = i15;
                                            iG3 = iG3;
                                            i6 = 8;
                                            i860VarA = i860.a(lopVar2);
                                        } else {
                                            int i68 = 11;
                                            if (iM5 == 1987076931) {
                                                fos.s(null, str12 == null);
                                                str12 = i5 == 1987063864 ? "video/x-vnd.on2.vp8" : "video/x-vnd.on2.vp9";
                                                lopVar2.M(i24 + 12);
                                                byte bZ = (byte) lopVar2.z();
                                                byte bZ2 = (byte) lopVar2.z();
                                                int iZ12 = lopVar2.z();
                                                int i69 = iZ12 >> 4;
                                                byte b2 = (byte) ((iZ12 >> 1) & 7);
                                                if (str12.equals("video/x-vnd.on2.vp9")) {
                                                    byte[] bArr3 = gs4.a;
                                                    byte[] bArr4 = new byte[12];
                                                    bArr4[0] = 1;
                                                    bArr4[1] = 1;
                                                    bArr4[2] = bZ;
                                                    bArr4[b] = 2;
                                                    bArr4[4] = 1;
                                                    bArr4[5] = bZ2;
                                                    bArr4[6] = b;
                                                    bArr4[7] = 1;
                                                    bArr4[8] = (byte) i69;
                                                    bArr4[9] = 4;
                                                    bArr4[10] = 1;
                                                    bArr4[11] = b2;
                                                    listZ = sfg.z(bArr4);
                                                }
                                                boolean z6 = (iZ12 & 1) != 0;
                                                int iZ13 = lopVar2.z();
                                                int iZ14 = lopVar2.z();
                                                iF = xz4.f(iZ13);
                                                i5 = i5;
                                                zdkVar = zdkVar;
                                                i22 = i69;
                                                i15 = i22;
                                                i23 = z6 ? 1 : 2;
                                                i6 = 8;
                                                iG3 = xz4.g(iZ14);
                                            } else if (iM5 == 1635135811) {
                                                int i70 = iM4 - 8;
                                                byte[] bArr5 = new byte[i70];
                                                lopVar2.k(bArr5, 0, i70);
                                                listZ = sfg.z(bArr5);
                                                jw2 jw2VarB = jw2.b(bArr5);
                                                if (jw2VarB != null) {
                                                    i22 = jw2VarB.a;
                                                    iF = jw2VarB.b;
                                                    i23 = jw2VarB.c;
                                                    i7 = jw2VarB.d;
                                                    string = (String) jw2VarB.e;
                                                    i15 = i22;
                                                } else {
                                                    i23 = i23;
                                                    i7 = iG3;
                                                }
                                                str12 = "video/av01";
                                                i5 = i5;
                                                i22 = i22;
                                                zdkVar = zdkVar;
                                                i15 = i15;
                                                i6 = 8;
                                                iG3 = i7;
                                            } else {
                                                if (iM5 == 1668050025) {
                                                    ByteBuffer byteBufferOrder = byteBuffer == null ? ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN) : byteBuffer;
                                                    byteBufferOrder.position(21);
                                                    byteBufferOrder.putShort(lopVar2.w());
                                                    byteBufferOrder.putShort(lopVar2.w());
                                                    byteBuffer = byteBufferOrder;
                                                    i5 = i5;
                                                    i22 = i22;
                                                    zdkVar = zdkVar;
                                                    i15 = i15;
                                                } else {
                                                    if (iM5 == 1835295606) {
                                                        ByteBuffer byteBufferOrder2 = byteBuffer == null ? ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN) : byteBuffer;
                                                        short sW = lopVar2.w();
                                                        short sW2 = lopVar2.w();
                                                        short sW3 = lopVar2.w();
                                                        short sW4 = lopVar2.w();
                                                        i5 = i5;
                                                        short sW5 = lopVar2.w();
                                                        str7 = str12;
                                                        short sW6 = lopVar2.w();
                                                        i22 = i22;
                                                        short sW7 = lopVar2.w();
                                                        zdkVar = zdkVar;
                                                        short sW8 = lopVar2.w();
                                                        long jB = lopVar2.B();
                                                        long jB2 = lopVar2.B();
                                                        i15 = i15;
                                                        byteBufferOrder2.position(1);
                                                        byteBufferOrder2.putShort(sW5);
                                                        byteBufferOrder2.putShort(sW6);
                                                        byteBufferOrder2.putShort(sW);
                                                        byteBufferOrder2.putShort(sW2);
                                                        byteBufferOrder2.putShort(sW3);
                                                        byteBufferOrder2.putShort(sW4);
                                                        byteBufferOrder2.putShort(sW7);
                                                        byteBufferOrder2.putShort(sW8);
                                                        byteBufferOrder2.putShort((short) (jB / 10000));
                                                        byteBufferOrder2.putShort((short) (jB2 / 10000));
                                                        byteBuffer = byteBufferOrder2;
                                                    } else {
                                                        i5 = i5;
                                                        str7 = str12;
                                                        i22 = i22;
                                                        zdkVar = zdkVar;
                                                        i15 = i15;
                                                        if (iM5 == 1681012275) {
                                                            fos.s(null, str7 == null);
                                                            str12 = "video/3gpp";
                                                        } else if (iM5 == 1702061171) {
                                                            fos.s(null, str7 == null);
                                                            xj3 xj3VarC = c(i24, lopVar2);
                                                            String str17 = xj3VarC.a;
                                                            byte[] bArr6 = xj3VarC.b;
                                                            if (bArr6 != null) {
                                                                listZ = sfg.z(bArr6);
                                                            }
                                                            xj3Var = xj3VarC;
                                                            str12 = str17;
                                                        } else if (iM5 == 1651798644) {
                                                            lopVar2.M(i24 + 8);
                                                            lopVar2.N(4);
                                                            str12 = str7;
                                                            vj3Var = new vj3((byte) 0, lopVar2.B(), lopVar2.B());
                                                            i6 = 8;
                                                        } else if (iM5 == 1885434736) {
                                                            lopVar2.M(i24 + 8);
                                                            fD = lopVar2.D() / lopVar2.D();
                                                            str12 = str7;
                                                            i23 = i23;
                                                            iG3 = iG3;
                                                            i6 = 8;
                                                            z3 = true;
                                                        } else if (iM5 == 1937126244) {
                                                            int i71 = i24 + 8;
                                                            while (true) {
                                                                if (i71 - i24 >= iM4) {
                                                                    bArrCopyOfRange = null;
                                                                    break;
                                                                }
                                                                lopVar2.M(i71);
                                                                int iM8 = lopVar2.m();
                                                                if (lopVar2.m() == 1886547818) {
                                                                    bArrCopyOfRange = Arrays.copyOfRange(lopVar2.a, i71, iM8 + i71);
                                                                    break;
                                                                }
                                                                i71 += iM8;
                                                            }
                                                            bArr = bArrCopyOfRange;
                                                        } else if (iM5 == 1936995172) {
                                                            int iZ15 = lopVar2.z();
                                                            byte b3 = b;
                                                            lopVar2.N(b3);
                                                            if (iZ15 == 0) {
                                                                int iZ16 = lopVar2.z();
                                                                if (iZ16 == 0) {
                                                                    i17 = 0;
                                                                } else if (iZ16 == 1) {
                                                                    i17 = 1;
                                                                } else if (iZ16 == 2) {
                                                                    i17 = 2;
                                                                } else if (iZ16 == b3) {
                                                                    i17 = b3;
                                                                }
                                                            }
                                                        } else if (iM5 == 1634760259) {
                                                            int i72 = iM4 - 12;
                                                            byte[] bArr7 = new byte[i72];
                                                            lopVar2.M(i24 + 12);
                                                            lopVar2.k(bArr7, 0, i72);
                                                            byte[] bArr8 = gs4.a;
                                                            ln1.r(i72, "Invalid APV CSD length: %s", i72 >= 17);
                                                            byte b4 = bArr7[0];
                                                            ln1.r(b4, "Invalid APV CSD version: %s", b4 == 1);
                                                            int i73 = bArr7[5] & 255;
                                                            int i74 = bArr7[6] & 255;
                                                            int i75 = bArr7[7] & 255;
                                                            String str18 = va20.a;
                                                            Locale locale2 = Locale.US;
                                                            StringBuilder sbS = d6e.s(i73, i74, "apv1.apvf", ".apvl", ".apvb");
                                                            sbS.append(i75);
                                                            string = sbS.toString();
                                                            listZ = sfg.z(bArr7);
                                                            lop lopVar3 = new lop(bArr7);
                                                            xb4 xb4Var = new xb4(bArr7, i72, (byte) 1);
                                                            i6 = 8;
                                                            xb4Var.m(lopVar3.b * 8);
                                                            xb4Var.p(1);
                                                            int iG8 = xb4Var.g(8);
                                                            int i76 = -1;
                                                            int i77 = 0;
                                                            int i78 = -1;
                                                            int i79 = -1;
                                                            int i80 = -1;
                                                            int i81 = -1;
                                                            while (i77 < iG8) {
                                                                xb4Var.p(1);
                                                                int iG9 = xb4Var.g(8);
                                                                int iG10 = i81;
                                                                int i82 = i80;
                                                                int i83 = i79;
                                                                int i84 = i78;
                                                                int iG11 = i76;
                                                                int i85 = 0;
                                                                while (i85 < iG9) {
                                                                    xb4Var.o(6);
                                                                    boolean zF = xb4Var.f();
                                                                    xb4Var.n();
                                                                    xb4Var.p(i68);
                                                                    xb4Var.o(4);
                                                                    iG10 = xb4Var.g(4) + 8;
                                                                    xb4Var.p(1);
                                                                    if (zF) {
                                                                        int iG12 = xb4Var.g(8);
                                                                        int iG13 = xb4Var.g(8);
                                                                        xb4Var.p(1);
                                                                        boolean zF2 = xb4Var.f();
                                                                        int iF2 = xz4.f(iG12);
                                                                        i82 = zF2 ? 1 : 2;
                                                                        i83 = iF2;
                                                                        iG11 = xz4.g(iG13);
                                                                    }
                                                                    i85++;
                                                                    i84 = iG10;
                                                                    i68 = 11;
                                                                }
                                                                i77++;
                                                                i76 = iG11;
                                                                i78 = i84;
                                                                i79 = i83;
                                                                i80 = i82;
                                                                i81 = iG10;
                                                                i68 = 11;
                                                            }
                                                            str12 = "video/apv";
                                                            iG3 = i76;
                                                            i22 = i78;
                                                            iF = i79;
                                                            i23 = i80;
                                                            i15 = i81;
                                                        } else {
                                                            i6 = 8;
                                                            if (iM5 == 1668246642) {
                                                                iG3 = iG3;
                                                                if (iF == -1 && iG3 == -1) {
                                                                    int iM9 = lopVar2.m();
                                                                    if (iM9 == 1852009592 || iM9 == 1852009571) {
                                                                        int iG14 = lopVar2.G();
                                                                        int iG15 = lopVar2.G();
                                                                        lopVar2.N(2);
                                                                        boolean z7 = iM4 == 19 && (lopVar2.z() & 128) != 0;
                                                                        int iF3 = xz4.f(iG14);
                                                                        int i86 = z7 ? 1 : 2;
                                                                        iF = iF3;
                                                                        iG3 = xz4.g(iG15);
                                                                        i23 = i86;
                                                                        str12 = str7;
                                                                    } else {
                                                                        sm30.I("BoxParsers", "Unsupported color type: ".concat(gm3.c(iM9)));
                                                                    }
                                                                }
                                                            } else {
                                                                iG3 = iG3;
                                                            }
                                                        }
                                                    }
                                                    str12 = str7;
                                                }
                                                i6 = 8;
                                            }
                                        }
                                        str12 = str7;
                                        i23 = i23;
                                    }
                                }
                            }
                        }
                    }
                    i16 = i25 + iM4;
                    i13 = i6;
                    iM2 = i26;
                    iM3 = i5;
                    i22 = i22;
                    zdkVar = zdkVar;
                    str10 = str6;
                    i15 = i15;
                    b = 3;
                    str11 = null;
                }
                i4 = iM2;
                String str19 = str12;
                int i87 = i22;
                int i88 = i23;
                int i89 = i15;
                c = '\f';
                if (i860VarA != null) {
                    str3 = i860VarA.b;
                    str4 = "video/dolby-vision";
                } else {
                    str3 = string;
                    str4 = str19;
                }
                if (str4 == null) {
                    ck3Var2 = ck3Var;
                    str5 = str;
                } else {
                    nud nudVar = new nud();
                    nudVar.a = Integer.toString(i3);
                    nudVar.o = b4l.n(str4);
                    nudVar.k = str3;
                    nudVar.v = iG;
                    nudVar.w = iG2;
                    nudVar.y = i21;
                    nudVar.z = i20;
                    nudVar.D = fD;
                    ck3Var2 = ck3Var;
                    nudVar.B = ck3Var2.c;
                    nudVar.C = ck3Var2.d;
                    nudVar.E = bArr;
                    nudVar.F = i17;
                    nudVar.r = listZ;
                    nudVar.q = i19;
                    nudVar.H = i18;
                    nudVar.s = drmInitData3;
                    str5 = str;
                    nudVar.d = str5;
                    nudVar.G = new xz4(iF, i88, iG3, byteBuffer != null ? byteBuffer.array() : null, i87, i89);
                    vj3 vj3Var2 = vj3Var;
                    if (vj3Var2 != null) {
                        nudVar.i = j62.R(vj3Var2.b);
                        nudVar.j = j62.R(vj3Var2.c);
                    } else {
                        xj3 xj3Var2 = xj3Var;
                        if (xj3Var2 != null) {
                            nudVar.i = j62.R(xj3Var2.c);
                            nudVar.j = j62.R(xj3Var2.d);
                        }
                    }
                    zj3Var.d = new a(nudVar);
                }
            } else if (iM3 == 1836069985 || iM3 == 1701733217 || iM3 == 1633889587 || iM3 == 1700998451 || iM3 == 1633889588 || iM3 == 1835823201 || iM3 == 1685353315 || iM3 == 1685353317 || iM3 == 1685353320 || iM3 == 1685353324 || iM3 == 1685353336 || iM3 == 1935764850 || iM3 == 1935767394 || iM3 == 1819304813 || iM3 == 1936684916 || iM3 == 1953984371 || iM3 == 778924082 || iM3 == 778924083 || iM3 == 1835557169 || iM3 == 1835560241 || iM3 == 1634492771 || iM3 == 1634492791 || iM3 == 1970037111 || iM3 == 1332770163 || iM3 == 1716281667 || iM3 == 1767992678 || iM3 == 1768973165 || iM3 == 1718641517) {
                lopVar2 = lopVar;
                b(lopVar2, iM3, i12, iM2, ck3Var3.a, str9, z, drmInitData, zj3Var, i11);
                i12 = i12;
                i4 = iM2;
                i2 = i11;
                ck3Var2 = ck3Var3;
                i3 = i10;
                i = iM;
                c = '\f';
                str5 = str;
            } else if (iM3 == 1414810956 || iM3 == 1954034535 || iM3 == 2004251764 || iM3 == 1937010800 || iM3 == 1664495672 || iM3 == 1836070003 || iM3 == 1952807028) {
                lopVar2.M(i12 + 16);
                String str20 = "application/ttml+xml";
                long j2 = Long.MAX_VALUE;
                if (iM3 != 1414810956) {
                    if (iM3 == 1954034535) {
                        int i90 = iM2 - 16;
                        byte[] bArr9 = new byte[i90];
                        lopVar2.k(bArr9, 0, i90);
                        cqsVarZ = sfg.z(bArr9);
                        str20 = "application/x-quicktime-tx3g";
                        i12 = i12;
                        iM2 = iM2;
                    } else {
                        if (iM3 == 2004251764) {
                            str20 = "application/x-mp4-vtt";
                        } else if (iM3 == 1937010800) {
                            j2 = 0;
                        } else if (iM3 == 1664495672) {
                            zj3Var.b = true;
                            str20 = "application/x-mp4-cea-608";
                        } else if (iM3 == 1836070003) {
                            int i91 = lopVar2.b;
                            lopVar2.N(4);
                            if (lopVar2.m() == 1702061171) {
                                byte[] bArr10 = c(i91, lopVar2).b;
                                if (bArr10 == null || bArr10.length != 64) {
                                    i12 = i12;
                                    iM2 = iM2;
                                } else {
                                    int i92 = ck3Var3.e;
                                    int i93 = ck3Var3.f;
                                    ln1.F(bArr10.length == 64);
                                    ArrayList arrayList = new ArrayList(16);
                                    int i94 = 0;
                                    while (i94 < bArr10.length - 3) {
                                        byte[] bArr11 = bArr10;
                                        int iK = j62.K(bArr10[i94], bArr10[i94 + 1], bArr10[i94 + 2], bArr11[i94 + 3]);
                                        int i95 = (iK >> 16) & 255;
                                        int i96 = ((iK >> 8) & 255) - 128;
                                        int i97 = (iK & 255) - 128;
                                        arrayList.add(String.format("%06x", Integer.valueOf(va20.j(d6e.D(i97, 17790, 10000, i95), 0, 255) | (va20.j((i95 - ((i97 * 3455) / 10000)) - ((i96 * 7169) / 10000), 0, 255) << 8) | (va20.j(d6e.D(i96, 14075, 10000, i95), 0, 255) << 16))));
                                        i94 += 4;
                                        bArr10 = bArr11;
                                        i12 = i12;
                                        iM2 = iM2;
                                    }
                                    i12 = i12;
                                    iM2 = iM2;
                                    StringBuilder sbS2 = d6e.s(i92, i93, "size: ", "x", "\npalette: ");
                                    sbS2.append(new y660(", ").c(arrayList));
                                    sbS2.append("\n");
                                    String string2 = sbS2.toString();
                                    String str21 = va20.a;
                                    cqsVarZ = sfg.z(string2.getBytes(StandardCharsets.UTF_8));
                                    str8 = "application/vobsub";
                                }
                            } else {
                                i12 = i12;
                                iM2 = iM2;
                                str8 = null;
                                cqsVarZ = null;
                            }
                            str20 = str8;
                        } else {
                            if (iM3 != 1952807028) {
                                ea20.q();
                                return null;
                            }
                            str20 = "text/x-unknown";
                            cqsVarZ = null;
                        }
                        cqsVarZ = null;
                    }
                    j = j2;
                    if (str20 != null) {
                        nud nudVar2 = new nud();
                        nudVar2.a = Integer.toString(i10);
                        nudVar2.o = b4l.n(str20);
                        nudVar2.d = str9;
                        nudVar2.t = j;
                        nudVar2.r = cqsVarZ;
                        zj3Var.d = new a(nudVar2);
                    }
                } else {
                    cqsVarZ = null;
                    j = j2;
                    if (str20 != null) {
                        nud nudVar3 = new nud();
                        nudVar3.a = Integer.toString(i10);
                        nudVar3.o = b4l.n(str20);
                        nudVar3.d = str9;
                        nudVar3.t = j;
                        nudVar3.r = cqsVarZ;
                        zj3Var.d = new a(nudVar3);
                    }
                }
                lopVar2 = lopVar;
                str5 = str9;
                i2 = i11;
                ck3Var2 = ck3Var3;
                i = iM;
                i12 = i12;
                i4 = iM2;
                c = '\f';
                i3 = i10;
            } else {
                if (iM3 == 1835365492 || iM3 == 1769222965) {
                    lopVar2.M(i12 + 16);
                    if (iM3 == 1835365492) {
                        lopVar2.u();
                        String strU = lopVar2.u();
                        if (strU != null) {
                            nud nudVar4 = new nud();
                            nudVar4.a = Integer.toString(i10);
                            nudVar4.o = b4l.n(strU);
                            zj3Var.d = new a(nudVar4);
                        }
                    } else if (iM3 == 1769222965) {
                        int iZ17 = lopVar2.z();
                        byte[] bArr12 = new byte[iZ17];
                        lopVar2.k(bArr12, 0, iZ17);
                        nud nudVar5 = new nud();
                        nudVar5.a = Integer.toString(i10);
                        nudVar5.o = b4l.n("application/x-itut-t35");
                        nudVar5.r = sfg.z(bArr12);
                        zj3Var.d = new a(nudVar5);
                    }
                } else if (iM3 == 1667329389) {
                    nud nudVar6 = new nud();
                    nudVar6.a = Integer.toString(i10);
                    nudVar6.o = b4l.n("application/x-camera-motion");
                    zj3Var.d = new a(nudVar6);
                }
                i12 = i12;
                i4 = iM2;
                str5 = str9;
                i2 = i11;
                ck3Var2 = ck3Var3;
                i3 = i10;
                i = iM;
                c = '\f';
            }
            lopVar2.M(i12 + i4);
            i11 = i2 + 1;
            ck3Var3 = ck3Var2;
            str9 = str5;
            i10 = i3;
            iM = i;
            z2 = false;
        }
        return zj3Var;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:103:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:108:0x020a  */
    /* JADX WARN: Code duplicated, block: B:109:0x0216 A[LOOP:18: B:98:0x01e6->B:109:0x0216, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:113:0x0256  */
    /* JADX WARN: Code duplicated, block: B:123:0x0278  */
    /* JADX WARN: Code duplicated, block: B:125:0x0287  */
    /* JADX WARN: Code duplicated, block: B:132:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:199:0x03dc  */
    /* JADX WARN: Code duplicated, block: B:203:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:204:0x03f3  */
    /* JADX WARN: Code duplicated, block: B:206:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:208:0x0408  */
    /* JADX WARN: Code duplicated, block: B:209:0x0412  */
    /* JADX WARN: Code duplicated, block: B:265:0x05c5  */
    /* JADX WARN: Code duplicated, block: B:268:0x05cd  */
    /* JADX WARN: Code duplicated, block: B:269:0x05d0  */
    /* JADX WARN: Code duplicated, block: B:271:0x05d4  */
    /* JADX WARN: Code duplicated, block: B:274:0x05e0 A[LOOP:1: B:272:0x05da->B:274:0x05e0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:277:0x05f8 A[LOOP:2: B:276:0x05f6->B:277:0x05f8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:280:0x0615  */
    /* JADX WARN: Code duplicated, block: B:282:0x0629 A[LOOP:4: B:281:0x0627->B:282:0x0629, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:286:0x0672  */
    /* JADX WARN: Code duplicated, block: B:288:0x0676  */
    /* JADX WARN: Code duplicated, block: B:290:0x067a  */
    /* JADX WARN: Code duplicated, block: B:292:0x067e  */
    /* JADX WARN: Code duplicated, block: B:295:0x0690  */
    /* JADX WARN: Code duplicated, block: B:297:0x0693  */
    /* JADX WARN: Code duplicated, block: B:298:0x0696  */
    /* JADX WARN: Code duplicated, block: B:301:0x069c  */
    /* JADX WARN: Code duplicated, block: B:302:0x069f  */
    /* JADX WARN: Code duplicated, block: B:305:0x06a5  */
    /* JADX WARN: Code duplicated, block: B:306:0x06a8  */
    /* JADX WARN: Code duplicated, block: B:309:0x06ae  */
    /* JADX WARN: Code duplicated, block: B:310:0x06b1  */
    /* JADX WARN: Code duplicated, block: B:313:0x06ca  */
    /* JADX WARN: Code duplicated, block: B:315:0x06d2  */
    /* JADX WARN: Code duplicated, block: B:317:0x06d8 A[LOOP:14: B:314:0x06d0->B:317:0x06d8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:322:0x06fe  */
    /* JADX WARN: Code duplicated, block: B:324:0x0716  */
    /* JADX WARN: Code duplicated, block: B:325:0x071b  */
    /* JADX WARN: Code duplicated, block: B:327:0x071f A[ADDED_TO_REGION, LOOP:15: B:327:0x071f->B:329:0x0723, LOOP_START, PHI: r10 r30 r31
  0x071f: PHI (r10v18 int) = (r10v16 int), (r10v19 int) binds: [B:326:0x071d, B:329:0x0723] A[DONT_GENERATE, DONT_INLINE]
  0x071f: PHI (r30v5 int) = (r30v1 int), (r30v6 int) binds: [B:326:0x071d, B:329:0x0723] A[DONT_GENERATE, DONT_INLINE]
  0x071f: PHI (r31v11 int) = (r31v9 int), (r31v13 int) binds: [B:326:0x071d, B:329:0x0723] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:333:0x073c  */
    /* JADX WARN: Code duplicated, block: B:335:0x073f  */
    /* JADX WARN: Code duplicated, block: B:337:0x074c  */
    /* JADX WARN: Code duplicated, block: B:338:0x074e  */
    /* JADX WARN: Code duplicated, block: B:341:0x0753  */
    /* JADX WARN: Code duplicated, block: B:342:0x075f  */
    /* JADX WARN: Code duplicated, block: B:356:0x07b2 A[DONT_INVERT, LOOP:16: B:356:0x07b2->B:360:0x07bc, LOOP_START, PHI: r30
  0x07b2: PHI (r30v2 int) = (r30v1 int), (r30v3 int) binds: [B:355:0x07b0, B:360:0x07bc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:357:0x07b4  */
    /* JADX WARN: Code duplicated, block: B:360:0x07bc A[LOOP:16: B:356:0x07b2->B:360:0x07bc, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:361:0x07c2 A[EDGE_INSN: B:361:0x07c2->B:362:0x07c3 BREAK  A[LOOP:16: B:356:0x07b2->B:360:0x07bc]] */
    /* JADX WARN: Code duplicated, block: B:370:0x07d5  */
    /* JADX WARN: Code duplicated, block: B:372:0x0803  */
    /* JADX WARN: Code duplicated, block: B:373:0x0806  */
    /* JADX WARN: Code duplicated, block: B:378:0x0827  */
    /* JADX WARN: Code duplicated, block: B:385:0x086f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:386:0x0871  */
    /* JADX WARN: Code duplicated, block: B:389:0x0883  */
    /* JADX WARN: Code duplicated, block: B:391:0x088b  */
    /* JADX WARN: Code duplicated, block: B:397:0x08ae  */
    /* JADX WARN: Code duplicated, block: B:399:0x08b3  */
    /* JADX WARN: Code duplicated, block: B:401:0x08bb  */
    /* JADX WARN: Code duplicated, block: B:405:0x08d8  */
    /* JADX WARN: Code duplicated, block: B:429:0x098e  */
    /* JADX WARN: Code duplicated, block: B:431:0x0994  */
    /* JADX WARN: Code duplicated, block: B:433:0x099f  */
    /* JADX WARN: Code duplicated, block: B:436:0x09aa A[LOOP:6: B:434:0x09a7->B:436:0x09aa, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:438:0x09da  */
    /* JADX WARN: Code duplicated, block: B:441:0x09e6  */
    /* JADX WARN: Code duplicated, block: B:442:0x09e8  */
    /* JADX WARN: Code duplicated, block: B:445:0x09f8  */
    /* JADX WARN: Code duplicated, block: B:447:0x0a04  */
    /* JADX WARN: Code duplicated, block: B:450:0x0a32  */
    /* JADX WARN: Code duplicated, block: B:452:0x0a38  */
    /* JADX WARN: Code duplicated, block: B:453:0x0a3a  */
    /* JADX WARN: Code duplicated, block: B:460:0x0a4e  */
    /* JADX WARN: Code duplicated, block: B:466:0x0a61  */
    /* JADX WARN: Code duplicated, block: B:471:0x0a6f  */
    /* JADX WARN: Code duplicated, block: B:476:0x0a85  */
    /* JADX WARN: Code duplicated, block: B:477:0x0a87  */
    /* JADX WARN: Code duplicated, block: B:479:0x0a8f  */
    /* JADX WARN: Code duplicated, block: B:483:0x0ab1  */
    /* JADX WARN: Code duplicated, block: B:484:0x0ab3  */
    /* JADX WARN: Code duplicated, block: B:487:0x0ab9  */
    /* JADX WARN: Code duplicated, block: B:488:0x0abc  */
    /* JADX WARN: Code duplicated, block: B:490:0x0abf  */
    /* JADX WARN: Code duplicated, block: B:491:0x0ac2  */
    /* JADX WARN: Code duplicated, block: B:493:0x0ac6  */
    /* JADX WARN: Code duplicated, block: B:495:0x0aca  */
    /* JADX WARN: Code duplicated, block: B:496:0x0acd  */
    /* JADX WARN: Code duplicated, block: B:498:0x0ad1  */
    /* JADX WARN: Code duplicated, block: B:499:0x0ad7  */
    /* JADX WARN: Code duplicated, block: B:502:0x0ae3  */
    /* JADX WARN: Code duplicated, block: B:504:0x0af1  */
    /* JADX WARN: Code duplicated, block: B:505:0x0b05  */
    /* JADX WARN: Code duplicated, block: B:508:0x0b0f  */
    /* JADX WARN: Code duplicated, block: B:510:0x0b39  */
    /* JADX WARN: Code duplicated, block: B:513:0x0b40  */
    /* JADX WARN: Code duplicated, block: B:517:0x0b48 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:525:0x0b8b  */
    /* JADX WARN: Code duplicated, block: B:526:0x0ba5  */
    /* JADX WARN: Code duplicated, block: B:548:0x08c1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:554:0x0a44 A[EDGE_INSN: B:554:0x0a44->B:457:0x0a44 BREAK  A[LOOP:8: B:448:0x0a2f->B:456:0x0a41], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:556:0x0a41 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:557:0x0a5b A[ADDED_TO_REGION, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:559:0x0a7c A[ADDED_TO_REGION, EDGE_INSN: B:559:0x0a7c->B:474:0x0a7c BREAK  A[LOOP:10: B:469:0x0a69->B:473:0x0a75], REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:564:0x0b59 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:567:0x079c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:568:0x06f5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:573:0x06ed A[EDGE_INSN: B:573:0x06ed->B:318:0x06ed BREAK  A[LOOP:14: B:314:0x06d0->B:317:0x06d8], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:576:0x07c2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:577:0x07ba A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:580:0x0221 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:581:0x01f5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:582:0x026a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x016a  */
    /* JADX WARN: Code duplicated, block: B:79:0x016d  */
    /* JADX WARN: Code duplicated, block: B:82:0x017a  */
    /* JADX WARN: Code duplicated, block: B:83:0x017d  */
    /* JADX WARN: Code duplicated, block: B:86:0x018b  */
    /* JADX WARN: Code duplicated, block: B:88:0x0192  */
    /* JADX WARN: Code duplicated, block: B:91:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:92:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:95:0x01de  */
    /* JADX WARN: Code duplicated, block: B:96:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:99:0x01e8  */
    public static ArrayList j(mcl mclVar, cde cdeVar, long j, DrmInitData drmInitData, boolean z, boolean z2, t3e t3eVar, boolean z3) {
        int i;
        int i2;
        long j2;
        long jX;
        long jB;
        int i3;
        int i4;
        boolean z4;
        ck3 ck3Var;
        long j3;
        long j4;
        long jX2;
        long j5;
        lop lopVar;
        int iE;
        int i5;
        long jB2;
        int i6;
        int i7;
        ArrayList arrayList;
        int i8;
        long j6;
        ArrayList arrayList2;
        int i9;
        char[] cArr;
        int i10;
        String str;
        ncl nclVarH;
        zj3 zj3VarI;
        mcl mclVarG;
        int iM;
        ufg ufgVar;
        ufg ufgVar2;
        a aVar;
        int i11;
        bbz bbzVar;
        lcl lclVar;
        f2l f2lVar;
        f2l f2lVar2;
        mcl mclVarG2;
        Pair pairCreate;
        ncl nclVarH2;
        char c;
        int i12;
        int i13;
        int i14;
        long jF;
        yj3 bk3Var;
        boolean z5;
        int iD;
        int iD2;
        int iD3;
        int iN;
        boolean z6;
        ArrayList arrayList3;
        boolean z7;
        long[] jArr;
        lop lopVar2;
        int[] iArrCopyOf;
        yj3 yj3Var;
        long[] jArr2;
        int[] iArr;
        lop lopVar3;
        int i15;
        int i16;
        long j7;
        long j8;
        long j9;
        int iM2;
        int i17;
        int i18;
        int iD4;
        int i19;
        int i20;
        String str2;
        long[] jArrCopyOf;
        long[] jArr3;
        int i21;
        int[] iArrCopyOf2;
        boolean z8;
        String str3;
        int i22;
        long j10;
        int i23;
        int[] iArr2;
        long j11;
        long j12;
        int i24;
        boolean zA;
        int i25;
        int iE2;
        long[] jArr4;
        int[] iArr3;
        long j13;
        long j14;
        int iD5;
        int i26;
        long[] jArr5;
        int[] iArr4;
        long j15;
        int i27;
        long j16;
        a aVar2;
        ufg ufgVar3;
        ufg ufgVar4;
        long jX3;
        int[] iArrW;
        long[] jArr6;
        int i28;
        bbz bbzVar2;
        int i29;
        long[] jArr7;
        int[] iArr5;
        int[] iArr6;
        int i30;
        boolean z9;
        int[] iArr7;
        int[] iArr8;
        int i31;
        int i32;
        int i33;
        boolean z10;
        int[] iArr9;
        int[] iArr10;
        int[] iArr11;
        boolean z11;
        boolean z12;
        long[] jArr8;
        int[] iArr12;
        int[] iArr13;
        ArrayList arrayList4;
        long[] jArr9;
        int i34;
        boolean z13;
        int i35;
        long jA;
        a aVar3;
        bbz bbzVar3;
        uez uezVar;
        long jA2;
        boolean z14;
        int i36;
        long[] jArr10;
        int i37;
        int[] iArr14;
        int i38;
        int i39;
        long jX4;
        long jA3;
        int[] iArr15;
        int i40;
        long jX5;
        int i41;
        int i42;
        int i43;
        int i44;
        int i45;
        int i46;
        boolean z15;
        int i47;
        long jA4;
        int i48;
        uez uezVar2;
        long jA5;
        int i49;
        long jX6;
        long jX7;
        int i50;
        long[] jArr11;
        int[] iArr16;
        long j17;
        int iMax;
        int i51;
        int iG;
        int[] iArr17;
        int i52;
        int i53;
        int i54;
        int i55;
        int i56;
        long j18;
        int iMax2;
        int i57;
        int i58;
        int i59;
        mcl mclVar2 = mclVar;
        ArrayList arrayList5 = mclVar2.f;
        ArrayList arrayList6 = new ArrayList();
        int i60 = 0;
        while (i60 < arrayList5.size()) {
            mcl mclVar3 = (mcl) arrayList5.get(i60);
            if (mclVar3.c != 1953653099) {
                arrayList = arrayList5;
                arrayList2 = arrayList6;
                i2 = i60;
            } else {
                ncl nclVarH3 = mclVar2.h(1836476516);
                nclVarH3.getClass();
                mcl mclVarG3 = mclVar3.g(1835297121);
                mclVarG3.getClass();
                ncl nclVarH4 = mclVarG3.h(1751411826);
                nclVarH4.getClass();
                lop lopVar4 = nclVarH4.d;
                lopVar4.M(16);
                int iM3 = lopVar4.m();
                if (iM3 == 1936684398) {
                    i = 1;
                } else if (iM3 == 1986618469) {
                    i = 2;
                } else if (iM3 == 1952807028 || iM3 == 1935832172 || iM3 == 1937072756 || iM3 == 1668047728 || iM3 == 1937072752) {
                    i = 3;
                } else {
                    i = iM3 == 1835365473 ? 5 : -1;
                }
                String str4 = "BoxParsers";
                int i61 = 1;
                i2 = i60;
                if (i == -1) {
                    t3eVar = t3eVar;
                    arrayList = arrayList5;
                    arrayList2 = arrayList6;
                    mclVar3 = mclVar3;
                    str4 = "BoxParsers";
                    bbzVar = null;
                    j2 = 0;
                } else {
                    j2 = 0;
                    ncl nclVarH5 = mclVar3.h(1953196132);
                    nclVarH5.getClass();
                    lop lopVar5 = nclVarH5.d;
                    lopVar5.M(8);
                    int iE3 = e(lopVar5.m());
                    lopVar5.N(iE3 != 0 ? 16 : 8);
                    int iM4 = lopVar5.m();
                    lopVar5.N(4);
                    int i62 = lopVar5.b;
                    int i63 = iE3 == 0 ? 4 : 8;
                    int i64 = 0;
                    while (true) {
                        jX = -9223372036854775807L;
                        if (i64 >= i63) {
                            lopVar5.N(i63);
                        } else {
                            if (lopVar5.a[i62 + i64] != -1) {
                                jB = iE3 == 0 ? lopVar5.B() : lopVar5.F();
                                if (jB != 0) {
                                    break;
                                }
                                break;
                            }
                            i64++;
                        }
                        jB = -9223372036854775807L;
                        break;
                    }
                    lopVar5.N(10);
                    int iG2 = lopVar5.G();
                    lopVar5.N(4);
                    int iM5 = lopVar5.m();
                    int iM6 = lopVar5.m();
                    lopVar5.N(4);
                    int iM7 = lopVar5.m();
                    int iM8 = lopVar5.m();
                    if (iM5 == 0 && iM6 == 65536 && ((iM7 == -65536 || iM7 == 65536) && iM8 == 0)) {
                        i3 = 90;
                    } else if (iM5 == 0 && iM6 == -65536 && ((iM7 == 65536 || iM7 == -65536) && iM8 == 0)) {
                        i3 = 270;
                    } else {
                        if ((iM5 == -65536 || iM5 == 65536) && iM6 == 0 && iM7 == 0 && iM8 == -65536) {
                            i3 = 180;
                        } else {
                            i4 = 0;
                        }
                        lopVar5.N(16);
                        short sW = lopVar5.w();
                        lopVar5.N(2);
                        short sW2 = lopVar5.w();
                        if ((((long) iM5) * ((long) iM8)) - (((long) iM6) * ((long) iM7)) < 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        ck3Var = new ck3(iM4, jB, iG2, i4, z4, sW, sW2);
                        if (j == -9223372036854775807L) {
                            j3 = jB;
                        } else {
                            j3 = j;
                        }
                        j4 = g(nclVarH3.d).c;
                        if (j3 == -9223372036854775807L) {
                            j5 = j4;
                            jX2 = -9223372036854775807L;
                        } else {
                            String str5 = va20.a;
                            jX2 = va20.X(j3, 1000000L, j4, RoundingMode.DOWN);
                            j5 = j4;
                        }
                        mcl mclVarG4 = mclVarG3.g(1835626086);
                        mclVarG4.getClass();
                        mcl mclVarG5 = mclVarG4.g(1937007212);
                        mclVarG5.getClass();
                        ncl nclVarH6 = mclVarG3.h(1835296868);
                        nclVarH6.getClass();
                        lopVar = nclVarH6.d;
                        lopVar.M(8);
                        iE = e(lopVar.m());
                        if (iE == 0) {
                            i5 = 8;
                        } else {
                            i5 = 16;
                        }
                        lopVar.N(i5);
                        jB2 = lopVar.B();
                        i6 = lopVar.b;
                        if (iE == 0) {
                            i7 = 4;
                        } else {
                            i7 = 8;
                        }
                        arrayList = arrayList5;
                        i8 = 0;
                        while (true) {
                            if (i8 < i7) {
                                lopVar.N(i7);
                                break;
                            }
                            i13 = i8;
                            i14 = iE;
                            if (lopVar.a[i6 + i13] != -1) {
                                if (i14 == 0) {
                                    jF = lopVar.B();
                                } else {
                                    jF = lopVar.F();
                                }
                                if (jF != 0) {
                                    String str6 = va20.a;
                                    jX = va20.X(jF, 1000000L, jB2, RoundingMode.DOWN);
                                }
                                break;
                            }
                            arrayList6 = arrayList6;
                            i8 = i13 + 1;
                            iE = i14;
                        }
                        j6 = jX;
                        int iG3 = lopVar.G();
                        char c2 = (char) (((iG3 >> 10) & 31) + 96);
                        char c3 = (char) (((iG3 >> 5) & 31) + 96);
                        char c4 = (char) ((iG3 & 31) + 96);
                        arrayList2 = arrayList6;
                        i9 = 3;
                        cArr = new char[]{c2, c3, c4};
                        i10 = 0;
                        while (true) {
                            if (i10 < i9) {
                                str = new String(cArr);
                                break;
                            }
                            c = cArr[i10];
                            i12 = i10;
                            if (c >= 'a' || c > 'z') {
                                str = null;
                                break;
                            }
                            i10 = i12 + 1;
                            i9 = 3;
                        }
                        nclVarH = mclVarG5.h(1937011556);
                        if (nclVarH == null) {
                            sm30.I("BoxParsers", "Ignoring track where sample table (stbl) box is missing a sample description (stsd).");
                            mclVar3 = mclVar3;
                            str4 = "BoxParsers";
                        } else {
                            zj3VarI = i(nclVarH.d, ck3Var, str, drmInitData, z2);
                            mclVarG = mclVar3.g(1953654118);
                            if (mclVarG != null || (nclVarH2 = mclVarG.h(1667785072)) == null) {
                                iM = -1;
                            } else {
                                lop lopVar6 = nclVarH2.d;
                                lopVar6.M(8);
                                if (lopVar6.a() >= 4) {
                                    iM = lopVar6.m();
                                } else {
                                    iM = -1;
                                }
                            }
                            if (!z || (mclVarG2 = mclVar3.g(1701082227)) == null) {
                                j6 = j6;
                                mclVar3 = mclVar3;
                                jX2 = jX2;
                                iM = iM;
                                str4 = "BoxParsers";
                            } else {
                                ncl nclVarH7 = mclVarG2.h(1701606260);
                                if (nclVarH7 == null) {
                                    pairCreate = null;
                                } else {
                                    lop lopVar7 = nclVarH7.d;
                                    lopVar7.M(8);
                                    int iE4 = e(lopVar7.m());
                                    int iD6 = lopVar7.D();
                                    ln1.r(iD6, "Invalid initialCapacity: %s", iD6 >= 0);
                                    long[] jArr12 = new long[iD6];
                                    ln1.r(iD6, "Invalid initialCapacity: %s", iD6 >= 0);
                                    long[] jArrCopyOf2 = new long[iD6];
                                    int i65 = 0;
                                    long[] jArrCopyOf3 = jArr12;
                                    int i66 = 0;
                                    int i67 = 0;
                                    while (i66 < iD6) {
                                        long jF2 = iE4 == i61 ? lopVar7.F() : lopVar7.B();
                                        int i68 = i67 + 1;
                                        int i69 = i66;
                                        if (i68 > jArrCopyOf3.length) {
                                            int length = jArrCopyOf3.length;
                                            if (i68 < 0) {
                                                k530.h("cannot store more than MAX_VALUE elements");
                                                return null;
                                            }
                                            int iHighestOneBit = length + (length >> 1) + 1;
                                            if (iHighestOneBit < i68) {
                                                iHighestOneBit = Integer.highestOneBit(i67) << 1;
                                            }
                                            if (iHighestOneBit < 0) {
                                                iHighestOneBit = Integer.MAX_VALUE;
                                            }
                                            jArrCopyOf3 = Arrays.copyOf(jArrCopyOf3, iHighestOneBit);
                                        }
                                        long[] jArr13 = jArrCopyOf3;
                                        jArrCopyOf3[i67] = jF2;
                                        int i70 = i67 + 1;
                                        int i71 = i65 + 1;
                                        long jT = iE4 == 1 ? lopVar7.t() : lopVar7.m();
                                        if (i71 > jArrCopyOf2.length) {
                                            int length2 = jArrCopyOf2.length;
                                            if (i71 < 0) {
                                                k530.h("cannot store more than MAX_VALUE elements");
                                                return null;
                                            }
                                            int iHighestOneBit2 = length2 + (length2 >> 1) + 1;
                                            if (iHighestOneBit2 < i71) {
                                                iHighestOneBit2 = Integer.highestOneBit(i65) << 1;
                                            }
                                            if (iHighestOneBit2 < 0) {
                                                iHighestOneBit2 = Integer.MAX_VALUE;
                                            }
                                            jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, iHighestOneBit2);
                                        }
                                        long[] jArr14 = jArrCopyOf2;
                                        jArrCopyOf2[i65] = jT;
                                        i65++;
                                        if (lopVar7.w() != 1) {
                                            k530.l("Unsupported media rate.");
                                            return null;
                                        }
                                        lopVar7.N(2);
                                        jArrCopyOf2 = jArr14;
                                        i66 = i69 + 1;
                                        jArrCopyOf3 = jArr13;
                                        i67 = i70;
                                        i61 = 1;
                                    }
                                    ufg ufgVar5 = ufg.d;
                                    ufg ufgVar6 = i67 == 0 ? ufgVar5 : new ufg(i67, jArrCopyOf3);
                                    if (i65 != 0) {
                                        ufgVar5 = new ufg(i65, jArrCopyOf2);
                                    }
                                    pairCreate = Pair.create(ufgVar6, ufgVar5);
                                }
                                if (pairCreate != null) {
                                    ufgVar2 = (ufg) pairCreate.first;
                                    ufgVar = (ufg) pairCreate.second;
                                }
                                aVar = (a) zj3VarI.d;
                                if (aVar != null) {
                                    i11 = ck3Var.b;
                                    if (i11 != 0) {
                                        lclVar = new lcl(i11);
                                        nud nudVarA = aVar.a();
                                        f2lVar = ((a) zj3VarI.d).m;
                                        if (f2lVar != null) {
                                            f2lVar2 = f2lVar.a(lclVar);
                                        } else {
                                            f2lVar2 = new f2l(lclVar);
                                        }
                                        nudVarA.l = f2lVar2;
                                        aVar = new a(nudVarA);
                                    }
                                    boolean z16 = !Objects.equals(aVar.p, "text/x-unknown");
                                    zaz zazVar = new zaz();
                                    zazVar.m = true;
                                    zazVar.n = -1;
                                    zazVar.a = ck3Var.a;
                                    zazVar.b = i;
                                    zazVar.c = jB2;
                                    zazVar.d = j5;
                                    zazVar.e = jX2;
                                    zazVar.f = j6;
                                    zazVar.g = aVar;
                                    zazVar.h = zj3VarI.b;
                                    zazVar.i = (ebz[]) ((ebz[]) zj3VarI.c).clone();
                                    zazVar.j = zj3VarI.a;
                                    zazVar.k = ufgVar2;
                                    zazVar.l = ufgVar;
                                    zazVar.m = z16;
                                    zazVar.n = iM;
                                    zazVar.g.getClass();
                                    bbzVar = new bbz(zazVar);
                                    t3eVar = t3eVar;
                                }
                            }
                            ufgVar = null;
                            ufgVar2 = null;
                            aVar = (a) zj3VarI.d;
                            if (aVar != null) {
                                i11 = ck3Var.b;
                                if (i11 != 0) {
                                    lclVar = new lcl(i11);
                                    nud nudVarA2 = aVar.a();
                                    f2lVar = ((a) zj3VarI.d).m;
                                    if (f2lVar != null) {
                                        f2lVar2 = f2lVar.a(lclVar);
                                    } else {
                                        f2lVar2 = new f2l(lclVar);
                                    }
                                    nudVarA2.l = f2lVar2;
                                    aVar = new a(nudVarA2);
                                }
                                boolean z17 = !Objects.equals(aVar.p, "text/x-unknown");
                                zaz zazVar2 = new zaz();
                                zazVar2.m = true;
                                zazVar2.n = -1;
                                zazVar2.a = ck3Var.a;
                                zazVar2.b = i;
                                zazVar2.c = jB2;
                                zazVar2.d = j5;
                                zazVar2.e = jX2;
                                zazVar2.f = j6;
                                zazVar2.g = aVar;
                                zazVar2.h = zj3VarI.b;
                                zazVar2.i = (ebz[]) ((ebz[]) zj3VarI.c).clone();
                                zazVar2.j = zj3VarI.a;
                                zazVar2.k = ufgVar2;
                                zazVar2.l = ufgVar;
                                zazVar2.m = z17;
                                zazVar2.n = iM;
                                zazVar2.g.getClass();
                                bbzVar = new bbz(zazVar2);
                                t3eVar = t3eVar;
                            }
                        }
                        bbzVar = null;
                    }
                    i4 = i3;
                    lopVar5.N(16);
                    short sW3 = lopVar5.w();
                    lopVar5.N(2);
                    short sW4 = lopVar5.w();
                    if ((((long) iM5) * ((long) iM8)) - (((long) iM6) * ((long) iM7)) < 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    ck3Var = new ck3(iM4, jB, iG2, i4, z4, sW3, sW4);
                    if (j == -9223372036854775807L) {
                        j3 = jB;
                    } else {
                        j3 = j;
                    }
                    j4 = g(nclVarH3.d).c;
                    if (j3 == -9223372036854775807L) {
                        j5 = j4;
                        jX2 = -9223372036854775807L;
                    } else {
                        String str7 = va20.a;
                        jX2 = va20.X(j3, 1000000L, j4, RoundingMode.DOWN);
                        j5 = j4;
                    }
                    mcl mclVarG6 = mclVarG3.g(1835626086);
                    mclVarG6.getClass();
                    mcl mclVarG7 = mclVarG6.g(1937007212);
                    mclVarG7.getClass();
                    ncl nclVarH8 = mclVarG3.h(1835296868);
                    nclVarH8.getClass();
                    lopVar = nclVarH8.d;
                    lopVar.M(8);
                    iE = e(lopVar.m());
                    if (iE == 0) {
                        i5 = 8;
                    } else {
                        i5 = 16;
                    }
                    lopVar.N(i5);
                    jB2 = lopVar.B();
                    i6 = lopVar.b;
                    if (iE == 0) {
                        i7 = 4;
                    } else {
                        i7 = 8;
                    }
                    arrayList = arrayList5;
                    i8 = 0;
                    while (true) {
                        if (i8 < i7) {
                            lopVar.N(i7);
                            break;
                        }
                        i13 = i8;
                        i14 = iE;
                        if (lopVar.a[i6 + i13] != -1) {
                            if (i14 == 0) {
                                jF = lopVar.B();
                            } else {
                                jF = lopVar.F();
                            }
                            if (jF != 0) {
                                String str8 = va20.a;
                                jX = va20.X(jF, 1000000L, jB2, RoundingMode.DOWN);
                            }
                            break;
                            break;
                        }
                        arrayList6 = arrayList6;
                        i8 = i13 + 1;
                        iE = i14;
                    }
                    j6 = jX;
                    int iG4 = lopVar.G();
                    char c5 = (char) (((iG4 >> 10) & 31) + 96);
                    char c6 = (char) (((iG4 >> 5) & 31) + 96);
                    char c7 = (char) ((iG4 & 31) + 96);
                    arrayList2 = arrayList6;
                    i9 = 3;
                    cArr = new char[]{c5, c6, c7};
                    i10 = 0;
                    while (true) {
                        if (i10 < i9) {
                            str = new String(cArr);
                            break;
                        }
                        c = cArr[i10];
                        i12 = i10;
                        if (c >= 'a') {
                        }
                        str = null;
                        break;
                        i10 = i12 + 1;
                        i9 = 3;
                    }
                    nclVarH = mclVarG7.h(1937011556);
                    if (nclVarH == null) {
                        sm30.I("BoxParsers", "Ignoring track where sample table (stbl) box is missing a sample description (stsd).");
                        mclVar3 = mclVar3;
                        str4 = "BoxParsers";
                    } else {
                        zj3VarI = i(nclVarH.d, ck3Var, str, drmInitData, z2);
                        mclVarG = mclVar3.g(1953654118);
                        if (mclVarG != null) {
                            iM = -1;
                        } else {
                            iM = -1;
                        }
                        if (z) {
                            j6 = j6;
                            mclVar3 = mclVar3;
                            jX2 = jX2;
                            iM = iM;
                            str4 = "BoxParsers";
                            ufgVar = null;
                            ufgVar2 = null;
                        } else {
                            j6 = j6;
                            mclVar3 = mclVar3;
                            jX2 = jX2;
                            iM = iM;
                            str4 = "BoxParsers";
                            ufgVar = null;
                            ufgVar2 = null;
                        }
                        aVar = (a) zj3VarI.d;
                        if (aVar != null) {
                            i11 = ck3Var.b;
                            if (i11 != 0) {
                                lclVar = new lcl(i11);
                                nud nudVarA3 = aVar.a();
                                f2lVar = ((a) zj3VarI.d).m;
                                if (f2lVar != null) {
                                    f2lVar2 = f2lVar.a(lclVar);
                                } else {
                                    f2lVar2 = new f2l(lclVar);
                                }
                                nudVarA3.l = f2lVar2;
                                aVar = new a(nudVarA3);
                            }
                            boolean z18 = !Objects.equals(aVar.p, "text/x-unknown");
                            zaz zazVar3 = new zaz();
                            zazVar3.m = true;
                            zazVar3.n = -1;
                            zazVar3.a = ck3Var.a;
                            zazVar3.b = i;
                            zazVar3.c = jB2;
                            zazVar3.d = j5;
                            zazVar3.e = jX2;
                            zazVar3.f = j6;
                            zazVar3.g = aVar;
                            zazVar3.h = zj3VarI.b;
                            zazVar3.i = (ebz[]) ((ebz[]) zj3VarI.c).clone();
                            zazVar3.j = zj3VarI.a;
                            zazVar3.k = ufgVar2;
                            zazVar3.l = ufgVar;
                            zazVar3.m = z18;
                            zazVar3.n = iM;
                            zazVar3.g.getClass();
                            bbzVar = new bbz(zazVar3);
                            t3eVar = t3eVar;
                        }
                    }
                    bbzVar = null;
                }
                bbz bbzVar4 = (bbz) t3eVar.apply(bbzVar);
                if (bbzVar4 == null) {
                    arrayList2 = arrayList2;
                } else {
                    a aVar4 = bbzVar4.g;
                    mcl mclVarG8 = mclVar3.g(1835297121);
                    mclVarG8.getClass();
                    mcl mclVarG9 = mclVarG8.g(1835626086);
                    mclVarG9.getClass();
                    mcl mclVarG10 = mclVarG9.g(1937007212);
                    mclVarG10.getClass();
                    ncl nclVarH9 = mclVarG10.h(1937011578);
                    if (nclVarH9 != null) {
                        bk3Var = new ak3(nclVarH9, aVar4);
                    } else {
                        ncl nclVarH10 = mclVarG10.h(1937013298);
                        if (nclVarH10 == null) {
                            throw ParserException.a("Track has no sample table size information", null);
                        }
                        bk3Var = new bk3(nclVarH10);
                    }
                    int iO = bk3Var.o();
                    if (iO == 0) {
                        uezVar = new uez(bbzVar4, new long[0], new int[0], 0, new long[0], new int[0], new int[0], false, 0L, 0);
                    } else {
                        if (bbzVar4.b == 2) {
                            long j19 = bbzVar4.f;
                            if (j19 > j2) {
                                nud nudVarA4 = aVar4.a();
                                nudVarA4.a(iO / (j19 / 1000000.0f));
                                a aVar5 = new a(nudVarA4);
                                zaz zazVarA = bbzVar4.a();
                                zazVarA.g = aVar5;
                                bbzVar4 = new bbz(zazVarA);
                            }
                        }
                        a aVar6 = bbzVar4.g;
                        ncl nclVarH11 = mclVarG10.h(1937007471);
                        if (nclVarH11 == null) {
                            nclVarH11 = mclVarG10.h(1668232756);
                            nclVarH11.getClass();
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        lop lopVar8 = nclVarH11.d;
                        ncl nclVarH12 = mclVarG10.h(1937011555);
                        nclVarH12.getClass();
                        lop lopVar9 = nclVarH12.d;
                        ncl nclVarH13 = mclVarG10.h(1937011827);
                        nclVarH13.getClass();
                        lop lopVar10 = nclVarH13.d;
                        ncl nclVarH14 = mclVarG10.h(1937011571);
                        lop lopVar11 = nclVarH14 != null ? nclVarH14.d : null;
                        ncl nclVarH15 = mclVarG10.h(1668576371);
                        lop lopVar12 = nclVarH15 != null ? nclVarH15.d : null;
                        wj3 wj3Var = new wj3(lopVar9, lopVar8, z5);
                        lopVar10.M(12);
                        int iD7 = lopVar10.D() - 1;
                        int iD8 = lopVar10.D();
                        int iD9 = lopVar10.D();
                        if (lopVar12 != null) {
                            lopVar12.M(12);
                            iD = lopVar12.D();
                        } else {
                            iD = 0;
                        }
                        if (lopVar11 != null) {
                            lopVar11.M(12);
                            iD2 = lopVar11.D();
                            if (iD2 > 0) {
                                iD3 = lopVar11.D() - 1;
                            } else {
                                lopVar11 = null;
                            }
                            iN = bk3Var.n();
                            String str9 = aVar6.p;
                            if (iN == -1 && (("audio/raw".equals(str9) || "audio/g711-mlaw".equals(str9) || "audio/g711-alaw".equals(str9)) && iD7 == 0 && iD == 0 && iD2 == 0)) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            arrayList3 = new ArrayList();
                            if (lopVar11 == null) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            if (z6) {
                                i50 = wj3Var.a;
                                jArr11 = new long[i50];
                                iArr16 = new int[i50];
                                while (wj3Var.a()) {
                                    int i72 = wj3Var.b;
                                    jArr11[i72] = wj3Var.d;
                                    iArr16[i72] = wj3Var.c;
                                }
                                j17 = iD9;
                                iMax = Math.max(1, 8192 / iN);
                                iG = 0;
                                for (i51 = 0; i51 < i50; i51++) {
                                    iG += va20.g(iArr16[i51], iMax);
                                }
                                jArr3 = new long[iG];
                                iArr17 = new int[iG];
                                jArrCopyOf = new long[iG];
                                iArrCopyOf2 = new int[iG];
                                i52 = 0;
                                i53 = 0;
                                i54 = 0;
                                i55 = 0;
                                i56 = 0;
                                while (i53 < i50) {
                                    int i73 = iArr16[i53];
                                    j18 = jArr11[i53];
                                    int i74 = i56;
                                    int i75 = i50;
                                    iMax2 = i55;
                                    i57 = i74;
                                    i58 = i52;
                                    i59 = i73;
                                    while (i59 > 0) {
                                        int iMin = Math.min(iMax, i59);
                                        jArr3[i57] = j18;
                                        int i76 = i59;
                                        int i77 = iN * iMin;
                                        iArr17[i57] = i77;
                                        i58 += i77;
                                        iMax2 = Math.max(iMax2, i77);
                                        long j20 = j17;
                                        jArrCopyOf[i57] = j20 * ((long) i54);
                                        iArrCopyOf2[i57] = 1;
                                        j18 += (long) iArr17[i57];
                                        i54 += iMin;
                                        i59 = i76 - iMin;
                                        i57++;
                                        iArr16 = iArr16;
                                        j17 = j20;
                                    }
                                    i53++;
                                    int i78 = i57;
                                    i55 = iMax2;
                                    i50 = i75;
                                    i56 = i78;
                                    i52 = i58;
                                }
                                long j21 = j17 * ((long) i54);
                                j11 = i52;
                                if (z3) {
                                    jArr3 = new long[0];
                                }
                                if (z3) {
                                    iArr17 = new int[0];
                                }
                                if (z3) {
                                    jArrCopyOf = new long[0];
                                }
                                if (z3) {
                                    iArrCopyOf2 = new int[0];
                                }
                                j10 = j21;
                                i22 = iG;
                                iArr2 = iArr17;
                                i23 = i55;
                                arrayList3 = arrayList3;
                            } else {
                                if (z3) {
                                    jArr = new long[0];
                                } else {
                                    jArr = new long[iO];
                                }
                                lopVar2 = lopVar12;
                                if (z3) {
                                    iArrCopyOf = new int[0];
                                } else {
                                    iArrCopyOf = new int[iO];
                                }
                                yj3Var = bk3Var;
                                if (z3) {
                                    jArr2 = new long[0];
                                } else {
                                    jArr2 = new long[iO];
                                }
                                int i79 = iD2;
                                if (z3) {
                                    iArr = new int[0];
                                } else {
                                    iArr = new int[iO];
                                }
                                lopVar3 = lopVar11;
                                i15 = iD;
                                i16 = i79;
                                j7 = j2;
                                j8 = j7;
                                j9 = j8;
                                iO = 0;
                                iM2 = 0;
                                i17 = 0;
                                i18 = 0;
                                iD4 = 0;
                                while (true) {
                                    if (iO < iO) {
                                        i19 = iD7;
                                        i20 = iD8;
                                        str2 = str4;
                                        jArrCopyOf = jArr2;
                                        jArr3 = jArr;
                                        i21 = i18;
                                        iArrCopyOf2 = iArr;
                                        break;
                                    }
                                    j12 = j9;
                                    i24 = i18;
                                    zA = true;
                                    while (i24 == 0) {
                                        zA = wj3Var.a();
                                        if (zA) {
                                            break;
                                        }
                                        int i80 = iD7;
                                        long j22 = wj3Var.d;
                                        i24 = wj3Var.c;
                                        j12 = j22;
                                        iD7 = i80;
                                        iD8 = iD8;
                                        iO = iO;
                                    }
                                    i25 = iO;
                                    i19 = iD7;
                                    i20 = iD8;
                                    if (!zA) {
                                        str2 = str4;
                                        sm30.I(str2, "Unexpected end of chunk data");
                                        if (z3) {
                                            jArrCopyOf = jArr2;
                                            iArrCopyOf2 = iArr;
                                            jArr3 = jArr;
                                        } else {
                                            long[] jArrCopyOf4 = Arrays.copyOf(jArr, iO);
                                            iArrCopyOf = Arrays.copyOf(iArrCopyOf, iO);
                                            jArr3 = jArrCopyOf4;
                                            jArrCopyOf = Arrays.copyOf(jArr2, iO);
                                            iArrCopyOf2 = Arrays.copyOf(iArr, iO);
                                        }
                                        i21 = i24;
                                        break;
                                    }
                                    String str10 = str4;
                                    if (lopVar2 != null) {
                                        while (iD4 == 0 && i15 > 0) {
                                            iD4 = lopVar2.D();
                                            iM2 = lopVar2.m();
                                            i15--;
                                        }
                                        iD4--;
                                    }
                                    iE2 = yj3Var.e();
                                    jArr4 = jArr2;
                                    iArr3 = iArr;
                                    j13 = iE2;
                                    j8 += j13;
                                    if (iE2 > i17) {
                                        i17 = iE2;
                                    }
                                    if (z3) {
                                        j14 = j13;
                                    } else {
                                        jArr[iO] = j12;
                                        iArrCopyOf[iO] = iE2;
                                        j14 = j13;
                                        jArr4[iO] = j7 + ((long) iM2);
                                        if (lopVar3 == null) {
                                            i26 = 1;
                                        } else {
                                            i26 = 0;
                                        }
                                        iArr3[iO] = i26;
                                        if (iO == iD3) {
                                            iArr3[iO] = 1;
                                            arrayList3.add(Integer.valueOf(iO));
                                        }
                                    }
                                    if (lopVar3 != null && iO == iD3 && (i16 = i16 - 1) > 0) {
                                        iD3 = lopVar3.D() - 1;
                                    }
                                    j7 += (long) iD9;
                                    iD5 = i20 - 1;
                                    if (iD5 != 0 && i19 > 0) {
                                        iD5 = lopVar10.D();
                                        iD9 = lopVar10.m();
                                        i19--;
                                    }
                                    i18 = i24 - 1;
                                    iO++;
                                    j9 = j12 + j14;
                                    jArr2 = jArr4;
                                    iArr = iArr3;
                                    iD8 = iD5;
                                    str4 = str10;
                                    iD7 = i19;
                                    iO = i25;
                                }
                                long j23 = j7 + ((long) iM2);
                                if (lopVar2 != null) {
                                    z8 = true;
                                    break;
                                }
                                while (true) {
                                    if (i15 > 0) {
                                        z8 = true;
                                        break;
                                    }
                                    if (lopVar2.D() != 0) {
                                        z8 = false;
                                        break;
                                    }
                                    lopVar2.m();
                                    i15--;
                                }
                                if (i16 == 0 || i20 != 0 || i21 != 0 || i19 != 0 || iD4 != 0 || !z8) {
                                    StringBuilder sb = new StringBuilder("Inconsistent stbl box for track ");
                                    h18.o(bbzVar4.a, i16, ": remainingSynchronizationSamples ", ", remainingSamplesAtTimestampDelta ", sb);
                                    h18.o(i20, i21, ", remainingSamplesInChunk ", ", remainingTimestampDeltaChanges ", sb);
                                    sb.append(i19);
                                    sb.append(", remainingSamplesAtTimestampOffset ");
                                    sb.append(iD4);
                                    if (z8) {
                                        str3 = "";
                                    } else {
                                        str3 = ", ctts invalid";
                                    }
                                    sb.append(str3);
                                    sm30.I(str2, sb.toString());
                                }
                                i22 = iO;
                                j10 = j23;
                                i23 = i17;
                                iArr2 = iArrCopyOf;
                                j11 = j8;
                            }
                            jArr5 = jArr3;
                            iArr4 = iArrCopyOf2;
                            j15 = bbzVar4.f;
                            if (j15 > j2) {
                                jX7 = va20.X(8 * j11, 1000000L, j15, RoundingMode.HALF_DOWN);
                                if (jX7 > j2 && jX7 < 2147483647L) {
                                    nud nudVarA5 = aVar6.a();
                                    nudVarA5.i = (int) jX7;
                                    a aVar7 = new a(nudVarA5);
                                    zaz zazVarA2 = bbzVar4.a();
                                    zazVarA2.g = aVar7;
                                    bbzVar4 = new bbz(zazVarA2);
                                }
                            }
                            i27 = bbzVar4.b;
                            j16 = bbzVar4.c;
                            aVar2 = bbzVar4.g;
                            ufgVar3 = bbzVar4.j;
                            ufgVar4 = bbzVar4.i;
                            RoundingMode roundingMode = RoundingMode.DOWN;
                            jX3 = va20.X(j10, 1000000L, j16, roundingMode);
                            iArrW = j62.W(arrayList3);
                            if (ufgVar4 == null) {
                                if (!z3) {
                                    va20.W(jArrCopyOf, j16);
                                }
                                uezVar2 = new uez(bbzVar4, jArr5, iArr2, i23, jArrCopyOf, iArr4, iArrW, z7, jX3, i22);
                            } else {
                                jArr6 = jArrCopyOf;
                                i28 = ufgVar4.c;
                                if (z3) {
                                    ufgVar3.getClass();
                                    if (i28 == 1 || ufgVar4.a(0) != j2) {
                                        jA5 = j2;
                                        for (i49 = 0; i49 < i28; i49++) {
                                            if (ufgVar3.a(i49) != -1) {
                                                jA5 = ufgVar4.a(i49) + jA5;
                                            }
                                        }
                                        jX6 = va20.X(jA5, 1000000L, bbzVar4.d, RoundingMode.DOWN);
                                    } else {
                                        jX6 = va20.X(j10 - ufgVar3.a(0), 1000000L, bbzVar4.c, roundingMode);
                                    }
                                    uezVar2 = new uez(bbzVar4, jArr5, iArr2, i23, jArr6, iArr4, iArrW, z7, jX6, i22);
                                } else {
                                    bbzVar2 = bbzVar4;
                                    i29 = 1;
                                    if (i28 != 1 && i27 == 1 && jArr6.length >= 2) {
                                        ufgVar3.getClass();
                                        long jA6 = ufgVar3.a(0);
                                        long jX8 = jA6 + va20.X(ufgVar4.a(0), bbzVar2.c, bbzVar2.d, roundingMode);
                                        int length3 = jArr6.length - 1;
                                        int iJ = va20.j(4, 0, length3);
                                        int iJ2 = va20.j(jArr6.length - 4, 0, length3);
                                        if (jArr6[0] <= jA6 && jA6 < jArr6[iJ] && jArr6[iJ2] < jX8 && jX8 <= j10 + 2) {
                                            long jMax = Math.max(j2, j10 - jX8);
                                            long jX9 = va20.X(jA6 - jArr6[0], aVar2.L, bbzVar2.c, roundingMode);
                                            long jX10 = va20.X(jMax, aVar2.L, bbzVar2.c, roundingMode);
                                            if ((jX9 != j2 || jX10 != j2) && jX9 <= 2147483647L && jX10 <= 2147483647L) {
                                                cdeVar.a = (int) jX9;
                                                cdeVar.b = (int) jX10;
                                                va20.W(jArr6, j16);
                                                uezVar2 = new uez(bbzVar2, jArr5, iArr2, i23, jArr6, iArr4, iArrW, z7, va20.X(ufgVar4.a(0), 1000000L, bbzVar2.d, roundingMode), i22);
                                            }
                                        }
                                        i29 = 1;
                                    }
                                    if (i28 == i29) {
                                        if (ufgVar4.a(0) == 0) {
                                            ufgVar3.getClass();
                                            jA4 = ufgVar3.a(0);
                                            for (i48 = 0; i48 < jArr6.length; i48++) {
                                                jArr6[i48] = va20.X(jArr6[i48] - jA4, 1000000L, bbzVar2.c, RoundingMode.DOWN);
                                            }
                                            uezVar2 = new uez(bbzVar2, jArr5, iArr2, i23, jArr6, iArr4, iArrW, z7, va20.X(j10 - jA4, 1000000L, bbzVar2.c, RoundingMode.DOWN), i22);
                                        } else {
                                            i29 = 1;
                                        }
                                    }
                                    jArr7 = jArr5;
                                    iArr5 = iArr2;
                                    iArr6 = iArr4;
                                    i30 = i22;
                                    if (i27 == i29) {
                                        z9 = true;
                                    } else {
                                        z9 = false;
                                    }
                                    iArr7 = new int[i28];
                                    iArr8 = new int[i28];
                                    ufgVar3.getClass();
                                    i31 = 0;
                                    i32 = 0;
                                    i33 = 0;
                                    z10 = false;
                                    while (i33 < i28) {
                                        int[] iArr18 = iArr5;
                                        int[] iArr19 = iArr6;
                                        jA3 = ufgVar3.a(i33);
                                        if (jA3 != -1) {
                                            iArr15 = iArr8;
                                            i40 = i33;
                                            jX5 = va20.X(ufgVar4.a(i33), bbzVar2.c, bbzVar2.d, RoundingMode.DOWN) + jA3;
                                            boolean z19 = z10;
                                            iArr7[i40] = va20.f(jArr6, jA3, true);
                                            int iB = va20.b(jArr6, jX5, z9);
                                            i41 = iB - 1;
                                            i43 = 0;
                                            for (i42 = iB; i42 < jArr6.length; i42++) {
                                                if (jArr6[i42] >= jX5) {
                                                    i43++;
                                                    if (i43 > aVar2.r) {
                                                        break;
                                                    }
                                                } else {
                                                    i41 = i42;
                                                }
                                            }
                                            iArr15[i40] = i41 + 1;
                                            i44 = iArr7[i40];
                                            while (true) {
                                                i45 = iArr7[i40];
                                                if (i45 > 0 || (iArr19[i45] & 1) != 0) {
                                                    break;
                                                    break;
                                                }
                                                iArr7[i40] = i45 - 1;
                                            }
                                            if (i45 == 0 && (iArr19[0] & 1) == 0) {
                                                iArr7[i40] = i44;
                                                while (true) {
                                                    i47 = iArr7[i40];
                                                    if (i47 < iArr15[i40] || (iArr19[i47] & 1) != 0) {
                                                        break;
                                                    }
                                                    iArr7[i40] = i47 + 1;
                                                }
                                            }
                                            int i81 = iArr15[i40];
                                            i46 = iArr7[i40];
                                            int i82 = (i81 - i46) + i31;
                                            if (i32 != i46) {
                                                z15 = true;
                                            } else {
                                                z15 = false;
                                            }
                                            i32 = i81;
                                            z10 = z19 | z15;
                                            i31 = i82;
                                        } else {
                                            iArr15 = iArr8;
                                            i40 = i33;
                                        }
                                        i33 = i40 + 1;
                                        iArr8 = iArr15;
                                        z9 = z9;
                                        iArr5 = iArr18;
                                        iArr6 = iArr19;
                                    }
                                    iArr9 = iArr5;
                                    iArr10 = iArr6;
                                    iArr11 = iArr8;
                                    boolean z20 = z10;
                                    if (i31 != i30) {
                                        z11 = true;
                                    } else {
                                        z11 = false;
                                    }
                                    z12 = z20 | z11;
                                    if (z12) {
                                        jArr8 = new long[i31];
                                    } else {
                                        jArr8 = jArr7;
                                    }
                                    if (z12) {
                                        iArr12 = new int[i31];
                                    } else {
                                        iArr12 = iArr9;
                                    }
                                    if (z12) {
                                        i23 = 0;
                                    }
                                    if (z12) {
                                        iArr13 = new int[i31];
                                    } else {
                                        iArr13 = iArr10;
                                    }
                                    if (z12) {
                                        arrayList4 = new ArrayList();
                                    } else {
                                        arrayList4 = arrayList3;
                                    }
                                    jArr9 = new long[i31];
                                    i34 = 0;
                                    z13 = false;
                                    i35 = 0;
                                    jA = 0;
                                    while (i34 < i28) {
                                        jA2 = ufgVar3.a(i34);
                                        z14 = z12;
                                        i36 = iArr7[i34];
                                        jArr10 = jArr9;
                                        i37 = iArr11[i34];
                                        if (z14) {
                                            int i83 = i37 - i36;
                                            System.arraycopy(jArr7, i36, jArr8, i35, i83);
                                            System.arraycopy(iArr9, i36, iArr12, i35, i83);
                                            iArr14 = iArr10;
                                            System.arraycopy(iArr14, i36, iArr13, i35, i83);
                                        } else {
                                            iArr14 = iArr10;
                                        }
                                        i38 = i23;
                                        while (i36 < i37) {
                                            i39 = i36;
                                            int[] iArr20 = iArr14;
                                            long j24 = bbzVar2.d;
                                            RoundingMode roundingMode2 = RoundingMode.DOWN;
                                            long jX11 = va20.X(jA, 1000000L, j24, roundingMode2);
                                            jX4 = va20.X(jArr6[i39] - jA2, 1000000L, bbzVar2.c, roundingMode2);
                                            if (jX4 < 0) {
                                                z13 = true;
                                            }
                                            jArr10[i35] = jX11 + jX4;
                                            if (z14 && iArr12[i35] > i38) {
                                                i38 = iArr9[i39];
                                            }
                                            if (!z14 && !z7 && (iArr13[i35] & 1) != 0) {
                                                arrayList4.add(Integer.valueOf(i35));
                                            }
                                            i35++;
                                            i36 = i39 + 1;
                                            iArr14 = iArr20;
                                        }
                                        iArr10 = iArr14;
                                        jA = ufgVar4.a(i34) + jA;
                                        i34++;
                                        i23 = i38;
                                        z12 = z14;
                                        aVar2 = aVar2;
                                        jArr7 = jArr7;
                                        jArr9 = jArr10;
                                    }
                                    long[] jArr15 = jArr9;
                                    aVar3 = aVar2;
                                    long jX12 = va20.X(jA, 1000000L, bbzVar2.d, RoundingMode.DOWN);
                                    if (z13) {
                                        nud nudVarA6 = aVar3.a();
                                        nudVarA6.u = true;
                                        a aVar8 = new a(nudVarA6);
                                        zaz zazVarA3 = bbzVar2.a();
                                        zazVarA3.g = aVar8;
                                        bbzVar3 = new bbz(zazVarA3);
                                    } else {
                                        bbzVar3 = bbzVar2;
                                    }
                                    arrayList2 = arrayList2;
                                    uezVar = new uez(bbzVar3, jArr8, iArr12, i23, jArr15, iArr13, j62.W(arrayList4), z7, jX12, jArr8.length);
                                    arrayList2.add(uezVar);
                                }
                            }
                            uezVar = uezVar2;
                        } else {
                            iD2 = 0;
                        }
                        iD3 = -1;
                        iN = bk3Var.n();
                        String str11 = aVar6.p;
                        if (iN == -1) {
                            z6 = false;
                        } else {
                            z6 = false;
                        }
                        arrayList3 = new ArrayList();
                        if (lopVar11 == null) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (z6) {
                            i50 = wj3Var.a;
                            jArr11 = new long[i50];
                            iArr16 = new int[i50];
                            while (wj3Var.a()) {
                                int i710 = wj3Var.b;
                                jArr11[i710] = wj3Var.d;
                                iArr16[i710] = wj3Var.c;
                            }
                            j17 = iD9;
                            iMax = Math.max(1, 8192 / iN);
                            iG = 0;
                            while (i51 < i50) {
                                iG += va20.g(iArr16[i51], iMax);
                            }
                            jArr3 = new long[iG];
                            iArr17 = new int[iG];
                            jArrCopyOf = new long[iG];
                            iArrCopyOf2 = new int[iG];
                            i52 = 0;
                            i53 = 0;
                            i54 = 0;
                            i55 = 0;
                            i56 = 0;
                            while (i53 < i50) {
                                int i711 = iArr16[i53];
                                j18 = jArr11[i53];
                                int i712 = i56;
                                int i713 = i50;
                                iMax2 = i55;
                                i57 = i712;
                                i58 = i52;
                                i59 = i711;
                                while (i59 > 0) {
                                    int iMin2 = Math.min(iMax, i59);
                                    jArr3[i57] = j18;
                                    int i714 = i59;
                                    int i715 = iN * iMin2;
                                    iArr17[i57] = i715;
                                    i58 += i715;
                                    iMax2 = Math.max(iMax2, i715);
                                    long j25 = j17;
                                    jArrCopyOf[i57] = j25 * ((long) i54);
                                    iArrCopyOf2[i57] = 1;
                                    j18 += (long) iArr17[i57];
                                    i54 += iMin2;
                                    i59 = i714 - iMin2;
                                    i57++;
                                    iArr16 = iArr16;
                                    j17 = j25;
                                }
                                i53++;
                                int i716 = i57;
                                i55 = iMax2;
                                i50 = i713;
                                i56 = i716;
                                i52 = i58;
                            }
                            long j26 = j17 * ((long) i54);
                            j11 = i52;
                            if (z3) {
                                jArr3 = new long[0];
                            }
                            if (z3) {
                                iArr17 = new int[0];
                            }
                            if (z3) {
                                jArrCopyOf = new long[0];
                            }
                            if (z3) {
                                iArrCopyOf2 = new int[0];
                            }
                            j10 = j26;
                            i22 = iG;
                            iArr2 = iArr17;
                            i23 = i55;
                            arrayList3 = arrayList3;
                        } else {
                            if (z3) {
                                jArr = new long[0];
                            } else {
                                jArr = new long[iO];
                            }
                            lopVar2 = lopVar12;
                            if (z3) {
                                iArrCopyOf = new int[0];
                            } else {
                                iArrCopyOf = new int[iO];
                            }
                            yj3Var = bk3Var;
                            if (z3) {
                                jArr2 = new long[0];
                            } else {
                                jArr2 = new long[iO];
                            }
                            int i717 = iD2;
                            if (z3) {
                                iArr = new int[0];
                            } else {
                                iArr = new int[iO];
                            }
                            lopVar3 = lopVar11;
                            i15 = iD;
                            i16 = i717;
                            j7 = j2;
                            j8 = j7;
                            j9 = j8;
                            iO = 0;
                            iM2 = 0;
                            i17 = 0;
                            i18 = 0;
                            iD4 = 0;
                            while (true) {
                                if (iO < iO) {
                                    i19 = iD7;
                                    i20 = iD8;
                                    str2 = str4;
                                    jArrCopyOf = jArr2;
                                    jArr3 = jArr;
                                    i21 = i18;
                                    iArrCopyOf2 = iArr;
                                    break;
                                }
                                j12 = j9;
                                i24 = i18;
                                zA = true;
                                while (i24 == 0) {
                                    zA = wj3Var.a();
                                    if (zA) {
                                        break;
                                        break;
                                    }
                                    int i84 = iD7;
                                    long j27 = wj3Var.d;
                                    i24 = wj3Var.c;
                                    j12 = j27;
                                    iD7 = i84;
                                    iD8 = iD8;
                                    iO = iO;
                                }
                                i25 = iO;
                                i19 = iD7;
                                i20 = iD8;
                                if (!zA) {
                                    str2 = str4;
                                    sm30.I(str2, "Unexpected end of chunk data");
                                    if (z3) {
                                        long[] jArrCopyOf5 = Arrays.copyOf(jArr, iO);
                                        iArrCopyOf = Arrays.copyOf(iArrCopyOf, iO);
                                        jArr3 = jArrCopyOf5;
                                        jArrCopyOf = Arrays.copyOf(jArr2, iO);
                                        iArrCopyOf2 = Arrays.copyOf(iArr, iO);
                                    } else {
                                        jArrCopyOf = jArr2;
                                        iArrCopyOf2 = iArr;
                                        jArr3 = jArr;
                                    }
                                    i21 = i24;
                                    break;
                                }
                                String str12 = str4;
                                if (lopVar2 != null) {
                                    while (iD4 == 0) {
                                        iD4 = lopVar2.D();
                                        iM2 = lopVar2.m();
                                        i15--;
                                    }
                                    iD4--;
                                }
                                iE2 = yj3Var.e();
                                jArr4 = jArr2;
                                iArr3 = iArr;
                                j13 = iE2;
                                j8 += j13;
                                if (iE2 > i17) {
                                    i17 = iE2;
                                }
                                if (z3) {
                                    jArr[iO] = j12;
                                    iArrCopyOf[iO] = iE2;
                                    j14 = j13;
                                    jArr4[iO] = j7 + ((long) iM2);
                                    if (lopVar3 == null) {
                                        i26 = 1;
                                    } else {
                                        i26 = 0;
                                    }
                                    iArr3[iO] = i26;
                                    if (iO == iD3) {
                                        iArr3[iO] = 1;
                                        arrayList3.add(Integer.valueOf(iO));
                                    }
                                } else {
                                    j14 = j13;
                                }
                                if (lopVar3 != null) {
                                    iD3 = lopVar3.D() - 1;
                                }
                                j7 += (long) iD9;
                                iD5 = i20 - 1;
                                if (iD5 != 0) {
                                }
                                i18 = i24 - 1;
                                iO++;
                                j9 = j12 + j14;
                                jArr2 = jArr4;
                                iArr = iArr3;
                                iD8 = iD5;
                                str4 = str12;
                                iD7 = i19;
                                iO = i25;
                            }
                            long j28 = j7 + ((long) iM2);
                            if (lopVar2 != null) {
                                z8 = true;
                                break;
                            }
                            while (true) {
                                if (i15 > 0) {
                                    z8 = true;
                                    break;
                                }
                                if (lopVar2.D() != 0) {
                                    z8 = false;
                                    break;
                                }
                                lopVar2.m();
                                i15--;
                            }
                            if (i16 == 0) {
                                StringBuilder sb2 = new StringBuilder("Inconsistent stbl box for track ");
                                h18.o(bbzVar4.a, i16, ": remainingSynchronizationSamples ", ", remainingSamplesAtTimestampDelta ", sb2);
                                h18.o(i20, i21, ", remainingSamplesInChunk ", ", remainingTimestampDeltaChanges ", sb2);
                                sb2.append(i19);
                                sb2.append(", remainingSamplesAtTimestampOffset ");
                                sb2.append(iD4);
                                if (z8) {
                                    str3 = ", ctts invalid";
                                } else {
                                    str3 = "";
                                }
                                sb2.append(str3);
                                sm30.I(str2, sb2.toString());
                            } else {
                                StringBuilder sb3 = new StringBuilder("Inconsistent stbl box for track ");
                                h18.o(bbzVar4.a, i16, ": remainingSynchronizationSamples ", ", remainingSamplesAtTimestampDelta ", sb3);
                                h18.o(i20, i21, ", remainingSamplesInChunk ", ", remainingTimestampDeltaChanges ", sb3);
                                sb3.append(i19);
                                sb3.append(", remainingSamplesAtTimestampOffset ");
                                sb3.append(iD4);
                                if (z8) {
                                    str3 = ", ctts invalid";
                                } else {
                                    str3 = "";
                                }
                                sb3.append(str3);
                                sm30.I(str2, sb3.toString());
                            }
                            i22 = iO;
                            j10 = j28;
                            i23 = i17;
                            iArr2 = iArrCopyOf;
                            j11 = j8;
                        }
                        jArr5 = jArr3;
                        iArr4 = iArrCopyOf2;
                        j15 = bbzVar4.f;
                        if (j15 > j2) {
                            jX7 = va20.X(8 * j11, 1000000L, j15, RoundingMode.HALF_DOWN);
                            if (jX7 > j2) {
                                nud nudVarA7 = aVar6.a();
                                nudVarA7.i = (int) jX7;
                                a aVar9 = new a(nudVarA7);
                                zaz zazVarA4 = bbzVar4.a();
                                zazVarA4.g = aVar9;
                                bbzVar4 = new bbz(zazVarA4);
                            }
                        }
                        i27 = bbzVar4.b;
                        j16 = bbzVar4.c;
                        aVar2 = bbzVar4.g;
                        ufgVar3 = bbzVar4.j;
                        ufgVar4 = bbzVar4.i;
                        RoundingMode roundingMode3 = RoundingMode.DOWN;
                        jX3 = va20.X(j10, 1000000L, j16, roundingMode3);
                        iArrW = j62.W(arrayList3);
                        if (ufgVar4 == null) {
                            if (!z3) {
                                va20.W(jArrCopyOf, j16);
                            }
                            uezVar2 = new uez(bbzVar4, jArr5, iArr2, i23, jArrCopyOf, iArr4, iArrW, z7, jX3, i22);
                        } else {
                            jArr6 = jArrCopyOf;
                            i28 = ufgVar4.c;
                            if (z3) {
                                ufgVar3.getClass();
                                if (i28 == 1) {
                                    jA5 = j2;
                                    while (i49 < i28) {
                                        if (ufgVar3.a(i49) != -1) {
                                            jA5 = ufgVar4.a(i49) + jA5;
                                        }
                                    }
                                    jX6 = va20.X(jA5, 1000000L, bbzVar4.d, RoundingMode.DOWN);
                                } else {
                                    jA5 = j2;
                                    while (i49 < i28) {
                                        if (ufgVar3.a(i49) != -1) {
                                            jA5 = ufgVar4.a(i49) + jA5;
                                        }
                                    }
                                    jX6 = va20.X(jA5, 1000000L, bbzVar4.d, RoundingMode.DOWN);
                                }
                                uezVar2 = new uez(bbzVar4, jArr5, iArr2, i23, jArr6, iArr4, iArrW, z7, jX6, i22);
                            } else {
                                bbzVar2 = bbzVar4;
                                i29 = 1;
                                if (i28 != 1) {
                                    if (i28 == i29) {
                                        if (ufgVar4.a(0) == 0) {
                                            ufgVar3.getClass();
                                            jA4 = ufgVar3.a(0);
                                            while (i48 < jArr6.length) {
                                                jArr6[i48] = va20.X(jArr6[i48] - jA4, 1000000L, bbzVar2.c, RoundingMode.DOWN);
                                            }
                                            uezVar2 = new uez(bbzVar2, jArr5, iArr2, i23, jArr6, iArr4, iArrW, z7, va20.X(j10 - jA4, 1000000L, bbzVar2.c, RoundingMode.DOWN), i22);
                                        } else {
                                            i29 = 1;
                                        }
                                    }
                                    jArr7 = jArr5;
                                    iArr5 = iArr2;
                                    iArr6 = iArr4;
                                    i30 = i22;
                                    if (i27 == i29) {
                                        z9 = true;
                                    } else {
                                        z9 = false;
                                    }
                                    iArr7 = new int[i28];
                                    iArr8 = new int[i28];
                                    ufgVar3.getClass();
                                    i31 = 0;
                                    i32 = 0;
                                    i33 = 0;
                                    z10 = false;
                                    while (i33 < i28) {
                                        int[] iArr110 = iArr5;
                                        int[] iArr111 = iArr6;
                                        jA3 = ufgVar3.a(i33);
                                        if (jA3 != -1) {
                                            iArr15 = iArr8;
                                            i40 = i33;
                                            jX5 = va20.X(ufgVar4.a(i33), bbzVar2.c, bbzVar2.d, RoundingMode.DOWN) + jA3;
                                            boolean z110 = z10;
                                            iArr7[i40] = va20.f(jArr6, jA3, true);
                                            int iB2 = va20.b(jArr6, jX5, z9);
                                            i41 = iB2 - 1;
                                            i43 = 0;
                                            while (i42 < jArr6.length) {
                                                if (jArr6[i42] >= jX5) {
                                                    i43++;
                                                    if (i43 > aVar2.r) {
                                                        break;
                                                        break;
                                                    }
                                                } else {
                                                    i41 = i42;
                                                }
                                            }
                                            iArr15[i40] = i41 + 1;
                                            i44 = iArr7[i40];
                                            while (true) {
                                                i45 = iArr7[i40];
                                                if (i45 > 0) {
                                                    break;
                                                }
                                                iArr7[i40] = i45 - 1;
                                            }
                                            if (i45 == 0) {
                                                iArr7[i40] = i44;
                                                while (true) {
                                                    i47 = iArr7[i40];
                                                    if (i47 < iArr15[i40]) {
                                                        break;
                                                    }
                                                    break;
                                                    break;
                                                    iArr7[i40] = i47 + 1;
                                                }
                                            }
                                            int i85 = iArr15[i40];
                                            i46 = iArr7[i40];
                                            int i86 = (i85 - i46) + i31;
                                            if (i32 != i46) {
                                                z15 = true;
                                            } else {
                                                z15 = false;
                                            }
                                            i32 = i85;
                                            z10 = z110 | z15;
                                            i31 = i86;
                                        } else {
                                            iArr15 = iArr8;
                                            i40 = i33;
                                        }
                                        i33 = i40 + 1;
                                        iArr8 = iArr15;
                                        z9 = z9;
                                        iArr5 = iArr110;
                                        iArr6 = iArr111;
                                    }
                                    iArr9 = iArr5;
                                    iArr10 = iArr6;
                                    iArr11 = iArr8;
                                    boolean z21 = z10;
                                    if (i31 != i30) {
                                        z11 = true;
                                    } else {
                                        z11 = false;
                                    }
                                    z12 = z21 | z11;
                                    if (z12) {
                                        jArr8 = new long[i31];
                                    } else {
                                        jArr8 = jArr7;
                                    }
                                    if (z12) {
                                        iArr12 = new int[i31];
                                    } else {
                                        iArr12 = iArr9;
                                    }
                                    if (z12) {
                                        i23 = 0;
                                    }
                                    if (z12) {
                                        iArr13 = new int[i31];
                                    } else {
                                        iArr13 = iArr10;
                                    }
                                    if (z12) {
                                        arrayList4 = new ArrayList();
                                    } else {
                                        arrayList4 = arrayList3;
                                    }
                                    jArr9 = new long[i31];
                                    i34 = 0;
                                    z13 = false;
                                    i35 = 0;
                                    jA = 0;
                                    while (i34 < i28) {
                                        jA2 = ufgVar3.a(i34);
                                        z14 = z12;
                                        i36 = iArr7[i34];
                                        jArr10 = jArr9;
                                        i37 = iArr11[i34];
                                        if (z14) {
                                            int i87 = i37 - i36;
                                            System.arraycopy(jArr7, i36, jArr8, i35, i87);
                                            System.arraycopy(iArr9, i36, iArr12, i35, i87);
                                            iArr14 = iArr10;
                                            System.arraycopy(iArr14, i36, iArr13, i35, i87);
                                        } else {
                                            iArr14 = iArr10;
                                        }
                                        i38 = i23;
                                        while (i36 < i37) {
                                            i39 = i36;
                                            int[] iArr21 = iArr14;
                                            long j29 = bbzVar2.d;
                                            RoundingMode roundingMode4 = RoundingMode.DOWN;
                                            long jX13 = va20.X(jA, 1000000L, j29, roundingMode4);
                                            jX4 = va20.X(jArr6[i39] - jA2, 1000000L, bbzVar2.c, roundingMode4);
                                            if (jX4 < 0) {
                                                z13 = true;
                                            }
                                            jArr10[i35] = jX13 + jX4;
                                            if (z14) {
                                                i38 = iArr9[i39];
                                            }
                                            if (!z14) {
                                            }
                                            i35++;
                                            i36 = i39 + 1;
                                            iArr14 = iArr21;
                                        }
                                        iArr10 = iArr14;
                                        jA = ufgVar4.a(i34) + jA;
                                        i34++;
                                        i23 = i38;
                                        z12 = z14;
                                        aVar2 = aVar2;
                                        jArr7 = jArr7;
                                        jArr9 = jArr10;
                                    }
                                    long[] jArr16 = jArr9;
                                    aVar3 = aVar2;
                                    long jX14 = va20.X(jA, 1000000L, bbzVar2.d, RoundingMode.DOWN);
                                    if (z13) {
                                        nud nudVarA8 = aVar3.a();
                                        nudVarA8.u = true;
                                        a aVar10 = new a(nudVarA8);
                                        zaz zazVarA5 = bbzVar2.a();
                                        zazVarA5.g = aVar10;
                                        bbzVar3 = new bbz(zazVarA5);
                                    } else {
                                        bbzVar3 = bbzVar2;
                                    }
                                    arrayList2 = arrayList2;
                                    uezVar = new uez(bbzVar3, jArr8, iArr12, i23, jArr16, iArr13, j62.W(arrayList4), z7, jX14, jArr8.length);
                                    arrayList2.add(uezVar);
                                } else {
                                    if (i28 == i29) {
                                        if (ufgVar4.a(0) == 0) {
                                            ufgVar3.getClass();
                                            jA4 = ufgVar3.a(0);
                                            while (i48 < jArr6.length) {
                                                jArr6[i48] = va20.X(jArr6[i48] - jA4, 1000000L, bbzVar2.c, RoundingMode.DOWN);
                                            }
                                            uezVar2 = new uez(bbzVar2, jArr5, iArr2, i23, jArr6, iArr4, iArrW, z7, va20.X(j10 - jA4, 1000000L, bbzVar2.c, RoundingMode.DOWN), i22);
                                        } else {
                                            i29 = 1;
                                        }
                                    }
                                    jArr7 = jArr5;
                                    iArr5 = iArr2;
                                    iArr6 = iArr4;
                                    i30 = i22;
                                    if (i27 == i29) {
                                        z9 = true;
                                    } else {
                                        z9 = false;
                                    }
                                    iArr7 = new int[i28];
                                    iArr8 = new int[i28];
                                    ufgVar3.getClass();
                                    i31 = 0;
                                    i32 = 0;
                                    i33 = 0;
                                    z10 = false;
                                    while (i33 < i28) {
                                        int[] iArr112 = iArr5;
                                        int[] iArr113 = iArr6;
                                        jA3 = ufgVar3.a(i33);
                                        if (jA3 != -1) {
                                            iArr15 = iArr8;
                                            i40 = i33;
                                            jX5 = va20.X(ufgVar4.a(i33), bbzVar2.c, bbzVar2.d, RoundingMode.DOWN) + jA3;
                                            boolean z111 = z10;
                                            iArr7[i40] = va20.f(jArr6, jA3, true);
                                            int iB3 = va20.b(jArr6, jX5, z9);
                                            i41 = iB3 - 1;
                                            i43 = 0;
                                            while (i42 < jArr6.length) {
                                                if (jArr6[i42] >= jX5) {
                                                    i43++;
                                                    if (i43 > aVar2.r) {
                                                        break;
                                                        break;
                                                    }
                                                } else {
                                                    i41 = i42;
                                                }
                                            }
                                            iArr15[i40] = i41 + 1;
                                            i44 = iArr7[i40];
                                            while (true) {
                                                i45 = iArr7[i40];
                                                if (i45 > 0) {
                                                    break;
                                                    break;
                                                }
                                                iArr7[i40] = i45 - 1;
                                            }
                                            if (i45 == 0) {
                                                iArr7[i40] = i44;
                                                while (true) {
                                                    i47 = iArr7[i40];
                                                    if (i47 < iArr15[i40]) {
                                                        break;
                                                        break;
                                                    }
                                                    break;
                                                    break;
                                                    iArr7[i40] = i47 + 1;
                                                }
                                            }
                                            int i88 = iArr15[i40];
                                            i46 = iArr7[i40];
                                            int i89 = (i88 - i46) + i31;
                                            if (i32 != i46) {
                                                z15 = true;
                                            } else {
                                                z15 = false;
                                            }
                                            i32 = i88;
                                            z10 = z111 | z15;
                                            i31 = i89;
                                        } else {
                                            iArr15 = iArr8;
                                            i40 = i33;
                                        }
                                        i33 = i40 + 1;
                                        iArr8 = iArr15;
                                        z9 = z9;
                                        iArr5 = iArr112;
                                        iArr6 = iArr113;
                                    }
                                    iArr9 = iArr5;
                                    iArr10 = iArr6;
                                    iArr11 = iArr8;
                                    boolean z22 = z10;
                                    if (i31 != i30) {
                                        z11 = true;
                                    } else {
                                        z11 = false;
                                    }
                                    z12 = z22 | z11;
                                    if (z12) {
                                        jArr8 = new long[i31];
                                    } else {
                                        jArr8 = jArr7;
                                    }
                                    if (z12) {
                                        iArr12 = new int[i31];
                                    } else {
                                        iArr12 = iArr9;
                                    }
                                    if (z12) {
                                        i23 = 0;
                                    }
                                    if (z12) {
                                        iArr13 = new int[i31];
                                    } else {
                                        iArr13 = iArr10;
                                    }
                                    if (z12) {
                                        arrayList4 = new ArrayList();
                                    } else {
                                        arrayList4 = arrayList3;
                                    }
                                    jArr9 = new long[i31];
                                    i34 = 0;
                                    z13 = false;
                                    i35 = 0;
                                    jA = 0;
                                    while (i34 < i28) {
                                        jA2 = ufgVar3.a(i34);
                                        z14 = z12;
                                        i36 = iArr7[i34];
                                        jArr10 = jArr9;
                                        i37 = iArr11[i34];
                                        if (z14) {
                                            int i810 = i37 - i36;
                                            System.arraycopy(jArr7, i36, jArr8, i35, i810);
                                            System.arraycopy(iArr9, i36, iArr12, i35, i810);
                                            iArr14 = iArr10;
                                            System.arraycopy(iArr14, i36, iArr13, i35, i810);
                                        } else {
                                            iArr14 = iArr10;
                                        }
                                        i38 = i23;
                                        while (i36 < i37) {
                                            i39 = i36;
                                            int[] iArr22 = iArr14;
                                            long j210 = bbzVar2.d;
                                            RoundingMode roundingMode5 = RoundingMode.DOWN;
                                            long jX15 = va20.X(jA, 1000000L, j210, roundingMode5);
                                            jX4 = va20.X(jArr6[i39] - jA2, 1000000L, bbzVar2.c, roundingMode5);
                                            if (jX4 < 0) {
                                                z13 = true;
                                            }
                                            jArr10[i35] = jX15 + jX4;
                                            if (z14) {
                                                i38 = iArr9[i39];
                                            }
                                            if (!z14) {
                                            }
                                            i35++;
                                            i36 = i39 + 1;
                                            iArr14 = iArr22;
                                        }
                                        iArr10 = iArr14;
                                        jA = ufgVar4.a(i34) + jA;
                                        i34++;
                                        i23 = i38;
                                        z12 = z14;
                                        aVar2 = aVar2;
                                        jArr7 = jArr7;
                                        jArr9 = jArr10;
                                    }
                                    long[] jArr17 = jArr9;
                                    aVar3 = aVar2;
                                    long jX16 = va20.X(jA, 1000000L, bbzVar2.d, RoundingMode.DOWN);
                                    if (z13) {
                                        nud nudVarA9 = aVar3.a();
                                        nudVarA9.u = true;
                                        a aVar11 = new a(nudVarA9);
                                        zaz zazVarA6 = bbzVar2.a();
                                        zazVarA6.g = aVar11;
                                        bbzVar3 = new bbz(zazVarA6);
                                    } else {
                                        bbzVar3 = bbzVar2;
                                    }
                                    arrayList2 = arrayList2;
                                    uezVar = new uez(bbzVar3, jArr8, iArr12, i23, jArr17, iArr13, j62.W(arrayList4), z7, jX16, jArr8.length);
                                    arrayList2.add(uezVar);
                                }
                            }
                        }
                        uezVar = uezVar2;
                    }
                    arrayList2.add(uezVar);
                }
            }
            i60 = i2 + 1;
            mclVar2 = mclVar;
            arrayList6 = arrayList2;
            arrayList5 = arrayList;
        }
        return arrayList6;
    }

    /* JADX WARN: Code duplicated, block: B:163:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:214:0x0379  */
    /* JADX WARN: Code duplicated, block: B:217:0x037e A[EDGE_INSN: B:217:0x037e->B:220:0x039f BREAK  A[LOOP:4: B:177:0x0309->B:218:0x0391]] */
    /* JADX WARN: Code duplicated, block: B:276:0x02c8 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v4, types: [boolean, int] */
    public static f2l k(ncl nclVar, boolean z) {
        int i;
        boolean z2;
        f2l f2lVar;
        f2l f2lVarB;
        f2l f2lVar2;
        f2l f2lVar3;
        int iA;
        f2l f2lVar4;
        Object objI;
        lop lopVar = nclVar.d;
        int i2 = 8;
        lopVar.M(8);
        f2l f2lVar5 = new f2l(new e2l[0]);
        while (lopVar.a() >= i2) {
            int i3 = lopVar.b;
            int iM = lopVar.m();
            int iM2 = lopVar.m();
            boolean z3 = true;
            String str = null;
            if (iM2 == 1835365473) {
                lopVar.M(i3);
                int i4 = i3 + iM;
                lopVar.N(i2);
                a(lopVar);
                while (true) {
                    int i5 = lopVar.b;
                    if (i5 < i4) {
                        int iM3 = lopVar.m();
                        if (lopVar.m() == 1768715124) {
                            lopVar.M(i5);
                            int i6 = i5 + iM3;
                            lopVar.N(i2);
                            ArrayList arrayList = new ArrayList();
                            ?? r11 = z3;
                            while (true) {
                                int i7 = lopVar.b;
                                if (i7 >= i6) {
                                    break;
                                }
                                int iM4 = lopVar.m();
                                if (iM4 < i2) {
                                    sm30.I("MetadataUtil", "Skipped empty metadata entry");
                                } else {
                                    int i8 = i7 + iM4;
                                    int iM5 = lopVar.m();
                                    int i9 = (iM5 >> 24) & 255;
                                    try {
                                        if (i8 - lopVar.b < i2) {
                                            sm30.I("MetadataUtil", "Skipped empty metadata entry: ".concat(gm3.c(iM5)));
                                            lopVar.M(i8);
                                        } else if (i9 == 169 || i9 == 253) {
                                            int i10 = 16777215 & iM5;
                                            if (i10 == 6516084) {
                                                int iM6 = lopVar.m();
                                                if (lopVar.m() == 1684108385) {
                                                    lopVar.N(8);
                                                    String strV = lopVar.v(iM6 - 16);
                                                    objI = new u15("und", strV, strV);
                                                } else {
                                                    sm30.I("MetadataUtil", "Failed to parse comment attribute: ".concat(gm3.c(iM5)));
                                                    objI = null;
                                                }
                                            } else if (i10 == 7233901 || i10 == 7631467) {
                                                objI = swi.I(iM5, lopVar, "TIT2");
                                            } else if (i10 == 6516589 || i10 == 7828084) {
                                                objI = swi.I(iM5, lopVar, "TCOM");
                                            } else if (i10 == 6578553) {
                                                objI = swi.I(iM5, lopVar, "TDRC");
                                            } else if (i10 == 4280916) {
                                                objI = swi.I(iM5, lopVar, "TPE1");
                                            } else if (i10 == 7630703) {
                                                objI = swi.I(iM5, lopVar, "TSSE");
                                            } else if (i10 == 6384738) {
                                                objI = swi.I(iM5, lopVar, "TALB");
                                            } else if (i10 == 7108978) {
                                                objI = swi.I(iM5, lopVar, "USLT");
                                            } else if (i10 == 6776174) {
                                                objI = swi.I(iM5, lopVar, "TCON");
                                            } else if (i10 == 6779504) {
                                                objI = swi.I(iM5, lopVar, "TIT1");
                                            } else if (i10 == 7173742) {
                                                objI = swi.I(iM5, lopVar, "MVNM");
                                            } else if (i10 == 7173737) {
                                                r9g r9gVarH = swi.H(iM5, "MVIN", lopVar, true, false);
                                                lopVar.M(i8);
                                                objI = r9gVarH;
                                            } else {
                                                sm30.s("MetadataUtil", "Skipped unknown metadata entry: ".concat(gm3.c(iM5)));
                                                lopVar.M(i8);
                                                objI = null;
                                            }
                                            lopVar.M(i8);
                                        } else {
                                            if (iM5 == 1735291493) {
                                                String strA = s9g.a(swi.G(lopVar) - r11);
                                                if (strA != null) {
                                                    objI = new zly("TCON", str, sfg.z(strA));
                                                } else {
                                                    sm30.I("MetadataUtil", "Failed to parse standard genre code");
                                                }
                                            } else if (iM5 == 1684632427) {
                                                objI = swi.F(iM5, lopVar, "TPOS");
                                            } else if (iM5 == 1953655662) {
                                                objI = swi.F(iM5, lopVar, "TRCK");
                                            } else if (iM5 == 1953329263) {
                                                objI = swi.H(iM5, "TBPM", lopVar, r11, false);
                                            } else if (iM5 == 1668311404) {
                                                objI = swi.H(iM5, "TCMP", lopVar, r11, r11);
                                            } else if (iM5 == 1668249202) {
                                                objI = z ? str : swi.E(lopVar);
                                            } else if (iM5 == 1631670868) {
                                                objI = swi.I(iM5, lopVar, "TPE2");
                                            } else if (iM5 == 1936682605) {
                                                objI = swi.I(iM5, lopVar, "TSOT");
                                            } else if (iM5 == 1936679276) {
                                                objI = swi.I(iM5, lopVar, "TSOA");
                                            } else if (iM5 == 1936679282) {
                                                objI = swi.I(iM5, lopVar, "TSOP");
                                            } else if (iM5 == 1936679265) {
                                                objI = swi.I(iM5, lopVar, "TSO2");
                                            } else if (iM5 == 1936679791) {
                                                objI = swi.I(iM5, lopVar, "TSOC");
                                            } else if (iM5 == 1920233063) {
                                                objI = swi.H(iM5, "ITUNESADVISORY", lopVar, false, false);
                                            } else if (iM5 == 1885823344) {
                                                objI = swi.H(iM5, "ITUNESGAPLESS", lopVar, false, r11);
                                            } else if (iM5 == 1936683886) {
                                                objI = swi.I(iM5, lopVar, "TVSHOWSORT");
                                            } else if (iM5 == 1953919848) {
                                                objI = swi.I(iM5, lopVar, "TVSHOW");
                                            } else if (iM5 == 757935405) {
                                                String strV2 = str;
                                                String strV3 = strV2;
                                                int i11 = -1;
                                                int i12 = -1;
                                                while (true) {
                                                    int i13 = lopVar.b;
                                                    if (i13 >= i8) {
                                                        break;
                                                    }
                                                    int iM7 = lopVar.m();
                                                    int iM8 = lopVar.m();
                                                    lopVar.N(4);
                                                    if (iM8 == 1835360622) {
                                                        strV2 = lopVar.v(iM7 - 12);
                                                    } else if (iM8 == 1851878757) {
                                                        strV3 = lopVar.v(iM7 - 12);
                                                    } else {
                                                        if (iM8 == 1684108385) {
                                                            i11 = i13;
                                                            i12 = iM7;
                                                        }
                                                        lopVar.N(iM7 - 12);
                                                    }
                                                }
                                                if (strV2 == null || strV3 == null || i11 == -1) {
                                                    objI = null;
                                                } else {
                                                    lopVar.M(i11);
                                                    lopVar.N(16);
                                                    objI = new txg(strV2, strV3, lopVar.v(i12 - 16));
                                                }
                                                lopVar.M(i8);
                                            } else {
                                                sm30.s("MetadataUtil", "Skipped unknown metadata entry: ".concat(gm3.c(iM5)));
                                                lopVar.M(i8);
                                                objI = null;
                                            }
                                            lopVar.M(i8);
                                        }
                                        if (objI != null) {
                                            arrayList.add(objI);
                                        }
                                        i2 = 8;
                                        r11 = 1;
                                        str = null;
                                    } catch (Throwable th) {
                                        lopVar.M(i8);
                                        throw th;
                                    }
                                }
                                objI = str;
                                if (objI != null) {
                                    arrayList.add(objI);
                                }
                                i2 = 8;
                                r11 = 1;
                                str = null;
                            }
                            if (!arrayList.isEmpty()) {
                                f2lVar4 = new f2l(arrayList);
                                break;
                            }
                            break;
                        }
                        lopVar.M(i5 + iM3);
                        i2 = 8;
                        z3 = true;
                        str = null;
                    }
                    f2lVar4 = null;
                    break;
                }
                f2lVar5 = f2lVar5.b(f2lVar4);
                i = 8;
            } else {
                if (iM2 == 1936553057) {
                    lopVar.M(i3);
                    int i14 = i3 + iM;
                    lopVar.N(12);
                    while (true) {
                        int i15 = lopVar.b;
                        if (i15 < i14) {
                            int iM9 = lopVar.m();
                            if (lopVar.m() == 1935766900) {
                                if (iM9 >= 16) {
                                    lopVar.N(4);
                                    int i16 = -1;
                                    int i17 = 0;
                                    for (int i18 = 0; i18 < 2; i18++) {
                                        int iZ = lopVar.z();
                                        int iZ2 = lopVar.z();
                                        if (iZ == 0) {
                                            i16 = iZ2;
                                        } else if (iZ == 1) {
                                            i17 = iZ2;
                                        }
                                    }
                                    if (i16 != 12) {
                                        if (i16 != 13) {
                                            if (i16 != 21) {
                                                iA = -2147483647;
                                            } else {
                                                i = 8;
                                                if (lopVar.a() < 8 || lopVar.b + 8 > i14) {
                                                    iA = -2147483647;
                                                } else {
                                                    int iM10 = lopVar.m();
                                                    int iM11 = lopVar.m();
                                                    if (iM10 < 12 || iM11 != 1936877170) {
                                                        iA = -2147483647;
                                                    } else {
                                                        iA = lopVar.A();
                                                    }
                                                }
                                            }
                                            if (iA == -2147483647) {
                                                f2lVar3 = new f2l(new dow(i17, iA));
                                                break;
                                            }
                                            break;
                                        }
                                        iA = SyslogConstants.LOG_CLOCK;
                                    } else {
                                        iA = 240;
                                    }
                                    i = 8;
                                    if (iA == -2147483647) {
                                        f2lVar3 = new f2l(new dow(i17, iA));
                                        break;
                                    }
                                    break;
                                }
                                f2lVar3 = null;
                                i = 8;
                                break;
                            }
                            lopVar.M(i15 + iM9);
                        } else {
                            i = 8;
                        }
                        f2lVar3 = null;
                        break;
                    }
                    f2lVar5 = f2lVar5.b(f2lVar3);
                } else {
                    i = 8;
                    if (iM2 == -1451722374) {
                        short sW = lopVar.w();
                        lopVar.N(2);
                        String strX = lopVar.x(sW, StandardCharsets.UTF_8);
                        int iMax = Math.max(strX.lastIndexOf(43), strX.lastIndexOf(45));
                        try {
                            try {
                                rcl rclVar = new rcl(Float.parseFloat(strX.substring(0, iMax)), Float.parseFloat(strX.substring(iMax, strX.length() - 1)));
                                e2l[] e2lVarArr = new e2l[1];
                                z2 = false;
                                try {
                                    e2lVarArr[0] = rclVar;
                                    f2lVar2 = new f2l(e2lVarArr);
                                } catch (IndexOutOfBoundsException | NumberFormatException unused) {
                                    f2lVar2 = null;
                                }
                            } catch (IndexOutOfBoundsException | NumberFormatException unused2) {
                                z2 = false;
                            }
                        } catch (IndexOutOfBoundsException | NumberFormatException unused3) {
                            z2 = false;
                        }
                        f2lVarB = f2lVar5.b(f2lVar2);
                    } else {
                        z2 = false;
                        if (iM2 == 1667788908) {
                            try {
                                lopVar.N(5);
                                int iM12 = lopVar.m();
                                ArrayList arrayList2 = new ArrayList();
                                for (int i19 = 0; i19 < iM12; i19++) {
                                    long jT = lopVar.t() / 10000;
                                    if (jT < 0) {
                                        jT = -9223372036854775807L;
                                    }
                                    f2lVar = null;
                                    try {
                                        arrayList2.add(new xh4(jT, -9223372036854775807L, false, new pnh(null, lopVar.x(lopVar.z(), StandardCharsets.UTF_8))));
                                    } catch (IndexOutOfBoundsException unused4) {
                                    }
                                }
                                f2lVar = null;
                                if (!arrayList2.isEmpty()) {
                                    f2lVar = new f2l(arrayList2);
                                }
                            } catch (IndexOutOfBoundsException unused5) {
                                f2lVar = null;
                            }
                            f2lVarB = f2lVar5.b(f2lVar);
                        }
                    }
                    f2lVar5 = f2lVarB;
                }
                lopVar.M(i3 + iM);
                i2 = i;
            }
            z2 = false;
            lopVar.M(i3 + iM);
            i2 = i;
        }
        return f2lVar5;
    }
}
