package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.view.ContextThemeWrapper;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class q0o {
    public static Bitmap a(Context context) {
        context.getClass();
        Resources resources = context.getResources();
        Configuration configuration = new Configuration(context.getResources().getConfiguration());
        configuration.uiMode = (configuration.uiMode & (-49)) | 16;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context.createConfigurationContext(configuration), R.style.DenaliQazaqTour);
        float f = resources.getDisplayMetrics().density;
        double d = 300.0f * f * 3.0f;
        if (d < 1.0d) {
            d = 1.0d;
        }
        int iD = 1 << ixr.d(gmk.a(Math.log(d) / c76.b), 6, 10);
        float f2 = iD;
        float f3 = f2 / 3.0f;
        m39 m39Var = new m39(f, 1.0f);
        hqd hqdVarZ = isg.z(context);
        huh huhVar = huh.Ltr;
        lny lnyVar = new lny(hqdVarZ, m39Var, huhVar);
        String string = resources.getString(R.string.map_offline_watermark);
        string.getClass();
        Resources resources2 = contextThemeWrapper.getResources();
        viy viyVar = viy.Size150;
        float dimension = resources2.getDimension(viyVar.getSize()) / (resources2.getConfiguration().fontScale * f);
        mx8 mx8Var = zfx.a;
        long jB = uq50.b(q09.d.b.a(contextThemeWrapper));
        kqd kqdVarZ = hzg.Z(viyVar.getFontStyle().getFont());
        grd grdVar = ((uat) viyVar.getFontStyle().getFont()).b;
        ((uat) viyVar.getFontStyle().getFont()).getClass();
        eny enyVarA = lny.a(lnyVar, string, new ioy(jB, roy.l(4294967296L, dimension), grdVar, new crd(0), kqdVarZ, 0L, null, 0, 0L, null, null, 0, 16777168), 0, 0L, 1020);
        long jB2 = uq50.b(gz8.d.b.a(contextThemeWrapper));
        l61 l61VarF = eo1.f(iD, iD, 0, 28);
        m74 m74Var = new m74();
        d31 d31VarA = e31.a(l61VarF);
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f2)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L);
        l74 l74Var = m74Var.b;
        j39 j39Var = l74Var.a;
        huh huhVar2 = l74Var.b;
        k74 k74Var = l74Var.c;
        long j = l74Var.d;
        l74Var.a = m39Var;
        l74Var.b = huhVar;
        l74Var.c = d31VarA;
        l74Var.d = jFloatToRawIntBits;
        d31VarA.q();
        float f4 = f * 1.0f;
        long j2 = jB2;
        m74 m74Var2 = m74Var;
        yr9.o0(m74Var2, j2, 0L, (((long) Float.floatToRawIntBits(f2)) & 4294967295L) | (Float.floatToRawIntBits(f2) << 32), 0.0f, new tdx(f4, 0.0f, 0, 0, null, 30), null, SyslogConstants.LOG_AUDIT);
        float f5 = f3;
        while (f5 < f2 - 0.5f) {
            m74 m74Var3 = m74Var2;
            long j3 = j2;
            yr9.O0(m74Var3, j3, (((long) Float.floatToRawIntBits(f5)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L), (((long) Float.floatToRawIntBits(f5)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L), f4, 0, null, 496);
            m74Var2 = m74Var3;
            j2 = j3;
            yr9.O0(m74Var2, j2, (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(f5)) & 4294967295L), (((long) Float.floatToRawIntBits(f2)) << 32) | (((long) Float.floatToRawIntBits(f5)) & 4294967295L), f4, 0, null, 496);
            f5 += f3;
            d31VarA = d31VarA;
        }
        long j4 = enyVarA.c;
        r9j.I(m74Var2, enyVarA, 0L, (((long) Float.floatToRawIntBits((f3 - ((int) (j4 >> 32))) / 2.0f)) << 32) | (((long) Float.floatToRawIntBits((f3 - ((int) (j4 & 4294967295L))) / 2.0f)) & 4294967295L), 250);
        d31VarA.i();
        l74Var.a = j39Var;
        l74Var.b = huhVar2;
        l74Var.c = k74Var;
        l74Var.d = j;
        Bitmap bitmapO = oo3.o(l61VarF);
        int width = bitmapO.getWidth();
        int height = bitmapO.getHeight();
        int allocationByteCount = bitmapO.getAllocationByteCount();
        StringBuilder sbS = d6e.s(width, height, "tile=", "x", " density=");
        sbS.append(f);
        sbS.append(" bytes=");
        sbS.append(allocationByteCount);
        y.a("OfflineBasePattern", sbS.toString());
        return bitmapO;
    }
}
