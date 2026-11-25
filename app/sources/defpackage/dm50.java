package defpackage;

import android.os.Bundle;
import android.os.RemoteException;
import java.io.IOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class dm50 implements Runnable {
    public final /* synthetic */ byte b = 0;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final /* synthetic */ Object h;

    public dm50(pe60 pe60Var, String str, URL url, byte[] bArr, Map map, lg60 lg60Var) {
        this.h = pe60Var;
        cn1.u(str);
        cn1.x(url);
        this.c = url;
        this.d = bArr;
        this.e = lg60Var;
        this.f = str;
        this.g = map;
    }

    /* JADX WARN: Code duplicated, block: B:55:0x0127  */
    /* JADX WARN: Code duplicated, block: B:64:0x0159  */
    /* JADX WARN: Code duplicated, block: B:73:0x0145 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x0113 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        HttpURLConnection httpURLConnection;
        Map<String, List<String>> map;
        IOException iOException;
        int responseCode;
        Map<String, List<String>> map2;
        Throwable th;
        int i = 0;
        switch (this.b) {
            case 0:
                hm50 hm50Var = (hm50) this.c;
                ck40 ck40Var = (ck40) this.d;
                Bundle bundle = (Bundle) this.e;
                List list = (List) this.f;
                ej50 ej50Var = (ej50) this.g;
                sp40 sp40Var = (sp40) this.h;
                try {
                    ck40Var.U0(new ngn(hm50Var.d), hm50Var.j, bundle, (Bundle) list.get(0), hm50Var.e.e, ej50Var);
                    return;
                } catch (RemoteException e) {
                    sp40Var.b(e);
                    return;
                }
            default:
                String str = (String) this.f;
                byte[] bArr = (byte[]) this.d;
                pe60 pe60Var = (pe60) this.h;
                dn60 dn60Var = ((ln60) pe60Var.c).k;
                ln60.e(dn60Var);
                dn60Var.g2();
                OutputStream outputStream = null;
                try {
                    URL url = (URL) this.c;
                    synchronized (e250.class) {
                    }
                    URLConnection uRLConnectionOpenConnection = url.openConnection();
                    if (!(uRLConnectionOpenConnection instanceof HttpURLConnection)) {
                        throw new IOException("Failed to obtain HTTP connection");
                    }
                    httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                    httpURLConnection.setDefaultUseCaches(false);
                    httpURLConnection.setConnectTimeout(60000);
                    httpURLConnection.setReadTimeout(61000);
                    httpURLConnection.setInstanceFollowRedirects(false);
                    httpURLConnection.setDoInput(true);
                    try {
                        Map map3 = (Map) this.g;
                        if (map3 != null) {
                            for (Map.Entry entry : map3.entrySet()) {
                                httpURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                            }
                        }
                        if (bArr != null) {
                            byte[] bArrH2 = pe60Var.V1().H2(bArr);
                            pe60Var.j().p.a(Integer.valueOf(bArrH2.length), "Uploading data. size");
                            httpURLConnection.setDoOutput(true);
                            httpURLConnection.addRequestProperty("Content-Encoding", "gzip");
                            httpURLConnection.setFixedLengthStreamingMode(bArrH2.length);
                            httpURLConnection.connect();
                            OutputStream outputStream2 = httpURLConnection.getOutputStream();
                            try {
                                outputStream2.write(bArrH2);
                                outputStream2.close();
                            } catch (IOException e2) {
                                iOException = e2;
                                responseCode = 0;
                                map2 = null;
                                outputStream = outputStream2;
                                if (outputStream != null) {
                                    try {
                                        outputStream.close();
                                    } catch (IOException e3) {
                                        pe60Var.j().h.c("Error closing HTTP compressed POST connection output stream. appId", qc60.a2(str), e3);
                                    }
                                    break;
                                }
                                if (httpURLConnection != null) {
                                    httpURLConnection.disconnect();
                                }
                                pe60Var.m().d2(new ec60((String) this.f, (lg60) this.e, responseCode, iOException, (byte[]) null, map2));
                                return;
                            } catch (Throwable th2) {
                                th = th2;
                                map = null;
                                outputStream = outputStream2;
                                th = th;
                                if (outputStream != null) {
                                    try {
                                        outputStream.close();
                                    } catch (IOException e4) {
                                        pe60Var.j().h.c("Error closing HTTP compressed POST connection output stream. appId", qc60.a2(str), e4);
                                    }
                                    break;
                                }
                                if (httpURLConnection != null) {
                                    httpURLConnection.disconnect();
                                }
                                pe60Var.m().d2(new ec60((String) this.f, (lg60) this.e, i, (IOException) null, (byte[]) null, map));
                                throw th;
                            }
                        }
                        responseCode = httpURLConnection.getResponseCode();
                        try {
                            Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
                            try {
                                byte[] bArrE2 = pe60.E2(httpURLConnection);
                                httpURLConnection.disconnect();
                                pe60Var.m().d2(new ec60((String) this.f, (lg60) this.e, responseCode, (IOException) null, bArrE2, headerFields));
                                return;
                            } catch (IOException e5) {
                                e = e5;
                                map2 = headerFields;
                                iOException = e;
                                if (outputStream != null) {
                                    outputStream.close();
                                    break;
                                }
                                if (httpURLConnection != null) {
                                    httpURLConnection.disconnect();
                                }
                                pe60Var.m().d2(new ec60((String) this.f, (lg60) this.e, responseCode, iOException, (byte[]) null, map2));
                                return;
                            } catch (Throwable th3) {
                                th = th3;
                                i = responseCode;
                                map = headerFields;
                                if (outputStream != null) {
                                    outputStream.close();
                                    break;
                                }
                                if (httpURLConnection != null) {
                                    httpURLConnection.disconnect();
                                }
                                pe60Var.m().d2(new ec60((String) this.f, (lg60) this.e, i, (IOException) null, (byte[]) null, map));
                                throw th;
                            }
                        } catch (IOException e6) {
                            e = e6;
                            map2 = null;
                        } catch (Throwable th4) {
                            th = th4;
                            map = null;
                            i = responseCode;
                        }
                    } catch (IOException e7) {
                        iOException = e7;
                        responseCode = 0;
                        map2 = null;
                    } catch (Throwable th5) {
                        th = th5;
                        map = null;
                    }
                } catch (IOException e8) {
                    iOException = e8;
                    responseCode = 0;
                    httpURLConnection = null;
                    map2 = null;
                } catch (Throwable th6) {
                    th = th6;
                    httpURLConnection = null;
                    map = null;
                }
                break;
        }
    }

    public /* synthetic */ dm50(hm50 hm50Var, ck40 ck40Var, Bundle bundle, List list, ej50 ej50Var, sp40 sp40Var) {
        this.c = hm50Var;
        this.d = ck40Var;
        this.e = bundle;
        this.f = list;
        this.g = ej50Var;
        this.h = sp40Var;
    }
}
