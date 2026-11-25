package defpackage;

import io.netty.handler.codec.http.HttpHeaders;
import java.io.IOException;
import java.net.ProtocolException;
import okhttp3.internal.http2.ConnectionShutdownException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class bw3 implements nvg {
    public final boolean a;

    public bw3(boolean z) {
        this.a = z;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0171 A[Catch: IOException -> 0x0110, TryCatch #5 {IOException -> 0x0110, blocks: (B:79:0x0102, B:81:0x010b, B:84:0x0113, B:92:0x0137, B:94:0x0140, B:95:0x0143, B:96:0x0157, B:100:0x0164, B:102:0x017f, B:104:0x0190, B:107:0x0199, B:114:0x01ae, B:116:0x01b2, B:120:0x01bf, B:122:0x01d2, B:124:0x01dc, B:125:0x01e6, B:109:0x019f, B:101:0x0171), top: B:142:0x0102 }] */
    /* JADX WARN: Code duplicated, block: B:104:0x0190 A[Catch: IOException -> 0x0110, TryCatch #5 {IOException -> 0x0110, blocks: (B:79:0x0102, B:81:0x010b, B:84:0x0113, B:92:0x0137, B:94:0x0140, B:95:0x0143, B:96:0x0157, B:100:0x0164, B:102:0x017f, B:104:0x0190, B:107:0x0199, B:114:0x01ae, B:116:0x01b2, B:120:0x01bf, B:122:0x01d2, B:124:0x01dc, B:125:0x01e6, B:109:0x019f, B:101:0x0171), top: B:142:0x0102 }] */
    /* JADX WARN: Code duplicated, block: B:106:0x0198  */
    /* JADX WARN: Code duplicated, block: B:109:0x019f A[Catch: IOException -> 0x0110, TryCatch #5 {IOException -> 0x0110, blocks: (B:79:0x0102, B:81:0x010b, B:84:0x0113, B:92:0x0137, B:94:0x0140, B:95:0x0143, B:96:0x0157, B:100:0x0164, B:102:0x017f, B:104:0x0190, B:107:0x0199, B:114:0x01ae, B:116:0x01b2, B:120:0x01bf, B:122:0x01d2, B:124:0x01dc, B:125:0x01e6, B:109:0x019f, B:101:0x0171), top: B:142:0x0102 }] */
    /* JADX WARN: Code duplicated, block: B:114:0x01ae A[Catch: IOException -> 0x0110, TryCatch #5 {IOException -> 0x0110, blocks: (B:79:0x0102, B:81:0x010b, B:84:0x0113, B:92:0x0137, B:94:0x0140, B:95:0x0143, B:96:0x0157, B:100:0x0164, B:102:0x017f, B:104:0x0190, B:107:0x0199, B:114:0x01ae, B:116:0x01b2, B:120:0x01bf, B:122:0x01d2, B:124:0x01dc, B:125:0x01e6, B:109:0x019f, B:101:0x0171), top: B:142:0x0102 }] */
    /* JADX WARN: Code duplicated, block: B:116:0x01b2 A[Catch: IOException -> 0x0110, TryCatch #5 {IOException -> 0x0110, blocks: (B:79:0x0102, B:81:0x010b, B:84:0x0113, B:92:0x0137, B:94:0x0140, B:95:0x0143, B:96:0x0157, B:100:0x0164, B:102:0x017f, B:104:0x0190, B:107:0x0199, B:114:0x01ae, B:116:0x01b2, B:120:0x01bf, B:122:0x01d2, B:124:0x01dc, B:125:0x01e6, B:109:0x019f, B:101:0x0171), top: B:142:0x0102 }] */
    /* JADX WARN: Code duplicated, block: B:117:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:120:0x01bf A[Catch: IOException -> 0x0110, TryCatch #5 {IOException -> 0x0110, blocks: (B:79:0x0102, B:81:0x010b, B:84:0x0113, B:92:0x0137, B:94:0x0140, B:95:0x0143, B:96:0x0157, B:100:0x0164, B:102:0x017f, B:104:0x0190, B:107:0x0199, B:114:0x01ae, B:116:0x01b2, B:120:0x01bf, B:122:0x01d2, B:124:0x01dc, B:125:0x01e6, B:109:0x019f, B:101:0x0171), top: B:142:0x0102 }] */
    /* JADX WARN: Code duplicated, block: B:122:0x01d2 A[Catch: IOException -> 0x0110, TryCatch #5 {IOException -> 0x0110, blocks: (B:79:0x0102, B:81:0x010b, B:84:0x0113, B:92:0x0137, B:94:0x0140, B:95:0x0143, B:96:0x0157, B:100:0x0164, B:102:0x017f, B:104:0x0190, B:107:0x0199, B:114:0x01ae, B:116:0x01b2, B:120:0x01bf, B:122:0x01d2, B:124:0x01dc, B:125:0x01e6, B:109:0x019f, B:101:0x0171), top: B:142:0x0102 }] */
    /* JADX WARN: Code duplicated, block: B:123:0x01db  */
    /* JADX WARN: Code duplicated, block: B:132:0x01f0 A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:135:0x00d1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:78:0x0101  */
    /* JADX WARN: Code duplicated, block: B:81:0x010b A[Catch: IOException -> 0x0110, TryCatch #5 {IOException -> 0x0110, blocks: (B:79:0x0102, B:81:0x010b, B:84:0x0113, B:92:0x0137, B:94:0x0140, B:95:0x0143, B:96:0x0157, B:100:0x0164, B:102:0x017f, B:104:0x0190, B:107:0x0199, B:114:0x01ae, B:116:0x01b2, B:120:0x01bf, B:122:0x01d2, B:124:0x01dc, B:125:0x01e6, B:109:0x019f, B:101:0x0171), top: B:142:0x0102 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x012c  */
    /* JADX WARN: Code duplicated, block: B:94:0x0140 A[Catch: IOException -> 0x0110, TryCatch #5 {IOException -> 0x0110, blocks: (B:79:0x0102, B:81:0x010b, B:84:0x0113, B:92:0x0137, B:94:0x0140, B:95:0x0143, B:96:0x0157, B:100:0x0164, B:102:0x017f, B:104:0x0190, B:107:0x0199, B:114:0x01ae, B:116:0x01b2, B:120:0x01bf, B:122:0x01d2, B:124:0x01dc, B:125:0x01e6, B:109:0x019f, B:101:0x0171), top: B:142:0x0102 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v22, types: [java.lang.Object, jbt] */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9, types: [jbt] */
    @Override // defpackage.nvg
    public final kbt intercept(mvg mvgVar) throws Throwable {
        Object objE;
        pza pzaVar;
        IOException iOException;
        ?? E;
        kbt kbtVarA;
        int i;
        kbt kbtVarA2;
        n6t n6tVar;
        pbt pbtVar;
        long jContentLength;
        pbt pbtVar2;
        Long lValueOf;
        String strF;
        IOException iOException2;
        boolean z;
        mvgVar.getClass();
        w1s w1sVar = (w1s) mvgVar;
        oza ozaVar = w1sVar.d;
        ozaVar.getClass();
        pza pzaVar2 = ozaVar.d;
        q1s q1sVar = ozaVar.g;
        pxa pxaVar = ozaVar.b;
        n1s n1sVar = ozaVar.a;
        n6t n6tVar2 = w1sVar.e;
        t6t t6tVar = n6tVar2.d;
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z2 = true;
        try {
            try {
                pxaVar.requestHeadersStart(n1sVar);
                pzaVar2.a(n6tVar2);
                pxaVar.requestHeadersEnd(n1sVar, n6tVar2);
                try {
                    if (!o41.P(n6tVar2.b) || t6tVar == null) {
                        pzaVar = pzaVar2;
                        iOException2 = null;
                        n1sVar.g(ozaVar, true, false, null);
                        objE = null;
                    } else {
                        try {
                            try {
                                if ("100-continue".equalsIgnoreCase(n6tVar2.c.f(HttpHeaders.Names.EXPECT))) {
                                    try {
                                        pzaVar2.g();
                                        objE = ozaVar.e(true);
                                        try {
                                            pxaVar.responseHeadersStart(n1sVar);
                                            z = false;
                                        } catch (IOException e) {
                                            e = e;
                                            pzaVar = pzaVar2;
                                            if (e instanceof ConnectionShutdownException) {
                                                throw e;
                                            }
                                            throw e;
                                        }
                                    } catch (IOException e2) {
                                        pxaVar.requestFailed(n1sVar, e2);
                                        ozaVar.f(e2);
                                        throw e2;
                                    }
                                } else {
                                    z = true;
                                    objE = null;
                                }
                                if (objE == null) {
                                    try {
                                        if (t6tVar.isDuplex()) {
                                            try {
                                                pzaVar2.g();
                                                t6tVar.writeTo(new i1s(ozaVar.b(n6tVar2, true)));
                                            } catch (IOException e3) {
                                                pxaVar.requestFailed(n1sVar, e3);
                                                ozaVar.f(e3);
                                                throw e3;
                                            }
                                        } else {
                                            i1s i1sVar = new i1s(ozaVar.b(n6tVar2, false));
                                            t6tVar.writeTo(i1sVar);
                                            i1sVar.close();
                                        }
                                        pzaVar = pzaVar2;
                                    } catch (IOException e4) {
                                        e = e4;
                                        pzaVar = pzaVar2;
                                        z2 = z;
                                        if (e instanceof ConnectionShutdownException) {
                                            throw e;
                                        }
                                        throw e;
                                    }
                                } else {
                                    pzaVar = pzaVar2;
                                    try {
                                        n1sVar.g(ozaVar, true, false, null);
                                        if (q1sVar.g == null) {
                                            z2 = false;
                                        }
                                        if (!z2) {
                                            pzaVar.getConnection().k();
                                        }
                                    } catch (IOException e5) {
                                        e = e5;
                                        z2 = z;
                                        if ((e instanceof ConnectionShutdownException) || !ozaVar.f) {
                                            throw e;
                                        }
                                        Object obj = objE;
                                        iOException = e;
                                        E = obj;
                                        if (E == 0) {
                                            try {
                                                E = ozaVar.e(false);
                                                E.getClass();
                                                if (z2) {
                                                    pxaVar.responseHeadersStart(n1sVar);
                                                    z2 = false;
                                                }
                                            } catch (IOException e6) {
                                                if (iOException == null) {
                                                    throw e6;
                                                }
                                                lza.a(iOException, e6);
                                                throw iOException;
                                            }
                                        }
                                        E.a = n6tVar2;
                                        E.e = q1sVar.e;
                                        E.k = jCurrentTimeMillis;
                                        E.l = System.currentTimeMillis();
                                        kbtVarA = E.a();
                                        i = kbtVarA.e;
                                        if (i != 100) {
                                            jbt jbtVarE = ozaVar.e(false);
                                            jbtVarE.getClass();
                                            if (z2) {
                                                pxaVar.responseHeadersStart(n1sVar);
                                            }
                                            jbtVarE.a = n6tVar2;
                                            jbtVarE.e = q1sVar.e;
                                            jbtVarE.k = jCurrentTimeMillis;
                                            jbtVarE.l = System.currentTimeMillis();
                                            kbtVarA = jbtVarE.a();
                                            i = kbtVarA.e;
                                        } else {
                                            jbt jbtVarE2 = ozaVar.e(false);
                                            jbtVarE2.getClass();
                                            if (z2) {
                                                pxaVar.responseHeadersStart(n1sVar);
                                            }
                                            jbtVarE2.a = n6tVar2;
                                            jbtVarE2.e = q1sVar.e;
                                            jbtVarE2.k = jCurrentTimeMillis;
                                            jbtVarE2.l = System.currentTimeMillis();
                                            kbtVarA = jbtVarE2.a();
                                            i = kbtVarA.e;
                                        }
                                        pxaVar.responseHeadersEnd(n1sVar, kbtVarA);
                                        if (this.a) {
                                            jbt jbtVarC = kbtVarA.c();
                                            jbtVarC.g = ozaVar.d(kbtVarA);
                                            kbtVarA2 = jbtVarC.a();
                                        } else {
                                            jbt jbtVarC2 = kbtVarA.c();
                                            jbtVarC2.g = ozaVar.d(kbtVarA);
                                            kbtVarA2 = jbtVarC2.a();
                                        }
                                        n6tVar = kbtVarA2.b;
                                        n6tVar.getClass();
                                        if ("close".equalsIgnoreCase(n6tVar.c.f("Connection"))) {
                                            pzaVar.getConnection().k();
                                        } else {
                                            strF = kbtVarA2.g.f("Connection");
                                            if (strF == null) {
                                                strF = null;
                                            }
                                            if ("close".equalsIgnoreCase(strF)) {
                                                pzaVar.getConnection().k();
                                            }
                                        }
                                        if (i != 204) {
                                            pbtVar = kbtVarA2.h;
                                            if (pbtVar != null) {
                                                jContentLength = pbtVar.contentLength();
                                            } else {
                                                jContentLength = -1;
                                            }
                                            if (jContentLength > 0) {
                                                StringBuilder sb = new StringBuilder("HTTP ");
                                                sb.append(i);
                                                sb.append(" had non-zero Content-Length: ");
                                                pbtVar2 = kbtVarA2.h;
                                                if (pbtVar2 != null) {
                                                    lValueOf = Long.valueOf(pbtVar2.contentLength());
                                                } else {
                                                    lValueOf = null;
                                                }
                                                sb.append(lValueOf);
                                                throw new ProtocolException(sb.toString());
                                            }
                                        } else {
                                            pbtVar = kbtVarA2.h;
                                            if (pbtVar != null) {
                                                jContentLength = pbtVar.contentLength();
                                            } else {
                                                jContentLength = -1;
                                            }
                                            if (jContentLength > 0) {
                                                StringBuilder sb2 = new StringBuilder("HTTP ");
                                                sb2.append(i);
                                                sb2.append(" had non-zero Content-Length: ");
                                                pbtVar2 = kbtVarA2.h;
                                                if (pbtVar2 != null) {
                                                    lValueOf = Long.valueOf(pbtVar2.contentLength());
                                                } else {
                                                    lValueOf = null;
                                                }
                                                sb2.append(lValueOf);
                                                throw new ProtocolException(sb2.toString());
                                            }
                                        }
                                        return kbtVarA2;
                                    }
                                }
                                z2 = z;
                                iOException2 = null;
                            } catch (IOException e7) {
                                e = e7;
                                pzaVar = pzaVar2;
                                objE = null;
                                if (e instanceof ConnectionShutdownException) {
                                    throw e;
                                }
                                throw e;
                            }
                        } catch (IOException e8) {
                            e = e8;
                        }
                    }
                    if (t6tVar != null) {
                        try {
                            if (!t6tVar.isDuplex()) {
                                try {
                                    pzaVar.c();
                                } catch (IOException e9) {
                                    pxaVar.requestFailed(n1sVar, e9);
                                    ozaVar.f(e9);
                                    throw e9;
                                }
                            }
                            E = objE;
                            iOException = iOException2;
                        } catch (IOException e10) {
                            e = e10;
                            if (e instanceof ConnectionShutdownException) {
                                throw e;
                            }
                            throw e;
                        }
                    } else {
                        pzaVar.c();
                        E = objE;
                        iOException = iOException2;
                    }
                } catch (IOException e11) {
                    e = e11;
                    pzaVar = pzaVar2;
                    pzaVar2 = null;
                    objE = pzaVar2;
                    if (e instanceof ConnectionShutdownException) {
                        throw e;
                    }
                    throw e;
                }
            } catch (IOException e12) {
                pxaVar.requestFailed(n1sVar, e12);
                ozaVar.f(e12);
                throw e12;
            }
        } catch (IOException e13) {
            e = e13;
        }
        if (E == 0) {
            E = ozaVar.e(false);
            E.getClass();
            if (z2) {
                pxaVar.responseHeadersStart(n1sVar);
                z2 = false;
            }
        }
        E.a = n6tVar2;
        E.e = q1sVar.e;
        E.k = jCurrentTimeMillis;
        E.l = System.currentTimeMillis();
        kbtVarA = E.a();
        i = kbtVarA.e;
        if (i != 100 || (102 <= i && i < 200)) {
            jbt jbtVarE3 = ozaVar.e(false);
            jbtVarE3.getClass();
            if (z2) {
                pxaVar.responseHeadersStart(n1sVar);
            }
            jbtVarE3.a = n6tVar2;
            jbtVarE3.e = q1sVar.e;
            jbtVarE3.k = jCurrentTimeMillis;
            jbtVarE3.l = System.currentTimeMillis();
            kbtVarA = jbtVarE3.a();
            i = kbtVarA.e;
        }
        pxaVar.responseHeadersEnd(n1sVar, kbtVarA);
        if (this.a || i != 101) {
            jbt jbtVarC3 = kbtVarA.c();
            jbtVarC3.g = ozaVar.d(kbtVarA);
            kbtVarA2 = jbtVarC3.a();
        } else {
            jbt jbtVarC4 = kbtVarA.c();
            jbtVarC4.g = ua20.c;
            kbtVarA2 = jbtVarC4.a();
        }
        n6tVar = kbtVarA2.b;
        n6tVar.getClass();
        if ("close".equalsIgnoreCase(n6tVar.c.f("Connection"))) {
            pzaVar.getConnection().k();
        } else {
            strF = kbtVarA2.g.f("Connection");
            if (strF == null) {
                strF = null;
            }
            if ("close".equalsIgnoreCase(strF)) {
                pzaVar.getConnection().k();
            }
        }
        if (i != 204 || i == 205) {
            pbtVar = kbtVarA2.h;
            if (pbtVar != null) {
                jContentLength = pbtVar.contentLength();
            } else {
                jContentLength = -1;
            }
            if (jContentLength > 0) {
                StringBuilder sb3 = new StringBuilder("HTTP ");
                sb3.append(i);
                sb3.append(" had non-zero Content-Length: ");
                pbtVar2 = kbtVarA2.h;
                if (pbtVar2 != null) {
                    lValueOf = Long.valueOf(pbtVar2.contentLength());
                } else {
                    lValueOf = null;
                }
                sb3.append(lValueOf);
                throw new ProtocolException(sb3.toString());
            }
        }
        return kbtVarA2;
    }
}
