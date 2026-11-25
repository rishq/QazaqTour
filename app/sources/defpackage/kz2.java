package defpackage;

import android.util.Base64OutputStream;
import android.util.JsonWriter;
import ch.qos.logback.core.CoreConstants;
import com.alltrails.alltrails.apiclient.IsUnauthorizedAlltrailsRequestUseCase;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class kz2 implements vxg, yqw, c660, bs60 {
    public static final uc50[] e = new uc50[0];
    public static final int[] f = {2, 5, 11, 17, 23, 29, 31, 37, 41, 43, 47, 53, 59, 61, 67, 71, 73, 79, 83, 89, 97, 101, 103, 107, 109, 113, ModuleDescriptor.MODULE_VERSION, 131, 137, 139, 149, 151, 157, 163, 167, 173, 179, 181, 191, 193, 197, 199, 211, 223, 227, 229, 233, 239, 241, 251, 257, 263, 269, 271, 277, 281, 283, 293, 307, 311, 313, 317, 331, 337, 347, 349, 353, 359, 367, 373, 379, 383, 389, 397, IsUnauthorizedAlltrailsRequestUseCase.UnauthorizedResponseCode, 409, 419, 421, 431, 433, 439, 443, 449, 457, 461, 463, 467, 479, 487, 491, 499, 503, 509, 521, 523, 541, 547, 557, 563, 569, 571, 577, 587, 593, 599, 601, 607, 613, 617, 619, 631, 641, 643, 647, 653, 659, 661, 673, 677, 683, 691, 701, 709, 719, 727, 733, 739, 743, 751, 757, 761, 769, 773, 787, 797, 809, 811, 821, 823, 827, 829, 839, 853, 857, 859, 863, 877, 881, 883, 887, 907, 911, 919, 929, 937, 941, 947, 953, 967, 971, 977, 983, 991, 997, 1009, 2053, 3079, 4057, 7103, 10949, 16069, 32609, 65867, 104729};
    public final /* synthetic */ byte b;
    public int c;
    public Object d;

    public kz2(byte b) {
        this.b = b;
        switch (b) {
            case 9:
                this.d = new lop(8);
                break;
            case 10:
                this.d = ai4.e.H(128);
                break;
            case 11:
            default:
                l();
                break;
            case 12:
                this.d = new ConcurrentLinkedQueue();
                break;
            case 13:
                this.d = new rd50(8);
                break;
        }
    }

    public void a(int i, int i2) {
        int i3 = i2 + i;
        char[] cArr = (char[]) this.d;
        if (cArr.length <= i3) {
            int i4 = i * 2;
            if (i3 < i4) {
                i3 = i4;
            }
            this.d = Arrays.copyOf(cArr, i3);
        }
    }

    public int b() {
        return this.c;
    }

    @Override // defpackage.c660
    public void c(Object obj) {
        String str = (String) obj;
        int i = this.c;
        hq50 hq50Var = (hq50) this.d;
        fp50 fp50Var = hq50Var.a;
        if (!fp50Var.i0) {
            hq50Var.c.a(str, fp50Var.x0, hq50Var.e);
            return;
        }
        gt50 gt50Var = hq50Var.d;
        String str2 = hq50Var.b.b;
        gt50Var.getClass();
        g470.A.getClass();
        w040 w040Var = new w040(System.currentTimeMillis(), str2, str, i);
        cf50 cf50Var = gt50Var.a;
        cf50Var.getClass();
        cf50Var.b(new f000((Object) cf50Var, (Object) w040Var, (byte) 21));
    }

    @Override // defpackage.vxg
    public void d(char c) {
        a(this.c, 1);
        char[] cArr = (char[]) this.d;
        int i = this.c;
        this.c = i + 1;
        cArr[i] = c;
    }

    @Override // defpackage.vxg
    public void e(String str) {
        byte b;
        str.getClass();
        a(this.c, str.length() + 2);
        char[] cArr = (char[]) this.d;
        int i = this.c;
        int i2 = i + 1;
        cArr[i] = '\"';
        int length = str.length();
        str.getChars(0, length, cArr, i2);
        int i3 = length + i2;
        int i4 = i2;
        while (i4 < i3) {
            char c = cArr[i4];
            String[] strArr = fdx.a;
            if (c <= 31 || c == '\"' || c == '\\') {
                int length2 = str.length();
                for (int i5 = i4 - i2; i5 < length2; i5++) {
                    a(i4, 2);
                    char cCharAt = str.charAt(i5);
                    byte[] bArr = fdx.b;
                    if (cCharAt >= bArr.length || (b = bArr[cCharAt]) == 0) {
                        int i6 = i4 + 1;
                        ((char[]) this.d)[i4] = cCharAt;
                        i4 = i6;
                    } else if (b == 1) {
                        String str2 = fdx.a[cCharAt];
                        str2.getClass();
                        a(i4, str2.length());
                        str2.getChars(0, str2.length(), (char[]) this.d, i4);
                        int length3 = str2.length() + i4;
                        this.c = length3;
                        i4 = length3;
                    } else {
                        char[] cArr2 = (char[]) this.d;
                        cArr2[i4] = CoreConstants.ESCAPE_CHAR;
                        cArr2[i4 + 1] = (char) b;
                        i4 += 2;
                        this.c = i4;
                    }
                }
                a(i4, 1);
                ((char[]) this.d)[i4] = '\"';
                this.c = i4 + 1;
                return;
            }
            i4++;
        }
        cArr[i3] = '\"';
        this.c = i3 + 1;
    }

    @Override // defpackage.vxg
    public void f(String str) {
        str.getClass();
        int length = str.length();
        if (length == 0) {
            return;
        }
        a(this.c, length);
        str.getChars(0, str.length(), (char[]) this.d, this.c);
        this.c += length;
    }

    public vmh g() {
        return (vmh) this.d;
    }

    @Override // defpackage.bs60
    public void h(JsonWriter jsonWriter) throws IOException {
        int i = this.c;
        Map map = (Map) this.d;
        jsonWriter.name("params").beginObject();
        jsonWriter.name("firstline").beginObject();
        jsonWriter.name("code").value(i);
        jsonWriter.endObject();
        mt60.e(jsonWriter, map);
        jsonWriter.endObject();
    }

    public boolean i() {
        return ((yt9) this.d) != null;
    }

    public long j(ym8 ym8Var) {
        lop lopVar = (lop) this.d;
        int i = 0;
        ym8Var.g(lopVar.a, 0, 1, false);
        int i2 = lopVar.a[0] & 255;
        if (i2 == 0) {
            return Long.MIN_VALUE;
        }
        int i3 = 128;
        int i4 = 0;
        while ((i2 & i3) == 0) {
            i3 >>= 1;
            i4++;
        }
        int i5 = i2 & (~i3);
        ym8Var.g(lopVar.a, 1, i4, false);
        while (i < i4) {
            i++;
            i5 = (lopVar.a[i] & 255) + (i5 << 8);
        }
        this.c = i4 + 1 + this.c;
        return i5;
    }

    public void k() {
        ai4.e.E((char[]) this.d);
    }

    public void l() {
        this.c = 255;
        this.d = null;
    }

    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v4 */
    public String m(ArrayList arrayList) {
        StringBuilder sb = new StringBuilder();
        int size = arrayList.size();
        ?? r3 = 0;
        for (int i = 0; i < size; i++) {
            sb.append(((String) arrayList.get(i)).toLowerCase(Locale.US));
            sb.append('\n');
        }
        String[] strArrSplit = sb.toString().split("\n");
        if (strArrSplit.length == 0) {
            return "";
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(4096);
        Base64OutputStream base64OutputStream = new Base64OutputStream(byteArrayOutputStream, 10);
        PriorityQueue priorityQueue = new PriorityQueue(this.c, new yj30((byte) 11));
        int i2 = 0;
        while (i2 < strArrSplit.length) {
            String[] strArrG0 = egj.g0(strArrSplit[i2], r3);
            if (strArrG0.length != 0) {
                int i3 = this.c;
                int length = strArrG0.length;
                if (length < 6) {
                    pgj.Y(i3, pgj.Z(strArrG0, length), pgj.X(strArrG0, r3, length), length, priorityQueue);
                } else {
                    long jZ = pgj.Z(strArrG0, 6);
                    pgj.Y(i3, jZ, pgj.X(strArrG0, r3, 6), 6, priorityQueue);
                    int i4 = 1;
                    while (true) {
                        int length2 = strArrG0.length;
                        if (i4 < length2 - 5) {
                            int iF0 = egj.f0(strArrG0[i4 - 1]);
                            int iF1 = egj.f0(strArrG0[i4 + 5]);
                            int i5 = i4;
                            String[] strArr = strArrSplit;
                            String strX = pgj.X(strArrG0, i5, 6);
                            jZ = (((((long) iF1) + 2147483647L) % 1073807359) + (((((jZ + 1073807359) - ((((((long) iF0) + 2147483647L) % 1073807359) * pgj.W(5, 16785407L)) % 1073807359)) % 1073807359) * 16785407) % 1073807359)) % 1073807359;
                            pgj.Y(i3, jZ, strX, length2, priorityQueue);
                            i4 = i5 + 1;
                            strArrSplit = strArr;
                            byteArrayOutputStream = byteArrayOutputStream;
                        }
                    }
                }
            }
            i2++;
            strArrSplit = strArrSplit;
            byteArrayOutputStream = byteArrayOutputStream;
            r3 = 0;
        }
        ByteArrayOutputStream byteArrayOutputStream2 = byteArrayOutputStream;
        Iterator it = priorityQueue.iterator();
        while (it.hasNext()) {
            try {
                base64OutputStream.write(((f640) this.d).g(((g640) it.next()).b));
            } catch (IOException e2) {
                zvz.U("Error while writing hash to byteStream", e2);
            }
        }
        try {
            base64OutputStream.close();
        } catch (IOException e3) {
            zvz.U("HashManager: Unable to convert to Base64.", e3);
        }
        try {
            byteArrayOutputStream2.close();
            return byteArrayOutputStream2.toString();
        } catch (IOException e4) {
            zvz.U("HashManager: Unable to convert to Base64.", e4);
            return "";
        }
    }

    public long n(tr30 tr30Var) {
        int i;
        rd50 rd50Var = (rd50) this.d;
        int i2 = 0;
        tr30Var.B(rd50Var.a, 0, 1, false);
        int i3 = rd50Var.a[0] & 255;
        if (i3 == 0) {
            return Long.MIN_VALUE;
        }
        int i4 = 128;
        int i5 = 0;
        while (true) {
            i = i5 + 1;
            if ((i3 & i4) != 0) {
                break;
            }
            i4 >>= 1;
            i5 = i;
        }
        int i6 = i3 & (~i4);
        tr30Var.B(rd50Var.a, 1, i5, false);
        while (i2 < i5) {
            i2++;
            i6 = (rd50Var.a[i2] & 255) + (i6 << 8);
        }
        this.c += i;
        return i6;
    }

    @Override // defpackage.c660
    public void s(Throwable th) {
        g470.A.g.h("BufferingUrlPinger.attributionReportingManager", th);
    }

    public String toString() {
        switch (this.b) {
            case 10:
                return new String((char[]) this.d, 0, this.c);
            case 11:
                lfg lfgVar = (lfg) this.d;
                int i = lfgVar.c;
                ArrayList arrayList = new ArrayList(i);
                for (int i2 = 0; i2 < i; i2++) {
                    arrayList.add(va20.b0(lfgVar.a(i2)));
                }
                return "UnsupportedBrands{major=" + va20.b0(this.c) + ", compatible=" + arrayList + "}";
            case 12:
                return CollectionsKt.b0(CollectionsKt.B0((ConcurrentLinkedQueue) this.d, new yj30((byte) 2)), "\n", null, null, null, 62);
            default:
                return super.toString();
        }
    }

    @Override // defpackage.vxg
    public void writeLong(long j) {
        f(String.valueOf(j));
    }

    public /* synthetic */ kz2(int i, Object obj, byte b) {
        this.b = b;
        this.c = i;
        this.d = obj;
    }

    public /* synthetic */ kz2(Object obj, int i, byte b) {
        this.b = b;
        this.d = obj;
        this.c = i;
    }

    public kz2(int i) {
        this.b = (byte) 14;
        this.d = new f640((byte) 1);
        this.c = i;
    }

    public kz2(int i, int[] iArr) {
        this.b = (byte) 11;
        this.c = i;
        lfg lfgVar = lfg.d;
        if (iArr != null && iArr.length != 0) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
            lfgVar = new lfg(iArrCopyOf.length, iArrCopyOf);
        }
        this.d = lfgVar;
    }
}
