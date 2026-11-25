package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.RemoteException;
import android.util.Base64;
import java.io.ByteArrayOutputStream;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class e7 {
    public int a;
    public int b;
    public Object c;
    public Object d;
    public Object e;

    public JSONObject a() throws JSONException {
        String strF;
        String strEncodeToString;
        int i = this.b;
        int i2 = this.a;
        ApplicationInfo applicationInfo = (ApplicationInfo) this.e;
        Context context = (Context) this.d;
        JSONObject jSONObject = new JSONObject();
        try {
            String str = applicationInfo.packageName;
            rp50 rp50Var = m170.l;
            Context context2 = va30.a(context).a;
            jSONObject.put("name", context2.getPackageManager().getApplicationLabel(context2.getPackageManager().getApplicationInfo(str, 0)));
        } catch (PackageManager.NameNotFoundException unused) {
        }
        jSONObject.put("packageName", applicationInfo.packageName);
        m170 m170Var = g470.A.c;
        Drawable applicationIcon = null;
        try {
            strF = m170.F(context);
        } catch (RemoteException unused2) {
            strF = null;
        }
        jSONObject.put("adMobAppId", strF);
        if (((String) this.c).isEmpty()) {
            try {
                a61 a61VarA = va30.a(context);
                String str2 = applicationInfo.packageName;
                Context context3 = a61VarA.a;
                ApplicationInfo applicationInfo2 = context3.getPackageManager().getApplicationInfo(str2, 0);
                context3.getPackageManager().getApplicationLabel(applicationInfo2);
                applicationIcon = context3.getPackageManager().getApplicationIcon(applicationInfo2);
            } catch (PackageManager.NameNotFoundException unused3) {
            }
            if (applicationIcon == null) {
                strEncodeToString = "";
            } else {
                applicationIcon.setBounds(0, 0, i2, i);
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i2, i, Bitmap.Config.ARGB_8888);
                applicationIcon.draw(new Canvas(bitmapCreateBitmap));
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                bitmapCreateBitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                strEncodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
            }
            this.c = strEncodeToString;
        }
        if (!((String) this.c).isEmpty()) {
            jSONObject.put("icon", (String) this.c);
            jSONObject.put("iconWidthPx", i2);
            jSONObject.put("iconHeightPx", i);
        }
        return jSONObject;
    }
}
