package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Parcel;
import android.os.RemoteException;
import com.qazaqtour.qazaqtour.ui.sharing.ShareActivity;
import com.userleap.internal.data.ReplayRequest;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import kotlin.Pair;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class wku implements ui30, qr30, jx30, uh60, up40, b260, iys, a350 {
    public static final /* synthetic */ wku c = new wku((byte) 16);
    public final /* synthetic */ byte b;

    public wku(int i) {
        this.b = (byte) 28;
    }

    public static Pair c(cci cciVar, vie vieVar) {
        int i;
        cciVar.getClass();
        boolean z = cciVar.b;
        vieVar.getClass();
        cuq cuqVar = cciVar.a;
        double[][] dArr = cuqVar.a;
        if (dArr.length < 2) {
            k530.f("A polyline must have at least two points");
            return null;
        }
        int length = dArr.length;
        double d = Double.MAX_VALUE;
        int i2 = -1;
        int i3 = 1;
        vie vieVar2 = null;
        while (i3 < length) {
            vie vieVarI0 = x2j.i0(cuqVar.a[i3 - 1]);
            vie vieVarI1 = x2j.i0(cuqVar.a[i3]);
            if (vieVarI0 == null || vieVarI1 == null) {
                i = length;
            } else {
                double d2 = vieVarI0.c;
                double d3 = vieVarI0.b;
                double d4 = vieVarI1.c;
                i = length;
                double d5 = vieVarI1.b;
                double d6 = vieVar.c;
                double d7 = vieVar.b;
                double d8 = d4 - d2;
                double d9 = d5 - d3;
                if (d8 != 0.0d || d9 != 0.0d) {
                    double dA = phd.a(d7, d3, d9, (d6 - d2) * d8) / ((d9 * d9) + (d8 * d8));
                    if (dA > 0.0d) {
                        vieVarI0 = dA >= 1.0d ? vieVarI1 : new vie((d9 * dA) + d3, (dA * d8) + d2, (n3l) null);
                    }
                }
                double dP = x2j.P(vieVarI0, vieVar);
                if (dP >= d) {
                    continue;
                } else {
                    if (dP < 1.0E-5d) {
                        i2 = i3;
                        vieVar2 = vieVarI0;
                        break;
                    }
                    d = dP;
                    i2 = i3;
                    vieVar2 = vieVarI0;
                }
            }
            i3++;
            length = i;
        }
        if (vieVar2 == null) {
            k530.f("Failed to find the closest point on the polyline");
            return null;
        }
        double d10 = vieVar2.c;
        double d11 = vieVar2.b;
        double[][] dArr2 = (double[][]) w52.O(cuqVar.a, new IntRange(0, i2, 1));
        double[][] dArr3 = cuqVar.a;
        guq guqVar = cuqVar.b;
        double[][] dArr4 = (double[][]) w52.O(dArr3, ixr.l(i2 + 1, dArr3.length));
        dArr2.getClass();
        int length2 = dArr2.length;
        Object[] objArrCopyOf = Arrays.copyOf(dArr2, length2 + 1);
        objArrCopyOf[length2] = new double[]{d11, d10};
        return new Pair(new cci(new cuq((double[][]) objArrCopyOf, guqVar), z, null), new cci(new cuq((double[][]) t52.p(new double[][]{new double[]{d11, d10}}, dArr4), guqVar), z, null));
    }

    public static Intent h(Context context, long j, long j2) {
        context.getClass();
        Intent intent = new Intent(context, (Class<?>) ShareActivity.class);
        intent.putExtra("MAP_REMOTE_ID", j);
        intent.putExtra("PHOTO_LOCAL_ID", j2);
        return intent;
    }

    public static Intent i(Context context, long j, boolean z) {
        context.getClass();
        Intent intent = new Intent(context, (Class<?>) ShareActivity.class);
        intent.putExtra("TRAIL_REMOTE_ID", j);
        intent.putExtra("TRAIL_SHAREABLE_ASSETS_FROM_SCREENSHOT", z);
        return intent;
    }

    @Override // defpackage.up40, defpackage.a350
    /* JADX INFO: renamed from: a */
    public void mo404a(Object obj) {
        switch (this.b) {
            case 14:
                qp40.f.execute(new jh40((hh40) obj, (byte) 2));
                break;
            case 20:
                ((q150) obj).D0();
                break;
            case 21:
                ((o250) obj).i();
                break;
            case 22:
                ((c450) obj).T();
                break;
            default:
                zf50 zf50VarI = ((z850) obj).a.i();
                kg50 kg50VarE = null;
                if (zf50VarI != null) {
                    try {
                        kg50VarE = zf50VarI.e();
                        break;
                    } catch (RemoteException unused) {
                    }
                }
                if (kg50VarE != null) {
                    try {
                        kg50VarE.e();
                    } catch (RemoteException e) {
                        zvz.X("Unable to call onVideoEnd()", e);
                    }
                    break;
                }
                break;
        }
    }

    @Override // defpackage.b260
    public Object b() {
        switch (this.b) {
            case 15:
                pz60.c.get();
                Boolean bool = (Boolean) rz60.a.a();
                bool.getClass();
                return bool;
            case 24:
                cw60.c.get();
                Long l = (Long) fw60.k.a();
                l.getClass();
                return l;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                iw60.c.get();
                Boolean bool2 = (Boolean) mw60.d.a();
                bool2.getClass();
                return bool2;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                dy60.c.get();
                Boolean bool3 = (Boolean) gy60.a.a();
                bool3.getClass();
                return bool3;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                cw60.c.get();
                return (String) fw60.e0.a();
            default:
                qz60.c.get();
                Boolean bool4 = (Boolean) sz60.a.a();
                bool4.getClass();
                return bool4;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // defpackage.jx30
    public kx30 d(r670 r670Var) {
        String str = r670Var.m;
        List list = r670Var.p;
        if (str != null) {
            switch (str.hashCode()) {
                case -1351681404:
                    if (str.equals("application/dvbsubs")) {
                        return new ov9(list, (byte) 1);
                    }
                    break;
                case -1248334819:
                    if (str.equals("application/pgs")) {
                        return new euw((byte) 25);
                    }
                    break;
                case -1026075066:
                    if (str.equals("application/x-mp4-vtt")) {
                        return new yg20((byte) 4);
                    }
                    break;
                case -1004728940:
                    if (str.equals("text/vtt")) {
                        return new g620((byte) 7);
                    }
                    break;
                case 691401887:
                    if (str.equals("application/x-quicktime-tx3g")) {
                        return new eg9(list, (byte) 2);
                    }
                    break;
                case 822864842:
                    if (str.equals("text/x-ssa")) {
                        return new sx30(list);
                    }
                    break;
                case 1157994102:
                    if (str.equals("application/vobsub")) {
                        return new euw(list);
                    }
                    break;
                case 1668750253:
                    if (str.equals("application/x-subrip")) {
                        return new ay30();
                    }
                    break;
                case 1693976202:
                    if (str.equals("application/ttml+xml")) {
                        return new ey30();
                    }
                    break;
            }
        }
        k530.l("Unsupported MIME type: ".concat(String.valueOf(str)));
        return null;
    }

    @Override // defpackage.jx30
    public boolean e(r670 r670Var) {
        String str = r670Var.m;
        return Objects.equals(str, "text/x-ssa") || Objects.equals(str, "text/vtt") || Objects.equals(str, "application/x-mp4-vtt") || Objects.equals(str, "application/x-subrip") || Objects.equals(str, "application/x-quicktime-tx3g") || Objects.equals(str, "application/pgs") || Objects.equals(str, "application/vobsub") || Objects.equals(str, "application/dvbsubs") || Objects.equals(str, "application/ttml+xml");
    }

    @Override // defpackage.ui30
    public mj30 f(ReplayRequest replayRequest) {
        return new euw(replayRequest);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // defpackage.jx30
    public int g(r670 r670Var) {
        String str = r670Var.m;
        if (str != null) {
            switch (str.hashCode()) {
                case -1351681404:
                    if (str.equals("application/dvbsubs")) {
                        return 2;
                    }
                    break;
                case -1248334819:
                    if (str.equals("application/pgs")) {
                        return 2;
                    }
                    break;
                case -1026075066:
                    if (str.equals("application/x-mp4-vtt")) {
                        return 2;
                    }
                    break;
                case -1004728940:
                    if (str.equals("text/vtt")) {
                        return 1;
                    }
                    break;
                case 691401887:
                    if (str.equals("application/x-quicktime-tx3g")) {
                        return 2;
                    }
                    break;
                case 822864842:
                    if (str.equals("text/x-ssa")) {
                        return 1;
                    }
                    break;
                case 1157994102:
                    if (str.equals("application/vobsub")) {
                        return 2;
                    }
                    break;
                case 1668750253:
                    if (str.equals("application/x-subrip")) {
                        return 1;
                    }
                    break;
                case 1693976202:
                    if (str.equals("application/ttml+xml")) {
                        return 1;
                    }
                    break;
            }
        }
        k530.l("Unsupported MIME type: ".concat(String.valueOf(str)));
        return 0;
    }

    @Override // defpackage.iys
    public void n(mh1 mh1Var, hey heyVar) {
        zg50 zg50Var = (zg50) mh1Var;
        zg50Var.getClass();
        if (!zg50Var.b(ov60.d)) {
            d270 d270Var = (d270) zg50Var.getService();
            Parcel parcelE1 = d270Var.E1();
            int i = rq40.a;
            parcelE1.writeInt(1);
            d270Var.n3(12, parcelE1);
            heyVar.b(null);
            return;
        }
        d270 d270Var2 = (d270) zg50Var.getService();
        u650 u650Var = new u650(null, heyVar);
        Parcel parcelE2 = d270Var2.E1();
        int i2 = rq40.a;
        parcelE2.writeInt(1);
        parcelE2.writeStrongBinder(u650Var);
        d270Var2.n3(84, parcelE2);
    }

    public /* synthetic */ wku(byte b) {
        this.b = b;
    }

    @Override // defpackage.qr30
    public long j(long j) {
        return j;
    }
}
