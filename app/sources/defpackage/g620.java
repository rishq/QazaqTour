package defpackage;

import android.content.Context;
import android.os.Parcel;
import android.os.PowerManager;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.internal.ads.zzaoy;
import com.google.android.gms.internal.ads.zzaz;
import com.google.android.gms.internal.ads.zzbmu;
import com.google.android.gms.internal.ads.zzbud;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import io.ktor.sse.ServerSentEventKt;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class g620 implements dcv, hh30, OnCompleteListener, kx30, l040, tp40, oh40, zsk, zt40, c660, d550, pr50, lo50, wx50 {
    public final /* synthetic */ byte b;
    public Object c;
    public Object d;

    public g620(zkg zkgVar, a9o a9oVar, n640 n640Var, qua quaVar, xs5 xs5Var, ov9 ov9Var, ijc ijcVar, itp itpVar, q2e q2eVar, q2e q2eVar2, skd skdVar, ka30 ka30Var) {
        this.b = (byte) 0;
        zkgVar.getClass();
        a9oVar.getClass();
        n640Var.getClass();
        quaVar.getClass();
        xs5Var.getClass();
        ijcVar.getClass();
        itpVar.getClass();
        skdVar.getClass();
        ka30Var.getClass();
        this.c = quaVar;
        ktp ktpVar = (ktp) itpVar;
        rua ruaVar = (rua) quaVar;
        vge vgeVar = new vge(ktpVar.d, ((d9o) a9oVar).q, ruaVar.e);
        skd skdVar2 = ktpVar.e;
        blg blgVar = (blg) zkgVar;
        xxg xxgVar = blgVar.a;
        this.d = new qsv(ruaVar.a, new zdk(vgeVar, skdVar2, xs5Var, xxgVar), blgVar.b, xs5Var, ruaVar.d, new swf(ruaVar.g), ov9Var != null ? (ltp) ov9Var.g : null, ov9Var != null ? (hsp) ov9Var.h : null, (stg) ijcVar.b, ruaVar.f, new zt9(ruaVar.f, q2eVar, q2eVar2, (fej) skdVar.b, ktpVar.f), (kbo) ((v2y) n640Var.e).getValue(), n640Var.y(), new hpk(n640Var.y()), xxgVar, ka30Var.a(da30.f), blgVar.d, blgVar.e);
    }

    public void A(es30 es30Var, a010 a010Var) {
        xs30[] xs30VarArr = (xs30[]) this.d;
        for (int i = 0; i < xs30VarArr.length; i++) {
            a010Var.c();
            a010Var.d();
            xs30 xs30VarV = es30Var.v(a010Var.d, 3);
            r670 r670Var = (r670) ((List) this.c).get(i);
            String str = r670Var.m;
            boolean z = true;
            if (!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) {
                z = false;
            }
            i150.e("Invalid closed caption MIME type provided: ".concat(String.valueOf(str)), z);
            r570 r570Var = new r570();
            a010Var.d();
            r570Var.a = a010Var.e;
            r570Var.a("video/mp2t");
            r570Var.c(str);
            r570Var.e = r670Var.e;
            r570Var.d = r670Var.d;
            r570Var.G = r670Var.H;
            r570Var.o = r670Var.p;
            xs30VarV.f(new r670(r570Var));
            xs30VarArr[i] = xs30VarV;
        }
    }

    public void B(x760 x760Var) throws GeneralSecurityException {
        Object obj;
        HashMap map = (HashMap) this.d;
        switch (x760Var.a) {
            case 0:
                obj = s660.class;
                break;
            case 1:
                obj = gc60.class;
                break;
            default:
                obj = c760.class;
                break;
        }
        if (!map.containsKey(obj)) {
            map.put(obj, x760Var);
            return;
        }
        x760 x760Var2 = (x760) map.get(obj);
        if (!x760Var2.equals(x760Var) || !x760Var.equals(x760Var2)) {
            throw new GeneralSecurityException("Attempt to register non-equal PrimitiveWrapper object or input class object for already existing object of type".concat(obj.toString()));
        }
    }

    @Override // defpackage.dcv
    public int a(int i) {
        CharSequence charSequence = (CharSequence) this.c;
        do {
            i = ((bq8) this.d).j(i);
            if (i == -1 || i == charSequence.length()) {
                return -1;
            }
        } while (Character.isWhitespace(charSequence.charAt(i)));
        return i;
    }

    @Override // defpackage.tp40, defpackage.pr50
    /* JADX INFO: renamed from: b */
    public void mo425b() {
        switch (this.b) {
            case 11:
                zvz.N("callJs > getEngine: Promise rejected");
                ((sp40) this.c).b(new zzbmu("Unable to obtain a JavascriptEngine."));
                ((uh40) this.d).E();
                break;
            default:
                si50 si50Var = (si50) this.c;
                db40 db40Var = (db40) this.d;
                eb40 eb40Var = (eb40) si50Var.d;
                Parcel parcelL0 = eb40Var.l0();
                m540.e(parcelL0, db40Var);
                eb40Var.E1(1, parcelL0);
                break;
        }
    }

    @Override // defpackage.c660
    public void c(Object obj) {
        switch (this.b) {
            case 20:
                ((gt40) obj).I((String) this.c, (jf40) this.d);
                break;
            case 21:
                ((tb50) obj).o = true;
                ((oc50) this.d).e.b((String) this.c);
                break;
            default:
                ((wr50) ((sb60) this.d).h).c.R1(new qvy(this.c, (byte) 27));
                break;
        }
    }

    @Override // defpackage.dcv
    public int d(int i) {
        do {
            i = ((bq8) this.d).k(i);
            if (i == -1) {
                return -1;
            }
        } while (Character.isWhitespace(((CharSequence) this.c).charAt(i)));
        return i;
    }

    @Override // defpackage.dcv
    public int e(int i) {
        do {
            i = ((bq8) this.d).j(i);
            if (i == -1) {
                return -1;
            }
        } while (Character.isWhitespace(((CharSequence) this.c).charAt(i - 1)));
        return i;
    }

    @Override // defpackage.oh40
    public gi40 f(b140 b140Var) {
        gi40 gi40Var = (gi40) this.c;
        gi40Var.o((String) this.d, b140Var);
        return gi40Var;
    }

    /* JADX WARN: Code duplicated, block: B:116:0x0234  */
    /* JADX WARN: Code duplicated, block: B:126:0x0257  */
    /* JADX WARN: Code duplicated, block: B:128:0x0262  */
    /* JADX WARN: Code duplicated, block: B:130:0x026b  */
    /* JADX WARN: Code duplicated, block: B:131:0x0274  */
    /* JADX WARN: Code duplicated, block: B:133:0x027c  */
    /* JADX WARN: Code duplicated, block: B:135:0x0284  */
    /* JADX WARN: Code duplicated, block: B:136:0x0287  */
    /* JADX WARN: Code duplicated, block: B:138:0x028f  */
    /* JADX WARN: Code duplicated, block: B:139:0x0293  */
    /* JADX WARN: Code duplicated, block: B:141:0x029b  */
    /* JADX WARN: Code duplicated, block: B:145:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:148:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:150:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:152:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:153:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:155:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:156:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:158:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:160:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:161:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:163:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:165:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:166:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:168:0x0307  */
    /* JADX WARN: Code duplicated, block: B:170:0x0317  */
    /* JADX WARN: Code duplicated, block: B:171:0x0331  */
    /* JADX WARN: Code duplicated, block: B:173:0x0341  */
    /* JADX WARN: Code duplicated, block: B:175:0x0345  */
    /* JADX WARN: Code duplicated, block: B:180:0x0358  */
    /* JADX WARN: Code duplicated, block: B:182:0x0360  */
    /* JADX WARN: Code duplicated, block: B:184:0x0366  */
    /* JADX WARN: Code duplicated, block: B:186:0x036f  */
    /* JADX WARN: Code duplicated, block: B:210:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:231:0x0381 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:232:0x0381 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:95:0x01e2 A[PHI: r10
  0x01e2: PHI (r10v3 int) = (r10v2 int), (r10v2 int), (r10v2 int), (r10v11 int) binds: [B:92:0x01d0, B:94:0x01e0, B:97:0x01f0, B:127:0x0260] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Instruction removed from duplicated block: B:170:0x0317, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v24 */
    /* JADX WARN: Type inference failed for: r11v27 */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r15v9 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v41 */
    /* JADX WARN: Type inference failed for: r5v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v9 */
    @Override // defpackage.kx30
    public void g(int i, int i2, v42 v42Var, byte[] bArr) {
        int i3;
        ky30 ky30VarC;
        String strTrim;
        String string;
        int i4;
        Matcher matcher;
        String strGroup;
        int iHashCode;
        boolean z;
        g620 g620Var = this;
        rd50 rd50Var = (rd50) g620Var.c;
        rd50Var.h(i + i2, bArr);
        rd50Var.j(i);
        ArrayList arrayList = new ArrayList();
        try {
            int i5 = rd50Var.b;
            Charset charset = StandardCharsets.UTF_8;
            String strF = rd50Var.F(charset);
            String str = null;
            if (strF == null || !strF.startsWith("WEBVTT")) {
                rd50Var.j(i5);
                throw zzaz.a(null, "Expected WEBVTT. Got ".concat(String.valueOf(rd50Var.F(charset))));
            }
            while (!TextUtils.isEmpty(rd50Var.F(StandardCharsets.UTF_8))) {
                g620Var = this;
            }
            ArrayList arrayList2 = new ArrayList();
            while (true) {
                int i6 = -1;
                ?? r5 = 0;
                byte b = -1;
                int i7 = 0;
                while (true) {
                    i3 = 1;
                    if (b != -1) {
                        break;
                    }
                    i7 = rd50Var.b;
                    String strF2 = rd50Var.F(StandardCharsets.UTF_8);
                    if (strF2 == null) {
                        b = 0;
                    } else if ("STYLE".equals(strF2)) {
                        b = 2;
                    } else {
                        b = strF2.startsWith("NOTE") ? (byte) 1 : (byte) 3;
                    }
                }
                rd50Var.j(i7);
                if (b == 0) {
                    c8j.s0(new hys(arrayList2), v42Var);
                    return;
                }
                if (b == 1) {
                    while (!TextUtils.isEmpty(rd50Var.F(StandardCharsets.UTF_8))) {
                    }
                } else {
                    if (b != 2) {
                        Pattern pattern = oy30.a;
                        Charset charset2 = StandardCharsets.UTF_8;
                        String strF3 = rd50Var.F(charset2);
                        if (strF3 == null) {
                            ky30VarC = null;
                        } else {
                            Pattern pattern2 = oy30.a;
                            Matcher matcher2 = pattern2.matcher(strF3);
                            if (matcher2.matches()) {
                                ky30VarC = oy30.c(null, matcher2, rd50Var, arrayList);
                            } else {
                                String strF4 = rd50Var.F(charset2);
                                if (strF4 != null) {
                                    Matcher matcher3 = pattern2.matcher(strF4);
                                    if (matcher3.matches()) {
                                        ky30VarC = oy30.c(strF3.trim(), matcher3, rd50Var, arrayList);
                                    } else {
                                        ky30VarC = null;
                                    }
                                } else {
                                    ky30VarC = null;
                                }
                            }
                        }
                        if (ky30VarC != null) {
                            arrayList2.add(ky30VarC);
                        }
                    } else {
                        if (!arrayList2.isEmpty()) {
                            k530.l("A style block was found after the first cue.");
                            return;
                        }
                        rd50Var.F(StandardCharsets.UTF_8);
                        iy30 iy30Var = (iy30) g620Var.d;
                        rd50 rd50Var2 = iy30Var.a;
                        StringBuilder sb = iy30Var.b;
                        sb.setLength(0);
                        int i8 = rd50Var.b;
                        while (!TextUtils.isEmpty(rd50Var.F(StandardCharsets.UTF_8))) {
                        }
                        rd50Var2.h(rd50Var.b, rd50Var.a);
                        rd50Var2.j(i8);
                        ArrayList arrayList3 = new ArrayList();
                        while (true) {
                            iy30.b(rd50Var2);
                            if (rd50Var2.n() >= 5 && "::cue".equals(rd50Var2.b(5, StandardCharsets.UTF_8))) {
                                int i9 = rd50Var2.b;
                                String strA = iy30.a(rd50Var2, sb);
                                if (strA == null) {
                                    strTrim = str;
                                } else if ("{".equals(strA)) {
                                    rd50Var2.j(i9);
                                    strTrim = "";
                                } else {
                                    if ("(".equals(strA)) {
                                        int i10 = rd50Var2.b;
                                        int i11 = rd50Var2.c;
                                        int i12 = r5 == true ? 1 : 0;
                                        while (i10 < i11 && i12 == 0) {
                                            int i13 = i10 + 1;
                                            int i14 = ((char) rd50Var2.a[i10]) == ')' ? i3 : r5 == true ? 1 : 0;
                                            i10 = i13;
                                            i12 = i14;
                                        }
                                        strTrim = rd50Var2.b((i10 - 1) - rd50Var2.b, StandardCharsets.UTF_8).trim();
                                    } else {
                                        strTrim = str;
                                    }
                                    if (!")".equals(iy30.a(rd50Var2, sb))) {
                                        strTrim = str;
                                    }
                                }
                            } else {
                                strTrim = str;
                            }
                            if (strTrim == null || !"{".equals(iy30.a(rd50Var2, sb))) {
                                break;
                            }
                            jy30 jy30Var = new jy30();
                            jy30Var.a = "";
                            jy30Var.b = "";
                            jy30Var.c = Collections.EMPTY_SET;
                            jy30Var.d = "";
                            jy30Var.e = str;
                            jy30Var.g = r5;
                            jy30Var.i = r5;
                            jy30Var.j = i6;
                            jy30Var.k = i6;
                            jy30Var.l = i6;
                            jy30Var.m = i6;
                            jy30Var.o = i6;
                            jy30Var.p = r5;
                            if (!"".equals(strTrim)) {
                                int iIndexOf = strTrim.indexOf(91);
                                if (iIndexOf != i6) {
                                    Matcher matcher4 = iy30.c.matcher(strTrim.substring(iIndexOf));
                                    if (matcher4.matches()) {
                                        String strGroup2 = matcher4.group(i3);
                                        strGroup2.getClass();
                                        jy30Var.d = strGroup2;
                                    }
                                    strTrim = strTrim.substring(r5 == true ? 1 : 0, iIndexOf);
                                }
                                int i15 = vi50.a;
                                String[] strArrSplit = strTrim.split("\\.", i6);
                                String str2 = strArrSplit[r5 == true ? 1 : 0];
                                int iIndexOf2 = str2.indexOf(35);
                                if (iIndexOf2 != i6) {
                                    jy30Var.b = str2.substring(r5 == true ? 1 : 0, iIndexOf2);
                                    jy30Var.a = str2.substring(iIndexOf2 + 1);
                                } else {
                                    jy30Var.b = str2;
                                }
                                int length = strArrSplit.length;
                                if (length > i3) {
                                    jy30Var.c = new HashSet(Arrays.asList((String[]) Arrays.copyOfRange(strArrSplit, i3, length)));
                                }
                                str = null;
                            }
                            while (r5 == 0) {
                                int i16 = rd50Var2.b;
                                String strA2 = iy30.a(rd50Var2, sb);
                                ?? r15 = (strA2 == null || "}".equals(strA2)) ? i3 : r5;
                                if (r15 == 0) {
                                    rd50Var2.j(i16);
                                    iy30.b(rd50Var2);
                                    String strC = iy30.c(rd50Var2, sb);
                                    if (!"".equals(strC) && ServerSentEventKt.COLON.equals(iy30.a(rd50Var2, sb))) {
                                        iy30.b(rd50Var2);
                                        StringBuilder sb2 = new StringBuilder();
                                        boolean z2 = false;
                                        while (true) {
                                            if (z2) {
                                                string = sb2.toString();
                                                break;
                                            }
                                            int i17 = rd50Var2.b;
                                            boolean z3 = z2;
                                            String strA3 = iy30.a(rd50Var2, sb);
                                            if (strA3 == null) {
                                                string = null;
                                                break;
                                            } else if ("}".equals(strA3) || ";".equals(strA3)) {
                                                rd50Var2.j(i17);
                                                z2 = true;
                                            } else {
                                                sb2.append(strA3);
                                                z2 = z3;
                                            }
                                        }
                                        if (string == null || "".equals(string)) {
                                            i3 = 1;
                                        } else {
                                            int i18 = rd50Var2.b;
                                            String strA4 = iy30.a(rd50Var2, sb);
                                            if (";".equals(strA4)) {
                                                if ("color".equals(strC)) {
                                                    i4 = 1;
                                                    jy30Var.f = l250.a(string, true);
                                                    jy30Var.g = true;
                                                } else {
                                                    i4 = 1;
                                                    if ("background-color".equals(strC)) {
                                                        jy30Var.h = l250.a(string, true);
                                                        jy30Var.i = true;
                                                    } else if (!"ruby-position".equals(strC)) {
                                                        if ("text-combine-upright".equals(strC)) {
                                                            if ("all".equals(string)) {
                                                                z = true;
                                                            } else {
                                                                z = true;
                                                            }
                                                            jy30Var.p = z;
                                                        } else if ("text-decoration".equals(strC)) {
                                                            if ("underline".equals(string)) {
                                                                i4 = 1;
                                                                jy30Var.j = 1;
                                                            }
                                                        } else if ("font-family".equals(strC)) {
                                                            jy30Var.e = gz50.b(string);
                                                        } else if ("font-weight".equals(strC)) {
                                                            i4 = 1;
                                                            if ("font-style".equals(strC)) {
                                                                if ("italic".equals(string)) {
                                                                    jy30Var.l = 1;
                                                                }
                                                            } else if ("font-size".equals(strC)) {
                                                                matcher = iy30.d.matcher(gz50.b(string));
                                                                if (matcher.matches()) {
                                                                    strGroup = matcher.group(2);
                                                                    strGroup.getClass();
                                                                    iHashCode = strGroup.hashCode();
                                                                    if (iHashCode != 37) {
                                                                        if (iHashCode != 3240) {
                                                                            if (iHashCode != 3592) {
                                                                            }
                                                                        } else if (strGroup.equals("em")) {
                                                                            jy30Var.m = 2;
                                                                            i3 = 1;
                                                                        }
                                                                        ea20.q();
                                                                        return;
                                                                    }
                                                                    if (strGroup.equals("%")) {
                                                                        ea20.q();
                                                                        return;
                                                                    } else {
                                                                        jy30Var.m = 3;
                                                                        i3 = 1;
                                                                    }
                                                                    String strGroup3 = matcher.group(i3);
                                                                    strGroup3.getClass();
                                                                    jy30Var.n = Float.parseFloat(strGroup3);
                                                                } else {
                                                                    uwm.T("WebvttCssParser", "Invalid font-size: '" + string + "'.");
                                                                }
                                                            }
                                                        } else if ("bold".equals(string)) {
                                                            i4 = 1;
                                                            jy30Var.k = 1;
                                                        }
                                                        i3 = 1;
                                                    } else if ("over".equals(string)) {
                                                        jy30Var.o = 1;
                                                    } else {
                                                        if ("under".equals(string)) {
                                                            jy30Var.o = 2;
                                                        }
                                                        i3 = 1;
                                                    }
                                                }
                                                i3 = i4;
                                            } else {
                                                if ("}".equals(strA4)) {
                                                    rd50Var2.j(i18);
                                                    if ("color".equals(strC)) {
                                                        i4 = 1;
                                                        jy30Var.f = l250.a(string, true);
                                                        jy30Var.g = true;
                                                    } else {
                                                        i4 = 1;
                                                        if ("background-color".equals(strC)) {
                                                            jy30Var.h = l250.a(string, true);
                                                            jy30Var.i = true;
                                                        } else if (!"ruby-position".equals(strC)) {
                                                            if ("over".equals(string)) {
                                                                jy30Var.o = 1;
                                                            } else if ("under".equals(string)) {
                                                                jy30Var.o = 2;
                                                            }
                                                        } else if ("text-combine-upright".equals(strC)) {
                                                            if ("all".equals(string) || string.startsWith("digits")) {
                                                                z = true;
                                                            } else {
                                                                z = false;
                                                            }
                                                            jy30Var.p = z;
                                                        } else if ("text-decoration".equals(strC)) {
                                                            if ("underline".equals(string)) {
                                                                i4 = 1;
                                                                jy30Var.j = 1;
                                                            }
                                                        } else if ("font-family".equals(strC)) {
                                                            jy30Var.e = gz50.b(string);
                                                        } else if ("font-weight".equals(strC)) {
                                                            i4 = 1;
                                                            if ("font-style".equals(strC)) {
                                                                if ("italic".equals(string)) {
                                                                    jy30Var.l = 1;
                                                                }
                                                            } else if ("font-size".equals(strC)) {
                                                                matcher = iy30.d.matcher(gz50.b(string));
                                                                if (matcher.matches()) {
                                                                    uwm.T("WebvttCssParser", "Invalid font-size: '" + string + "'.");
                                                                } else {
                                                                    strGroup = matcher.group(2);
                                                                    strGroup.getClass();
                                                                    iHashCode = strGroup.hashCode();
                                                                    if (iHashCode != 37) {
                                                                        if (iHashCode != 3240) {
                                                                            if (iHashCode != 3592 && strGroup.equals("px")) {
                                                                                jy30Var.m = 1;
                                                                                i3 = 1;
                                                                            }
                                                                        } else if (strGroup.equals("em")) {
                                                                            jy30Var.m = 2;
                                                                            i3 = 1;
                                                                        }
                                                                        ea20.q();
                                                                        return;
                                                                    }
                                                                    if (strGroup.equals("%")) {
                                                                        ea20.q();
                                                                        return;
                                                                    } else {
                                                                        jy30Var.m = 3;
                                                                        i3 = 1;
                                                                    }
                                                                    String strGroup4 = matcher.group(i3);
                                                                    strGroup4.getClass();
                                                                    jy30Var.n = Float.parseFloat(strGroup4);
                                                                }
                                                            }
                                                        } else if ("bold".equals(string)) {
                                                            i4 = 1;
                                                            jy30Var.k = 1;
                                                        }
                                                    }
                                                    i3 = i4;
                                                }
                                                i3 = 1;
                                            }
                                        }
                                    }
                                }
                                str = strA2;
                                r5 = r15;
                                r5 = 0;
                            }
                            if ("}".equals(str)) {
                                arrayList3.add(jy30Var);
                            }
                            i6 = -1;
                            r5 = 0;
                            str = null;
                        }
                        arrayList.addAll(arrayList3);
                    }
                    g620Var = this;
                    str = null;
                }
            }
        } catch (zzaz e) {
            throw new IllegalArgumentException(e);
        }
    }

    @Override // defpackage.dcv
    public int h(int i) {
        do {
            i = ((bq8) this.d).k(i);
            if (i == -1 || i == 0) {
                return -1;
            }
        } while (Character.isWhitespace(((CharSequence) this.c).charAt(i - 1)));
        return i;
    }

    @Override // defpackage.l040
    public void i(zzaoy zzaoyVar) {
        zvz.W("Failed to load URL: " + ((String) this.c) + "\n" + zzaoyVar.toString());
        ((ag40) this.d).a(null);
    }

    @Override // defpackage.lo50
    public /* bridge */ /* synthetic */ lpi j(ne20 ne20Var, ko50 ko50Var) {
        return x(ne20Var, ko50Var, null);
    }

    @Override // defpackage.lo50
    public Object k() {
        l050 l050Var;
        synchronized (this) {
            l050Var = (l050) this.d;
        }
        return l050Var;
    }

    public zrv l() {
        return ((rua) ((qua) this.c)).e;
    }

    public synchronized void m(boolean z, boolean z2) {
        boolean z3 = false;
        if (z) {
            if (((PowerManager.WakeLock) this.d) == null) {
                if (((Context) this.c).checkSelfPermission("android.permission.WAKE_LOCK") != 0) {
                    sm30.I("WakeLockManager", "WAKE_LOCK permission not granted, can't acquire wake lock for playback");
                    return;
                }
                PowerManager powerManager = (PowerManager) ((Context) this.c).getSystemService("power");
                if (powerManager == null) {
                    sm30.I("WakeLockManager", "PowerManager is null, therefore not creating the WakeLock.");
                    return;
                } else {
                    PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(1, "ExoPlayer:WakeLockManager");
                    this.d = wakeLockNewWakeLock;
                    wakeLockNewWakeLock.setReferenceCounted(false);
                }
            }
        }
        PowerManager.WakeLock wakeLock = (PowerManager.WakeLock) this.d;
        if (wakeLock == null) {
            return;
        }
        if (z && z2) {
            z3 = true;
        }
        if (z3) {
            wakeLock.acquire();
        } else {
            wakeLock.release();
        }
    }

    public db3 n() {
        return (db3) this.d;
    }

    @Override // defpackage.zt40
    public void o(int i, boolean z, String str, String str2) {
        y650 y650Var = (y650) this.c;
        Map map = (Map) this.d;
        HashMap map2 = new HashMap();
        map2.put("messageType", "htmlLoaded");
        map2.put("id", (String) map.get("id"));
        y650Var.b.b(map2);
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        ah30 ah30Var = (ah30) this.c;
        hey heyVar = (hey) this.d;
        synchronized (ah30Var.f) {
            ah30Var.e.remove(heyVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:182:0x062e  */
    /* JADX WARN: Code duplicated, block: B:184:0x0639  */
    /* JADX WARN: Code duplicated, block: B:186:0x0644  */
    /* JADX WARN: Code duplicated, block: B:366:0x0c41  */
    /* JADX WARN: Code duplicated, block: B:367:0x0c45  */
    /* JADX WARN: Code duplicated, block: B:393:0x0650 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:394:0x0e3f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:395:0x064c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:396:0x064c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:397:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:490:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v153, types: [b140] */
    /* JADX WARN: Type inference failed for: r11v156, types: [b140] */
    /* JADX WARN: Type inference failed for: r11v168, types: [b140] */
    /* JADX WARN: Type inference failed for: r11v171, types: [b140] */
    /* JADX WARN: Type inference failed for: r11v179, types: [g540] */
    /* JADX WARN: Type inference failed for: r11v180, types: [g540] */
    /* JADX WARN: Type inference failed for: r11v196, types: [g540] */
    /* JADX WARN: Type inference failed for: r11v197, types: [g540] */
    /* JADX WARN: Type inference failed for: r11v280, types: [b140] */
    /* JADX WARN: Type inference failed for: r11v283, types: [b140] */
    /* JADX WARN: Type inference failed for: r11v298 */
    /* JADX WARN: Type inference failed for: r11v325, types: [cu30] */
    /* JADX WARN: Type inference failed for: r11v332, types: [p040] */
    /* JADX WARN: Type inference failed for: r11v336 */
    /* JADX WARN: Type inference failed for: r11v394 */
    /* JADX WARN: Type inference failed for: r11v395 */
    /* JADX WARN: Type inference failed for: r11v82, types: [dv30] */
    /* JADX WARN: Type inference failed for: r11v83, types: [dv30] */
    /* JADX WARN: Type inference failed for: r12v0, types: [gi40, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v47, types: [b140] */
    public b140 p(gi40 gi40Var, b140 b140Var) {
        b140 ow30Var;
        b140 ow30Var2;
        boolean zD;
        boolean zI;
        ?? P;
        b140 ow30Var3;
        b140 b140Var2;
        b140 b140VarF;
        gx30 gx30Var;
        b140 b140VarF2;
        gx30 gx30Var2;
        String str;
        String str2;
        HashMap map = (HashMap) this.c;
        y450.g(gi40Var);
        if (!(b140Var instanceof c340)) {
            return b140Var;
        }
        c340 c340Var = (c340) b140Var;
        ArrayList arrayList = c340Var.c;
        String str3 = c340Var.b;
        y440 y440Var = map.containsKey(str3) ? (y440) map.get(str3) : (y440) this.d;
        int i = 0;
        switch (y440Var.b) {
            case 0:
                switch (k640.a[y450.d(str3).ordinal()]) {
                    case 1:
                        y450.h(an40.BITWISE_AND, 2, arrayList);
                        ow30Var = new ow30(Double.valueOf(y450.j(((g620) gi40Var.d).p(gi40Var, (b140) arrayList.get(0)).c().doubleValue()) & y450.j(((g620) gi40Var.d).p(gi40Var, (b140) arrayList.get(1)).c().doubleValue())));
                        return ow30Var;
                    case 2:
                        y450.h(an40.BITWISE_LEFT_SHIFT, 2, arrayList);
                        ow30Var = new ow30(Double.valueOf(y450.j(((g620) gi40Var.d).p(gi40Var, (b140) arrayList.get(0)).c().doubleValue()) << ((int) (((long) y450.j(((g620) gi40Var.d).p(gi40Var, (b140) arrayList.get(1)).c().doubleValue())) & 31))));
                        return ow30Var;
                    case 3:
                        y450.h(an40.BITWISE_NOT, 1, arrayList);
                        ow30Var2 = new ow30(Double.valueOf(~y450.j(((g620) gi40Var.d).p(gi40Var, (b140) arrayList.get(0)).c().doubleValue())));
                        return ow30Var2;
                    case 4:
                        y450.h(an40.BITWISE_OR, 2, arrayList);
                        ow30Var = new ow30(Double.valueOf(y450.j(((g620) gi40Var.d).p(gi40Var, (b140) arrayList.get(0)).c().doubleValue()) | y450.j(((g620) gi40Var.d).p(gi40Var, (b140) arrayList.get(1)).c().doubleValue())));
                        return ow30Var;
                    case 5:
                        y450.h(an40.BITWISE_RIGHT_SHIFT, 2, arrayList);
                        ow30Var = new ow30(Double.valueOf(y450.j(((g620) gi40Var.d).p(gi40Var, (b140) arrayList.get(0)).c().doubleValue()) >> ((int) (((long) y450.j(((g620) gi40Var.d).p(gi40Var, (b140) arrayList.get(1)).c().doubleValue())) & 31))));
                        return ow30Var;
                    case 6:
                        y450.h(an40.BITWISE_UNSIGNED_RIGHT_SHIFT, 2, arrayList);
                        ow30Var2 = new ow30(Double.valueOf((((long) y450.j(((g620) gi40Var.d).p(gi40Var, (b140) arrayList.get(0)).c().doubleValue())) & 4294967295L) >>> ((int) (((long) y450.j(((g620) gi40Var.d).p(gi40Var, (b140) arrayList.get(1)).c().doubleValue())) & 31))));
                        return ow30Var2;
                    case 7:
                        y450.h(an40.BITWISE_XOR, 2, arrayList);
                        ow30Var = new ow30(Double.valueOf(y450.j(((g620) gi40Var.d).p(gi40Var, (b140) arrayList.get(0)).c().doubleValue()) ^ y450.j(((g620) gi40Var.d).p(gi40Var, (b140) arrayList.get(1)).c().doubleValue())));
                        return ow30Var;
                    default:
                        y440Var.c(str3);
                        throw null;
                }
            case 1:
                y450.e(2, y450.d(str3).name(), arrayList);
                b140 b140VarP = ((g620) gi40Var.d).p(gi40Var, (b140) arrayList.get(0));
                b140 b140VarP2 = ((g620) gi40Var.d).p(gi40Var, (b140) arrayList.get(1));
                switch (sb40.a[y450.d(str3).ordinal()]) {
                    case 1:
                        zD = y440.d(b140VarP, b140VarP2);
                        if (zD) {
                            P = b140.u1;
                        } else {
                            P = b140.v1;
                        }
                        return P;
                    case 2:
                        zD = y440.f(b140VarP2, b140VarP);
                        if (zD) {
                            P = b140.u1;
                        } else {
                            P = b140.v1;
                        }
                        return P;
                    case 3:
                        zD = y440.g(b140VarP2, b140VarP);
                        if (zD) {
                            P = b140.u1;
                        } else {
                            P = b140.v1;
                        }
                        return P;
                    case 4:
                        zD = y450.i(b140VarP, b140VarP2);
                        if (zD) {
                            P = b140.u1;
                        } else {
                            P = b140.v1;
                        }
                        return P;
                    case 5:
                        zI = y450.i(b140VarP, b140VarP2);
                        zD = !zI;
                        if (zD) {
                            P = b140.u1;
                        } else {
                            P = b140.v1;
                        }
                        return P;
                    case 6:
                        zD = y440.f(b140VarP, b140VarP2);
                        if (zD) {
                            P = b140.u1;
                        } else {
                            P = b140.v1;
                        }
                        return P;
                    case 7:
                        zD = y440.g(b140VarP, b140VarP2);
                        if (zD) {
                            P = b140.u1;
                        } else {
                            P = b140.v1;
                        }
                        return P;
                    case 8:
                        zI = y440.d(b140VarP, b140VarP2);
                        zD = !zI;
                        if (zD) {
                            P = b140.u1;
                        } else {
                            P = b140.v1;
                        }
                        return P;
                    default:
                        y440Var.c(str3);
                        throw null;
                }
            case 2:
                switch (md40.a[y450.d(str3).ordinal()]) {
                    case 1:
                        y450.h(an40.APPLY, 3, arrayList);
                        b140 b140Var3 = (b140) arrayList.get(0);
                        g620 g620Var = (g620) gi40Var.d;
                        g620 g620Var2 = (g620) gi40Var.d;
                        b140 b140VarP3 = g620Var.p(gi40Var, b140Var3);
                        String strD = g620Var2.p(gi40Var, (b140) arrayList.get(1)).d();
                        b140 b140VarP4 = g620Var2.p(gi40Var, (b140) arrayList.get(2));
                        if (!(b140VarP4 instanceof cu30)) {
                            k530.l(rr4.l("Function arguments for Apply are not a list found ", b140VarP4.getClass().getCanonicalName()));
                            return null;
                        }
                        if (!strD.isEmpty()) {
                            return b140VarP3.f(strD, gi40Var, ((cu30) b140VarP4).z());
                        }
                        k530.l("Function name for apply is undefined");
                        return null;
                    case 2:
                        return gi40Var.j().f(new cu30(arrayList));
                    case 3:
                        y450.h(an40.BREAK, 0, arrayList);
                        return b140.s1;
                    case 4:
                    case 5:
                        if (!arrayList.isEmpty()) {
                            b140 b140VarP5 = ((g620) gi40Var.d).p(gi40Var, (b140) arrayList.get(0));
                            if (b140VarP5 instanceof cu30) {
                                return gi40Var.f((cu30) b140VarP5);
                            }
                        }
                        return b140.p1;
                    case 6:
                        y450.h(an40.BREAK, 0, arrayList);
                        return b140.r1;
                    case 7:
                        y450.l(an40.DEFINE_FUNCTION, 2, arrayList);
                        t140 t140VarB = y440.b(gi40Var, arrayList);
                        String str4 = t140VarB.b;
                        if (str4 == null) {
                            gi40Var.z("", t140VarB);
                            return t140VarB;
                        }
                        gi40Var.z(str4, t140VarB);
                        return t140VarB;
                    case 8:
                        return y440.b(gi40Var, arrayList);
                    case 9:
                        y450.l(an40.IF, 2, arrayList);
                        b140 b140Var4 = (b140) arrayList.get(0);
                        g620 g620Var3 = (g620) gi40Var.d;
                        g620 g620Var4 = (g620) gi40Var.d;
                        b140 b140VarP6 = g620Var3.p(gi40Var, b140Var4);
                        b140 b140VarP7 = g620Var4.p(gi40Var, (b140) arrayList.get(1));
                        b140 b140VarP8 = arrayList.size() > 2 ? g620Var4.p(gi40Var, (b140) arrayList.get(2)) : null;
                        ow30Var3 = b140.p1;
                        if (b140VarP6.k().booleanValue()) {
                            b140VarF = gi40Var.f((cu30) b140VarP7);
                        } else {
                            if (b140VarP8 != null) {
                                b140VarF = gi40Var.f((cu30) b140VarP8);
                            } else {
                                b140Var2 = ow30Var3;
                            }
                            if (b140Var2 instanceof gx30) {
                                return b140Var2;
                            }
                        }
                        b140Var2 = b140VarF;
                        if (b140Var2 instanceof gx30) {
                            return b140Var2;
                        }
                        break;
                    case 10:
                        return new cu30(arrayList);
                    case 11:
                        if (arrayList.isEmpty()) {
                            return b140.t1;
                        }
                        y450.h(an40.RETURN, 1, arrayList);
                        return new gx30("return", ((g620) gi40Var.d).p(gi40Var, (b140) arrayList.get(0)));
                    case 12:
                        y450.h(an40.SWITCH, 3, arrayList);
                        b140 b140Var5 = (b140) arrayList.get(0);
                        g620 g620Var5 = (g620) gi40Var.d;
                        g620 g620Var6 = (g620) gi40Var.d;
                        b140 b140VarP9 = g620Var5.p(gi40Var, b140Var5);
                        b140 b140VarP10 = g620Var6.p(gi40Var, (b140) arrayList.get(1));
                        b140 b140VarP11 = g620Var6.p(gi40Var, (b140) arrayList.get(2));
                        if (!(b140VarP10 instanceof cu30)) {
                            k530.l("Malformed SWITCH statement, cases are not a list");
                            return null;
                        }
                        if (!(b140VarP11 instanceof cu30)) {
                            k530.l("Malformed SWITCH statement, case statements are not a list");
                            return null;
                        }
                        cu30 cu30Var = (cu30) b140VarP10;
                        cu30 cu30Var2 = (cu30) b140VarP11;
                        boolean z = false;
                        while (i < cu30Var.q()) {
                            if (z || b140VarP9.equals(g620Var6.p(gi40Var, cu30Var.n(i)))) {
                                b140 b140VarP12 = g620Var6.p(gi40Var, cu30Var2.n(i));
                                if (b140VarP12 instanceof gx30) {
                                    if (!((gx30) b140VarP12).c.equals("break")) {
                                        return b140VarP12;
                                    }
                                    return b140.p1;
                                }
                                z = true;
                            }
                            i++;
                        }
                        if (cu30Var.q() + 1 == cu30Var2.q()) {
                            b140 b140VarP13 = g620Var6.p(gi40Var, cu30Var2.n(cu30Var.q()));
                            if (b140VarP13 instanceof gx30) {
                                String str5 = ((gx30) b140VarP13).c;
                                if (str5.equals("return") || str5.equals("continue")) {
                                    return b140VarP13;
                                }
                            }
                        }
                        return b140.p1;
                    case 13:
                        y450.h(an40.TERNARY, 3, arrayList);
                        b140 b140Var6 = (b140) arrayList.get(0);
                        g620 g620Var7 = (g620) gi40Var.d;
                        g620 g620Var8 = (g620) gi40Var.d;
                        return g620Var7.p(gi40Var, b140Var6).k().booleanValue() ? g620Var8.p(gi40Var, (b140) arrayList.get(1)) : g620Var8.p(gi40Var, (b140) arrayList.get(2));
                    default:
                        y440Var.c(str3);
                        throw null;
                }
                return ow30Var3;
            case 3:
                int i2 = tf40.a[y450.d(str3).ordinal()];
                if (i2 == 1) {
                    y450.h(an40.AND, 2, arrayList);
                    P = ((g620) gi40Var.d).p(gi40Var, (b140) arrayList.get(0));
                    if (P.k().booleanValue()) {
                        P = ((g620) gi40Var.d).p(gi40Var, (b140) arrayList.get(1));
                    }
                } else {
                    if (i2 == 2) {
                        y450.h(an40.NOT, 1, arrayList);
                        ow30Var2 = new dv30(Boolean.valueOf(!((g620) gi40Var.d).p(gi40Var, (b140) arrayList.get(0)).k().booleanValue()));
                        return ow30Var2;
                    }
                    if (i2 != 3) {
                        y440Var.c(str3);
                        throw null;
                    }
                    y450.h(an40.OR, 2, arrayList);
                    P = ((g620) gi40Var.d).p(gi40Var, (b140) arrayList.get(0));
                    if (!P.k().booleanValue()) {
                        P = ((g620) gi40Var.d).p(gi40Var, (b140) arrayList.get(1));
                    }
                }
                return P;
            case 4:
                byte b = 9;
                switch (ug40.a[y450.d(str3).ordinal()]) {
                    case 1:
                        y450.h(an40.FOR_IN, 3, arrayList);
                        if (!(arrayList.get(0) instanceof j240)) {
                            k530.l("Variable name in FOR_IN must be a string");
                            return null;
                        }
                        String strD2 = ((b140) arrayList.get(0)).d();
                        b140 b140VarP14 = ((g620) gi40Var.d).p(gi40Var, (b140) arrayList.get(1));
                        b140 b140VarP15 = ((g620) gi40Var.d).p(gi40Var, (b140) arrayList.get(2));
                        Iterator itH = b140VarP14.h();
                        if (itH != null) {
                            while (itH.hasNext()) {
                                gi40Var.o(strD2, (b140) itH.next());
                                b140 b140VarF3 = gi40Var.f((cu30) b140VarP15);
                                if (b140VarF3 instanceof gx30) {
                                    gx30Var = (gx30) b140VarF3;
                                    String str6 = gx30Var.c;
                                    if ("break".equals(str6)) {
                                        P = b140.p1;
                                    } else if ("return".equals(str6)) {
                                        return gx30Var;
                                    }
                                }
                            }
                            P = b140.p1;
                        } else {
                            P = b140.p1;
                        }
                        return P;
                    case 2:
                        y450.h(an40.FOR_IN_CONST, 3, arrayList);
                        if (arrayList.get(0) instanceof j240) {
                            return y440.a(new ne20(gi40Var, ((b140) arrayList.get(0)).d(), b), ((g620) gi40Var.d).p(gi40Var, (b140) arrayList.get(1)).h(), ((g620) gi40Var.d).p(gi40Var, (b140) arrayList.get(2)));
                        }
                        k530.l("Variable name in FOR_IN_CONST must be a string");
                        return null;
                    case 3:
                        y450.h(an40.FOR_IN_LET, 3, arrayList);
                        if (!(arrayList.get(0) instanceof j240)) {
                            k530.l("Variable name in FOR_IN_LET must be a string");
                            return null;
                        }
                        String strD3 = ((b140) arrayList.get(0)).d();
                        b140 b140VarP16 = ((g620) gi40Var.d).p(gi40Var, (b140) arrayList.get(1));
                        b140 b140VarP17 = ((g620) gi40Var.d).p(gi40Var, (b140) arrayList.get(2));
                        Iterator itH2 = b140VarP16.h();
                        if (itH2 != null) {
                            while (itH2.hasNext()) {
                                b140 b140Var7 = (b140) itH2.next();
                                gi40 gi40VarJ = gi40Var.j();
                                gi40VarJ.o(strD3, b140Var7);
                                b140 b140VarF4 = gi40VarJ.f((cu30) b140VarP17);
                                if (b140VarF4 instanceof gx30) {
                                    gx30Var = (gx30) b140VarF4;
                                    String str7 = gx30Var.c;
                                    if ("break".equals(str7)) {
                                        P = b140.p1;
                                    } else if ("return".equals(str7)) {
                                        return gx30Var;
                                    }
                                }
                            }
                            P = b140.p1;
                        } else {
                            P = b140.p1;
                        }
                        return P;
                    case 4:
                        y450.h(an40.FOR_LET, 4, arrayList);
                        b140 b140Var8 = (b140) arrayList.get(0);
                        g620 g620Var9 = (g620) gi40Var.d;
                        g620 g620Var10 = (g620) gi40Var.d;
                        b140 b140VarP18 = g620Var9.p(gi40Var, b140Var8);
                        if (!(b140VarP18 instanceof cu30)) {
                            k530.l("Initializer variables in FOR_LET must be an ArrayList");
                            return null;
                        }
                        cu30 cu30Var3 = (cu30) b140VarP18;
                        b140 b140Var9 = (b140) arrayList.get(1);
                        b140 b140Var10 = (b140) arrayList.get(2);
                        b140 b140VarP19 = g620Var10.p(gi40Var, (b140) arrayList.get(3));
                        gi40 gi40VarJ2 = gi40Var.j();
                        for (int i3 = 0; i3 < cu30Var3.q(); i3++) {
                            String strD4 = cu30Var3.n(i3).d();
                            gi40VarJ2.z(strD4, gi40Var.e(strD4));
                        }
                        while (g620Var10.p(gi40Var, b140Var9).k().booleanValue()) {
                            b140 b140VarF5 = gi40Var.f((cu30) b140VarP19);
                            if (b140VarF5 instanceof gx30) {
                                gx30 gx30Var3 = (gx30) b140VarF5;
                                String str8 = gx30Var3.c;
                                if ("break".equals(str8)) {
                                    return b140.p1;
                                }
                                if ("return".equals(str8)) {
                                    return gx30Var3;
                                }
                            }
                            gi40 gi40VarJ3 = gi40Var.j();
                            for (int i4 = 0; i4 < cu30Var3.q(); i4++) {
                                String strD5 = cu30Var3.n(i4).d();
                                gi40VarJ3.z(strD5, gi40VarJ2.e(strD5));
                            }
                            gi40VarJ3.g(b140Var10);
                            gi40VarJ2 = gi40VarJ3;
                        }
                        return b140.p1;
                    case 5:
                        y450.h(an40.FOR_OF, 3, arrayList);
                        if (arrayList.get(0) instanceof j240) {
                            return y440.e(new g620((Object) gi40Var, (Object) ((b140) arrayList.get(0)).d(), (byte) 12), ((g620) gi40Var.d).p(gi40Var, (b140) arrayList.get(1)), ((g620) gi40Var.d).p(gi40Var, (b140) arrayList.get(2)));
                        }
                        k530.l("Variable name in FOR_OF must be a string");
                        return null;
                    case 6:
                        y450.h(an40.FOR_OF_CONST, 3, arrayList);
                        if (arrayList.get(0) instanceof j240) {
                            return y440.e(new ne20(gi40Var, ((b140) arrayList.get(0)).d(), b), ((g620) gi40Var.d).p(gi40Var, (b140) arrayList.get(1)), ((g620) gi40Var.d).p(gi40Var, (b140) arrayList.get(2)));
                        }
                        k530.l("Variable name in FOR_OF_CONST must be a string");
                        return null;
                    case 7:
                        y450.h(an40.FOR_OF_LET, 3, arrayList);
                        if (arrayList.get(0) instanceof j240) {
                            return y440.e(new m330(gi40Var, ((b140) arrayList.get(0)).d(), (byte) 8), ((g620) gi40Var.d).p(gi40Var, (b140) arrayList.get(1)), ((g620) gi40Var.d).p(gi40Var, (b140) arrayList.get(2)));
                        }
                        k530.l("Variable name in FOR_OF_LET must be a string");
                        return null;
                    case 8:
                        y450.h(an40.WHILE, 4, arrayList);
                        b140 b140Var11 = (b140) arrayList.get(0);
                        b140 b140Var12 = (b140) arrayList.get(1);
                        b140 b140Var13 = (b140) arrayList.get(2);
                        b140 b140Var14 = (b140) arrayList.get(3);
                        g620 g620Var11 = (g620) gi40Var.d;
                        g620 g620Var12 = (g620) gi40Var.d;
                        b140 b140VarP20 = g620Var11.p(gi40Var, b140Var14);
                        if (g620Var12.p(gi40Var, b140Var13).k().booleanValue()) {
                            b140 b140VarF6 = gi40Var.f((cu30) b140VarP20);
                            if (b140VarF6 instanceof gx30) {
                                gx30 gx30Var4 = (gx30) b140VarF6;
                                String str9 = gx30Var4.c;
                                if (!"break".equals(str9)) {
                                    if ("return".equals(str9)) {
                                        return gx30Var4;
                                    }
                                    while (g620Var12.p(gi40Var, b140Var11).k().booleanValue()) {
                                        b140VarF2 = gi40Var.f((cu30) b140VarP20);
                                        if (b140VarF2 instanceof gx30) {
                                            gx30Var2 = (gx30) b140VarF2;
                                            str = gx30Var2.c;
                                            if (!"break".equals(str)) {
                                                if ("return".equals(str)) {
                                                    return gx30Var2;
                                                }
                                            }
                                        }
                                        gi40Var.g(b140Var12);
                                    }
                                }
                            } else {
                                while (g620Var12.p(gi40Var, b140Var11).k().booleanValue()) {
                                    b140VarF2 = gi40Var.f((cu30) b140VarP20);
                                    if (b140VarF2 instanceof gx30) {
                                        gx30Var2 = (gx30) b140VarF2;
                                        str = gx30Var2.c;
                                        if (!"break".equals(str)) {
                                            if ("return".equals(str)) {
                                                return gx30Var2;
                                            }
                                        }
                                    }
                                    gi40Var.g(b140Var12);
                                }
                            }
                        } else {
                            while (g620Var12.p(gi40Var, b140Var11).k().booleanValue()) {
                                b140VarF2 = gi40Var.f((cu30) b140VarP20);
                                if (b140VarF2 instanceof gx30) {
                                    gx30Var2 = (gx30) b140VarF2;
                                    str = gx30Var2.c;
                                    if (!"break".equals(str)) {
                                        if ("return".equals(str)) {
                                            return gx30Var2;
                                        }
                                    }
                                }
                                gi40Var.g(b140Var12);
                            }
                        }
                        return b140.p1;
                    default:
                        y440Var.c(str3);
                        throw null;
                }
            case 5:
                switch (nk40.a[y450.d(str3).ordinal()]) {
                    case 1:
                        y450.h(an40.ADD, 2, arrayList);
                        b140 b140VarP21 = ((g620) gi40Var.d).p(gi40Var, (b140) arrayList.get(0));
                        b140 b140VarP22 = ((g620) gi40Var.d).p(gi40Var, (b140) arrayList.get(1));
                        ow30Var = ((b140VarP21 instanceof xx30) || (b140VarP21 instanceof j240) || (b140VarP22 instanceof xx30) || (b140VarP22 instanceof j240)) ? new j240(d6e.m(b140VarP21.d(), b140VarP22.d())) : new ow30(Double.valueOf(b140VarP22.c().doubleValue() + b140VarP21.c().doubleValue()));
                        return ow30Var;
                    case 2:
                        y450.h(an40.DIVIDE, 2, arrayList);
                        ow30Var = new ow30(Double.valueOf(((g620) gi40Var.d).p(gi40Var, (b140) arrayList.get(0)).c().doubleValue() / ((g620) gi40Var.d).p(gi40Var, (b140) arrayList.get(1)).c().doubleValue()));
                        return ow30Var;
                    case 3:
                        y450.h(an40.MODULUS, 2, arrayList);
                        ow30Var = new ow30(Double.valueOf(((g620) gi40Var.d).p(gi40Var, (b140) arrayList.get(0)).c().doubleValue() % ((g620) gi40Var.d).p(gi40Var, (b140) arrayList.get(1)).c().doubleValue()));
                        return ow30Var;
                    case 4:
                        y450.h(an40.MULTIPLY, 2, arrayList);
                        ow30Var = new ow30(Double.valueOf(((g620) gi40Var.d).p(gi40Var, (b140) arrayList.get(0)).c().doubleValue() * ((g620) gi40Var.d).p(gi40Var, (b140) arrayList.get(1)).c().doubleValue()));
                        return ow30Var;
                    case 5:
                        y450.h(an40.NEGATE, 1, arrayList);
                        ow30Var2 = new ow30(Double.valueOf(((g620) gi40Var.d).p(gi40Var, (b140) arrayList.get(0)).c().doubleValue() * (-1.0d)));
                        return ow30Var2;
                    case 6:
                    case 7:
                        y450.e(2, str3, arrayList);
                        P = ((g620) gi40Var.d).p(gi40Var, (b140) arrayList.get(0));
                        gi40Var.g((b140) arrayList.get(1));
                        return P;
                    case 8:
                    case 9:
                        y450.e(1, str3, arrayList);
                        P = ((g620) gi40Var.d).p(gi40Var, (b140) arrayList.get(0));
                        return P;
                    case 10:
                        y450.h(an40.SUBTRACT, 2, arrayList);
                        ow30Var3 = new ow30(Double.valueOf(((g620) gi40Var.d).p(gi40Var, (b140) arrayList.get(0)).c().doubleValue() + (((g620) gi40Var.d).p(gi40Var, (b140) arrayList.get(1)).c().doubleValue() * (-1.0d))));
                        return ow30Var3;
                    default:
                        y440Var.c(str3);
                        throw null;
                }
            case 6:
                if (str3 == null || str3.isEmpty() || !gi40Var.v(str3)) {
                    k530.l(rr4.l("Command not found: ", str3));
                    return null;
                }
                b140 b140VarE = gi40Var.e(str3);
                if (b140VarE instanceof sy30) {
                    return ((sy30) b140VarE).a(gi40Var, arrayList);
                }
                k530.l(d6e.B("Function ", str3, " is not defined"));
                return null;
            default:
                switch (cl40.a[y450.d(str3).ordinal()]) {
                    case 1:
                        y450.h(an40.ASSIGN, 2, arrayList);
                        b140 b140VarP23 = ((g620) gi40Var.d).p(gi40Var, (b140) arrayList.get(0));
                        if (!(b140VarP23 instanceof j240)) {
                            k530.l(rr4.l("Expected string for assign var. got ", b140VarP23.getClass().getCanonicalName()));
                            return null;
                        }
                        String str10 = ((j240) b140VarP23).b;
                        if (!gi40Var.v(str10)) {
                            k530.l(rr4.l("Attempting to assign undefined value ", str10));
                            return null;
                        }
                        b140 b140VarP24 = ((g620) gi40Var.d).p(gi40Var, (b140) arrayList.get(1));
                        gi40Var.z(str10, b140VarP24);
                        return b140VarP24;
                    case 2:
                        y450.l(an40.CONST, 2, arrayList);
                        if (arrayList.size() % 2 != 0) {
                            k530.l(fbu.f(arrayList.size(), "CONST requires an even number of arguments, found "));
                            return null;
                        }
                        while (i < arrayList.size() - 1) {
                            b140 b140VarP25 = ((g620) gi40Var.d).p(gi40Var, (b140) arrayList.get(i));
                            if (!(b140VarP25 instanceof j240)) {
                                k530.l(rr4.l("Expected string for const name. got ", b140VarP25.getClass().getCanonicalName()));
                                return null;
                            }
                            String str11 = ((j240) b140VarP25).b;
                            gi40Var.o(str11, ((g620) gi40Var.d).p(gi40Var, (b140) arrayList.get(i + 1)));
                            ((HashMap) gi40Var.f).put(str11, Boolean.TRUE);
                            i += 2;
                        }
                        return b140.p1;
                    case 3:
                        if (arrayList.isEmpty()) {
                            return new cu30();
                        }
                        P = new cu30();
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            b140 b140VarP26 = ((g620) gi40Var.d).p(gi40Var, (b140) it.next());
                            if (b140VarP26 instanceof gx30) {
                                k530.f("Failed to evaluate array element");
                                return null;
                            }
                            P.v(i, b140VarP26);
                            i++;
                        }
                        return P;
                    case 4:
                        if (arrayList.isEmpty()) {
                            return new p040();
                        }
                        if (arrayList.size() % 2 != 0) {
                            k530.l(fbu.f(arrayList.size(), "CREATE_OBJECT requires an even number of arguments, found "));
                            return null;
                        }
                        P = new p040();
                        while (i < arrayList.size() - 1) {
                            b140 b140VarP27 = ((g620) gi40Var.d).p(gi40Var, (b140) arrayList.get(i));
                            b140 b140VarP28 = ((g620) gi40Var.d).p(gi40Var, (b140) arrayList.get(i + 1));
                            if ((b140VarP27 instanceof gx30) || (b140VarP28 instanceof gx30)) {
                                k530.f("Failed to evaluate map entry");
                                return null;
                            }
                            P.u(b140VarP27.d(), b140VarP28);
                            i += 2;
                        }
                        return P;
                    case 5:
                        y450.l(an40.EXPRESSION_LIST, 1, arrayList);
                        P = b140.p1;
                        while (i < arrayList.size()) {
                            b140 b140VarP29 = ((g620) gi40Var.d).p(gi40Var, (b140) arrayList.get(i));
                            if (b140VarP29 instanceof gx30) {
                                k530.f("ControlValue cannot be in an expression list");
                                return null;
                            }
                            i++;
                            P = b140VarP29;
                        }
                        return P;
                    case 6:
                        y450.h(an40.GET, 1, arrayList);
                        b140 b140VarP30 = ((g620) gi40Var.d).p(gi40Var, (b140) arrayList.get(0));
                        if (b140VarP30 instanceof j240) {
                            return gi40Var.e(((j240) b140VarP30).b);
                        }
                        k530.l(rr4.l("Expected string for get var. got ", b140VarP30.getClass().getCanonicalName()));
                        return null;
                    case 7:
                    case 8:
                        y450.h(an40.GET_PROPERTY, 2, arrayList);
                        b140 b140VarP31 = ((g620) gi40Var.d).p(gi40Var, (b140) arrayList.get(0));
                        b140 b140VarP32 = ((g620) gi40Var.d).p(gi40Var, (b140) arrayList.get(1));
                        if ((b140VarP31 instanceof cu30) && y450.m(b140VarP32)) {
                            return ((cu30) b140VarP31).n(b140VarP32.c().intValue());
                        }
                        if (b140VarP31 instanceof xx30) {
                            return ((xx30) b140VarP31).l(b140VarP32.d());
                        }
                        if (b140VarP31 instanceof j240) {
                            if ("length".equals(b140VarP32.d())) {
                                return new ow30(Double.valueOf(((j240) b140VarP31).b.length()));
                            }
                            if (y450.m(b140VarP32)) {
                                double dDoubleValue = b140VarP32.c().doubleValue();
                                String str12 = ((j240) b140VarP31).b;
                                if (dDoubleValue < str12.length()) {
                                    return new j240(String.valueOf(str12.charAt(b140VarP32.c().intValue())));
                                }
                            }
                        }
                        return b140.p1;
                    case 9:
                        y450.h(an40.NULL, 0, arrayList);
                        return b140.q1;
                    case 10:
                        y450.h(an40.SET_PROPERTY, 3, arrayList);
                        b140 b140Var15 = (b140) arrayList.get(0);
                        g620 g620Var13 = (g620) gi40Var.d;
                        g620 g620Var14 = (g620) gi40Var.d;
                        b140 b140VarP33 = g620Var13.p(gi40Var, b140Var15);
                        b140 b140VarP34 = g620Var14.p(gi40Var, (b140) arrayList.get(1));
                        ow30Var2 = g620Var14.p(gi40Var, (b140) arrayList.get(2));
                        if (b140VarP33 == b140.p1 || b140VarP33 == b140.q1) {
                            k530.f(u.j("Can't set property ", b140VarP34.d(), " of ", b140VarP33.d()));
                            return null;
                        }
                        if ((b140VarP33 instanceof cu30) && (b140VarP34 instanceof ow30)) {
                            ((cu30) b140VarP33).v(((ow30) b140VarP34).b.intValue(), ow30Var2);
                        } else if (b140VarP33 instanceof xx30) {
                            ((xx30) b140VarP33).u(b140VarP34.d(), ow30Var2);
                        }
                        return ow30Var2;
                    case 11:
                        y450.h(an40.TYPEOF, 1, arrayList);
                        b140 b140VarP35 = ((g620) gi40Var.d).p(gi40Var, (b140) arrayList.get(0));
                        if (b140VarP35 instanceof g540) {
                            str2 = "undefined";
                        } else if (b140VarP35 instanceof dv30) {
                            str2 = "boolean";
                        } else if (b140VarP35 instanceof ow30) {
                            str2 = "number";
                        } else if (b140VarP35 instanceof j240) {
                            str2 = "string";
                        } else if (b140VarP35 instanceof t140) {
                            str2 = "function";
                        } else {
                            if ((b140VarP35 instanceof c340) || (b140VarP35 instanceof gx30)) {
                                i1f.o("Unsupported value type %s in typeof", new Object[]{b140VarP35});
                                return null;
                            }
                            str2 = "object";
                        }
                        return new j240(str2);
                    case 12:
                        y450.h(an40.UNDEFINED, 0, arrayList);
                        return b140.p1;
                    case 13:
                        y450.l(an40.VAR, 1, arrayList);
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            b140 b140VarP36 = ((g620) gi40Var.d).p(gi40Var, (b140) it2.next());
                            if (!(b140VarP36 instanceof j240)) {
                                k530.l(rr4.l("Expected string for var name. got ", b140VarP36.getClass().getCanonicalName()));
                                return null;
                            }
                            gi40Var.o(((j240) b140VarP36).b, b140.p1);
                        }
                        return b140.p1;
                    default:
                        y440Var.c(str3);
                        throw null;
                }
        }
    }

    public void q(long j, rd50 rd50Var) {
        if (rd50Var.n() < 9) {
            return;
        }
        int iO = rd50Var.o();
        int iO2 = rd50Var.o();
        int iT = rd50Var.t();
        if (iO == 434 && iO2 == 1195456820 && iT == 3) {
            q2j.a0(j, rd50Var, (xs30[]) this.d);
        }
    }

    public void r(y440 y440Var) {
        Iterator it = y440Var.a.iterator();
        while (it.hasNext()) {
            ((HashMap) this.c).put(((an40) it.next()).toString(), y440Var);
        }
    }

    @Override // defpackage.c660
    public void s(Throwable th) {
        switch (this.b) {
            case 20:
            case 21:
                break;
            default:
                ((wr50) ((sb60) this.d).h).c.R1(new ne20((qr50) this.c, th, (byte) 23));
                break;
        }
    }

    @Override // defpackage.zsk
    public void t(uc50 uc50Var) {
        zi40 zi40Var = (zi40) this.c;
        try {
            String canonicalName = ((lj40) this.d).b.getClass().getCanonicalName();
            int i = uc50Var.c;
            String str = (String) uc50Var.d;
            zvz.R(canonicalName + "failed to load mediation ad: ErrorCode = " + i + ". ErrorMessage = " + str + ". ErrorDomain = " + ((String) uc50Var.e));
            zi40Var.E0(uc50Var.o());
            zi40Var.B0(i, str);
            zi40Var.y(i);
        } catch (RemoteException e) {
            zvz.U("", e);
        }
    }

    public void u(lb60 lb60Var) throws GeneralSecurityException {
        HashMap map = (HashMap) this.c;
        if (lb60Var == null) {
            k530.j("primitive constructor must be non-null");
            return;
        }
        nb60 nb60Var = new nb60(lb60Var.a, lb60Var.b);
        if (!map.containsKey(nb60Var)) {
            map.put(nb60Var, lb60Var);
            return;
        }
        lb60 lb60Var2 = (lb60) map.get(nb60Var);
        if (!lb60Var2.equals(lb60Var) || lb60Var != lb60Var2) {
            throw new GeneralSecurityException("Attempt to register non-equal PrimitiveConstructor object for already existing object of type: ".concat(nb60Var.toString()));
        }
    }

    public synchronized lpi x(ne20 ne20Var, ko50 ko50Var, l050 l050Var) {
        zzbud zzbudVar;
        this.d = l050Var;
        if (l050Var == null || (zzbudVar = (zzbud) ne20Var.c) == null) {
            return ((w030) this.c).v(ne20Var, ko50Var, l050Var);
        }
        nz40 nz40VarG = l050Var.g();
        return nz40VarG.a(nz40VarG.c(ha50.e(zzbudVar)));
    }

    @Override // defpackage.d550
    public void y(boolean z, Context context, d150 d150Var) {
        ih50 ih50Var = (ih50) this.c;
        sp40 sp40Var = (sp40) this.d;
        try {
            r760 r760Var = g470.A.b;
            r760.c(context, (AdOverlayInfoParcel) sp40Var.b.get(), true, (pa50) ih50Var.f);
        } catch (Exception unused) {
        }
    }

    public List z() {
        return (List) this.c;
    }

    private final void v(Throwable th) {
    }

    private final void w(Throwable th) {
    }

    @Override // defpackage.hh30
    public Object a() {
        return new fh30((Context) ((vwh) this.c).c, (hm30) ((eh30) this.d).a(), new ypu((byte) 10));
    }

    @Override // defpackage.wx50
    /* JADX INFO: renamed from: b */
    public uy50 mo406b() {
        return new s360((Context) this.c, new e860(null, 8000, 8000, false, (n4g) ((qvy) this.d).c));
    }

    public g620(vwh vwhVar, eh30 eh30Var, sju sjuVar) {
        this.b = (byte) 3;
        this.c = vwhVar;
        this.d = eh30Var;
    }

    public /* synthetic */ g620(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    public /* synthetic */ g620(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }

    public /* synthetic */ g620(Object obj, Object obj2, boolean z, byte b) {
        this.b = b;
        this.d = obj;
        this.c = obj2;
    }

    public g620(byte b) {
        this.b = b;
        switch (b) {
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                qvy qvyVar = new qvy((byte) 28);
                this.c = qvyVar;
                this.d = new w030((Object) qvyVar, (byte) 20);
                break;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
            default:
                this.c = new rd50();
                this.d = new iy30();
                break;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                this.c = new HashMap();
                this.d = new HashMap();
                break;
        }
    }

    public g620(Context context) {
        this.b = (byte) 27;
        qvy qvyVar = new qvy((byte) 29);
        this.c = context.getApplicationContext();
        this.d = qvyVar;
    }

    public g620(List list) {
        this.b = (byte) 8;
        this.c = list;
        this.d = new xs30[list.size()];
    }

    public g620(av40 av40Var, Context context, String str) {
        this.b = (byte) 15;
        tl60 tl60VarA = tl60.a(context);
        rl60 rl60Var = av40Var.E0;
        byte b = 1;
        mo50 mo50Var = new mo50(tl60VarA, rl60Var, av40Var.F0, b);
        rl60 rl60VarB = rl60.b(new bn50(rl60Var, (byte) 2));
        rl60 rl60VarB2 = rl60.b(sm30.h);
        rl60 rl60VarB3 = rl60.b(new zw40(tl60VarA, av40Var.c, av40Var.A, mo50Var, rl60VarB, rl60VarB2));
        this.c = rl60.b(new kd40(rl60VarB3, rl60VarB, rl60VarB2, b));
        this.d = rl60.b(new o650(tl60.b(str), rl60VarB3, tl60VarA, rl60VarB, rl60VarB2, av40Var.j, av40Var.C, av40Var.x));
    }

    public /* synthetic */ g620(ob60 ob60Var) {
        this.b = (byte) 28;
        this.c = new HashMap(ob60Var.a);
        this.d = new HashMap(ob60Var.b);
    }

    public /* synthetic */ g620(byte b, boolean z) {
        this.b = b;
    }
}
