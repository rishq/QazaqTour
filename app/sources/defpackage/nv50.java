package defpackage;

import android.content.Context;
import ch.qos.logback.core.CoreConstants;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class nv50 {
    public static String a(li50 li50Var) {
        StringBuilder sb = new StringBuilder(li50Var.k());
        for (int i = 0; i < li50Var.k(); i++) {
            byte bD = li50Var.d(i);
            if (bD == 34) {
                sb.append("\\\"");
            } else if (bD == 39) {
                sb.append("\\'");
            } else if (bD != 92) {
                switch (bD) {
                    case 7:
                        sb.append("\\a");
                        break;
                    case 8:
                        sb.append("\\b");
                        break;
                    case 9:
                        sb.append("\\t");
                        break;
                    case 10:
                        sb.append("\\n");
                        break;
                    case 11:
                        sb.append("\\v");
                        break;
                    case 12:
                        sb.append("\\f");
                        break;
                    case 13:
                        sb.append("\\r");
                        break;
                    default:
                        if (bD < 32 || bD > 126) {
                            sb.append(CoreConstants.ESCAPE_CHAR);
                            sb.append((char) (((bD >>> 6) & 3) + 48));
                            sb.append((char) (((bD >>> 3) & 7) + 48));
                            sb.append((char) ((bD & 7) + 48));
                        } else {
                            sb.append((char) bD);
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }

    public static m240 b(Context context, String str, String str2) {
        m240 m240Var;
        try {
            m240Var = (m240) ((LinkedBlockingQueue) new f2w(context, str, str2).f).poll(5000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException unused) {
            m240Var = null;
        }
        return m240Var == null ? f2w.I() : m240Var;
    }
}
