package defpackage;

import android.content.Context;
import android.content.res.Resources;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class gs50 {
    public static String a(Context context, String str, long j, int i, int i2) {
        Resources resources = context.getApplicationContext().getResources();
        InputStream inputStreamOpenRawResource = resources.openRawResource(resources.getIdentifier(str, "raw", resources.getResourcePackageName(i2)));
        byte[] bArr = new byte[1024];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            inputStreamOpenRawResource.skip(j);
            if (i <= 0) {
                i = Integer.MAX_VALUE;
            }
            while (i > 0) {
                int i3 = inputStreamOpenRawResource.read(bArr, 0, Math.min(i, 1024));
                if (i3 == -1) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, i3);
                i -= i3;
            }
            inputStreamOpenRawResource.close();
            try {
                return byteArrayOutputStream.toString("UTF-8");
            } catch (UnsupportedEncodingException e) {
                rbc.i("Unsupported encoding UTF8. This should always be supported.", e);
                return null;
            }
        } catch (IOException e2) {
            rbc.i("Failed to read license or metadata text.", e2);
            return null;
        }
    }

    public static void b(lpi lpiVar, ds50 ds50Var) {
        if (((Boolean) xb40.c.e()).booleanValue()) {
            a660 a660VarR = a660.r(lpiVar);
            yg20 yg20Var = new yg20(ds50Var, (byte) 18);
            a660VarR.k(new d660(a660VarR, yg20Var, (byte) 0), qp40.g);
        }
    }

    public static int c(dq50 dq50Var) {
        int iS = p2j.S(dq50Var) - 1;
        return (iS == 0 || iS == 1) ? 7 : 23;
    }

    public static void d(lpi lpiVar, hs50 hs50Var, ds50 ds50Var, boolean z) {
        if (((Boolean) xb40.c.e()).booleanValue()) {
            a660 a660VarR = a660.r(lpiVar);
            wgw wgwVar = new wgw(hs50Var, ds50Var, z);
            a660VarR.k(new d660(a660VarR, wgwVar, (byte) 0), qp40.g);
        }
    }
}
