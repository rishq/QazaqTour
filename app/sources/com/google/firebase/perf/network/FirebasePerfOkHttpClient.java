package com.google.firebase.perf.network;

import com.google.firebase.perf.util.Timer;
import defpackage.ar00;
import defpackage.e0a;
import defpackage.jw3;
import defpackage.kbt;
import defpackage.n1s;
import defpackage.n5g;
import defpackage.n6t;
import defpackage.pbt;
import defpackage.pym;
import defpackage.qym;
import defpackage.t6t;
import defpackage.usk;
import defpackage.xv3;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class FirebasePerfOkHttpClient {
    public static void a(kbt kbtVar, pym pymVar, long j, long j2) {
        n6t n6tVar = kbtVar.b;
        if (n6tVar == null) {
            return;
        }
        pymVar.l(n6tVar.a.j().toString());
        pymVar.c(n6tVar.b);
        t6t t6tVar = n6tVar.d;
        if (t6tVar != null) {
            long jContentLength = t6tVar.contentLength();
            if (jContentLength != -1) {
                pymVar.g(jContentLength);
            }
        }
        pbt pbtVar = kbtVar.h;
        if (pbtVar != null) {
            long jContentLength2 = pbtVar.contentLength();
            if (jContentLength2 != -1) {
                pymVar.j(jContentLength2);
            }
            usk uskVarContentType = pbtVar.contentType();
            if (uskVarContentType != null) {
                pymVar.i(uskVarContentType.a);
            }
        }
        pymVar.e(kbtVar.e);
        pymVar.h(j);
        pymVar.k(j2);
        pymVar.b();
    }

    public static void enqueue(xv3 xv3Var, jw3 jw3Var) {
        Timer timer = new Timer();
        n1s n1sVar = (n1s) xv3Var;
        n1sVar.c(new e0a(jw3Var, ar00.t, timer, timer.b));
    }

    public static kbt execute(xv3 xv3Var) throws IOException {
        pym pymVar = new pym(ar00.t);
        Timer timer = new Timer();
        long j = timer.b;
        try {
            kbt kbtVarD = ((n1s) xv3Var).d();
            a(kbtVarD, pymVar, j, timer.a());
            return kbtVarD;
        } catch (IOException e) {
            n6t n6tVar = ((n1s) xv3Var).c;
            if (n6tVar != null) {
                n5g n5gVar = n6tVar.a;
                if (n5gVar != null) {
                    pymVar.l(n5gVar.j().toString());
                }
                String str = n6tVar.b;
                if (str != null) {
                    pymVar.c(str);
                }
            }
            pymVar.h(j);
            pymVar.k(timer.a());
            qym.c(pymVar);
            throw e;
        }
    }
}
