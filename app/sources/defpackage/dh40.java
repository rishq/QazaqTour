package defpackage;

import ch.qos.logback.core.CoreConstants;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract /* synthetic */ class dh40 {
    public final /* synthetic */ byte b = 1;

    public static String b(yo60 yo60Var) {
        StringBuilder sb = new StringBuilder(yo60Var.n());
        for (int i = 0; i < yo60Var.n(); i++) {
            byte bD = yo60Var.d(i);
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

    public static void c(eh40 eh40Var, JSONObject jSONObject) {
        StringBuilder sbU = u.u("(window.AFMA_ReceiveMessage || function() {})('openIntentAsync',", jSONObject.toString(), ");");
        zvz.R("Dispatching AFMA event: ".concat(sbU.toString()));
        eh40Var.l(sbU.toString());
    }

    public abstract Object a();

    public String toString() {
        switch (this.b) {
            case 1:
                return a().toString();
            default:
                return super.toString();
        }
    }
}
