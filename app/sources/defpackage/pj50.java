package defpackage;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class pj50 implements s340 {
    public final String a;
    public final byte[] b;
    public final int c;
    public final int d;

    /* JADX WARN: Code duplicated, block: B:16:0x0030  */
    /* JADX WARN: Code duplicated, block: B:18:0x0034  */
    /* JADX WARN: Code duplicated, block: B:20:0x0039  */
    /* JADX WARN: Code duplicated, block: B:21:0x003b  */
    /* JADX WARN: Code duplicated, block: B:22:0x003c A[PHI: r8
  0x003c: PHI (r8v13 int) = (r8v0 int), (r8v16 int) binds: [B:17:0x0032, B:21:0x003b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public pj50(String str, byte[] bArr, int i, int i2) {
        byte b;
        boolean z = true;
        switch (str.hashCode()) {
            case -1949883051:
                if (str.equals("com.android.capture.fps")) {
                    if (i2 != 23) {
                        z = false;
                    } else if (bArr.length == 4) {
                        i2 = 23;
                    } else {
                        i2 = 23;
                        z = false;
                    }
                    i150.d(z);
                }
                break;
            case -269399509:
                if (str.equals("auxiliary.tracks.interleaved")) {
                    if (i2 != 75) {
                        z = false;
                    } else if (bArr.length == 1 && ((b = bArr[0]) == 0 || b == 1)) {
                        i2 = 75;
                    } else {
                        i2 = 75;
                        z = false;
                    }
                    i150.d(z);
                }
                break;
            case 1011693540:
                if (str.equals("auxiliary.tracks.length")) {
                    if (i2 != 78) {
                        z = false;
                    } else if (bArr.length == 8) {
                        i2 = 78;
                    } else {
                        i2 = 78;
                        z = false;
                    }
                    i150.d(z);
                }
                break;
            case 1098277265:
                if (str.equals("auxiliary.tracks.offset")) {
                    if (i2 != 78) {
                        z = false;
                    } else if (bArr.length == 8) {
                        i2 = 78;
                    } else {
                        i2 = 78;
                        z = false;
                    }
                    i150.d(z);
                }
                break;
            case 2002123038:
                if (str.equals("auxiliary.tracks.map")) {
                    i150.d(i2 == 0);
                }
                break;
        }
        this.a = str;
        this.b = bArr;
        this.c = i;
        this.d = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || pj50.class != obj.getClass()) {
            return false;
        }
        pj50 pj50Var = (pj50) obj;
        return this.a.equals(pj50Var.a) && Arrays.equals(this.b, pj50Var.b) && this.c == pj50Var.c && this.d == pj50Var.d;
    }

    public final int hashCode() {
        return ((((Arrays.hashCode(this.b) + ((this.a.hashCode() + 527) * 31)) * 31) + this.c) * 31) + this.d;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0099  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a5 A[LOOP:0: B:30:0x00a2->B:32:0x00a5, LOOP_END] */
    public final String toString() {
        String string;
        StringBuilder sb;
        String str = this.a;
        int i = 0;
        byte[] bArr = this.b;
        int i2 = this.d;
        if (i2 != 0) {
            if (i2 == 1) {
                int i3 = vi50.a;
                string = new String(bArr, StandardCharsets.UTF_8);
            } else if (i2 == 23) {
                string = String.valueOf(Float.intBitsToFloat(dz40.c(bArr)));
            } else if (i2 == 67) {
                string = String.valueOf(dz40.c(bArr));
            } else if (i2 == 75) {
                string = String.valueOf(bArr[0] & 255);
            } else if (i2 != 78) {
                int i4 = vi50.a;
                int length = bArr.length;
                sb = new StringBuilder(length + length);
                while (i < bArr.length) {
                    sb.append(Character.forDigit((bArr[i] >> 4) & 15, 16));
                    sb.append(Character.forDigit(bArr[i] & 15, 16));
                    i++;
                }
                string = sb.toString();
            } else {
                string = String.valueOf(new rd50(bArr).C());
            }
        } else if (!str.equals("auxiliary.tracks.map")) {
            int i5 = vi50.a;
            int length2 = bArr.length;
            sb = new StringBuilder(length2 + length2);
            while (i < bArr.length) {
                sb.append(Character.forDigit((bArr[i] >> 4) & 15, 16));
                sb.append(Character.forDigit(bArr[i] & 15, 16));
                i++;
            }
            string = sb.toString();
        } else {
            if (!str.equals("auxiliary.tracks.map")) {
                k530.f("Metadata is not an auxiliary tracks map");
                return null;
            }
            byte b = bArr[1];
            ArrayList arrayList = new ArrayList();
            while (i < b) {
                arrayList.add(Integer.valueOf(bArr[i + 2]));
                i++;
            }
            StringBuilder sbN = coi.n("track types = ");
            lz50.c(sbN, arrayList.iterator(), ",");
            string = sbN.toString();
        }
        return u.j("mdta: key=", str, ", value=", string);
    }

    @Override // defpackage.s340
    public final /* synthetic */ void a(p18 p18Var) {
    }
}
