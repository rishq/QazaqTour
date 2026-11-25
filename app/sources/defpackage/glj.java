package defpackage;

import android.content.Context;
import android.util.Pair;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.HashMap;
import java.util.concurrent.Callable;
import java.util.zip.GZIPInputStream;
import java.util.zip.ZipInputStream;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class glj implements Callable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;

    public /* synthetic */ glj(Context context, String str, String str2, byte b) {
        this.b = b;
        this.c = context;
        this.d = str;
        this.e = str2;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x009f  */
    @Override // java.util.concurrent.Callable
    public final Object call() throws Throwable {
        elj eljVar;
        Throwable th;
        Exception exc;
        hmj hmjVar;
        elj eljVar2;
        Pair pair;
        hmj hmjVarH;
        owm owmVar;
        switch (this.b) {
            case 0:
                Context context = this.c;
                String str = this.d;
                String str2 = this.e;
                pxm pxmVar = fnh.b;
                if (pxmVar == null) {
                    synchronized (pxm.class) {
                        try {
                            pxmVar = fnh.b;
                            if (pxmVar == null) {
                                Context applicationContext = context.getApplicationContext();
                                owm owmVar2 = fnh.c;
                                if (owmVar2 == null) {
                                    synchronized (owm.class) {
                                        try {
                                            owmVar = fnh.c;
                                            if (owmVar == null) {
                                                owmVar = new owm((Object) new mqe(applicationContext, (byte) 25), (byte) 0);
                                                fnh.c = owmVar;
                                            }
                                        } catch (Throwable th2) {
                                            throw th2;
                                        }
                                        break;
                                    }
                                    owmVar2 = owmVar;
                                }
                                pxmVar = new pxm(owmVar2, new pw5());
                                fnh.b = pxmVar;
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                }
                pxm pxmVar2 = pxmVar;
                gp8 gp8Var = null;
                if (str2 != null) {
                    try {
                        File fileE0 = ((owm) pxmVar2.b).e0(str);
                        if (fileE0 == null) {
                            pair = null;
                        } else {
                            FileInputStream fileInputStream = new FileInputStream(fileE0);
                            iwc iwcVar = fileE0.getAbsolutePath().endsWith(".zip") ? iwc.ZIP : fileE0.getAbsolutePath().endsWith(".gz") ? iwc.GZIP : iwc.JSON;
                            fileE0.getAbsolutePath();
                            ygj.a();
                            pair = new Pair(iwcVar, fileInputStream);
                        }
                    } catch (FileNotFoundException unused) {
                    }
                    if (pair == null) {
                        eljVar = null;
                    } else {
                        iwc iwcVar2 = (iwc) pair.first;
                        InputStream inputStream = (InputStream) pair.second;
                        int i = oxm.a[iwcVar2.ordinal()];
                        if (i == 1) {
                            hmjVarH = jlj.h(context, new ZipInputStream(inputStream), str2);
                        } else if (i != 2) {
                            HashMap map = jlj.a;
                            hmjVarH = jlj.e(t3o.b(inputStream), str2);
                        } else {
                            try {
                                GZIPInputStream gZIPInputStream = new GZIPInputStream(inputStream);
                                HashMap map2 = jlj.a;
                                hmjVarH = jlj.e(t3o.b(gZIPInputStream), str2);
                            } catch (IOException e) {
                                hmjVarH = new hmj(e);
                            }
                        }
                        eljVar = hmjVarH.a;
                        if (eljVar == null) {
                            eljVar = null;
                        }
                    }
                    break;
                } else {
                    eljVar = null;
                }
                if (eljVar != null) {
                    hmjVar = new hmj(eljVar);
                } else {
                    ygj.a();
                    ygj.a();
                    try {
                        try {
                            gp8 gp8VarG = pw5.g(str);
                            try {
                                HttpURLConnection httpURLConnection = (HttpURLConnection) gp8VarG.c;
                                try {
                                    if (httpURLConnection.getResponseCode() / 100 == 2) {
                                        hmjVar = pxmVar2.r(context, str, httpURLConnection.getInputStream(), httpURLConnection.getContentType(), str2);
                                        elj eljVar3 = hmjVar.a;
                                        ygj.a();
                                    } else {
                                        hmjVar = new hmj(new IllegalArgumentException(gp8VarG.b()));
                                    }
                                } catch (IOException unused2) {
                                }
                                try {
                                    gp8VarG.close();
                                } catch (IOException e2) {
                                    ygj.c("LottieFetchResult close failed ", e2);
                                }
                                break;
                            } catch (Exception e3) {
                                exc = e3;
                                gp8Var = gp8VarG;
                                hmj hmjVar2 = new hmj(exc);
                                if (gp8Var != null) {
                                    try {
                                        gp8Var.close();
                                    } catch (IOException e4) {
                                        ygj.c("LottieFetchResult close failed ", e4);
                                    }
                                }
                                hmjVar = hmjVar2;
                                break;
                            } catch (Throwable th4) {
                                th = th4;
                                gp8Var = gp8VarG;
                                if (gp8Var == null) {
                                    throw th;
                                }
                                try {
                                    gp8Var.close();
                                    throw th;
                                } catch (IOException e5) {
                                    ygj.c("LottieFetchResult close failed ", e5);
                                    throw th;
                                }
                            }
                        } catch (Exception e6) {
                            exc = e6;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                    }
                }
                if (str2 != null && (eljVar2 = hmjVar.a) != null) {
                    flj.b.a.d(str2, eljVar2);
                }
                return hmjVar;
            default:
                return jlj.b(this.c, this.d, this.e);
        }
    }
}
