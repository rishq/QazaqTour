package defpackage;

import io.ktor.util.date.GMTDateParser;
import java.io.IOException;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class isx implements ofu {
    public final q0e b;

    public isx(q0e q0eVar) {
        q0eVar.getClass();
        this.b = q0eVar;
    }

    @Override // defpackage.ofu
    public final boolean X0() {
        return this.b.X0();
    }

    public final q0e a() {
        return this.b;
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws IOException {
        this.b.close();
    }

    /* JADX WARN: Code duplicated, block: B:59:0x00ca  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // defpackage.ofu
    public final ufu i1(String str) {
        psx psxVar;
        int i;
        str.getClass();
        q0e q0eVar = this.b;
        chg chgVar = null;
        if (!q0eVar.isOpen()) {
            szi.a0(21, "connection is closed");
            throw null;
        }
        String upperCase = StringsKt.r0(str).toString().toUpperCase(Locale.ROOT);
        upperCase.getClass();
        int length = upperCase.length() - 2;
        int i2 = -1;
        if (length >= 0) {
            int iQ = 0;
            loop0: while (iQ < length) {
                char cCharAt = upperCase.charAt(iQ);
                if (Intrinsics.g(cCharAt, 32) > 0) {
                    if (cCharAt != '-') {
                        if (cCharAt == '/') {
                            int iQ2 = iQ + 1;
                            if (upperCase.charAt(iQ2) == '*') {
                                do {
                                    iQ2 = StringsKt.Q(upperCase, GMTDateParser.ANY, iQ2 + 1, 4);
                                    if (iQ2 < 0) {
                                        break loop0;
                                    }
                                    i = iQ2 + 1;
                                    if (i >= length) {
                                        break;
                                    }
                                } while (upperCase.charAt(i) != '/');
                                iQ = iQ2 + 2;
                            }
                        }
                        i2 = iQ;
                        break;
                    }
                    if (upperCase.charAt(iQ + 1) != '-') {
                        i2 = iQ;
                        break;
                    }
                    iQ = StringsKt.Q(upperCase, '\n', iQ + 2, 4);
                    if (iQ < 0) {
                        break;
                    }
                }
                iQ++;
            }
        }
        String strSubstring = (i2 < 0 || i2 > upperCase.length()) ? null : upperCase.substring(i2, Math.min(i2 + 3, upperCase.length()));
        if (strSubstring == null) {
            return new qsx(q0eVar, str);
        }
        switch (strSubstring.hashCode()) {
            case 65636:
                if (!strSubstring.equals("BEG")) {
                    psxVar = null;
                } else if (!StringsKt.L(upperCase, "EXCLUSIVE", false)) {
                    psxVar = !StringsKt.L(upperCase, "IMMEDIATE", false) ? psx.BEGIN_DEFERRED : psx.BEGIN_IMMEDIATE;
                } else {
                    psxVar = psx.BEGIN_EXCLUSIVE;
                }
                break;
            case 66913:
                if (!strSubstring.equals("COM")) {
                    psxVar = null;
                } else {
                    psxVar = psx.END;
                }
                break;
            case 68795:
                if (!strSubstring.equals("END")) {
                    psxVar = null;
                } else {
                    psxVar = psx.END;
                }
                break;
            case 81327:
                psxVar = (!strSubstring.equals("ROL") || StringsKt.L(upperCase, " TO ", false)) ? null : psx.ROLLBACK;
                break;
            default:
                psxVar = null;
                break;
        }
        if (psxVar != null) {
            return new qsx(q0eVar, str, psxVar);
        }
        if (strSubstring.equals("PRA")) {
            String lowerCase = upperCase.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            if (StringsKt.L(StringsKt.j0(lowerCase, "journal_mode", ""), "=", false)) {
                chgVar = chg.w;
            }
        }
        if (chgVar != null) {
            return new qsx(q0eVar, str, new rsx(q0eVar, str));
        }
        int iHashCode = strSubstring.hashCode();
        return (iHashCode == 79487 ? !strSubstring.equals("PRA") : iHashCode == 81978 ? !strSubstring.equals("SEL") : !(iHashCode == 85954 && strSubstring.equals("WIT"))) ? new qsx(q0eVar, str) : new rsx(q0eVar, str);
    }
}
