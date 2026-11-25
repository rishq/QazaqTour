package defpackage;

import java.io.File;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class pdr implements ovg {
    public final zxm a;

    public pdr(zxm zxmVar) {
        this.a = zxmVar;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x001f  */
    @Override // defpackage.ovg
    public final Object a(x1s x1sVar, Continuation continuation) {
        File file;
        khv khvVar;
        rcg rcgVar = x1sVar.d;
        Object obj = rcgVar.b;
        String strB = null;
        String str = obj instanceof String ? (String) obj : null;
        if (str == null || (khvVar = uhj.b) == null) {
            file = null;
        } else {
            file = khvVar.b;
            if (!aij.G(khvVar.a, str)) {
                file = null;
            }
        }
        if (str != null) {
            if (file != null) {
                strB = str + "|override-" + file.lastModified() + "-" + file.length();
            } else {
                String strV = this.a.v(str);
                if (strV != null) {
                    strB = d6e.B(str, "|", strV);
                }
            }
        }
        if (strB == null) {
            return x1sVar.b(rcgVar, (yk6) continuation);
        }
        pcg pcgVarA = rcg.a(rcgVar);
        pcgVarA.d(strB);
        pcgVarA.g = strB;
        if (file != null) {
            pcgVarA.c = file;
        }
        return x1sVar.b(pcgVarA.a(), (yk6) continuation);
    }
}
