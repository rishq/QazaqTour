package androidx.media3.common;

import android.os.Parcelable;
import android.text.TextUtils;
import defpackage.b4l;
import defpackage.cjd;
import defpackage.cn1;
import defpackage.coi;
import defpackage.cy3;
import defpackage.d6e;
import defpackage.f2l;
import defpackage.fbu;
import defpackage.gs3;
import defpackage.k530;
import defpackage.ln1;
import defpackage.mcj;
import defpackage.nud;
import defpackage.ol9;
import defpackage.pnh;
import defpackage.sfg;
import defpackage.u;
import defpackage.va20;
import defpackage.xz4;
import defpackage.y660;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class a {
    public final int A;
    public final float B;
    public final int C;
    public final boolean D;
    public final float E;
    public final byte[] F;
    public final int G;
    public final xz4 H;
    public final int I;
    public final int J;
    public final int K;
    public final int L;
    public final int M;
    public final int N;
    public final int O;
    public final int P;
    public final int Q;
    public final int R;
    public final int S;
    public final int T;
    public int U;
    public final String a;
    public final String b;
    public final sfg c;
    public final String d;
    public final int e;
    public final int f;
    public final float g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;
    public final String l;
    public final f2l m;
    public final String n;
    public final String o;
    public final String p;
    public final int q;
    public final int r;
    public final List s;
    public final DrmInitData t;
    public final long u;
    public final boolean v;
    public final int w;
    public final int x;
    public final int y;
    public final int z;

    static {
        new a(new nud());
        va20.L(0);
        va20.L(1);
        va20.L(2);
        va20.L(3);
        cy3.p(4, 5, 6, 7, 8);
        cy3.p(9, 10, 11, 12, 13);
        cy3.p(14, 15, 16, 17, 18);
        cy3.p(19, 20, 21, 22, 23);
        cy3.p(24, 25, 26, 27, 28);
        cy3.p(29, 30, 31, 32, 33);
        cy3.p(34, 35, 36, 37, 38);
        va20.L(39);
        va20.L(40);
        va20.L(41);
    }

    public a(nud nudVar) {
        boolean z;
        String str;
        this.a = nudVar.a;
        String strR = va20.R(nudVar.d);
        this.d = strR;
        if (nudVar.c.isEmpty() && nudVar.b != null) {
            this.c = sfg.z(new pnh(strR, nudVar.b));
            this.b = nudVar.b;
        } else if (nudVar.c.isEmpty() || nudVar.b != null) {
            if (!nudVar.c.isEmpty() || nudVar.b != null) {
                int i = 0;
                while (true) {
                    if (i >= nudVar.c.size()) {
                        z = false;
                        break;
                    } else {
                        if (((pnh) nudVar.c.get(i)).b.equals(nudVar.b)) {
                            z = true;
                            break;
                        }
                        i++;
                    }
                }
            } else {
                z = true;
                break;
            }
            ln1.F(z);
            this.c = nudVar.c;
            this.b = nudVar.b;
        } else {
            sfg sfgVar = nudVar.c;
            this.c = sfgVar;
            Iterator it = sfgVar.iterator();
            while (true) {
                if (!it.hasNext()) {
                    str = ((pnh) sfgVar.get(0)).b;
                    break;
                }
                pnh pnhVar = (pnh) it.next();
                if (TextUtils.equals(pnhVar.a, strR)) {
                    str = pnhVar.b;
                    break;
                }
            }
            this.b = str;
        }
        this.e = nudVar.e;
        ln1.E("Auxiliary track type must only be set to a value other than AUXILIARY_TRACK_TYPE_UNDEFINED only when ROLE_FLAG_AUXILIARY is set", nudVar.h == 0 || (nudVar.f & 32768) != 0);
        this.f = nudVar.f;
        this.g = nudVar.g;
        this.h = nudVar.h;
        int i2 = nudVar.i;
        this.i = i2;
        int i3 = nudVar.j;
        this.j = i3;
        this.k = i3 != -1 ? i3 : i2;
        this.l = nudVar.k;
        this.m = nudVar.l;
        this.n = nudVar.m;
        this.o = nudVar.n;
        this.p = nudVar.o;
        this.q = nudVar.p;
        this.r = nudVar.q;
        List list = nudVar.r;
        this.s = list == null ? Collections.EMPTY_LIST : list;
        DrmInitData drmInitData = nudVar.s;
        this.t = drmInitData;
        this.u = nudVar.t;
        this.v = nudVar.u;
        this.w = nudVar.v;
        this.x = nudVar.w;
        this.y = nudVar.x;
        this.z = nudVar.y;
        this.A = nudVar.z;
        this.B = nudVar.A;
        int i4 = nudVar.B;
        this.C = i4 == -1 ? 0 : i4;
        this.D = nudVar.C;
        float f = nudVar.D;
        this.E = f == -1.0f ? 1.0f : f;
        this.F = nudVar.E;
        this.G = nudVar.F;
        this.H = nudVar.G;
        this.I = nudVar.H;
        int i5 = nudVar.I;
        this.J = i5;
        int i6 = nudVar.J;
        this.K = i6;
        if (i5 != -1 && i6 != -1) {
            if (!(Integer.bitCount(i6) == i5)) {
                k530.f(mcj.Z("channelCount and channelMask are inconsistent. channelCount=%s, channelMask=%s", Integer.valueOf(i5), Integer.valueOf(i6)));
                throw null;
            }
        }
        this.L = nudVar.K;
        this.M = nudVar.L;
        int i7 = nudVar.M;
        this.N = i7 == -1 ? 0 : i7;
        int i8 = nudVar.N;
        this.O = i8 != -1 ? i8 : 0;
        this.P = nudVar.O;
        this.Q = nudVar.P;
        this.R = nudVar.Q;
        this.S = nudVar.R;
        int i9 = nudVar.S;
        if (i9 != 0 || drmInitData == null) {
            this.T = i9;
        } else {
            this.T = 1;
        }
    }

    public static String c(a aVar) {
        float f;
        int i;
        String str;
        String strK;
        String str2;
        if (aVar == null) {
            return "null";
        }
        int i2 = aVar.e;
        sfg sfgVar = aVar.c;
        String str3 = aVar.d;
        int i3 = aVar.L;
        int i4 = aVar.K;
        int i5 = aVar.J;
        int i6 = aVar.I;
        int i7 = aVar.C;
        float f2 = aVar.B;
        int i8 = aVar.y;
        xz4 xz4Var = aVar.H;
        float f3 = aVar.E;
        int i9 = aVar.A;
        int i10 = aVar.z;
        int i11 = aVar.x;
        int i12 = aVar.w;
        DrmInitData drmInitData = aVar.t;
        String str4 = aVar.l;
        float f4 = aVar.g;
        int i13 = aVar.k;
        String str5 = aVar.n;
        String str6 = aVar.o;
        int i14 = aVar.f;
        y660 y660Var = new y660(String.valueOf(','));
        StringBuilder sbN = coi.n("id=");
        sbN.append(aVar.a);
        sbN.append(", mimeType=");
        sbN.append(aVar.p);
        if (str6 != null) {
            sbN.append(", container=");
            sbN.append(str6);
        }
        if (str5 != null) {
            sbN.append(", primaryGroupId=");
            sbN.append(str5);
        }
        if (i13 != -1) {
            sbN.append(", bitrate=");
            sbN.append(i13);
        }
        float f5 = -1.0f;
        if (f4 != -1.0f) {
            sbN.append(", selectionPriority=");
            sbN.append(f4);
        }
        if (str4 != null) {
            sbN.append(", codecs=");
            sbN.append(str4);
        }
        if (drmInitData != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int i15 = 0;
            while (i15 < drmInitData.e) {
                UUID uuid = drmInitData.b[i15].c;
                if (uuid.equals(gs3.b)) {
                    linkedHashSet.add("cenc");
                } else if (uuid.equals(gs3.c)) {
                    linkedHashSet.add("clearkey");
                } else if (uuid.equals(gs3.e)) {
                    linkedHashSet.add("playready");
                } else if (uuid.equals(gs3.d)) {
                    linkedHashSet.add("widevine");
                } else {
                    if (uuid.equals(gs3.a)) {
                        linkedHashSet.add("universal");
                    } else {
                        linkedHashSet.add("unknown (" + uuid + ")");
                    }
                    i15++;
                    f5 = f5;
                }
                i15++;
                f5 = f5;
            }
            f = f5;
            sbN.append(", drm=[");
            y660Var.b(sbN, linkedHashSet.iterator());
            sbN.append(']');
        } else {
            f = -1.0f;
        }
        if (i12 != -1 && i11 != -1) {
            fbu.r(i12, i11, ", res=", "x", sbN);
        }
        if (i10 != -1 && i9 != -1) {
            fbu.r(i10, i9, ", decRes=", "x", sbN);
        }
        double d = f3;
        int i16 = ol9.a;
        if (Math.copySign(d - 1.0d, 1.0d) > 0.001d && d != 1.0d && (!Double.isNaN(d) || !Double.isNaN(1.0d))) {
            sbN.append(", par=");
            Object[] objArr = {Float.valueOf(f3)};
            String str7 = va20.a;
            sbN.append(String.format(Locale.US, "%.3f", objArr));
        }
        if (xz4Var != null) {
            int i17 = xz4Var.f;
            int i18 = xz4Var.e;
            if ((i18 != -1 && i17 != -1) || xz4Var.d()) {
                sbN.append(", color=");
                if (xz4Var.d()) {
                    String strB = xz4.b(xz4Var.a);
                    String strA = xz4.a(xz4Var.b);
                    String strC = xz4.c(xz4Var.c);
                    Locale locale = Locale.US;
                    strK = u.k(strB, "/", strA, "/", strC);
                } else {
                    strK = "NA/NA/NA";
                }
                if (i18 == -1 || i17 == -1) {
                    str2 = "NA/NA";
                } else {
                    str2 = i18 + "/" + i17;
                }
                sbN.append(strK + "/" + str2);
            }
        }
        if (i8 != -1) {
            sbN.append(", pixelFormat=");
            sbN.append(i8);
        }
        if (f2 != f) {
            sbN.append(", fps=");
            sbN.append(f2);
        }
        if (i7 != 0) {
            sbN.append(", rotation=");
            sbN.append(i7);
        }
        if (aVar.D) {
            sbN.append(", mirrorHorizontal");
        }
        if (i6 != -1) {
            sbN.append(", maxSubLayers=");
            sbN.append(i6);
        }
        if (i5 != -1) {
            sbN.append(", channels=");
            sbN.append(i5);
        }
        if (i4 != -1) {
            sbN.append(", channel_mask=");
            sbN.append(i4);
        }
        if (i3 != -1) {
            sbN.append(", sample_rate=");
            sbN.append(i3);
        }
        if (str3 != null) {
            sbN.append(", language=");
            sbN.append(str3);
        }
        boolean zIsEmpty = sfgVar.isEmpty();
        byte b = 3;
        if (!zIsEmpty) {
            sbN.append(", labels=[");
            y660Var.b(sbN, cn1.s0(sfgVar, new cjd(b)).iterator());
            sbN.append("]");
        }
        if (i2 != 0) {
            sbN.append(", selectionFlags=[");
            String str8 = va20.a;
            ArrayList arrayList = new ArrayList();
            if ((i2 & 4) != 0) {
                arrayList.add("auto");
            }
            if ((i2 & 1) != 0) {
                arrayList.add("default");
            }
            if ((i2 & 2) != 0) {
                arrayList.add("forced");
            }
            y660Var.b(sbN, arrayList.iterator());
            sbN.append("]");
        }
        if (i14 != 0) {
            sbN.append(", roleFlags=[");
            String str9 = va20.a;
            ArrayList arrayList2 = new ArrayList();
            if ((i14 & 1) != 0) {
                arrayList2.add("main");
            }
            if ((i14 & 2) != 0) {
                arrayList2.add("alt");
            }
            if ((i14 & 4) != 0) {
                arrayList2.add("supplementary");
            }
            if ((i14 & 8) != 0) {
                arrayList2.add("commentary");
            }
            if ((i14 & 16) != 0) {
                arrayList2.add("dub");
            }
            if ((i14 & 32) != 0) {
                arrayList2.add("emergency");
            }
            if ((i14 & 64) != 0) {
                arrayList2.add("caption");
            }
            i = i14;
            if ((i & 128) != 0) {
                arrayList2.add("subtitle");
            }
            if ((i & 256) != 0) {
                arrayList2.add("sign");
            }
            if ((i & 512) != 0) {
                arrayList2.add("describes-video");
            }
            if ((i & 1024) != 0) {
                arrayList2.add("describes-music");
            }
            if ((i & 2048) != 0) {
                arrayList2.add("enhanced-intelligibility");
            }
            if ((i & 4096) != 0) {
                arrayList2.add("transcribes-dialog");
            }
            if ((i & 8192) != 0) {
                arrayList2.add("easy-read");
            }
            if ((i & 16384) != 0) {
                arrayList2.add("trick-play");
            }
            if ((i & 32768) != 0) {
                arrayList2.add("auxiliary");
            }
            y660Var.b(sbN, arrayList2.iterator());
            sbN.append("]");
        } else {
            i = i14;
        }
        if ((i & 32768) != 0) {
            sbN.append(", auxiliaryTrackType=");
            int i19 = aVar.h;
            String str10 = va20.a;
            if (i19 == 0) {
                str = "undefined";
            } else if (i19 == 1) {
                str = "original";
            } else if (i19 == 2) {
                str = "depth-linear";
            } else if (i19 == 3) {
                str = "depth-inverse";
            } else {
                if (i19 != 4) {
                    k530.f("Unsupported auxiliary track type");
                    return null;
                }
                str = "depth metadata";
            }
            sbN.append(str);
        }
        return sbN.toString();
    }

    public final nud a() {
        nud nudVar = new nud();
        nudVar.a = this.a;
        nudVar.b = this.b;
        nudVar.c = this.c;
        nudVar.d = this.d;
        nudVar.e = this.e;
        nudVar.f = this.f;
        nudVar.g = this.g;
        nudVar.i = this.i;
        nudVar.j = this.j;
        nudVar.k = this.l;
        nudVar.l = this.m;
        nudVar.m = this.n;
        nudVar.n = this.o;
        nudVar.o = this.p;
        nudVar.p = this.q;
        nudVar.q = this.r;
        nudVar.r = this.s;
        nudVar.s = this.t;
        nudVar.t = this.u;
        nudVar.u = this.v;
        nudVar.v = this.w;
        nudVar.w = this.x;
        nudVar.x = this.y;
        nudVar.y = this.z;
        nudVar.z = this.A;
        nudVar.A = this.B;
        nudVar.B = this.C;
        nudVar.C = this.D;
        nudVar.D = this.E;
        nudVar.E = this.F;
        nudVar.F = this.G;
        nudVar.G = this.H;
        nudVar.H = this.I;
        nudVar.I = this.J;
        nudVar.J = this.K;
        nudVar.K = this.L;
        nudVar.L = this.M;
        nudVar.M = this.N;
        nudVar.N = this.O;
        nudVar.O = this.P;
        nudVar.P = this.Q;
        nudVar.Q = this.R;
        nudVar.R = this.S;
        nudVar.S = this.T;
        return nudVar;
    }

    public final boolean b(a aVar) {
        List list = this.s;
        if (list.size() != aVar.s.size()) {
            return false;
        }
        for (int i = 0; i < list.size(); i++) {
            if (!Arrays.equals((byte[]) list.get(i), (byte[]) aVar.s.get(i))) {
                return false;
            }
        }
        return true;
    }

    public final a d(a aVar) {
        String str;
        sfg sfgVar;
        String str2;
        int i;
        float f;
        if (this == aVar) {
            return this;
        }
        int iH = b4l.h(this.p);
        String str3 = aVar.a;
        sfg sfgVar2 = aVar.c;
        float f2 = aVar.g;
        int i2 = aVar.R;
        int i3 = aVar.S;
        String str4 = aVar.b;
        if (str4 == null) {
            str4 = this.b;
        }
        if (sfgVar2.isEmpty()) {
            sfgVar2 = this.c;
        }
        if ((iH != 3 && iH != 1) || (str = aVar.d) == null) {
            str = this.d;
        }
        int i4 = this.i;
        if (i4 == -1) {
            i4 = aVar.i;
        }
        int i5 = this.j;
        if (i5 == -1) {
            i5 = aVar.j;
        }
        String str5 = this.l;
        if (str5 == null) {
            String strV = va20.v(iH, aVar.l);
            if (va20.a0(strV).length == 1) {
                str5 = strV;
            }
        }
        String str6 = this.n;
        if (str6 == null) {
            str6 = aVar.n;
        }
        f2l f2lVarB = aVar.m;
        f2l f2lVar = this.m;
        if (f2lVar != null) {
            f2lVarB = f2lVar.b(f2lVarB);
        }
        float f3 = this.B;
        if (f3 == -1.0f) {
            sfgVar = sfgVar2;
            if (iH == 2) {
                f3 = aVar.B;
            }
        } else {
            sfgVar = sfgVar2;
        }
        int i6 = this.e | aVar.e;
        int i7 = this.f | aVar.f;
        DrmInitData drmInitData = aVar.t;
        Parcelable.Creator<DrmInitData> creator = DrmInitData.CREATOR;
        ArrayList arrayList = new ArrayList();
        if (drmInitData != null) {
            String str7 = drmInitData.d;
            DrmInitData.SchemeData[] schemeDataArr = drmInitData.b;
            int length = schemeDataArr.length;
            int i8 = 0;
            while (i8 < length) {
                int i9 = i8;
                DrmInitData.SchemeData schemeData = schemeDataArr[i9];
                int i10 = length;
                if (schemeData.f != null) {
                    arrayList.add(schemeData);
                }
                i8 = i9 + 1;
                length = i10;
            }
            str2 = str7;
        } else {
            str2 = null;
        }
        DrmInitData drmInitData2 = this.t;
        if (drmInitData2 != null) {
            if (str2 == null) {
                str2 = drmInitData2.d;
            }
            int size = arrayList.size();
            DrmInitData.SchemeData[] schemeDataArr2 = drmInitData2.b;
            String str8 = str2;
            int length2 = schemeDataArr2.length;
            int i11 = 0;
            while (i11 < length2) {
                int i12 = i11;
                DrmInitData.SchemeData schemeData2 = schemeDataArr2[i12];
                int i13 = length2;
                if (schemeData2.f != null) {
                    UUID uuid = schemeData2.c;
                    f = f3;
                    int i14 = 0;
                    while (true) {
                        if (i14 >= size) {
                            i = size;
                            arrayList.add(schemeData2);
                            break;
                        }
                        i = size;
                        if (((DrmInitData.SchemeData) arrayList.get(i14)).c.equals(uuid)) {
                            break;
                        }
                        i14++;
                        size = i;
                    }
                } else {
                    i = size;
                    f = f3;
                }
                i11 = i12 + 1;
                length2 = i13;
                f3 = f;
                size = i;
            }
            str2 = str8;
        }
        float f4 = f3;
        DrmInitData drmInitData3 = arrayList.isEmpty() ? null : new DrmInitData(str2, false, (DrmInitData.SchemeData[]) arrayList.toArray(new DrmInitData.SchemeData[0]));
        nud nudVarA = a();
        nudVarA.a = str3;
        nudVarA.b = str4;
        nudVarA.c = sfg.u(sfgVar);
        nudVarA.d = str;
        nudVarA.e = i6;
        nudVarA.f = i7;
        nudVarA.g = f2;
        nudVarA.i = i4;
        nudVarA.j = i5;
        nudVarA.k = str5;
        nudVarA.l = f2lVarB;
        nudVarA.m = str6;
        nudVarA.s = drmInitData3;
        nudVarA.a(f4);
        nudVarA.Q = i2;
        nudVarA.R = i3;
        return new a(nudVarA);
    }

    public final boolean equals(Object obj) {
        int i;
        if (this == obj) {
            return true;
        }
        if (obj == null || a.class != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        int i2 = this.U;
        return (i2 == 0 || (i = aVar.U) == 0 || i2 == i) && this.e == aVar.e && this.f == aVar.f && this.h == aVar.h && this.i == aVar.i && this.j == aVar.j && this.q == aVar.q && this.u == aVar.u && this.w == aVar.w && this.x == aVar.x && this.y == aVar.y && this.z == aVar.z && this.A == aVar.A && this.C == aVar.C && this.D == aVar.D && this.G == aVar.G && this.I == aVar.I && this.J == aVar.J && this.K == aVar.K && this.L == aVar.L && this.M == aVar.M && this.N == aVar.N && this.O == aVar.O && this.P == aVar.P && this.R == aVar.R && this.S == aVar.S && this.T == aVar.T && Float.compare(this.B, aVar.B) == 0 && Float.compare(this.g, aVar.g) == 0 && Float.compare(this.E, aVar.E) == 0 && Objects.equals(this.a, aVar.a) && Objects.equals(this.b, aVar.b) && this.c.equals(aVar.c) && Objects.equals(this.l, aVar.l) && Objects.equals(this.n, aVar.n) && Objects.equals(this.o, aVar.o) && Objects.equals(this.p, aVar.p) && Objects.equals(this.d, aVar.d) && Arrays.equals(this.F, aVar.F) && Objects.equals(this.m, aVar.m) && Objects.equals(this.H, aVar.H) && Objects.equals(this.t, aVar.t) && b(aVar);
    }

    public final int hashCode() {
        int i = this.U;
        if (i != 0) {
            return i;
        }
        String str = this.a;
        int iHashCode = (527 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.b;
        int iHashCode2 = (this.c.hashCode() + ((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31;
        String str3 = this.d;
        int iFloatToIntBits = (((((((Float.floatToIntBits(this.g) + ((((((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.e) * 31) + this.f) * 31)) * 31) + this.h) * 31) + this.i) * 31) + this.j) * 31;
        String str4 = this.l;
        int iHashCode3 = (iFloatToIntBits + (str4 == null ? 0 : str4.hashCode())) * 31;
        f2l f2lVar = this.m;
        int iHashCode4 = (iHashCode3 + (f2lVar == null ? 0 : f2lVar.hashCode())) * 961;
        String str5 = this.n;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.o;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.p;
        int iFloatToIntBits2 = ((((((((((((((((((((((((Float.floatToIntBits(this.E) + ((((((Float.floatToIntBits(this.B) + ((((((((((((((((iHashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31) + this.q) * 31) + ((int) this.u)) * 31) + this.w) * 31) + this.x) * 31) + this.y) * 31) + this.z) * 31) + this.A) * 31)) * 31) + this.C) * 31) + (this.D ? 1 : 0)) * 31)) * 31) + this.G) * 31) + this.I) * 31) + this.J) * 31) + this.K) * 31) + this.L) * 31) + this.M) * 31) + this.N) * 31) + this.O) * 31) + this.P) * 31) + this.R) * 31) + this.S) * 31) + this.T;
        this.U = iFloatToIntBits2;
        return iFloatToIntBits2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Format(");
        sb.append(this.a);
        sb.append(", ");
        sb.append(this.b);
        sb.append(", ");
        sb.append(this.o);
        sb.append(", ");
        sb.append(this.p);
        sb.append(", ");
        sb.append(this.l);
        sb.append(", ");
        sb.append(this.k);
        sb.append(", ");
        sb.append(this.d);
        sb.append(", [");
        sb.append(this.w);
        sb.append(", ");
        sb.append(this.x);
        sb.append(", ");
        sb.append(this.B);
        sb.append(", ");
        sb.append(this.H);
        sb.append("], [");
        sb.append(this.J);
        sb.append(", ");
        sb.append(this.K);
        sb.append(", ");
        return d6e.q(sb, "])", this.L);
    }
}
