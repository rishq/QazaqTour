package defpackage;

import ch.qos.logback.core.joran.action.Action;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class bwa extends jwa {
    public final /* synthetic */ byte a;
    public final String b;

    public bwa(String str, byte b) {
        this.a = b;
        switch (b) {
            case 3:
                this.b = syi.K(str);
                break;
            case 4:
                StringBuilder sbB = hdx.b();
                hdx.a(str, sbB, false);
                this.b = syi.K(hdx.g(sbB));
                break;
            case 5:
                StringBuilder sbB2 = hdx.b();
                hdx.a(str, sbB2, false);
                this.b = syi.K(hdx.g(sbB2));
                break;
            default:
                tb20.I(str);
                this.b = syi.K(str);
                break;
        }
    }

    @Override // defpackage.jwa
    public final boolean a(d0a d0aVar, d0a d0aVar2) {
        byte b = this.a;
        String str = this.b;
        switch (b) {
            case 0:
                return d0aVar2.k(str);
            case 1:
                ob2 ob2VarD = d0aVar2.d();
                ob2VarD.getClass();
                ArrayList arrayList = new ArrayList(ob2VarD.b);
                for (int i = 0; i < ob2VarD.b; i++) {
                    if (!ob2.t(ob2VarD.c[i])) {
                        arrayList.add(new ja2(ob2VarD.c[i], (String) ob2VarD.d[i], ob2VarD));
                    }
                }
                Iterator it = Collections.unmodifiableList(arrayList).iterator();
                while (it.hasNext()) {
                    if (syi.K(((ja2) it.next()).b).startsWith(str)) {
                        return true;
                    }
                }
                return false;
            case 2:
                ob2 ob2Var = d0aVar2.h;
                if (ob2Var == null) {
                    return false;
                }
                String strP = ob2Var.p(Action.CLASS_ATTRIBUTE);
                int length = strP.length();
                String str2 = this.b;
                int length2 = str2.length();
                if (length == 0 || length < length2) {
                    return false;
                }
                if (length == length2) {
                    return str2.equalsIgnoreCase(strP);
                }
                boolean z = false;
                int i2 = 0;
                for (int i3 = 0; i3 < length; i3++) {
                    if (Character.isWhitespace(strP.charAt(i3))) {
                        if (!z) {
                            continue;
                        } else {
                            if (i3 - i2 == length2 && strP.regionMatches(true, i2, str2, 0, length2)) {
                                return true;
                            }
                            z = false;
                        }
                    } else if (!z) {
                        i2 = i3;
                        z = true;
                    }
                }
                if (z && length - i2 == length2) {
                    return strP.regionMatches(true, i2, str2, 0, length2);
                }
                return false;
            case 3:
                return syi.K(d0aVar2.C()).contains(str);
            case 4:
                return syi.K(d0aVar2.F()).contains(str);
            case 5:
                return syi.K(d0aVar2.J()).contains(str);
            case 6:
                return d0aVar2.K().contains(str);
            case 7:
                d0aVar2.getClass();
                StringBuilder sbB = hdx.b();
                swi.Q(new au6(sbB, (byte) 16), d0aVar2);
                return hdx.g(sbB).contains(str);
            case 8:
                ob2 ob2Var2 = d0aVar2.h;
                return str.equals(ob2Var2 != null ? ob2Var2.p("id") : "");
            case 9:
                return d0aVar2.e.c.equals(str);
            default:
                return d0aVar2.e.c.endsWith(str);
        }
    }

    public final String toString() {
        byte b = this.a;
        String str = this.b;
        switch (b) {
            case 0:
                return d6e.B("[", str, "]");
            case 1:
                return d6e.B("[^", str, "]");
            case 2:
                return rr4.l(".", str);
            case 3:
                return d6e.B(":containsData(", str, ")");
            case 4:
                return d6e.B(":containsOwn(", str, ")");
            case 5:
                return d6e.B(":contains(", str, ")");
            case 6:
                return d6e.B(":containsWholeOwnText(", str, ")");
            case 7:
                return d6e.B(":containsWholeText(", str, ")");
            case 8:
                return "#".concat(str);
            case 9:
                return str;
            default:
                return str;
        }
    }

    public /* synthetic */ bwa(byte b, String str, boolean z) {
        this.a = b;
        this.b = str;
    }
}
