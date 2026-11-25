package com.google.firebase.perf.network;

import com.google.firebase.perf.util.Timer;
import defpackage.ar00;
import defpackage.atg;
import defpackage.btg;
import defpackage.ecf;
import defpackage.pym;
import defpackage.qym;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class FirebasePerfUrlConnection {
    public static Object getContent(URL url) throws IOException {
        ecf ecfVar = new ecf((Object) url, (byte) 29);
        ar00 ar00Var = ar00.t;
        Timer timer = new Timer();
        timer.c();
        long j = timer.b;
        pym pymVar = new pym(ar00Var);
        try {
            URLConnection uRLConnectionN = ecfVar.n();
            if (uRLConnectionN instanceof HttpsURLConnection) {
                return new btg((HttpsURLConnection) uRLConnectionN, timer, pymVar).a.b();
            }
            return uRLConnectionN instanceof HttpURLConnection ? new atg((HttpURLConnection) uRLConnectionN, timer, pymVar).getContent() : uRLConnectionN.getContent();
        } catch (IOException e) {
            pymVar.h(j);
            pymVar.k(timer.a());
            pymVar.l(ecfVar.toString());
            qym.c(pymVar);
            throw e;
        }
    }

    public static Object instrument(Object obj) throws IOException {
        if (obj instanceof HttpsURLConnection) {
            return new btg((HttpsURLConnection) obj, new Timer(), new pym(ar00.t));
        }
        return obj instanceof HttpURLConnection ? new atg((HttpURLConnection) obj, new Timer(), new pym(ar00.t)) : obj;
    }

    public static InputStream openStream(URL url) throws IOException {
        ecf ecfVar = new ecf((Object) url, (byte) 29);
        ar00 ar00Var = ar00.t;
        Timer timer = new Timer();
        if (!ar00Var.d.get()) {
            return ecfVar.n().getInputStream();
        }
        timer.c();
        long j = timer.b;
        pym pymVar = new pym(ar00Var);
        try {
            URLConnection uRLConnectionN = ecfVar.n();
            if (uRLConnectionN instanceof HttpsURLConnection) {
                return new btg((HttpsURLConnection) uRLConnectionN, timer, pymVar).a.e();
            }
            return uRLConnectionN instanceof HttpURLConnection ? new atg((HttpURLConnection) uRLConnectionN, timer, pymVar).getInputStream() : uRLConnectionN.getInputStream();
        } catch (IOException e) {
            pymVar.h(j);
            pymVar.k(timer.a());
            pymVar.l(ecfVar.toString());
            qym.c(pymVar);
            throw e;
        }
    }

    public static Object getContent(URL url, Class[] clsArr) throws IOException {
        ecf ecfVar = new ecf((Object) url, (byte) 29);
        ar00 ar00Var = ar00.t;
        Timer timer = new Timer();
        timer.c();
        long j = timer.b;
        pym pymVar = new pym(ar00Var);
        try {
            URLConnection uRLConnectionN = ecfVar.n();
            if (uRLConnectionN instanceof HttpsURLConnection) {
                return new btg((HttpsURLConnection) uRLConnectionN, timer, pymVar).a.c(clsArr);
            }
            if (uRLConnectionN instanceof HttpURLConnection) {
                return new atg((HttpURLConnection) uRLConnectionN, timer, pymVar).getContent(clsArr);
            }
            return uRLConnectionN.getContent(clsArr);
        } catch (IOException e) {
            pymVar.h(j);
            pymVar.k(timer.a());
            pymVar.l(ecfVar.toString());
            qym.c(pymVar);
            throw e;
        }
    }
}
