package com.google.firebase.perf.network;

import com.google.firebase.perf.util.Timer;
import defpackage.ar00;
import defpackage.dtg;
import defpackage.pym;
import defpackage.qym;
import defpackage.rr4;
import java.io.IOException;
import org.apache.http.HttpHost;
import org.apache.http.HttpRequest;
import org.apache.http.HttpResponse;
import org.apache.http.client.HttpClient;
import org.apache.http.client.ResponseHandler;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.protocol.HttpContext;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public class FirebasePerfHttpClient {
    public static HttpResponse execute(HttpClient httpClient, HttpHost httpHost, HttpRequest httpRequest) throws IOException {
        Timer timer = new Timer();
        pym pymVar = new pym(ar00.t);
        try {
            pymVar.l(httpHost.toURI() + httpRequest.getRequestLine().getUri());
            pymVar.c(httpRequest.getRequestLine().getMethod());
            Long lA = qym.a(httpRequest);
            if (lA != null) {
                pymVar.g(lA.longValue());
            }
            timer.c();
            pymVar.h(timer.b);
            HttpResponse httpResponseExecute = httpClient.execute(httpHost, httpRequest);
            pymVar.k(timer.a());
            pymVar.e(httpResponseExecute.getStatusLine().getStatusCode());
            Long lA2 = qym.a(httpResponseExecute);
            if (lA2 != null) {
                pymVar.j(lA2.longValue());
            }
            String strB = qym.b(httpResponseExecute);
            if (strB != null) {
                pymVar.i(strB);
            }
            pymVar.b();
            return httpResponseExecute;
        } catch (IOException e) {
            rr4.A(timer, pymVar, pymVar);
            throw e;
        }
    }

    public static HttpResponse execute(HttpClient httpClient, HttpUriRequest httpUriRequest, HttpContext httpContext) throws IOException {
        Timer timer = new Timer();
        pym pymVar = new pym(ar00.t);
        try {
            pymVar.l(httpUriRequest.getURI().toString());
            pymVar.c(httpUriRequest.getMethod());
            Long lA = qym.a(httpUriRequest);
            if (lA != null) {
                pymVar.g(lA.longValue());
            }
            timer.c();
            pymVar.h(timer.b);
            HttpResponse httpResponseExecute = httpClient.execute(httpUriRequest, httpContext);
            pymVar.k(timer.a());
            pymVar.e(httpResponseExecute.getStatusLine().getStatusCode());
            Long lA2 = qym.a(httpResponseExecute);
            if (lA2 != null) {
                pymVar.j(lA2.longValue());
            }
            String strB = qym.b(httpResponseExecute);
            if (strB != null) {
                pymVar.i(strB);
            }
            pymVar.b();
            return httpResponseExecute;
        } catch (IOException e) {
            rr4.A(timer, pymVar, pymVar);
            throw e;
        }
    }

    public static <T> T execute(HttpClient httpClient, HttpUriRequest httpUriRequest, ResponseHandler<T> responseHandler) throws IOException {
        Timer timer = new Timer();
        pym pymVar = new pym(ar00.t);
        try {
            pymVar.l(httpUriRequest.getURI().toString());
            pymVar.c(httpUriRequest.getMethod());
            Long lA = qym.a(httpUriRequest);
            if (lA != null) {
                pymVar.g(lA.longValue());
            }
            timer.c();
            pymVar.h(timer.b);
            return (T) httpClient.execute(httpUriRequest, new dtg(responseHandler, timer, pymVar));
        } catch (IOException e) {
            rr4.A(timer, pymVar, pymVar);
            throw e;
        }
    }

    public static <T> T execute(HttpClient httpClient, HttpUriRequest httpUriRequest, ResponseHandler<T> responseHandler, HttpContext httpContext) throws IOException {
        Timer timer = new Timer();
        pym pymVar = new pym(ar00.t);
        try {
            pymVar.l(httpUriRequest.getURI().toString());
            pymVar.c(httpUriRequest.getMethod());
            Long lA = qym.a(httpUriRequest);
            if (lA != null) {
                pymVar.g(lA.longValue());
            }
            timer.c();
            pymVar.h(timer.b);
            return (T) httpClient.execute(httpUriRequest, new dtg(responseHandler, timer, pymVar), httpContext);
        } catch (IOException e) {
            rr4.A(timer, pymVar, pymVar);
            throw e;
        }
    }

    public static HttpResponse execute(HttpClient httpClient, HttpUriRequest httpUriRequest) throws IOException {
        Timer timer = new Timer();
        pym pymVar = new pym(ar00.t);
        try {
            pymVar.l(httpUriRequest.getURI().toString());
            pymVar.c(httpUriRequest.getMethod());
            Long lA = qym.a(httpUriRequest);
            if (lA != null) {
                pymVar.g(lA.longValue());
            }
            timer.c();
            pymVar.h(timer.b);
            HttpResponse httpResponseExecute = httpClient.execute(httpUriRequest);
            pymVar.k(timer.a());
            pymVar.e(httpResponseExecute.getStatusLine().getStatusCode());
            Long lA2 = qym.a(httpResponseExecute);
            if (lA2 != null) {
                pymVar.j(lA2.longValue());
            }
            String strB = qym.b(httpResponseExecute);
            if (strB != null) {
                pymVar.i(strB);
            }
            pymVar.b();
            return httpResponseExecute;
        } catch (IOException e) {
            rr4.A(timer, pymVar, pymVar);
            throw e;
        }
    }

    public static HttpResponse execute(HttpClient httpClient, HttpHost httpHost, HttpRequest httpRequest, HttpContext httpContext) throws IOException {
        Timer timer = new Timer();
        pym pymVar = new pym(ar00.t);
        try {
            pymVar.l(httpHost.toURI() + httpRequest.getRequestLine().getUri());
            pymVar.c(httpRequest.getRequestLine().getMethod());
            Long lA = qym.a(httpRequest);
            if (lA != null) {
                pymVar.g(lA.longValue());
            }
            timer.c();
            pymVar.h(timer.b);
            HttpResponse httpResponseExecute = httpClient.execute(httpHost, httpRequest, httpContext);
            pymVar.k(timer.a());
            pymVar.e(httpResponseExecute.getStatusLine().getStatusCode());
            Long lA2 = qym.a(httpResponseExecute);
            if (lA2 != null) {
                pymVar.j(lA2.longValue());
            }
            String strB = qym.b(httpResponseExecute);
            if (strB != null) {
                pymVar.i(strB);
            }
            pymVar.b();
            return httpResponseExecute;
        } catch (IOException e) {
            rr4.A(timer, pymVar, pymVar);
            throw e;
        }
    }

    public static <T> T execute(HttpClient httpClient, HttpHost httpHost, HttpRequest httpRequest, ResponseHandler<? extends T> responseHandler) throws IOException {
        Timer timer = new Timer();
        pym pymVar = new pym(ar00.t);
        try {
            pymVar.l(httpHost.toURI() + httpRequest.getRequestLine().getUri());
            pymVar.c(httpRequest.getRequestLine().getMethod());
            Long lA = qym.a(httpRequest);
            if (lA != null) {
                pymVar.g(lA.longValue());
            }
            timer.c();
            pymVar.h(timer.b);
            return (T) httpClient.execute(httpHost, httpRequest, new dtg(responseHandler, timer, pymVar));
        } catch (IOException e) {
            rr4.A(timer, pymVar, pymVar);
            throw e;
        }
    }

    public static <T> T execute(HttpClient httpClient, HttpHost httpHost, HttpRequest httpRequest, ResponseHandler<? extends T> responseHandler, HttpContext httpContext) throws IOException {
        Timer timer = new Timer();
        pym pymVar = new pym(ar00.t);
        try {
            pymVar.l(httpHost.toURI() + httpRequest.getRequestLine().getUri());
            pymVar.c(httpRequest.getRequestLine().getMethod());
            Long lA = qym.a(httpRequest);
            if (lA != null) {
                pymVar.g(lA.longValue());
            }
            timer.c();
            pymVar.h(timer.b);
            return (T) httpClient.execute(httpHost, httpRequest, new dtg(responseHandler, timer, pymVar), httpContext);
        } catch (IOException e) {
            rr4.A(timer, pymVar, pymVar);
            throw e;
        }
    }
}
