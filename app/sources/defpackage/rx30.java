package defpackage;

import android.text.TextUtils;
import io.ktor.http.ContentType;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class rx30 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;

    public rx30(int i, int i2, int i3, int i4, int i5) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static rx30 a(String str) {
        i150.d(str.startsWith("Format:"));
        String[] strArrSplit = TextUtils.split(str.substring(7), ",");
        int i = 0;
        int i2 = -1;
        int i3 = -1;
        int i4 = -1;
        int i5 = -1;
        while (true) {
            int length = strArrSplit.length;
            if (i >= length) {
                if (i2 == -1 || i3 == -1 || i5 == -1) {
                    return null;
                }
                return new rx30(i2, i3, i4, i5, length);
            }
            String strB = gz50.b(strArrSplit[i].trim());
            switch (strB.hashCode()) {
                case 100571:
                    if (strB.equals("end")) {
                        i3 = i;
                    }
                    break;
                case 3556653:
                    if (strB.equals(ContentType.Text.TYPE)) {
                        i5 = i;
                    }
                    break;
                case 109757538:
                    if (strB.equals("start")) {
                        i2 = i;
                    }
                    break;
                case 109780401:
                    if (strB.equals("style")) {
                        i4 = i;
                    }
                    break;
            }
            i++;
        }
    }
}
