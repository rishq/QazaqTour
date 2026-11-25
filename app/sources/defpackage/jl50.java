package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class jl50 {
    public static String a(re40 re40Var) {
        StringBuilder sb = new StringBuilder(re40Var.k());
        for (int i = 0; i < re40Var.k(); i++) {
            byte bD = re40Var.d(i);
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

    public static void b(gv50 gv50Var) {
        y660 y660Var;
        ArrayList arrayList = new ArrayList();
        wa60 wa60Var = wa60.b;
        Iterator it = ((Map) gv50Var.b).values().iterator();
        while (it.hasNext()) {
            for (pb60 pb60Var : (List) it.next()) {
                int i = pb60Var.e - 2;
                if (i == 1) {
                    y660Var = y660.d;
                } else if (i == 2) {
                    y660Var = y660.e;
                } else {
                    if (i != 3) {
                        k530.f("Unknown key status");
                        return;
                    }
                    y660Var = y660.f;
                }
                int i2 = pb60Var.c;
                String strSubstring = pb60Var.d;
                if (strSubstring.startsWith("type.googleapis.com/google.crypto.")) {
                    strSubstring = strSubstring.substring(34);
                }
                arrayList.add(new xa60(y660Var, i2, strSubstring, pb60Var.b.name()));
            }
        }
        pb60 pb60Var2 = (pb60) gv50Var.c;
        Integer numValueOf = pb60Var2 != null ? Integer.valueOf(pb60Var2.c) : null;
        if (numValueOf != null) {
            try {
                int iIntValue = numValueOf.intValue();
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    int i4 = ((xa60) arrayList.get(i3)).b;
                    i3++;
                    if (i4 == iIntValue) {
                    }
                }
                throw new GeneralSecurityException("primary key ID is not present in entries");
            } catch (GeneralSecurityException e) {
                bwm.r(e);
                return;
            }
        }
        Collections.unmodifiableList(arrayList);
    }
}
