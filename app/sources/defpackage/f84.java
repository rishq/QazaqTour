package defpackage;

import android.os.IInterface;
import androidx.camera.core.ImageCaptureException;
import com.alltrails.invalid.localmunity.connections.connectpage.ConnectionsFragment;
import com.mapbox.maps.StyleLoaded;
import com.mapbox.maps.StyleLoadedCallback;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f84 implements kcg, t3e, izs, x3e, StyleLoadedCallback, nyq, ga3 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ f84(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // defpackage.izs
    public void a(IInterface iInterface, ouv ouvVar) {
        ((p7t) this.c).getClass();
        ouvVar.m(p7t.a(iInterface));
    }

    @Override // defpackage.t3e
    public Object apply(Object obj) {
        byte b = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 2:
                xnv xnvVar = (xnv) obj2;
                xnvVar.e = ((Integer) obj).intValue();
                return Integer.valueOf(xnvVar.e);
            case 3:
            case 5:
            case 10:
            case 19:
            case 21:
            default:
                vs5 vs5Var = ConnectionsFragment.r;
                obj.getClass();
                return (List) ((n36) obj2).invoke(obj);
            case 4:
                obj.getClass();
                return (Boolean) ((xi4) obj2).invoke(obj);
            case 6:
                obj.getClass();
                return (List) ((xi4) obj2).invoke(obj);
            case 7:
                obj.getClass();
                return (xd5) ((nb4) obj2).invoke(obj);
            case 8:
                obj.getClass();
                return (z36) ((oi5) obj2).invoke(obj);
            case 9:
                obj.getClass();
                return (lgw) ((k16) obj2).invoke(obj);
            case 11:
                obj.getClass();
                return (lvp) ((oi5) obj2).invoke(obj);
            case 12:
                obj.getClass();
                return (njn) ((k16) obj2).invoke(obj);
            case 13:
                obj.getClass();
                return (z36) ((oi5) obj2).invoke(obj);
            case 14:
                obj.getClass();
                return (qyi) ((oi5) obj2).invoke(obj);
            case 15:
                obj.getClass();
                return (List) ((oi5) obj2).invoke(obj);
            case 16:
                obj.getClass();
                return (n56) ((oi5) obj2).invoke(obj);
            case 17:
                obj.getClass();
                return (List) ((oi5) obj2).invoke(obj);
            case 18:
                obj.getClass();
                return (r26) ((oi5) obj2).invoke(obj);
            case 20:
                obj.getClass();
                return (List) ((oi5) obj2).invoke(obj);
            case 22:
                obj.getClass();
                return (Map) ((oi5) obj2).invoke(obj);
            case 23:
                obj.getClass();
                return (q56) ((oi5) obj2).invoke(obj);
            case 24:
                obj.getClass();
                return (Map) ((oi5) obj2).invoke(obj);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                obj.getClass();
                return (njn) ((z64) obj2).invoke(obj);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                vs5 vs5Var2 = ConnectionsFragment.r;
                obj.getClass();
                return (List) ((nb4) obj2).invoke(obj);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                vs5 vs5Var3 = ConnectionsFragment.r;
                obj.getClass();
                return (qyi) ((oi5) obj2).invoke(obj);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                vs5 vs5Var4 = ConnectionsFragment.r;
                obj.getClass();
                return (qyi) ((oi5) obj2).invoke(obj);
        }
    }

    @Override // defpackage.kcg
    public void i(lcg lcgVar) throws Exception {
        boolean z;
        sb60 sb60Var = (sb60) this.c;
        byte b = 7;
        boolean z2 = false;
        try {
            icg icgVarE = lcgVar.e();
            if (icgVarE != null) {
                sb60Var.x(icgVarE);
                return;
            }
            ubr ubrVar = (ubr) sb60Var.c;
            if (ubrVar != null) {
                int i = ubrVar.a;
                ImageCaptureException imageCaptureException = new ImageCaptureException("Failed to acquire latest image", null);
                egj.R();
                ubr ubrVar2 = (ubr) sb60Var.c;
                if (ubrVar2 == null || ubrVar2.a != i) {
                    return;
                }
                y7t y7tVar = ubrVar2.g;
                nv2 nv2Var = y7tVar.a;
                egj.R();
                if (y7tVar.g) {
                    return;
                }
                egj.R();
                int i2 = nv2Var.a;
                if (i2 > 0) {
                    nv2Var.a = i2 - 1;
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    egj.R();
                    nv2Var.c.execute(new w0v(nv2Var, imageCaptureException, b));
                }
                y7tVar.a();
                y7tVar.e.b(imageCaptureException);
                if (z) {
                    y7tVar.b.d(nv2Var);
                }
            }
        } catch (IllegalStateException e) {
            ubr ubrVar3 = (ubr) sb60Var.c;
            if (ubrVar3 != null) {
                int i3 = ubrVar3.a;
                ImageCaptureException imageCaptureException2 = new ImageCaptureException("Failed to acquire latest image", e);
                egj.R();
                ubr ubrVar4 = (ubr) sb60Var.c;
                if (ubrVar4 == null || ubrVar4.a != i3) {
                    return;
                }
                y7t y7tVar2 = ubrVar4.g;
                nv2 nv2Var2 = y7tVar2.a;
                egj.R();
                if (y7tVar2.g) {
                    return;
                }
                egj.R();
                int i4 = nv2Var2.a;
                if (i4 > 0) {
                    nv2Var2.a = i4 - 1;
                    z2 = true;
                }
                if (!z2) {
                    egj.R();
                    nv2Var2.c.execute(new w0v(nv2Var2, imageCaptureException2, b));
                }
                y7tVar2.a();
                y7tVar2.e.b(imageCaptureException2);
                if (z2) {
                    y7tVar2.b.d(nv2Var2);
                }
            }
        }
    }

    @Override // com.mapbox.maps.StyleLoadedCallback
    public void run(StyleLoaded styleLoaded) {
        xb5 xb5Var = (xb5) this.c;
        styleLoaded.getClass();
        xb5Var.b = null;
    }

    @Override // defpackage.nyq
    public boolean test(Object obj) {
        oi5 oi5Var = (oi5) this.c;
        obj.getClass();
        return ((Boolean) oi5Var.invoke(obj)).booleanValue();
    }

    @Override // defpackage.ga3
    public Object apply(Object obj, Object obj2) {
        byte b = this.b;
        qi5 qi5Var = (qi5) this.c;
        Map map = (Map) obj;
        switch (b) {
            case 19:
                map.getClass();
                obj2.getClass();
                break;
            default:
                map.getClass();
                obj2.getClass();
                break;
        }
        return (Map) qi5Var.invoke(map, obj2);
    }
}
