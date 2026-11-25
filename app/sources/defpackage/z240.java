package defpackage;

import android.content.pm.ApkChecksum;
import android.content.pm.PackageManager$OnChecksumsReadyListener;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class z240 implements PackageManager$OnChecksumsReadyListener {
    public final /* synthetic */ byte a;
    public final n660 b;

    public z240() {
        this.a = (byte) 0;
        this.b = new n660();
    }

    public final void onChecksumsReady(List list) {
        byte b = this.a;
        int i = 0;
        n660 n660Var = this.b;
        switch (b) {
            case 0:
                if (list == null) {
                    n660Var.d("");
                } else {
                    try {
                        int size = list.size();
                        while (i < size) {
                            ApkChecksum apkChecksumB = vf30.b(list.get(i));
                            if (apkChecksumB.getType() == 8) {
                                z360 z360VarD = z360.d.d();
                                byte[] value = apkChecksumB.getValue();
                                n660Var.d(z360VarD.g(value.length, value));
                            } else {
                                i++;
                            }
                            break;
                        }
                    } catch (Throwable unused) {
                    }
                    n660Var.d("");
                }
                break;
            default:
                if (list == null) {
                    n660Var.d(null);
                } else {
                    try {
                        int size2 = list.size();
                        for (int i2 = 0; i2 < size2; i2++) {
                            ApkChecksum apkChecksumB2 = vf30.b(list.get(i2));
                            if (apkChecksumB2.getType() == 8) {
                                byte[] value2 = apkChecksumB2.getValue();
                                int length = value2.length;
                                char[] cArr = new char[length + length];
                                while (i < value2.length) {
                                    byte b2 = value2[i];
                                    char[] cArr2 = nn1.j;
                                    int i3 = i + i;
                                    cArr[i3] = cArr2[(b2 & 255) >>> 4];
                                    cArr[i3 + 1] = cArr2[b2 & 15];
                                    i++;
                                }
                                n660Var.d(new String(cArr));
                            }
                            break;
                        }
                        n660Var.d(null);
                    } catch (Throwable unused2) {
                        n660Var.d(null);
                    }
                }
                break;
        }
    }

    public /* synthetic */ z240(n660 n660Var) {
        this.a = (byte) 1;
        this.b = n660Var;
    }
}
