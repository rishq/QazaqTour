package defpackage;

import android.os.Handler;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.ads.zzba;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ym60 implements o33, g750, lg60, w570 {
    public final /* synthetic */ byte b;
    public final Object c;

    public /* synthetic */ ym60(gu60 gu60Var, zzba zzbaVar) {
        this.b = (byte) 4;
        this.c = zzbaVar;
    }

    @Override // defpackage.g750
    /* JADX INFO: renamed from: a */
    public void mo635a(Object obj) {
        byte b = this.b;
        Object obj2 = this.c;
        switch (b) {
            case 2:
                ow60 ow60Var = (ow60) obj;
                int i = fq60.Z;
                ((at60) obj2).getClass();
                ow60Var.i(ow60Var.g(), 7, new q760((byte) 9));
                break;
            default:
                ((ku60) obj).l((zzba) obj2);
                break;
        }
    }

    public void b(Exception exc) {
        uwm.R("MediaCodecAudioRenderer", "Audio sink error", exc);
        ir30 ir30Var = ((q070) this.c).V1;
        Handler handler = ir30Var.a;
        if (handler != null) {
            handler.post(new hy60(ir30Var, exc, (byte) 6));
        }
    }

    public void c(i170 i170Var, String str, List list, boolean z, boolean z2) {
        vd60 vd60Var;
        mm60 mm60Var = (mm60) this.c;
        int i = an60.a[i170Var.ordinal()];
        if (i == 1) {
            vd60Var = mm60Var.j().o;
        } else if (i != 2) {
            if (i != 3) {
                vd60Var = i != 4 ? mm60Var.j().n : mm60Var.j().p;
            } else if (z) {
                vd60Var = mm60Var.j().l;
            } else {
                vd60Var = !z2 ? mm60Var.j().m : mm60Var.j().k;
            }
        } else if (z) {
            vd60Var = mm60Var.j().i;
        } else {
            vd60Var = !z2 ? mm60Var.j().j : mm60Var.j().h;
        }
        int size = list.size();
        if (size == 1) {
            vd60Var.a(list.get(0), str);
            return;
        }
        if (size == 2) {
            vd60Var.c(str, list.get(0), list.get(1));
        } else if (size != 3) {
            vd60Var.b(str);
        } else {
            vd60Var.d(str, list.get(0), list.get(1), list.get(2));
        }
    }

    @Override // defpackage.w570
    public g260 e(int i, ri40 ri40Var, int[] iArr) {
        m160 m160Var = o160.c;
        v060.a(4, "initialCapacity");
        Object[] objArrCopyOf = new Object[4];
        int i2 = 0;
        int i3 = 0;
        while (i2 < ri40Var.a) {
            int i4 = i;
            ri40 ri40Var2 = ri40Var;
            j570 j570Var = new j570(i4, ri40Var2, i2, (t570) this.c, iArr[i2]);
            int length = objArrCopyOf.length;
            int i5 = i3 + 1;
            int iD = i160.d(length, i5);
            if (iD > length) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, iD);
            }
            objArrCopyOf[i3] = j570Var;
            i2++;
            i3 = i5;
            i = i4;
            ri40Var = ri40Var2;
        }
        return o160.s(i3, objArrCopyOf);
    }

    @Override // defpackage.lg60
    public void i(String str, int i, Throwable th, byte[] bArr, Map map) {
        ((ax60) this.c).M(str, i, th, bArr, map);
    }

    @Override // defpackage.o33
    public void j(ict ictVar) {
        Object obj = this.c;
        hey heyVar = (hey) obj;
        Status status = (Status) ictVar;
        int i = status.b;
        if (i == 0) {
            heyVar.b(Boolean.TRUE);
        } else if (i == 4002) {
            heyVar.b(Boolean.FALSE);
        } else {
            ((hey) obj).a(new ApiException(status));
        }
    }

    public /* synthetic */ ym60(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }
}
