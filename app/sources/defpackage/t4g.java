package defpackage;

import ch.qos.logback.core.CoreConstants;
import io.ktor.sse.ServerSentEventKt;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class t4g implements nvg {
    public final s4g a;
    public volatile jaa b;
    public volatile r4g c;

    public t4g(s4g s4gVar) {
        this.a = s4gVar;
        this.b = jaa.b;
        this.c = r4g.NONE;
    }

    public final void a(vkf vkfVar, int i) {
        jaa jaaVar = this.b;
        vkfVar.k(i);
        jaaVar.getClass();
        String strP = vkfVar.p(i);
        this.a.log(vkfVar.k(i) + ": " + strP);
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00f6 A[LOOP:0: B:45:0x00f4->B:46:0x00f6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:50:0x0102  */
    /* JADX WARN: Code duplicated, block: B:81:0x022d  */
    /* JADX WARN: Code duplicated, block: B:82:0x023f  */
    /* JADX WARN: Code duplicated, block: B:85:0x025b  */
    /* JADX WARN: Code duplicated, block: B:86:0x025d  */
    /* JADX WARN: Code duplicated, block: B:89:0x027f  */
    /* JADX WARN: Code duplicated, block: B:90:0x0288  */
    /* JADX WARN: Code duplicated, block: B:93:0x029a  */
    /* JADX WARN: Code duplicated, block: B:95:0x02a3 A[LOOP:1: B:94:0x02a1->B:95:0x02a3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:97:0x02ab  */
    /* JADX WARN: Instruction removed from duplicated block: B:81:0x022d, please report this as an issue */
    @Override // defpackage.nvg
    public final kbt intercept(mvg mvgVar) throws Exception {
        String string;
        kbt kbtVarB;
        long jContentLength;
        String str;
        String strL;
        String strB;
        vkf vkfVar;
        int size;
        int i;
        Long lValueOf;
        Charset charsetA;
        int size2;
        int i2;
        Charset charsetA2;
        mvgVar.getClass();
        r4g r4gVar = this.c;
        w1s w1sVar = (w1s) mvgVar;
        n6t n6tVar = w1sVar.e;
        if (r4gVar == r4g.NONE) {
            return w1sVar.b(n6tVar);
        }
        boolean z = true;
        boolean z2 = r4gVar == r4g.BODY;
        if (!z2 && r4gVar != r4g.HEADERS) {
            z = false;
        }
        t6t t6tVar = n6tVar.d;
        oza ozaVar = w1sVar.d;
        q1s q1sVar = ozaVar != null ? ozaVar.g : null;
        StringBuilder sb = new StringBuilder("--> ");
        sb.append(n6tVar.b);
        sb.append(' ');
        sb.append(n6tVar.a);
        String str2 = ServerSentEventKt.SPACE;
        if (q1sVar != null) {
            StringBuilder sb2 = new StringBuilder(ServerSentEventKt.SPACE);
            aor aorVar = q1sVar.f;
            aorVar.getClass();
            sb2.append(aorVar);
            string = sb2.toString();
        } else {
            string = "";
        }
        sb.append(string);
        String string2 = sb.toString();
        if (!z && t6tVar != null) {
            StringBuilder sbV = d6e.v(string2, " (");
            sbV.append(t6tVar.contentLength());
            sbV.append("-byte body)");
            string2 = sbV.toString();
        }
        this.a.log(string2);
        try {
            if (z) {
                vkf vkfVar2 = n6tVar.c;
                if (t6tVar != null) {
                    usk contentType = t6tVar.getContentType();
                    if (contentType != null && vkfVar2.f("Content-Type") == null) {
                        this.a.log("Content-Type: " + contentType);
                    }
                    if (t6tVar.contentLength() != -1 && vkfVar2.f("Content-Length") == null) {
                        this.a.log("Content-Length: " + t6tVar.contentLength());
                    }
                    size2 = vkfVar2.size();
                    for (i2 = 0; i2 < size2; i2++) {
                        a(vkfVar2, i2);
                    }
                    if (z2 || t6tVar == null) {
                        this.a.log("--> END " + n6tVar.b);
                    } else {
                        String strF = n6tVar.c.f("Content-Encoding");
                        if (strF != null && !strF.equalsIgnoreCase("identity") && !strF.equalsIgnoreCase("gzip")) {
                            this.a.log("--> END " + n6tVar.b + " (encoded body omitted)");
                        } else if (t6tVar.isDuplex()) {
                            this.a.log("--> END " + n6tVar.b + " (duplex request body omitted)");
                        } else if (t6tVar.isOneShot()) {
                            this.a.log("--> END " + n6tVar.b + " (one-shot body omitted)");
                        } else {
                            fm3 fm3Var = new fm3();
                            t6tVar.writeTo(fm3Var);
                            usk contentType2 = t6tVar.getContentType();
                            if (contentType2 == null || (charsetA2 = contentType2.a(StandardCharsets.UTF_8)) == null) {
                                charsetA2 = StandardCharsets.UTF_8;
                                charsetA2.getClass();
                            }
                            this.a.log("");
                            boolean zM = chj.M(fm3Var);
                            s4g s4gVar = this.a;
                            if (zM) {
                                s4gVar.log(fm3Var.r(fm3Var.c, charsetA2));
                                this.a.log("--> END " + n6tVar.b + " (" + t6tVar.contentLength() + "-byte body)");
                            } else {
                                s4gVar.log("--> END " + n6tVar.b + " (binary " + t6tVar.contentLength() + "-byte body omitted)");
                            }
                        }
                    }
                    long jNanoTime = System.nanoTime();
                    kbtVarB = ((w1s) mvgVar).b(n6tVar);
                    long jNanoTime2 = (System.nanoTime() - jNanoTime) / 1000000;
                    pbt pbtVar = kbtVarB.h;
                    pbtVar.getClass();
                    jContentLength = pbtVar.contentLength();
                    if (jContentLength != -1) {
                        str = jContentLength + "-byte";
                    } else {
                        str = "unknown-length";
                    }
                    s4g s4gVar2 = this.a;
                    StringBuilder sb3 = new StringBuilder("<-- ");
                    sb3.append(kbtVarB.e);
                    if (kbtVarB.d.length() == 0) {
                        strL = "";
                    } else {
                        strL = rr4.l(str2, kbtVarB.d);
                    }
                    sb3.append(strL);
                    sb3.append(' ');
                    sb3.append(kbtVarB.b.a);
                    sb3.append(" (");
                    sb3.append(jNanoTime2);
                    sb3.append("ms");
                    if (z) {
                        strB = "";
                    } else {
                        strB = d6e.B(", ", str, " body");
                    }
                    sb3.append(strB);
                    sb3.append(CoreConstants.RIGHT_PARENTHESIS_CHAR);
                    s4gVar2.log(sb3.toString());
                    if (z) {
                        vkfVar = kbtVarB.g;
                        size = vkfVar.size();
                        for (i = 0; i < size; i++) {
                            a(vkfVar, i);
                        }
                        if (!z2 && q4g.a(kbtVarB)) {
                            String strF2 = kbtVarB.g.f("Content-Encoding");
                            if (strF2 != null && !strF2.equalsIgnoreCase("identity") && !strF2.equalsIgnoreCase("gzip")) {
                                this.a.log("<-- END HTTP (encoded body omitted)");
                                return kbtVarB;
                            }
                            ym3 ym3VarSource = pbtVar.source();
                            ym3VarSource.request(Long.MAX_VALUE);
                            fm3 buffer = ym3VarSource.getBuffer();
                            if (r13.equalsIgnoreCase(vkfVar.f("Content-Encoding"))) {
                                lValueOf = Long.valueOf(buffer.c);
                                rgf rgfVar = new rgf(buffer.c());
                                try {
                                    buffer = new fm3();
                                    buffer.f1(rgfVar);
                                    rgfVar.close();
                                } catch (Throwable th) {
                                    try {
                                        throw th;
                                    } catch (Throwable th2) {
                                        vbh.o(rgfVar, th);
                                        throw th2;
                                    }
                                }
                            } else {
                                lValueOf = null;
                            }
                            usk uskVarContentType = pbtVar.contentType();
                            if (uskVarContentType == null || (charsetA = uskVarContentType.a(StandardCharsets.UTF_8)) == null) {
                                charsetA = StandardCharsets.UTF_8;
                                charsetA.getClass();
                            }
                            if (!chj.M(buffer)) {
                                this.a.log("");
                                this.a.log("<-- END HTTP (binary " + buffer.c + "-byte body omitted)");
                                return kbtVarB;
                            }
                            if (jContentLength != 0) {
                                this.a.log("");
                                s4g s4gVar3 = this.a;
                                fm3 fm3VarC = buffer.c();
                                s4gVar3.log(fm3VarC.r(fm3VarC.c, charsetA));
                            }
                            s4g s4gVar4 = this.a;
                            long j = buffer.c;
                            if (lValueOf != null) {
                                StringBuilder sbU = d6e.u("<-- END HTTP (", j, "-byte, ", lValueOf);
                                sbU.append("-gzipped-byte body)");
                                s4gVar4.log(sbU.toString());
                                return kbtVarB;
                            }
                            s4gVar4.log("<-- END HTTP (" + j + "-byte body)");
                            return kbtVarB;
                        }
                        this.a.log("<-- END HTTP");
                    }
                    return kbtVarB;
                }
                z2 = z2;
                z = z;
                size2 = vkfVar2.size();
                while (i2 < size2) {
                    a(vkfVar2, i2);
                }
                if (z2) {
                    this.a.log("--> END " + n6tVar.b);
                } else {
                    this.a.log("--> END " + n6tVar.b);
                }
                long jNanoTime3 = System.nanoTime();
                kbtVarB = ((w1s) mvgVar).b(n6tVar);
                long jNanoTime4 = (System.nanoTime() - jNanoTime3) / 1000000;
                pbt pbtVar2 = kbtVarB.h;
                pbtVar2.getClass();
                jContentLength = pbtVar2.contentLength();
                if (jContentLength != -1) {
                    str = jContentLength + "-byte";
                } else {
                    str = "unknown-length";
                }
                s4g s4gVar5 = this.a;
                StringBuilder sb4 = new StringBuilder("<-- ");
                sb4.append(kbtVarB.e);
                if (kbtVarB.d.length() == 0) {
                    strL = "";
                } else {
                    strL = rr4.l(str2, kbtVarB.d);
                }
                sb4.append(strL);
                sb4.append(' ');
                sb4.append(kbtVarB.b.a);
                sb4.append(" (");
                sb4.append(jNanoTime4);
                sb4.append("ms");
                if (z) {
                    strB = d6e.B(", ", str, " body");
                } else {
                    strB = "";
                }
                sb4.append(strB);
                sb4.append(CoreConstants.RIGHT_PARENTHESIS_CHAR);
                s4gVar5.log(sb4.toString());
                if (z) {
                    vkfVar = kbtVarB.g;
                    size = vkfVar.size();
                    while (i < size) {
                        a(vkfVar, i);
                    }
                    if (!z2) {
                    }
                    this.a.log("<-- END HTTP");
                }
                return kbtVarB;
            }
            z2 = z2;
            z = z;
            str2 = ServerSentEventKt.SPACE;
            kbtVarB = ((w1s) mvgVar).b(n6tVar);
            long jNanoTime5 = (System.nanoTime() - jNanoTime3) / 1000000;
            pbt pbtVar3 = kbtVarB.h;
            pbtVar3.getClass();
            jContentLength = pbtVar3.contentLength();
            if (jContentLength != -1) {
                str = jContentLength + "-byte";
            } else {
                str = "unknown-length";
            }
            s4g s4gVar6 = this.a;
            StringBuilder sb5 = new StringBuilder("<-- ");
            sb5.append(kbtVarB.e);
            if (kbtVarB.d.length() == 0) {
                strL = "";
            } else {
                strL = rr4.l(str2, kbtVarB.d);
            }
            sb5.append(strL);
            sb5.append(' ');
            sb5.append(kbtVarB.b.a);
            sb5.append(" (");
            sb5.append(jNanoTime5);
            sb5.append("ms");
            if (z) {
                strB = d6e.B(", ", str, " body");
            } else {
                strB = "";
            }
            sb5.append(strB);
            sb5.append(CoreConstants.RIGHT_PARENTHESIS_CHAR);
            s4gVar6.log(sb5.toString());
            if (z) {
                vkfVar = kbtVarB.g;
                size = vkfVar.size();
                while (i < size) {
                    a(vkfVar, i);
                }
                if (!z2) {
                }
                this.a.log("<-- END HTTP");
            }
            return kbtVarB;
        } catch (Exception e) {
            this.a.log("<-- HTTP FAILED: " + e);
            throw e;
        }
        long jNanoTime6 = System.nanoTime();
    }

    public /* synthetic */ t4g() {
        this(s4g.r0);
    }
}
