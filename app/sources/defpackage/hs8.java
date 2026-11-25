package defpackage;

import androidx.media3.common.a;
import ch.qos.logback.core.net.SyslogConstants;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class hs8 {
    public List a;
    public int b;

    public /* synthetic */ hs8(int i, List list) {
        this.b = i;
        this.a = list;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:38:0x0062  */
    public b010 a(int i, uc50 uc50Var) {
        String str = (String) uc50Var.d;
        if (i != 2) {
            if (i == 3 || i == 4) {
                return new l3q(new tcl((byte) 0, uc50Var.i(), str, "video/mp2t"));
            }
            if (i == 21) {
                return new l3q(new pv9((byte) 1));
            }
            if (i == 27) {
                if (c(4)) {
                    return null;
                }
                return new l3q(new zgf(new tnt(b(uc50Var)), c(1), c(8)));
            }
            if (i == 36) {
                return new l3q(new bhf(new tnt(b(uc50Var))));
            }
            if (i == 45) {
                return new l3q(new vcl((byte) 0));
            }
            if (i == 89) {
                return new l3q(new pv9((List) uc50Var.e, (byte) 0));
            }
            if (i == 172) {
                return new l3q(new q6((byte) 1, uc50Var.i(), str, "video/mp2t"));
            }
            if (i == 257) {
                return new eav(new xme("application/vnd.dvb.ait"));
            }
            if (i != 138) {
                if (i == 139) {
                    return new l3q(new ou9(str, uc50Var.i(), 5408));
                }
                switch (i) {
                    case 15:
                        if (c(2)) {
                            return null;
                        }
                        return new l3q(new ev(false, str, uc50Var.i(), "video/mp2t", (byte) 0));
                    case 16:
                        return new l3q(new wgf(new hys(b(uc50Var))));
                    case 17:
                        if (c(2)) {
                            return null;
                        }
                        return new l3q(new vqh(str, uc50Var.i(), (byte) 0));
                    default:
                        switch (i) {
                            case 128:
                                break;
                            case 129:
                                return new l3q(new q6((byte) 0, uc50Var.i(), str, "video/mp2t"));
                            case 130:
                                if (!c(64)) {
                                    return null;
                                }
                                break;
                            default:
                                switch (i) {
                                    case 134:
                                        if (c(16)) {
                                            return null;
                                        }
                                        return new eav(new xme("application/x-scte35"));
                                    case 135:
                                        return new l3q(new q6((byte) 0, uc50Var.i(), str, "video/mp2t"));
                                    case SyslogConstants.LOG_LOCAL1 /* 136 */:
                                        break;
                                    default:
                                        return null;
                                }
                                break;
                        }
                        break;
                }
            }
            return new l3q(new ou9(str, uc50Var.i(), 4096));
        }
        return new l3q(new tgf(new hys(b(uc50Var)), "video/mp2t"));
    }

    public List b(uc50 uc50Var) {
        String str;
        int i;
        List listSingletonList;
        List list = this.a;
        if (c(32)) {
            return list;
        }
        lop lopVar = new lop((byte[]) uc50Var.f);
        while (lopVar.a() > 0) {
            int iZ = lopVar.z();
            int iZ2 = lopVar.b + lopVar.z();
            if (iZ == 134) {
                ArrayList arrayList = new ArrayList();
                int iZ3 = lopVar.z() & 31;
                for (int i2 = 0; i2 < iZ3; i2++) {
                    String strX = lopVar.x(3, StandardCharsets.UTF_8);
                    int iZ4 = lopVar.z();
                    boolean z = (iZ4 & 128) != 0;
                    if (z) {
                        i = iZ4 & 63;
                        str = "application/cea-708";
                    } else {
                        str = "application/cea-608";
                        i = 1;
                    }
                    byte bZ = (byte) lopVar.z();
                    lopVar.N(1);
                    if (z) {
                        boolean z2 = (bZ & 64) != 0;
                        byte[] bArr = gs4.a;
                        listSingletonList = Collections.singletonList(z2 ? new byte[]{1} : new byte[]{0});
                    } else {
                        listSingletonList = null;
                    }
                    nud nudVar = new nud();
                    nudVar.o = b4l.n(str);
                    nudVar.d = strX;
                    nudVar.O = i;
                    nudVar.r = listSingletonList;
                    arrayList.add(new a(nudVar));
                }
                list = arrayList;
            }
            lopVar.M(iZ2);
        }
        return list;
    }

    public boolean c(int i) {
        return (this.b & i) != 0;
    }
}
