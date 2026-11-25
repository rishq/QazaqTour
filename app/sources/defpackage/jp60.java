package defpackage;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class jp60 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public jp60(ji jiVar, boolean z, Uri uri, String str, String str2) {
        this.b = (byte) 2;
        this.e = z;
        this.f = uri;
        this.c = str;
        this.d = str2;
        this.g = jiVar;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00c6 A[Catch: RuntimeException -> 0x0066, TRY_ENTER, TryCatch #0 {RuntimeException -> 0x0066, blocks: (B:41:0x00c6, B:43:0x00d8, B:46:0x00e5, B:48:0x00eb, B:14:0x005d, B:20:0x006d, B:22:0x0073, B:24:0x0079, B:26:0x007f, B:28:0x0087, B:30:0x008f, B:32:0x0097, B:34:0x009f, B:36:0x00ab, B:38:0x00b9), top: B:94:0x005d }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00d8 A[Catch: RuntimeException -> 0x0066, TryCatch #0 {RuntimeException -> 0x0066, blocks: (B:41:0x00c6, B:43:0x00d8, B:46:0x00e5, B:48:0x00eb, B:14:0x005d, B:20:0x006d, B:22:0x0073, B:24:0x0079, B:26:0x007f, B:28:0x0087, B:30:0x008f, B:32:0x0097, B:34:0x009f, B:36:0x00ab, B:38:0x00b9), top: B:94:0x005d }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00e3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:53:0x010e  */
    /* JADX WARN: Code duplicated, block: B:56:0x0118  */
    /* JADX WARN: Code duplicated, block: B:57:0x011a A[Catch: RuntimeException -> 0x010b, TRY_LEAVE, TryCatch #2 {RuntimeException -> 0x010b, blocks: (B:5:0x0022, B:50:0x0102, B:54:0x0112, B:57:0x011a, B:61:0x0137, B:64:0x014c, B:63:0x0140, B:71:0x0162, B:73:0x0168, B:75:0x016e, B:77:0x0174, B:79:0x017a, B:81:0x0182, B:83:0x018a, B:85:0x0190, B:86:0x019e, B:10:0x0053), top: B:98:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0135 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x0137 A[Catch: RuntimeException -> 0x010b, TRY_ENTER, TryCatch #2 {RuntimeException -> 0x010b, blocks: (B:5:0x0022, B:50:0x0102, B:54:0x0112, B:57:0x011a, B:61:0x0137, B:64:0x014c, B:63:0x0140, B:71:0x0162, B:73:0x0168, B:75:0x016e, B:77:0x0174, B:79:0x017a, B:81:0x0182, B:83:0x018a, B:85:0x0190, B:86:0x019e, B:10:0x0053), top: B:98:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x0140 A[Catch: RuntimeException -> 0x010b, TryCatch #2 {RuntimeException -> 0x010b, blocks: (B:5:0x0022, B:50:0x0102, B:54:0x0112, B:57:0x011a, B:61:0x0137, B:64:0x014c, B:63:0x0140, B:71:0x0162, B:73:0x0168, B:75:0x016e, B:77:0x0174, B:79:0x017a, B:81:0x0182, B:83:0x018a, B:85:0x0190, B:86:0x019e, B:10:0x0053), top: B:98:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x015e  */
    /* JADX WARN: Code duplicated, block: B:73:0x0168 A[Catch: RuntimeException -> 0x010b, TryCatch #2 {RuntimeException -> 0x010b, blocks: (B:5:0x0022, B:50:0x0102, B:54:0x0112, B:57:0x011a, B:61:0x0137, B:64:0x014c, B:63:0x0140, B:71:0x0162, B:73:0x0168, B:75:0x016e, B:77:0x0174, B:79:0x017a, B:81:0x0182, B:83:0x018a, B:85:0x0190, B:86:0x019e, B:10:0x0053), top: B:98:0x0022 }] */
    @Override // java.lang.Runnable
    public final void run() {
        uq60 uq60Var;
        Bundle bundleG2;
        boolean z;
        String str;
        uq60 uq60Var2;
        vp40 vp40Var;
        uq60 uq60Var3;
        Bundle bundleG3;
        byte b = this.b;
        Object obj = this.f;
        Object obj2 = this.g;
        switch (b) {
            case 0:
                ou60 ou60VarQ = ((AppMeasurementDynamiteService) obj2).b.q();
                ou60VarQ.S1();
                ou60VarQ.Y1();
                ou60VarQ.c2(new ts60(ou60VarQ, this.c, this.d, ou60VarQ.n2(false), this.e, (q950) obj));
                break;
            case 1:
                ou60 ou60VarQ2 = ((ln60) ((uq60) obj2).c).q();
                ou60VarQ2.S1();
                ou60VarQ2.Y1();
                ou60VarQ2.c2(new ts60(ou60VarQ2, (AtomicReference) obj, this.c, this.d, ou60VarQ2.n2(false), this.e));
                break;
            default:
                Uri uri = (Uri) obj;
                String str2 = this.d;
                uq60 uq60Var4 = (uq60) ((ji) obj2).c;
                ln60 ln60Var = (ln60) uq60Var4.c;
                uq60Var4.S1();
                try {
                    qy60 qy60VarQ1 = uq60Var4.Q1();
                    vp40 vp40Var2 = uq60Var4.s;
                    ry60.a();
                    wu30 wu30Var = ln60Var.h;
                    wu30 wu30Var2 = ln60Var.h;
                    i460 i460Var = se40.S0;
                    boolean zE2 = wu30Var.e2(null, i460Var);
                    if (!TextUtils.isEmpty(str2)) {
                        if (!str2.contains("gclid")) {
                            if (zE2) {
                                uq60Var = uq60Var4;
                                try {
                                    if (!str2.contains("gbraid")) {
                                    }
                                    z = this.e;
                                    str = this.c;
                                    if (z) {
                                        qy60 qy60VarQ2 = uq60Var.Q1();
                                        ry60.a();
                                        bundleG3 = qy60VarQ2.g2(wu30Var2.e2(null, i460Var), uri);
                                        if (bundleG3 != null) {
                                            bundleG3.putString("_cis", "intent");
                                            if (!bundleG3.containsKey("gclid") && bundleG2 != null && bundleG2.containsKey("gclid")) {
                                                bundleG3.putString("_cer", "gclid=" + bundleG2.getString("gclid"));
                                            }
                                            uq60Var2 = uq60Var;
                                            uq60Var2.x2(str, "_cmp", bundleG3);
                                            vp40Var = vp40Var2;
                                            vp40Var.b(bundleG3, str);
                                        } else {
                                            uq60Var2 = uq60Var;
                                            vp40Var = vp40Var2;
                                        }
                                    } else {
                                        uq60Var2 = uq60Var;
                                        vp40Var = vp40Var2;
                                    }
                                    if (TextUtils.isEmpty(str2)) {
                                        uq60Var2.j().o.a(str2, "Activity created with referrer");
                                        if (!wu30Var2.e2(null, se40.p0)) {
                                            if (bundleG2 != null) {
                                                uq60Var2.x2(str, "_cmp", bundleG2);
                                                vp40Var.b(bundleG2, str);
                                            } else {
                                                uq60Var2.j().o.a(str2, "Referrer does not contain valid parameters");
                                            }
                                            ln60Var.o.getClass();
                                            uq60Var3 = uq60Var2;
                                            try {
                                                uq60Var3.j2("auto", "_ldl", null, true, System.currentTimeMillis());
                                            } catch (RuntimeException e) {
                                                e = e;
                                                uq60Var4 = uq60Var3;
                                                uq60Var4.j().h.a(e, "Throwable caught in handleReferrerForOnActivityCreated");
                                            }
                                        } else if (str2.contains("gclid") || (!str2.contains("utm_campaign") && !str2.contains("utm_source") && !str2.contains("utm_medium") && !str2.contains("utm_term") && !str2.contains("utm_content"))) {
                                            uq60Var2.j().o.b("Activity created with data 'referrer' without required params");
                                        } else if (!TextUtils.isEmpty(str2)) {
                                            ln60Var.o.getClass();
                                            uq60Var2.j2("auto", "_ldl", str2, true, System.currentTimeMillis());
                                        }
                                    }
                                } catch (RuntimeException e2) {
                                    e = e2;
                                    uq60Var4 = uq60Var;
                                    uq60Var4.j().h.a(e, "Throwable caught in handleReferrerForOnActivityCreated");
                                }
                            } else {
                                uq60Var = uq60Var4;
                            }
                            if (!str2.contains("utm_campaign") && !str2.contains("utm_source") && !str2.contains("utm_medium") && !str2.contains("utm_id") && !str2.contains("dclid") && !str2.contains("srsltid") && !str2.contains("sfmc_id")) {
                                qy60VarQ1.j().o.b("Activity created with data 'referrer' without required params");
                            }
                            z = this.e;
                            str = this.c;
                            if (z) {
                                qy60 qy60VarQ3 = uq60Var.Q1();
                                ry60.a();
                                bundleG3 = qy60VarQ3.g2(wu30Var2.e2(null, i460Var), uri);
                                if (bundleG3 != null) {
                                    bundleG3.putString("_cis", "intent");
                                    if (!bundleG3.containsKey("gclid")) {
                                        bundleG3.putString("_cer", "gclid=" + bundleG2.getString("gclid"));
                                    }
                                    uq60Var2 = uq60Var;
                                    uq60Var2.x2(str, "_cmp", bundleG3);
                                    vp40Var = vp40Var2;
                                    vp40Var.b(bundleG3, str);
                                } else {
                                    uq60Var2 = uq60Var;
                                    vp40Var = vp40Var2;
                                }
                            } else {
                                uq60Var2 = uq60Var;
                                vp40Var = vp40Var2;
                            }
                            if (TextUtils.isEmpty(str2)) {
                                uq60Var2.j().o.a(str2, "Activity created with referrer");
                                if (!wu30Var2.e2(null, se40.p0)) {
                                    if (str2.contains("gclid")) {
                                    }
                                    uq60Var2.j().o.b("Activity created with data 'referrer' without required params");
                                } else {
                                    if (bundleG2 != null) {
                                        uq60Var2.x2(str, "_cmp", bundleG2);
                                        vp40Var.b(bundleG2, str);
                                    } else {
                                        uq60Var2.j().o.a(str2, "Referrer does not contain valid parameters");
                                    }
                                    ln60Var.o.getClass();
                                    uq60Var3 = uq60Var2;
                                    uq60Var3.j2("auto", "_ldl", null, true, System.currentTimeMillis());
                                }
                            }
                        } else {
                            uq60Var = uq60Var4;
                        }
                        bundleG2 = qy60VarQ1.g2(zE2, Uri.parse("https://google.com/search?".concat(str2)));
                        if (bundleG2 != null) {
                            bundleG2.putString("_cis", "referrer");
                        }
                        z = this.e;
                        str = this.c;
                        if (z) {
                            qy60 qy60VarQ4 = uq60Var.Q1();
                            ry60.a();
                            bundleG3 = qy60VarQ4.g2(wu30Var2.e2(null, i460Var), uri);
                            if (bundleG3 != null) {
                                bundleG3.putString("_cis", "intent");
                                if (!bundleG3.containsKey("gclid")) {
                                    bundleG3.putString("_cer", "gclid=" + bundleG2.getString("gclid"));
                                }
                                uq60Var2 = uq60Var;
                                uq60Var2.x2(str, "_cmp", bundleG3);
                                vp40Var = vp40Var2;
                                vp40Var.b(bundleG3, str);
                            } else {
                                uq60Var2 = uq60Var;
                                vp40Var = vp40Var2;
                            }
                        } else {
                            uq60Var2 = uq60Var;
                            vp40Var = vp40Var2;
                        }
                        if (TextUtils.isEmpty(str2)) {
                            uq60Var2.j().o.a(str2, "Activity created with referrer");
                            if (!wu30Var2.e2(null, se40.p0)) {
                                if (str2.contains("gclid")) {
                                }
                                uq60Var2.j().o.b("Activity created with data 'referrer' without required params");
                            } else {
                                if (bundleG2 != null) {
                                    uq60Var2.x2(str, "_cmp", bundleG2);
                                    vp40Var.b(bundleG2, str);
                                } else {
                                    uq60Var2.j().o.a(str2, "Referrer does not contain valid parameters");
                                }
                                ln60Var.o.getClass();
                                uq60Var3 = uq60Var2;
                                uq60Var3.j2("auto", "_ldl", null, true, System.currentTimeMillis());
                            }
                        }
                    } else {
                        uq60Var = uq60Var4;
                    }
                    bundleG2 = null;
                    z = this.e;
                    str = this.c;
                    if (z) {
                        qy60 qy60VarQ5 = uq60Var.Q1();
                        ry60.a();
                        bundleG3 = qy60VarQ5.g2(wu30Var2.e2(null, i460Var), uri);
                        if (bundleG3 != null) {
                            bundleG3.putString("_cis", "intent");
                            if (!bundleG3.containsKey("gclid")) {
                                bundleG3.putString("_cer", "gclid=" + bundleG2.getString("gclid"));
                            }
                            uq60Var2 = uq60Var;
                            uq60Var2.x2(str, "_cmp", bundleG3);
                            vp40Var = vp40Var2;
                            vp40Var.b(bundleG3, str);
                        } else {
                            uq60Var2 = uq60Var;
                            vp40Var = vp40Var2;
                        }
                    } else {
                        uq60Var2 = uq60Var;
                        vp40Var = vp40Var2;
                    }
                    if (TextUtils.isEmpty(str2)) {
                        uq60Var2.j().o.a(str2, "Activity created with referrer");
                        if (!wu30Var2.e2(null, se40.p0)) {
                            if (str2.contains("gclid")) {
                            }
                            uq60Var2.j().o.b("Activity created with data 'referrer' without required params");
                        } else {
                            if (bundleG2 != null) {
                                uq60Var2.x2(str, "_cmp", bundleG2);
                                vp40Var.b(bundleG2, str);
                            } else {
                                uq60Var2.j().o.a(str2, "Referrer does not contain valid parameters");
                            }
                            ln60Var.o.getClass();
                            uq60Var3 = uq60Var2;
                            uq60Var3.j2("auto", "_ldl", null, true, System.currentTimeMillis());
                        }
                    }
                } catch (RuntimeException e3) {
                    e = e3;
                }
                break;
        }
    }

    public /* synthetic */ jp60(Object obj, Object obj2, String str, String str2, boolean z, byte b) {
        this.b = b;
        this.f = obj2;
        this.c = str;
        this.d = str2;
        this.e = z;
        this.g = obj;
    }
}
