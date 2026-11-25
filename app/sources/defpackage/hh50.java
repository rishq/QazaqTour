package defpackage;

import android.content.Intent;
import android.net.Uri;
import com.google.android.gms.ads.internal.client.zzm;
import com.google.android.gms.ads.internal.client.zzx;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.ads.internal.overlay.zzc;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import io.netty.handler.codec.http.HttpConstants;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class hh50 implements g560 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ hh50(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x009a  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:78:0x00b1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // defpackage.g560
    public final lpi a(Object obj) {
        gu50 gu50Var;
        boolean z;
        k460 k460Var;
        cr50 cr50Var;
        ir50 ir50Var;
        switch (this.a) {
            case 0:
                ih50 ih50Var = (ih50) this.b;
                Uri uri = (Uri) this.c;
                zp50 zp50Var = (zp50) this.d;
                fp50 fp50Var = (fp50) this.e;
                hp50 hp50Var = (hp50) this.f;
                try {
                    Intent intent = (Intent) new o0n().a().c;
                    intent.setData(uri);
                    zzc zzcVar = new zzc(intent, null);
                    sp40 sp40Var = new sp40();
                    hv40 hv40VarA = ((iv40) ih50Var.c).a(new tnt(zp50Var, fp50Var, (String) null), new m330(new g620(ih50Var, sp40Var, (byte) 22), null, HttpConstants.CR));
                    sp40Var.a(new AdOverlayInfoParcel(zzcVar, null, (y150) hv40VarA.r.g(), null, new VersionInfoParcel(0, 0, false), null, null, hp50Var.b));
                    ((ep50) ih50Var.e).c(2, 3);
                    return ha50.e(hv40VarA.h());
                } catch (Throwable th) {
                    zvz.U("Error in CustomTabsAdRenderer", th);
                    throw th;
                }
            default:
                k3l k3lVar = (k3l) this.b;
                ne20 ne20Var = (ne20) this.c;
                bo50 bo50Var = (bo50) this.d;
                ko50 ko50Var = (ko50) this.e;
                l050 l050Var = (l050) this.f;
                do50 do50Var = (do50) obj;
                if (do50Var != null) {
                    ko50 ko50Var2 = bo50Var.a;
                    ne20 ne20Var2 = bo50Var.b;
                    zzm zzmVar = bo50Var.c;
                    String str = bo50Var.d;
                    Executor executor = bo50Var.e;
                    zzx zzxVar = bo50Var.f;
                    cr50 cr50Var2 = do50Var.a;
                    bo50 bo50Var2 = new bo50(ko50Var2, ne20Var2, zzmVar, str, executor, zzxVar, cr50Var2);
                    if (do50Var.c != null) {
                        k3lVar.g = null;
                        ir50 ir50Var2 = (ir50) k3lVar.e;
                        synchronized (ir50Var2) {
                            ir50Var2.c.add(bo50Var2);
                        }
                        return k3lVar.R(do50Var.c, ne20Var);
                    }
                    ir50 ir50Var3 = (ir50) k3lVar.e;
                    synchronized (ir50Var3) {
                        ir50Var3.e = (byte) 2;
                        synchronized (ir50Var3) {
                            gu50Var = ir50Var3.d;
                            z = gu50Var == null;
                        }
                        if (k460Var != null) {
                            k3lVar.g = null;
                            return ha50.h(k460Var, new jg40(k3lVar, (byte) 15), (Executor) k3lVar.h);
                        }
                        ir50Var = (ir50) k3lVar.e;
                        synchronized (ir50Var) {
                            ir50Var.c.add(bo50Var2);
                        }
                        ne20Var = new ne20((jo50) ne20Var.d, do50Var.b, false, (byte) 22);
                    }
                    if (z) {
                        k460Var = null;
                    } else {
                        synchronized (gu50Var) {
                            try {
                                if (gu50Var.b || gu50Var.a || (cr50Var = ((bo50) gu50Var.c).g) == null || !cr50Var.equals(cr50Var2)) {
                                    k460Var = null;
                                } else {
                                    gu50Var.a = true;
                                    k460Var = (k460) gu50Var.d;
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    }
                    if (k460Var != null) {
                        k3lVar.g = null;
                        return ha50.h(k460Var, new jg40(k3lVar, (byte) 15), (Executor) k3lVar.h);
                    }
                    ir50Var = (ir50) k3lVar.e;
                    synchronized (ir50Var) {
                        ir50Var.c.add(bo50Var2);
                        ne20Var = new ne20((jo50) ne20Var.d, do50Var.b, false, (byte) 22);
                    }
                }
                lpi lpiVarX = ((g620) k3lVar.c).x(ne20Var, ko50Var, l050Var);
                k3lVar.g = l050Var;
                return lpiVarX;
        }
    }
}
